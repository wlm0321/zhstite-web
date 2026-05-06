/*     */ package WEB.com.insigma.siis.local.module.financemgmt.jgmedfundtransinreg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.finance.bs.FundTransInRegEventBS;
/*     */ import com.insigma.siis.local.business.finance.bs.FundTransinAlterDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.MedFundTransInRegEventBS;
/*     */ import com.insigma.siis.local.business.finance.bs.PublicDefrayal;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class JgMedFundTransinRegVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void save(FundTransinAlterDTO dto) throws AppException {
/*  39 */     Long aaz002 = null;
/*  40 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  41 */     logDto.setAaa121(dto.getAaa121());
/*     */ 
/*     */     
/*  44 */     aaz002 = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/*  45 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AD61");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  50 */     List<FundTransinAlterDTO> list = new ArrayList<FundTransinAlterDTO>();
/*  51 */     JSONArray jList = JSONArray.fromObject(dto.getAd55ListData());
/*  52 */     for (int i = 0; i < jList.size(); i++) {
/*  53 */       JSONObject jObj = jList.getJSONObject(i);
/*  54 */       FundTransinAlterDTO ad62dto = new FundTransinAlterDTO();
/*  55 */       ad62dto.setEad137(Long.valueOf(jObj.getLong("ead137")));
/*  56 */       ad62dto.setAac003(jObj.getString("aac003"));
/*  57 */       ad62dto.setAaa157(jObj.getString("aaa157"));
/*  58 */       ad62dto.setAae135(jObj.getString("aae135"));
/*  59 */       ad62dto.setEad041(jObj.getDouble("ead041"));
/*  60 */       list.add(ad62dto);
/*     */     } 
/*  62 */     FundTransinAlterDTO ad61Dto = new FundTransinAlterDTO();
/*  63 */     ad61Dto.setAaa121(dto.getAaa121());
/*  64 */     ad61Dto.setEad134(dto.getEad134());
/*  65 */     ad61Dto.setEad041(dto.getEad041());
/*  66 */     ad61Dto.setEad014(dto.getEad014());
/*  67 */     ad61Dto.setEad138(dto.getEad138());
/*  68 */     ad61Dto.setEad131(dto.getEad131());
/*  69 */     ad61Dto.setAaz002(aaz002);
/*  70 */     MedFundTransInRegEventBS fbs = new MedFundTransInRegEventBS();
/*  71 */     fbs.setFundTransInfoList(list);
/*  72 */     fbs.setFundTransinInfoDto(ad61Dto);
/*  73 */     fbs.setAaz308(aaz308);
/*  74 */     fbs.save();
/*     */     
/*  76 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  86 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*     */     try {
/* 110 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */     }
/* 112 */     catch (Exception e) {
/* 113 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getCommunityBulwarkAccount(String aaa121) throws AppException {
/* 124 */     return (new PublicDefrayal()).getCommunityBulwarkAccount(aaa121);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getDataDictionary(String aae140) throws AppException {
/* 134 */     return (new FundTransInRegEventBS()).getDataDictionary(aae140);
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
/*     */   public boolean repeatcheck(String parm, String aac003, Double ead041) throws AppException {
/* 146 */     return (new FundTransInRegEventBS()).checkdetails(parm, aac003, ead041);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\jgmedfundtransinreg\JgMedFundTransinRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
