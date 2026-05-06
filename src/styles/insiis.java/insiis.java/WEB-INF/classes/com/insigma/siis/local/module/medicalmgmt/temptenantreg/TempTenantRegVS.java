/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.temptenantreg;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.CheckRegDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EgressregDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.HisPatientRelocatedDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.RetCodeDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.TempTenantRegBS;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TempTenantRegVS
/*    */   extends VSSupport
/*    */ {
/*    */   private Long aaz002;
/*    */   private Long aaz308;
/*    */   
/*    */   public void doSave(EgressregDTO eDTO) throws AppException {
/* 37 */     TempTenantRegBS egressbs = new TempTenantRegBS();
/* 38 */     if (eDTO.getFlag().equals("1")) {
/* 39 */       egressbs.goBack(eDTO);
/*    */     } else {
/* 41 */       BusinessLogDTO logDto = new BusinessLogDTO();
/* 42 */       logDto.setAaa121("K10015");
/*    */       try {
/* 44 */         this.aaz002 = BusinessLogBS.initializeBusLog("K10015", "2");
/* 45 */         this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "KC41");
/* 46 */       } catch (Exception e) {
/* 47 */         throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */       } 
/* 49 */       eDTO.setAaz002(this.aaz002);
/* 50 */       eDTO.setAaz308(this.aaz308);
/* 51 */       if (eDTO.getAaz267() != null) {
/* 52 */         egressbs.invalidRegister(eDTO.getAaz267());
/*    */       }
/* 54 */       egressbs.doSave(eDTO);
/* 55 */       AuditManager.addAudit(this.aaz002);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public HisPatientRelocatedDTO getEgressregInfo(Long aac001) throws AppException {
/* 62 */     TempTenantRegBS eDTO = new TempTenantRegBS();
/* 63 */     return eDTO.getEgressregInfo(aac001);
/*    */   }
/*    */   
/*    */   public RetCodeDTO checkEgressregReg(CheckRegDTO chrDTO) throws AppException {
/* 67 */     TempTenantRegBS eDTO = new TempTenantRegBS();
/* 68 */     return eDTO.checkEgressReg(chrDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public List getKc48(EgressregDTO prrdto) throws AppException {
/* 74 */     TempTenantRegBS prrbs = new TempTenantRegBS();
/* 75 */     return prrbs.getKc48(prrdto);
/*    */   }
/*    */   public String getEffectAae030(String aae030) throws AppException {
/* 78 */     TempTenantRegBS prrbs = new TempTenantRegBS();
/* 79 */     return prrbs.getEffectAae030(aae030);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\temptenantreg\TempTenantRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
