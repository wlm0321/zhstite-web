/*     */ package WEB.com.insigma.siis.local.module.landlessmgmt.incumbencybenefitterminate;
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
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.BenefitTerminateDTO;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.IncumbencyBenefitTerminateBS;
/*     */ import com.insigma.siis.local.module.landlessmgmt.incumbencybenefitterminate.IncumbencyBenefitTerminateFormDTO;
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
/*  41 */       .getPersonnelInsuranceOne(aac001.longValue(), "13");
/*     */     
/*  43 */     if (!personelDto.getEac070().equals("0")) {
/*  44 */       throw new AppException("璇ヤ汉鍛樺凡鍔炵悊杩囧湡淇濋€€浼?涓嶈兘鍔炵悊鍦ㄨ亴缁堟!");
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
/*  64 */       .getPersonnelInsuranceOne(aac001.longValue(), "13");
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
/*     */   
/*     */   public Long save(IncumbencyBenefitTerminateFormDTO benefitTerminateFormDTO) throws AppException {
/*  88 */     Long aaz002 = BusinessLogBS.initializeBusLog("T10005", "2");
/*     */     
/*  90 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/*     */ 
/*     */     
/*  93 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/*  96 */     PersonnelInsuranceDTO personelDto = (new PersonnelInsuranceBS())
/*  97 */       .getPersonnelInsuranceOne(benefitTerminateFormDTO.getAac001().longValue(), "13");
/*     */ 
/*     */     
/* 100 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 101 */     BeanUtil.propertyCopy(benefitTerminateFormDTO, benefitChangeDTO);
/*     */     
/* 103 */     benefitChangeDTO.setAaz308(aaz308);
/* 104 */     benefitChangeDTO.setAaz002(aaz002);
/* 105 */     benefitChangeDTO.setAae002(syscal.getPjym());
/* 106 */     benefitChangeDTO.setEae003("13");
/* 107 */     benefitChangeDTO.setEac059("5003");
/* 108 */     benefitChangeDTO.setAaz001(personelDto.getAaz001());
/* 109 */     benefitChangeDTO.setAaz159(personelDto.getAaz159());
/*     */     
/* 111 */     IncumbencyBenefitTerminateBS benefitTerminateBS = new IncumbencyBenefitTerminateBS();
/* 112 */     benefitTerminateBS.setBenefitChangeDTO(benefitChangeDTO);
/*     */ 
/*     */     
/* 115 */     BenefitTerminateDTO benefitTerminateSaveDTO = new BenefitTerminateDTO();
/* 116 */     BeanUtil.propertyCopy(benefitTerminateFormDTO, benefitTerminateSaveDTO);
/* 117 */     benefitTerminateSaveDTO.setAaz308(aaz308);
/* 118 */     benefitTerminateSaveDTO.setAaz002(aaz002);
/* 119 */     benefitTerminateSaveDTO.setAae002(syscal.getPjym());
/* 120 */     benefitTerminateSaveDTO.setAae140("13");
/* 121 */     benefitTerminateSaveDTO.setEac070("0");
/* 122 */     benefitTerminateSaveDTO.setAaz001(personelDto.getAaz001());
/* 123 */     benefitTerminateSaveDTO.setAaz159(personelDto.getAaz159());
/* 124 */     benefitTerminateSaveDTO.setEic015(new Double(0.0D));
/* 125 */     benefitTerminateSaveDTO.setEic007(benefitTerminateFormDTO.getEic007());
/* 126 */     benefitTerminateSaveDTO.setEac046(benefitTerminateFormDTO.getEac046());
/*     */     
/* 128 */     benefitTerminateBS.setBenefitTerminateSaveDTO(benefitTerminateSaveDTO);
/*     */ 
/*     */     
/* 131 */     benefitTerminateBS.save();
/*     */ 
/*     */     
/* 134 */     if (!benefitTerminateFormDTO.getEac060().equals("500304")) {
/*     */ 
/*     */       
/* 137 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */       
/* 139 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */       
/* 141 */       BenefitItemDTO benefitItemDTO = null;
/* 142 */       OnceBenefitItemDTO onceBenefitItemDTO = null;
/*     */       
/* 144 */       if (benefitTerminateFormDTO.getEac060().equals("500302")) {
/* 145 */         if (benefitTerminateFormDTO.getEic007().doubleValue() != 0.0D) {
/* 146 */           onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 147 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 148 */           onceBenefitItemDTO.setAaa036("130009");
/* 149 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 150 */           onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 151 */           onceBenefitItemDTO.setAae019(benefitTerminateFormDTO.getEic007());
/* 152 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 153 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 154 */           onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 155 */           onceBenefitItemDTO.setEac063(benefitTerminateFormDTO.getEic007());
/* 156 */           onceBenefitList.add(onceBenefitItemDTO);
/*     */         }
/*     */       
/* 159 */       } else if (benefitTerminateFormDTO.getEic007().doubleValue() != 0.0D) {
/* 160 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 161 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 162 */         onceBenefitItemDTO.setAaa036("130004");
/* 163 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 164 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 165 */         onceBenefitItemDTO.setAae019(benefitTerminateFormDTO.getEic007());
/* 166 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 167 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 168 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 169 */         onceBenefitItemDTO.setEac063(benefitTerminateFormDTO.getEic007());
/* 170 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */ 
/*     */       
/* 174 */       if (benefitTerminateFormDTO.getEic007s().doubleValue() != 0.0D) {
/* 175 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 176 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 177 */         onceBenefitItemDTO.setAaa036("130008");
/* 178 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 179 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 180 */         onceBenefitItemDTO.setAae019(benefitTerminateFormDTO.getEic007s());
/* 181 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 182 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 183 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 184 */         onceBenefitItemDTO.setEac063(benefitTerminateFormDTO.getEic007s());
/* 185 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */ 
/*     */       
/* 189 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 190 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */       
/* 192 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 193 */       BeanUtil.propertyCopy(benefitTerminateSaveDTO, onceBenefitDTO);
/* 194 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 195 */       onceBenefitDTO.setEae003(benefitTerminateSaveDTO.getAae140());
/* 196 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 197 */       onceBenefitEventBS.save();
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 202 */     AuditManager.addAudit(aaz002);
/* 203 */     PrintManager.addBillPrint("YW02010016", "", "YWRZID " + aaz002, true, 1);
/*     */     
/* 205 */     return aaz002;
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
/* 217 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 246 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\incumbencybenefitterminate\IncumbencyBenefitTerminateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
