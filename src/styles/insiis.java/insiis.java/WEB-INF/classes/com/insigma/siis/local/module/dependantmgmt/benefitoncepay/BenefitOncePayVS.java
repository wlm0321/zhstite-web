/*     */ package WEB.com.insigma.siis.local.module.dependantmgmt.benefitoncepay;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.dependant.bs.BenefitOncePayBS;
/*     */ import com.insigma.siis.local.business.dependant.bs.BenefitOncePayDTO;
/*     */ import com.insigma.siis.local.module.dependantmgmt.benefitoncepay.BenefitOncePayFormDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitOncePayVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitOncePayDTO checkStatus(Long aac001) throws AppException {
/*  29 */     BenefitOncePayBS bs = new BenefitOncePayBS();
/*  30 */     return bs.checkStatus(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitOncePayDTO calculateAnnuities(Long aac001, String aae042) throws AppException {
/*  37 */     BenefitOncePayBS bs = new BenefitOncePayBS();
/*  38 */     return bs.calculateAnnuities(aac001, aae042);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(BenefitOncePayFormDTO benefitOncePayFormDTO) throws AppException {
/*  44 */     SysCal syscal = new SysCal();
/*  45 */     BenefitOncePayDTO dto = new BenefitOncePayDTO();
/*  46 */     Long aaz002 = BusinessLogBS.initializeBusLog("I20006", "2");
/*  47 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC07");
/*  48 */     Long aae002 = syscal.getPyym();
/*  49 */     BeanUtil.propertyCopy(benefitOncePayFormDTO, dto);
/*  50 */     dto.setAaz002(aaz002);
/*  51 */     dto.setAaz308(aaz308);
/*  52 */     dto.setAae002(aae002);
/*  53 */     dto.setEae003("92");
/*  54 */     BenefitOncePayBS bs = new BenefitOncePayBS();
/*  55 */     bs.setBenefitOncePayDTO(dto);
/*  56 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/*  57 */     benefitChangeDTO.setEae003("92");
/*  58 */     benefitChangeDTO.setEac059("2003");
/*  59 */     benefitChangeDTO.setEac060(benefitOncePayFormDTO.getEac060());
/*  60 */     benefitChangeDTO.setEac061(benefitOncePayFormDTO.getAae042());
/*  61 */     BeanUtil.propertyCopy(dto, benefitChangeDTO);
/*  62 */     bs.setBenefitChangeDTO(benefitChangeDTO);
/*     */ 
/*     */ 
/*     */     
/*  66 */     bs.save();
/*     */ 
/*     */     
/*  69 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */     
/*  71 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*  72 */     BenefitItemDTO benefitItemDTO = new BenefitItemDTO();
/*  73 */     OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/*     */     
/*  75 */     if (benefitOncePayFormDTO.getAic249().doubleValue() != 0.0D) {
/*  76 */       onceBenefitItemDTO.setAaa036("900001");
/*  77 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  78 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/*  79 */       onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/*  80 */       onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getAic249());
/*  81 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/*  82 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/*  83 */       onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/*  84 */       onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getAic249());
/*  85 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/*  88 */     if (benefitOncePayFormDTO.getAic250().doubleValue() != 0.0D) {
/*  89 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  90 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  91 */       onceBenefitItemDTO.setAaa036("900002");
/*  92 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/*  93 */       onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/*  94 */       onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getAic250());
/*  95 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/*  96 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/*  97 */       onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/*  98 */       onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getAic250());
/*  99 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/* 101 */     if (benefitOncePayFormDTO.getEic015().doubleValue() != 0.0D) {
/* 102 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 103 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 104 */       onceBenefitItemDTO.setAaa036("900003");
/* 105 */       double eic015 = benefitOncePayFormDTO.getEic015().doubleValue();
/* 106 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 107 */       onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 108 */       onceBenefitItemDTO.setAae019(Double.valueOf(eic015 * -1.0D));
/* 109 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 110 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 111 */       onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 112 */       onceBenefitItemDTO.setEac063(Double.valueOf(eic015 * -1.0D));
/* 113 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 116 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 117 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */     
/* 120 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 121 */     BeanUtil.propertyCopy(benefitOncePayFormDTO, onceBenefitDTO);
/* 122 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 123 */     onceBenefitDTO.setEae003("92");
/* 124 */     onceBenefitDTO.setAaz002(aaz002);
/* 125 */     onceBenefitDTO.setAae002(aae002);
/* 126 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 127 */     onceBenefitEventBS.save();
/*     */ 
/*     */     
/* 130 */     AuditManager.addAudit(aaz002);
/* 131 */     PrintManager.addBillPrint("JX02010002", "", "YWRZID " + aaz002, true, 1);
/* 132 */     PrintManager.addBillPrint("JX02010061", "", "YWRZID " + aaz002, true, 2);
/* 133 */     PrintManager.addBillPrint("JX02010062", "", "YWRZID " + aaz002, true, 3);
/* 134 */     PrintManager.addBillPrint("JX02010063", "", "YWRZID " + aaz002, true, 4);
/* 135 */     return aaz002;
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 149 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 161 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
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
/*     */   public BenefitOncePayDTO takeBindingBankCard(Long aac001) throws AppException {
/* 173 */     BenefitOncePayBS bs = new BenefitOncePayBS();
/* 174 */     return bs.takeBindingBankCard(aac001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\dependantmgmt\benefitoncepay\BenefitOncePayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
