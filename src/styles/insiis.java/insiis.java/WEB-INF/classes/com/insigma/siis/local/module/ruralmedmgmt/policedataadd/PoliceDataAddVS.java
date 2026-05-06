/*     */ package WEB.com.insigma.siis.local.module.ruralmedmgmt.policedataadd;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.PoliceDataAddEventBS;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.PoliceDataMaintainBS;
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
/*     */ public class PoliceDataAddVS
/*     */   extends VSSupport
/*     */ {
/*     */   public String checkIdCard(String idCard) throws AppException {
/*  30 */     IdCardManageBS bs = new IdCardManageBS();
/*  31 */     return bs.checkIdCard(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public char getSex(String idCard) throws AppException {
/*  41 */     IdCardManageBS bs = new IdCardManageBS();
/*  42 */     return bs.getSexFromIdCard(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBirthday(String idCard) throws AppException {
/*  52 */     IdCardManageBS bs = new IdCardManageBS();
/*  53 */     return bs.getBirthdayFromIdCard(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkIdCardRepeated(String idCard, Long aae001) throws AppException {
/*  62 */     PoliceDataMaintainBS bs = new PoliceDataMaintainBS();
/*  63 */     return bs.checkIdCardRepeated(idCard, aae001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getEaz077(String eaz076, Long aae001) throws AppException {
/*  73 */     PoliceDataMaintainBS bs = new PoliceDataMaintainBS();
/*  74 */     return bs.getEaz077(eaz076, aae001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(RuralMedInsureDTO rminsDTO) throws AppException {
/*  83 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  84 */     logDto.setAaa121("A20041");
/*     */     
/*  86 */     Long businessID = BusinessLogBS.initializeBusLog("A20041", "1");
/*  87 */     rminsDTO.setBusinessID(businessID);
/*  88 */     PoliceDataAddEventBS bs = new PoliceDataAddEventBS();
/*  89 */     bs.setRminsDTO(rminsDTO);
/*  90 */     bs.save();
/*  91 */     AuditManager.addAudit(businessID);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/*  98 */     BusinessLogBS.eventAudit(businessID, (IEventAudit)new Object(this));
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
/* 111 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmedmgmt\policedataadd\PoliceDataAddVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
