/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.commercialinsurancepay;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.commercialinsurance.bs.ComInsPayBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedReiRegInfDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ReiExpEventBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.RetCodeDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.SearchDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.commercialinsurancepay.AcceptlInfoReturnDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.commercialinsurancepay.AllocateDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.commercialinsurancepay.ComInsPayDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.commercialinsurancepay.TrialResultDTO;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ComInsPayVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<AcceptlInfoReturnDTO> getAcceptInfo(Long aac001) throws AppException {
/*  28 */     ComInsPayBS bs = new ComInsPayBS();
/*  29 */     return bs.getAcceptInfo(aac001);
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
/*     */   public AllocateDTO checkPeople(Long aac001) throws AppException {
/*  41 */     return (new ComInsPayBS()).checkPeople(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void ReimburseDel(RetCodeDTO dto) throws AppException {
/*  50 */     JSONArray jList = JSONArray.fromObject(dto.getInjuryRegListData());
/*  51 */     for (int i = 0; i < jList.size(); i++) {
/*  52 */       JSONObject jo = jList.getJSONObject(i);
/*  53 */       if (jo.get("check") != null && jo.getBoolean("check")) {
/*  54 */         Long aaz227 = Long.valueOf(jo.getLong("aaz227"));
/*  55 */         (new ComInsPayBS()).reimburseDel(aaz227);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public RetCodeDTO getAddress(SearchDTO dto) throws AppException {
/*  61 */     return (new ReiExpEventBS()).getAddress(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedReiRegInfDTO queryQualification(MedReiRegInfDTO mrriDTO) throws AppException {
/*  70 */     return (new ReiExpEventBS()).queryQualification(mrriDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TrialResultDTO trial(ComInsPayDTO cipDTO) throws AppException {
/*  80 */     Long aaz002 = new Long(0L);
/*  81 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KD14");
/*  82 */     cipDTO.setAaz002(aaz002);
/*  83 */     cipDTO.setAaz308(aaz308);
/*  84 */     ComInsPayBS reeBS = new ComInsPayBS();
/*  85 */     reeBS.setCipDTO(cipDTO);
/*  86 */     if (reeBS.repeat()) {
/*  87 */       return reeBS.trial();
/*     */     }
/*  89 */     throw new AppException("璇ュ彂绁ㄥ凡缁忓彈鐞嗘垨缁撶畻杩囷紝涓嶈兘鍐嶆鍙楃悊");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ComInsPayDTO save(ComInsPayDTO cipDTO) throws AppException {
/*     */     ComInsPayDTO cipDTO1;
/* 101 */     Long aaz002 = BusinessLogBS.initializeBusLog("K10202", "2");
/* 102 */     cipDTO.setAaz002(aaz002);
/* 103 */     ComInsPayBS reeBS = new ComInsPayBS();
/* 104 */     reeBS.setCipDTO(cipDTO);
/*     */ 
/*     */     
/* 107 */     if (reeBS.repeatupdate()) {
/* 108 */       cipDTO1 = reeBS.save();
/*     */     } else {
/* 110 */       throw new AppException("璇ュ彂绁ㄥ凡缁忓彈鐞嗘垨缁撶畻杩囷紝涓嶈兘鍐嶆鍙楃悊");
/*     */     } 
/*     */     
/* 113 */     AuditManager.addAudit(aaz002);
/* 114 */     PrintManager.addBillPrint("JX03010070", "", " aaz226 " + cipDTO1.getAaz226(), true, 1);
/* 115 */     return cipDTO1;
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\commercialinsurancepay\ComInsPayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
