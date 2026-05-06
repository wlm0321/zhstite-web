/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.registerhospital;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.injury.bs.CheckRegDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.EgDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.EgressHospitalizeDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.RegisterhospitalBS;
/*     */ import com.insigma.siis.local.business.injury.bs.RetCodeDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc42;
/*     */ import java.sql.SQLException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RegisterhospitalVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   private Long aaz308;
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  27 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*  47 */       BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*  48 */     } catch (Exception e) {
/*  49 */       throw new AppException("瀹℃牳鍑洪敊", e);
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
/*     */   public Long save(EgressHospitalizeDTO ehDTO) throws AppException {
/*  62 */     Long aaz267 = null;
/*  63 */     RegisterhospitalBS eBS = new RegisterhospitalBS();
/*  64 */     if (ehDTO.getFlag().equals("2")) {
/*  65 */       eBS.goBack(ehDTO);
/*     */     } else {
/*  67 */       BusinessLogDTO logDto = new BusinessLogDTO();
/*  68 */       logDto.setAaa121("L10016");
/*     */       try {
/*  70 */         this.aaz002 = BusinessLogBS.initializeBusLog("L10016", "2");
/*  71 */         this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "KC41");
/*  72 */       } catch (Exception e) {
/*  73 */         throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */       } 
/*     */       
/*  76 */       ehDTO.setAaz002(this.aaz002);
/*  77 */       ehDTO.setAaz308(this.aaz308);
/*  78 */       if (ehDTO.getAaz267() != null) {
/*  79 */         eBS.goBack(ehDTO);
/*     */       }
/*  81 */       aaz267 = eBS.saveInfo1(ehDTO);
/*     */     } 
/*     */     
/*  84 */     return aaz267;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EgDTO checkMsg(Long aac001, String aae140) throws AppException, SQLException {
/*  92 */     RegisterhospitalBS prrbs = new RegisterhospitalBS();
/*  93 */     return prrbs.isTheBody(aac001, aae140);
/*     */   }
/*     */   
/*     */   public Kc42 getKc20(Long aaz267) {
/*  97 */     RegisterhospitalBS prrbs = new RegisterhospitalBS();
/*  98 */     return prrbs.getKc20(aaz267);
/*     */   }
/*     */   
/*     */   public RetCodeDTO checkPatRelReg(CheckRegDTO chrDTO) throws AppException {
/* 102 */     RegisterhospitalBS ehbs = new RegisterhospitalBS();
/* 103 */     return ehbs.checkPatRelReg(chrDTO);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\registerhospital\RegisterhospitalVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
