/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.benefitpause;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitPauseBS;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitPauseDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryRegEventBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.module.injurymgmt.benefitpause.BenefitPauseFormDTO;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitPauseVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitPauseDTO loadBasicMessage(Long aac001) throws AppException {
/*  39 */     BenefitPauseBS benefitPauseBS = new BenefitPauseBS();
/*  40 */     BenefitPauseDTO dto = benefitPauseBS.loadBasicMessage(aac001);
/*     */     
/*  42 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/*  43 */     companyInfoDTO.setAaz001(dto.getAaz001());
/*     */     
/*  45 */     InjuryRegEventBS injuryRegEventBS = new InjuryRegEventBS();
/*  46 */     companyInfoDTO = injuryRegEventBS.findCompanyCode(companyInfoDTO);
/*     */     
/*  48 */     dto.setAab001(companyInfoDTO.getAab001());
/*  49 */     dto.setAab004(companyInfoDTO.getAab004());
/*     */     
/*  51 */     return dto;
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
/*     */   public void save(BenefitPauseFormDTO benefitPauseFormDTO) throws Exception {
/*  66 */     Long aaz002 = BusinessLogBS.initializeBusLog("L10005", "2");
/*     */     
/*  68 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/*     */ 
/*     */     
/*  71 */     SysCal syscal = new SysCal();
/*     */     
/*  73 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/*  74 */     BeanUtil.propertyCopy(benefitPauseFormDTO, benefitChangeDTO);
/*     */     
/*  76 */     benefitChangeDTO.setAaz308(aaz308);
/*  77 */     benefitChangeDTO.setAaz002(aaz002);
/*  78 */     benefitChangeDTO.setAae002(syscal.getPjym());
/*  79 */     benefitChangeDTO.setEae003("30");
/*  80 */     benefitChangeDTO.setEac059("3001");
/*     */     
/*  82 */     BenefitPauseBS benefitPauseBS = new BenefitPauseBS();
/*  83 */     benefitPauseBS.setBenefitChangeDTO(benefitChangeDTO);
/*     */     
/*  85 */     benefitPauseBS.save();
/*     */     
/*  87 */     YgBS bs = new YgBS();
/*  88 */     YgDTO ygdto = new YgDTO();
/*  89 */     ygdto.setAaa121("L10005");
/*  90 */     ygdto.setAac001(benefitPauseFormDTO.getAac001().toString());
/*  91 */     ygdto.setEae024("0");
/*  92 */     ygdto.setFunctionid("4028c97d16c73c5b0116c7523e7a0002");
/*  93 */     ygdto.setFromdata("0");
/*  94 */     ygdto.setSyncStatus("I");
/*  95 */     ygdto.setSystemid("003");
/*  96 */     bs.jfjlbanli(ygdto);
/*     */ 
/*     */     
/*  99 */     AuditManager.addAudit(aaz002);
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
/* 111 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 149 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\benefitpause\BenefitPauseVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
