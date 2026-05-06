/*     */ package WEB.com.insigma.siis.local.module.financemgmt.jgmedfundtransinalter;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad54DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad55DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.FundTransinAlterBS;
/*     */ import com.insigma.siis.local.business.finance.bs.FundTransinAlterDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.MedFundTransinAlterEventBS;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JgMedFundTransinAlterVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<Ad54DTO> getAd54Info(String aaa121, String sd, String ed, Double ead041, String aac003, String aae135, Double ead041new, String ead138) throws AppException {
/*  24 */     return (new FundTransinAlterBS()).getAd54Info(aaa121, sd, ed, ead041, aac003, aae135, ead041new, ead138);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ad55DTO> getAd55Info(Long aaz308) throws AppException {
/*  30 */     return (new FundTransinAlterBS()).getAd55Info(aaz308);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(FundTransinAlterDTO dto) throws AppException {
/*  38 */     Long aaz002 = null;
/*     */     try {
/*  40 */       aaz002 = BusinessLogBS.initializeBusLog("D10011", "1");
/*     */     }
/*  42 */     catch (Exception e) {
/*  43 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  45 */     List<FundTransinAlterDTO> list = new ArrayList<FundTransinAlterDTO>();
/*  46 */     JSONArray jList = JSONArray.fromObject(dto.getAd55ListData());
/*  47 */     for (int i = 0; i < jList.size(); i++) {
/*  48 */       JSONObject jObj = jList.getJSONObject(i);
/*  49 */       FundTransinAlterDTO ad62dto = new FundTransinAlterDTO();
/*  50 */       ad62dto.setEad137(Long.valueOf(jObj.getLong("ead137")));
/*  51 */       ad62dto.setAaz308(Long.valueOf(jObj.getLong("aaz308")));
/*  52 */       ad62dto.setAac003(jObj.getString("aac003"));
/*  53 */       ad62dto.setEad041(jObj.getDouble("ead041"));
/*  54 */       ad62dto.setAaa157(jObj.getString("aaa157"));
/*  55 */       ad62dto.setAae135(jObj.getString("aae135"));
/*  56 */       ad62dto.setEad164(jObj.getString("ead164"));
/*  57 */       list.add(ad62dto);
/*     */     } 
/*  59 */     FundTransinAlterDTO ad61Dto = new FundTransinAlterDTO();
/*  60 */     ad61Dto.setAaa121(dto.getAaa121());
/*  61 */     ad61Dto.setEad134(dto.getEad134());
/*  62 */     ad61Dto.setAaz308(dto.getAaz308_s());
/*  63 */     ad61Dto.setEad041(dto.getEad041Ad54().doubleValue());
/*  64 */     ad61Dto.setEad014(dto.getEad014());
/*  65 */     ad61Dto.setEad138(dto.getEad138());
/*  66 */     ad61Dto.setEad131(dto.getEad131());
/*  67 */     ad61Dto.setAaz002(aaz002);
/*  68 */     MedFundTransinAlterEventBS eventBs = new MedFundTransinAlterEventBS();
/*  69 */     eventBs.setFundTransinInfoDto(ad61Dto);
/*  70 */     eventBs.setFundTransInfoList(list);
/*  71 */     eventBs.save();
/*  72 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  82 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*     */     try {
/* 104 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */     }
/* 106 */     catch (Exception e) {
/* 107 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\jgmedfundtransinalter\JgMedFundTransinAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
