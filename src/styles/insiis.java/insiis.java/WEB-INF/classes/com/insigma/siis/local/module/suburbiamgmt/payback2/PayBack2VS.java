/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.payback2;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePayItemDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BackInputSaveDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.PayBack2BS;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.payback2.PayBack2Form;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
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
/*     */ 
/*     */ 
/*     */ public class PayBack2VS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/*  40 */     PayBack2BS bs = new PayBack2BS();
/*  41 */     return bs.loadBasicMessage(aac001);
/*     */   }
/*     */ 
/*     */   
/*     */   public BenefitChangedDTO count(Long aac001, String enc010) throws AppException {
/*  46 */     PayBack2BS bs = new PayBack2BS();
/*  47 */     return bs.count(aac001, enc010);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(PayBack2Form formDTO) throws AppException {
/*  53 */     BackInputSaveDTO saveDTO = new BackInputSaveDTO();
/*  54 */     BeanUtil.propertyCopy(formDTO, saveDTO);
/*     */ 
/*     */     
/*  57 */     Long aaz002 = BusinessLogBS.initializeBusLog("T20025", "2");
/*     */     
/*  59 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC06");
/*     */     
/*  61 */     SysCal syscal = new SysCal();
/*  62 */     saveDTO.setAaz308(aaz308);
/*  63 */     saveDTO.setAaz002(aaz002);
/*  64 */     saveDTO.setAae002(syscal.getPyym());
/*  65 */     saveDTO.setAae140("12");
/*  66 */     PayBack2BS bs = new PayBack2BS();
/*  67 */     saveDTO.setEac046(Double.valueOf(saveDTO.getEac046().doubleValue() * -1.0D));
/*  68 */     bs.setSaveDTO(saveDTO);
/*     */ 
/*     */     
/*  71 */     BenefitOtherOncePayItemDTO items = new BenefitOtherOncePayItemDTO();
/*  72 */     BeanUtil.propertyCopy(formDTO, items);
/*  73 */     items.setAaz308(saveDTO.getAaz308());
/*  74 */     bs.setItem(items);
/*     */ 
/*     */     
/*  77 */     List<String> aaa036Lst = new ArrayList<String>();
/*     */     
/*  79 */     List<BenefitConfirmItemDTO> ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/*  80 */     if (formDTO.getAac013().equals("2")) {
/*     */       
/*  82 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/*  83 */       benefitConfirmItemDTO.setAaz308(aaz308);
/*  84 */       benefitConfirmItemDTO.setAaa036("122589");
/*  85 */       benefitConfirmItemDTO.setAae019(Double.valueOf(formDTO.getEic005().doubleValue() * -1.0D));
/*  86 */       ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       
/*  88 */       BenefitConfirmItemDTO benefitConfirmItemDTO1 = new BenefitConfirmItemDTO();
/*  89 */       benefitConfirmItemDTO1.setAaz308(aaz308);
/*  90 */       benefitConfirmItemDTO1.setAaa036("122591");
/*  91 */       benefitConfirmItemDTO1.setAae019(Double.valueOf(formDTO.getEic006().doubleValue() * -1.0D));
/*  92 */       ac73ItemLst.add(benefitConfirmItemDTO1);
/*     */     }
/*  94 */     else if (formDTO.getAac013().equals("3")) {
/*     */       
/*  96 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/*  97 */       benefitConfirmItemDTO.setAaz308(aaz308);
/*  98 */       benefitConfirmItemDTO.setAaa036("122590");
/*  99 */       benefitConfirmItemDTO.setAae019(Double.valueOf(formDTO.getEic005().doubleValue() * -1.0D));
/* 100 */       ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       
/* 102 */       BenefitConfirmItemDTO benefitConfirmItemDTO1 = new BenefitConfirmItemDTO();
/* 103 */       benefitConfirmItemDTO1.setAaz308(aaz308);
/* 104 */       benefitConfirmItemDTO1.setAaa036("122592");
/* 105 */       benefitConfirmItemDTO1.setAae019(Double.valueOf(formDTO.getEic006().doubleValue() * -1.0D));
/* 106 */       ac73ItemLst.add(benefitConfirmItemDTO1);
/*     */     } else {
/*     */       
/* 109 */       throw new AppException("璇ヤ汉鍛樻埛绫嶅嚭閿?");
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 114 */     bs.setAc73ItemLst(ac73ItemLst);
/* 115 */     bs.save();
/*     */ 
/*     */     
/* 118 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/* 119 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */     
/* 121 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 122 */     CopyIgnoreProperty.copy(saveDTO, onceBenefitDTO);
/* 123 */     CopyIgnoreProperty.copy(items, onceBenefitDTO);
/* 124 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 125 */     onceBenefitDTO.setEae003("12");
/* 126 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */ 
/*     */ 
/*     */     
/* 130 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */ 
/*     */     
/* 133 */     for (int i = 0; i < ac73ItemLst.size(); i++) {
/* 134 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 135 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 136 */       onceBenefitItemDTO.setAaa036(((BenefitConfirmItemDTO)ac73ItemLst.get(i)).getAaa036());
/* 137 */       onceBenefitItemDTO.setAae019(((BenefitConfirmItemDTO)ac73ItemLst.get(i)).getAae019());
/* 138 */       onceBenefitItemDTO.setAaa037("221鏂囦欢璐㈠姟鏀跺洖");
/* 139 */       onceBenefitItemDTO.setAae041(syscal.getPyym());
/* 140 */       onceBenefitItemDTO.setAae042(syscal.getPyym());
/* 141 */       onceBenefitItemDTO.setEac062(new Long(1L));
/* 142 */       onceBenefitItemDTO.setEac063(((BenefitConfirmItemDTO)ac73ItemLst.get(i)).getAae019());
/* 143 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/* 145 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */     
/* 148 */     onceBenefitEventBS.save();
/* 149 */     AuditManager.addAudit(aaz002);
/* 150 */     PrintManager.addBillPrint("JX02010112", "", "YWRZID " + aaz002, false, 1);
/* 151 */     PrintManager.addBillPrint("JX02010113", "", "YWRZID " + aaz002, false, 2);
/*     */     
/* 153 */     PrintManager.addBillPrint("JX02010118", "", "YWRZID " + aaz002, false, 3);
/* 154 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 163 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 181 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\payback2\PayBack2VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
