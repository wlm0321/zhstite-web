/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.CatalogDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Ke11;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Ke12;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class VerifyMedListBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> queryList(CatalogDTO cdto) throws AppException {
/*  23 */     String shxlx = cdto.getShlx();
/*  24 */     StringBuffer sql = new StringBuffer();
/*  25 */     sql.append(" from Ke11 a ,Ka21 b where a.aae016=" + cdto.getAae016() + " and  a.aaz107=" + cdto.getAaz107() + " and a.aae001=b.aae001 and a.eka018='10' and a.aae003=b.aae003 ");
/*     */     
/*  27 */     if (!cdto.getEke037().equals("")) {
/*  28 */       sql.append(" and a.eke037=" + cdto.getEke037().toString());
/*     */     }
/*  30 */     if (!cdto.getAke003().equals("")) {
/*  31 */       sql.append(" and a.ake003=" + cdto.getAke003().toString());
/*     */     }
/*     */     
/*  34 */     HBSession sess = HBUtil.getHBSession();
/*  35 */     Query query = sess.createQuery(sql.toString());
/*  36 */     List<?> queryList = query.list();
/*  37 */     if (queryList.isEmpty()) {
/*  38 */       throw new AppException("鎵句笉鍒扮浉鍏宠褰?);
/*     */     }
/*     */ 
/*     */     
/*  42 */     return queryList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void verifyLost(CatalogDTO cdto) throws AppException {
/*  47 */     HBSession sess = HBUtil.getHBSession();
/*  48 */     JSONArray jList = JSONArray.fromObject(cdto.getGrid1Data());
/*  49 */     for (int i = 0; i < jList.size(); i++) {
/*  50 */       JSONObject jObj = jList.getJSONObject(i);
/*  51 */       if (jObj.getString("check").equals("true")) {
/*  52 */         Query query = sess.createQuery("from Ke11 where aaz278=" + jObj.getString("aaz278"));
/*  53 */         Ke11 ke11 = query.list().get(0);
/*  54 */         if (ke11.getAae016().equals("1")) {
/*  55 */           List<Ke12> ke12List = sess.createQuery("from Ke12 where aaz278=" + jObj.getString("aaz278")).list();
/*  56 */           if (ke12List.size() == 0) {
/*  57 */             throw new AppException("Ke12  鏁版嵁涓嶅噯纭紝");
/*     */           }
/*  59 */           Ke12 ke12 = ke12List.get(0);
/*  60 */           sess.delete(ke12);
/*     */         } 
/*     */         
/*  63 */         ke11.setAae016("2");
/*  64 */         ke11.setAae013(cdto.getAae013());
/*  65 */         ke11.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  66 */         ke11.setAae036(HBUtil.getSysdate());
/*  67 */         ke11.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  68 */         ke11.setAae015(HBUtil.getSysdate());
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pass(CatalogDTO cdto) throws AppException {
/*  77 */     JSONArray jList = JSONArray.fromObject(cdto.getGrid1Data());
/*  78 */     for (int i = 0; i < jList.size(); i++) {
/*  79 */       JSONObject jObj = jList.getJSONObject(i);
/*  80 */       if (jObj.getString("check").equals("true"))
/*  81 */         if (jObj.getString("eke037").equals("1")) {
/*  82 */           cdto.setAaz278(Long.valueOf(jObj.getLong("aaz278")));
/*  83 */           verifyPass(cdto);
/*  84 */         } else if (jObj.getString("eke037").equals("9")) {
/*  85 */           cdto.setAaz278(Long.valueOf(jObj.getLong("aaz278")));
/*  86 */           cdto.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/*  87 */           cdto.setAke001(jObj.getString("ake001"));
/*  88 */           verifyPassStop(cdto);
/*     */         } else {
/*  90 */           throw new AppException("绫诲瀷閫夋嫨涓嶅瓨鍦?);
/*     */         }  
/*     */     } 
/*     */   }
/*     */   
/*     */   public void updatetime(CatalogDTO cdto) throws AppException {
/*  96 */     HBSession sess = HBUtil.getHBSession();
/*  97 */     JSONArray jList = JSONArray.fromObject(cdto.getGrid1Data());
/*  98 */     for (int i = 0; i < jList.size(); i++) {
/*  99 */       JSONObject jObj = jList.getJSONObject(i);
/* 100 */       if (jObj.getString("check").equals("true")) {
/* 101 */         Query query = sess.createQuery("from Ke12 a where a.aaz278=" + jObj.getLong("aaz278"));
/* 102 */         Ke12 ke12 = query.list().get(0);
/* 103 */         ke12.setAae030(DateUtil.strDateToNum(cdto.getAae030()));
/* 104 */         if (!cdto.getAae031().equals("")) {
/* 105 */           ke12.setAae031(DateUtil.strDateToNum(cdto.getAae031()));
/*     */         }
/* 107 */         ke12.setAae013(cdto.getAae013());
/* 108 */         sess.update(ke12);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void verifyPass(CatalogDTO cdto) throws AppException {
/* 115 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 117 */     Query query = sess.createQuery("from Ke11 a where a.aaz278=" + cdto.getAaz278());
/* 118 */     Ke11 ke11 = query.list().get(0);
/* 119 */     ke11.setAae016("1");
/*     */ 
/*     */     
/* 122 */     ke11.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 123 */     ke11.setAae015(HBUtil.getSysdate());
/* 124 */     ke11.setAae013(cdto.getAae013());
/* 125 */     Ke12 ke12 = new Ke12();
/* 126 */     CopyIgnoreProperty.copy(ke11, ke12);
/* 127 */     ke12.setAae030(DateUtil.strDateToNum(cdto.getAae030()));
/* 128 */     if (!cdto.getAae031().equals("")) {
/* 129 */       ke12.setAae031(DateUtil.strDateToNum(cdto.getAae031()));
/*     */     }
/* 131 */     ke12.setAae013(cdto.getAae013());
/* 132 */     sess.save(ke11);
/* 133 */     sess.save(ke12);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void verifyPassStop(CatalogDTO cdto) throws AppException {
/* 139 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 141 */     Query query = sess.createQuery("from Ke11 a where a.aaz278=" + cdto.getAaz278());
/* 142 */     Ke11 ke11 = query.list().get(0);
/* 143 */     ke11.setAae016("1");
/*     */ 
/*     */     
/* 146 */     ke11.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 147 */     ke11.setAae015(HBUtil.getSysdate());
/* 148 */     ke11.setAae013(cdto.getAae013());
/* 149 */     Query query1 = sess.createQuery("from Ke12 a where a.aaz107=" + cdto.getAaz107() + " and a.ake001=" + cdto.getAke001());
/* 150 */     Ke12 ke12 = query1.list().get(0);
/* 151 */     ke12.setAae030(new Long(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd")));
/*     */ 
/*     */     
/* 154 */     ke12.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 155 */     ke12.setAae015(HBUtil.getSysdate());
/* 156 */     ke12.setAae031(ke11.getAae127());
/* 157 */     ke12.setAae013(cdto.getAae013());
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveToAll(CatalogDTO cdto) throws AppException {
/* 162 */     HBSession sess = HBUtil.getHBSession();
/* 163 */     String sql = "from Ke11 a ,Kb01 b where 1=1 and a.aae016='0' and a.aaz107=b.aaz107 ";
/* 164 */     if (cdto.getAaz107() != null && !cdto.getAaz107().equals("")) {
/* 165 */       sql = String.valueOf(sql) + " and   a.aaz107 = " + cdto.getAaz107();
/*     */     }
/* 167 */     if (cdto.getAae127_str() != null && !cdto.getAae127_str().equals("")) {
/* 168 */       sql = String.valueOf(sql) + " and   a.aae127 >= nvl( " + cdto.getAae127_str() + " ,0)";
/*     */     }
/* 170 */     if (cdto.getAae127_end() != null && !cdto.getAae127_end().equals("")) {
/* 171 */       sql = String.valueOf(sql) + " and  a.aae127 <= nvl(" + cdto.getAae127_end() + " ,99999999)";
/*     */     }
/* 173 */     if (cdto.getAke003() != null && !cdto.getAke003().equals("")) {
/* 174 */       sql = String.valueOf(sql) + " and    a.ake003  = '" + cdto.getAke003() + "' ";
/*     */     }
/* 176 */     if (cdto.getSaka063() != null && !cdto.getSaka063().equals("")) {
/* 177 */       sql = String.valueOf(sql) + " and    b.akb023 = '" + cdto.getSaka063() + "' ";
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 184 */     Query query = sess.createQuery(sql);
/* 185 */     if (query.list().size() == 0) {
/* 186 */       throw new AppException("鏃犲彲鎵归噺鏇存柊璁板綍");
/*     */     }
/*     */     
/* 189 */     List l = query.list();
/*     */     
/* 191 */     for (int i = 0; i < l.size(); i++) {
/* 192 */       Object o = ((Object[])l.get(i))[0];
/* 193 */       Ke11 ke11 = (Ke11)o;
/* 194 */       ke11.setAae016("1");
/*     */ 
/*     */       
/* 197 */       ke11.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 198 */       ke11.setAae015(HBUtil.getSysdate());
/* 199 */       ke11.setAae013(cdto.getAae013());
/* 200 */       Ke12 ke12 = new Ke12();
/* 201 */       CopyIgnoreProperty.copy(ke11, ke12);
/* 202 */       ke12.setAae030(DateUtil.strDateToNum(cdto.getAae030()));
/* 203 */       if (!cdto.getAae031().equals("")) {
/* 204 */         ke12.setAae031(DateUtil.strDateToNum(cdto.getAae031()));
/*     */       }
/* 206 */       ke12.setAae013(cdto.getAae013());
/* 207 */       sess.save(ke11);
/* 208 */       sess.save(ke12);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalcatalogmgmt\bs\VerifyMedListBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
