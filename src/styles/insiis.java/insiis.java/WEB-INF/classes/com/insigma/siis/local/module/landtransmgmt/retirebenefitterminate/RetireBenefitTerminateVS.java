/*     */ package WEB.com.insigma.siis.local.module.landtransmgmt.retirebenefitterminate;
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
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.BenefitTerminateDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.RetireBenefitTerminateBS;
/*     */ import com.insigma.siis.local.module.landtransmgmt.retirebenefitterminate.LandtransRetireTerminateFormDTO;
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
/*     */   public Long save(LandtransRetireTerminateFormDTO benefitTerminateFormDTO) throws AppException {
/*  76 */     Long aaz002 = BusinessLogBS.initializeBusLog("T40004", "2");
/*     */     
/*  78 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/*     */ 
/*     */     
/*  81 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/*  84 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/*  85 */     BeanUtil.propertyCopy(benefitTerminateFormDTO, benefitChangeDTO);
/*     */     
/*  87 */     benefitChangeDTO.setAaz308(aaz308);
/*  88 */     benefitChangeDTO.setAaz002(aaz002);
/*  89 */     benefitChangeDTO.setAae002(syscal.getPjym());
/*  90 */     benefitChangeDTO.setEae003("15");
/*  91 */     benefitChangeDTO.setEac059("7003");
/*     */     
/*  93 */     RetireBenefitTerminateBS benefitTerminateBS = new RetireBenefitTerminateBS();
/*  94 */     benefitTerminateBS.setBenefitChangeDTO(benefitChangeDTO);
/*     */ 
/*     */     
/*  97 */     BenefitTerminateDTO benefitTerminateSaveDTO = new BenefitTerminateDTO();
/*  98 */     BeanUtil.propertyCopy(benefitTerminateFormDTO, benefitTerminateSaveDTO);
/*  99 */     benefitTerminateSaveDTO.setAaz308(aaz308);
/* 100 */     benefitTerminateSaveDTO.setAaz002(aaz002);
/* 101 */     benefitTerminateSaveDTO.setAae002(syscal.getPjym());
/* 102 */     benefitTerminateSaveDTO.setAae140("15");
/* 103 */     benefitTerminateSaveDTO.setEac070("2");
/*     */     
/* 105 */     benefitTerminateBS.setBenefitTerminateSaveDTO(benefitTerminateSaveDTO);
/*     */ 
/*     */     
/* 108 */     benefitTerminateBS.save();
/*     */ 
/*     */ 
/*     */     
/* 112 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */     
/* 114 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 116 */     BenefitItemDTO benefitItemDTO = null;
/* 117 */     OnceBenefitItemDTO onceBenefitItemDTO = null;
/*     */     
/* 119 */     if (benefitTerminateFormDTO.getEic007().doubleValue() != 0.0D) {
/* 120 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 121 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 122 */       onceBenefitItemDTO.setAaa036("150004");
/* 123 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 124 */       onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 125 */       onceBenefitItemDTO.setAae019(benefitTerminateFormDTO.getEic007());
/* 126 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 127 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 128 */       onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 129 */       onceBenefitItemDTO.setEac063(benefitTerminateFormDTO.getEic007());
/* 130 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 133 */     if (benefitTerminateFormDTO.getEic007s().doubleValue() != 0.0D) {
/* 134 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 135 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 136 */       onceBenefitItemDTO.setAaa036("150008");
/* 137 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 138 */       onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 139 */       onceBenefitItemDTO.setAae019(benefitTerminateFormDTO.getEic007s());
/* 140 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 141 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 142 */       onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 143 */       onceBenefitItemDTO.setEac063(benefitTerminateFormDTO.getEic007s());
/* 144 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 147 */     if (benefitTerminateFormDTO.getEic015().doubleValue() != 0.0D) {
/*     */       
/* 149 */       List<BenefitItemDTO> items = benefitTerminateBS.queryAnnuitiesItems(benefitTerminateFormDTO.getAac001(), benefitTerminateFormDTO.getEac061());
/*     */       
/* 151 */       for (int i = 0; i < items.size(); i++) {
/* 152 */         OnceBenefitItemDTO onceBenefitItemDTO_old = new OnceBenefitItemDTO();
/* 153 */         onceBenefitItemDTO_old.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 154 */         onceBenefitItemDTO_old.setAaa036(((BenefitItemDTO)items.get(i)).getAaa036());
/*     */         
/* 156 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(((BenefitItemDTO)items.get(i)).getAaa036());
/* 157 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 158 */         onceBenefitItemDTO_old.setAae019(new Double(0.0D));
/* 159 */         onceBenefitItemDTO_old.setAae041(new Long(DateUtil.addMonths(benefitTerminateFormDTO.getEac061().intValue(), 1)));
/*     */         
/* 161 */         onceBenefitItemDTO_old.setAae042(Long.valueOf(Long.parseLong(((BenefitItemDTO)items.get(i)).getAaa037())));
/* 162 */         onceBenefitItemDTO_old.setEac062(new Long(0L));
/* 163 */         onceBenefitItemDTO_old.setEac063(new Double(0.0D));
/* 164 */         onceBenefitList.add(onceBenefitItemDTO_old);
/*     */       } 
/*     */     } 
/*     */     
/* 168 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 169 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 171 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 172 */     BeanUtil.propertyCopy(benefitTerminateSaveDTO, onceBenefitDTO);
/* 173 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 174 */     onceBenefitDTO.setEae003(benefitTerminateSaveDTO.getAae140());
/* 175 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 176 */     onceBenefitEventBS.save();
/*     */     
/* 178 */     AuditManager.addAudit(aaz002);
/* 179 */     PrintManager.addBillPrint("YW02010021", "", "YWRZID " + aaz002, true, 1);
/*     */     
/* 181 */     return aaz002;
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
/*     */ 
/*     */ 
/*     */     
/* 226 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landtransmgmt\retirebenefitterminate\RetireBenefitTerminateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
