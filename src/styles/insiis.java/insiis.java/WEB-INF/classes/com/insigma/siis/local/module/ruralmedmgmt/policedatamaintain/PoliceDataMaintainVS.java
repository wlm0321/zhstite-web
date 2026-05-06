/*     */ package WEB.com.insigma.siis.local.module.ruralmedmgmt.policedatamaintain;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.PoliceDataMaintainBS;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.PoliceDataMaintainEventBS;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.List;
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
/*     */ public class PoliceDataMaintainVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<RuralMedInsureDTO> getPoliceData(Long aae001, String eaz088, String aae135, String aac003) throws AppException {
/*  31 */     PoliceDataMaintainBS bs = new PoliceDataMaintainBS();
/*  32 */     return bs.getPoliceData(aae001, eaz088, aae135, aac003);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkIdCard(String idCard) throws AppException {
/*  42 */     IdCardManageBS bs = new IdCardManageBS();
/*  43 */     return bs.checkIdCard(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkIdCardRepeated(String idCard, Long aae001) throws AppException {
/*  53 */     PoliceDataMaintainBS bs = new PoliceDataMaintainBS();
/*  54 */     return bs.checkIdCardRepeated(idCard, aae001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public char getSex(String idCard) throws AppException {
/*  64 */     IdCardManageBS bs = new IdCardManageBS();
/*  65 */     return bs.getSexFromIdCard(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBirthday(String idCard) throws AppException {
/*  75 */     IdCardManageBS bs = new IdCardManageBS();
/*  76 */     return bs.getBirthdayFromIdCard(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getEaz077(String eaz076, Long aae001) throws AppException {
/*  86 */     PoliceDataMaintainBS bs = new PoliceDataMaintainBS();
/*  87 */     return bs.getEaz077(eaz076, aae001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(RuralMedInsureDTO basicinfoDTO) throws AppException {
/*  96 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  97 */     logDto.setAaa121("A20040");
/*     */     
/*  99 */     Long businessID = BusinessLogBS.initializeBusLog("A20040", "1");
/* 100 */     basicinfoDTO.setBusinessID(businessID);
/* 101 */     PoliceDataMaintainEventBS bs = new PoliceDataMaintainEventBS();
/* 102 */     bs.setBasicinfoDTO(basicinfoDTO);
/* 103 */     bs.save();
/* 104 */     AuditManager.addAudit(businessID);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 110 */     BusinessLogBS.eventAudit(businessID, (IEventAudit)new Object(this));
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
/* 123 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmedmgmt\policedatamaintain\PoliceDataMaintainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
