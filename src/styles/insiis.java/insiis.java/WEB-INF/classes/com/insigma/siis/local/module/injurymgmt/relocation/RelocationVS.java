/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.relocation;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.injury.bs.CheckRegDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.HisPatientRelocatedDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.PatientRelocatedRegDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.RelocationBS;
/*     */ import com.insigma.siis.local.business.injury.bs.RetCodeDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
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
/*     */ public class RelocationVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   private Long aaz308;
/*     */   
/*     */   public void doSave(PatientRelocatedRegDTO prrdto) throws AppException {
/*  34 */     RelocationBS prrbs = new RelocationBS();
/*  35 */     if (prrdto.getFlag().equals("1")) {
/*  36 */       prrbs.goBack(prrdto);
/*     */     } else {
/*  38 */       BusinessLogDTO logDto = new BusinessLogDTO();
/*  39 */       logDto.setAaa121("K10010");
/*     */       try {
/*  41 */         this.aaz002 = BusinessLogBS.initializeBusLog("L10015", "2");
/*  42 */         this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "KC41");
/*  43 */       } catch (Exception e) {
/*  44 */         throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */       } 
/*  46 */       prrdto.setAaz002(this.aaz002);
/*  47 */       prrdto.setAaz308(this.aaz308);
/*  48 */       if (prrdto.getAaz267() != null) {
/*  49 */         prrbs.invalidRegister(prrdto.getAaz267());
/*     */       }
/*  51 */       prrbs.doSave(prrdto);
/*  52 */       AuditManager.addAudit(this.aaz002);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  62 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*  82 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */     }
/*  84 */     catch (Exception e) {
/*  85 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public Kc41 isTheBody(PatientRelocatedRegDTO prrdto) throws AppException {
/*  90 */     RelocationBS prrbs = new RelocationBS();
/*  91 */     return prrbs.isTheBody(prrdto);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List getKc48(PatientRelocatedRegDTO prrdto) throws AppException {
/*  97 */     RelocationBS prrbs = new RelocationBS();
/*  98 */     return prrbs.getKc48(prrdto);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public HisPatientRelocatedDTO getHisPatientInfo(Long aac001) throws AppException {
/* 104 */     RelocationBS prrbs = new RelocationBS();
/* 105 */     return prrbs.getHisPatientInfo(aac001);
/*     */   }
/*     */   public RetCodeDTO checkPatRelReg(CheckRegDTO chrDTO) throws AppException {
/* 108 */     RelocationBS prrbs = new RelocationBS();
/* 109 */     return prrbs.checkPatRelReg(chrDTO);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\relocation\RelocationVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
