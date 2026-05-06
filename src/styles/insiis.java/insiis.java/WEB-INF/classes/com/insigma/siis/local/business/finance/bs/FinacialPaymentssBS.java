/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad41DTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad40;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad41;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ public class FinacialPaymentssBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Ad41DTO dto;
/*     */   private List<Ad41DTO> listad41;
/*     */   
/*     */   public List<Ad41DTO> getListad41() {
/*  27 */     return this.listad41;
/*     */   }
/*     */   
/*     */   public void setListad41(List<Ad41DTO> listad41) {
/*  31 */     this.listad41 = listad41;
/*     */   }
/*     */   
/*     */   public Ad41DTO getDto() {
/*  35 */     return this.dto;
/*     */   }
/*     */   
/*     */   public void setDto(Ad41DTO dto) {
/*  39 */     this.dto = dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ad41DTO> query(String aae002) throws AppException {
/*  48 */     HBSession sess = HBUtil.getHBSession();
/*  49 */     String hql = " from Ad41 a where a.eac064='" + aae002 + "' and a.aae140 in ('31','32','33') order by a.eac121";
/*  50 */     Query query = sess.createQuery(hql);
/*  51 */     List<Ad41> list = query.list();
/*  52 */     if (list.size() > 0) {
/*  53 */       throw new AppException("宸插瓨鍦ㄨ鏈堣储鏀跨洿鎺ユ敮浠樼敵璇蜂俊鎭?);
/*     */     }
/*     */     
/*  56 */     return querys(aae002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ad41DTO> querys(String aae002) {
/*  65 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  67 */     String sql = "select to_char(nvl((select max(eac121) from ad41),0)+rownum) RM, (select eac014 from aa70 where aae008=x.aae008) eac014, (select eae047 from aa70 where aae008=x.aae008) eae047, (select eaz049 from aa70 where aae008=x.aae008) eaz049,x.xm ,x.aae019 from ( select 31 xm,f.aae008, (nvl(sum(f.eac046),0)-nvl((select sum(c.aae019)from ac82 a,ac83 c,ic10 b  where a.aac001=b.aac001 and a.eae003='11' and a.eaz047=c.eaz047 and b.EAE035='1'  and c.aaa036 IN ('111404','111420','111425','111426','111428','111061','111409')  and a.eae003=b.aae140 and a.aae002='" + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  75 */       aae002 + "' and a.aae145='11'" + 
/*  76 */       " and a.aae008(+)=f.aae008 group by a.aae008 ),0) ) aae019 from acd8 f,ic10 b " + 
/*  77 */       " where f.aac001=b.aac001 and f.eae003='11' and f.eae003=b.aae140 and f.aae002='" + aae002 + "' " + 
/*  78 */       " and f.aae145='11' group by f.aae008 " + 
/*  79 */       " union all " + 
/*  80 */       " select  32 xm,a.aae008,nvl(sum(c.aae019),0) aae019\tfrom ac82 a,ac83 c,ic10 b " + 
/*  81 */       " where a.aac001=b.aac001 and a.eae003='11' and a.eaz047=c.eaz047 and b.EAE035='1' " + 
/*  82 */       " and c.aaa036 IN ('111404','111420','111425','111426','111428','111061','111409') " + 
/*  83 */       " and a.eae003=b.aae140 and a.aae002='" + aae002 + "' " + 
/*  84 */       " and a.aae145='11' group by a.aae008) x" + 
/*  85 */       "  order by x.xm,RM";
/*  86 */     SQLQuery sQLQuery = sess.createSQLQuery(sql);
/*  87 */     List<Object[]> list = sQLQuery.list();
/*  88 */     List<Ad41DTO> list_ret = new ArrayList<Ad41DTO>();
/*     */     
/*  90 */     for (int i = 0; i < list.size(); i++) {
/*  91 */       Ad41DTO ad41dto = new Ad41DTO();
/*  92 */       ad41dto.setEac121(Long.valueOf(String.valueOf(((Object[])list.get(i))[0])));
/*  93 */       ad41dto.setEad210(Double.valueOf(String.valueOf(((Object[])list.get(i))[5])));
/*  94 */       ad41dto.setEaz049(String.valueOf(String.valueOf(((Object[])list.get(i))[3])));
/*  95 */       ad41dto.setAae009(String.valueOf(String.valueOf(((Object[])list.get(i))[2])));
/*  96 */       ad41dto.setAae010(String.valueOf(String.valueOf(((Object[])list.get(i))[1])));
/*  97 */       ad41dto.setEad208(String.valueOf(String.valueOf(((Object[])list.get(i))[4])));
/*  98 */       ad41dto.setEad209("1");
/*  99 */       ad41dto.setAaa121("D10041");
/* 100 */       list_ret.add(ad41dto);
/*     */     } 
/*     */     
/* 103 */     return list_ret;
/*     */   }
/*     */   
/*     */   public List<Ad41DTO> selectChange(String aae002) throws AppException {
/* 107 */     HBSession sess = HBUtil.getHBSession();
/* 108 */     String hql = " from Ad41 a where a.eac064='" + aae002 + "' and a.aae140 in ('31','32','33')";
/* 109 */     Query query = sess.createQuery(hql);
/* 110 */     List<Ad41> lists = query.list();
/* 111 */     List<Ad41DTO> ad41list = new ArrayList<Ad41DTO>();
/* 112 */     for (int i = 0; i < lists.size(); i++) {
/* 113 */       Ad41DTO dto = new Ad41DTO();
/* 114 */       CopyIgnoreProperty.copy(lists.get(i), dto);
/* 115 */       ad41list.add(dto);
/*     */     } 
/*     */     
/* 118 */     return ad41list;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 123 */     HBSession sess = HBUtil.getHBSession();
/* 124 */     SysCal syscal = new SysCal();
/* 125 */     String sql = "delete from AD40 a where a.aaz308='" + this.dto.getAaz308();
/* 126 */     SQLQuery sQLQuery = sess.createSQLQuery(sql);
/* 127 */     JSONArray jList = JSONArray.fromObject(this.dto.getBenefitListData());
/* 128 */     for (int i = 0; i < jList.size(); i++) {
/* 129 */       JSONObject jObj = jList.getJSONObject(i);
/* 130 */       Ad40 ad40 = new Ad40();
/* 131 */       CopyIgnoreProperty.copy(this.dto, ad40);
/* 132 */       ad40.setAae140(jObj.getString("aae140"));
/* 133 */       ad40.setEad209(jObj.getString("ead209"));
/* 134 */       ad40.setEac121(Long.valueOf(jObj.getLong("eac121")));
/* 135 */       ad40.setEad207(jObj.getString("ead207"));
/* 136 */       ad40.setEad208(jObj.getString("ead208"));
/* 137 */       ad40.setEaz049(jObj.getString("eaz049"));
/* 138 */       ad40.setAae010(jObj.getString("aae010"));
/* 139 */       ad40.setAae009(jObj.getString("aae009"));
/* 140 */       ad40.setEad210(Double.valueOf(jObj.getDouble("ead210")));
/* 141 */       if (jObj.containsKey("ead211") && !jObj.getString("ead211").equals("")) {
/* 142 */         ad40.setEad211(Double.valueOf(jObj.getDouble("ead211")));
/*     */       } else {
/* 144 */         ad40.setEad211(new Double(0.0D));
/*     */       } 
/* 146 */       ad40.setAae013(jObj.getString("aae013"));
/* 147 */       ad40.setAaa121(jObj.getString("aaa121"));
/* 148 */       ad40.setEaz137(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAZ137"))));
/* 149 */       ad40.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 150 */       ad40.setAae036(HBUtil.getSysdate());
/* 151 */       sess.save(ad40);
/*     */     } 
/* 153 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 158 */     HBSession sess = HBUtil.getHBSession();
/* 159 */     for (Ad41DTO dto : this.listad41) {
/* 160 */       Ad41 ad41 = new Ad41();
/* 161 */       CopyIgnoreProperty.copy(dto, ad41);
/* 162 */       ad41.setEaz002("1");
/* 163 */       ad41.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 164 */       ad41.setEaz004(HBUtil.getSysdate());
/* 165 */       sess.save(ad41);
/*     */     } 
/*     */   }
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
/*     */   public void load(Long aaz308) throws AppException {
/* 179 */     HBSession sess = HBUtil.getHBSession();
/* 180 */     String hql = "from Ad40 a where a.aaz308='" + aaz308 + "'";
/* 181 */     Query query = sess.createQuery(hql);
/* 182 */     List<Ad40> list = query.list();
/* 183 */     this.listad41 = new ArrayList<Ad41DTO>();
/* 184 */     for (int i = 0; i < list.size(); i++) {
/* 185 */       Ad41DTO dto = new Ad41DTO();
/* 186 */       CopyIgnoreProperty.copy(list.get(i), dto);
/* 187 */       this.listad41.add(dto);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FinacialPaymentssBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
