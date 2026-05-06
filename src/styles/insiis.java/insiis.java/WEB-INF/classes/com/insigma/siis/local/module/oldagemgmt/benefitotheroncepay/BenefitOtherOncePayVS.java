/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitotheroncepay;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePayDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePayItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePaySaveDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncepayBS;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.module.oldagemgmt.benefitotheroncepay.BenefitOtherOncePayFormDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.benefitotheroncepay.ResultDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class BenefitOtherOncePayVS extends VSSupport {
/*     */   public BenefitOtherOncePayDTO loadBasicMessage(Long aac001) throws AppException {
/*  28 */     BenefitOtherOncepayBS bs = new BenefitOtherOncepayBS();
/*  29 */     return bs.loadBasicMessage(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OnceBenefitDTO getReciAcc(String aae136) {
/*  39 */     return (new BenefitOtherOncepayBS()).getReciAcc(aae136);
/*     */   }
/*     */ 
/*     */   
/*     */   public Long save(BenefitOtherOncePayFormDTO formDTO) throws AppException {
/*  44 */     BenefitOtherOncePaySaveDTO saveDTO = new BenefitOtherOncePaySaveDTO();
/*  45 */     BeanUtil.propertyCopy(formDTO, saveDTO);
/*     */     
/*  47 */     Long aaz002 = null;
/*     */     
/*  49 */     Long aaz308 = null;
/*     */ 
/*     */ 
/*     */     
/*  53 */     if (formDTO.getEae003().equals("10") || formDTO.getEae003().equals("13") || formDTO.getEae003().equals("16")) {
/*     */       
/*  55 */       aaz002 = BusinessLogBS.initializeBusLog("I10024", "2");
/*     */       
/*  57 */       aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC06");
/*  58 */     } else if (formDTO.getEae003().equals("90") || formDTO.getEae003().equals("91") || formDTO.getEae003().equals("92") || formDTO.getEae003().equals("93")) {
/*  59 */       aaz002 = BusinessLogBS.initializeBusLog("I20010", "2");
/*     */       
/*  61 */       aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC06");
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  66 */     SysCal syscal = new SysCal();
/*  67 */     saveDTO.setAaz308(aaz308);
/*  68 */     saveDTO.setAaz002(aaz002);
/*  69 */     saveDTO.setAae002(syscal.getPyym());
/*  70 */     saveDTO.setAae140(formDTO.getEae003());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  75 */     BenefitOtherOncepayBS bs = new BenefitOtherOncepayBS();
/*  76 */     bs.setSaveDTO(saveDTO);
/*     */ 
/*     */     
/*  79 */     BenefitOtherOncePayItemDTO items = new BenefitOtherOncePayItemDTO();
/*  80 */     BeanUtil.propertyCopy(formDTO, items);
/*  81 */     items.setAaz308(saveDTO.getAaz308());
/*  82 */     bs.setItem(items);
/*     */     
/*  84 */     bs.save();
/*     */ 
/*     */     
/*  87 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*  88 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */     
/*  90 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/*  91 */     CopyIgnoreProperty.copy(saveDTO, onceBenefitDTO);
/*  92 */     CopyIgnoreProperty.copy(items, onceBenefitDTO);
/*  93 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  94 */     onceBenefitDTO.setEae003(formDTO.getEae003());
/*  95 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */     
/*  97 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*  98 */     OnceBenefitItemDTO onceBenefitItemDTO = null;
/*     */     
/* 100 */     if (formDTO.getEic023().equals("02") || formDTO.getEic023().equals("06")) {
/*     */       
/* 102 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 103 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 104 */       if (formDTO.getEae003().equals("11")) {
/* 105 */         onceBenefitItemDTO.setAaa036("111414");
/*     */       } else {
/* 107 */         onceBenefitItemDTO.setAaa036("101348");
/*     */       } 
/* 109 */       onceBenefitItemDTO.setAae019(Double.valueOf(formDTO.getEac046().toString()));
/* 110 */       onceBenefitItemDTO.setAaa037("绂讳紤浜岃垂琛ュ彂");
/* 111 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 112 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 113 */       onceBenefitItemDTO.setEac062(new Long(1L));
/* 114 */       onceBenefitItemDTO.setEac063(Double.valueOf(formDTO.getEac046().toString()));
/* 115 */       onceBenefitList.add(onceBenefitItemDTO);
/* 116 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */     }
/* 118 */     else if (formDTO.getEic023().equals("12") || formDTO.getEic023().equals("18")) {
/*     */       
/* 120 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 121 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 122 */       onceBenefitItemDTO.setAaa036("105043");
/* 123 */       onceBenefitItemDTO.setAae019(Double.valueOf(Arith.div(Double.valueOf(formDTO.getEac046().toString()).doubleValue(), 2.0D, 2)));
/* 124 */       onceBenefitItemDTO.setAaa037("鍏昏€侀噾琛ヨ创(2011)琛ュ彂");
/* 125 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 126 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 127 */       onceBenefitItemDTO.setEac062(new Long(1L));
/* 128 */       onceBenefitItemDTO.setEac063(Double.valueOf(formDTO.getEac046().toString()));
/* 129 */       onceBenefitList.add(onceBenefitItemDTO);
/* 130 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */       
/* 133 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 134 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 135 */       onceBenefitItemDTO.setAaa036("105044");
/* 136 */       onceBenefitItemDTO.setAae019(Double.valueOf(Arith.div(Double.valueOf(formDTO.getEac046().toString()).doubleValue(), 2.0D, 2)));
/* 137 */       onceBenefitItemDTO.setAaa037("绀惧尯缁煎悎琛ヨ创(2011)琛ュ彂");
/* 138 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 139 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 140 */       onceBenefitItemDTO.setEac062(new Long(1L));
/* 141 */       onceBenefitItemDTO.setEac063(Double.valueOf(formDTO.getEac046().toString()));
/* 142 */       onceBenefitList.add(onceBenefitItemDTO);
/* 143 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */     }
/* 145 */     else if (formDTO.getEic023().equals("13")) {
/*     */       
/* 147 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 148 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 149 */       if (formDTO.getEae003().equals("90")) {
/* 150 */         onceBenefitItemDTO.setAaa036("101701");
/* 151 */       } else if (formDTO.getEae003().equals("91")) {
/* 152 */         onceBenefitItemDTO.setAaa036("111702");
/* 153 */       } else if (formDTO.getEae003().equals("92")) {
/* 154 */         onceBenefitItemDTO.setAaa036("901710");
/*     */       } else {
/* 156 */         onceBenefitItemDTO.setAaa036("301800");
/*     */       } 
/* 158 */       onceBenefitItemDTO.setAae019(Double.valueOf(formDTO.getEac046().toString()));
/* 159 */       onceBenefitItemDTO.setAaa037("鐢熸椿鍥伴毦琛ュ姪鏀嚭");
/* 160 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 161 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 162 */       onceBenefitItemDTO.setEac062(new Long(1L));
/* 163 */       onceBenefitItemDTO.setEac063(Double.valueOf(formDTO.getEac046().toString()));
/* 164 */       onceBenefitList.add(onceBenefitItemDTO);
/* 165 */       onceBenefitEventBS.setItems(onceBenefitList);
/* 166 */     } else if (formDTO.getEic023().equals("14")) {
/*     */       
/* 168 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 169 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 170 */       if (formDTO.getEae003().equals("90")) {
/* 171 */         onceBenefitItemDTO.setAaa036("101701");
/* 172 */       } else if (formDTO.getEae003().equals("91")) {
/* 173 */         onceBenefitItemDTO.setAaa036("111702");
/* 174 */       } else if (formDTO.getEae003().equals("92")) {
/* 175 */         onceBenefitItemDTO.setAaa036("901711");
/*     */       } else {
/* 177 */         onceBenefitItemDTO.setAaa036("301800");
/*     */       } 
/* 179 */       onceBenefitItemDTO.setAae019(Double.valueOf(formDTO.getEac046().toString()));
/* 180 */       onceBenefitItemDTO.setAaa037("涓ц懍璐规姎鎭ら噾鏀嚭");
/* 181 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 182 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 183 */       onceBenefitItemDTO.setEac062(new Long(1L));
/* 184 */       onceBenefitItemDTO.setEac063(Double.valueOf(formDTO.getEac046().toString()));
/* 185 */       onceBenefitList.add(onceBenefitItemDTO);
/* 186 */       onceBenefitEventBS.setItems(onceBenefitList);
/* 187 */     } else if (formDTO.getEic023().equals("10")) {
/* 188 */       List<ResultDTO> resultList = DateFactory.JsonOne(ResultDTO.class, saveDTO.getGridresultvalue(), null);
/* 189 */       for (int i = 0; i < resultList.size(); i++) {
/* 190 */         if (((ResultDTO)resultList.get(i)).getEia008().doubleValue() != 0.0D) {
/* 191 */           onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 192 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 193 */           onceBenefitItemDTO.setAaa036(((ResultDTO)resultList.get(i)).getAaa036());
/* 194 */           onceBenefitItemDTO.setAae019(((ResultDTO)resultList.get(i)).getEia008());
/* 195 */           onceBenefitItemDTO.setAaa037(((ResultDTO)resultList.get(i)).getAaa037());
/* 196 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 197 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 198 */           onceBenefitItemDTO.setEac062(new Long(1L));
/* 199 */           onceBenefitItemDTO.setEac063(((ResultDTO)resultList.get(i)).getEia008());
/* 200 */           onceBenefitList.add(onceBenefitItemDTO);
/*     */         } 
/*     */       } 
/* 203 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */     } else {
/*     */       
/* 206 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 207 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 208 */       onceBenefitItemDTO.setAaa036("101960");
/* 209 */       onceBenefitItemDTO.setAae019(Double.valueOf(formDTO.getEac046().toString()));
/* 210 */       onceBenefitItemDTO.setAaa037("浼佷笟鍏昏€佸叾浠栦竴娆℃€ф敮浠樹簨浠?);
/* 211 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 212 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 213 */       onceBenefitItemDTO.setEac062(new Long(1L));
/* 214 */       onceBenefitItemDTO.setEac063(Double.valueOf(formDTO.getEac046().toString()));
/* 215 */       onceBenefitList.add(onceBenefitItemDTO);
/* 216 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 222 */     onceBenefitEventBS.save();
/* 223 */     AuditManager.addAudit(aaz002);
/*     */ 
/*     */     
/* 226 */     if (formDTO.getEae003().equals("10") || formDTO.getEae003().equals("13") || formDTO.getEae003().equals("16")) {
/* 227 */       PrintManager.addBillPrint("JX02010029", "", "YWRZID " + aaz002, false, 1);
/* 228 */       PrintManager.addBillPrint("JX02010030", "", "YWRZID " + aaz002, false, 2);
/* 229 */       PrintManager.addBillPrint("JX02010031", "", "YWRZID " + aaz002, false, 3);
/* 230 */     } else if (formDTO.getEae003().equals("90") || formDTO.getEae003().equals("91") || formDTO.getEae003().equals("92") || formDTO.getEae003().equals("93")) {
/* 231 */       PrintManager.addBillPrint("JX02010080", "", "YWRZID " + aaz002, true, 1);
/* 232 */       PrintManager.addBillPrint("JX02010081", "", "YWRZID " + aaz002, true, 2);
/* 233 */       PrintManager.addBillPrint("JX02010082", "", "YWRZID " + aaz002, true, 3);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 238 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 247 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 259 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitotheroncepay\BenefitOtherOncePayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
