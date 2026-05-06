/*     */ package WEB.com.insigma.siis.local.module.ruralmgmt.pausepersonadd;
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
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitConfirmBS;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.PausePersonAddBS;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.PausePersonAddSaveDTO;
/*     */ import com.insigma.siis.local.module.ruralmgmt.pausepersonadd.PausePersonAddFormDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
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
/*     */ public class PausePersonAddVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitConfirmDTO basicVerify(Long aac001) throws AppException {
/*  33 */     BenefitConfirmDTO dto = new BenefitConfirmDTO();
/*  34 */     PausePersonAddBS bs = new PausePersonAddBS();
/*  35 */     dto = bs.basicVerify(aac001);
/*  36 */     Long eae007s = (new BenefitConfirmBS()).findac60(aac001);
/*  37 */     dto.setEae007s(eae007s);
/*  38 */     return dto;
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
/*     */   public BenefitConfirmDTO calculateBenefit(Long aac001, String aic162, Long eae007s, Long eae007jb, Long aac006, Double eic009) throws AppException {
/*  51 */     BenefitConfirmDTO benefitConfirmDTO = new BenefitConfirmDTO();
/*  52 */     benefitConfirmDTO.setAac001(aac001);
/*  53 */     benefitConfirmDTO.setEae007(eae007s);
/*  54 */     benefitConfirmDTO.setAic162(aic162);
/*  55 */     benefitConfirmDTO.setEae007s(eae007jb);
/*  56 */     benefitConfirmDTO.setAac006(aac006);
/*  57 */     benefitConfirmDTO.setEic009(eic009);
/*  58 */     PausePersonAddBS bs = new PausePersonAddBS();
/*  59 */     return bs.calculateBenefit(benefitConfirmDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(PausePersonAddFormDTO rfFormDTO) throws AppException {
/*  66 */     Long aaz002 = BusinessLogBS.initializeBusLog("T30016", "2");
/*     */     
/*  68 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICNA");
/*     */     
/*  70 */     PausePersonAddSaveDTO savedto = new PausePersonAddSaveDTO();
/*     */     
/*  72 */     SysCal syscal = new SysCal();
/*     */     
/*  74 */     savedto.setAaz308(aaz308);
/*  75 */     savedto.setAaz002(aaz002);
/*  76 */     savedto.setAae002(syscal.getPyym());
/*  77 */     savedto.setAac001(rfFormDTO.getAac001());
/*  78 */     savedto.setAae140("14");
/*  79 */     savedto.setAic162(DateUtil.parseDate(rfFormDTO.getAic162()));
/*  80 */     savedto.setAae199(rfFormDTO.getAaz001());
/*  81 */     savedto.setAaz001(rfFormDTO.getAaz001());
/*  82 */     savedto.setEae007(rfFormDTO.getEae007s());
/*  83 */     BeanUtil.propertyCopy(rfFormDTO, savedto);
/*  84 */     PausePersonAddBS bs = new PausePersonAddBS();
/*  85 */     bs.setSavedto(savedto);
/*  86 */     bs.save();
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
/*     */     
/* 119 */     Long now_time = (new SysCal()).getPyym();
/* 120 */     if (rfFormDTO.getEac062().longValue() > 0L) {
/*     */ 
/*     */       
/* 123 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */       
/* 125 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */ 
/*     */       
/* 128 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 129 */       BeanUtil.propertyCopy(savedto, onceBenefitDTO);
/* 130 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 131 */       onceBenefitDTO.setEae003("14");
/* 132 */       onceBenefitDTO.setAaz001(savedto.getAae199());
/* 133 */       onceBenefitDTO.setEac046(rfFormDTO.getEac063());
/* 134 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */ 
/*     */       
/* 137 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 138 */       if (rfFormDTO.getFlag().equals("1")) {
/*     */         
/* 140 */         OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 141 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 142 */         onceBenefitItemDTO.setAaa036("140003");
/* 143 */         onceBenefitItemDTO.setAae019(Double.valueOf(rfFormDTO.getEic009().doubleValue() * -1.0D));
/* 144 */         onceBenefitItemDTO.setAae041(rfFormDTO.getEae007s());
/* 145 */         onceBenefitItemDTO.setAae042(new Long(200912L));
/* 146 */         onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(rfFormDTO.getEae007().intValue(), rfFormDTO.getEae007s().intValue())));
/* 147 */         onceBenefitItemDTO.setEac063(Double.valueOf((new Long(DateUtil.monthsBetween(rfFormDTO.getEae007().intValue(), rfFormDTO.getEae007s().intValue()))).longValue() * rfFormDTO.getEic009().doubleValue() * -1.0D));
/* 148 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */         
/* 150 */         OnceBenefitItemDTO onceBenefitItemDTO1 = new OnceBenefitItemDTO();
/* 151 */         onceBenefitItemDTO1.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 152 */         onceBenefitItemDTO1.setAaa036("140001");
/* 153 */         onceBenefitItemDTO1.setAae019(rfFormDTO.getEic009());
/* 154 */         onceBenefitItemDTO1.setAae041(rfFormDTO.getEae007());
/* 155 */         onceBenefitItemDTO1.setAae042(null);
/* 156 */         onceBenefitItemDTO1.setEac062(new Long(DateUtil.monthsBetween(rfFormDTO.getEae007().intValue(), now_time.intValue())));
/* 157 */         onceBenefitItemDTO1.setEac063(Double.valueOf((new Long(DateUtil.monthsBetween(rfFormDTO.getEae007().intValue(), now_time.intValue()))).longValue() * rfFormDTO.getEic009().doubleValue()));
/*     */         
/* 159 */         onceBenefitList.add(onceBenefitItemDTO1);
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 164 */         OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 165 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 166 */         onceBenefitItemDTO.setAaa036("140001");
/* 167 */         onceBenefitItemDTO.setAae019(rfFormDTO.getEic009());
/* 168 */         onceBenefitItemDTO.setAae041(rfFormDTO.getEae007());
/* 169 */         onceBenefitItemDTO.setAae042(null);
/* 170 */         onceBenefitItemDTO.setEac062(rfFormDTO.getEac062());
/* 171 */         onceBenefitItemDTO.setEac063(rfFormDTO.getEac063());
/* 172 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */ 
/*     */       
/* 176 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */       
/* 179 */       onceBenefitEventBS.save();
/*     */     } 
/*     */ 
/*     */     
/* 183 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 189 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 201 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\pausepersonadd\PausePersonAddVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
