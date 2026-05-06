/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.enterbenefitreg1;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.Enterbenefitreg1BS;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterbenefitregDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.enterbenefitreg1.EnterbenefitregFormDTO1;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Enterbenefitreg1VS
/*     */   extends VSSupport
/*     */ {
/*     */   public void save(EnterbenefitregFormDTO1 enterbenefitregFormDTO) throws AppException {
/*  34 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10022", "2");
/*     */     
/*  36 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC09");
/*     */     
/*  38 */     SysCal syscal = new SysCal();
/*     */     
/*  40 */     AcceptConfirmDTO saveDTO = new AcceptConfirmDTO();
/*  41 */     BeanUtil.propertyCopy(enterbenefitregFormDTO, saveDTO);
/*  42 */     saveDTO.setAaz308(aaz308);
/*  43 */     saveDTO.setAaz002(aaz002);
/*  44 */     saveDTO.setAae002(syscal.getPyym());
/*  45 */     saveDTO.setAac001(enterbenefitregFormDTO.getAac001());
/*     */     
/*  47 */     PeopleInsuranceDTO personelDto = (new PersonnelCollectBS()).getPersonInsureInfoByStatus(enterbenefitregFormDTO.getAac001(), "16");
/*  48 */     saveDTO.setAae199(enterbenefitregFormDTO.getAaz001());
/*  49 */     saveDTO.setAaz159(personelDto.getAaz159());
/*  50 */     saveDTO.setAae140("16");
/*  51 */     saveDTO.setAic161("61");
/*  52 */     saveDTO.setAic162(DateUtil.parseDate(enterbenefitregFormDTO.getAic162()));
/*  53 */     saveDTO.setEie001("0");
/*  54 */     saveDTO.setEie002("0");
/*  55 */     saveDTO.setEae032("0");
/*  56 */     saveDTO.setEae033("0");
/*  57 */     saveDTO.setAkc021("20");
/*  58 */     saveDTO.setAae200(new Long(0L));
/*  59 */     saveDTO.setAae201(new Long(0L));
/*  60 */     saveDTO.setEae027(new Long(0L));
/*  61 */     saveDTO.setAaa154("000");
/*  62 */     saveDTO.setAaa152("00");
/*  63 */     saveDTO.setAac022(new Long(0L));
/*  64 */     saveDTO.setAae203(new Long(0L));
/*  65 */     saveDTO.setAac019("0");
/*  66 */     saveDTO.setEac065(new Long(0L));
/*  67 */     saveDTO.setAae204(new Long(0L));
/*  68 */     saveDTO.setEkc002(new Long(0L));
/*  69 */     saveDTO.setAic164(new Double(0.0D));
/*  70 */     saveDTO.setAic165(new Double(0.0D));
/*  71 */     saveDTO.setAic166(new Double(0.0D));
/*  72 */     saveDTO.setAic167(new Double(1.0D));
/*  73 */     saveDTO.setEac048("0");
/*  74 */     saveDTO.setEac115("0");
/*  75 */     saveDTO.setEic022(new Long(0L));
/*     */     
/*  77 */     Enterbenefitreg1BS enterbenefitregBS = new Enterbenefitreg1BS();
/*  78 */     enterbenefitregBS.setEnterbenefitregSaveDTO(saveDTO);
/*     */ 
/*     */     
/*  81 */     List<BenefitConfirmItemDTO> items = new ArrayList<BenefitConfirmItemDTO>();
/*  82 */     BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/*  83 */     dto.setAaz308(aaz308);
/*  84 */     dto.setAaa036("161010");
/*  85 */     dto.setAae019(enterbenefitregFormDTO.getEic009());
/*  86 */     items.add(dto);
/*     */     
/*  88 */     enterbenefitregBS.setItems(items);
/*     */     
/*  90 */     enterbenefitregBS.save();
/*     */     
/*  92 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*  93 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */     
/*  95 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/*  96 */     BeanUtil.propertyCopy(saveDTO, onceBenefitDTO);
/*  97 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  98 */     onceBenefitDTO.setEae003("16");
/*  99 */     onceBenefitDTO.setAaz001(saveDTO.getAae199());
/* 100 */     onceBenefitDTO.setEac046(enterbenefitregFormDTO.getEac063());
/* 101 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */     
/* 103 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 104 */     OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 105 */     onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 106 */     onceBenefitItemDTO.setAaa036("161010");
/* 107 */     onceBenefitItemDTO.setAae019(enterbenefitregFormDTO.getEic009());
/* 108 */     onceBenefitItemDTO.setAae041(Long.valueOf(enterbenefitregFormDTO.getEae007()));
/* 109 */     onceBenefitItemDTO.setAae042(null);
/* 110 */     onceBenefitItemDTO.setEac062(enterbenefitregFormDTO.getEac062());
/* 111 */     onceBenefitItemDTO.setEac063(Double.valueOf(Arith.round(Arith.mul(enterbenefitregFormDTO.getEic009().doubleValue(), enterbenefitregFormDTO.getEac062().longValue()), 2)));
/* 112 */     onceBenefitList.add(onceBenefitItemDTO);
/* 113 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 115 */     onceBenefitEventBS.save();
/* 116 */     AuditManager.addAudit(aaz002);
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
/*     */   public EnterbenefitregDTO calculateBenefit1(Long aac001, Double eic009, Long eae007) throws AppException {
/* 128 */     EnterbenefitregDTO enterbenefitregDTO = new EnterbenefitregDTO();
/* 129 */     enterbenefitregDTO.setAac001(aac001);
/* 130 */     enterbenefitregDTO.setEae007(eae007);
/* 131 */     enterbenefitregDTO.setEic009(eic009);
/* 132 */     Enterbenefitreg1BS enterbenefitregBS = new Enterbenefitreg1BS();
/* 133 */     return enterbenefitregBS.calculateBenefit1(enterbenefitregDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 143 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 155 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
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
/*     */   public CompanyInfoDTO basicVerify1(Long aac001) throws AppException {
/* 168 */     PeopleInsuranceDTO personelDto = (new PersonnelCollectBS()).getPersonInsureInfoByStatus(aac001, "16");
/*     */     
/* 170 */     if (!BenefitPublicBS.isUserArea(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001())) {
/* 171 */       throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */     }
/*     */ 
/*     */     
/* 175 */     if (personelDto.getEac070().equals("0"))
/* 176 */       throw new AppException("璇峰厛鍘诲姙鐞嗏€滃湪鑱岃浆閫€浼戔€濅笟鍔?"); 
/* 177 */     if (personelDto.getEac070().equals("2")) {
/* 178 */       throw new AppException("璇ヤ汉鍛樺凡缁忛€€浼戯紝鏃犳硶鍔炵悊!");
/*     */     }
/*     */     
/* 181 */     (new Enterbenefitreg1BS()).checkIsNotAudit1(aac001);
/*     */     
/* 183 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/* 184 */     companyInfoDTO.setAaz001(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001());
/* 185 */     companyInfoDTO.setAac001(aac001);
/* 186 */     Enterbenefitreg1BS enterbenefitregBS = new Enterbenefitreg1BS();
/* 187 */     return enterbenefitregBS.findCompanyCode1(companyInfoDTO);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\enterbenefitreg1\Enterbenefitreg1VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
