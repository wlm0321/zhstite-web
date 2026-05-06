/*     */ package WEB.com.insigma.siis.local.module.dependantmgmt.medicaid;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.dependant.bs.MedicaidBS;
/*     */ import com.insigma.siis.local.business.dependant.bs.MedicaidDTO;
/*     */ import com.insigma.siis.local.module.dependantmgmt.medicaid.MedicaidFormDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class MedicaidVS
/*     */   extends VSSupport {
/*     */   public MedicaidDTO checkStatus(Long aac001, Long aae001) throws AppException {
/*  26 */     MedicaidBS bs = new MedicaidBS();
/*  27 */     return bs.checkStatus(aac001, aae001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedicaidDTO calculateAnnuities(String eac155, Double ekc094) throws AppException {
/*  34 */     MedicaidBS bs = new MedicaidBS();
/*  35 */     return bs.calculateAnnuities(eac155, ekc094);
/*     */   }
/*     */ 
/*     */   
/*     */   public MedicaidDTO eac046find(Long aac001, String eac155, Long aae001) throws AppException {
/*  40 */     MedicaidBS bs = new MedicaidBS();
/*  41 */     return bs.eac046find(aac001, eac155, aae001);
/*     */   }
/*     */ 
/*     */   
/*     */   public MedicaidDTO eac155find(Long aac001) throws AppException {
/*  46 */     MedicaidBS bs = new MedicaidBS();
/*  47 */     return bs.eac155find(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountInfoDTO getBankAccountInfo(Long aaz001) throws AppException {
/*  57 */     return BankAccountInfoBS.getBankAccountInfo(aaz001, "230");
/*     */   }
/*     */   
/*     */   public void save(MedicaidFormDTO medicaidFormDTO) throws AppException {
/*  61 */     SysCal syscal = new SysCal();
/*  62 */     MedicaidDTO dto = new MedicaidDTO();
/*  63 */     Long aaz002 = BusinessLogBS.initializeBusLog("I20007", "2");
/*  64 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICA3");
/*  65 */     Long aae002 = syscal.getPyym();
/*  66 */     BeanUtil.propertyCopy(medicaidFormDTO, dto);
/*  67 */     dto.setAaz002(aaz002);
/*  68 */     dto.setAaz308(aaz308);
/*  69 */     dto.setAae002(aae002);
/*  70 */     MedicaidBS bs = new MedicaidBS();
/*  71 */     bs.setMedicaidDTO(dto);
/*  72 */     bs.save();
/*     */ 
/*     */ 
/*     */     
/*  76 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICA3").longValue();
/*     */     
/*  78 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*  79 */     BenefitItemDTO benefitItemDTO = new BenefitItemDTO();
/*  80 */     OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/*     */ 
/*     */     
/*  83 */     onceBenefitItemDTO.setAaa036("900004");
/*  84 */     onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  85 */     benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/*  86 */     onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/*  87 */     onceBenefitItemDTO.setAae019(medicaidFormDTO.getEac046());
/*  88 */     onceBenefitItemDTO.setAae041(syscal.getPjym());
/*  89 */     onceBenefitItemDTO.setAae042(syscal.getPjym());
/*  90 */     onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/*  91 */     onceBenefitItemDTO.setEac063(medicaidFormDTO.getEac046());
/*  92 */     onceBenefitList.add(onceBenefitItemDTO);
/*     */     
/*  94 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*  95 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 100 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 101 */     BeanUtil.propertyCopy(medicaidFormDTO, onceBenefitDTO);
/* 102 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 103 */     onceBenefitDTO.setEae003("92");
/* 104 */     onceBenefitDTO.setAaz002(aaz002);
/* 105 */     onceBenefitDTO.setAae002(aae002);
/* 106 */     onceBenefitDTO.setAaz159(Long.valueOf(0L));
/* 107 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 108 */     onceBenefitEventBS.save();
/*     */ 
/*     */     
/* 111 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 124 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 136 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\dependantmgmt\medicaid\MedicaidVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
