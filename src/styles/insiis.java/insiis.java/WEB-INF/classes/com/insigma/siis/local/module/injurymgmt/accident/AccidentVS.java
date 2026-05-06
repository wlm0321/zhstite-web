/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.accident;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.injury.bs.AccidentBS;
/*     */ import com.insigma.siis.local.business.injury.bs.AccidentDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.AccidentsDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.module.injurymgmt.accident.AccidentFormDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Calendar;
/*     */ import java.util.GregorianCalendar;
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
/*     */ public class AccidentVS
/*     */   extends VSSupport
/*     */ {
/*     */   public AccidentDTO select(Long aac001, Long aaz127) throws AppException {
/*  45 */     return (new AccidentBS()).select(aac001, aaz127);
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
/*     */ 
/*     */ 
/*     */   
/*     */   public AccidentsDTO count(Double elc055, Double alc178, Double elc056, Double elc057, Double elc058, Double elc059, Long aaz127, Double elc063, Double elc064, Double elc065, Double elc066, Double elc067, Double elc068, Double elc075, Double elc090, Double elc091, Double elc093, Double elc094, Double elc096, Double elc097) throws AppException {
/*  64 */     return (new AccidentBS()).count(elc055, alc178, elc056, elc057, elc058, elc059, aaz127, elc063, elc064, elc065, elc066, elc067, elc068, elc075, 
/*  65 */         elc090, elc091, elc093, elc094, elc096, elc097);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountInfoDTO getBankAccountInfo(Long aaz001) throws AppException {
/*  74 */     return BankAccountInfoBS.getBankAccountInfo(aaz001, "230");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountDTO getBankAcc(String aae136) throws AppException {
/*  84 */     return BankAccountPublic.getBankAcc(aae136);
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
/*     */   public Long save(AccidentFormDTO adto) throws AppException {
/*  96 */     AccidentDTO dto = new AccidentDTO();
/*     */ 
/*     */     
/*  99 */     Long aaz002 = BusinessLogBS.initializeBusLog("L10014", "2");
/*     */     
/* 101 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "LC14");
/* 102 */     BeanUtil.propertyCopy(adto, dto);
/*     */     
/* 104 */     SysCal syscal = new SysCal();
/* 105 */     dto.setAae002(syscal.getPyym());
/* 106 */     DateUtil du = new DateUtil();
/* 107 */     dto.setAlc020(DateUtil.parseDateTime(adto.getAlc020s()));
/*     */     
/* 109 */     dto.setAaz002(aaz002);
/* 110 */     dto.setAaz308(aaz308);
/* 111 */     AccidentBS accidentbs = new AccidentBS();
/* 112 */     accidentbs.setAccdto(dto);
/* 113 */     accidentbs.save();
/* 114 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/* 115 */     BenefitItemDTO benefitItemDTO = null;
/* 116 */     OnceBenefitItemDTO onceBenefitItemDTO = null;
/*     */     
/* 118 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 119 */     Calendar c = new GregorianCalendar(2009, 7, 1);
/* 120 */     if (dto.getEac046().doubleValue() > 0.0D) {
/* 121 */       if (dto.getElc072().doubleValue() > 0.0D) {
/* 122 */         if (dto.getAlc020().after((new GregorianCalendar(2018, 0, 1)).getTime())) {
/*     */           
/* 124 */           if (dto.getElc060().doubleValue() != 0.0D) {
/* 125 */             if (dto.getElc055().doubleValue() != 0.0D) {
/* 126 */               onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 127 */               onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 128 */               onceBenefitItemDTO.setAaa036("300005");
/* 129 */               benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 130 */               onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 131 */               onceBenefitItemDTO.setAae019(dto.getElc055());
/* 132 */               onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 133 */               onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 134 */               onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 135 */               onceBenefitItemDTO.setEac063(dto.getElc055());
/* 136 */               onceBenefitList.add(onceBenefitItemDTO);
/*     */             } 
/* 138 */             if (dto.getElc057().doubleValue() != 0.0D) {
/* 139 */               onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 140 */               onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 141 */               onceBenefitItemDTO.setAaa036("300013");
/* 142 */               benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 143 */               onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 144 */               onceBenefitItemDTO.setAae019(Double.valueOf(dto.getElc057().doubleValue() * -1.0D));
/* 145 */               onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 146 */               onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 147 */               onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 148 */               onceBenefitItemDTO.setEac063(Double.valueOf(dto.getElc057().doubleValue() * -1.0D));
/* 149 */               onceBenefitList.add(onceBenefitItemDTO);
/*     */             } 
/*     */           } 
/* 152 */           if (dto.getElc061().doubleValue() != 0.0D) {
/* 153 */             if (dto.getAlc178().doubleValue() != 0.0D) {
/* 154 */               onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 155 */               onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 156 */               onceBenefitItemDTO.setAaa036("300004");
/* 157 */               benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 158 */               onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 159 */               onceBenefitItemDTO.setAae019(dto.getAlc178());
/* 160 */               onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 161 */               onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 162 */               onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 163 */               onceBenefitItemDTO.setEac063(dto.getAlc178());
/* 164 */               onceBenefitList.add(onceBenefitItemDTO);
/*     */             } 
/* 166 */             if (dto.getElc058().doubleValue() != 0.0D) {
/* 167 */               onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 168 */               onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 169 */               onceBenefitItemDTO.setAaa036("300015");
/* 170 */               benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 171 */               onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 172 */               onceBenefitItemDTO.setAae019(Double.valueOf(dto.getElc058().doubleValue() * -1.0D));
/* 173 */               onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 174 */               onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 175 */               onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 176 */               onceBenefitItemDTO.setEac063(Double.valueOf(dto.getElc058().doubleValue() * -1.0D));
/* 177 */               onceBenefitList.add(onceBenefitItemDTO);
/*     */             } 
/*     */           } 
/* 180 */           if (dto.getElc069().doubleValue() != 0.0D) {
/* 181 */             if (dto.getElc063().doubleValue() != 0.0D) {
/* 182 */               onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 183 */               onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 184 */               onceBenefitItemDTO.setAaa036("301700");
/* 185 */               benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 186 */               onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 187 */               onceBenefitItemDTO.setAae019(dto.getElc063());
/* 188 */               onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 189 */               onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 190 */               onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 191 */               onceBenefitItemDTO.setEac063(dto.getElc063());
/* 192 */               onceBenefitList.add(onceBenefitItemDTO);
/*     */             } 
/* 194 */             if (dto.getElc066().doubleValue() != 0.0D) {
/* 195 */               onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 196 */               onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 197 */               onceBenefitItemDTO.setAaa036("300017");
/* 198 */               benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 199 */               onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 200 */               onceBenefitItemDTO.setAae019(dto.getElc066());
/* 201 */               onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 202 */               onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 203 */               onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 204 */               onceBenefitItemDTO.setEac063(dto.getElc066());
/* 205 */               onceBenefitList.add(onceBenefitItemDTO);
/*     */             } 
/*     */           } 
/* 208 */           if (dto.getElc070().doubleValue() != 0.0D) {
/* 209 */             if (dto.getElc064().doubleValue() != 0.0D) {
/* 210 */               onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 211 */               onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 212 */               onceBenefitItemDTO.setAaa036("300101");
/* 213 */               benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 214 */               onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 215 */               onceBenefitItemDTO.setAae019(dto.getElc064());
/* 216 */               onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 217 */               onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 218 */               onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 219 */               onceBenefitItemDTO.setEac063(dto.getElc064());
/* 220 */               onceBenefitList.add(onceBenefitItemDTO);
/*     */             } 
/* 222 */             if (dto.getElc067().doubleValue() != 0.0D) {
/* 223 */               onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 224 */               onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 225 */               onceBenefitItemDTO.setAaa036("300015");
/* 226 */               benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 227 */               onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 228 */               onceBenefitItemDTO.setAae019(Double.valueOf(dto.getElc067().doubleValue() * -1.0D));
/* 229 */               onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 230 */               onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 231 */               onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 232 */               onceBenefitItemDTO.setEac063(Double.valueOf(dto.getElc067().doubleValue() * -1.0D));
/* 233 */               onceBenefitList.add(onceBenefitItemDTO);
/*     */             } 
/*     */           } 
/* 236 */           if (dto.getElc071().doubleValue() != 0.0D) {
/* 237 */             if (dto.getElc065().doubleValue() != 0.0D) {
/* 238 */               onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 239 */               onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 240 */               onceBenefitItemDTO.setAaa036("300102");
/* 241 */               benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 242 */               onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 243 */               onceBenefitItemDTO.setAae019(dto.getElc065());
/* 244 */               onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 245 */               onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 246 */               onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 247 */               onceBenefitItemDTO.setEac063(dto.getElc065());
/* 248 */               onceBenefitList.add(onceBenefitItemDTO);
/*     */             } 
/* 250 */             if (dto.getElc068().doubleValue() != 0.0D) {
/* 251 */               onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 252 */               onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 253 */               onceBenefitItemDTO.setAaa036("300019");
/* 254 */               benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 255 */               onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 256 */               onceBenefitItemDTO.setAae019(Double.valueOf(dto.getElc068().doubleValue() * -1.0D));
/* 257 */               onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 258 */               onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 259 */               onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 260 */               onceBenefitItemDTO.setEac063(Double.valueOf(dto.getElc068().doubleValue() * -1.0D));
/* 261 */               onceBenefitList.add(onceBenefitItemDTO);
/*     */             } 
/*     */           } 
/* 264 */           if (dto.getElc056().doubleValue() != 0.0D) {
/* 265 */             onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 266 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 267 */             onceBenefitItemDTO.setAaa036("300003");
/* 268 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 269 */             onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 270 */             onceBenefitItemDTO.setAae019(dto.getElc056());
/* 271 */             onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 272 */             onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 273 */             onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 274 */             onceBenefitItemDTO.setEac063(dto.getElc056());
/* 275 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           } 
/* 277 */           if (dto.getElc059().doubleValue() != 0.0D) {
/* 278 */             onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 279 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 280 */             onceBenefitItemDTO.setAaa036("300014");
/* 281 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 282 */             onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 283 */             onceBenefitItemDTO.setAae019(Double.valueOf(dto.getElc059().doubleValue() * -1.0D));
/* 284 */             onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 285 */             onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 286 */             onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 287 */             onceBenefitItemDTO.setEac063(Double.valueOf(dto.getElc059().doubleValue() * -1.0D));
/* 288 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           } 
/*     */ 
/*     */           
/* 292 */           if (dto.getElc075().doubleValue() != 0.0D) {
/* 293 */             onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 294 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 295 */             onceBenefitItemDTO.setAaa036("300020");
/* 296 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 297 */             onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 298 */             onceBenefitItemDTO.setAae019(dto.getElc075());
/* 299 */             onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 300 */             onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 301 */             onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 302 */             onceBenefitItemDTO.setEac063(dto.getElc075());
/* 303 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           } 
/* 305 */           if (dto.getElc092().doubleValue() != 0.0D) {
/* 306 */             onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 307 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 308 */             onceBenefitItemDTO.setAaa036("300022");
/* 309 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 310 */             onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 311 */             onceBenefitItemDTO.setAae019(dto.getElc092());
/* 312 */             onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 313 */             onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 314 */             onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 315 */             onceBenefitItemDTO.setEac063(dto.getElc092());
/* 316 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           } 
/* 318 */           if (dto.getElc095().doubleValue() != 0.0D) {
/* 319 */             onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 320 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 321 */             onceBenefitItemDTO.setAaa036("300023");
/* 322 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 323 */             onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 324 */             onceBenefitItemDTO.setAae019(dto.getElc095());
/* 325 */             onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 326 */             onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 327 */             onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 328 */             onceBenefitItemDTO.setEac063(dto.getElc095());
/* 329 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           } 
/* 331 */           if (dto.getElc098().doubleValue() != 0.0D) {
/* 332 */             onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 333 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 334 */             onceBenefitItemDTO.setAaa036("300024");
/* 335 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 336 */             onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 337 */             onceBenefitItemDTO.setAae019(dto.getElc098());
/* 338 */             onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 339 */             onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 340 */             onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 341 */             onceBenefitItemDTO.setEac063(dto.getElc098());
/* 342 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           } 
/*     */           
/* 345 */           OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 346 */           onceBenefitEventBS.setItems(onceBenefitList);
/*     */           
/* 348 */           OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 349 */           BeanUtil.propertyCopy(dto, onceBenefitDTO);
/* 350 */           onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 351 */           onceBenefitDTO.setEae003("30");
/* 352 */           onceBenefitDTO.setEac046(dto.getEac046());
/* 353 */           onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 354 */           onceBenefitEventBS.save();
/* 355 */           AuditManager.addAudit(aaz002);
/*     */         }
/* 357 */         else if (dto.getAlc020().before(c.getTime())) {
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
/* 371 */           if (dto.getElc055().doubleValue() > 0.0D) {
/* 372 */             onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 373 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 374 */             onceBenefitItemDTO.setAaa036("300005");
/* 375 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 376 */             onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 377 */             onceBenefitItemDTO.setAae019(dto.getElc055());
/* 378 */             onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 379 */             onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 380 */             onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 381 */             onceBenefitItemDTO.setEac063(dto.getElc055());
/* 382 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           } 
/* 384 */           if (dto.getAlc178().doubleValue() > 0.0D) {
/* 385 */             onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 386 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 387 */             onceBenefitItemDTO.setAaa036("300004");
/* 388 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 389 */             onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 390 */             onceBenefitItemDTO.setAae019(dto.getAlc178());
/* 391 */             onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 392 */             onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 393 */             onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 394 */             onceBenefitItemDTO.setEac063(dto.getAlc178());
/* 395 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           } 
/* 397 */           if (dto.getElc056().doubleValue() > 0.0D) {
/* 398 */             onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 399 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 400 */             onceBenefitItemDTO.setAaa036("300003");
/* 401 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 402 */             onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 403 */             onceBenefitItemDTO.setAae019(dto.getElc056());
/* 404 */             onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 405 */             onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 406 */             onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 407 */             onceBenefitItemDTO.setEac063(dto.getElc056());
/* 408 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           } 
/* 410 */           if (dto.getElc063().doubleValue() > 0.0D) {
/* 411 */             onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 412 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 413 */             onceBenefitItemDTO.setAaa036("301700");
/* 414 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 415 */             onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 416 */             onceBenefitItemDTO.setAae019(dto.getElc063());
/* 417 */             onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 418 */             onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 419 */             onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 420 */             onceBenefitItemDTO.setEac063(dto.getElc063());
/* 421 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           } 
/* 423 */           if (dto.getElc064().doubleValue() > 0.0D) {
/* 424 */             onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 425 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 426 */             onceBenefitItemDTO.setAaa036("300101");
/* 427 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 428 */             onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 429 */             onceBenefitItemDTO.setAae019(dto.getElc064());
/* 430 */             onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 431 */             onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 432 */             onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 433 */             onceBenefitItemDTO.setEac063(dto.getElc064());
/* 434 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           } 
/* 436 */           if (dto.getElc065().doubleValue() > 0.0D) {
/* 437 */             onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 438 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 439 */             onceBenefitItemDTO.setAaa036("300102");
/* 440 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 441 */             onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 442 */             onceBenefitItemDTO.setAae019(dto.getElc065());
/* 443 */             onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 444 */             onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 445 */             onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 446 */             onceBenefitItemDTO.setEac063(dto.getElc065());
/* 447 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           } 
/* 449 */           if (dto.getElc057().doubleValue() > 0.0D) {
/* 450 */             onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 451 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 452 */             onceBenefitItemDTO.setAaa036("300016");
/* 453 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 454 */             onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 455 */             onceBenefitItemDTO.setAae019(Double.valueOf((dto.getElc057().doubleValue() + dto.getElc059().doubleValue()) * -1.0D));
/* 456 */             onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 457 */             onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 458 */             onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 459 */             onceBenefitItemDTO.setEac063(Double.valueOf((dto.getElc057().doubleValue() + dto.getElc059().doubleValue()) * -1.0D));
/* 460 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           } 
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
/* 476 */           if (dto.getElc075().doubleValue() > 0.0D) {
/* 477 */             onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 478 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 479 */             onceBenefitItemDTO.setAaa036("300020");
/* 480 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 481 */             onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 482 */             onceBenefitItemDTO.setAae019(dto.getElc075());
/* 483 */             onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 484 */             onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 485 */             onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 486 */             onceBenefitItemDTO.setEac063(dto.getElc075());
/* 487 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           } 
/* 489 */           if (dto.getElc092().doubleValue() > 0.0D) {
/* 490 */             onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 491 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 492 */             onceBenefitItemDTO.setAaa036("300022");
/* 493 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 494 */             onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 495 */             onceBenefitItemDTO.setAae019(dto.getElc092());
/* 496 */             onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 497 */             onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 498 */             onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 499 */             onceBenefitItemDTO.setEac063(dto.getElc092());
/* 500 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           } 
/* 502 */           if (dto.getElc095().doubleValue() > 0.0D) {
/* 503 */             onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 504 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 505 */             onceBenefitItemDTO.setAaa036("300023");
/* 506 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 507 */             onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 508 */             onceBenefitItemDTO.setAae019(dto.getElc095());
/* 509 */             onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 510 */             onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 511 */             onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 512 */             onceBenefitItemDTO.setEac063(dto.getElc095());
/* 513 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           } 
/* 515 */           if (dto.getElc098().doubleValue() > 0.0D) {
/* 516 */             onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 517 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 518 */             onceBenefitItemDTO.setAaa036("300024");
/* 519 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 520 */             onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 521 */             onceBenefitItemDTO.setAae019(dto.getElc098());
/* 522 */             onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 523 */             onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 524 */             onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 525 */             onceBenefitItemDTO.setEac063(dto.getElc098());
/* 526 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           } 
/* 528 */           OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 529 */           onceBenefitEventBS.setItems(onceBenefitList);
/*     */           
/* 531 */           OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 532 */           BeanUtil.propertyCopy(dto, onceBenefitDTO);
/* 533 */           onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 534 */           onceBenefitDTO.setEae003("30");
/* 535 */           onceBenefitDTO.setEac046(dto.getEac046());
/* 536 */           onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 537 */           onceBenefitEventBS.save();
/* 538 */           AuditManager.addAudit(aaz002);
/*     */         } else {
/* 540 */           if (dto.getElc060().doubleValue() >= 0.0D) {
/* 541 */             if (dto.getElc055().doubleValue() > 0.0D) {
/* 542 */               onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 543 */               onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 544 */               onceBenefitItemDTO.setAaa036("300005");
/* 545 */               benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 546 */               onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 547 */               onceBenefitItemDTO.setAae019(dto.getElc055());
/* 548 */               onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 549 */               onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 550 */               onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 551 */               onceBenefitItemDTO.setEac063(dto.getElc055());
/* 552 */               onceBenefitList.add(onceBenefitItemDTO);
/*     */             } 
/* 554 */             if (dto.getElc057().doubleValue() > 0.0D) {
/* 555 */               onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 556 */               onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 557 */               onceBenefitItemDTO.setAaa036("300013");
/* 558 */               benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 559 */               onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 560 */               onceBenefitItemDTO.setAae019(Double.valueOf(dto.getElc057().doubleValue() * -1.0D));
/* 561 */               onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 562 */               onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 563 */               onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 564 */               onceBenefitItemDTO.setEac063(Double.valueOf(dto.getElc057().doubleValue() * -1.0D));
/* 565 */               onceBenefitList.add(onceBenefitItemDTO);
/*     */             } 
/*     */           } 
/* 568 */           if (dto.getElc061().doubleValue() > 0.0D) {
/* 569 */             if (dto.getAlc178().doubleValue() > 0.0D) {
/* 570 */               onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 571 */               onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 572 */               onceBenefitItemDTO.setAaa036("300004");
/* 573 */               benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 574 */               onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 575 */               onceBenefitItemDTO.setAae019(dto.getAlc178());
/* 576 */               onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 577 */               onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 578 */               onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 579 */               onceBenefitItemDTO.setEac063(dto.getAlc178());
/* 580 */               onceBenefitList.add(onceBenefitItemDTO);
/*     */             } 
/* 582 */             if (dto.getElc058().doubleValue() > 0.0D) {
/* 583 */               onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 584 */               onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 585 */               onceBenefitItemDTO.setAaa036("300015");
/* 586 */               benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 587 */               onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 588 */               onceBenefitItemDTO.setAae019(Double.valueOf(dto.getElc058().doubleValue() * -1.0D));
/* 589 */               onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 590 */               onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 591 */               onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 592 */               onceBenefitItemDTO.setEac063(Double.valueOf(dto.getElc058().doubleValue() * -1.0D));
/* 593 */               onceBenefitList.add(onceBenefitItemDTO);
/*     */             } 
/*     */           } 
/* 596 */           if (dto.getElc069().doubleValue() >= 0.0D) {
/* 597 */             if (dto.getElc063().doubleValue() > 0.0D) {
/* 598 */               onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 599 */               onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 600 */               onceBenefitItemDTO.setAaa036("301700");
/* 601 */               benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 602 */               onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 603 */               onceBenefitItemDTO.setAae019(dto.getElc063());
/* 604 */               onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 605 */               onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 606 */               onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 607 */               onceBenefitItemDTO.setEac063(dto.getElc063());
/* 608 */               onceBenefitList.add(onceBenefitItemDTO);
/*     */             } 
/* 610 */             if (dto.getElc066().doubleValue() > 0.0D) {
/* 611 */               onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 612 */               onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 613 */               onceBenefitItemDTO.setAaa036("300017");
/* 614 */               benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 615 */               onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 616 */               onceBenefitItemDTO.setAae019(dto.getElc066());
/* 617 */               onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 618 */               onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 619 */               onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 620 */               onceBenefitItemDTO.setEac063(dto.getElc066());
/* 621 */               onceBenefitList.add(onceBenefitItemDTO);
/*     */             } 
/*     */           } 
/* 624 */           if (dto.getElc070().doubleValue() >= 0.0D) {
/* 625 */             if (dto.getElc064().doubleValue() > 0.0D) {
/* 626 */               onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 627 */               onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 628 */               onceBenefitItemDTO.setAaa036("300101");
/* 629 */               benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 630 */               onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 631 */               onceBenefitItemDTO.setAae019(dto.getElc064());
/* 632 */               onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 633 */               onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 634 */               onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 635 */               onceBenefitItemDTO.setEac063(dto.getElc064());
/* 636 */               onceBenefitList.add(onceBenefitItemDTO);
/*     */             } 
/* 638 */             if (dto.getElc067().doubleValue() > 0.0D) {
/* 639 */               onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 640 */               onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 641 */               onceBenefitItemDTO.setAaa036("300015");
/* 642 */               benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 643 */               onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 644 */               onceBenefitItemDTO.setAae019(Double.valueOf(dto.getElc067().doubleValue() * -1.0D));
/* 645 */               onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 646 */               onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 647 */               onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 648 */               onceBenefitItemDTO.setEac063(Double.valueOf(dto.getElc067().doubleValue() * -1.0D));
/* 649 */               onceBenefitList.add(onceBenefitItemDTO);
/*     */             } 
/*     */           } 
/* 652 */           if (dto.getElc071().doubleValue() >= 0.0D) {
/* 653 */             if (dto.getElc065().doubleValue() > 0.0D) {
/* 654 */               onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 655 */               onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 656 */               onceBenefitItemDTO.setAaa036("300102");
/* 657 */               benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 658 */               onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 659 */               onceBenefitItemDTO.setAae019(dto.getElc065());
/* 660 */               onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 661 */               onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 662 */               onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 663 */               onceBenefitItemDTO.setEac063(dto.getElc065());
/* 664 */               onceBenefitList.add(onceBenefitItemDTO);
/*     */             } 
/* 666 */             if (dto.getElc068().doubleValue() > 0.0D) {
/* 667 */               onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 668 */               onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 669 */               onceBenefitItemDTO.setAaa036("300019");
/* 670 */               benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 671 */               onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 672 */               onceBenefitItemDTO.setAae019(Double.valueOf(dto.getElc068().doubleValue() * -1.0D));
/* 673 */               onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 674 */               onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 675 */               onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 676 */               onceBenefitItemDTO.setEac063(Double.valueOf(dto.getElc068().doubleValue() * -1.0D));
/* 677 */               onceBenefitList.add(onceBenefitItemDTO);
/*     */             } 
/*     */           } 
/* 680 */           if (dto.getElc056().doubleValue() > 0.0D) {
/* 681 */             onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 682 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 683 */             onceBenefitItemDTO.setAaa036("300003");
/* 684 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 685 */             onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 686 */             onceBenefitItemDTO.setAae019(dto.getElc056());
/* 687 */             onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 688 */             onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 689 */             onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 690 */             onceBenefitItemDTO.setEac063(dto.getElc056());
/* 691 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           } 
/* 693 */           if (dto.getElc059().doubleValue() > 0.0D) {
/* 694 */             onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 695 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 696 */             onceBenefitItemDTO.setAaa036("300014");
/* 697 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 698 */             onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 699 */             onceBenefitItemDTO.setAae019(Double.valueOf(dto.getElc059().doubleValue() * -1.0D));
/* 700 */             onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 701 */             onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 702 */             onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 703 */             onceBenefitItemDTO.setEac063(Double.valueOf(dto.getElc059().doubleValue() * -1.0D));
/* 704 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           } 
/*     */ 
/*     */           
/* 708 */           if (dto.getElc075().doubleValue() > 0.0D) {
/* 709 */             onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 710 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 711 */             onceBenefitItemDTO.setAaa036("300020");
/* 712 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 713 */             onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 714 */             onceBenefitItemDTO.setAae019(dto.getElc075());
/* 715 */             onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 716 */             onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 717 */             onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 718 */             onceBenefitItemDTO.setEac063(dto.getElc075());
/* 719 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           } 
/* 721 */           if (dto.getElc092().doubleValue() > 0.0D) {
/* 722 */             onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 723 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 724 */             onceBenefitItemDTO.setAaa036("300022");
/* 725 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 726 */             onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 727 */             onceBenefitItemDTO.setAae019(dto.getElc092());
/* 728 */             onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 729 */             onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 730 */             onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 731 */             onceBenefitItemDTO.setEac063(dto.getElc092());
/* 732 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           } 
/* 734 */           if (dto.getElc095().doubleValue() > 0.0D) {
/* 735 */             onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 736 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 737 */             onceBenefitItemDTO.setAaa036("300023");
/* 738 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 739 */             onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 740 */             onceBenefitItemDTO.setAae019(dto.getElc095());
/* 741 */             onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 742 */             onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 743 */             onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 744 */             onceBenefitItemDTO.setEac063(dto.getElc095());
/* 745 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           } 
/* 747 */           if (dto.getElc098().doubleValue() > 0.0D) {
/* 748 */             onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 749 */             onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 750 */             onceBenefitItemDTO.setAaa036("300024");
/* 751 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 752 */             onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 753 */             onceBenefitItemDTO.setAae019(dto.getElc098());
/* 754 */             onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 755 */             onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 756 */             onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 757 */             onceBenefitItemDTO.setEac063(dto.getElc098());
/* 758 */             onceBenefitList.add(onceBenefitItemDTO);
/*     */           } 
/*     */           
/* 761 */           OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 762 */           onceBenefitEventBS.setItems(onceBenefitList);
/*     */           
/* 764 */           OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 765 */           BeanUtil.propertyCopy(dto, onceBenefitDTO);
/* 766 */           onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 767 */           onceBenefitDTO.setEae003("30");
/* 768 */           onceBenefitDTO.setEac046(dto.getEac046());
/* 769 */           onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 770 */           onceBenefitEventBS.save();
/* 771 */           AuditManager.addAudit(aaz002);
/*     */         } 
/*     */       } else {
/* 774 */         if (dto.getElc075().doubleValue() > 0.0D) {
/* 775 */           onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 776 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 777 */           onceBenefitItemDTO.setAaa036("300020");
/* 778 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 779 */           onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 780 */           onceBenefitItemDTO.setAae019(dto.getElc075());
/* 781 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 782 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 783 */           onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 784 */           onceBenefitItemDTO.setEac063(dto.getElc075());
/* 785 */           onceBenefitList.add(onceBenefitItemDTO);
/*     */         } 
/* 787 */         if (dto.getEac046().doubleValue() != 0.0D) {
/* 788 */           onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 789 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 790 */           onceBenefitItemDTO.setAaa036("300016");
/* 791 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 792 */           onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 793 */           onceBenefitItemDTO.setAae019(Double.valueOf(dto.getEac046().doubleValue() - dto.getElc075().doubleValue()));
/* 794 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 795 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 796 */           onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 797 */           onceBenefitItemDTO.setEac063(Double.valueOf(dto.getEac046().doubleValue() - dto.getElc075().doubleValue()));
/* 798 */           onceBenefitList.add(onceBenefitItemDTO);
/*     */         } 
/* 800 */         OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 801 */         onceBenefitEventBS.setItems(onceBenefitList);
/*     */         
/* 803 */         OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 804 */         BeanUtil.propertyCopy(dto, onceBenefitDTO);
/* 805 */         onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 806 */         onceBenefitDTO.setEae003("30");
/* 807 */         onceBenefitDTO.setEac046(dto.getEac046());
/* 808 */         onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 809 */         onceBenefitEventBS.save();
/* 810 */         AuditManager.addAudit(aaz002);
/*     */       } 
/*     */     }
/*     */     
/* 814 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 825 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 841 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\accident\AccidentVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
