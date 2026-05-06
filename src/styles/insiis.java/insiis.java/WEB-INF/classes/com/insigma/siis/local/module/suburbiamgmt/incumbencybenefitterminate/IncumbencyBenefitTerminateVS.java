/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.incumbencybenefitterminate;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.SuburbiaAccountDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitTerminateDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.IncumbencyBenefitTerminateBS;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.incumbencybenefitterminate.SuburInBenefitTerminateFormDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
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
/*     */ public class IncumbencyBenefitTerminateVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void basicVerify(Long aac001) throws AppException {
/*  52 */     PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/*  53 */       .getPersonnelInsuranceOne(aac001.longValue(), "12");
/*     */     
/*  55 */     if (!personelDto.getEac070().equals("0")) {
/*  56 */       throw new AppException("璇ヤ汉鍛樺凡鍔炵悊杩囧煄涔″眳姘戝吇鑰侀€€浼?涓嶈兘鍔炵悊鍦ㄨ亴缁堟!");
/*     */     }
/*     */     
/*  59 */     IncumbencyBenefitTerminateBS benefitTerminateBS = new IncumbencyBenefitTerminateBS();
/*  60 */     benefitTerminateBS.checkJoinInsurance(aac001);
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
/*     */   public BenefitTerminateDTO calculateBenefit(Long aac001, Long eac061) throws AppException {
/*  77 */     PersonnelInsuranceDTO personnelInsuranceDTO = new PersonnelInsuranceDTO();
/*  78 */     personnelInsuranceDTO = getAaz159ByAae140(aac001);
/*     */     
/*  80 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/*  81 */     benefitChangedDTO.setAac001(aac001);
/*  82 */     benefitChangedDTO.setAaz159(personnelInsuranceDTO.getAaz159());
/*  83 */     benefitChangedDTO.setAaz159s(personnelInsuranceDTO.getAaz159s());
/*  84 */     benefitChangedDTO.setEac061(eac061);
/*     */ 
/*     */     
/*  87 */     IncumbencyBenefitTerminateBS benefitTerminateBS = new IncumbencyBenefitTerminateBS();
/*  88 */     return benefitTerminateBS.calculateBenefit(benefitChangedDTO);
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
/*     */   public SuburbiaAccountDTO calculBenefit(Long aac001, Long eac061) throws AppException {
/* 102 */     PersonnelInsuranceDTO personnelInsuranceDTO = new PersonnelInsuranceDTO();
/* 103 */     personnelInsuranceDTO = getAaz159ByAae140(aac001);
/*     */     
/* 105 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/* 106 */     benefitChangedDTO.setAac001(aac001);
/* 107 */     benefitChangedDTO.setAaz159(personnelInsuranceDTO.getAaz159());
/* 108 */     benefitChangedDTO.setAaz159s(personnelInsuranceDTO.getAaz159s());
/* 109 */     benefitChangedDTO.setEac061(eac061);
/*     */     
/* 111 */     IncumbencyBenefitTerminateBS benefitTerminateBS = new IncumbencyBenefitTerminateBS();
/* 112 */     return benefitTerminateBS.calcBenefit(benefitChangedDTO);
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
/*     */   public Long save(SuburInBenefitTerminateFormDTO benefitTerminateFormDTO) throws AppException {
/* 126 */     Long aaz002 = BusinessLogBS.initializeBusLog("T20005", "2");
/*     */     
/* 128 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/*     */ 
/*     */     
/* 131 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/* 134 */     PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/* 135 */       .getPersonnelInsuranceOne(benefitTerminateFormDTO.getAac001().longValue(), "12");
/* 136 */     PersonnelInsuranceDTO insuranceDTO = getAaz159ByAae140(benefitTerminateFormDTO.getAac001());
/*     */     
/* 138 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 139 */     BeanUtil.propertyCopy(benefitTerminateFormDTO, benefitChangeDTO);
/*     */     
/* 141 */     benefitChangeDTO.setAaz308(aaz308);
/* 142 */     benefitChangeDTO.setAaz002(aaz002);
/* 143 */     benefitChangeDTO.setAae002(syscal.getPjym());
/* 144 */     benefitChangeDTO.setEae003("12");
/* 145 */     benefitChangeDTO.setEac059("6003");
/* 146 */     benefitChangeDTO.setAaz001(personelDto.getAaz001());
/* 147 */     benefitChangeDTO.setAaz159(insuranceDTO.getAaz159());
/* 148 */     benefitChangeDTO.setAaz159s(insuranceDTO.getAaz159s());
/* 149 */     IncumbencyBenefitTerminateBS benefitTerminateBS = new IncumbencyBenefitTerminateBS();
/* 150 */     benefitTerminateBS.setBenefitChangeDTO(benefitChangeDTO);
/*     */ 
/*     */     
/* 153 */     BenefitTerminateDTO benefitTerminateSaveDTO = new BenefitTerminateDTO();
/* 154 */     BeanUtil.propertyCopy(benefitTerminateFormDTO, benefitTerminateSaveDTO);
/* 155 */     benefitTerminateSaveDTO.setAaz308(aaz308);
/* 156 */     benefitTerminateSaveDTO.setAaz002(aaz002);
/* 157 */     benefitTerminateSaveDTO.setAae002(syscal.getPjym());
/* 158 */     benefitTerminateSaveDTO.setAae140("12");
/* 159 */     benefitTerminateSaveDTO.setEac070("0");
/* 160 */     benefitTerminateSaveDTO.setAaz001(personelDto.getAaz001());
/* 161 */     benefitTerminateSaveDTO.setAaz159(insuranceDTO.getAaz159());
/* 162 */     benefitTerminateSaveDTO.setAaz159s(insuranceDTO.getAaz159s());
/* 163 */     benefitTerminateSaveDTO.setEic015(new Double(0.0D));
/* 164 */     benefitTerminateSaveDTO.setEic005(benefitTerminateFormDTO.getEic007());
/* 165 */     benefitTerminateSaveDTO.setEic006(new Double(0.0D));
/* 166 */     benefitTerminateSaveDTO.setEic009(new Double(0.0D));
/* 167 */     benefitTerminateSaveDTO.setEac046(benefitTerminateFormDTO.getEac046());
/* 168 */     benefitTerminateSaveDTO.setAic249(new Double(0.0D));
/* 169 */     benefitTerminateBS.setBenefitTerminateSaveDTO(benefitTerminateSaveDTO);
/*     */ 
/*     */     
/* 172 */     benefitTerminateBS.save();
/*     */ 
/*     */ 
/*     */     
/* 176 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */     
/* 178 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 180 */     BenefitItemDTO benefitItemDTO = null;
/* 181 */     OnceBenefitItemDTO onceBenefitItemDTO = null;
/*     */     
/* 183 */     if (benefitTerminateFormDTO.getEic007().doubleValue() != 0.0D) {
/* 184 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 185 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 186 */       onceBenefitItemDTO.setAaa036("120004");
/* 187 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 188 */       onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 189 */       onceBenefitItemDTO.setAae019(benefitTerminateFormDTO.getEic007());
/* 190 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 191 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 192 */       onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 193 */       onceBenefitItemDTO.setEac063(benefitTerminateFormDTO.getEic007());
/* 194 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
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
/* 211 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 212 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 214 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 215 */     BeanUtil.propertyCopy(benefitTerminateSaveDTO, onceBenefitDTO);
/* 216 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 217 */     onceBenefitDTO.setEae003(benefitTerminateSaveDTO.getAae140());
/* 218 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 219 */     onceBenefitEventBS.save();
/*     */     
/* 221 */     AuditManager.addAudit(aaz002);
/* 222 */     PrintManager.addBillPrint("YW02010018", "", "YWRZID " + aaz002, true, 1);
/*     */     
/* 224 */     return aaz002;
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
/* 237 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 268 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonnelInsuranceDTO getAaz159ByAae140(Long aac001) throws AppException {
/* 274 */     HBSession session = HBUtil.getHBSession();
/* 275 */     PersonnelInsuranceDTO insuranceDTO = new PersonnelInsuranceDTO();
/* 276 */     Query query = session
/* 277 */       .createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 =:aae140 and a.aac008='1'");
/* 278 */     query.setLong("aac001", aac001.longValue());
/* 279 */     query.setString("aae140", "12");
/* 280 */     List<Ac02> list = query.list();
/* 281 */     if (list.size() < 0) {
/* 282 */       throw new AppException("璇ヤ汉鍛樻病鏈夋甯稿弬淇? + 
/* 283 */           CodeManager.getValueByCode("AAE140", "12") + "闄╃!");
/*     */     }
/* 285 */     Ac02 ac02 = list.get(0);
/* 286 */     insuranceDTO.setAaz159(ac02.getAaz159());
/* 287 */     Query queryList = session
/* 288 */       .createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 ='17' and a.aac008='1'");
/* 289 */     queryList.setLong("aac001", aac001.longValue());
/* 290 */     List<Ac02> Ac02list = queryList.list();
/* 291 */     if (list.size() < 0) {
/* 292 */       throw new AppException("璇ヤ汉鍛樻病鏈夋甯稿弬淇? + 
/* 293 */           CodeManager.getValueByCode("AAE140", "17") + "闄╃!");
/*     */     }
/* 295 */     Ac02 ac = Ac02list.get(0);
/* 296 */     insuranceDTO.setAaz159s(ac.getAaz159());
/* 297 */     return insuranceDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\incumbencybenefitterminate\IncumbencyBenefitTerminateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
