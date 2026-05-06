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
/*     */ public class FinacialPaymentsBS
/*     */   extends BSSupport {
/*     */   private Ad41DTO dto;
/*     */   private List<Ad41DTO> listad41;
/*     */   
/*     */   public List<Ad41DTO> getListad41() {
/*  26 */     return this.listad41;
/*     */   }
/*     */   
/*     */   public void setListad41(List<Ad41DTO> listad41) {
/*  30 */     this.listad41 = listad41;
/*     */   }
/*     */   
/*     */   public Ad41DTO getDto() {
/*  34 */     return this.dto;
/*     */   }
/*     */   
/*     */   public void setDto(Ad41DTO dto) {
/*  38 */     this.dto = dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ad41DTO> query(String aae002) throws AppException {
/*  47 */     HBSession sess = HBUtil.getHBSession();
/*  48 */     String hql = " from Ad41 a where a.eac064='" + aae002 + "' and a.aae140 in ('11','12','13','14','15','16','17','18') order by a.eac121";
/*  49 */     Query query = sess.createQuery(hql);
/*  50 */     List<Ad41> list = query.list();
/*  51 */     if (list.size() > 0) {
/*  52 */       throw new AppException("宸插瓨鍦ㄨ鏈堣储鏀跨洿鎺ユ敮浠樼敵璇蜂俊鎭?);
/*     */     }
/*     */     
/*  55 */     return querys(aae002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ad41DTO> querys(String aae002) {
/*  64 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  66 */     String sql = "select to_char(nvl((select max(eac121) from ad41),0)+rownum) RM, (select eac014 from aa70 where aae008=x.aae008) eac014,(select eae047 from aa70 where aae008=x.aae008) eae047, (select eaz049 from aa70 where aae008=x.aae008) eaz049,x.aae019,x.xm from  (select 11 xm,a.aae008, (sum(decode(sign(to_number(c.aic161)-20),-1,0,decode(c.aic161,'60',0,'61',0,decode(b.aaa036,'101332',0,'101449',0,'102064',0,'102065',0,'101131',0,'101132',0,'101345',0,b.aae019))))+  sum(decode(b.aaa036,'101332',b.aae019,0))+  sum(decode(sign(to_number(c.aic161)-20),-1,decode(b.aaa036,'101448',b.aae019,'102018',b.aae019,'101118',b.aae019,'101008',b.aae019,'101010',b.aae019,'101108',b.aae019,'101121',b.aae019,'101445',b.aae019,'101446',b.aae019,'101343',b.aae019,'101339',b.aae019,0),0))) aae019  from ac82 a,ac83 b,ic10 c  where a.eae003 in ('10','13','16') and a.eaz047=b.eaz047 and a.aae145='11' and a.aac001=c.aac001 and a.eae003=c.aae140 and a.aae002='" + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  73 */       aae002 + "' group by a.aae008 " + 
/*  74 */       " union all " + 
/*  75 */       " select 12 xm,a.aae008, " + 
/*  76 */       " sum(decode(c.aic161,'60',b.aae019,0)) aae019 " + 
/*  77 */       " from ac82 a,ac83 b,ic10 c " + 
/*  78 */       " where a.eae003 in ('10','13','16') and a.eaz047=b.eaz047 and a.aae145='11' and a.aac001=c.aac001 and a.eae003=c.aae140 and a.aae002='" + aae002 + "' group by a.aae008 " + 
/*  79 */       " union all " + 
/*  80 */       " select 13 xm,a.aae008," + 
/*  81 */       " sum(decode(c.aic161,'61',b.aae019,0)) aae019 " + 
/*  82 */       " from ac82 a,ac83 b,ic10 c " + 
/*  83 */       " where a.eae003 in ('10','13','16') and a.eaz047=b.eaz047 and a.aae145='11' and a.aac001=c.aac001 and a.eae003=c.aae140 and a.aae002='" + aae002 + "' group by a.aae008 " + 
/*  84 */       " union all " + 
/*  85 */       " select 15 xm,a.aae008," + 
/*  86 */       " sum(decode(sign(to_number(c.aic161)-20),-1,decode(b.aaa036,'101448',0,'102018',0,'101118',0,'101008',0,'101010',0,'101108',0,'101121',0,'101445',0,'101446',0,'101343',0,'101339',0,'101332',0,'101449',0,'102064',0,'102065',0,'101131',0,'101132',0,'101345',0,b.aae019),0)) aae019" + 
/*  87 */       " from ac82 a,ac83 b,ic10 c " + 
/*  88 */       " where a.eae003 in ('10','13','16') and a.eaz047=b.eaz047 and a.aae145='11' and a.aac001=c.aac001 and a.eae003=c.aae140 and a.aae002='" + aae002 + "' group by a.aae008 " + 
/*  89 */       " union all " + 
/*  90 */       " select 17 xm,a.aae008," + 
/*  91 */       " sum(decode(b.aaa036,'101449',b.aae019,0)) aae019" + 
/*  92 */       " from ac82 a,ac83 b,ic10 c " + 
/*  93 */       " where a.eae003 in ('10','13','16') and a.eaz047=b.eaz047 and a.aae145='11' and a.aac001=c.aac001 and a.eae003=c.aae140 and a.aae002='" + aae002 + "' group by a.aae008 " + 
/*  94 */       " union all " + 
/*  95 */       " select 18 xm,a.aae008," + 
/*  96 */       " sum(decode(b.aaa036,'102064',b.aae019,'102065',b.aae019,'101131',b.aae019,'101132',b.aae019,'101345',b.aae019,0)) aae019" + 
/*  97 */       " from ac82 a,ac83 b,ic10 c " + 
/*  98 */       " where a.eae003 in ('10','13','16') and a.eaz047=b.eaz047 and a.aae145='11' and a.aac001=c.aac001 and a.eae003=c.aae140 and a.aae002='" + aae002 + "' group by a.aae008 ) x order by x.xm,RM";
/*  99 */     SQLQuery sQLQuery = sess.createSQLQuery(sql);
/* 100 */     List<Object[]> list = sQLQuery.list();
/* 101 */     List<Ad41DTO> list_ret = new ArrayList<Ad41DTO>();
/*     */     
/* 103 */     for (int i = 0; i < list.size(); i++) {
/* 104 */       Ad41DTO ad41dto = new Ad41DTO();
/* 105 */       ad41dto.setEac121(Long.valueOf(String.valueOf(((Object[])list.get(i))[0])));
/* 106 */       ad41dto.setEad210(Double.valueOf(String.valueOf(((Object[])list.get(i))[4])));
/* 107 */       ad41dto.setEaz049(String.valueOf(String.valueOf(((Object[])list.get(i))[3])));
/* 108 */       ad41dto.setAae009(String.valueOf(String.valueOf(((Object[])list.get(i))[2])));
/* 109 */       ad41dto.setAae010(String.valueOf(String.valueOf(((Object[])list.get(i))[1])));
/* 110 */       ad41dto.setEad208(String.valueOf(String.valueOf(((Object[])list.get(i))[5])));
/* 111 */       ad41dto.setEad209("1");
/* 112 */       ad41dto.setAaa121("D10041");
/* 113 */       list_ret.add(ad41dto);
/*     */     } 
/*     */     
/* 116 */     return list_ret;
/*     */   }
/*     */   
/*     */   public List<Ad41DTO> selectChange(String aae002) throws AppException {
/* 120 */     HBSession sess = HBUtil.getHBSession();
/* 121 */     String hql = " from Ad41 a where a.eac064='" + aae002 + "' and a.aae140 in ('11','12','13','14','15','16','17','18')";
/* 122 */     Query query = sess.createQuery(hql);
/* 123 */     List<Ad41> lists = query.list();
/* 124 */     List<Ad41DTO> ad41list = new ArrayList<Ad41DTO>();
/* 125 */     for (int i = 0; i < lists.size(); i++) {
/* 126 */       Ad41DTO dto = new Ad41DTO();
/* 127 */       CopyIgnoreProperty.copy(lists.get(i), dto);
/* 128 */       ad41list.add(dto);
/*     */     } 
/*     */     
/* 131 */     return ad41list;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 136 */     HBSession sess = HBUtil.getHBSession();
/* 137 */     SysCal syscal = new SysCal();
/* 138 */     String sql = "delete from AD40 a where a.aaz308='" + this.dto.getAaz308();
/* 139 */     SQLQuery sQLQuery = sess.createSQLQuery(sql);
/* 140 */     JSONArray jList = JSONArray.fromObject(this.dto.getBenefitListData());
/* 141 */     for (int i = 0; i < jList.size(); i++) {
/* 142 */       JSONObject jObj = jList.getJSONObject(i);
/* 143 */       Ad40 ad40 = new Ad40();
/* 144 */       CopyIgnoreProperty.copy(this.dto, ad40);
/* 145 */       ad40.setAae140(jObj.getString("aae140"));
/* 146 */       ad40.setEad209(jObj.getString("ead209"));
/* 147 */       ad40.setEac121(Long.valueOf(jObj.getLong("eac121")));
/* 148 */       ad40.setEad207(jObj.getString("ead207"));
/* 149 */       ad40.setEad208(jObj.getString("ead208"));
/* 150 */       ad40.setEaz049(jObj.getString("eaz049"));
/* 151 */       ad40.setAae010(jObj.getString("aae010"));
/* 152 */       ad40.setAae009(jObj.getString("aae009"));
/* 153 */       ad40.setEad210(Double.valueOf(jObj.getDouble("ead210")));
/* 154 */       if (jObj.containsKey("ead211") && !jObj.getString("ead211").equals("")) {
/* 155 */         ad40.setEad211(Double.valueOf(jObj.getDouble("ead211")));
/*     */       } else {
/* 157 */         ad40.setEad211(new Double(0.0D));
/*     */       } 
/* 159 */       ad40.setAae013(jObj.getString("aae013"));
/* 160 */       ad40.setAaa121(jObj.getString("aaa121"));
/* 161 */       ad40.setEaz137(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAZ137"))));
/* 162 */       ad40.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 163 */       ad40.setAae036(HBUtil.getSysdate());
/* 164 */       sess.save(ad40);
/*     */     } 
/* 166 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 171 */     HBSession sess = HBUtil.getHBSession();
/* 172 */     for (Ad41DTO dto : this.listad41) {
/* 173 */       Ad41 ad41 = new Ad41();
/* 174 */       CopyIgnoreProperty.copy(dto, ad41);
/* 175 */       ad41.setEaz002("1");
/* 176 */       ad41.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 177 */       ad41.setEaz004(HBUtil.getSysdate());
/* 178 */       sess.save(ad41);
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
/* 192 */     HBSession sess = HBUtil.getHBSession();
/* 193 */     String hql = "from Ad40 a where a.aaz308='" + aaz308 + "'";
/* 194 */     Query query = sess.createQuery(hql);
/* 195 */     List<Ad40> list = query.list();
/* 196 */     this.listad41 = new ArrayList<Ad41DTO>();
/* 197 */     for (int i = 0; i < list.size(); i++) {
/* 198 */       Ad41DTO dto = new Ad41DTO();
/* 199 */       CopyIgnoreProperty.copy(list.get(i), dto);
/* 200 */       this.listad41.add(dto);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FinacialPaymentsBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
