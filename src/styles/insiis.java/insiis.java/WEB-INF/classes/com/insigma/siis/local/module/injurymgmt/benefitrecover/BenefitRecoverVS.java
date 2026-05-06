/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.benefitrecover;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitRecoverBS;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitRecoverDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryRegEventBS;
/*     */ import com.insigma.siis.local.module.injurymgmt.benefitrecover.BenefitRecoverFormDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitRecoverVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitRecoverDTO loadBasicMessage(Long aac001) throws AppException {
/*  29 */     BenefitRecoverBS benefitRecoverBS = new BenefitRecoverBS();
/*  30 */     BenefitRecoverDTO dto = benefitRecoverBS.loadBasicMessage(aac001, null);
/*     */     
/*  32 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/*  33 */     companyInfoDTO.setAaz001(dto.getAaz001());
/*     */     
/*  35 */     InjuryRegEventBS injuryRegEventBS = new InjuryRegEventBS();
/*  36 */     companyInfoDTO = injuryRegEventBS.findCompanyCode(companyInfoDTO);
/*     */     
/*  38 */     dto.setEab001(companyInfoDTO.getAab001());
/*  39 */     dto.setAae044(companyInfoDTO.getAab004());
/*     */     
/*  41 */     return dto;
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
/*     */   public BenefitRecoverDTO calculateBenefit(Long aac001, Long eac061) throws AppException {
/*  55 */     BenefitRecoverBS benefitRecoverBS = new BenefitRecoverBS();
/*  56 */     return benefitRecoverBS.loadBasicMessage(aac001, eac061);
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
/*     */   public void save(BenefitRecoverFormDTO benefitRecoverFormDTO) throws AppException {
/*  71 */     Long aaz002 = BusinessLogBS.initializeBusLog("L10006", "2");
/*     */     
/*  73 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/*     */ 
/*     */     
/*  76 */     SysCal syscal = new SysCal();
/*     */     
/*  78 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/*  79 */     BeanUtil.propertyCopy(benefitRecoverFormDTO, benefitChangeDTO);
/*     */     
/*  81 */     benefitChangeDTO.setAaz308(aaz308);
/*  82 */     benefitChangeDTO.setAaz002(aaz002);
/*  83 */     benefitChangeDTO.setAae002(syscal.getPjym());
/*  84 */     benefitChangeDTO.setEae003("30");
/*  85 */     benefitChangeDTO.setEac059("3002");
/*     */     
/*  87 */     BenefitRecoverBS benefitRecoverBS = new BenefitRecoverBS();
/*  88 */     benefitRecoverBS.setBenefitChangeDTO(benefitChangeDTO);
/*     */     
/*  90 */     benefitRecoverBS.save();
/*     */     
/*  92 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 104 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 112 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\benefitrecover\BenefitRecoverVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
