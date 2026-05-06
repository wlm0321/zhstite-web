/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.enterbenefitreg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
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
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterbenefitregBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterbenefitregDTO;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.module.oldagemgmt.enterbenefitreg.EnterbenefitregFormDTO;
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
/*     */ public class EnterbenefitregVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void save(EnterbenefitregFormDTO enterbenefitregFormDTO) throws AppException {
/*  44 */     YgDTO ygdto = new YgDTO();
/*  45 */     ygdto.setAaa121("F12");
/*  46 */     ygdto.setAac001((String)enterbenefitregFormDTO.getAac001());
/*  47 */     ygdto.setFunctionid("1838ec3b712f615c3571bc027901edce");
/*  48 */     ygdto.setSyncStatus("I");
/*  49 */     ygdto.setSystemid("003");
/*  50 */     ygdto.setFromdata("0");
/*  51 */     ygdto.setEae024("0");
/*  52 */     YgBS ygbs = new YgBS();
/*     */ 
/*     */ 
/*     */     
/*  56 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10021", "2");
/*     */     
/*  58 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC09");
/*     */     
/*  60 */     SysCal syscal = new SysCal();
/*     */     
/*  62 */     AcceptConfirmDTO saveDTO = new AcceptConfirmDTO();
/*  63 */     BeanUtil.propertyCopy(enterbenefitregFormDTO, saveDTO);
/*  64 */     saveDTO.setAaz308(aaz308);
/*  65 */     saveDTO.setAaz002(aaz002);
/*  66 */     saveDTO.setAae002(syscal.getPyym());
/*  67 */     saveDTO.setAac001(enterbenefitregFormDTO.getAac001());
/*     */     
/*  69 */     PeopleInsuranceDTO personelDto = (new PersonnelCollectBS()).getPersonInsureInfoByStatus(enterbenefitregFormDTO.getAac001(), "13");
/*  70 */     saveDTO.setAae199(enterbenefitregFormDTO.getAaz001());
/*  71 */     saveDTO.setAaz159(personelDto.getAaz159());
/*  72 */     saveDTO.setAae140("13");
/*  73 */     saveDTO.setAic161("60");
/*  74 */     saveDTO.setAic162(DateUtil.parseDate(enterbenefitregFormDTO.getAic162()));
/*  75 */     saveDTO.setEie001("0");
/*  76 */     saveDTO.setEie002("0");
/*  77 */     saveDTO.setEae032("0");
/*  78 */     saveDTO.setEae033("0");
/*  79 */     saveDTO.setAkc021("20");
/*  80 */     saveDTO.setAae200(new Long(0L));
/*  81 */     saveDTO.setAae201(new Long(0L));
/*  82 */     saveDTO.setEae027(new Long(0L));
/*  83 */     saveDTO.setAaa154("000");
/*  84 */     saveDTO.setAaa152("00");
/*  85 */     saveDTO.setAac022(new Long(0L));
/*  86 */     saveDTO.setAae203(new Long(0L));
/*  87 */     saveDTO.setAac019("0");
/*  88 */     saveDTO.setEac065(new Long(0L));
/*  89 */     saveDTO.setAae204(new Long(0L));
/*  90 */     saveDTO.setEkc002(new Long(0L));
/*  91 */     saveDTO.setAic164(new Double(0.0D));
/*  92 */     saveDTO.setAic165(new Double(0.0D));
/*  93 */     saveDTO.setAic166(new Double(0.0D));
/*  94 */     saveDTO.setAic167(new Double(1.0D));
/*  95 */     saveDTO.setEac048("0");
/*  96 */     saveDTO.setEac115("1");
/*  97 */     saveDTO.setEic022(enterbenefitregFormDTO.getEic020());
/*  98 */     saveDTO.setEic009(Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("73", (new SysCal()).getPjym())));
/*  99 */     EnterbenefitregBS enterbenefitregBS = new EnterbenefitregBS();
/* 100 */     enterbenefitregBS.setEnterbenefitregSaveDTO(saveDTO);
/*     */ 
/*     */     
/* 103 */     List<BenefitConfirmItemDTO> items = new ArrayList<BenefitConfirmItemDTO>();
/* 104 */     BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/* 105 */     dto.setAaz308(aaz308);
/* 106 */     dto.setAaa036("131010");
/* 107 */     dto.setAae019(enterbenefitregFormDTO.getAa());
/*     */     
/* 109 */     items.add(dto);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 116 */     BenefitConfirmItemDTO dto3 = new BenefitConfirmItemDTO();
/* 117 */     dto3.setAaz308(aaz308);
/* 118 */     dto3.setAaa036("139806");
/* 119 */     dto3.setAae019(enterbenefitregFormDTO.getBb());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 124 */     items.add(dto3);
/*     */ 
/*     */     
/* 127 */     enterbenefitregBS.setItems(items);
/*     */     
/* 129 */     enterbenefitregBS.save();
/* 130 */     Long now_time = (new SysCal()).getPyym();
/*     */ 
/*     */     
/* 133 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/* 134 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */     
/* 136 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 137 */     BeanUtil.propertyCopy(saveDTO, onceBenefitDTO);
/* 138 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 139 */     onceBenefitDTO.setEae003("13");
/* 140 */     onceBenefitDTO.setAaz001(saveDTO.getAae199());
/* 141 */     onceBenefitDTO.setEac046(enterbenefitregFormDTO.getEac063());
/* 142 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */     
/* 144 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 145 */     OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 146 */     onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 147 */     onceBenefitItemDTO.setAaa036("131010");
/* 148 */     onceBenefitItemDTO.setAae019(enterbenefitregFormDTO.getAa());
/* 149 */     onceBenefitItemDTO.setAae041(Long.valueOf(enterbenefitregFormDTO.getEae007()));
/* 150 */     onceBenefitItemDTO.setAae042(null);
/* 151 */     onceBenefitItemDTO.setEac062(enterbenefitregFormDTO.getEac062());
/*     */     
/* 153 */     Double eac063 = Double.valueOf(0.0D);
/* 154 */     for (int kssj = Long.valueOf(enterbenefitregFormDTO.getEae007()).intValue(); kssj < now_time.intValue(); kssj = DateUtil.addMonths(kssj, 1)) {
/* 155 */       eac063 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("73", Long.valueOf(kssj)) + eac063.doubleValue());
/*     */     }
/*     */     
/* 158 */     onceBenefitItemDTO.setEac063(eac063);
/*     */     
/* 160 */     onceBenefitList.add(onceBenefitItemDTO);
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
/* 175 */     OnceBenefitItemDTO onceBenefitItemDTO2 = new OnceBenefitItemDTO();
/* 176 */     onceBenefitItemDTO2.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 177 */     onceBenefitItemDTO2.setAaa036("139806");
/* 178 */     onceBenefitItemDTO2.setAae019(enterbenefitregFormDTO.getBb());
/* 179 */     onceBenefitItemDTO2.setAae041(Long.valueOf(enterbenefitregFormDTO.getEae007()));
/* 180 */     onceBenefitItemDTO2.setAae042(null);
/* 181 */     onceBenefitItemDTO2.setEac062(enterbenefitregFormDTO.getEac062());
/* 182 */     eac063 = Double.valueOf(0.0D);
/* 183 */     for (int i = Long.valueOf(enterbenefitregFormDTO.getEae007()).intValue(); i < now_time.intValue(); i = DateUtil.addMonths(i, 1)) {
/* 184 */       eac063 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("81", Long.valueOf(i)) + eac063.doubleValue());
/*     */     }
/*     */     
/* 187 */     onceBenefitItemDTO2.setEac063(eac063);
/* 188 */     onceBenefitList.add(onceBenefitItemDTO2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 198 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 200 */     onceBenefitEventBS.save();
/*     */     
/*     */     try {
/* 203 */       ygbs.jfjlbanli(ygdto);
/* 204 */     } catch (Exception e) {
/* 205 */       throw new AppException(e.getMessage());
/*     */     } 
/* 207 */     AuditManager.addAudit(aaz002);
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
/*     */   public EnterbenefitregDTO calculateBenefit(Long aac001, Double eic009, Long eae007, Double aa, Double bb, Double cc) throws AppException {
/* 219 */     EnterbenefitregDTO enterbenefitregDTO = new EnterbenefitregDTO();
/* 220 */     enterbenefitregDTO.setAac001(aac001);
/* 221 */     enterbenefitregDTO.setEae007(eae007);
/*     */     
/* 223 */     enterbenefitregDTO.setAa(aa);
/* 224 */     enterbenefitregDTO.setBb(bb);
/* 225 */     enterbenefitregDTO.setCc(cc);
/*     */ 
/*     */     
/* 228 */     EnterbenefitregBS enterbenefitregBS = new EnterbenefitregBS();
/* 229 */     return enterbenefitregBS.calculateBenefit(enterbenefitregDTO);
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
/* 240 */     YgDTO ygdto = new YgDTO();
/* 241 */     ygdto.setAaa121("F12");
/*     */     
/* 243 */     ygdto.setFunctionid("7E124E37964F3FC58DEA7BAD65736F66");
/* 244 */     ygdto.setSyncStatus("I");
/* 245 */     ygdto.setSystemid("003");
/* 246 */     ygdto.setFromdata("0");
/* 247 */     ygdto.setEae024("0");
/* 248 */     YgBS ygbs = new YgBS();
/*     */     
/* 250 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this, ygdto));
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
/*     */     try {
/* 282 */       ygbs.jfjlbanjie(ygdto);
/* 283 */       Thread.sleep(2000L);
/* 284 */       ygdto.setFunctionid("F1202");
/* 285 */       ygdto.setAaa121("F1202");
/* 286 */       ygbs.jfjlzhixing(ygdto);
/* 287 */     } catch (Exception e) {
/* 288 */       throw new AppException(e.getMessage());
/*     */     } 
/* 290 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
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
/*     */   public CompanyInfoDTO basicVerify(Long aac001) throws AppException {
/* 305 */     PeopleInsuranceDTO personelDto = (new PersonnelCollectBS()).getPersonInsureInfoByStatus(aac001, "13");
/*     */     
/* 307 */     if (!BenefitPublicBS.isUserArea(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001())) {
/* 308 */       throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */     }
/*     */ 
/*     */     
/* 312 */     if (personelDto.getEac070().equals("0"))
/* 313 */       throw new AppException("璇峰厛鍘诲姙鐞嗏€滃湪鑱岃浆閫€浼戔€濅笟鍔?"); 
/* 314 */     if (personelDto.getEac070().equals("2")) {
/* 315 */       throw new AppException("璇ヤ汉鍛樺凡缁忛€€浼戯紝鏃犳硶鍔炵悊!");
/*     */     }
/*     */     
/* 318 */     (new EnterbenefitregBS()).checkIsNotAudit(aac001);
/*     */     
/* 320 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/* 321 */     companyInfoDTO.setAac001(aac001);
/* 322 */     companyInfoDTO.setAaz001(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001());
/* 323 */     EnterbenefitregBS enterbenefitregBS = new EnterbenefitregBS();
/* 324 */     companyInfoDTO = enterbenefitregBS.findCompanyCode(companyInfoDTO);
/*     */ 
/*     */ 
/*     */     
/* 328 */     return enterbenefitregBS.loadLandFeeList(companyInfoDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountDTO getBankAcc(String aae135) throws AppException {
/* 339 */     return BankAccountPublic.getBankAcc(aae135);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\enterbenefitreg\EnterbenefitregVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
