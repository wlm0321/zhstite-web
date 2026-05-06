/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.dbtkoldbenfitconfirm;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.oldage.bs.HistoryPayInfoDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.AllAroundQueryBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.DBTKOldBenfitconfirmBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.DBTKOldBenfitconfirmDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.DBTKOldBenfitconfirmSaveDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.ListDTO;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.oldagemgmt.benefitoncepay.BenefitOncePayFormDTO;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.dbtkoldbenfitconfirm.DBTKOldBenfitconfirmFormDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.text.DecimalFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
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
/*     */ public class DBTKOldBenfitconfirmVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<HistoryPayInfoDTO> retrieveHisPayInfo(Long aac001, Long eaz047) throws AppException {
/*  52 */     return (new AllAroundQueryBS()).retrieveHisPayInfo(aac001, eaz047);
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
/*     */   public List<DBTKOldBenfitconfirmDTO> basicVerify(Long aac001) throws AppException {
/*  64 */     DBTKOldBenfitconfirmBS bs = new DBTKOldBenfitconfirmBS();
/*  65 */     return bs.basicVerify(aac001);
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
/*     */   public DBTKOldBenfitconfirmDTO calculateBenefit(Long aac001, Double eic009, Long eae007) throws AppException {
/*  78 */     DBTKOldBenfitconfirmDTO dto = new DBTKOldBenfitconfirmDTO();
/*  79 */     dto.setAac001(aac001);
/*  80 */     dto.setEae007(eae007);
/*  81 */     dto.setEic009(eic009);
/*  82 */     DBTKOldBenfitconfirmBS bs = new DBTKOldBenfitconfirmBS();
/*  83 */     return bs.calculateBenefit(dto);
/*     */   }
/*     */   public DBTKOldBenfitconfirmDTO searchperson(Long aac001) throws AppException {
/*  86 */     DBTKOldBenfitconfirmBS bs = new DBTKOldBenfitconfirmBS();
/*  87 */     return bs.searchperson(aac001);
/*     */   }
/*     */   
/*     */   public DBTKOldBenfitconfirmDTO calSoldier(Long aac001, Long eae007, Long aac022, Long aic162t) throws AppException {
/*  91 */     Long now_time = (new SysCal()).getPyym();
/*  92 */     DBTKOldBenfitconfirmDTO dto = new DBTKOldBenfitconfirmDTO();
/*     */     
/*  94 */     double common_pay = (new YearPolicyParaBS()).getYearPolicyPara("14", (new SysCal()).getPyym());
/*     */ 
/*     */ 
/*     */     
/*  98 */     Long year_pay = null;
/*     */     
/* 100 */     if (aac022.longValue() < 6L) {
/* 101 */       year_pay = Long.valueOf(aac022.longValue() * 1L);
/*     */     }
/* 103 */     else if (6L <= aac022.longValue() && aac022.longValue() < 11L) {
/*     */       
/* 105 */       year_pay = Long.valueOf(5L + (aac022.longValue() - 5L) * 2L);
/*     */     }
/* 107 */     else if (aac022.longValue() >= 11L) {
/* 108 */       year_pay = Long.valueOf(15L + (aac022.longValue() - 11L) * 3L);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 113 */     double common_pay1 = (new YearPolicyParaBS()).getYearPolicyPara("15", (new SysCal()).getPyym());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 118 */     double paycount = 0.0D;
/*     */ 
/*     */ 
/*     */     
/* 122 */     DBTKOldBenfitconfirmBS bs = new DBTKOldBenfitconfirmBS();
/*     */     
/* 124 */     Integer aa = Integer.valueOf(139);
/*     */     
/* 126 */     aa = bs.findperson_age(aac001, eae007);
/*     */     
/* 128 */     paycount = 1405.7D * aac022.longValue() / aa.intValue();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 133 */     Double eic009 = Double.valueOf(Math.ceil(Arith.add((aac022.longValue() * 3L), Arith.add(10.0D, Arith.add(30.0D, Arith.add(paycount, Arith.add(common_pay1, Arith.add(common_pay, year_pay.longValue())))))) * 10.0D) / 10.0D);
/* 134 */     DecimalFormat df5 = new DecimalFormat("0.0");
/* 135 */     dto.setEic009(Double.valueOf(df5.format(eic009)));
/*     */ 
/*     */     
/* 138 */     List<ListDTO> list = new ArrayList<ListDTO>();
/* 139 */     ListDTO listdto = new ListDTO();
/*     */ 
/*     */     
/* 142 */     listdto.setAaa036("120001");
/* 143 */     listdto.setAae019(Double.valueOf(common_pay));
/*     */ 
/*     */     
/* 146 */     Integer month_record = null;
/* 147 */     month_record = bs.findoldperson_record(aac001, eae007);
/*     */ 
/*     */     
/* 150 */     if (month_record.intValue() == 0) {
/* 151 */       listdto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 152 */       listdto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), common_pay)));
/*     */     }
/* 154 */     else if (month_record.intValue() == 1) {
/*     */       
/* 156 */       listdto.setEac062(Integer.valueOf(0));
/* 157 */       listdto.setEac063(Double.valueOf(Arith.mul(0.0D, common_pay)));
/*     */     } 
/* 159 */     list.add(listdto);
/*     */ 
/*     */     
/* 162 */     ListDTO listdto1 = new ListDTO();
/* 163 */     listdto1.setAaa036("121009");
/* 164 */     listdto1.setAae019(Double.valueOf(paycount));
/* 165 */     listdto1.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 166 */     listdto1.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), paycount)));
/* 167 */     list.add(listdto1);
/*     */ 
/*     */ 
/*     */     
/* 171 */     ListDTO listdto2 = new ListDTO();
/* 172 */     listdto2.setAaa036("121011");
/* 173 */     listdto2.setAae019(Double.valueOf(year_pay.longValue()));
/*     */     
/* 175 */     listdto2.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 176 */     listdto2.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), year_pay.longValue())));
/* 177 */     list.add(listdto2);
/*     */ 
/*     */     
/* 180 */     ListDTO listdto3 = new ListDTO();
/* 181 */     listdto3.setAaa036("120005");
/* 182 */     listdto3.setAae019(Double.valueOf(common_pay1));
/* 183 */     listdto3.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 184 */     listdto3.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), common_pay1)));
/* 185 */     list.add(listdto3);
/*     */ 
/*     */     
/* 188 */     ListDTO listdto6 = new ListDTO();
/* 189 */     listdto6.setAaa036("121004");
/* 190 */     listdto6.setAae019(Double.valueOf(Arith.sub(eic009.doubleValue(), Arith.add((aac022.longValue() * 3L), Arith.add(10.0D, Arith.add(30.0D, Arith.add(paycount, Arith.add(common_pay1, Arith.add(common_pay, year_pay.longValue())))))))));
/* 191 */     listdto6.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 192 */     listdto6.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.sub(eic009.doubleValue(), Arith.add((aac022.longValue() * 3L), Arith.add(10.0D, Arith.add(30.0D, Arith.add(paycount, Arith.add(common_pay1, Arith.add(common_pay, year_pay.longValue()))))))))));
/* 193 */     list.add(listdto6);
/*     */ 
/*     */     
/* 196 */     ListDTO listdto8 = new ListDTO();
/* 197 */     listdto8.setAaa036("121922");
/* 198 */     listdto8.setAae019(Double.valueOf(10.0D));
/* 199 */     listdto8.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 200 */     listdto8.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 10.0D)));
/* 201 */     list.add(listdto8);
/*     */ 
/*     */     
/* 204 */     ListDTO listdto9 = new ListDTO();
/* 205 */     listdto9.setAaa036("121923");
/* 206 */     listdto9.setAae019(Double.valueOf((aac022.longValue() * 3L)));
/* 207 */     listdto9.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 208 */     listdto9.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Double.valueOf((aac022.longValue() * 3L)).doubleValue())));
/* 209 */     list.add(listdto9);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 215 */     Ac01 ac01_1 = bs.foundsfz(aac001);
/* 216 */     if (ac01_1.getAac007().longValue() == 1L) {
/* 217 */       ListDTO listDTO = new ListDTO();
/* 218 */       listDTO.setAaa036("121924");
/* 219 */       listDTO.setAae019(Double.valueOf(30.0D));
/* 220 */       listDTO.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 221 */       listDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 30.0D)));
/* 222 */       list.add(listDTO);
/*     */     } else {
/* 224 */       ListDTO listDTO = new ListDTO();
/* 225 */       listDTO.setAaa036("121924");
/* 226 */       listDTO.setAae019(Double.valueOf(30.0D));
/* 227 */       listDTO.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 228 */       listDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 30.0D)));
/* 229 */       list.add(listDTO);
/*     */     } 
/*     */     
/* 232 */     ListDTO listdto19 = new ListDTO();
/* 233 */     listdto19.setAaa036("122805");
/* 234 */     listdto19.setAae019(Double.valueOf(25.0D));
/* 235 */     listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 236 */     listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 25.0D)));
/* 237 */     list.add(listdto19);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 242 */     for (int i = 0; i < list.size(); i++) {
/*     */ 
/*     */       
/* 245 */       Query aa17Query = 
/* 246 */         HBUtil.getHBSession()
/* 247 */         .createQuery(
/* 248 */           "select t.aaa037 from Aa17 t where aae140='12' and aaa036=:aaa036");
/* 249 */       aa17Query.setString("aaa036", ((ListDTO)list.get(i)).getAaa036());
/* 250 */       String aaa037 = (String)aa17Query.uniqueResult();
/* 251 */       ((ListDTO)list.get(i)).setAaa037(aaa037);
/*     */     } 
/*     */ 
/*     */     
/* 255 */     dto.setList(list);
/* 256 */     dto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*     */ 
/*     */     
/* 259 */     if (month_record.intValue() == 0) {
/*     */       
/* 261 */       dto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), eic009.doubleValue())));
/* 262 */     } else if (month_record.intValue() == 1) {
/*     */       
/* 264 */       dto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.sub(eic009.doubleValue(), common_pay))));
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 270 */     return dto;
/*     */   }
/*     */   
/*     */   public DBTKOldBenfitconfirmDTO calCommon(Long aac001, Long eae007, Long aic162t) throws AppException {
/* 274 */     DBTKOldBenfitconfirmDTO dto = new DBTKOldBenfitconfirmDTO();
/* 275 */     Long now_time = (new SysCal()).getPyym();
/*     */     
/* 277 */     double common_pay = (new YearPolicyParaBS()).getYearPolicyPara("14", (
/* 278 */         new SysCal()).getPyym());
/* 279 */     List<ListDTO> list = new ArrayList<ListDTO>();
/*     */     
/* 281 */     Double eic009 = Double.valueOf(common_pay + 10.0D + 30.0D);
/* 282 */     ListDTO listdto = new ListDTO();
/* 283 */     listdto.setAaa036("120001");
/* 284 */     listdto.setAae019(Double.valueOf(common_pay));
/* 285 */     listdto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 286 */     listdto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), common_pay)));
/*     */     
/* 288 */     list.add(listdto);
/*     */     
/* 290 */     ListDTO listdto1 = new ListDTO();
/* 291 */     listdto1.setAaa036("121922");
/* 292 */     listdto1.setAae019(Double.valueOf(10.0D));
/* 293 */     listdto1.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 294 */     listdto1.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 10.0D)));
/* 295 */     list.add(listdto1);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 300 */     DBTKOldBenfitconfirmBS bs = new DBTKOldBenfitconfirmBS();
/*     */     
/* 302 */     Ac01 ac01_1 = bs.foundsfz(aac001);
/* 303 */     String aac013 = bs.findaac013(aac001);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 308 */     if (ac01_1.getAac007().longValue() == 1L) {
/* 309 */       ListDTO listDTO = new ListDTO();
/* 310 */       listDTO.setAaa036("121924");
/* 311 */       listDTO.setAae019(Double.valueOf(30.0D));
/* 312 */       listDTO.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 313 */       listDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 30.0D)));
/* 314 */       list.add(listDTO);
/*     */     } else {
/* 316 */       ListDTO listDTO = new ListDTO();
/* 317 */       listDTO.setAaa036("121924");
/* 318 */       listDTO.setAae019(Double.valueOf(30.0D));
/* 319 */       listDTO.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 320 */       listDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 30.0D)));
/* 321 */       list.add(listDTO);
/*     */     } 
/* 323 */     ListDTO listdto19 = new ListDTO();
/* 324 */     listdto19.setAaa036("122805");
/* 325 */     listdto19.setAae019(Double.valueOf(25.0D));
/* 326 */     listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 327 */     listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 25.0D)));
/* 328 */     list.add(listdto19);
/*     */     
/* 330 */     ListDTO listdto20 = new ListDTO();
/* 331 */     listdto20.setAaa036("121933");
/* 332 */     listdto20.setAae019(Double.valueOf(20.0D));
/* 333 */     listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 334 */     listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/* 335 */     list.add(listdto20);
/*     */     
/* 337 */     ListDTO listdto21 = new ListDTO();
/* 338 */     listdto21.setAaa036("121935");
/* 339 */     listdto21.setAae019(Double.valueOf(20.0D));
/* 340 */     listdto21.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 341 */     listdto21.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/* 342 */     list.add(listdto21);
/*     */ 
/*     */     
/* 345 */     ListDTO listdto22 = new ListDTO();
/* 346 */     if (aac013.equals("2")) {
/* 347 */       listdto22.setAaa036("121937");
/*     */     } else {
/* 349 */       listdto22.setAaa036("121938");
/*     */     } 
/* 351 */     listdto22.setAae019(Double.valueOf(20.0D));
/* 352 */     listdto22.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 353 */     listdto22.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/* 354 */     list.add(listdto22);
/*     */     
/* 356 */     ListDTO listdto23 = new ListDTO();
/* 357 */     if (aac013.equals("2")) {
/* 358 */       listdto23.setAaa036("121939");
/*     */     } else {
/* 360 */       listdto23.setAaa036("121940");
/*     */     } 
/* 362 */     listdto23.setAae019(Double.valueOf(20.0D));
/* 363 */     if (eae007.intValue() > 201901) {
/* 364 */       listdto23.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 365 */       listdto23.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/*     */     } else {
/* 367 */       listdto23.setEac062(Integer.valueOf(DateUtil.monthsBetween(201901, now_time.intValue())));
/* 368 */       listdto23.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201901, now_time.intValue()), 20.0D)));
/*     */     } 
/* 370 */     list.add(listdto23);
/*     */     
/* 372 */     ListDTO listdto24 = new ListDTO();
/* 373 */     if (aac013.equals("2")) {
/* 374 */       listdto24.setAaa036("121941");
/*     */     } else {
/* 376 */       listdto24.setAaa036("121942");
/*     */     } 
/* 378 */     listdto24.setAae019(Double.valueOf(20.0D));
/* 379 */     if (eae007.intValue() > 202001) {
/* 380 */       listdto24.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 381 */       listdto24.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/*     */     } else {
/* 383 */       listdto24.setEac062(Integer.valueOf(DateUtil.monthsBetween(202001, now_time.intValue())));
/* 384 */       listdto24.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(202001, now_time.intValue()), 20.0D)));
/*     */     } 
/* 386 */     list.add(listdto24);
/* 387 */     for (int i = 0; i < list.size(); i++) {
/*     */ 
/*     */       
/* 390 */       Query aa17Query = 
/* 391 */         HBUtil.getHBSession()
/* 392 */         .createQuery(
/* 393 */           "select t.aaa037 from Aa17 t where aae140='12' and aaa036=:aaa036");
/* 394 */       aa17Query.setString("aaa036", ((ListDTO)list.get(i)).getAaa036());
/* 395 */       String aaa037 = (String)aa17Query.uniqueResult();
/* 396 */       ((ListDTO)list.get(i)).setAaa037(aaa037);
/*     */     } 
/*     */     
/* 399 */     dto.setEic009(eic009);
/* 400 */     dto.setList(list);
/* 401 */     dto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 402 */     dto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), eic009.doubleValue())));
/*     */     
/* 404 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DBTKOldBenfitconfirmDTO calCommon_1(Long aac001, Long eae007, Long aic162t, String aac013) throws AppException {
/* 415 */     if (eae007.longValue() < 201812L) {
/* 416 */       throw new AppException("寰呴亣涓嶈兘鏃╀簬2018骞?2鏈?);
/*     */     }
/* 418 */     DBTKOldBenfitconfirmDTO dto = new DBTKOldBenfitconfirmDTO();
/* 419 */     Long now_time = (new SysCal()).getPyym();
/*     */     
/* 421 */     double common_pay = (new YearPolicyParaBS()).getYearPolicyPara("14", (
/* 422 */         new SysCal()).getPyym());
/* 423 */     List<ListDTO> list = new ArrayList<ListDTO>();
/*     */     
/* 425 */     Double eic009 = Double.valueOf(common_pay + 10.0D + 30.0D);
/* 426 */     ListDTO listdto = new ListDTO();
/* 427 */     listdto.setAaa036("120001");
/* 428 */     listdto.setAae019(Double.valueOf(common_pay));
/* 429 */     listdto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 430 */     listdto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), common_pay)));
/*     */     
/* 432 */     list.add(listdto);
/*     */     
/* 434 */     ListDTO listdto1 = new ListDTO();
/* 435 */     listdto1.setAaa036("121922");
/* 436 */     listdto1.setAae019(Double.valueOf(10.0D));
/* 437 */     listdto1.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 438 */     listdto1.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 10.0D)));
/* 439 */     list.add(listdto1);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 444 */     DBTKOldBenfitconfirmBS bs = new DBTKOldBenfitconfirmBS();
/*     */     
/* 446 */     Ac01 ac01_1 = bs.foundsfz(aac001);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 454 */     if (ac01_1.getAac007().longValue() == 1L) {
/* 455 */       ListDTO listDTO = new ListDTO();
/* 456 */       listDTO.setAaa036("121924");
/* 457 */       listDTO.setAae019(Double.valueOf(30.0D));
/* 458 */       listDTO.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 459 */       listDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 30.0D)));
/* 460 */       list.add(listDTO);
/*     */     } else {
/* 462 */       ListDTO listDTO = new ListDTO();
/* 463 */       listDTO.setAaa036("121924");
/* 464 */       listDTO.setAae019(Double.valueOf(30.0D));
/* 465 */       listDTO.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 466 */       listDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 30.0D)));
/* 467 */       list.add(listDTO);
/*     */     } 
/* 469 */     ListDTO listdto19 = new ListDTO();
/* 470 */     listdto19.setAaa036("122805");
/* 471 */     listdto19.setAae019(Double.valueOf(25.0D));
/* 472 */     listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 473 */     listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 25.0D)));
/* 474 */     list.add(listdto19);
/*     */     
/* 476 */     ListDTO listdto20 = new ListDTO();
/* 477 */     listdto20.setAaa036("121933");
/* 478 */     listdto20.setAae019(Double.valueOf(20.0D));
/* 479 */     listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 480 */     listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/* 481 */     list.add(listdto20);
/*     */     
/* 483 */     ListDTO listdto21 = new ListDTO();
/* 484 */     listdto21.setAaa036("121935");
/* 485 */     listdto21.setAae019(Double.valueOf(20.0D));
/* 486 */     listdto21.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 487 */     listdto21.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/* 488 */     list.add(listdto21);
/*     */     
/* 490 */     ListDTO listdto22 = new ListDTO();
/* 491 */     if (aac013.equals("2")) {
/* 492 */       listdto22.setAaa036("121937");
/*     */     } else {
/* 494 */       listdto22.setAaa036("121938");
/*     */     } 
/* 496 */     listdto22.setAae019(Double.valueOf(20.0D));
/* 497 */     listdto22.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 498 */     listdto22.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/* 499 */     list.add(listdto22);
/*     */     
/* 501 */     ListDTO listdto23 = new ListDTO();
/* 502 */     if (aac013.equals("2")) {
/* 503 */       listdto23.setAaa036("121939");
/*     */     } else {
/* 505 */       listdto23.setAaa036("121940");
/*     */     } 
/* 507 */     listdto23.setAae019(Double.valueOf(20.0D));
/* 508 */     if (eae007.intValue() > 201900) {
/* 509 */       listdto23.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 510 */       listdto23.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/*     */     } else {
/* 512 */       listdto23.setEac062(Integer.valueOf(DateUtil.monthsBetween(201901, now_time.intValue())));
/* 513 */       listdto23.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201901, now_time.intValue()), 20.0D)));
/*     */     } 
/* 515 */     list.add(listdto23);
/* 516 */     for (int i = 0; i < list.size(); i++) {
/*     */ 
/*     */       
/* 519 */       Query aa17Query = 
/* 520 */         HBUtil.getHBSession()
/* 521 */         .createQuery(
/* 522 */           "select t.aaa037 from Aa17 t where aae140='12' and aaa036=:aaa036");
/* 523 */       aa17Query.setString("aaa036", ((ListDTO)list.get(i)).getAaa036());
/* 524 */       String aaa037 = (String)aa17Query.uniqueResult();
/* 525 */       ((ListDTO)list.get(i)).setAaa037(aaa037);
/*     */     } 
/*     */     
/* 528 */     dto.setEic009(eic009);
/* 529 */     dto.setList(list);
/* 530 */     dto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 531 */     dto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), eic009.doubleValue())));
/*     */     
/* 533 */     return dto;
/*     */   }
/*     */   
/*     */   public void save(DBTKOldBenfitconfirmFormDTO benefitConfirmFormDTO) throws AppException {
/* 537 */     if (Long.parseLong(benefitConfirmFormDTO.getEae007()) < 201812L) {
/* 538 */       throw new AppException("寰呴亣涓嶈兘鏃╀簬2018骞?2鏈?);
/*     */     }
/* 540 */     Long now_time = (new SysCal()).getPyym();
/* 541 */     List<ListDTO> list = new ArrayList<ListDTO>();
/* 542 */     JSONArray jList = JSONArray.fromObject(benefitConfirmFormDTO.getListData());
/* 543 */     for (int i = 0; i < jList.size(); i++) {
/* 544 */       JSONObject jo = jList.getJSONObject(i);
/* 545 */       ListDTO dto = new ListDTO();
/* 546 */       dto.setAaa036(jo.getString("aaa036"));
/* 547 */       dto.setAae019(Double.valueOf(jo.getDouble("aae019")));
/* 548 */       dto.setEac062(Integer.valueOf(jo.getString("eac062")));
/* 549 */       list.add(dto);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 556 */     Long aaz002 = BusinessLogBS.initializeBusLog("T20001", "2");
/*     */     
/* 558 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICN1");
/*     */     
/* 560 */     SysCal syscal = new SysCal();
/* 561 */     DBTKOldBenfitconfirmSaveDTO saveDTO = new DBTKOldBenfitconfirmSaveDTO();
/* 562 */     benefitConfirmFormDTO.setAic162(String.valueOf(benefitConfirmFormDTO.getAic162().substring(0, 4)) + "-" + 
/* 563 */         benefitConfirmFormDTO.getAic162().substring(4, 6) + "-" + 
/* 564 */         benefitConfirmFormDTO.getAic162().substring(6, 8));
/* 565 */     BeanUtil.propertyCopy(benefitConfirmFormDTO, saveDTO);
/*     */ 
/*     */     
/* 568 */     saveDTO.setAaz002(aaz002);
/* 569 */     saveDTO.setAaz308(aaz308);
/* 570 */     saveDTO.setAae002(syscal.getPyym());
/* 571 */     saveDTO.setAae199(benefitConfirmFormDTO.getAaz001());
/* 572 */     saveDTO.setAae140("12");
/* 573 */     saveDTO.setAaz159(Long.valueOf(0L));
/*     */ 
/*     */     
/* 576 */     saveDTO.setAae201(Long.valueOf(0L));
/*     */     
/* 578 */     if (saveDTO.getAac022() == null) {
/* 579 */       saveDTO.setAac022(Long.valueOf(0L));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 585 */     saveDTO.setAic165(Double.valueOf(0.0D));
/* 586 */     saveDTO.setEnc002(Double.valueOf(0.0D));
/* 587 */     saveDTO.setEnc003(Double.valueOf(0.0D));
/* 588 */     saveDTO.setEnc004(Double.valueOf(0.0D));
/* 589 */     saveDTO.setEnc005(Double.valueOf(0.0D));
/* 590 */     saveDTO.setEnc006(Double.valueOf(0.0D));
/* 591 */     saveDTO.setAic167(Double.valueOf(0.0D));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 596 */     DBTKOldBenfitconfirmBS bs = new DBTKOldBenfitconfirmBS();
/* 597 */     bs.setSavedto(saveDTO);
/*     */ 
/*     */     
/* 600 */     List<BenefitConfirmItemDTO> items = new ArrayList<BenefitConfirmItemDTO>();
/*     */ 
/*     */ 
/*     */     
/* 604 */     for (int k = 0; k < list.size(); k++) {
/* 605 */       BenefitConfirmItemDTO dto1 = new BenefitConfirmItemDTO();
/* 606 */       dto1.setAaz308(aaz308);
/* 607 */       dto1.setAaa036(((ListDTO)list.get(k)).getAaa036());
/* 608 */       dto1.setAae019(((ListDTO)list.get(k)).getAae019());
/* 609 */       items.add(dto1);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 614 */     bs.setItems(items);
/*     */     
/* 616 */     bs.save();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 622 */     if (saveDTO.getEac063() != null && saveDTO.getEac063().doubleValue() > 0.0D) {
/*     */       
/* 624 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/* 625 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */       
/* 627 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 628 */       BeanUtil.propertyCopy(saveDTO, onceBenefitDTO);
/* 629 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 630 */       onceBenefitDTO.setEae003("12");
/* 631 */       onceBenefitDTO.setAaz001(saveDTO.getAae199());
/* 632 */       onceBenefitDTO.setEac046(benefitConfirmFormDTO.getEac063());
/* 633 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */       
/* 635 */       Integer aa = null;
/* 636 */       aa = bs.findoldperson_record1(saveDTO.getAac001());
/*     */       
/* 638 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 639 */       for (int j = 0; j < list.size(); j++) {
/* 640 */         OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 641 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 642 */         onceBenefitItemDTO.setAaa036(((ListDTO)list.get(j)).getAaa036());
/* 643 */         onceBenefitItemDTO.setAae019(((ListDTO)list.get(j)).getAae019());
/* 644 */         onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 645 */         onceBenefitItemDTO.setAae042(null);
/* 646 */         onceBenefitItemDTO.setEac062(benefitConfirmFormDTO.getEac062());
/*     */         
/* 648 */         onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(((ListDTO)list.get(j)).getAae019().doubleValue(), benefitConfirmFormDTO.getEac062().longValue())));
/* 649 */         if (((ListDTO)list.get(j)).getAaa036().equals("120001") && 
/* 650 */           aa.intValue() == 1) {
/* 651 */           onceBenefitItemDTO.setAae041(syscal.getPyym());
/* 652 */           onceBenefitItemDTO.setEac062(new Long(0L));
/* 653 */           onceBenefitItemDTO.setEac063(Double.valueOf(0.0D));
/*     */         } 
/*     */ 
/*     */         
/* 657 */         if (((ListDTO)list.get(j)).getAaa036().equals("121933")) {
/*     */ 
/*     */           
/* 660 */           onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 661 */           onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 662 */           onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*     */         } 
/*     */ 
/*     */         
/* 666 */         if (((ListDTO)list.get(j)).getAaa036().equals("121935")) {
/*     */ 
/*     */           
/* 669 */           onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 670 */           onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 671 */           onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*     */         } 
/*     */ 
/*     */         
/* 675 */         if (((ListDTO)list.get(j)).getAaa036().equals("121937") || ((ListDTO)list.get(j)).getAaa036().equals("121938")) {
/* 676 */           onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 677 */           onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 678 */           onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*     */         } 
/*     */ 
/*     */         
/* 682 */         if (((ListDTO)list.get(j)).getAaa036().equals("121939") || ((ListDTO)list.get(j)).getAaa036().equals("121940")) {
/* 683 */           if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() > 201900L) {
/* 684 */             onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 685 */             onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 686 */             onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*     */           } else {
/* 688 */             onceBenefitItemDTO.setAae041(Long.valueOf(201901L));
/* 689 */             onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201901, now_time.intValue())));
/* 690 */             onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201901, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*     */           } 
/*     */         }
/*     */         
/* 694 */         if (((ListDTO)list.get(j)).getAaa036().equals("121922")) {
/* 695 */           onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 696 */           onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 697 */           onceBenefitItemDTO.setEac063(Double.valueOf(((ListDTO)list.get(j)).getAae019().doubleValue() * (new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()))).longValue()));
/*     */         } 
/* 699 */         if (((ListDTO)list.get(j)).getAaa036().equals("121923")) {
/* 700 */           onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 701 */           onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 702 */           onceBenefitItemDTO.setEac063(Double.valueOf(((ListDTO)list.get(j)).getAae019().doubleValue() * (new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()))).longValue()));
/*     */         } 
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
/*     */ 
/*     */         
/* 738 */         if (((ListDTO)list.get(j)).getAaa036().equals("121924")) {
/* 739 */           Ac01 ac01_1 = bs.foundsfz(benefitConfirmFormDTO.getAac001());
/* 740 */           if (ac01_1.getAac007().longValue() == 1L) {
/* 741 */             onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 742 */             onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 743 */             onceBenefitItemDTO.setEac063(Double.valueOf(((ListDTO)list.get(j)).getAae019().doubleValue() * (new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()))).longValue()));
/*     */           } else {
/* 745 */             onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 746 */             onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 747 */             onceBenefitItemDTO.setEac063(Double.valueOf(((ListDTO)list.get(j)).getAae019().doubleValue() * (new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()))).longValue()));
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 753 */         if (((ListDTO)list.get(j)).getAaa036().equals("122805")) {
/*     */           
/* 755 */           onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 756 */           onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 757 */           onceBenefitItemDTO.setEac063(Double.valueOf(((ListDTO)list.get(j)).getAae019().doubleValue() * (new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()))).longValue()));
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 764 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */ 
/*     */       
/* 768 */       onceBenefitEventBS.setItems(onceBenefitList);
/* 769 */       onceBenefitEventBS.save();
/*     */     } 
/*     */ 
/*     */     
/* 773 */     AuditManager.addAudit(aaz002);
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
/* 784 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 796 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */     
/* 798 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitOncePayFormDTO takeBindingBankCard(Long aac001) throws AppException {
/* 809 */     DBTKOldBenfitconfirmBS bs = new DBTKOldBenfitconfirmBS();
/* 810 */     return bs.takeBindingBankCard(aac001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\dbtkoldbenfitconfirm\DBTKOldBenfitconfirmVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
