/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.insurereg;
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelShuXingDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac23;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Bjzt;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.AddRegEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa02;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredContrApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffSubsequentCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.common.Tax.TaxParam;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.AddRegVSDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.CheckAae140DTO;
/*     */ import com.insigma.siis.local.module.task.taskzw20.oracle_jdbc;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class AddRegVS extends VSSupport {
/*     */   public Double getSum() {
/*  60 */     return this.sum;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private Double sum;
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CheckAae140DTO> checkAae140(Long aac001, String aae140) throws AppException {
/*  70 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  71 */     String flag = bs.medicalInsuranceInterrupt(aac001, aae140);
/*     */     
/*  73 */     if (flag.equalsIgnoreCase("false")) {
/*  74 */       return null;
/*     */     }
/*  76 */     List<CheckAae140DTO> list = new ArrayList<CheckAae140DTO>();
/*  77 */     CheckAae140DTO dto = new CheckAae140DTO();
/*  78 */     dto.setAae140(aae140);
/*  79 */     dto.setFlag2(true);
/*  80 */     list.add(dto);
/*  81 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getInsureInfo(Long aac001) throws AppException {
/*  86 */     UnitsPublicBS bs = new UnitsPublicBS();
/*     */     
/*  88 */     return bs.getInsureInfo_4004(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkInsure(Long aac001) throws AppException {
/*  98 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  99 */     SysCal syscal = new SysCal();
/* 100 */     Long aae002 = syscal.getOpym();
/* 101 */     return bs.checkInsuretwo(aac001, aae002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkJBInsure(Long aac001) throws AppException {
/* 111 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 112 */     return bs.checkJBInsure(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkAac001(Long aac001, Long aaz001) throws AppException {
/* 121 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 122 */     SysCal syscal = new SysCal();
/* 123 */     Long aae002 = syscal.getOpym();
/* 124 */     return bs.checkAac001(aac001, aaz001, aae002);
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
/*     */   public Ab01 checkaaz001(Long aaz001) throws AppException {
/* 137 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 138 */     return bs.checkaaz001(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonnelShuXingDTO getPersonnelShuXing(Long aac001) throws AppException {
/* 149 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 150 */     return bs.getPersonnelShuXing(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonInsuranceDTO> getPersonReg(Long aac001) throws AppException {
/* 160 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 161 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 162 */     List<PersonInsuranceDTO> list = bs.getPeopleInsureInfo(aac001);
/* 163 */     if (list != null && !list.isEmpty()) {
/* 164 */       List<PersonInsuranceDTO> dtolist = new ArrayList<PersonInsuranceDTO>();
/* 165 */       for (int i = 0; i < list.size(); i++) {
/* 166 */         PersonInsuranceDTO dto = new PersonInsuranceDTO();
/* 167 */         CopyEventBeanExtends.copy(list.get(i), dto);
/* 168 */         dto.setLasttime(payBs.findlasttime(aac001, ((PersonInsuranceDTO)list.get(i)).getAae140()));
/* 169 */         dtolist.add(dto);
/*     */       } 
/* 171 */       return dtolist;
/*     */     } 
/* 173 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<PersonInsuranceDTO> getPersonRegJGB(Long aac001) throws AppException {
/* 178 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 179 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 180 */     List<PersonInsuranceDTO> list = bs.getPeopleInsureInfo(aac001);
/* 181 */     if (list != null && !list.isEmpty()) {
/* 182 */       List<PersonInsuranceDTO> dtolist = new ArrayList<PersonInsuranceDTO>();
/* 183 */       for (int i = 0; i < list.size(); i++) {
/* 184 */         PersonInsuranceDTO dto = new PersonInsuranceDTO();
/* 185 */         CopyEventBeanExtends.copy(list.get(i), dto);
/* 186 */         if (!"20".equals(dto.getAae140()) && !"21".equals(dto.getAae140()) && !"22".equals(dto.getAae140()) && !"23".equals(dto.getAae140()) && !"25".equals(dto.getAae140()) && !"40".equals(dto.getAae140())) {
/* 187 */           dto.setLasttime(payBs.findlasttime(aac001, ((PersonInsuranceDTO)list.get(i)).getAae140()));
/* 188 */           dtolist.add(dto);
/*     */         } 
/*     */       } 
/*     */       
/* 192 */       return dtolist;
/*     */     } 
/* 194 */     return null;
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
/*     */   public List<KeyAndValueDTO<String, String>> findEac066(String aac012) throws AppException {
/* 208 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 209 */     List<KeyAndValueDTO<String, String>> insureList = bs.getEac066(aac012);
/* 210 */     return insureList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<UnitsInsureDTO> getUnits(Long aaz001, String eac066, Long aae035) throws AppException {
/* 221 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 222 */     List<UnitsInsureDTO> list = new ArrayList<UnitsInsureDTO>();
/* 223 */     SysCal syscal = new SysCal();
/* 224 */     aae035 = syscal.getOpym();
/* 225 */     List<UnitsInsureDTO> unitList = bs.findUnits(aaz001, eac066, aae035);
/* 226 */     for (int i = 0; i < unitList.size(); i++) {
/* 227 */       if (!((UnitsInsureDTO)unitList.get(i)).getAae140().equals("13")) {
/* 228 */         list.add(unitList.get(i));
/*     */       }
/*     */     } 
/* 231 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<UnitsInsureDTO> getUnitsJGB(Long aaz001, String eac066, Long aae035) throws AppException {
/* 236 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 237 */     List<UnitsInsureDTO> list = new ArrayList<UnitsInsureDTO>();
/* 238 */     SysCal syscal = new SysCal();
/* 239 */     aae035 = syscal.getOpym();
/* 240 */     List<UnitsInsureDTO> unitList = bs.findUnits(aaz001, eac066, aae035);
/* 241 */     for (int i = 0; i < unitList.size(); i++) {
/* 242 */       if (!((UnitsInsureDTO)unitList.get(i)).getAae140().equals("13") && !((UnitsInsureDTO)unitList.get(i)).getAae140().equals("20") && !((UnitsInsureDTO)unitList.get(i)).getAae140().equals("21") && !((UnitsInsureDTO)unitList.get(i)).getAae140().equals("22") && !((UnitsInsureDTO)unitList.get(i)).getAae140().equals("23") && !((UnitsInsureDTO)unitList.get(i)).getAae140().equals("40")) {
/* 243 */         list.add(unitList.get(i));
/*     */       }
/*     */     } 
/* 246 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double setAic020Value() throws AppException {
/* 253 */     HBSession sess = HBUtil.getHBSession();
/* 254 */     Query query = sess.createQuery("from Aa02 a where a.eaa022='46' order by eaa021 asc");
/* 255 */     List<Aa02> aa02Lst = query.list();
/* 256 */     return ((Aa02)aa02Lst.get(aa02Lst.size() - 1)).getEaa023();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getEaa023() throws AppException {
/* 266 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 267 */     Double eaa023 = payBs.findEaa023();
/* 268 */     return eaa023;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long findlasttime(Long aac001, String aae140) throws AppException {
/* 278 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 279 */     return payBs.findlasttime(aac001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long findcuttime(Long aac001, String aae140) throws AppException {
/* 289 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 290 */     return payBs.findcuttime(aac001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(AddRegVSDTO vsdto) throws Exception {
/* 298 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 299 */     logDto.setAaa121("A20002");
/* 300 */     Long aaz002 = null;
/*     */     try {
/* 302 */       aaz002 = BusinessLogBS.initializeBusLog("A20002", "1");
/* 303 */     } catch (Exception e) {
/* 304 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 306 */     vsdto.setAaz002(aaz002);
/* 307 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 308 */     Long aaz001 = null;
/*     */     try {
/* 310 */       aaz001 = upbs.getUnitsId(vsdto.getAab001());
/* 311 */     } catch (Exception exception) {}
/*     */ 
/*     */     
/* 314 */     if (aaz001 != null) {
/* 315 */       vsdto.setAaz001(aaz001);
/*     */     }
/* 317 */     AddRegEventBS bs = new AddRegEventBS();
/* 318 */     bs.save(vsdto);
/*     */ 
/*     */     
/* 321 */     YgDTO dto = new YgDTO();
/* 322 */     dto.setAaa121("A1601");
/* 323 */     dto.setAac001(vsdto.getAac001().toString());
/* 324 */     dto.setFunctionid("A1601");
/* 325 */     dto.setSyncStatus("I");
/* 326 */     dto.setSystemid("003");
/* 327 */     dto.setFromdata("0");
/* 328 */     dto.setEae024("0");
/*     */     
/* 330 */     YgBS ygbs = new YgBS();
/* 331 */     ygbs.shenbao(dto);
/*     */ 
/*     */     
/* 334 */     Thread.sleep(2000L);
/*     */ 
/*     */     
/* 337 */     YgDTO dto2 = new YgDTO();
/* 338 */     dto2.setAaa121("A1602");
/* 339 */     dto2.setAac001(vsdto.getAac001().toString());
/* 340 */     dto2.setFunctionid("A1602");
/* 341 */     dto2.setSyncStatus("I");
/* 342 */     dto2.setSystemid("003");
/* 343 */     dto2.setFromdata("0");
/* 344 */     dto2.setEae024("0");
/*     */     
/* 346 */     YgBS ygbs2 = new YgBS();
/* 347 */     ygbs2.shouli(dto2);
/*     */     
/* 349 */     if (aaz001.toString().equals("1169") || aaz001.toString().equals("3689") || 
/* 350 */       aaz001.toString().equals("246852") || aaz001.toString().equals("246853")) {
/* 351 */       PrintManager.addBillPrint("JX20800882", "", "AAZ002 " + aaz002, true, 1);
/*     */     }
/*     */     
/* 354 */     AuditManager.addAudit(aaz002);
/* 355 */     return aaz002;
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
/* 370 */     Long aac001 = Long.valueOf(0L);
/* 371 */     Long aae030 = Long.valueOf(0L);
/* 372 */     SysCal syscal = new SysCal();
/* 373 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 374 */     HBSession session = HBUtil.getHBSession();
/* 375 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 376 */     AddRegEventBS eventbs = new AddRegEventBS();
/* 377 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 378 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 379 */     query.setLong("aaz002", aaz002.longValue());
/* 380 */     List<Aa50> listAa50 = query.list();
/* 381 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 382 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 383 */     if (listAa50.size() <= 0) {
/* 384 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 386 */     String eac070 = null;
/* 387 */     for (int i = 0; i < listAa50.size(); i++) {
/* 388 */       Aa50 aa50 = listAa50.get(i);
/*     */       
/* 390 */       if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 391 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 392 */         Ac02DTO ac02 = new Ac02DTO();
/* 393 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 394 */         ac02.setEaz132("1");
/*     */         
/* 396 */         ac02.setAac008("1");
/* 397 */         ac02.setAae031(ac21.getAae030());
/* 398 */         list_ac02.add(ac02);
/* 399 */         aac001 = ac02.getAac001();
/* 400 */         eac070 = ac02.getEac070();
/* 401 */       } else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 402 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 403 */         Ac20DTO ac20 = new Ac20DTO();
/* 404 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 405 */         ac20.setEaz132("1");
/* 406 */         ac20.setAac031("1");
/* 407 */         ac20.setAae031(ac22.getAae030());
/* 408 */         list_ac20.add(ac20);
/* 409 */         aac001 = ac20.getAac001();
/* 410 */         if (ac20.getAae140().equals("20")) {
/* 411 */           aae030 = ac20.getAae030();
/*     */         }
/* 413 */       } else if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 414 */         eventbs.load(aa50.getAaz308());
/* 415 */         eventbs.audit();
/* 416 */       } else if ("AC30".equalsIgnoreCase(aa50.getAaz309())) {
/* 417 */         sxbs.load(aa50.getAaz308());
/* 418 */         sxbs.audit11();
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 423 */     bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 424 */     bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 425 */     session.flush();
/*     */     
/* 427 */     if (eac070 == null) {
/* 428 */       Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 429 */       query_ac02.setLong("aac001", aac001.longValue());
/* 430 */       List<Ac02> ac02Lst = query_ac02.list();
/* 431 */       if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 432 */         Ac02 ac02 = ac02Lst.get(0);
/* 433 */         eac070 = ac02.getEac070();
/*     */       } else {
/* 435 */         eac070 = "0";
/*     */       } 
/*     */     } 
/*     */     
/* 439 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 440 */     PropertyAlterDTO propertydto = ppbs.getPersonInfotoo(((Ac20DTO)list_ac20.get(0)).getAac001(), ((Ac20DTO)list_ac20.get(0)).getAaz001());
/*     */     
/* 442 */     Long aae002_1 = Long.valueOf(0L);
/* 443 */     if (propertydto.getEab014().equals("8")) {
/* 444 */       aae002_1 = aae030;
/*     */     } else {
/* 446 */       aae002_1 = syscal.getOpym();
/*     */     } 
/*     */     try {
/* 449 */       CallableStatement proc = session.connection().prepareCall(
/* 450 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 451 */       proc.setLong(1, aaz002.longValue());
/* 452 */       proc.setLong(2, aae002_1.longValue());
/* 453 */       proc.setString(3, "0");
/* 454 */       proc.setString(4, aae011);
/* 455 */       proc.registerOutParameter(5, 4);
/* 456 */       proc.registerOutParameter(6, 12);
/* 457 */       proc.execute();
/* 458 */       int return_ret = proc.getInt(5);
/* 459 */       String return_msg = proc.getString(6);
/* 460 */       proc.close();
/* 461 */       if (return_ret == -1) {
/* 462 */         throw new AppException(return_msg);
/*     */       }
/* 464 */     } catch (Exception e) {
/* 465 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */ 
/*     */     
/* 469 */     (new TaxParam()).getUnitRegs(aac001, aaz002, "2");
/* 470 */     Bjzt bjzt = eventbs.bjzt(aaz002);
/* 471 */     DeferredContrApplyBS dcbs = new DeferredContrApplyBS();
/* 472 */     Long maxmonth = Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1));
/* 473 */     SubsequentCollectionDTO scdto = new SubsequentCollectionDTO();
/* 474 */     if (propertydto.getEab014().equals("0")) {
/* 475 */       for (int k = 0; k < list_ac20.size(); k++) {
/* 476 */         if ((((Ac20DTO)list_ac20.get(k)).getAae140().equals("10") || ((Ac20DTO)list_ac20.get(k)).getAae140().equals("11") || (((Ac20DTO)list_ac20.get(k)).getAae140().equals("30") && "1".equals(bjzt.getBjzt()))) && ((
/* 477 */           (Ac20DTO)list_ac20.get(k)).getAae030().longValue() < maxmonth.longValue() || ((Ac20DTO)list_ac20.get(k)).getAae030().longValue() == maxmonth.longValue())) {
/*     */           
/* 479 */           scdto.setEaa035("1");
/*     */ 
/*     */ 
/*     */           
/* 483 */           scdto.setAaa115("8");
/* 484 */           scdto.setAab033("2");
/*     */           
/* 486 */           scdto.setAaa121("A20065");
/*     */ 
/*     */ 
/*     */           
/* 490 */           if (propertydto.getEab014().equals("0")) {
/* 491 */             scdto.setEaz133("1");
/*     */           } else {
/* 493 */             scdto.setEaz133("2");
/*     */           } 
/* 495 */           scdto.setSno(aaz002);
/* 496 */           scdto.setParameters(((Ac20DTO)list_ac20.get(k)).getAaz159(), ((Ac20DTO)list_ac20.get(k)).getAaz157(), ((Ac20DTO)list_ac20.get(0)).getAaz001(), ((Ac20DTO)list_ac20.get(0)).getAac001(), propertydto.getAac003(), ((Ac20DTO)list_ac20.get(k)).getAae140(), ((Ac20DTO)list_ac20.get(k)).getEzd001(), ((Ac20DTO)list_ac20.get(k)).getAic020().doubleValue(), ((Ac20DTO)list_ac20.get(k)).getAic020().doubleValue(), "7", ((Ac20DTO)list_ac20.get(k)).getAae030(), maxmonth);
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 501 */     dcbs.save(aaz002, scdto);
/*     */ 
/*     */     
/* 504 */     List<Ac45> ac45Lst = (new DeferredContrApplyBS(aaz002)).audit((SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS());
/* 505 */     Double sum = Double.valueOf(0.0D);
/* 506 */     if (ac45Lst != null && !ac45Lst.isEmpty()) {
/* 507 */       for (int k = 0; k < ac45Lst.size(); k++) {
/* 508 */         sum = Double.valueOf(sum.doubleValue() + ((Ac45)ac45Lst.get(k)).getAae022().doubleValue());
/*     */       }
/*     */     }
/* 511 */     this.sum = sum;
/*     */ 
/*     */     
/* 514 */     int h = 0;
/* 515 */     for (int j = 0; j < list_ac20.size(); j++) {
/* 516 */       if (((Ac20DTO)list_ac20.get(j)).getAae140().equals("20")) {
/*     */         
/* 518 */         String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 519 */         if (!flag.equalsIgnoreCase("false")) {
/*     */           
/* 521 */           BusinessEventDTO eventDto = new BusinessEventDTO();
/* 522 */           Ac23 ac23 = new Ac23();
/* 523 */           eventDto.setAaz002(aaz002);
/* 524 */           eventDto.setAaz309("AC23");
/* 525 */           Long aaz308 = null;
/*     */           try {
/* 527 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 528 */           } catch (Exception e) {
/* 529 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 531 */           ac23.setAaz308(aaz308);
/* 532 */           ac23.setAaz002(aaz002);
/* 533 */           ac23.setAac001(aac001);
/* 534 */           ac23.setEac159(Long.valueOf(flag));
/* 535 */           ac23.setAae030(syscal.getOpym());
/* 536 */           ac23.setEad164("0");
/* 537 */           session.save(ac23);
/*     */         } 
/* 539 */         h = 1;
/* 540 */       } else if (((Ac20DTO)list_ac20.get(j)).getAae140().substring(0, 1).equals("2") && !((Ac20DTO)list_ac20.get(j)).getAae140().equals("20") && !((Ac20DTO)list_ac20.get(j)).getAae140().equals("21")) {
/* 541 */         h = 1;
/*     */       } 
/*     */     } 
/*     */     
/* 545 */     if (h == 1) {
/* 546 */       String time = null;
/* 547 */       if (propertydto.getEab014().equals("8")) {
/* 548 */         time = String.valueOf(aae030 + "01");
/*     */       } else {
/* 550 */         time = String.valueOf(syscal.getOpym() + "01");
/*     */       } 
/* 552 */       Date aae035 = DateUtil.compactStringToDate(time);
/* 553 */       ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 554 */       PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 555 */       String akc021 = null;
/*     */       try {
/* 557 */         Long ai_flag = Long.valueOf(0L);
/* 558 */         List<CheckAae140DTO> li = checkAae140(aac001, "20");
/* 559 */         if (li != null) {
/* 560 */           ai_flag = Long.valueOf(1L);
/*     */         }
/* 562 */         akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), ai_flag);
/* 563 */       } catch (Exception e) {
/* 564 */         throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */       } 
/* 566 */       sxbs.audit3(aac001, akc021);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 662 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 715 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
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
/*     */   public String ybcbxy(Long aac001, Long aae140, Long flag) throws AppException {
/* 731 */     String aae011 = null;
/*     */     try {
/* 733 */       aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 734 */     } catch (Exception e) {
/* 735 */       aae011 = "admin";
/*     */     } 
/*     */ 
/*     */     
/* 739 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 740 */     jdbc.getConnection();
/* 741 */     CallableStatement proc = null;
/* 742 */     String msg = "";
/*     */     try {
/* 744 */       proc = jdbc.getConn().prepareCall("{call ybcbxy(?,?,?,?,?)}");
/* 745 */       proc.setLong(1, aac001.longValue());
/* 746 */       proc.setLong(2, aae140.longValue());
/* 747 */       proc.setLong(3, flag.longValue());
/* 748 */       proc.registerOutParameter(4, 4);
/* 749 */       proc.registerOutParameter(5, 12);
/* 750 */       proc.execute();
/* 751 */       int ret = proc.getInt(4);
/* 752 */       msg = proc.getString(5);
/*     */       
/* 754 */       if (ret < 0) {
/* 755 */         throw new AppException(msg);
/*     */       }
/*     */ 
/*     */       
/* 759 */       if (jdbc.getConn() != null) {
/* 760 */         jdbc.getConn().close();
/*     */       }
/* 762 */       if (proc != null) {
/* 763 */         proc.close();
/* 764 */         proc = null;
/*     */       }
/*     */     
/*     */     }
/* 768 */     catch (Exception e) {
/* 769 */       throw new AppException(e.getMessage());
/*     */     } finally {
/*     */ 
/*     */       
/*     */       try {
/* 774 */         if (jdbc.getConn() != null) {
/* 775 */           jdbc.getConn().close();
/*     */         }
/* 777 */         if (proc != null) {
/* 778 */           proc.close();
/* 779 */           proc = null;
/*     */         }
/*     */       
/* 782 */       } catch (Exception e) {
/* 783 */         System.out.println(e);
/*     */       } 
/*     */     } 
/*     */     
/* 787 */     return msg;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkac23(Long aac001) throws AppException {
/* 797 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 798 */     return payBs.checkac23(aac001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insurereg\AddRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
