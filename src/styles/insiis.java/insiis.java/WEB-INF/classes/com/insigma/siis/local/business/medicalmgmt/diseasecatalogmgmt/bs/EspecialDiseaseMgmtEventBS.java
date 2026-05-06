/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.EspDiseaseCatalogDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.ItemListDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.entity.Ka17;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EspecialDiseaseMgmtEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   public ItemListDTO getInfo(EspDiseaseCatalogDTO edcDTO) throws AppException {
/*  33 */     StringBuffer sql = new StringBuffer();
/*  34 */     String sql1 = new String();
/*  35 */     HBSession sess = HBUtil.getHBSession();
/*  36 */     if (!edcDTO.getAka035().equals("")) {
/*  37 */       sql.append(" and a.aka120='" + edcDTO.getAka035() + "'");
/*     */     }
/*  39 */     if (!edcDTO.getAke003().equals("")) {
/*  40 */       sql.append(" and b.ake003='" + edcDTO.getAke003() + "'");
/*     */     }
/*  42 */     if (!edcDTO.getAke001().equals("")) {
/*  43 */       sql.append(" and b.ake001='" + edcDTO.getAke001() + "'");
/*     */     }
/*  45 */     if (!edcDTO.getAke002().equals("")) {
/*  46 */       sql.append(" and b.ake002 like '%" + edcDTO.getAke002() + "%'");
/*     */     }
/*  48 */     if (!edcDTO.getAka020().equals("")) {
/*  49 */       sql.append(" and b.eke039 like '%" + edcDTO.getAka020().toUpperCase() + "%'");
/*     */     }
/*  51 */     if (!edcDTO.getAka021().equals("")) {
/*  52 */       sql.append(" and b.eke040 like '%" + edcDTO.getAka021().toUpperCase() + "%'");
/*     */     }
/*  54 */     if (!edcDTO.getAae030_bg().equals("")) {
/*  55 */       sql.append(" and a.aae030 >=   " + edcDTO.getAae030_bg().replace("-", "") + " ");
/*     */     }
/*  57 */     if (!edcDTO.getAae030_ed().equals("")) {
/*  58 */       sql.append(" and a.aae031 <=  " + edcDTO.getAae030_ed().replace("-", "") + "  ");
/*     */     }
/*  60 */     if (!edcDTO.getAae030_1().equals("")) {
/*  61 */       sql.append(" and a.aae030 <=  " + edcDTO.getAae030_1().replace("-", "") + "  and nvl(a.aae031,99999999)>=  " + edcDTO.getAae030_1().replace("-", "") + " ");
/*     */     }
/*  63 */     sql1 = " select ake002,eke070,aae030,aae031, aka057 ,aae100,aaz254,ake001,aae036,eke013,aka070,eke047,eke004,aae013,aka043,aka061,aka074,aka041,eke001,aka042 from (  select b.ake002,c.eke070,a.aae030, a.aae031,a.aka057,a.aae100,a.aaz254,b.ake001,to_char(a.aae036,'YYYY-mm-dd hh24:mm:ss') aae036, b.eke013,b.aka070,b.eke047,b.eke004,b.aae013,b.aka043,b.aka061,b.aka074,b.aka041,b.eke001,b.aka042  from Ka17 a ,Ka02 b,Ka08 c where a.ake001=b.ake001 and a.aka120=c.aka035 and a.aae100='1'  " + 
/*     */ 
/*     */ 
/*     */       
/*  67 */       sql + 
/*  68 */       " union all " + 
/*  69 */       " select b.ake002,c.eke070,a.aae030, a.aae031,a.aka057,a.aae100,a.aaz254,b.ake001,to_char(a.aae036,'YYYY-mm-dd hh24:mm:ss') aae036 ," + 
/*  70 */       " b.eke013,null aka070,null eke047,null eke004,null aae013,null aka043,b.aka061,null aka074,null aka041,null eke001,null aka042 " + 
/*  71 */       " from Ka17 a,Ka03 b,Ka08 c where a.ake001=b.ake001 and a.aka120=c.aka035 and a.aae100='1'  " + 
/*  72 */       sql + ")" + 
/*  73 */       "order by aae036 desc ";
/*  74 */     SQLQuery sQLQuery = sess.createSQLQuery(sql1.toString());
/*  75 */     List<?> queryList = sQLQuery.list();
/*  76 */     ItemListDTO ilDTO = new ItemListDTO();
/*  77 */     ilDTO.setQueryList_yp(queryList);
/*  78 */     return ilDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ItemListDTO queryInfo(EspDiseaseCatalogDTO edcDTO) throws AppException {
/*  89 */     StringBuffer sql = new StringBuffer();
/*  90 */     StringBuffer sql1 = new StringBuffer();
/*  91 */     HBSession sess = HBUtil.getHBSession();
/*  92 */     sql.append("select a.ake003,a.ake001,a.ake002, a.aka052,b.aka065,a.aae100,b.aka057 ,a.aae030,a.aae031 ,a.eke013,a.aka070,a.eke047,a.eke004,a.aka043,a.aka061,a.aka074,a.aka041,a.eke001,a.aka042 from Ka02 a ,Ka21 b where not exists(from Ka17 t2 where a.ake001=t2.ake001 and t2.aae100='1' and t2.aka120='" + 
/*     */ 
/*     */         
/*  95 */         edcDTO.getAka035() + "') and a.ake001=b.ake001 and b.eka018='10' ");
/*     */     
/*  97 */     if (!edcDTO.getAke003().equals("")) {
/*  98 */       sql.append(" and a.ake003='" + edcDTO.getAke003() + "'");
/*     */     }
/* 100 */     if (!edcDTO.getAke001().equals("")) {
/* 101 */       sql.append(" and a.ake001='" + edcDTO.getAke001() + "'");
/*     */     }
/* 103 */     if (!edcDTO.getAke002().equals("")) {
/* 104 */       sql.append(" and a.ake002 like '%" + edcDTO.getAke002() + "%'");
/*     */     }
/* 106 */     if (!edcDTO.getAka020().equals("")) {
/* 107 */       sql.append(" and a.eke039 like '%" + edcDTO.getAka020().toUpperCase() + "%'");
/*     */     }
/* 109 */     if (!edcDTO.getAka021().equals("")) {
/* 110 */       sql.append(" and a.eke040 like '%" + edcDTO.getAka021().toUpperCase() + "%'");
/*     */     }
/* 112 */     if (edcDTO.getFlag().equals("0")) {
/* 113 */       sql.append(" and a.aka032='0' ");
/*     */     }
/* 115 */     if (edcDTO.getFlag().equals("1")) {
/* 116 */       sql.append("and a.aka032='1'");
/*     */     }
/* 118 */     sql1.append("select c.ake003,c.ake001,c.ake002,c.aka052,c.aka065,c.aae100,d.aka057,c.aae030,c.aae031,c.eke013,c.aka061 from Ka03 c ,Ka21 d where not exists(from Ka17 t2 where c.ake001=t2.ake001 and t2.aae100='1' and t2.aka120='" + edcDTO.getAka035() + "') and c.ake001=d.ake001 and d.eka018='10' ");
/* 119 */     if (!edcDTO.getAke003().equals("")) {
/* 120 */       sql1.append(" and c.ake003='" + edcDTO.getAke003() + "'");
/*     */     }
/* 122 */     if (!edcDTO.getAke001().equals("")) {
/* 123 */       sql1.append(" and c.ake001='" + edcDTO.getAke001() + "'");
/*     */     }
/*     */     
/* 126 */     if (!edcDTO.getAke002().equals("")) {
/* 127 */       sql1.append(" and c.ake002 like '%" + edcDTO.getAke002() + "%'");
/*     */     }
/* 129 */     if (!edcDTO.getAka020().equals("")) {
/* 130 */       sql1.append(" and c.eke039 like '%" + edcDTO.getAka020().toUpperCase() + "%'");
/*     */     }
/* 132 */     if (!edcDTO.getAka021().equals("")) {
/* 133 */       sql1.append(" and c.eke040 like '%" + edcDTO.getAka021().toUpperCase() + "%'");
/*     */     }
/* 135 */     if (edcDTO.getFlag().equals("0")) {
/* 136 */       sql1.append(" and c.aka032='0' ");
/*     */     }
/* 138 */     if (edcDTO.getFlag().equals("1")) {
/* 139 */       sql1.append("and c.aka032='1'");
/*     */     }
/* 141 */     Query query = sess.createQuery(sql.toString());
/* 142 */     Query query1 = sess.createQuery(sql1.toString());
/* 143 */     List<?> queryList = query.list();
/* 144 */     List<?> query1List = query1.list();
/* 145 */     ItemListDTO ilDTO = new ItemListDTO();
/* 146 */     ilDTO.setQueryList_yp(queryList);
/* 147 */     ilDTO.setQueryList_zl(query1List);
/* 148 */     return ilDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(ItemListDTO ilDTO) throws AppException {
/* 158 */     JSONArray jList = JSONArray.fromObject(ilDTO.getGrid1Data());
/* 159 */     JSONArray jList1 = JSONArray.fromObject(ilDTO.getGrid2Data());
/* 160 */     HBSession sess = HBUtil.getHBSession();
/* 161 */     if (ilDTO.getBiaoji().toString().equals("1")) {
/* 162 */       for (int i = 0; i < jList1.size(); i++) {
/* 163 */         Ka17 ka17 = new Ka17();
/*     */         
/* 165 */         JSONObject jObj1 = jList1.getJSONObject(i);
/* 166 */         boolean checked = jObj1.getBoolean("check");
/* 167 */         if (checked) {
/* 168 */           Query query = sess.createQuery("from Ka17 a where a.aae100='1' and a.ake001=:ake001 and a.aka120=:aka120");
/* 169 */           query.setString("ake001", jObj1.getString("ake001"));
/* 170 */           query.setString("aka120", ilDTO.getAka035());
/* 171 */           List<Ka17> ka17List = query.list();
/* 172 */           if (ka17List.size() > 0) {
/* 173 */             throw new AppException("璇ラ」鐩凡瀛樺湪浜庣洰褰曞簱涓?);
/*     */           }
/* 175 */           ka17.setAaz254(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ254"))));
/* 176 */           ka17.setAke001(jObj1.getString("ake001"));
/* 177 */           ka17.setAka120(ilDTO.getAka035());
/* 178 */           ka17.setAae030(Long.valueOf(jObj1.getLong("aae030")));
/*     */ 
/*     */ 
/*     */           
/* 182 */           ka17.setAae031(null);
/*     */           
/* 184 */           ka17.setAka057(Double.valueOf(jObj1.getDouble("aka057")));
/* 185 */           ka17.setAae100(jObj1.getString("aae100"));
/* 186 */           ka17.setAae013(jObj1.getString("aae013"));
/* 187 */           ka17.setAae036(HBUtil.getSysdate());
/* 188 */           ka17.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 189 */           sess.save(ka17);
/*     */         } 
/*     */       } 
/*     */     } else {
/* 193 */       for (int i = 0; i < jList.size(); i++) {
/* 194 */         JSONObject jObj = jList.getJSONObject(i);
/* 195 */         boolean checked = jObj.getBoolean("check");
/* 196 */         if (checked) {
/* 197 */           List<Ka17> ka17List = sess.createQuery("from Ka17 where aaz254=:aaz254").setLong("aaz254", jObj.getLong("aaz254")).list();
/* 198 */           Ka17 ka17 = ka17List.get(0);
/* 199 */           ka17.setAae100("0");
/* 200 */           sess.update(ka17);
/*     */         } 
/*     */       } 
/*     */     } 
/* 204 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\diseasecatalogmgmt\bs\EspecialDiseaseMgmtEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
