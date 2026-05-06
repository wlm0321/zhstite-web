/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.civildatacheck;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsureBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac56;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindJBPeopleDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.NewPeopleJBBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonBathInsureEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInsurancesDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelations;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.oldage.bs.JBnewpeopleBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesize.TakeLandDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ public class NewPeopleVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<PersonInsuranceDTO> getPersonReg(Long aac001) throws AppException {
/*  65 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  66 */     return bs.getPeopleQTInsureInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getJBdjcx(Long aac001) throws AppException {
/*  76 */     JBnewpeopleBS bs = new JBnewpeopleBS();
/*  77 */     List<FindJBPeopleDTO> dtoLst = bs.getJBdjcx(aac001);
/*  78 */     if (dtoLst != null && !dtoLst.isEmpty()) {
/*  79 */       return false;
/*     */     }
/*  81 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PropertyAlterDTO getPersonJbInfo(Long aac001) throws AppException {
/*  92 */     PropertyAlterBS bs = new PropertyAlterBS();
/*  93 */     return bs.getPersonInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkAc43Aae140(Long aac001, String aae140) throws AppException {
/* 104 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 105 */     List<Ac20DTO> ac20list = bs.personinsurecheck(aac001, aae140);
/* 106 */     if (ac20list != null && !ac20list.isEmpty()) {
/* 107 */       return false;
/*     */     }
/* 109 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ab01 checkaaz001_bzd(Long aaz001) throws AppException {
/* 120 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 121 */     return bs.checkaaz001(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<UnitsInsureDTO> getJBUnits(Long aaz001, String eac066) throws AppException {
/* 132 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 133 */     SysCal syscal = new SysCal();
/* 134 */     Long aae035 = syscal.getOpym();
/* 135 */     List<UnitsInsureDTO> unitList = bs.findUnitsJB(aaz001, eac066, aae035);
/* 136 */     List<UnitsInsureDTO> unitInsureList = new ArrayList<UnitsInsureDTO>();
/* 137 */     for (int i = 0; i < unitList.size(); i++) {
/* 138 */       UnitsInsureDTO dto = new UnitsInsureDTO();
/* 139 */       if (((UnitsInsureDTO)unitList.get(i)).getAae140().equals("12") || ((UnitsInsureDTO)unitList.get(i)).getAae140().equals("17")) {
/* 140 */         CopyIgnoreProperty.copy(unitList.get(i), dto);
/* 141 */         unitInsureList.add(dto);
/*     */       } 
/*     */     } 
/* 144 */     return unitInsureList;
/*     */   }
/*     */   
/*     */   public void checkPersonInsuer(Long aaz001, Long aac001, String list3Data, String eac066) throws AppException {
/* 148 */     JSONArray list3List = JSONArray.fromObject(list3Data);
/* 149 */     List<PersonInsurancesDTO> list = new ArrayList<PersonInsurancesDTO>();
/* 150 */     for (int i = 0; i < list3List.size(); i++) {
/* 151 */       JSONObject jObj = list3List.getJSONObject(i);
/* 152 */       boolean checked = jObj.getBoolean("check");
/* 153 */       if (checked) {
/* 154 */         PersonInsurancesDTO dto = new PersonInsurancesDTO();
/* 155 */         if (jObj.containsKey("aae140")) {
/* 156 */           dto.setAae140(jObj.getString("aae140"));
/*     */         }
/* 158 */         if (jObj.containsKey("ezd001")) {
/* 159 */           dto.setEzd001(jObj.getString("ezd001"));
/*     */         }
/* 161 */         if (jObj.containsKey("aaz289")) {
/* 162 */           dto.setAaz289(Long.valueOf(jObj.getLong("aaz289")));
/*     */         }
/*     */         
/* 165 */         if (jObj.containsKey("eac086")) {
/* 166 */           dto.setEac086(jObj.getString("eac086"));
/*     */         }
/* 168 */         list.add(dto);
/*     */       } 
/*     */     } 
/*     */     
/* 172 */     if (list != null && !list.isEmpty()) {
/* 173 */       (new InsuranceRelations()).Relation(aaz001, aac001, list, eac066);
/*     */     } else {
/* 175 */       throw new AppException("璇峰厛鍕鹃€夎鍙傚姞鐨勯櫓绉?);
/*     */     } 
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
/*     */   public Long save(TakeLandDTO dto) throws Exception {
/* 189 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 190 */     logDto.setAaa121(dto.getAaa121());
/* 191 */     Long aaz002 = null;
/*     */     try {
/* 193 */       aaz002 = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 194 */     } catch (Exception e) {
/* 195 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 197 */     dto.setAaz002(aaz002);
/* 198 */     if (dto.getEac101().equals("") || dto.getEac101().equals(null)) {
/* 199 */       dto.setEac101("0");
/*     */     }
/* 201 */     if (dto.getAae006().equals("") || dto.getAae006().equals(null)) {
/* 202 */       dto.setAae006("--");
/*     */     }
/* 204 */     JBnewpeopleBS bs = new JBnewpeopleBS();
/* 205 */     bs.save(dto);
/*     */ 
/*     */     
/* 208 */     YgDTO dto1 = new YgDTO();
/* 209 */     dto1.setAaa121("A3101");
/* 210 */     dto1.setAac001(dto.getAac001().toString());
/* 211 */     dto1.setFunctionid("A3101");
/* 212 */     dto1.setSyncStatus("I");
/* 213 */     dto1.setSystemid("003");
/* 214 */     dto1.setFromdata("0");
/* 215 */     dto1.setEae024("0");
/*     */     
/* 217 */     YgBS ygbs = new YgBS();
/* 218 */     ygbs.shenbao(dto1);
/*     */ 
/*     */     
/* 221 */     Thread.sleep(1000L);
/*     */ 
/*     */     
/* 224 */     YgDTO dto2 = new YgDTO();
/* 225 */     dto2.setAaa121("A3102");
/* 226 */     dto2.setAac001(dto.getAac001().toString());
/* 227 */     dto2.setFunctionid("A3102");
/* 228 */     dto2.setSyncStatus("I");
/* 229 */     dto2.setSystemid("003");
/* 230 */     dto2.setFromdata("0");
/* 231 */     dto2.setEae024("0");
/*     */     
/* 233 */     YgBS ygbs2 = new YgBS();
/* 234 */     ygbs2.shouli(dto2);
/*     */     
/* 236 */     AuditManager.addAudit(aaz002);
/*     */     
/* 238 */     int high = bs.getHighgrade(dto.getAac001());
/* 239 */     Long code = Long.valueOf(0L);
/* 240 */     if (high > 0) {
/* 241 */       String type = bs.getPersonType(dto.getAac001());
/* 242 */       if (type != null)
/*     */       {
/* 244 */         if (type.equals("C") || type.equals("G")) {
/* 245 */           code = Long.valueOf(20120704L);
/* 246 */         } else if (type.equals("E") || type.equals("F") || type.equals("H")) {
/* 247 */           code = Long.valueOf(20120705L);
/*     */         } 
/*     */       }
/*     */     } 
/* 251 */     return code;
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 266 */     HBSession session = HBUtil.getHBSession();
/* 267 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 268 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 269 */     PersonBathInsureEventBS eventbs = new PersonBathInsureEventBS();
/* 270 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 271 */     query.setLong("aaz002", aaz002.longValue());
/* 272 */     List<Aa50> listAa50 = query.list();
/* 273 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 274 */     List<Ac20> list_ac20 = new ArrayList<Ac20>();
/*     */     
/* 276 */     JBnewpeopleBS jbBS = new JBnewpeopleBS();
/*     */     
/* 278 */     if (listAa50.size() <= 0)
/* 279 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?"); 
/*     */     int i;
/* 281 */     for (i = 0; i < listAa50.size(); i++) {
/* 282 */       Aa50 aa50 = listAa50.get(i);
/*     */       
/* 284 */       if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 285 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 286 */         Ac02DTO ac02 = new Ac02DTO();
/* 287 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 288 */         ac02.setEaz132("1");
/* 289 */         ac02.setEac070("0");
/* 290 */         ac02.setAac008("1");
/* 291 */         ac02.setAae031(ac21.getAae030());
/* 292 */         list_ac02.add(ac02);
/*     */       }
/* 294 */       else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 295 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 296 */         Ac20DTO ac20 = new Ac20DTO();
/* 297 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 298 */         ac20.setAae031(ac22.getAae030());
/* 299 */         ac20.setEaz132("1");
/* 300 */         ac20.setAac031("1");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 307 */         list_ac20.add(ac20);
/*     */       } 
/*     */     } 
/*     */     
/* 311 */     bs.insuredRelationMaintain(list_ac02, ((Ac20)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 312 */     bs.entrustRelationMaintain(list_ac20, ((Ac20)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 313 */     session.flush();
/*     */     
/* 315 */     if (((Ac20)list_ac20.get(0)).getAae140().equalsIgnoreCase("12") || ((Ac20)list_ac20.get(0)).getAae140().equalsIgnoreCase("17")) {
/* 316 */       Query query1 = session.createQuery(" from Ac56 a where a.aaz002 =:aaz002 and a.flag='1'");
/* 317 */       query1.setLong("aaz002", aaz002.longValue());
/* 318 */       List<Ac56> listAc56 = query1.list();
/* 319 */       for (int j = 0; j < listAc56.size(); j++) {
/* 320 */         Ac56 ac56 = listAc56.get(j);
/* 321 */         ac56.setFlag("2");
/* 322 */         session.update(ac56);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 329 */     for (i = 0; i < listAa50.size(); i++) {
/* 330 */       Aa50 aa50 = listAa50.get(i);
/* 331 */       if ("AC17".equalsIgnoreCase(aa50.getAaz309())) {
/* 332 */         eventbs.load1(aa50.getAaz308());
/* 333 */         eventbs.audit1();
/* 334 */       } else if ("AC30".equalsIgnoreCase(aa50.getAaz309())) {
/* 335 */         sxbs.load(aa50.getAaz308());
/* 336 */         sxbs.audit2();
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 341 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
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
/*     */   public List<BatchInsureAndTerminateDTO> checkPersonBatchInsureInfo(String list2Data, String aaa121) throws AppException {
/* 360 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 361 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/* 362 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/* 363 */     NewPeopleJBBS aa10BS = new NewPeopleJBBS();
/* 364 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 365 */     PersonInsureBS personInsureCheckBS = new PersonInsureBS();
/* 366 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/* 367 */     JSONArray ac01List = JSONArray.fromObject(list2Data);
/* 368 */     for (int i = 0; i < ac01List.size(); i++) {
/* 369 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 370 */       boolean checked = jObj.getBoolean("check");
/* 371 */       if (checked) {
/* 372 */         Long aac001 = null;
/*     */         
/* 374 */         StringBuffer error = new StringBuffer();
/* 375 */         BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/* 376 */         dto.setCheck(Boolean.valueOf(true));
/* 377 */         if (jObj.containsKey("aac003"))
/* 378 */         { dto.setAac003(jObj.getString("aac003")); }
/* 379 */         else { error.append("浜哄悕涓虹┖ ");
/* 380 */           dto.setCheck(Boolean.valueOf(false)); }
/* 381 */          if (jObj.containsKey("aae135"))
/* 382 */         { dto.setAae135(jObj.getString("aae135")); }
/* 383 */         else { error.append("韬唤璇佷负绌?");
/* 384 */           dto.setCheck(Boolean.valueOf(false)); }
/* 385 */          if (jObj.containsKey("aac013")) {
/* 386 */           List<Aa10> list = aa10BS.findAa10(jObj.getString("aac013"), "AAC013");
/* 387 */           if (list != null && !list.isEmpty()) {
/*     */             
/* 389 */             dto.setAac013(((Aa10)list.get(0)).getAaa102());
/*     */           } else {
/* 391 */             dto.setAac013(jObj.getString("aac013"));
/* 392 */             error.append("鎴峰彛鎬ц川涓嶆纭?");
/* 393 */             dto.setCheck(Boolean.valueOf(false));
/*     */           } 
/*     */         } else {
/* 396 */           error.append("鎴峰彛鎬ц川涓虹┖ ");
/* 397 */           dto.setCheck(Boolean.valueOf(false));
/* 398 */         }  if (jObj.containsKey("eac068")) {
/* 399 */           List<Aa10> list = aa10BS.findAa10(jObj.getString("eac068"), "EAC068");
/* 400 */           if (list != null && !list.isEmpty()) {
/*     */             
/* 402 */             dto.setEac068(((Aa10)list.get(0)).getAaa102());
/*     */           } else {
/* 404 */             dto.setEac068(jObj.getString("eac068"));
/* 405 */             error.append("浜哄憳绫诲埆涓嶆纭?");
/* 406 */             dto.setCheck(Boolean.valueOf(false));
/*     */           } 
/*     */         } else {
/* 409 */           error.append("浜哄憳绫诲埆涓虹┖ ");
/* 410 */           dto.setCheck(Boolean.valueOf(false));
/* 411 */         }  if (jObj.containsKey("aaz289"))
/* 412 */         { if (!jObj.getString("aaz289").equals("1201") && !jObj.getString("aaz289").equals("1202") && !jObj.getString("aaz289").equals("1203") && !jObj.getString("aaz289").equals("1204")) {
/* 413 */             error.append("缂磋垂妗ｆ缂栫爜涓嶆纭?");
/* 414 */             dto.setCheck(Boolean.valueOf(false));
/*     */           } 
/* 416 */           dto.setAaz289(Long.valueOf(jObj.getString("aaz289"))); }
/* 417 */         else { error.append("缂磋垂妗ｆ涓虹┖ ");
/* 418 */           dto.setCheck(Boolean.valueOf(false)); }
/* 419 */          if (jObj.containsKey("aab001"))
/* 420 */         { UnitsPublicBS BS = new UnitsPublicBS();
/*     */           try {
/* 422 */             BS.getUnitsId(jObj.getString("aab001"));
/* 423 */           } catch (Exception e) {
/* 424 */             error.append("鍗曚綅缂栫爜涓嶆纭?");
/* 425 */             dto.setCheck(Boolean.valueOf(false));
/*     */           } 
/* 427 */           dto.setAab001(jObj.getString("aab001")); }
/* 428 */         else { error.append("鍗曚綅缂栫爜涓虹┖ ");
/* 429 */           dto.setCheck(Boolean.valueOf(false)); }
/* 430 */          if (jObj.containsKey("aab301"))
/* 431 */         { List<Aa10> list = aa10BS.findAa10(jObj.getString("aab301"), "AAB301");
/* 432 */           if (list != null && !list.isEmpty()) {
/*     */             
/* 434 */             dto.setAab301(((Aa10)list.get(0)).getAaa102());
/*     */           } else {
/* 436 */             dto.setAab301(jObj.getString("aab301"));
/* 437 */             error.append("鎵€灞炶鏀垮尯涓嶆纭?");
/* 438 */             dto.setCheck(Boolean.valueOf(false));
/*     */           }  }
/* 440 */         else { error.append("鎵€灞炶鏀垮尯涓虹┖ ");
/* 441 */           dto.setCheck(Boolean.valueOf(false)); }
/* 442 */          if (jObj.containsKey("eab009")) {
/* 443 */           List<Aa10> list = aa10BS.findAa10(jObj.getString("eab009"), "EAB009");
/* 444 */           if (list != null && !list.isEmpty()) {
/*     */             
/* 446 */             dto.setEab009(((Aa10)list.get(0)).getAaa102());
/*     */           } else {
/* 448 */             dto.setEab009(jObj.getString("eab009"));
/* 449 */             error.append("闀?琛楅亾涓嶆纭?");
/* 450 */             dto.setCheck(Boolean.valueOf(false));
/*     */           } 
/*     */         } else {
/* 453 */           error.append("闀?琛楅亾涓虹┖ ");
/* 454 */           dto.setCheck(Boolean.valueOf(false));
/* 455 */         }  if (jObj.containsKey("eab030")) {
/*     */           
/* 457 */           List<Aa10> list = aa10BS.findAa10(jObj.getString("eab030"), "EAB030");
/* 458 */           if (list != null && !list.isEmpty()) {
/* 459 */             String eab030 = ((Aa10)list.get(0)).getAaa102();
/* 460 */             dto.setEab030(eab030);
/*     */           } else {
/* 462 */             dto.setEab030(jObj.getString("eab030"));
/* 463 */             error.append("绀惧尯/鏉戜笉姝ｇ‘ ");
/* 464 */             dto.setCheck(Boolean.valueOf(false));
/*     */           } 
/*     */         } else {
/*     */           
/* 468 */           error.append("绀惧尯/鏉戜负绌?");
/* 469 */           dto.setCheck(Boolean.valueOf(false));
/* 470 */         }  if (jObj.containsKey("eac101")) {
/* 471 */           dto.setEac101(jObj.getString("eac101"));
/*     */         }
/* 473 */         if (jObj.containsKey("aae006")) {
/* 474 */           dto.setAae006(jObj.getString("aae006"));
/*     */         }
/*     */ 
/*     */         
/* 478 */         String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 479 */         if (aae135.equalsIgnoreCase("Error")) {
/* 480 */           error.append("韬唤璇佹牸寮忎笉瀵?");
/* 481 */           dto.setCheck(Boolean.valueOf(false));
/* 482 */           dto.setError(error.toString());
/* 483 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 486 */         dto.setAae135(aae135);
/*     */         
/* 488 */         String sex = String.valueOf(idCardManageBS.getSexFromIdCard(dto.getAae135()));
/* 489 */         String birthday = idCardManageBS.getBirthdayFromIdCard(dto.getAae135());
/* 490 */         PersonPublicDTO personPubDto = personPublicBS.findPersonInfoByIdCard(dto.getAae135());
/* 491 */         if (personPubDto == null) {
/* 492 */           Long sysdate = DateUtil.sysDateToNum();
/* 493 */           Long age = Long.valueOf(sysdate.longValue() - DateUtil.strDateToNum(birthday).longValue());
/* 494 */           if (age.longValue() < 160000L || age.longValue() > 600000L) {
/* 495 */             error.append("鍙備繚鐨勫勾榫勪笉鍦?6锛?0鍛ㄥ瞾涔嬮棿 ");
/* 496 */             dto.setCheck(Boolean.valueOf(false));
/* 497 */             dto.setError(error.toString());
/* 498 */             batchList.add(dto);
/*     */             
/*     */             continue;
/*     */           } 
/*     */         } else {
/* 503 */           aac001 = personPubDto.getAac001();
/* 504 */           Long age = personPublicBS.getAge(aac001);
/* 505 */           Long sysdate = DateUtil.sysDateToNum();
/* 506 */           Long age_1 = Long.valueOf(sysdate.longValue() - age.longValue());
/* 507 */           if (age.longValue() < 160000L || age.longValue() > 600000L) {
/* 508 */             error.append("鍙備繚鐨勫勾榫勪笉鍦?6锛?0鍛ㄥ瞾涔嬮棿 ");
/* 509 */             dto.setCheck(Boolean.valueOf(false));
/* 510 */             dto.setError(error.toString());
/* 511 */             batchList.add(dto);
/*     */             
/*     */             continue;
/*     */           } 
/* 515 */           String aac003 = personPubDto.getAac003();
/* 516 */           if (!aac003.equals(dto.getAac003())) {
/* 517 */             dto.setCheck(Boolean.valueOf(false));
/* 518 */             dto.setError("浜哄憳韬唤璇佺浉鍚屼絾濮撳悕涓嶅悓 ");
/* 519 */             batchList.add(dto);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             continue;
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 533 */         if (aac001 != null && !aac001.equals("")) {
/* 534 */           int flag = upbs.findinsurecheck(aac001, "12");
/* 535 */           if (flag == 1) {
/* 536 */             error.append("宸茬粡鍙傚姞灞呬繚 ");
/* 537 */             dto.setCheck(Boolean.valueOf(false));
/* 538 */             dto.setError(error.toString());
/* 539 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/* 542 */           if (flag == 2) {
/* 543 */             error.append("宸茬粡缂磋繃涓€娆″眳淇?");
/* 544 */             dto.setCheck(Boolean.valueOf(false));
/* 545 */             dto.setError(error.toString());
/* 546 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/*     */         } 
/* 550 */         if (aac001 != null && !aac001.equals("")) {
/* 551 */           int s1 = 0;
/* 552 */           ShuXingAlterBS BS1 = new ShuXingAlterBS();
/* 553 */           List<PersonInsuranceDTO> list1 = BS1.getPeopleInsureInfo(aac001);
/* 554 */           for (int l = 0; l < list1.size(); l++) {
/* 555 */             if ((((PersonInsuranceDTO)list1.get(l)).getAae140().equals("11") || ((PersonInsuranceDTO)list1.get(l)).getAae140().equals("10")) && !((PersonInsuranceDTO)list1.get(l)).getAac008().equals("4")) {
/* 556 */               s1 = 1;
/*     */             }
/*     */           } 
/* 559 */           if (s1 == 1) {
/* 560 */             error.append("宸茬粡鍙傚姞浼佷笟鍏昏€佹垨浜嬩笟鍏昏€?");
/* 561 */             dto.setCheck(Boolean.valueOf(false));
/* 562 */             dto.setError(error.toString());
/* 563 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/*     */         } 
/* 567 */         dto.setError(error.toString());
/* 568 */         dto.setAac001(aac001);
/* 569 */         batchList.add(dto);
/*     */       }  continue;
/*     */     } 
/* 572 */     return batchList;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\civildatacheck\NewPeopleVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
