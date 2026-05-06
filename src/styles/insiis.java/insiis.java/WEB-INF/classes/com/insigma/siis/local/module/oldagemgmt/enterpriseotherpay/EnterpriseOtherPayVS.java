/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.enterpriseotherpay;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterpriseOtherPayBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterpriseOtherPayDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterpriseOtherPayItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterpriseOtherPaySaveDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.enterpriseotherpay.EnterpriseOtherPayFormDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class EnterpriseOtherPayVS
/*     */   extends VSSupport
/*     */ {
/*     */   public EnterpriseOtherPayDTO loadBasicMessage(Long aac001) throws AppException {
/*  28 */     EnterpriseOtherPayBS bs = new EnterpriseOtherPayBS();
/*  29 */     return bs.loadBasicMessage(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(EnterpriseOtherPayFormDTO formDTO) throws AppException {
/*  36 */     EnterpriseOtherPaySaveDTO saveDTO = new EnterpriseOtherPaySaveDTO();
/*  37 */     BeanUtil.propertyCopy(formDTO, saveDTO);
/*     */ 
/*     */     
/*  40 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10026", "2");
/*     */     
/*  42 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC06");
/*     */     
/*  44 */     SysCal syscal = new SysCal();
/*  45 */     saveDTO.setAaz308(aaz308);
/*  46 */     saveDTO.setAaz002(aaz002);
/*  47 */     saveDTO.setAae002(syscal.getPyym());
/*  48 */     saveDTO.setAae140("11");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  53 */     EnterpriseOtherPayBS bs = new EnterpriseOtherPayBS();
/*  54 */     bs.setSaveDTO(saveDTO);
/*     */ 
/*     */     
/*  57 */     EnterpriseOtherPayItemDTO items = new EnterpriseOtherPayItemDTO();
/*  58 */     BeanUtil.propertyCopy(formDTO, items);
/*  59 */     items.setAaz308(saveDTO.getAaz308());
/*  60 */     bs.setItem(items);
/*     */     
/*  62 */     bs.save();
/*     */ 
/*     */     
/*  65 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*  66 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */     
/*  68 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/*  69 */     CopyIgnoreProperty.copy(saveDTO, onceBenefitDTO);
/*  70 */     CopyIgnoreProperty.copy(items, onceBenefitDTO);
/*  71 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  72 */     onceBenefitDTO.setEae003("11");
/*  73 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */ 
/*     */     
/*  76 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*  77 */     OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/*     */     
/*  79 */     if (formDTO.getEic023().equals("04")) {
/*  80 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  81 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  82 */       onceBenefitItemDTO.setAaa036("111335");
/*  83 */       onceBenefitItemDTO.setAae019(Double.valueOf(formDTO.getEac046().toString()));
/*  84 */       onceBenefitItemDTO.setAaa037("涓存椂琛ュ彂");
/*  85 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/*  86 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/*  87 */       onceBenefitItemDTO.setEac062(new Long(1L));
/*  88 */       onceBenefitItemDTO.setEac063(Double.valueOf(formDTO.getEac046().toString()));
/*  89 */       onceBenefitList.add(onceBenefitItemDTO);
/*  90 */       onceBenefitEventBS.setItems(onceBenefitList);
/*  91 */     } else if (formDTO.getEic023().equals("41")) {
/*  92 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  93 */       onceBenefitItemDTO.setAaa036("119071");
/*  94 */       onceBenefitItemDTO.setAae019(Double.valueOf(formDTO.getEac046().toString()));
/*  95 */       onceBenefitItemDTO.setAaa037("绂忓埄璐?);
/*  96 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/*  97 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/*  98 */       onceBenefitItemDTO.setEac062(new Long(1L));
/*  99 */       onceBenefitItemDTO.setEac063(Double.valueOf(formDTO.getEac046().toString()));
/* 100 */       onceBenefitList.add(onceBenefitItemDTO);
/* 101 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */     } else {
/* 103 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 104 */       onceBenefitItemDTO.setAaa036("111406");
/* 105 */       onceBenefitItemDTO.setAae019(Double.valueOf(formDTO.getEac046().toString()));
/* 106 */       onceBenefitItemDTO.setAaa037("娓呭噳楗枡璐?);
/* 107 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 108 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 109 */       onceBenefitItemDTO.setEac062(new Long(1L));
/* 110 */       onceBenefitItemDTO.setEac063(Double.valueOf(formDTO.getEac046().toString()));
/* 111 */       onceBenefitList.add(onceBenefitItemDTO);
/* 112 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */     } 
/*     */ 
/*     */     
/* 116 */     onceBenefitEventBS.save();
/* 117 */     AuditManager.addAudit(aaz002);
/*     */     
/* 119 */     PrintManager.addBillPrint("JX02010032", "", "YWRZID " + aaz002, true, 1);
/* 120 */     PrintManager.addBillPrint("JX02010033", "", "YWRZID " + aaz002, false, 2);
/* 121 */     PrintManager.addBillPrint("JX02010034", "", "YWRZID " + aaz002, false, 3);
/*     */ 
/*     */ 
/*     */     
/* 125 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 134 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 146 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\enterpriseotherpay\EnterpriseOtherPayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
