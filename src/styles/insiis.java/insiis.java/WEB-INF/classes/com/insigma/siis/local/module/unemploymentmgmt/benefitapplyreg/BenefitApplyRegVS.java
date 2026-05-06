/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.benefitapplyreg;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.unemployment.bs.BenefitApplyRegBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.BenefitApplyRegDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitApplyRegVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Boolean canApplyReg(Long aac001) throws AppException {
/* 23 */     return (new BenefitApplyRegBS()).canApplyReg(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(BenefitApplyRegDTO benefitApplyRegDTO) throws AppException {
/* 32 */     Long aac001 = benefitApplyRegDTO.getAac001();
/* 33 */     PersonnelInsuranceDTO PIDto = (new PersonnelInsuranceBS()).getPersonnelInsuranceOne(aac001.longValue(), "50");
/* 34 */     Long aaz159 = PIDto.getAaz159();
/* 35 */     Long aaz002 = BusinessLogBS.initializeBusLog("J10011", "2");
/* 36 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "JCA4");
/* 37 */     Long aae002 = (new SysCal()).getOpym();
/* 38 */     List<BenefitApplyRegDTO> benefitApplyRegDTOLst = new ArrayList<BenefitApplyRegDTO>();
/* 39 */     benefitApplyRegDTO.setAae002(aae002);
/* 40 */     benefitApplyRegDTO.setAaz002(aaz002);
/* 41 */     benefitApplyRegDTO.setAaz308(aaz308);
/* 42 */     benefitApplyRegDTO.setAaz159(aaz159);
/* 43 */     benefitApplyRegDTO.setEjc008(Long.valueOf(1L));
/* 44 */     benefitApplyRegDTOLst.add(benefitApplyRegDTO);
/* 45 */     BenefitApplyRegBS bs = new BenefitApplyRegBS();
/* 46 */     bs.setBenefitApplyRegDTOLst(benefitApplyRegDTOLst);
/* 47 */     bs.save();
/* 48 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 56 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\benefitapplyreg\BenefitApplyRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
