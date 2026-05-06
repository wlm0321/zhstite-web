/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.adis;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.injury.bs.AdisBS;
/*     */ import com.insigma.siis.local.business.injury.bs.AdisDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.AdissDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.MedFeeReimburseBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseItemDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineDetailsDTO;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.module.injurymgmt.adis.AdisFromDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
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
/*     */ public class adisVS
/*     */   extends VSSupport
/*     */ {
/*     */   public AdisDTO query1(Long eaz134) throws AppException {
/*  43 */     AdisDTO dto = new AdisDTO();
/*  44 */     dto.setEaz134(eaz134);
/*  45 */     AdisBS bs = new AdisBS();
/*  46 */     return bs.query1(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedicineDetailsDTO getMedicineById(ExpenseItemDTO eiDTO) throws AppException {
/*  56 */     return (new MedFeeReimburseBS()).getMedicineById(eiDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(AdisFromDTO fromDto) throws Exception {
/*  63 */     HBSession session = HBUtil.getHBSession();
/*  64 */     Long aaz002 = null;
/*  65 */     aaz002 = BusinessLogBS.initializeBusLog("L10027", "2");
/*     */     
/*  67 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "LC35");
/*     */     
/*  69 */     PeopleInsuranceDTO dto1 = new PeopleInsuranceDTO();
/*  70 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/*  71 */     dto1 = personnelCollectBS.getPersonInsureInfo(
/*  72 */         fromDto.getAac001(), "30");
/*  73 */     if (dto1.getAaz159() == null) {
/*  74 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬鍔犲伐浼や繚闄╋紒");
/*     */     }
/*     */     
/*  77 */     SysCal syscal = new SysCal();
/*  78 */     AdissDTO dto = new AdissDTO();
/*  79 */     BeanUtil.propertyCopy(fromDto, dto);
/*  80 */     dto.setAaz002(aaz002);
/*  81 */     dto.setAaz308(aaz308);
/*  82 */     dto.setAaz159(dto1.getAaz159());
/*  83 */     dto.setAae002(syscal.getPyym());
/*  84 */     AdisBS adisbs = new AdisBS();
/*  85 */     adisbs.setAdissdto(dto);
/*  86 */     adisbs.save();
/*     */     
/*  88 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, 
/*  89 */         "ACD1").longValue();
/*  90 */     BenefitItemDTO benefitItemDTO = null;
/*  91 */     OnceBenefitItemDTO onceBenefitItemDTO = null;
/*     */     
/*  93 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*  94 */     onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  95 */     onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  96 */     onceBenefitItemDTO.setAaa036("300004");
/*  97 */     benefitItemDTO = 
/*  98 */       BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/*  99 */     onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 100 */     onceBenefitItemDTO
/* 101 */       .setAae019(dto.getElc007());
/* 102 */     onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 103 */     onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 104 */     onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 105 */     onceBenefitItemDTO
/* 106 */       .setEac063(dto.getElc007());
/* 107 */     onceBenefitList.add(onceBenefitItemDTO);
/* 108 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 109 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */     
/* 112 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 113 */     BeanUtil.propertyCopy(dto, onceBenefitDTO);
/* 114 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 115 */     onceBenefitDTO.setEae003("30");
/* 116 */     onceBenefitDTO.setEac046(fromDto.getElc007());
/* 117 */     onceBenefitDTO.setAae145("21");
/* 118 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 119 */     onceBenefitEventBS.save();
/*     */     
/* 121 */     YgBS bs = new YgBS();
/* 122 */     YgDTO ygdto = new YgDTO();
/* 123 */     ygdto.setAaa121("L10027");
/* 124 */     ygdto.setAac001(fromDto.getAac001().toString());
/* 125 */     ygdto.setEae024("0");
/* 126 */     ygdto.setFunctionid("2f3f459d920ca9504754ea6b171d32fa");
/* 127 */     ygdto.setFromdata("0");
/* 128 */     ygdto.setSyncStatus("I");
/* 129 */     ygdto.setSystemid("003");
/* 130 */     bs.jfjlbanli(ygdto);
/*     */ 
/*     */     
/* 133 */     AuditManager.addAudit(aaz002);
/* 134 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 145 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 186 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\adis\adisVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
