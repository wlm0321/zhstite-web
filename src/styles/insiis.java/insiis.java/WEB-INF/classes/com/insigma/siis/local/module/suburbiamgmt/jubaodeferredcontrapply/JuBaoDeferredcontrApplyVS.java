/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.jubaodeferredcontrapply;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa02;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.JuBaoDeferredApplyDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.JuBaoDeferredcontrApplyBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.JuBaoDeferredcontrApplyDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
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
/*     */ public class JuBaoDeferredcontrApplyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public String PaymentOver15Years(Long aac001) throws AppException {
/*  37 */     JuBaoDeferredcontrApplyBS bs = new JuBaoDeferredcontrApplyBS();
/*  38 */     return bs.PaymentOver15Years(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkPersonStatus(Long aac001) throws AppException {
/*  46 */     JuBaoDeferredcontrApplyBS bs = new JuBaoDeferredcontrApplyBS();
/*  47 */     bs.checkPersonStatus(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkPersonCollect(Long aac001) throws AppException {
/*  56 */     JuBaoDeferredcontrApplyBS bs = new JuBaoDeferredcontrApplyBS();
/*  57 */     return bs.checkPersonNowCollect(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getInsureInfo(Long aac001) throws AppException {
/*  66 */     JuBaoDeferredcontrApplyBS bs = new JuBaoDeferredcontrApplyBS();
/*  67 */     return bs.getInsureInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JuBaoDeferredApplyDTO queryCollectInfo(Long aac001, Long aaz159) throws AppException {
/*  78 */     JuBaoDeferredcontrApplyBS bs = new JuBaoDeferredcontrApplyBS();
/*  79 */     return bs.queryCollectInfo(aac001, aaz159);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JuBaoDeferredApplyDTO queryCollectInfo2(Long aac001, Long aaz159) throws AppException {
/*  90 */     JuBaoDeferredcontrApplyBS bs = new JuBaoDeferredcontrApplyBS();
/*  91 */     return bs.queryCollectInfo2(aac001, aaz159);
/*     */   }
/*     */   
/*     */   public List<JuBaoDeferredcontrApplyDTO> calc(Long aac001, Long aaz159, String grid1) throws AppException {
/*  95 */     JuBaoDeferredcontrApplyBS bs = new JuBaoDeferredcontrApplyBS();
/*  96 */     JSONArray jList = JSONArray.fromObject(grid1);
/*     */     
/*  98 */     List<JuBaoDeferredcontrApplyDTO> list = new ArrayList<JuBaoDeferredcontrApplyDTO>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 106 */     HBSession sess = HBUtil.getHBSession();
/* 107 */     Query query_aa02 = sess.createQuery("from Aa02 a where eaa022 = '1783' ");
/* 108 */     List<Aa02> aa02Lst = query_aa02.list();
/* 109 */     Aa02 aa02 = new Aa02();
/* 110 */     Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz159=:aaz159 and a.aae140='12' order by a.aaz157 desc");
/* 111 */     query.setLong("aac001", aac001.longValue());
/* 112 */     query.setLong("aaz159", aaz159.longValue());
/* 113 */     if (query.list().size() < 1) {
/* 114 */       throw new AppException("鏈壘鍒颁汉鍛樺弬淇濅俊鎭紒");
/*     */     }
/* 116 */     Ac20 ac20 = new Ac20();
/* 117 */     ac20 = query.list().get(0);
/*     */     
/* 119 */     for (int i = 0; i < jList.size(); i++) {
/* 120 */       JSONObject jObj = jList.getJSONObject(i);
/* 121 */       boolean checked = jObj.getBoolean("check");
/* 122 */       if (checked) {
/* 123 */         JuBaoDeferredcontrApplyDTO dto = new JuBaoDeferredcontrApplyDTO();
/* 124 */         dto.setAaa115(jObj.getString("aaa115"));
/* 125 */         dto.setAae001(Long.valueOf(jObj.getString("aae001")));
/* 126 */         dto.setAic020(Double.valueOf(jObj.getString("aic020")));
/* 127 */         dto.setEac003(Long.valueOf(jObj.getString("eac003")));
/* 128 */         dto.setAae022(Double.valueOf(Math.floor(dto.getAic020().doubleValue())));
/*     */ 
/*     */         
/* 131 */         if (dto.getAaa115().equals("8") && dto.getAae001().longValue() == DateUtil.sysDateToNum().longValue() / 10000L - 1L)
/*     */         {
/* 133 */           dto.setAae024(Double.valueOf(0.0D));
/*     */         }
/*     */         
/* 136 */         if (dto.getAaa115().equals("4")) {
/*     */           
/* 138 */           dto.setAae022(Double.valueOf(Math.floor(dto.getAic020().doubleValue() * dto.getEac003().longValue())));
/* 139 */           Long aae001 = bs.checkPersonCollect(aac001, aaz159);
/* 140 */           Double aae024 = Double.valueOf(0.0D);
/* 141 */           if (aae001.longValue() == 2009L) {
/* 142 */             YearPolicyParaBS parabs = new YearPolicyParaBS();
/* 143 */             for (int j = 0; j < dto.getEac003().longValue(); j++) {
/*     */ 
/*     */               
/* 146 */               if (dto.getAic020().doubleValue() == 500.0D) {
/* 147 */                 aae024 = Double.valueOf(aae024.doubleValue() + 30.0D);
/*     */               } else {
/* 149 */                 aae024 = Double.valueOf(aae024.doubleValue() + parabs.getYearPolicyPara("1711", Long.valueOf((dto.getAae001().longValue() - j) * 100L + 1L)));
/*     */               } 
/*     */             } 
/*     */           } 
/*     */ 
/*     */           
/* 155 */           dto.setAae024(aae024);
/*     */         } 
/*     */         
/* 158 */         if (aa02Lst.size() > 0) {
/* 159 */           aa02 = aa02Lst.get(0);
/* 160 */           if (ac20.getAaz289().doubleValue() == aa02.getEaa023().doubleValue()) {
/* 161 */             dto.setAae024(Double.valueOf(0.0D));
/* 162 */             dto.setAae022(Double.valueOf(0.0D));
/*     */           } 
/*     */         } 
/* 165 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 168 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(JuBaoDeferredcontrApplyDTO dto) throws AppException {
/* 178 */     JSONArray jList2 = JSONArray.fromObject(dto.getGrid2Data());
/* 179 */     Long aae001 = Long.valueOf(0L);
/* 180 */     for (int i = 0; i < jList2.size(); i++) {
/* 181 */       JSONObject jObj = jList2.getJSONObject(i);
/* 182 */       Long temp = Long.valueOf(jObj.getString("aae001"));
/* 183 */       if (aae001.longValue() == 0L) {
/* 184 */         aae001 = temp;
/*     */       }
/* 186 */       if (aae001.longValue() != 0L && aae001.longValue() < temp.longValue()) {
/* 187 */         aae001 = temp;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 192 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 193 */     List<JuBaoDeferredcontrApplyDTO> list = new ArrayList<JuBaoDeferredcontrApplyDTO>();
/* 194 */     for (int j = 0; j < jList.size(); j++) {
/* 195 */       JSONObject jObj = jList.getJSONObject(j);
/* 196 */       boolean checked = jObj.getBoolean("check");
/* 197 */       if (checked) {
/* 198 */         JuBaoDeferredcontrApplyDTO deferreddto = new JuBaoDeferredcontrApplyDTO();
/* 199 */         deferreddto.setAaa115(jObj.getString("aaa115"));
/* 200 */         deferreddto.setAae001(Long.valueOf(jObj.getString("aae001")));
/* 201 */         deferreddto.setAic020(Double.valueOf(jObj.getString("aic020")));
/* 202 */         deferreddto.setEac003(Long.valueOf(jObj.getString("eac003")));
/* 203 */         deferreddto.setAae022(Double.valueOf(jObj.getString("aae022")));
/* 204 */         deferreddto.setAae024(Double.valueOf(jObj.getString("aae024")));
/* 205 */         list.add(deferreddto);
/*     */       } 
/*     */     } 
/* 208 */     JuBaoDeferredcontrApplyBS bs = new JuBaoDeferredcontrApplyBS();
/* 209 */     bs.checkPersonStatus(dto.getAac001());
/*     */     
/* 211 */     Long aaz002 = BusinessLogBS.initializeBusLog("T20092", "1");
/* 212 */     bs.save(list, dto.getAac001(), dto.getAaz159(), aaz002, aae001);
/* 213 */     AuditManager.addAudit(aaz002);
/* 214 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 223 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\jubaodeferredcontrapply\JuBaoDeferredcontrApplyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
