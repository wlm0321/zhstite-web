/*     */ package WEB.com.insigma.siis.local.module.landlessmgmt.retirebenefitterminate;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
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
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.RetireBenefitTerminateBS;
/*     */ import com.insigma.siis.local.module.landlessmgmt.retirebenefitterminate.RetireBenefitTerminateFormDTO;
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
/*     */ public class RetireBenefitTerminateVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/*  38 */     RetireBenefitTerminateBS benefitTerminateBS = new RetireBenefitTerminateBS();
/*  39 */     benefitTerminateBS.checkJoinInsurance(aac001);
/*     */     
/*  41 */     return benefitTerminateBS.loadBasicMessage(aac001);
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
/*     */   public BenefitTerminateDTO calculateBenefit(Long aac001, Long aaz159, Long eac061) throws AppException {
/*  55 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/*  56 */     benefitChangedDTO.setAac001(aac001);
/*  57 */     benefitChangedDTO.setAaz159(aaz159);
/*  58 */     benefitChangedDTO.setEac061(eac061);
/*     */     
/*  60 */     RetireBenefitTerminateBS benefitTerminateBS = new RetireBenefitTerminateBS();
/*  61 */     return benefitTerminateBS.calculateBenefit(benefitChangedDTO);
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
/*     */   public Long save(RetireBenefitTerminateFormDTO benefitTerminateFormDTO) throws AppException {
/*  77 */     Long aaz002 = BusinessLogBS.initializeBusLog("T10004", "2");
/*     */     
/*  79 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/*     */ 
/*     */     
/*  82 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/*  85 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/*  86 */     BeanUtil.propertyCopy(benefitTerminateFormDTO, benefitChangeDTO);
/*     */     
/*  88 */     benefitChangeDTO.setAaz308(aaz308);
/*  89 */     benefitChangeDTO.setAaz002(aaz002);
/*  90 */     benefitChangeDTO.setAae002(syscal.getPjym());
/*  91 */     benefitChangeDTO.setEae003("13");
/*  92 */     benefitChangeDTO.setEac059("5003");
/*     */     
/*  94 */     RetireBenefitTerminateBS benefitTerminateBS = new RetireBenefitTerminateBS();
/*  95 */     benefitTerminateBS.setBenefitChangeDTO(benefitChangeDTO);
/*     */ 
/*     */     
/*  98 */     BenefitTerminateDTO benefitTerminateSaveDTO = new BenefitTerminateDTO();
/*  99 */     BeanUtil.propertyCopy(benefitTerminateFormDTO, benefitTerminateSaveDTO);
/* 100 */     benefitTerminateSaveDTO.setAaz308(aaz308);
/* 101 */     benefitTerminateSaveDTO.setAaz002(aaz002);
/* 102 */     benefitTerminateSaveDTO.setAae002(syscal.getPjym());
/* 103 */     benefitTerminateSaveDTO.setAae140("13");
/* 104 */     benefitTerminateSaveDTO.setEac070("2");
/*     */     
/* 106 */     benefitTerminateBS.setBenefitTerminateSaveDTO(benefitTerminateSaveDTO);
/*     */ 
/*     */     
/* 109 */     benefitTerminateBS.save();
/*     */ 
/*     */ 
/*     */     
/* 113 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */     
/* 115 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 117 */     BenefitItemDTO benefitItemDTO = null;
/* 118 */     OnceBenefitItemDTO onceBenefitItemDTO = null;
/*     */     
/* 120 */     if (benefitTerminateFormDTO.getEac060().equals("500302")) {
/* 121 */       if (benefitTerminateFormDTO.getEic007().doubleValue() != 0.0D) {
/* 122 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 123 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 124 */         onceBenefitItemDTO.setAaa036("130009");
/* 125 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 126 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 127 */         onceBenefitItemDTO.setAae019(benefitTerminateFormDTO.getEic007());
/* 128 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 129 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 130 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 131 */         onceBenefitItemDTO.setEac063(benefitTerminateFormDTO.getEic007());
/* 132 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       }
/*     */     
/* 135 */     } else if (benefitTerminateFormDTO.getEic007().doubleValue() != 0.0D) {
/* 136 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 137 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 138 */       onceBenefitItemDTO.setAaa036("130004");
/* 139 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 140 */       onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 141 */       onceBenefitItemDTO.setAae019(benefitTerminateFormDTO.getEic007());
/* 142 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 143 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 144 */       onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 145 */       onceBenefitItemDTO.setEac063(benefitTerminateFormDTO.getEic007());
/* 146 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 149 */     if (benefitTerminateFormDTO.getEic007s().doubleValue() != 0.0D) {
/* 150 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 151 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 152 */       onceBenefitItemDTO.setAaa036("130008");
/* 153 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 154 */       onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 155 */       onceBenefitItemDTO.setAae019(benefitTerminateFormDTO.getEic007s());
/* 156 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 157 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 158 */       onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 159 */       onceBenefitItemDTO.setEac063(benefitTerminateFormDTO.getEic007s());
/* 160 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 163 */     if (benefitTerminateFormDTO.getEic015().doubleValue() != 0.0D) {
/*     */       
/* 165 */       List<BenefitItemDTO> items = benefitTerminateBS.queryAnnuitiesItems(benefitTerminateFormDTO.getAac001(), benefitTerminateFormDTO.getEac061());
/*     */       
/* 167 */       for (int i = 0; i < items.size(); i++) {
/* 168 */         OnceBenefitItemDTO onceBenefitItemDTO_old = new OnceBenefitItemDTO();
/* 169 */         onceBenefitItemDTO_old.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 170 */         onceBenefitItemDTO_old.setAaa036(((BenefitItemDTO)items.get(i)).getAaa036());
/*     */         
/* 172 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(((BenefitItemDTO)items.get(i)).getAaa036());
/* 173 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 174 */         onceBenefitItemDTO_old.setAae019(new Double(0.0D));
/* 175 */         onceBenefitItemDTO_old.setAae041(new Long(DateUtil.addMonths(benefitTerminateFormDTO.getEac061().intValue(), 1)));
/*     */         
/* 177 */         onceBenefitItemDTO_old.setAae042(Long.valueOf(Long.parseLong(((BenefitItemDTO)items.get(i)).getAaa037())));
/* 178 */         onceBenefitItemDTO_old.setEac062(new Long(0L));
/* 179 */         onceBenefitItemDTO_old.setEac063(new Double(0.0D));
/* 180 */         onceBenefitList.add(onceBenefitItemDTO_old);
/*     */       } 
/*     */     } 
/*     */     
/* 184 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 185 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 187 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 188 */     BeanUtil.propertyCopy(benefitTerminateSaveDTO, onceBenefitDTO);
/* 189 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 190 */     onceBenefitDTO.setEae003(benefitTerminateSaveDTO.getAae140());
/* 191 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 192 */     onceBenefitEventBS.save();
/*     */     
/* 194 */     AuditManager.addAudit(aaz002);
/* 195 */     PrintManager.addBillPrint("YW02010016", "", "YWRZID " + aaz002, true, 1);
/*     */     
/* 197 */     return aaz002;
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
/* 210 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 242 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\retirebenefitterminate\RetireBenefitTerminateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
