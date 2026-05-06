/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.enterbenefitconfirm;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptItemsDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcResultDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcRuleDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterbenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterbenefitConfirmEventBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.RecalDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RelationDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RetireAdminAuditDTO;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.business.ygzwutil.entity.Yg90;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class EnterbenefitConfirmVS
/*     */   extends VSSupport
/*     */ {
/*     */   public String judgeRescue(Long aac001) throws AppException {
/*  76 */     return (new EnterbenefitConfirmEventBS()).judgeRescue(aac001);
/*     */   }
/*     */   public String checkTreat(Long aac001) throws AppException {
/*  79 */     return (new EnterbenefitConfirmEventBS()).checkTreat(aac001);
/*     */   }
/*     */   
/*     */   public void searchaae010(String aae010, Long aac001) throws AppException {
/*  83 */     OldAgeArchivesAlterEventBS bs = new OldAgeArchivesAlterEventBS();
/*  84 */     bs.searchaae010(aae010, aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean findadvance(Long date) throws Exception {
/*  95 */     return (new EnterbenefitConfirmEventBS()).findadvance(date);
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
/*     */   public BankAccountDTO getBankAcc(String aae136) throws AppException {
/* 109 */     return BankAccountPublic.getBankAcc(aae136);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void getPerInfo_Qmcb(String aae135, String param1) throws AppException {
/* 119 */     (new EnterbenefitConfirmEventBS()).getPerInfo_Qmcb(aae135, param1);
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
/*     */   public RetireAdminAuditDTO canEnjoyFixBenefit(Long aac001, String param1) throws Exception {
/* 132 */     return (new EnterbenefitConfirmEventBS()).canEnjoyFixBenefit(aac001, param1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CalcRuleDTO> retrieveCalcRule(String aae140) throws AppException {
/* 141 */     return (new EnterbenefitConfirmEventBS()).retrieveCalcRule(aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RecalDTO checkReCalc(Long aac001) throws AppException {
/* 150 */     return (new EnterbenefitConfirmEventBS()).checkReCalc(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CalcResultDTO calcBenefit(List<CalcRuleDTO> iaa1Lst) throws AppException {
/* 159 */     return (new EnterbenefitConfirmEventBS()).calcBenefit(iaa1Lst);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void jiexi(Long aac001, String eac004) throws AppException {
/* 169 */     HBSession sess = HBUtil.getHBSession();
/* 170 */     List<Ac20> li_ac20 = sess.createQuery("from Ac20 where aae140 in('10','11','13') and aac001= " + aac001).list();
/* 171 */     for (int i = 0; i < li_ac20.size(); i++) {
/* 172 */       Long aaz159 = Long.valueOf(0L);
/* 173 */       aaz159 = ((Ac20)li_ac20.get(i)).getAaz159();
/* 174 */       Connection connection = sess.connection();
/* 175 */       CallableStatement proc = null;
/* 176 */       String msg = "";
/*     */       try {
/* 178 */         proc = connection.prepareCall("{ call Personcalculate.P_TUIXIUACCOUNTPRI(?,?,?,?) }");
/* 179 */         proc.setLong(1, aaz159.longValue());
/* 180 */         proc.setString(2, eac004);
/* 181 */         proc.registerOutParameter(3, 12);
/* 182 */         proc.registerOutParameter(4, 12);
/* 183 */         proc.execute();
/* 184 */         Integer ret = Integer.valueOf(proc.getInt(3));
/* 185 */         msg = proc.getString(4);
/* 186 */         if (ret.intValue() < 0) {
/* 187 */           throw new AppException("缁撴伅澶辫触" + msg);
/*     */         }
/* 189 */         if (proc != null)
/* 190 */           proc.close(); 
/* 191 */       } catch (Exception e) {
/* 192 */         throw new AppException(msg, e);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(EnterbenefitConfirmDTO enterbenefitConfirmDTO) throws AppException {
/* 204 */     YgDTO ygdto = new YgDTO();
/*     */     
/* 206 */     ygdto.setAac001((String)enterbenefitConfirmDTO.getAac001());
/*     */     
/* 208 */     ygdto.setSyncStatus("I");
/* 209 */     ygdto.setSystemid("003");
/* 210 */     ygdto.setFromdata("0");
/* 211 */     ygdto.setEae024("0");
/* 212 */     YgBS ygbs = new YgBS();
/*     */     
/* 214 */     SysCal syscal = new SysCal();
/*     */     
/* 216 */     Long aaz002 = null;
/* 217 */     if (enterbenefitConfirmDTO.getParams().equals("RTTRMT_CALC_CORP")) {
/* 218 */       aaz002 = BusinessLogBS.initializeBusLog("I10002", "2");
/* 219 */     } else if (enterbenefitConfirmDTO.getParams().equals("RTTRMT_CALC_GOV")) {
/* 220 */       aaz002 = BusinessLogBS.initializeBusLog("I10003", "2");
/* 221 */     } else if (enterbenefitConfirmDTO.getParams().equals("RTTRMT_CALC_CORP_PATCH") || enterbenefitConfirmDTO.getParams().equals("RTTRMT_CALC_CORP_XXZQ")) {
/* 222 */       aaz002 = BusinessLogBS.initializeBusLog("I10020", "2");
/*     */     } else {
/* 224 */       aaz002 = BusinessLogBS.initializeBusLog("I10023", "2");
/*     */     } 
/*     */     
/* 227 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC09");
/* 228 */     Long aac001 = enterbenefitConfirmDTO.getAac001();
/* 229 */     String aae140 = enterbenefitConfirmDTO.getAae140();
/*     */     
/* 231 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 232 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfoByStatus(aac001, aae140);
/*     */     
/* 234 */     enterbenefitConfirmDTO.setAaz159(personelDto.getAaz159());
/* 235 */     enterbenefitConfirmDTO.setAaz308(aaz308);
/* 236 */     enterbenefitConfirmDTO.setAae002(syscal.getPyym());
/* 237 */     enterbenefitConfirmDTO.setAaz002(aaz002);
/* 238 */     enterbenefitConfirmDTO.setAae199(enterbenefitConfirmDTO.getAaz001());
/* 239 */     if (enterbenefitConfirmDTO.getEie002() == null || !enterbenefitConfirmDTO.getEie002().equals("1")) {
/* 240 */       enterbenefitConfirmDTO.setEie002("0");
/*     */     }
/* 242 */     RelationDTO relationDTO = new RelationDTO();
/* 243 */     BeanUtil.propertyCopy(enterbenefitConfirmDTO, relationDTO);
/* 244 */     EnterbenefitConfirmEventBS enterbenefitConfirmEventBS = new EnterbenefitConfirmEventBS();
/* 245 */     AcceptConfirmDTO ic09DTO = new AcceptConfirmDTO();
/* 246 */     BeanUtil.propertyCopy(enterbenefitConfirmDTO, ic09DTO);
/* 247 */     ic09DTO.setEkc002(new Long(0L));
/* 248 */     ic09DTO.setEac115("0");
/* 249 */     ic09DTO.setAic334(DateUtil.strDateToNum(enterbenefitConfirmDTO.getAic334s()));
/*     */     
/* 251 */     if (enterbenefitConfirmDTO.getEic020() != null && enterbenefitConfirmDTO.getEic020().intValue() != 0) {
/* 252 */       ic09DTO.setEic072("1");
/*     */     } else {
/* 254 */       Long num = BankAccountInfoBS.loadSJSBMonth(aac001);
/* 255 */       if (num.longValue() > 0L) {
/* 256 */         ic09DTO.setEic072("2");
/*     */       }
/*     */     } 
/*     */     
/* 260 */     enterbenefitConfirmEventBS.setIc09DTO(ic09DTO);
/* 261 */     enterbenefitConfirmEventBS.setRelationDTO(relationDTO);
/* 262 */     String jsonstr = enterbenefitConfirmDTO.getGridresultData();
/* 263 */     List<String> aaa036Lst = new ArrayList<String>();
/* 264 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/* 265 */     List<BenefitConfirmItemDTO> ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 266 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 267 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 268 */       String aaa036 = jObj.getString("aaa036");
/* 269 */       Double aae019 = new Double(jObj.getString("eia008"));
/*     */       
/* 271 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 272 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 273 */       benefitConfirmItemDTO.setAaa036(aaa036);
/* 274 */       benefitConfirmItemDTO.setAae019(aae019);
/* 275 */       if (aae019.doubleValue() != 0.0D) {
/* 276 */         ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/* 278 */       aaa036Lst.add(aaa036);
/*     */     } 
/* 280 */     enterbenefitConfirmEventBS.setAc73ItemLst(ac73ItemLst);
/* 281 */     List<AcceptItemsDTO> iaa2ItemLst = new ArrayList<AcceptItemsDTO>();
/* 282 */     String iaa2Jsonstr = enterbenefitConfirmDTO.getIaa1data();
/* 283 */     JSONArray iaa2JsonArray = JSONArray.fromObject(iaa2Jsonstr);
/* 284 */     for (int j = 0; j < iaa2JsonArray.size(); j++) {
/* 285 */       JSONObject jObj = iaa2JsonArray.getJSONObject(j);
/* 286 */       AcceptItemsDTO eaa2DTO = new AcceptItemsDTO();
/* 287 */       eaa2DTO.setAaz308(aaz308);
/* 288 */       eaa2DTO.setEia003(jObj.getString("eia003"));
/* 289 */       eaa2DTO.setEia004(jObj.getString("eia004"));
/* 290 */       eaa2DTO.setEia008(jObj.getString("eia008"));
/* 291 */       iaa2ItemLst.add(eaa2DTO);
/*     */     } 
/* 293 */     enterbenefitConfirmEventBS.setIaa2ItemLst(iaa2ItemLst);
/* 294 */     enterbenefitConfirmEventBS.save();
/*     */ 
/*     */     
/* 297 */     Long aaz308_once = BusinessLogBS.initializeBusEvent(aaz002, "ACD1");
/* 298 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 299 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 300 */     for (int k = 0; k < ac73ItemLst.size(); k++) {
/* 301 */       String aaa036 = ((BenefitConfirmItemDTO)ac73ItemLst.get(k)).getAaa036();
/* 302 */       Double aae019 = ((BenefitConfirmItemDTO)ac73ItemLst.get(k)).getAae019();
/* 303 */       BenefitItemDTO benefitItemDTO = BenefitPayBS.getFixBenefitItem(aaa036);
/* 304 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 305 */       onceBenefitItemDTO.setAaz308(aaz308_once);
/* 306 */       onceBenefitItemDTO.setAaa036(aaa036);
/* 307 */       onceBenefitItemDTO.setAae019(aae019);
/* 308 */       if (benefitItemDTO.getEae004().equals("1")) {
/* 309 */         if (aaa036.equals("101962")) {
/* 310 */           onceBenefitItemDTO.setAae041(Long.valueOf(201201L));
/* 311 */           onceBenefitItemDTO.setAae042(Long.valueOf(201201L));
/*     */         } else {
/* 313 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 314 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/*     */         } 
/*     */       }
/* 317 */       if (benefitItemDTO.getEae004().equals("0")) {
/* 318 */         if (aaa036.equals("103075") || aaa036.equals("103067") || aaa036.equals("103068")) {
/* 319 */           onceBenefitItemDTO.setAae041(Long.valueOf(201201L));
/*     */         } else {
/* 321 */           onceBenefitItemDTO.setAae041(enterbenefitConfirmDTO.getEae007());
/*     */         } 
/*     */       }
/* 324 */       onceBenefitItemDTO.setEac062(enterbenefitConfirmDTO.getEac062());
/* 325 */       Double eac062 = new Double(enterbenefitConfirmDTO.getEac062().longValue());
/* 326 */       onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(enterbenefitConfirmDTO.getEac063().doubleValue(), eac062.doubleValue())));
/* 327 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 330 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveHistoryItems(aac001, enterbenefitConfirmDTO.getAae140());
/* 331 */     int flag = 0;
/* 332 */     List<FixBenefitItemDTO> aae019Lst = new ArrayList<FixBenefitItemDTO>(); int m;
/* 333 */     for (m = 0; m < oldLst.size(); m++) {
/* 334 */       String aaa036 = ((FixBenefitItemDTO)oldLst.get(m)).getAaa036();
/* 335 */       flag = 0;
/* 336 */       for (int n = 0; n < aaa036Lst.size(); n++) {
/* 337 */         if (aaa036.equals(aaa036Lst.get(n))) {
/* 338 */           flag = 1;
/*     */         }
/*     */       } 
/* 341 */       if (flag == 0) {
/* 342 */         aae019Lst.add(oldLst.get(m));
/*     */       }
/*     */     } 
/*     */     
/* 346 */     for (m = 0; m < aae019Lst.size(); m++) {
/* 347 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 348 */       onceBenefitItemDTO.setAaz308(aaz308_once);
/* 349 */       onceBenefitItemDTO.setAaa036(((FixBenefitItemDTO)aae019Lst.get(m)).getAaa036());
/* 350 */       onceBenefitItemDTO.setAae019(new Double(0.0D));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 359 */       onceBenefitItemDTO.setAae041(enterbenefitConfirmDTO.getEae007());
/* 360 */       onceBenefitItemDTO.setEac062(new Long(0L));
/* 361 */       onceBenefitItemDTO.setEac063(new Double(0.0D));
/* 362 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 365 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 367 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 368 */     BeanUtil.propertyCopy(enterbenefitConfirmDTO, onceBenefitDTO);
/* 369 */     onceBenefitDTO.setAaz001(enterbenefitConfirmDTO.getAae199());
/* 370 */     onceBenefitDTO.setEae003(enterbenefitConfirmDTO.getAae140());
/* 371 */     onceBenefitDTO.setAaz308(aaz308_once);
/* 372 */     onceBenefitDTO.setEac046(enterbenefitConfirmDTO.getEac063());
/* 373 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 374 */     onceBenefitEventBS.save();
/*     */     
/* 376 */     String eie001 = enterbenefitConfirmDTO.getEie001();
/* 377 */     Long eic020 = enterbenefitConfirmDTO.getEic020();
/* 378 */     Long aic162 = new Long((DateUtil.getYM(enterbenefitConfirmDTO.getAic162()).intValue() / 100));
/* 379 */     String eic071 = enterbenefitConfirmDTO.getEic071();
/*     */ 
/*     */     
/* 382 */     if (eie001 == null || !eie001.equals("1"))
/*     */     {
/*     */       
/* 385 */       if (enterbenefitConfirmDTO.getParams().equals("RTTRMT_CALC_CORP_XXZQ")) {
/* 386 */         if (aic162 != null && aic162.longValue() < 2006L) {
/* 387 */           PrintManager.addBillPrint("JX02010041", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), false, 1);
/* 388 */         } else if (aic162 != null && aic162.longValue() == 2006L) {
/* 389 */           PrintManager.addBillPrint("JX02010129", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), false, 1);
/*     */         } else {
/* 391 */           PrintManager.addBillPrint("JX02010126", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), true, 1);
/*     */         }
/*     */       
/* 394 */       } else if (ic09DTO.getEic072() != null && ic09DTO.getEic072().equals("2")) {
/* 395 */         if (eic020 != null && eic020.longValue() > 0L) {
/* 396 */           if (aic162 != null && aic162.longValue() < 2006L) {
/* 397 */             PrintManager.addBillPrint("JX02010036", "", "YWRZID " + aaz002 + " RYID " + enterbenefitConfirmDTO.getAac001(), false, 1);
/* 398 */           } else if (aic162 != null && aic162.longValue() > 2010L) {
/* 399 */             if (eic071 != null && eic071.equals("1")) {
/* 400 */               PrintManager.addBillPrint("JX02010086", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), false, 1);
/*     */             } else {
/* 402 */               PrintManager.addBillPrint("JX02010248", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), false, 1);
/*     */             } 
/*     */           } else {
/* 405 */             System.out.println(eic071);
/* 406 */             if (eic071 != null && eic071.equals("1")) {
/* 407 */               PrintManager.addBillPrint("JX02010044", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), false, 1);
/*     */             } else {
/* 409 */               PrintManager.addBillPrint("JX02010035", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), false, 1);
/*     */             }
/*     */           
/*     */           } 
/* 413 */         } else if (aic162 != null && aic162.longValue() < 2006L) {
/* 414 */           PrintManager.addBillPrint("JX02010041", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), false, 1);
/* 415 */         } else if (aic162 != null && aic162.longValue() == 2006L) {
/* 416 */           PrintManager.addBillPrint("JX02010042", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), false, 1);
/* 417 */         } else if (aic162 != null && aic162.longValue() > 2010L) {
/* 418 */           if (eic071 != null && eic071.equals("1")) {
/* 419 */             PrintManager.addBillPrint("JX02010085", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), false, 1);
/*     */           } else {
/* 421 */             PrintManager.addBillPrint("JX02010241", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), false, 1);
/*     */           }
/*     */         
/* 424 */         } else if (eic071 != null && eic071.equals("1")) {
/* 425 */           PrintManager.addBillPrint("JX02010043", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), false, 1);
/*     */         } else {
/* 427 */           PrintManager.addBillPrint("JX02010023", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), false, 1);
/*     */         
/*     */         }
/*     */       
/*     */       }
/* 432 */       else if (eic020 != null && eic020.longValue() > 0L) {
/* 433 */         if (aic162 != null && aic162.longValue() < 2006L) {
/* 434 */           PrintManager.addBillPrint("JX02010036", "", "YWRZID " + aaz002 + " RYID " + enterbenefitConfirmDTO.getAac001(), false, 1);
/* 435 */         } else if (aic162 != null && aic162.longValue() > 2010L) {
/* 436 */           if (eic071 != null && eic071.equals("1")) {
/* 437 */             PrintManager.addBillPrint("JX02010076", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), false, 1);
/*     */           } else {
/* 439 */             PrintManager.addBillPrint("JX02010235", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), false, 1);
/*     */           } 
/*     */         } else {
/* 442 */           System.out.println(eic071);
/* 443 */           if (eic071 != null && eic071.equals("1")) {
/* 444 */             PrintManager.addBillPrint("JX02010054", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), false, 1);
/*     */           } else {
/* 446 */             PrintManager.addBillPrint("JX02010051", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), false, 1);
/*     */           }
/*     */         
/*     */         } 
/* 450 */       } else if (aic162 != null && aic162.longValue() < 2006L) {
/* 451 */         PrintManager.addBillPrint("JX02010041", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), false, 1);
/* 452 */       } else if (aic162 != null && aic162.longValue() == 2006L) {
/* 453 */         PrintManager.addBillPrint("JX02010052", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), false, 1);
/* 454 */       } else if (aic162 != null && aic162.longValue() > 2010L) {
/* 455 */         if (eic071 != null && eic071.equals("1")) {
/* 456 */           PrintManager.addBillPrint("JX02010075", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), false, 1);
/*     */         }
/* 458 */         else if (enterbenefitConfirmDTO.getParams().equals("RTTRMT_CALC_CORP_PATCH")) {
/* 459 */           PrintManager.addBillPrint("JX02010234", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), false, 1);
/*     */         } else {
/* 461 */           PrintManager.addBillPrint("JX02010238", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), false, 1);
/*     */         }
/*     */       
/* 464 */       } else if (eic071 != null && eic071.equals("1")) {
/* 465 */         PrintManager.addBillPrint("JX02010053", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), false, 1);
/*     */       } else {
/* 467 */         PrintManager.addBillPrint("JX02010050", "", "YWRZID " + aaz002 + " RYNM " + enterbenefitConfirmDTO.getAac001(), false, 1);
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 474 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 476 */     if (enterbenefitConfirmDTO.getParams().equals("RTTRMT_CALC_CORP")) {
/* 477 */       ygdto.setAaa121("F14");
/*     */       try {
/* 479 */         Yg90 yg09 = new Yg90(aaz002, "F14", "F1401", "4028c97d16a7e6d20116a7e9c13e0003", "8ad282f728cd766e0128cd78cf8b0002", DateUtil.dateToString(new Date(), "yyyy-MM-dd HH:mm:ss"));
/*     */         
/* 481 */         sess.save(yg09);
/* 482 */         ygdto.setFunctionid("4028c97d16a7e6d20116a7e9c13e0003");
/* 483 */         ygbs.jfjlbanli(ygdto);
/* 484 */       } catch (Exception e) {
/* 485 */         throw new AppException(e.getMessage());
/*     */       } 
/* 487 */     } else if (enterbenefitConfirmDTO.getParams().equals("RTTRMT_CALC_CORP_PATCH")) {
/* 488 */       Yg90 yg09 = new Yg90(aaz002, "F11", "F1101", "493c86fbdc85b97b234c5da0beb53326", "668BB8EDA7D54FE6807FF34DE6AD0C05", DateUtil.dateToString(new Date(), "yyyy-MM-dd HH:mm:ss"));
/* 489 */       sess.save(yg09);
/* 490 */       ygdto.setFunctionid("493c86fbdc85b97b234c5da0beb53326");
/* 491 */       ygdto.setAaa121("F11");
/*     */       try {
/* 493 */         ygbs.jfjlbanli(ygdto);
/* 494 */       } catch (Exception e) {
/* 495 */         throw new AppException(e.getMessage());
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 500 */     AuditManager.addAudit(aaz002);
/* 501 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 509 */     YgDTO ygdto = new YgDTO();
/* 510 */     HBSession sess = HBUtil.getHBSession();
/* 511 */     List<Yg90> li = sess.createQuery(" from Yg90 where aaz002=" + aaz002).list();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 516 */     ygdto.setFunctionid(((Yg90)li.get(0)).getFunctionidbj());
/* 517 */     ygdto.setSyncStatus("I");
/* 518 */     ygdto.setSystemid("003");
/* 519 */     ygdto.setFromdata("0");
/* 520 */     ygdto.setEae024("0");
/*     */ 
/*     */     
/* 523 */     YgBS ygbs = new YgBS();
/*     */     
/* 525 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this, ygdto));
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
/*     */ 
/*     */     
/* 592 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */   
/*     */   public String checkDbAndBzd(Long aac001) throws AppException {
/* 596 */     return (new EnterbenefitConfirmEventBS()).checkDbAndBzd(aac001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\enterbenefitconfirm\EnterbenefitConfirmVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
