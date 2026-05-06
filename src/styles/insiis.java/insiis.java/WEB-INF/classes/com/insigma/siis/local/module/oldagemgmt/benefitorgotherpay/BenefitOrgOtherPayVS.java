/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitorgotherpay;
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
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOrgOtherPayBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePayItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePaySaveDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.benefitorgotherpay.BenefitOrgOtherPayFormDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitOrgOtherPayVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Long save(BenefitOrgOtherPayFormDTO formDTO) throws AppException {
/*  28 */     BenefitOtherOncePaySaveDTO saveDTO = new BenefitOtherOncePaySaveDTO();
/*  29 */     BeanUtil.propertyCopy(formDTO, saveDTO);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  34 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10045", "2");
/*     */     
/*  36 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC06");
/*     */ 
/*     */     
/*  39 */     SysCal syscal = new SysCal();
/*  40 */     saveDTO.setAaz308(aaz308);
/*  41 */     saveDTO.setAaz002(aaz002);
/*  42 */     saveDTO.setAae002(syscal.getPyym());
/*  43 */     saveDTO.setAae140(formDTO.getEae003());
/*  44 */     saveDTO.setAac001(Long.valueOf(0L));
/*  45 */     saveDTO.setAaz159(Long.valueOf(0L));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  50 */     BenefitOrgOtherPayBS bs = new BenefitOrgOtherPayBS();
/*  51 */     bs.setSaveDTO(saveDTO);
/*     */ 
/*     */     
/*  54 */     BenefitOtherOncePayItemDTO items = new BenefitOtherOncePayItemDTO();
/*  55 */     BeanUtil.propertyCopy(formDTO, items);
/*  56 */     items.setAaz308(saveDTO.getAaz308());
/*  57 */     bs.setItem(items);
/*     */     
/*  59 */     bs.save();
/*     */ 
/*     */     
/*  62 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*  63 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */     
/*  65 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/*  66 */     CopyIgnoreProperty.copy(saveDTO, onceBenefitDTO);
/*  67 */     CopyIgnoreProperty.copy(items, onceBenefitDTO);
/*  68 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  69 */     onceBenefitDTO.setEae003(formDTO.getEae003());
/*  70 */     onceBenefitDTO.setAac001(Long.valueOf(0L));
/*  71 */     onceBenefitDTO.setAaz159(Long.valueOf(0L));
/*  72 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */     
/*  74 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*  75 */     OnceBenefitItemDTO onceBenefitItemDTO = null;
/*     */     
/*  77 */     if (formDTO.getEic023().equals("24")) {
/*     */       
/*  79 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  80 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  81 */       onceBenefitItemDTO.setAaa036("111804");
/*  82 */       onceBenefitItemDTO.setAae019(formDTO.getEac046());
/*  83 */       onceBenefitItemDTO.setAaa037("浜嬩笟琛ヨ创");
/*  84 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/*  85 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/*  86 */       onceBenefitItemDTO.setEac062(new Long(1L));
/*  87 */       onceBenefitItemDTO.setEac063(Double.valueOf(formDTO.getEac046().toString()));
/*  88 */       onceBenefitList.add(onceBenefitItemDTO);
/*  89 */       onceBenefitEventBS.setItems(onceBenefitList);
/*  90 */     } else if (formDTO.getEic023().equals("42")) {
/*  91 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  92 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  93 */       onceBenefitItemDTO.setAaa036("111330");
/*  94 */       onceBenefitItemDTO.setAae019(formDTO.getEac046());
/*  95 */       onceBenefitItemDTO.setAaa037("涓ц懍璐规姎鎭ら噾鏀嚭");
/*  96 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/*  97 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/*  98 */       onceBenefitItemDTO.setEac062(new Long(1L));
/*  99 */       onceBenefitItemDTO.setEac063(Double.valueOf(formDTO.getEac046().toString()));
/* 100 */       onceBenefitList.add(onceBenefitItemDTO);
/* 101 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */     } 
/*     */     
/* 104 */     onceBenefitEventBS.save();
/* 105 */     AuditManager.addAudit(aaz002);
/*     */ 
/*     */     
/* 108 */     if (formDTO.getEae003().equals("10") || formDTO.getEae003().equals("11")) {
/* 109 */       PrintManager.addBillPrint("JX02010123", "", "YWRZID " + aaz002, true, 1);
/* 110 */       PrintManager.addBillPrint("JX02010124", "", "YWRZID " + aaz002, true, 2);
/* 111 */       PrintManager.addBillPrint("JX02010125", "", "YWRZID " + aaz002, true, 3);
/*     */     } 
/*     */     
/* 114 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 123 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 135 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitorgotherpay\BenefitOrgOtherPayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
