/*     */ package WEB.com.insigma.siis.local.module.maternitymgmt.benefitconfirm;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.sysmanager.business.sysoprightacl.SysOpRightCommonBS;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.search.IntelligentSearchBS;
/*     */ import com.insigma.siis.local.business.common.search.PersonDetailsDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.CollectArrearageDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.injury.entity.SYWMessage;
/*     */ import com.insigma.siis.local.business.maternity.bs.BeneficSelectItrmDTO;
/*     */ import com.insigma.siis.local.business.maternity.bs.CalcMaternityBenefitDTO;
/*     */ import com.insigma.siis.local.business.maternity.bs.CheckAreadyConfirmOutDTO;
/*     */ import com.insigma.siis.local.business.maternity.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.maternity.bs.MaternityBenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.maternity.bs.MaternityBenefitConfirmEventBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseItemDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineDetailsDTO;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.module.maternitymgmt.benefitconfirm.MaternityBenefitConfirmFormDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MaternityBenefitConfirmVS
/*     */   extends VSSupport
/*     */ {
/*  64 */   String aac001 = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountInfoDTO getBankAccountInfo(Long aaz001) throws AppException {
/*  75 */     return BankAccountInfoBS.getBankAccountInfo(aaz001, "240");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountDTO getBankAcc(String aae136) throws AppException {
/*  86 */     return BankAccountPublic.getBankAcc(aae136);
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
/*     */   public CompanyInfoDTO checkJoinInsurance(Long aac001) throws AppException {
/* 101 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 102 */     MaternityBenefitConfirmEventBS matebs = new MaternityBenefitConfirmEventBS();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 108 */     PeopleInsuranceDTO personelDto = null;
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
/* 119 */     Query query_ac02 = 
/* 120 */       HBUtil.getHBSession()
/* 121 */       .createQuery(
/* 122 */         "from Ac02 a where a.aac001=:aac001 and a.aae140='20' and a.aac008='1'");
/* 123 */     query_ac02.setLong("aac001", aac001.longValue());
/* 124 */     List<Ac02> list = query_ac02.list();
/*     */     
/* 126 */     SQLQuery query_ac02_1 = 
/* 127 */       HBUtil.getHBSession()
/* 128 */       .createSQLQuery(
/* 129 */         "select * from Ac02 a where a.aac001=:aac001 and a.aae140='40' and a.aac008='1' And Exists (Select 1 From Ac43 where Aac001 = a.Aac001 And Aaz159 = a.Aaz159 and aae140 ='40' And Aae003 Like '2019%' And aae017 ='0')");
/* 130 */     query_ac02_1.setLong("aac001", aac001.longValue());
/* 131 */     List<Ac02> list1 = query_ac02_1.list();
/* 132 */     if (list.size() <= 0 && list1.size() > 0) {
/* 133 */       personelDto = personnelCollectBS.getPersonInsureInfoByStatus(
/* 134 */           aac001, "40");
/*     */     } else {
/* 136 */       personelDto = personnelCollectBS.getPersonInsureInfoByStatus(
/* 137 */           aac001, "20");
/*     */     } 
/* 139 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/* 140 */     companyInfoDTO.setAaz001(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001());
/*     */     
/* 142 */     return (new MaternityBenefitConfirmEventBS())
/* 143 */       .findCompanyCode(companyInfoDTO);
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
/*     */   public CompanyInfoDTO checkaaz001(Long aac001, String amc020, Long aaz001) throws AppException {
/* 157 */     HBSession session = HBUtil.getHBSession();
/* 158 */     Long aaz001_1 = Long.valueOf(0L);
/* 159 */     if (DateUtil.getYM(amc020).intValue() < 201107) {
/* 160 */       CommonQueryBS query2 = new CommonQueryBS();
/* 161 */       query2.setConnection(session.connection());
/* 162 */       String sql2 = "SELECT max(aaz001) aaz001 FROM ac43 WHERE aae140 ='10' and aac001=" + 
/* 163 */         aac001 + 
/* 164 */         " and aae003 ='" + 
/* 165 */         DateUtil.getYM(amc020).intValue() + 
/* 166 */         "' and aaa121 in ('A20031','A10020')";
/* 167 */       query2.setQuerySQL(sql2);
/* 168 */       Vector<?> vector2 = query2.query();
/* 169 */       Iterator<?> iterator2 = vector2.iterator();
/* 170 */       if (iterator2.hasNext()) {
/* 171 */         while (iterator2.hasNext()) {
/* 172 */           HashMap tmp = (HashMap)iterator2.next();
/* 173 */           aaz001_1 = Long.valueOf(tmp.get("aaz001").toString());
/*     */         } 
/*     */       } else {
/* 176 */         aaz001_1 = aaz001;
/*     */       } 
/*     */     } else {
/* 179 */       CommonQueryBS query2 = new CommonQueryBS();
/* 180 */       query2.setConnection(session.connection());
/* 181 */       String sql2 = "SELECT max(aaz001) aaz001 FROM ac43 WHERE aae140 ='20' and aac001=" + 
/* 182 */         aac001 + 
/* 183 */         " and aae003 ='" + 
/* 184 */         DateUtil.getYM(amc020).intValue() + 
/* 185 */         "' and aaa121 in ('A20031','A10020','A10025')";
/* 186 */       query2.setQuerySQL(sql2);
/* 187 */       Vector<?> vector2 = query2.query();
/* 188 */       Iterator<?> iterator2 = vector2.iterator();
/* 189 */       if (iterator2.hasNext()) {
/* 190 */         while (iterator2.hasNext()) {
/* 191 */           HashMap tmp = (HashMap)iterator2.next();
/* 192 */           aaz001_1 = Long.valueOf(tmp.get("aaz001").toString());
/*     */         } 
/*     */       } else {
/* 195 */         aaz001_1 = aaz001;
/*     */       } 
/*     */     } 
/*     */     
/* 199 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/* 200 */     companyInfoDTO.setAaz001(aaz001_1);
/*     */     
/* 202 */     return (new MaternityBenefitConfirmEventBS())
/* 203 */       .findCompanyCode(companyInfoDTO);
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
/*     */   public boolean loadMaternityBenefitFlag() throws AppException {
/* 218 */     return SysOpRightCommonBS.checkIsHoldTheRight("400001");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CheckAreadyConfirmOutDTO> checkAreadyConfirm(Long aac001) throws AppException {
/* 229 */     return (new MaternityBenefitConfirmEventBS()).checkAreadyConfirm(aac001);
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
/*     */   public List<CollectArrearageDTO> retrieveOwe(Long aac001) throws AppException {
/* 244 */     String aae140 = "40";
/* 245 */     List<CollectArrearageDTO> oweList = (new PersonnelCollectBS())
/* 246 */       .getCollect(aac001.longValue(), aae140);
/*     */     
/* 248 */     if (oweList == null) {
/* 249 */       oweList = new ArrayList<CollectArrearageDTO>();
/*     */     }
/* 251 */     return oweList;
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
/*     */   public boolean checkContinuousCollect(Long aac001, String amc020) throws AppException {
/* 265 */     int lastMonth = DateUtil.getYM(amc020).intValue();
/* 266 */     lastMonth = DateUtil.addMonths(lastMonth, -1);
/* 267 */     boolean flag = (new MaternityBenefitConfirmEventBS())
/* 268 */       .checkInsureSixMonth(aac001, amc020);
/* 269 */     if (flag) {
/* 270 */       MaternityBenefitConfirmEventBS matebs = new MaternityBenefitConfirmEventBS();
/* 271 */       PropertyAlterDTO propertydto = matebs.getZM(aac001);
/* 272 */       if (propertydto.getEab014().equals("8")) {
/* 273 */         return (new PersonnelCollectBS()).checkCollectIsSequential(
/* 274 */             aac001.longValue(), "20", lastMonth, 12);
/*     */       }
/* 276 */       return (new PersonnelCollectBS()).checkCollectIsSequential(
/* 277 */           aac001.longValue(), "40", lastMonth, 12);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 282 */     return false;
/*     */   }
/*     */   
/*     */   public boolean checkOneYear(Long aac001, String amc020) throws AppException {
/* 286 */     return (new MaternityBenefitConfirmEventBS())
/* 287 */       .checkOneYear(aac001, amc020);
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
/*     */   public Double get12AveragePay(Long aac001, String amc020, Long aaz001) throws AppException {
/* 302 */     int lastMonth = DateUtil.addMonths(DateUtil.getYM(amc020).intValue(), 
/* 303 */         -1);
/* 304 */     Long aae003 = new Long(lastMonth);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 310 */     return (new MaternityBenefitConfirmEventBS()).get12AveragePay(aac001, 
/* 311 */         amc020, aaz001, aae003);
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
/*     */   public CalcMaternityBenefitDTO selectBenefit(Long aac001, String amc020) throws AppException {
/* 324 */     return (new MaternityBenefitConfirmEventBS()).selectBenefit(aac001, 
/* 325 */         amc020);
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
/*     */ 
/*     */ 
/*     */   
/*     */   public CalcMaternityBenefitDTO calcMaternityBenefit(Long aac001, String amc026, String amc024, Long amc028, Double emc001, String sum, String amc020, String amc030, String aaz313, String ekb020) throws AppException {
/* 347 */     return (new MaternityBenefitConfirmEventBS()).calcMaternityBenefit(
/* 348 */         aac001, amc026, amc024, amc028, emc001, sum, amc020, amc030, 
/* 349 */         aaz313, ekb020);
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
/*     */   public PersonDetailsDTO querySpouseinfo(String eac001) throws AppException {
/* 361 */     return (new IntelligentSearchBS()).getPersonByCode(eac001);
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
/*     */   public Long save(MaternityBenefitConfirmFormDTO maternityBenefitConfirmFormDTO) throws Exception {
/* 374 */     Long aaz002 = BusinessLogBS.initializeBusLog("M10001", "2");
/*     */     
/* 376 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "MC02");
/*     */     
/* 378 */     if (maternityBenefitConfirmFormDTO.getSendflag() != null && 
/* 379 */       !"".equals(maternityBenefitConfirmFormDTO.getSendflag())) {
/* 380 */       SYWMessage sywm = new SYWMessage();
/* 381 */       sywm.setAac001(maternityBenefitConfirmFormDTO.getAac001());
/* 382 */       sywm.setEac101(maternityBenefitConfirmFormDTO.getEac101s());
/* 383 */       sywm.setAae006(maternityBenefitConfirmFormDTO.getAae006s());
/* 384 */       sywm.setAae007(maternityBenefitConfirmFormDTO.getAae007s());
/* 385 */       sywm.setMessagecontent(
/* 386 */           maternityBenefitConfirmFormDTO.getMessagecontents());
/* 387 */       sywm.setSendflag(maternityBenefitConfirmFormDTO.getSendflag());
/* 388 */       sywm.setAddressee(maternityBenefitConfirmFormDTO.getAddressee());
/* 389 */       sywm.setAaz002(aaz002);
/* 390 */       sywm.setAaz308(aaz308);
/* 391 */       sywm.setAaa121("M10001");
/* 392 */       sywm.save();
/*     */     } 
/*     */     
/* 395 */     this.aac001 = maternityBenefitConfirmFormDTO.getAac001().toString();
/* 396 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 397 */     MaternityBenefitConfirmEventBS matebs = new MaternityBenefitConfirmEventBS();
/*     */ 
/*     */     
/* 400 */     PeopleInsuranceDTO personelDto = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 407 */     Query query_ac02 = 
/* 408 */       HBUtil.getHBSession()
/* 409 */       .createQuery(
/* 410 */         "from Ac02 a where a.aac001=:aac001 and a.aae140='20' and a.aac008='1'");
/* 411 */     query_ac02.setLong("aac001", maternityBenefitConfirmFormDTO.getAac001().longValue());
/* 412 */     List<Ac02> list = query_ac02.list();
/*     */     
/* 414 */     SQLQuery query_ac02_1 = 
/* 415 */       HBUtil.getHBSession()
/* 416 */       .createSQLQuery(
/* 417 */         "select * from Ac02 a where a.aac001=:aac001 and a.aae140='40' and a.aac008='1' And Exists (Select 1 From Ac43 where Aac001 = a.Aac001 And Aaz159 = a.Aaz159 and aae140 ='40' And Aae003 Like '2019%' And aae017 ='0')");
/* 418 */     query_ac02_1.setLong("aac001", maternityBenefitConfirmFormDTO.getAac001().longValue());
/* 419 */     List<Ac02> list1 = query_ac02_1.list();
/* 420 */     if (list.size() <= 0 && list1.size() > 0) {
/* 421 */       personelDto = personnelCollectBS.getPersonInsureInfoByStatus(
/* 422 */           maternityBenefitConfirmFormDTO.getAac001(), "40");
/*     */     } else {
/* 424 */       personelDto = personnelCollectBS.getPersonInsureInfoByStatus(
/* 425 */           maternityBenefitConfirmFormDTO.getAac001(), "20");
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 433 */     SysCal syscal = new SysCal();
/*     */     
/* 435 */     MaternityBenefitConfirmDTO maternityBenefitConfirmDTO = new MaternityBenefitConfirmDTO();
/*     */     
/* 437 */     BeanUtil.propertyCopy(maternityBenefitConfirmFormDTO, 
/* 438 */         maternityBenefitConfirmDTO);
/* 439 */     maternityBenefitConfirmDTO.setAae002(syscal.getPyym());
/* 440 */     maternityBenefitConfirmDTO.setAaz002(aaz002);
/* 441 */     maternityBenefitConfirmDTO.setAaz308(aaz308);
/*     */     
/* 443 */     maternityBenefitConfirmDTO.setAaz159(personelDto.getAaz159());
/*     */     
/* 445 */     MaternityBenefitConfirmEventBS maternityBenefitConfirmEventBS = new MaternityBenefitConfirmEventBS();
/* 446 */     maternityBenefitConfirmEventBS
/* 447 */       .setMaternityBenefitConfirmDTO(maternityBenefitConfirmDTO);
/* 448 */     List<BenefitConfirmItemDTO> items = new ArrayList<BenefitConfirmItemDTO>();
/* 449 */     JSONArray jList = JSONArray.fromObject(maternityBenefitConfirmFormDTO
/* 450 */         .getBenefitListData());
/* 451 */     for (int i = 0; i < jList.size(); i++) {
/* 452 */       JSONObject jObj = jList.getJSONObject(i);
/* 453 */       BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/* 454 */       dto.setAaz308(aaz308);
/* 455 */       dto.setAaa036(jObj.getString("aaa036"));
/* 456 */       dto.setAae019(Double.valueOf(jObj.getDouble("benefit")));
/* 457 */       items.add(dto);
/*     */     } 
/* 459 */     maternityBenefitConfirmEventBS.setItems(items);
/*     */     
/* 461 */     List<BeneficSelectItrmDTO> items1 = new ArrayList<BeneficSelectItrmDTO>();
/* 462 */     JSONArray List1 = JSONArray.fromObject(maternityBenefitConfirmFormDTO
/* 463 */         .getBenefitList1Data());
/* 464 */     for (int j = 0; j < List1.size(); j++) {
/* 465 */       JSONObject Obj1 = List1.getJSONObject(j);
/*     */       
/* 467 */       if (Obj1.containsKey("check") && (
/* 468 */         Obj1.getString("check").equals("1") || 
/* 469 */         Obj1.getString("check").equals("true"))) {
/* 470 */         BeneficSelectItrmDTO dto = new BeneficSelectItrmDTO();
/* 471 */         dto.setAaz308(aaz308);
/* 472 */         dto.setAmc029(Obj1.getString("amc029"));
/* 473 */         dto.setAae019(Double.valueOf(Obj1.getDouble("benefit")));
/* 474 */         items1.add(dto);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 479 */     maternityBenefitConfirmEventBS.setItems1(items1);
/* 480 */     maternityBenefitConfirmEventBS.save();
/*     */ 
/*     */     
/* 483 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, 
/* 484 */         "ACD1").longValue();
/*     */     
/* 486 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 487 */     for (int k = 0; k < jList.size(); k++) {
/* 488 */       JSONObject jObj = jList.getJSONObject(k);
/* 489 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 490 */       if (maternityBenefitConfirmFormDTO.getAaz313().equals("1")) {
/* 491 */         if (!jObj.getString("aaa036").equals("400001")) {
/* 492 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 493 */           onceBenefitItemDTO.setAaa036(jObj.getString("aaa036"));
/* 494 */           onceBenefitItemDTO.setAae019(Double.valueOf(jObj.getDouble("benefit")));
/* 495 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/*     */           
/* 497 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 498 */           onceBenefitItemDTO.setEac062(new Long(1L));
/* 499 */           onceBenefitItemDTO.setEac063(Double.valueOf(jObj.getDouble("benefit")));
/* 500 */           onceBenefitList.add(onceBenefitItemDTO);
/*     */         } 
/*     */       } else {
/* 503 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 504 */         onceBenefitItemDTO.setAaa036(jObj.getString("aaa036"));
/* 505 */         onceBenefitItemDTO.setAae019(Double.valueOf(jObj.getDouble("benefit")));
/* 506 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/*     */         
/* 508 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 509 */         onceBenefitItemDTO.setEac062(new Long(1L));
/* 510 */         onceBenefitItemDTO.setEac063(Double.valueOf(jObj.getDouble("benefit")));
/* 511 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/*     */     } 
/* 514 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 515 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 517 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 518 */     BeanUtil.propertyCopy(maternityBenefitConfirmDTO, onceBenefitDTO);
/* 519 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 520 */     onceBenefitDTO.setEae003("40");
/* 521 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 522 */     onceBenefitEventBS.save();
/*     */     
/* 524 */     AuditManager.addAudit(aaz002);
/*     */ 
/*     */     
/* 527 */     if (maternityBenefitConfirmFormDTO.getAae145().trim().equals("21")) {
/*     */       
/* 529 */       PrintManager.addBillPrint("JX02010024", "", "YWRZID " + aaz002, 
/* 530 */           true, 1);
/*     */       
/* 532 */       PrintManager.addBillPrint("JX20800885", "", "aaz002 " + aaz002, 
/* 533 */           true, 1);
/*     */     } 
/*     */ 
/*     */     
/* 537 */     YgBS bs = new YgBS();
/* 538 */     YgDTO ygdto = new YgDTO();
/* 539 */     ygdto.setAaa121("M10001");
/* 540 */     ygdto.setAac001(maternityBenefitConfirmFormDTO.getAac001().toString());
/* 541 */     ygdto.setEae024("0");
/* 542 */     ygdto.setFunctionid("4028c7a416c2efdb0116c2f1d1a00003");
/* 543 */     ygdto.setFromdata("0");
/* 544 */     ygdto.setSyncStatus("I");
/* 545 */     ygdto.setSystemid("003");
/* 546 */     bs.jfjlbanli(ygdto);
/*     */ 
/*     */     
/* 549 */     return aaz002;
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 553 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 618 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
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
/*     */   public MedicineDetailsDTO getMedicineById(ExpenseItemDTO eiDTO) throws AppException {
/* 630 */     return (new MaternityBenefitConfirmEventBS()).getMedicineById(eiDTO);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\maternitymgmt\benefitconfirm\MaternityBenefitConfirmVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
