/*     */ package WEB.com.insigma.siis.local.module.financemgmt.oldagetransimport;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.finance.bs.FundTransInRegEventBS;
/*     */ import com.insigma.siis.local.business.finance.bs.OldAgeTransImportBS;
/*     */ import com.insigma.siis.local.business.finance.bs.PublicDefrayal;
/*     */ import com.insigma.siis.local.module.financemgmt.oldagetransimport.OldAgeTransImportDTO;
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
/*     */ public class OldAgeTransImportVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<OldAgeTransImportDTO> checkAccountInfoIsRight(String info) {
/*  37 */     List<OldAgeTransImportDTO> items = new ArrayList<OldAgeTransImportDTO>();
/*  38 */     JSONArray jList = JSONArray.fromObject(info);
/*     */     
/*  40 */     for (int i = 0; i < jList.size(); i++) {
/*  41 */       JSONObject jObj = jList.getJSONObject(i);
/*  42 */       OldAgeTransImportDTO dto = new OldAgeTransImportDTO();
/*     */       
/*  44 */       if (jObj.containsKey("ead131")) {
/*  45 */         dto.setEad131(jObj.getString("ead131"));
/*     */       }
/*  47 */       if (jObj.containsKey("ead138")) {
/*  48 */         dto.setEad138(jObj.getString("ead138"));
/*     */       }
/*  50 */       if (jObj.containsKey("aae013")) {
/*  51 */         dto.setAae013(jObj.getString("aae013"));
/*     */       }
/*  53 */       if (jObj.containsKey("ead041")) {
/*  54 */         dto.setEad041(Double.valueOf(jObj.getDouble("ead041")));
/*     */       }
/*  56 */       items.add(dto);
/*     */     } 
/*  58 */     OldAgeTransImportBS oldAgeTransImportBS = new OldAgeTransImportBS();
/*  59 */     return oldAgeTransImportBS.checkAccountInfoIsRight(items);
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
/*     */   public void save(OldAgeTransImportDTO dto) throws AppException {
/*  74 */     Long aaz002 = null;
/*  75 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  76 */     logDto.setAaa121(dto.getAaa121());
/*     */     
/*     */     try {
/*  79 */       aaz002 = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/*  80 */     } catch (Exception e) {
/*  81 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*     */     
/*  84 */     dto.setAaz002(aaz002);
/*  85 */     OldAgeTransImportBS fbs = new OldAgeTransImportBS();
/*  86 */     fbs.save(dto);
/*     */ 
/*     */     
/*  89 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 100 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*     */     try {
/* 125 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */     }
/* 127 */     catch (Exception e) {
/* 128 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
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
/*     */   public List<KeyAndValueDTO<Long, String>> getCommunityBulwarkAccount(String aaa121) throws AppException {
/* 141 */     return (new PublicDefrayal()).getCommunityBulwarkAccount(aaa121);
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
/*     */   public List<KeyAndValueDTO<String, String>> getDataDictionary(String aae140) throws AppException {
/* 154 */     return (new FundTransInRegEventBS()).getDataDictionary(aae140);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\oldagetransimport\OldAgeTransImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
