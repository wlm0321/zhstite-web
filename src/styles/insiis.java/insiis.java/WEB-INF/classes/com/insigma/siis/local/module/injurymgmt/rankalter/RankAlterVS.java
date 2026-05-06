/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.rankalter;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.injury.bs.AverageSalaryDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.CalculateBenefitDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryRegEventBS;
/*     */ import com.insigma.siis.local.business.injury.bs.RankAlterBS;
/*     */ import com.insigma.siis.local.business.injury.bs.RankAlterDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.RankAlterSaveDTO;
/*     */ import com.insigma.siis.local.module.injurymgmt.rankalter.RankAlterFormDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class RankAlterVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BankAccountInfoDTO getBankAccountInfo(Long aaz001) throws AppException {
/*  51 */     return BankAccountInfoBS.getBankAccountInfo(aaz001, "230");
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
/*     */   public void checkAlreadyConfirm(Long aaz127) throws AppException {
/*  63 */     RankAlterBS rankAlterBS = new RankAlterBS();
/*  64 */     rankAlterBS.checkAlreadyConfirm(aaz127);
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
/*     */   public RankAlterDTO loadBasicMessage(Long aac001) throws AppException {
/*  78 */     RankAlterBS rankAlterBS = new RankAlterBS();
/*  79 */     RankAlterDTO dto = rankAlterBS.loadBasicMessage(aac001);
/*     */     
/*  81 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/*  82 */     companyInfoDTO.setAaz001(dto.getAaz001());
/*     */     
/*  84 */     InjuryRegEventBS injuryRegEventBS = new InjuryRegEventBS();
/*     */     
/*  86 */     companyInfoDTO = injuryRegEventBS.findCompanyCode(companyInfoDTO);
/*     */     
/*  88 */     dto.setEab001(companyInfoDTO.getAab001());
/*  89 */     dto.setAab004(companyInfoDTO.getAab004());
/*     */     
/*  91 */     return dto;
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
/*     */   public CompanyInfoDTO loadCompanyInfo(Long aaz001) throws AppException {
/* 106 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/* 107 */     companyInfoDTO.setAaz001(aaz001);
/*     */     
/* 109 */     InjuryRegEventBS injuryRegEventBS = new InjuryRegEventBS();
/* 110 */     return injuryRegEventBS.findCompanyCode(companyInfoDTO);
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
/*     */   
/*     */   public AverageSalaryDTO calculateAverageSalary(Long aac001, Long aaz001, String alc020) throws AppException {
/* 126 */     int lastMonth = DateUtil.addMonths(DateUtil.getYM(alc020).intValue(), -1);
/*     */     
/* 128 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 129 */     Double salary = personnelCollectBS.getAveragePay(aac001, "30", aaz001, lastMonth, 12);
/*     */     
/* 131 */     Date date = DateUtil.addMonths(DateUtil.parseDate(alc020), 1);
/*     */     
/* 133 */     AverageSalaryDTO averageSalaryDTO = new AverageSalaryDTO();
/* 134 */     averageSalaryDTO.setSalary(Double.valueOf(Arith.round(salary.doubleValue(), 2)));
/* 135 */     averageSalaryDTO.setEae007int(DateUtil.getYM(date));
/* 136 */     return averageSalaryDTO;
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
/*     */   public BenefitConfirmDTO calculateBenefit(Long aac001, Long eae007, Double elc001, String ala040, String alc060, String alc020, String biaoji, String biaoji2) throws AppException {
/* 171 */     CalculateBenefitDTO calculateBenefitDTO = new CalculateBenefitDTO();
/* 172 */     calculateBenefitDTO.setAac001(aac001);
/* 173 */     calculateBenefitDTO.setEae007(eae007);
/* 174 */     calculateBenefitDTO.setElc001(elc001);
/* 175 */     calculateBenefitDTO.setAla040(ala040);
/* 176 */     calculateBenefitDTO.setAlc060(alc060);
/* 177 */     calculateBenefitDTO.setAlc020(alc020.replaceAll("-", "").substring(0, 6));
/*     */ 
/*     */ 
/*     */     
/* 181 */     calculateBenefitDTO.setAla041("04");
/*     */     
/* 183 */     calculateBenefitDTO.setBiaoji(biaoji);
/* 184 */     calculateBenefitDTO.setBiaoji2(biaoji2);
/* 185 */     RankAlterBS rankAlterBS = new RankAlterBS();
/* 186 */     return rankAlterBS.calculateBenefit(calculateBenefitDTO);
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
/*     */   public Long save(RankAlterFormDTO rankAlterFormDTO) throws AppException {
/* 200 */     Long aaz002 = BusinessLogBS.initializeBusLog("L10004", "2");
/*     */     
/* 202 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "LCA1");
/*     */ 
/*     */ 
/*     */     
/* 206 */     PeopleInsuranceDTO dto1 = new PeopleInsuranceDTO();
/* 207 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 208 */     dto1 = personnelCollectBS.getPersonInsureInfo(rankAlterFormDTO.getAac001(), "30");
/* 209 */     if (dto1.getAaz159() == null) {
/* 210 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬鍔犲伐浼や繚闄╋紒");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 216 */     SysCal syscal = new SysCal();
/*     */     
/* 218 */     RankAlterSaveDTO rankAlterSaveDTO = new RankAlterSaveDTO();
/* 219 */     BeanUtil.propertyCopy(rankAlterFormDTO, rankAlterSaveDTO);
/* 220 */     rankAlterSaveDTO.setAaz002(aaz002);
/* 221 */     rankAlterSaveDTO.setAaz308(aaz308);
/* 222 */     rankAlterSaveDTO.setAaz159(dto1.getAaz159());
/*     */     
/* 224 */     if (rankAlterFormDTO.getAlc034s() != null && !rankAlterFormDTO.getAlc034s().trim().equals("")) {
/* 225 */       rankAlterSaveDTO.setAlc034(DateUtil.parseDate(rankAlterFormDTO.getAlc034s()));
/*     */     }
/*     */     
/* 228 */     if (rankAlterFormDTO.getElc013s() != null && !rankAlterFormDTO.getElc013s().trim().equals("")) {
/* 229 */       rankAlterSaveDTO.setElc013(DateUtil.parseDate(rankAlterFormDTO.getElc013s()));
/*     */     }
/*     */     
/* 232 */     rankAlterSaveDTO.setAae002(syscal.getPjym());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 237 */     String ala040 = rankAlterFormDTO.getAla040();
/*     */     
/* 239 */     if (ala040.equals("01") || ala040.equals("02") || ala040.equals("03") || 
/* 240 */       ala040.equals("04")) {
/* 241 */       rankAlterSaveDTO.setEae007(rankAlterFormDTO.getEae007());
/* 242 */       rankAlterSaveDTO.setEae008(rankAlterFormDTO.getEae008());
/*     */     } else {
/* 244 */       rankAlterSaveDTO.setEae007(syscal.getPjym());
/* 245 */       rankAlterSaveDTO.setEae008(syscal.getPjym());
/*     */     } 
/*     */ 
/*     */     
/* 249 */     RankAlterBS rankAlterBS = new RankAlterBS();
/* 250 */     rankAlterBS.setRankAlterSaveDTO(rankAlterSaveDTO);
/*     */ 
/*     */     
/* 253 */     List<BenefitConfirmItemDTO> items = new ArrayList<BenefitConfirmItemDTO>();
/* 254 */     JSONArray jList = JSONArray.fromObject(rankAlterFormDTO.getListData());
/*     */     
/* 256 */     for (int i = 0; i < jList.size(); i++) {
/* 257 */       JSONObject jObj = jList.getJSONObject(i);
/* 258 */       BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/* 259 */       dto.setAaz308(aaz308);
/* 260 */       dto.setAaa036(jObj.getString("aaa036"));
/* 261 */       dto.setAae019(Double.valueOf(jObj.getDouble("aae019")));
/* 262 */       items.add(dto);
/*     */     } 
/*     */     
/* 265 */     rankAlterBS.setItems(items);
/*     */     
/* 267 */     rankAlterBS.save();
/*     */ 
/*     */ 
/*     */     
/* 271 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */     
/* 273 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 275 */     for (int j = 0; j < jList.size(); j++) {
/* 276 */       JSONObject jObj = jList.getJSONObject(j);
/*     */ 
/*     */       
/* 279 */       if (jObj.getDouble("aae019") != 0.0D) {
/*     */ 
/*     */ 
/*     */         
/* 283 */         OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 284 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 285 */         onceBenefitItemDTO.setAaa036(jObj.getString("aaa036"));
/* 286 */         onceBenefitItemDTO.setAae019(Double.valueOf(jObj.getDouble("aae019")));
/* 287 */         if (BenefitPayBS.getFixBenefitItem(jObj.getString("aaa036")).getEae004().equals("0")) {
/*     */           
/* 289 */           onceBenefitItemDTO.setAae041(rankAlterSaveDTO.getEae007());
/* 290 */           onceBenefitItemDTO.setAae042(null);
/* 291 */         } else if (BenefitPayBS.getFixBenefitItem(jObj.getString("aaa036")).getEae004().equals("1")) {
/*     */           
/* 293 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 294 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/*     */         } 
/* 296 */         onceBenefitItemDTO.setEac062(Long.valueOf(jObj.getLong("eac062")));
/* 297 */         onceBenefitItemDTO.setEac063(Double.valueOf(jObj.getDouble("eac063")));
/* 298 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */     } 
/* 301 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 302 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 304 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 305 */     BeanUtil.propertyCopy(rankAlterSaveDTO, onceBenefitDTO);
/* 306 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 307 */     onceBenefitDTO.setEae003("30");
/* 308 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 309 */     onceBenefitEventBS.save();
/*     */     
/* 311 */     AuditManager.addAudit(aaz002);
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
/* 327 */     if (rankAlterFormDTO.getAae145().trim().equals("0"))
/*     */     {
/* 329 */       PrintManager.addBillPrint("YW02010003", "", "YWRZID " + aaz002, true, 1);
/*     */     }
/*     */     
/* 332 */     return aaz002;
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
/* 344 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 370 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\rankalter\RankAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
