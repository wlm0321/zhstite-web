/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.egressreg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.CheckRegDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EgressregBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EgressregDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.HisPatientRelocatedDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.RetCodeDTO;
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
/*     */ public class EgressregVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   private Long aaz308;
/*     */   
/*     */   public void doSave(EgressregDTO eDTO) throws AppException {
/*  69 */     EgressregBS egressbs = new EgressregBS();
/*  70 */     if (eDTO.getFlag().equals("1")) {
/*  71 */       egressbs.goBack(eDTO);
/*     */     } else {
/*  73 */       BusinessLogDTO logDto = new BusinessLogDTO();
/*  74 */       logDto.setAaa121("K10015");
/*     */       try {
/*  76 */         this.aaz002 = BusinessLogBS.initializeBusLog("K10015", "2");
/*  77 */         this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "KC41");
/*  78 */       } catch (Exception e) {
/*  79 */         throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */       } 
/*  81 */       eDTO.setAaz002(this.aaz002);
/*  82 */       eDTO.setAaz308(this.aaz308);
/*  83 */       if (eDTO.getAaz267() != null) {
/*  84 */         egressbs.invalidRegister(eDTO.getAaz267());
/*     */       }
/*  86 */       egressbs.doSave(eDTO);
/*  87 */       AuditManager.addAudit(this.aaz002);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public HisPatientRelocatedDTO getEgressregInfo(Long aac001) throws AppException {
/*  94 */     EgressregBS eDTO = new EgressregBS();
/*  95 */     return eDTO.getEgressregInfo(aac001);
/*     */   }
/*     */   
/*     */   public RetCodeDTO checkEgressregReg(CheckRegDTO chrDTO) throws AppException {
/*  99 */     EgressregBS eDTO = new EgressregBS();
/* 100 */     return eDTO.checkEgressReg(chrDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List getKc48(EgressregDTO prrdto) throws AppException {
/* 106 */     EgressregBS prrbs = new EgressregBS();
/* 107 */     return prrbs.getKc48(prrdto);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\egressreg\EgressregVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
