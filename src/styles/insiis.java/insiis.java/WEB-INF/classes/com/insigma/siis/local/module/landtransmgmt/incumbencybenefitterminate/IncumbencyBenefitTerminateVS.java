/*     */ package WEB.com.insigma.siis.local.module.landtransmgmt.incumbencybenefitterminate;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.BenefitTerminateDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.IncumbencyBenefitTerminateBS;
/*     */ import com.insigma.siis.local.module.landtransmgmt.incumbencybenefitterminate.LandtransIncumbencyTerminateFormDTO;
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
/*     */ 
/*     */ 
/*     */ public class IncumbencyBenefitTerminateVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void basicVerify(Long aac001) throws AppException {
/*  40 */     PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/*  41 */       .getPersonnelInsuranceOne(aac001.longValue(), "15");
/*     */     
/*  43 */     if (!personelDto.getEac070().equals("0")) {
/*  44 */       throw new AppException("璇ヤ汉鍛樺凡鍔炵悊杩囧湡鍦版祦杞€€浼?涓嶈兘鍔炵悊鍦ㄨ亴缁堟!");
/*     */     }
/*     */     
/*  47 */     IncumbencyBenefitTerminateBS benefitTerminateBS = new IncumbencyBenefitTerminateBS();
/*  48 */     benefitTerminateBS.checkJoinInsurance(aac001);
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
/*     */   public BenefitTerminateDTO calculateBenefit(Long aac001, Long eac061) throws AppException {
/*  63 */     PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/*  64 */       .getPersonnelInsuranceOne(aac001.longValue(), "15");
/*     */     
/*  66 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/*  67 */     benefitChangedDTO.setAac001(aac001);
/*  68 */     benefitChangedDTO.setAaz159(personelDto.getAaz159());
/*  69 */     benefitChangedDTO.setEac061(eac061);
/*     */     
/*  71 */     IncumbencyBenefitTerminateBS benefitTerminateBS = new IncumbencyBenefitTerminateBS();
/*  72 */     return benefitTerminateBS.calculateBenefit(benefitChangedDTO);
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
/*     */   public Long save(LandtransIncumbencyTerminateFormDTO benefitTerminateFormDTO) throws AppException {
/*  87 */     Long aaz002 = BusinessLogBS.initializeBusLog("T40005", "2");
/*     */     
/*  89 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/*     */ 
/*     */     
/*  92 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/*  95 */     PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/*  96 */       .getPersonnelInsuranceOne(benefitTerminateFormDTO.getAac001().longValue(), "15");
/*     */ 
/*     */     
/*  99 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 100 */     BeanUtil.propertyCopy(benefitTerminateFormDTO, benefitChangeDTO);
/*     */     
/* 102 */     benefitChangeDTO.setAaz308(aaz308);
/* 103 */     benefitChangeDTO.setAaz002(aaz002);
/* 104 */     benefitChangeDTO.setAae002(syscal.getPjym());
/* 105 */     benefitChangeDTO.setEae003("15");
/* 106 */     benefitChangeDTO.setEac059("7003");
/* 107 */     benefitChangeDTO.setAaz001(personelDto.getAaz001());
/* 108 */     benefitChangeDTO.setAaz159(personelDto.getAaz159());
/*     */     
/* 110 */     IncumbencyBenefitTerminateBS benefitTerminateBS = new IncumbencyBenefitTerminateBS();
/* 111 */     benefitTerminateBS.setBenefitChangeDTO(benefitChangeDTO);
/*     */ 
/*     */     
/* 114 */     BenefitTerminateDTO benefitTerminateSaveDTO = new BenefitTerminateDTO();
/* 115 */     BeanUtil.propertyCopy(benefitTerminateFormDTO, benefitTerminateSaveDTO);
/* 116 */     benefitTerminateSaveDTO.setAaz308(aaz308);
/* 117 */     benefitTerminateSaveDTO.setAaz002(aaz002);
/* 118 */     benefitTerminateSaveDTO.setAae002(syscal.getPjym());
/* 119 */     benefitTerminateSaveDTO.setAae140("15");
/* 120 */     benefitTerminateSaveDTO.setEac070("0");
/* 121 */     benefitTerminateSaveDTO.setAaz001(personelDto.getAaz001());
/* 122 */     benefitTerminateSaveDTO.setAaz159(personelDto.getAaz159());
/* 123 */     benefitTerminateSaveDTO.setEic015(new Double(0.0D));
/* 124 */     benefitTerminateSaveDTO.setEic007(benefitTerminateFormDTO.getEic007());
/* 125 */     benefitTerminateSaveDTO.setEac046(benefitTerminateFormDTO.getEac046());
/*     */     
/* 127 */     benefitTerminateBS.setBenefitTerminateSaveDTO(benefitTerminateSaveDTO);
/*     */ 
/*     */     
/* 130 */     benefitTerminateBS.save();
/*     */ 
/*     */ 
/*     */     
/* 134 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */     
/* 136 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 138 */     BenefitItemDTO benefitItemDTO = null;
/* 139 */     OnceBenefitItemDTO onceBenefitItemDTO = null;
/*     */     
/* 141 */     if (benefitTerminateFormDTO.getEic007().doubleValue() != 0.0D) {
/* 142 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 143 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 144 */       onceBenefitItemDTO.setAaa036("150004");
/* 145 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 146 */       onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 147 */       onceBenefitItemDTO.setAae019(benefitTerminateFormDTO.getEic007());
/* 148 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 149 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 150 */       onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 151 */       onceBenefitItemDTO.setEac063(benefitTerminateFormDTO.getEic007());
/* 152 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 155 */     if (benefitTerminateFormDTO.getEic007s().doubleValue() != 0.0D) {
/* 156 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 157 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 158 */       onceBenefitItemDTO.setAaa036("150008");
/* 159 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 160 */       onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 161 */       onceBenefitItemDTO.setAae019(benefitTerminateFormDTO.getEic007s());
/* 162 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 163 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 164 */       onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 165 */       onceBenefitItemDTO.setEac063(benefitTerminateFormDTO.getEic007s());
/* 166 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 169 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 170 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 172 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 173 */     BeanUtil.propertyCopy(benefitTerminateSaveDTO, onceBenefitDTO);
/* 174 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 175 */     onceBenefitDTO.setEae003(benefitTerminateSaveDTO.getAae140());
/* 176 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 177 */     onceBenefitEventBS.save();
/*     */     
/* 179 */     AuditManager.addAudit(aaz002);
/* 180 */     PrintManager.addBillPrint("YW02010021", "", "YWRZID " + aaz002, true, 1);
/*     */     
/* 182 */     return aaz002;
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
/* 194 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 223 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landtransmgmt\incumbencybenefitterminate\IncumbencyBenefitTerminateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
