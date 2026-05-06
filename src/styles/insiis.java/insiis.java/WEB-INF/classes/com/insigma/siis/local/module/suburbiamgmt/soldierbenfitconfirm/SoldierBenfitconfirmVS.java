/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.soldierbenfitconfirm;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageTransoutApplyEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.SuburbiaAccountDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitPayQueryDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.ListDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.NewBenefitConfirmBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.SoldierBenfitconfirmBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.SoldierBenfitconfirmSaveDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.soldierbenfitconfirm.SoldierBenfitconfirmFormDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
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
/*     */ public class SoldierBenfitconfirmVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitConfirmDTO basicVerify(Long aac001, Long aac006) throws AppException {
/*  60 */     BenefitConfirmDTO dto = new BenefitConfirmDTO();
/*  61 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  64 */     PeopleInsuranceDTO personelDto = (new PersonnelCollectBS())
/*  65 */       .getPersonInsureInfoByStatus(aac001, "12");
/*     */     
/*  67 */     PeopleInsuranceDTO personelDto1 = (new PersonnelCollectBS())
/*  68 */       .getPersonInsureInfoByStatus(aac001, "17");
/*     */ 
/*     */ 
/*     */     
/*  72 */     (new NewBenefitConfirmBS()).checkIsRetire(aac001);
/*     */ 
/*     */     
/*  75 */     Long today = Long.valueOf(Long.parseLong(DateUtil.formatDate(HBUtil.getSysdate())
/*  76 */           .replaceAll("-", "")) / 100L);
/*  77 */     Long retire = Long.valueOf(aac006.longValue() / 100L);
/*  78 */     retire = Long.valueOf(retire.longValue() + 6000L);
/*  79 */     if (retire.intValue() > today.intValue()) {
/*  80 */       throw new AppException("璇ヤ汉鍛樿" + retire.toString().substring(0, 4) + 
/*  81 */           "骞? + retire.toString().substring(4, 6) + "鏈堟墠鍒伴€€浼戝勾榫?");
/*     */     }
/*     */ 
/*     */     
/*  85 */     String field = "sbp_benefitpay.F_CalcSuburbiaRealMonths( " + aac001 + 
/*  86 */       "," + personelDto.getAaz159() + ")";
/*  87 */     String avgWage = HBUtil.getValueFromTab(field, "dual", "");
/*     */ 
/*     */ 
/*     */     
/*  91 */     Long Paymentyear = Long.valueOf(avgWage);
/*  92 */     if (Paymentyear.longValue() > 180L) {
/*  93 */       Paymentyear = new Long(180L);
/*     */     }
/*     */ 
/*     */     
/*  97 */     dto = (new NewBenefitConfirmBS()).calage(aac001);
/*  98 */     Long aac003_year = Long.valueOf(dto.getAac033().longValue() / 10000L);
/*  99 */     if (aac003_year.longValue() < 1900L) {
/* 100 */       throw new AppException("璇ヤ汉鍛橀娆″弬淇濇椂闂撮敊璇?");
/*     */     }
/* 102 */     Long aac006_year = Long.valueOf(aac006.longValue() / 10000L);
/* 103 */     if (aac006_year.longValue() < 1000L) {
/* 104 */       throw new AppException("璇ヤ汉鍛樺嚭韬勾鏈堥敊璇?");
/*     */     }
/* 106 */     if (Arith.sub(aac003_year.longValue(), Arith.add(aac006_year.longValue(), 60.0D)) > 15.0D && 
/* 107 */       Paymentyear.longValue() < 15L) {
/* 108 */       throw new AppException("璇ヤ汉鍛樼殑瀹為檯缂磋垂骞撮檺灏忎簬15骞?");
/*     */     }
/*     */ 
/*     */     
/* 112 */     dto.setAae201(Paymentyear);
/*     */ 
/*     */     
/* 115 */     BenefitConfirmDTO dto3 = new BenefitConfirmDTO();
/* 116 */     dto3 = (new NewBenefitConfirmBS()).checkReCalc(aac001);
/* 117 */     CopyIgnoreProperty.copy(dto3, dto);
/*     */ 
/*     */     
/* 120 */     List<Icn2> icn2List = sess.createQuery("from Icn2 a where a.id.aac001=:aac001 and a.id.aae140='12'").setLong("aac001", aac001.longValue()).list();
/*     */     
/* 122 */     BenefitConfirmDTO dto2 = new BenefitConfirmDTO();
/* 123 */     dto2 = (new NewBenefitConfirmBS()).findStreet(aac001);
/* 124 */     dto.setEab009(dto2.getEab009());
/* 125 */     dto.setAab301(dto2.getAab301());
/* 126 */     dto.setEab030(dto2.getEab030());
/* 127 */     dto.setAac009(dto2.getAac009());
/* 128 */     dto.setAac013(dto2.getAac013());
/* 129 */     dto.setAaz159(personelDto.getAaz159());
/* 130 */     dto.setAaz159s(personelDto1.getAaz159());
/* 131 */     return dto;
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
/*     */   public BenefitConfirmDTO calSoldier(Long aac001, Long aaz159, Long aaz159s, String aic162, Long aae201, Long aac022, Long eae007) throws AppException {
/* 145 */     BenefitConfirmDTO dto = new BenefitConfirmDTO();
/* 146 */     Long now_time = (new SysCal()).getPyym();
/* 147 */     OldBenfitconfirmBS bs1 = new OldBenfitconfirmBS();
/*     */ 
/*     */     
/* 150 */     OldageTransoutApplyEventBS bs = new OldageTransoutApplyEventBS();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 156 */     SuburbiaAccountDTO dto1 = BenefitPublicBS.getIncumbencySuburbiaAccount(
/* 157 */         aaz159, aaz159s);
/* 158 */     dto.setAic165(dto1.getAic165());
/* 159 */     dto.setEnc003(dto1.getEnc003());
/*     */     
/* 161 */     dto.setEnc005(dto1.getEnc005());
/*     */     
/* 163 */     dto.setAic167(dto1.getAic167());
/*     */ 
/*     */     
/* 166 */     SuburbiaAccountDTO dto2 = 
/* 167 */       BenefitPublicBS.getArmyIncumbencySuburbiaAccount(aaz159, aac022);
/*     */     
/* 169 */     Long aac006 = null;
/* 170 */     aac006 = bs1.findaac006(aac001);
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
/* 181 */     if (aac006.longValue() < 19510101L) {
/* 182 */       dto.setEnc002(Double.valueOf(Arith.mul(1145.0D, (aac022.longValue() / 12L))));
/* 183 */       dto.setEnc004(Double.valueOf(Arith.mul(260.7D, (aac022.longValue() / 12L))));
/* 184 */     } else if (aac006.longValue() >= 19510101L && aac006.longValue() <= 19511231L) {
/* 185 */       dto.setEnc002(Double.valueOf(Arith.mul(1235.0D, (aac022.longValue() / 12L))));
/* 186 */       dto.setEnc004(Double.valueOf(Arith.mul(285.25D, (aac022.longValue() / 12L))));
/* 187 */     } else if (aac006.longValue() >= 19520101L && aac006.longValue() <= 19521231L) {
/* 188 */       dto.setEnc002(Double.valueOf(Arith.mul(1355.0D, (aac022.longValue() / 12L))));
/* 189 */       dto.setEnc004(Double.valueOf(Arith.mul(317.0D, (aac022.longValue() / 12L))));
/* 190 */     } else if (aac006.longValue() >= 19530101L && aac006.longValue() <= 19531231L) {
/* 191 */       dto.setEnc002(Double.valueOf(Arith.mul(1512.5D, (aac022.longValue() / 12L))));
/* 192 */       dto.setEnc004(Double.valueOf(Arith.mul(358.75D, (aac022.longValue() / 12L))));
/* 193 */     } else if (aac006.longValue() >= 19540101L && aac006.longValue() <= 19551231L) {
/* 194 */       dto.setEnc002(Double.valueOf(Arith.mul(1700.0D, (aac022.longValue() / 12L))));
/* 195 */       dto.setEnc004(Double.valueOf(Arith.mul(401.25D, (aac022.longValue() / 12L))));
/*     */     } else {
/* 197 */       dto.setEnc002(Double.valueOf(Arith.mul(1800.0D, (aac022.longValue() / 12L))));
/* 198 */       dto.setEnc004(Double.valueOf(Arith.mul(395.0D, (aac022.longValue() / 12L))));
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 206 */     dto.setEnc006(Double.valueOf(0.0D));
/*     */ 
/*     */     
/* 209 */     NewBenefitConfirmBS bs2 = new NewBenefitConfirmBS();
/* 210 */     Double cc = Double.valueOf(0.0D);
/*     */     
/* 212 */     cc = bs2.findac61(aac001);
/* 213 */     Long bbb = null;
/* 214 */     Ac01 ac01_1 = bs1.foundsfz(aac001);
/* 215 */     bbb = ac01_1.getAac007();
/*     */     
/* 217 */     double common_pay = (new YearPolicyParaBS()).getYearPolicyPara("14", (
/* 218 */         new SysCal()).getPyym());
/*     */ 
/*     */     
/* 221 */     Double year_pay = Double.valueOf(0.0D);
/*     */     
/* 223 */     Double aae201_year = Double.valueOf(
/* 224 */         Long.valueOf((aae201.longValue() + aac022.longValue()) / 12L).longValue());
/*     */     
/* 226 */     if (aae201_year.doubleValue() < 6.0D) {
/* 227 */       year_pay = Double.valueOf(aae201_year.doubleValue() * 1.0D);
/*     */     }
/* 229 */     else if (6.0D <= aae201_year.doubleValue() && aae201_year.doubleValue() < 11.0D) {
/*     */       
/* 231 */       year_pay = Double.valueOf(5.0D + (aae201_year.doubleValue() - 5.0D) * 2.0D);
/*     */     }
/* 233 */     else if (aae201_year.doubleValue() >= 11.0D) {
/* 234 */       year_pay = Double.valueOf(15.0D + (aae201_year.doubleValue() - 10.0D) * 3.0D);
/*     */     } 
/*     */ 
/*     */     
/* 238 */     Double year_pay1 = Double.valueOf(0.0D);
/* 239 */     Double aae201_year1 = Double.valueOf(
/* 240 */         Long.valueOf(aae201.longValue() / 12L).longValue());
/* 241 */     if (aae201_year1.doubleValue() < 6.0D) {
/* 242 */       year_pay1 = Double.valueOf(aae201_year1.doubleValue() * 1.0D);
/*     */     }
/* 244 */     else if (6.0D <= aae201_year1.doubleValue() && aae201_year1.doubleValue() < 11.0D) {
/*     */       
/* 246 */       year_pay1 = Double.valueOf(5.0D + (aae201_year1.doubleValue() - 5.0D) * 2.0D);
/*     */     }
/* 248 */     else if (aae201_year1.doubleValue() >= 11.0D) {
/* 249 */       year_pay1 = Double.valueOf(15.0D + (aae201_year1.doubleValue() - 10.0D) * 3.0D);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 254 */     double common_pay1 = (new YearPolicyParaBS()).getYearPolicyPara("15", (
/* 255 */         new SysCal()).getPyym());
/*     */ 
/*     */     
/* 258 */     List<ListDTO> list = new ArrayList<ListDTO>();
/*     */ 
/*     */     
/* 261 */     ListDTO listdto4 = new ListDTO();
/* 262 */     listdto4.setAaa036("120005");
/* 263 */     listdto4.setAae019(Double.valueOf(common_pay1));
/* 264 */     listdto4.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), common_pay1)));
/* 265 */     listdto4.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 266 */     list.add(listdto4);
/*     */ 
/*     */     
/* 269 */     OldBenfitconfirmBS bs22 = new OldBenfitconfirmBS();
/* 270 */     Integer month = Integer.valueOf(139);
/* 271 */     month = bs22.findperson_age(aac001, eae007);
/*     */     
/* 273 */     ListDTO listdto7 = new ListDTO();
/* 274 */     listdto7.setAaa036("121009");
/* 275 */     listdto7.setAae019(Double.valueOf(Arith.div(dto.getEnc002().doubleValue(), month.intValue(), 2)));
/* 276 */     listdto7.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 277 */     listdto7.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getEnc002().doubleValue(), month.intValue(), 2))));
/* 278 */     list.add(listdto7);
/*     */     
/* 280 */     ListDTO listdtoa = new ListDTO();
/* 281 */     listdtoa.setAaa036("121010");
/* 282 */     listdtoa.setAae019(Double.valueOf(Arith.div(dto.getEnc004().doubleValue(), month.intValue(), 2)));
/* 283 */     listdtoa.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 284 */     listdtoa.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getEnc004().doubleValue(), month.intValue(), 2))));
/* 285 */     list.add(listdtoa);
/*     */     
/* 287 */     ListDTO listdto8 = new ListDTO();
/* 288 */     listdto8.setAaa036("121011");
/* 289 */     listdto8.setAae019(Double.valueOf(year_pay.doubleValue() - year_pay1.doubleValue()));
/* 290 */     listdto8.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 291 */     listdto8.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), year_pay.doubleValue() - year_pay1.doubleValue())));
/* 292 */     list.add(listdto8);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 298 */     HBSession sess = HBUtil.getHBSession();
/* 299 */     String hql2 = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='12')";
/*     */     
/* 301 */     Query query2 = sess.createQuery(hql2);
/* 302 */     query2.setLong("aac001", aac001.longValue());
/* 303 */     List<Ac61> list_ac61 = query2.list();
/*     */     
/* 305 */     List<BenefitPayQueryDTO> grid2 = new ArrayList<BenefitPayQueryDTO>();
/* 306 */     BenefitItemDTO benefitItemDTO = null;
/* 307 */     Double aa = Double.valueOf(0.0D);
/*     */     
/* 309 */     for (Ac61 ac61 : list_ac61) {
/*     */       
/* 311 */       if (!ac61.getAaa036().equals("121004")) {
/* 312 */         ListDTO dto9 = new ListDTO();
/* 313 */         BeanUtil.propertyCopy(ac61, dto9);
/*     */         
/* 315 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(dto9.getAaa036());
/* 316 */         dto9.setAaa037(benefitItemDTO.getAaa037());
/* 317 */         if (ac61.getAae041().longValue() <= now_time.intValue() && ac61.getAae041() != null && (
/* 318 */           ac61.getAae042() == null || ac61.getAae042().longValue() >= now_time.intValue())) {
/* 319 */           aa = Double.valueOf(aa.doubleValue() + ac61.getAae019().doubleValue());
/*     */         }
/*     */         
/* 322 */         list.add(dto9);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 327 */     Double eic009 = Double.valueOf(Math.ceil((aa.doubleValue() + year_pay.doubleValue() - year_pay1.doubleValue() + 
/* 328 */           Arith.div(dto.getEnc002().doubleValue(), month.intValue(), 2) + 
/* 329 */           common_pay1) * 10.0D) / 10.0D);
/*     */     
/* 331 */     DecimalFormat df5 = new DecimalFormat("0.0");
/* 332 */     dto.setEic009(Double.valueOf(df5.format(eic009)));
/*     */ 
/*     */ 
/*     */     
/* 336 */     ListDTO listdto44 = new ListDTO();
/* 337 */     listdto44.setAaa036("121004");
/*     */     
/* 339 */     listdto44.setEac062(Integer.valueOf(0));
/* 340 */     listdto44.setAae019(
/*     */ 
/*     */         
/* 343 */         Double.valueOf(Arith.round(Arith.sub(eic009.doubleValue(), aa.doubleValue() + year_pay.doubleValue() - year_pay1.doubleValue() + Arith.div(dto.getEnc002().doubleValue(), month.intValue(), 2) + common_pay1), 2)));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 348 */     listdto44.setEac063(Double.valueOf(0.0D));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 353 */     list.add(listdto44);
/*     */ 
/*     */ 
/*     */     
/* 357 */     dto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*     */ 
/*     */ 
/*     */     
/* 361 */     if (eae007.intValue() >= 201101) {
/* 362 */       dto.setEac063(
/* 363 */           Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), common_pay1 + Arith.div(dto.getEnc002().doubleValue(), month.intValue(), 2) + year_pay.doubleValue() - year_pay1.doubleValue() + Double.valueOf((aae201_year.doubleValue() - aae201_year1.doubleValue()) * 3.0D).doubleValue())));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 370 */     else if (eae007.intValue() < 201101) {
/* 371 */       dto.setEac063(
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 380 */           Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), common_pay1 + Arith.div(dto.getEnc002().doubleValue(), month.intValue(), 2) + year_pay.doubleValue() - year_pay1.doubleValue()) + Arith.mul(Double.valueOf((aae201_year.doubleValue() - aae201_year1.doubleValue()) * 3.0D).doubleValue(), DateUtil.monthsBetween(201101, now_time.intValue()))));
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 385 */     for (int i = 0; i < list.size(); i++) {
/*     */ 
/*     */       
/* 388 */       Query aa17Query = 
/* 389 */         HBUtil.getHBSession()
/* 390 */         .createQuery(
/* 391 */           "select t.aaa037 from Aa17 t where aae140='12' and aaa036=:aaa036");
/* 392 */       aa17Query.setString("aaa036", ((ListDTO)list.get(i)).getAaa036());
/* 393 */       String aaa037 = (String)aa17Query.uniqueResult();
/* 394 */       ((ListDTO)list.get(i)).setAaa037(aaa037);
/*     */     } 
/*     */ 
/*     */     
/* 398 */     dto.setList(list);
/*     */ 
/*     */     
/* 401 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(SoldierBenfitconfirmFormDTO benefitConfirmFormDTO) throws AppException {
/* 407 */     Long now_time = (new SysCal()).getPyym();
/* 408 */     SoldierBenfitconfirmSaveDTO saveDTO = new SoldierBenfitconfirmSaveDTO();
/*     */ 
/*     */     
/* 411 */     Long aaz002 = null;
/* 412 */     aaz002 = BusinessLogBS.initializeBusLog("T20007", "2");
/* 413 */     saveDTO.setEie002("1");
/* 414 */     List<ListDTO> list = new ArrayList<ListDTO>();
/* 415 */     JSONArray jList = JSONArray.fromObject(benefitConfirmFormDTO.getListData());
/* 416 */     for (int i = 0; i < jList.size(); i++) {
/* 417 */       JSONObject jo = jList.getJSONObject(i);
/* 418 */       ListDTO listDTO = new ListDTO();
/* 419 */       listDTO.setAaa036(jo.getString("aaa036"));
/* 420 */       listDTO.setAae019(Double.valueOf(jo.getDouble("aae019")));
/* 421 */       list.add(listDTO);
/*     */     } 
/*     */ 
/*     */     
/* 425 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICN1");
/*     */     
/* 427 */     SysCal syscal = new SysCal();
/*     */     
/* 429 */     BeanUtil.propertyCopy(benefitConfirmFormDTO, saveDTO);
/* 430 */     saveDTO.setAaz002(aaz002);
/* 431 */     saveDTO.setAaz308(aaz308);
/* 432 */     saveDTO.setAae002(syscal.getPyym());
/* 433 */     saveDTO.setAae199(benefitConfirmFormDTO.getAaz001());
/* 434 */     saveDTO.setAae140("12");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 442 */     saveDTO.setAic165(Double.valueOf(Arith.add(benefitConfirmFormDTO.getAic165().doubleValue(), benefitConfirmFormDTO.getEnc003().doubleValue())));
/* 443 */     saveDTO.setEnc003(Double.valueOf(Arith.add(0.0D, 0.0D)));
/* 444 */     saveDTO.setEnc005(Double.valueOf(Arith.add(benefitConfirmFormDTO.getEnc005().doubleValue(), 0.0D)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 451 */     SoldierBenfitconfirmBS bs = new SoldierBenfitconfirmBS();
/* 452 */     bs.setSavedto(saveDTO);
/*     */ 
/*     */     
/* 455 */     List<BenefitConfirmItemDTO> items = new ArrayList<BenefitConfirmItemDTO>();
/* 456 */     BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/* 457 */     for (int k = 0; k < list.size(); k++) {
/* 458 */       BenefitConfirmItemDTO dto1 = new BenefitConfirmItemDTO();
/* 459 */       dto1.setAaz308(aaz308);
/* 460 */       dto1.setAaa036(((ListDTO)list.get(k)).getAaa036());
/* 461 */       dto1.setAae019(((ListDTO)list.get(k)).getAae019());
/* 462 */       items.add(dto1);
/*     */     } 
/*     */ 
/*     */     
/* 466 */     bs.setItems(items);
/*     */     
/* 468 */     bs.save();
/*     */ 
/*     */ 
/*     */     
/* 472 */     if (saveDTO.getEac063() != null && saveDTO.getEac063().doubleValue() > 0.0D) {
/*     */       
/* 474 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/* 475 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */       
/* 477 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 478 */       BeanUtil.propertyCopy(saveDTO, onceBenefitDTO);
/* 479 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 480 */       onceBenefitDTO.setEae003("12");
/* 481 */       onceBenefitDTO.setAaz001(saveDTO.getAae199());
/* 482 */       onceBenefitDTO.setEac046(benefitConfirmFormDTO.getEac063());
/* 483 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */ 
/*     */       
/* 486 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */ 
/*     */       
/* 489 */       for (int j = 0; j < list.size(); j++) {
/* 490 */         if (((ListDTO)list.get(j)).getAaa036().equals("120005") || ((ListDTO)list.get(j)).getAaa036().equals("121009") || ((ListDTO)list.get(j)).getAaa036().equals("121010") || ((ListDTO)list.get(j)).getAaa036().equals("121011")) {
/* 491 */           OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 492 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 493 */           onceBenefitItemDTO.setAaa036(((ListDTO)list.get(j)).getAaa036());
/* 494 */           onceBenefitItemDTO.setAae019(((ListDTO)list.get(j)).getAae019());
/* 495 */           onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 496 */           onceBenefitItemDTO.setAae042(null);
/* 497 */           onceBenefitItemDTO.setEac062(benefitConfirmFormDTO.getEac062());
/* 498 */           onceBenefitItemDTO.setEac063(benefitConfirmFormDTO.getEac063());
/* 499 */           onceBenefitList.add(onceBenefitItemDTO);
/*     */         } 
/*     */       } 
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
/* 535 */       onceBenefitEventBS.setItems(onceBenefitList);
/* 536 */       onceBenefitEventBS.save();
/*     */     } 
/*     */     
/* 539 */     AuditManager.addAudit(aaz002);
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
/* 552 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 564 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\soldierbenfitconfirm\SoldierBenfitconfirmVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
