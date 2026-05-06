/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad41DTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad40;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad41;
/*     */ import com.insigma.siis.local.common.IEvent;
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
/*     */ public class FinancialPaymentBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private Ad41DTO dto;
/*     */   private List<Ad41DTO> listad41;
/*     */   
/*     */   public List<Ad41DTO> getListad41() {
/*  29 */     return this.listad41;
/*     */   }
/*     */   
/*     */   public void setListad41(List<Ad41DTO> listad41) {
/*  33 */     this.listad41 = listad41;
/*     */   }
/*     */   
/*     */   public Ad41DTO getDto() {
/*  37 */     return this.dto;
/*     */   }
/*     */   
/*     */   public void setDto(Ad41DTO dto) {
/*  41 */     this.dto = dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ad41DTO> query(String aae002) throws AppException {
/*  50 */     HBSession sess = HBUtil.getHBSession();
/*  51 */     String hql = " from Ad41 a where a.eac064='" + aae002 + "' and a.aae140 in ('20','21') order by a.eac121";
/*  52 */     Query query = sess.createQuery(hql);
/*  53 */     List<Ad41> list = query.list();
/*  54 */     if (list.size() > 0) {
/*  55 */       throw new AppException("宸插瓨鍦ㄨ鏈堣储鏀跨洿鎺ユ敮浠樼敵璇蜂俊鎭?);
/*     */     }
/*     */     
/*  58 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ad41DTO> querys(String begin_date, String end_date, String param1) {
/*     */     String sql;
/*  67 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  69 */     if (param1.equals("RTTRMT_NJS")) {
/*  70 */       sql = "select to_char(nvl((select max(eac121) from ad41),0)+rownum), x.ekb003,x.aae044,x.aae008,x.aae009,x.aae010,y.aaa102,(select aaa102 from aa10 where aaa100='EAD209') aaa103s,x.aaa121 from (SELECT c.ead031 ekb003,c.aaa121 aaa121 ,c.aae002 aae002,b.aae044 aae044 ,b.aae008 aae008,b.aae009 aae009,b.aae010 aae010 from kf33 a,kb01 b,ad11 c WHERE a.aaz107=b.aaz107 and a.aae140='20' and a.ead001=c.ead001  and to_char(c.aae036,'yyyymmdd')<='" + 
/*     */ 
/*     */         
/*  73 */         end_date + "' and to_char(c.aae036,'yyyymmdd')>='" + begin_date + 
/*  74 */         "' ) x,aa10 y WHERE y.aaa102='20' and y.aaa100='EAD208' order BY x.aae008";
/*     */     } else {
/*  76 */       sql = "select to_char(nvl((select max(eac121) from ad41),0)+rownum), x.ekb003,x.aae044,x.aae008,x.aae009,x.aae010,y.aaa102,(select aaa102 from aa10 where aaa100='EAD209') aaa103s,x.aaa121  from (select '20' xm,(c.ead031-a.ekb003) ekb003,c.aaa121 aaa121 ,c.aae002 aae002,b.aae044 aae044 ,b.aae008 aae008,b.aae009 aae009,b.aae010 aae010 from kf30 a,kb01 b,ad11 c where a.aaz107=b.aaz107 and a.eke108='20' and aaa121<>'K10068' and a.ead001=c.ead001  and to_char(c.aae036,'yyyymmdd')<='" + 
/*     */         
/*  78 */         end_date + 
/*  79 */         "' and    to_char(c.aae036,'yyyymmdd')>='" + 
/*  80 */         begin_date + 
/*  81 */         "'  union all select '21' xm,a.ekb003 ekb003, c.aaa121 aaa121,c.aae002 aae002, b.aae044 aae044,b.aae008 aae008,b.aae009 aae009,b.aae010 aae010 from kf30 a,kb01 b,ad11 c where a.aaz107=b.aaz107 and a.eke108='20' and a.ead001=c.ead001 and aaa121<>'K10068' and a.ekb003>0 " + 
/*  82 */         " and to_char(c.aae036,'yyyymmdd')<='" + 
/*  83 */         end_date + 
/*  84 */         "' and    to_char(c.aae036,'yyyymmdd')>='" + 
/*  85 */         begin_date + 
/*  86 */         "' ) x,aa10 y where x.xm=y.aaa102 and y.aaa100='EAD208'  order by xm,x.aae008";
/*     */     } 
/*  88 */     SQLQuery sQLQuery = sess.createSQLQuery(sql);
/*  89 */     List<Object[]> list = sQLQuery.list();
/*  90 */     List<Ad41DTO> list_ret = new ArrayList<Ad41DTO>();
/*  91 */     for (int i = 0; i < list.size(); i++) {
/*  92 */       Ad41DTO ad41dto = new Ad41DTO();
/*  93 */       ad41dto.setEac121(Long.valueOf(String.valueOf(((Object[])list.get(i))[0])));
/*  94 */       ad41dto.setEad210(Double.valueOf(String.valueOf(((Object[])list.get(i))[1])));
/*  95 */       ad41dto.setAae013(String.valueOf(String.valueOf(((Object[])list.get(i))[2])));
/*  96 */       ad41dto.setEaz049(String.valueOf(String.valueOf(((Object[])list.get(i))[3])));
/*  97 */       ad41dto.setAae009(String.valueOf(String.valueOf(((Object[])list.get(i))[4])));
/*  98 */       ad41dto.setAae010(String.valueOf(String.valueOf(((Object[])list.get(i))[5])));
/*  99 */       ad41dto.setEad208(String.valueOf(String.valueOf(((Object[])list.get(i))[6])));
/* 100 */       ad41dto.setEad209(String.valueOf(String.valueOf(((Object[])list.get(i))[7])));
/* 101 */       ad41dto.setAaa121(String.valueOf(String.valueOf(((Object[])list.get(i))[8])));
/* 102 */       list_ret.add(ad41dto);
/*     */     } 
/*     */     
/* 105 */     return list_ret;
/*     */   }
/*     */   public List<Ad41DTO> selectChange(String aae002, String param1) throws AppException {
/*     */     String hql;
/* 109 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 111 */     if (param1.equals("RTTRMT_NJS")) {
/* 112 */       hql = " from Ad41 a where a.eac064='" + aae002 + "' and a.aae140 in ('20') and a.aaa121='K10032'  order by a.eaz049";
/*     */     } else {
/* 114 */       hql = " from Ad41 a where a.eac064='" + aae002 + "' and a.aae140 in ('20','21') and a.aaa121<>'K10032' order by a.eaz049";
/*     */     } 
/* 116 */     Query query = sess.createQuery(hql);
/* 117 */     List<Ad41> list = query.list();
/* 118 */     List<Ad41DTO> ad41list = new ArrayList<Ad41DTO>();
/* 119 */     for (int i = 0; i < list.size(); i++) {
/* 120 */       Ad41DTO dto = new Ad41DTO();
/* 121 */       CopyIgnoreProperty.copy(list.get(i), dto);
/* 122 */       ad41list.add(dto);
/*     */     } 
/*     */     
/* 125 */     return ad41list;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 130 */     HBSession sess = HBUtil.getHBSession();
/* 131 */     SysCal syscal = new SysCal();
/*     */     
/* 133 */     JSONArray jList = JSONArray.fromObject(this.dto.getBenefitListData());
/* 134 */     for (int i = 0; i < jList.size(); i++) {
/* 135 */       JSONObject jObj = jList.getJSONObject(i);
/* 136 */       Ad40 ad40 = new Ad40();
/* 137 */       CopyIgnoreProperty.copy(this.dto, ad40);
/* 138 */       ad40.setAae140(jObj.getString("aae140"));
/* 139 */       ad40.setEad209(jObj.getString("ead209"));
/* 140 */       ad40.setEac121(Long.valueOf(jObj.getLong("eac121")));
/* 141 */       ad40.setEad207(jObj.getString("ead207"));
/* 142 */       ad40.setEad208(jObj.getString("ead208"));
/* 143 */       ad40.setEaz049(jObj.getString("eaz049"));
/* 144 */       ad40.setAae010(jObj.getString("aae010"));
/* 145 */       ad40.setAae009(jObj.getString("aae009"));
/* 146 */       ad40.setEad210(Double.valueOf(jObj.getDouble("ead210")));
/* 147 */       if (jObj.containsKey("ead211") && !jObj.getString("ead211").equals("")) {
/* 148 */         ad40.setEad211(Double.valueOf(jObj.getDouble("ead211")));
/*     */       } else {
/* 150 */         ad40.setEad211(new Double(0.0D));
/*     */       } 
/* 152 */       ad40.setAae013(jObj.getString("aae013"));
/* 153 */       ad40.setAaa121(jObj.getString("aaa121"));
/* 154 */       ad40.setEaz137(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAZ137"))));
/* 155 */       ad40.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 156 */       ad40.setAae036(HBUtil.getSysdate());
/* 157 */       sess.save(ad40);
/*     */     } 
/* 159 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 164 */     HBSession sess = HBUtil.getHBSession();
/* 165 */     for (Ad41DTO dto : this.listad41) {
/* 166 */       Ad41 ad41 = new Ad41();
/* 167 */       CopyIgnoreProperty.copy(dto, ad41);
/* 168 */       ad41.setEaz002("1");
/* 169 */       ad41.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 170 */       ad41.setEaz004(HBUtil.getSysdate());
/* 171 */       sess.save(ad41);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 218 */     HBSession sess = HBUtil.getHBSession();
/* 219 */     String hql = "from Ad40 a where a.aaz308='" + aaz308 + "'";
/* 220 */     Query query = sess.createQuery(hql);
/* 221 */     List<Ad40> list = query.list();
/* 222 */     this.listad41 = new ArrayList<Ad41DTO>();
/* 223 */     for (int i = 0; i < list.size(); i++) {
/* 224 */       Ad41DTO dto = new Ad41DTO();
/* 225 */       CopyIgnoreProperty.copy(list.get(i), dto);
/* 226 */       this.listad41.add(dto);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FinancialPaymentBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
