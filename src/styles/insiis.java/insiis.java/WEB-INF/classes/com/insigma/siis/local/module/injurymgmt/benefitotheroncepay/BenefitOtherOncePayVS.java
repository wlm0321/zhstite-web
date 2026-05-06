/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.benefitotheroncepay;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitOtherOncePayDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitOtherOncePayItemDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitOtherOncePaySaveDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitOtherOncepayBS;
/*     */ import com.insigma.siis.local.module.injurymgmt.benefitotheroncepay.BenefitOtherOncePayFormDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class BenefitOtherOncePayVS
/*     */   extends VSSupport {
/*     */   public BenefitOtherOncePayDTO loadBasicMessage(Long aac001) throws AppException {
/*  25 */     BenefitOtherOncepayBS bs = new BenefitOtherOncepayBS();
/*  26 */     return bs.loadBasicMessage(aac001);
/*     */   }
/*     */ 
/*     */   
/*     */   public Long save(BenefitOtherOncePayFormDTO formDTO) throws AppException {
/*  31 */     BenefitOtherOncePaySaveDTO saveDTO = new BenefitOtherOncePaySaveDTO();
/*  32 */     BeanUtil.propertyCopy(formDTO, saveDTO);
/*     */     
/*  34 */     Long aaz002 = null;
/*     */     
/*  36 */     Long aaz308 = null;
/*     */ 
/*     */ 
/*     */     
/*  40 */     aaz002 = BusinessLogBS.initializeBusLog("L10030", "2");
/*     */     
/*  42 */     aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC06");
/*     */ 
/*     */ 
/*     */     
/*  46 */     SysCal syscal = new SysCal();
/*  47 */     saveDTO.setAaz308(aaz308);
/*  48 */     saveDTO.setAaz002(aaz002);
/*  49 */     saveDTO.setAae002(syscal.getPyym());
/*  50 */     saveDTO.setAae140(formDTO.getEae003());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  55 */     BenefitOtherOncepayBS bs = new BenefitOtherOncepayBS();
/*  56 */     bs.setSaveDTO(saveDTO);
/*     */ 
/*     */     
/*  59 */     BenefitOtherOncePayItemDTO items = new BenefitOtherOncePayItemDTO();
/*  60 */     BeanUtil.propertyCopy(formDTO, items);
/*  61 */     items.setAaz308(saveDTO.getAaz308());
/*  62 */     bs.setItem(items);
/*     */     
/*  64 */     bs.save();
/*     */ 
/*     */     
/*  67 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*  68 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */     
/*  70 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/*  71 */     CopyIgnoreProperty.copy(saveDTO, onceBenefitDTO);
/*  72 */     CopyIgnoreProperty.copy(items, onceBenefitDTO);
/*  73 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  74 */     onceBenefitDTO.setEae003(formDTO.getEae003());
/*  75 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */     
/*  77 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*  78 */     OnceBenefitItemDTO onceBenefitItemDTO = null;
/*     */     
/*  80 */     if (formDTO.getEic023().equals("30")) {
/*     */       
/*  82 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  83 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  84 */       onceBenefitItemDTO.setAaa036("300102");
/*  85 */       onceBenefitItemDTO.setAaa037("涓€娆℃€у伐浜¤ˉ鍔╅噾");
/*  86 */       onceBenefitItemDTO.setAae019(Double.valueOf(formDTO.getEac046().toString()));
/*  87 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/*  88 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/*  89 */       onceBenefitItemDTO.setEac062(new Long(1L));
/*  90 */       onceBenefitItemDTO.setEac063(Double.valueOf(formDTO.getEac046().toString()));
/*  91 */       onceBenefitList.add(onceBenefitItemDTO);
/*  92 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */     } 
/*     */ 
/*     */     
/*  96 */     if (formDTO.getEic023().equals("32")) {
/*     */       
/*  98 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  99 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 100 */       onceBenefitItemDTO.setAaa036("300022");
/* 101 */       onceBenefitItemDTO.setAaa037("浣忛櫌浼欓琛ュ姪璐?);
/* 102 */       onceBenefitItemDTO.setAae019(Double.valueOf(formDTO.getEac046().toString()));
/* 103 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 104 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 105 */       onceBenefitItemDTO.setEac062(new Long(1L));
/* 106 */       onceBenefitItemDTO.setEac063(Double.valueOf(formDTO.getEac046().toString()));
/* 107 */       onceBenefitList.add(onceBenefitItemDTO);
/* 108 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */     } 
/*     */ 
/*     */     
/* 112 */     if (formDTO.getEic023().equals("36")) {
/*     */       
/* 114 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 115 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 116 */       onceBenefitItemDTO.setAaa036("300101");
/* 117 */       onceBenefitItemDTO.setAaa037("宸ヤ激涓ц懍琛ュ姪閲?);
/* 118 */       onceBenefitItemDTO.setAae019(Double.valueOf(formDTO.getEac046().toString()));
/* 119 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 120 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 121 */       onceBenefitItemDTO.setEac062(new Long(1L));
/* 122 */       onceBenefitItemDTO.setEac063(Double.valueOf(formDTO.getEac046().toString()));
/* 123 */       onceBenefitList.add(onceBenefitItemDTO);
/* 124 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */     } 
/*     */     
/* 127 */     if (formDTO.getEic023().equals("37")) {
/*     */       
/* 129 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 130 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 131 */       onceBenefitItemDTO.setAaa036("300101");
/* 132 */       onceBenefitItemDTO.setAaa037("宸ヤ激涓ц懍琛ュ姪閲?);
/* 133 */       onceBenefitItemDTO.setAae019(Double.valueOf(formDTO.getEac046().toString()));
/* 134 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 135 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 136 */       onceBenefitItemDTO.setEac062(new Long(1L));
/* 137 */       onceBenefitItemDTO.setEac063(Double.valueOf(formDTO.getEac046().toString()));
/* 138 */       onceBenefitList.add(onceBenefitItemDTO);
/* 139 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */     } 
/*     */     
/* 142 */     if (formDTO.getEic023().equals("38")) {
/*     */       
/* 144 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 145 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 146 */       onceBenefitItemDTO.setAaa036("300101");
/* 147 */       onceBenefitItemDTO.setAaa037("宸ヤ激涓ц懍琛ュ姪閲?);
/* 148 */       onceBenefitItemDTO.setAae019(Double.valueOf(formDTO.getEac046().toString()));
/* 149 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 150 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 151 */       onceBenefitItemDTO.setEac062(new Long(1L));
/* 152 */       onceBenefitItemDTO.setEac063(Double.valueOf(formDTO.getEac046().toString()));
/* 153 */       onceBenefitList.add(onceBenefitItemDTO);
/* 154 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 159 */     onceBenefitEventBS.save();
/* 160 */     AuditManager.addAudit(aaz002);
/*     */     
/* 162 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 171 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 183 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\benefitotheroncepay\BenefitOtherOncePayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
