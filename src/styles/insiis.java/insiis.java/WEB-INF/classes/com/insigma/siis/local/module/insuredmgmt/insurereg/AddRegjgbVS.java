/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.insurereg;
/*     */ 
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
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.common.entity.Jcc1;
/*     */ import com.insigma.siis.local.business.dxinterface.DxInterfaceBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredContrApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffSubsequentCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.business.jyinterface.JYDJDTO;
/*     */ import com.insigma.siis.local.business.jyinterface.JyInterfaceBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.common.Tax.TaxParam;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.AddRegVSDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.CheckAae140DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class AddRegjgbVS
/*     */   extends VSSupport {
/*     */   private Double sum;
/*     */   
/*     */   public Double getSum() {
/*  68 */     return this.sum;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CheckAae140DTO> checkAae140(Long aac001, String aae140) throws AppException {
/*  78 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  79 */     String flag = bs.medicalInsuranceInterrupt(aac001, aae140);
/*     */     
/*  81 */     if (flag.equalsIgnoreCase("false")) {
/*  82 */       return null;
/*     */     }
/*  84 */     List<CheckAae140DTO> list = new ArrayList<CheckAae140DTO>();
/*  85 */     CheckAae140DTO dto = new CheckAae140DTO();
/*  86 */     dto.setAae140(aae140);
/*  87 */     dto.setFlag2(true);
/*  88 */     list.add(dto);
/*  89 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getInsureInfo(Long aac001) throws AppException {
/*  94 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  95 */     return bs.getInsureInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkInsure(Long aac001) throws AppException {
/* 105 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 106 */     SysCal syscal = new SysCal();
/* 107 */     Long aae002 = syscal.getOpym();
/* 108 */     return bs.checkInsuretwo(aac001, aae002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkJBInsure(Long aac001) throws AppException {
/* 118 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 119 */     return bs.checkJBInsure(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkAac001(Long aac001, Long aaz001) throws AppException {
/* 128 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 129 */     SysCal syscal = new SysCal();
/* 130 */     Long aae002 = syscal.getOpym();
/* 131 */     return bs.checkAac001(aac001, aaz001, aae002);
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
/* 144 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 145 */     return bs.checkaaz001(aaz001);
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
/* 156 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 157 */     return bs.getPersonnelShuXing(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonInsuranceDTO> getPersonReg(Long aac001) throws AppException {
/* 167 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 168 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 169 */     List<PersonInsuranceDTO> list = bs.getPeopleInsureInfo(aac001);
/* 170 */     if (list != null && !list.isEmpty()) {
/* 171 */       List<PersonInsuranceDTO> dtolist = new ArrayList<PersonInsuranceDTO>();
/* 172 */       for (int i = 0; i < list.size(); i++) {
/* 173 */         PersonInsuranceDTO dto = new PersonInsuranceDTO();
/* 174 */         CopyEventBeanExtends.copy(list.get(i), dto);
/* 175 */         dto.setLasttime(payBs.findlasttime(aac001, ((PersonInsuranceDTO)list.get(i)).getAae140()));
/* 176 */         dtolist.add(dto);
/*     */       } 
/* 178 */       return dtolist;
/*     */     } 
/* 180 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<PersonInsuranceDTO> getPersonRegJGB(Long aac001) throws AppException {
/* 185 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 186 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 187 */     List<PersonInsuranceDTO> list = bs.getPeopleInsureInfo(aac001);
/* 188 */     if (list != null && !list.isEmpty()) {
/* 189 */       List<PersonInsuranceDTO> dtolist = new ArrayList<PersonInsuranceDTO>();
/* 190 */       for (int i = 0; i < list.size(); i++) {
/* 191 */         PersonInsuranceDTO dto = new PersonInsuranceDTO();
/* 192 */         CopyEventBeanExtends.copy(list.get(i), dto);
/* 193 */         if (!"20".equals(dto.getAae140()) && !"21".equals(dto.getAae140()) && !"22".equals(dto.getAae140()) && !"23".equals(dto.getAae140()) && !"25".equals(dto.getAae140()) && !"40".equals(dto.getAae140())) {
/* 194 */           dto.setLasttime(payBs.findlasttime(aac001, ((PersonInsuranceDTO)list.get(i)).getAae140()));
/* 195 */           dtolist.add(dto);
/*     */         } 
/*     */       } 
/*     */       
/* 199 */       return dtolist;
/*     */     } 
/* 201 */     return null;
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
/* 215 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 216 */     List<KeyAndValueDTO<String, String>> insureList = bs.getEac066(aac012);
/* 217 */     return insureList;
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
/* 228 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 229 */     List<UnitsInsureDTO> list = new ArrayList<UnitsInsureDTO>();
/* 230 */     SysCal syscal = new SysCal();
/* 231 */     aae035 = syscal.getOpym();
/* 232 */     List<UnitsInsureDTO> unitList = bs.findUnits(aaz001, eac066, aae035);
/* 233 */     for (int i = 0; i < unitList.size(); i++) {
/* 234 */       if (!((UnitsInsureDTO)unitList.get(i)).getAae140().equals("13")) {
/* 235 */         list.add(unitList.get(i));
/*     */       }
/*     */     } 
/* 238 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<UnitsInsureDTO> getUnitsJGB(Long aaz001, String eac066, Long aae035) throws AppException {
/* 243 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 244 */     List<UnitsInsureDTO> list = new ArrayList<UnitsInsureDTO>();
/* 245 */     SysCal syscal = new SysCal();
/* 246 */     aae035 = syscal.getOpym();
/* 247 */     List<UnitsInsureDTO> unitList = bs.findUnits(aaz001, eac066, aae035);
/* 248 */     for (int i = 0; i < unitList.size(); i++) {
/* 249 */       if (!((UnitsInsureDTO)unitList.get(i)).getAae140().equals("13") && !((UnitsInsureDTO)unitList.get(i)).getAae140().equals("20") && !((UnitsInsureDTO)unitList.get(i)).getAae140().equals("21") && !((UnitsInsureDTO)unitList.get(i)).getAae140().equals("22") && !((UnitsInsureDTO)unitList.get(i)).getAae140().equals("23") && !((UnitsInsureDTO)unitList.get(i)).getAae140().equals("40") && !((UnitsInsureDTO)unitList.get(i)).getAae140().equals("10")) {
/* 250 */         list.add(unitList.get(i));
/*     */       }
/*     */     } 
/* 253 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double setAic020Value() throws AppException {
/* 260 */     HBSession sess = HBUtil.getHBSession();
/* 261 */     Query query = sess.createQuery("from Aa02 a where a.eaa022='46' order by eaa021 asc");
/* 262 */     List<Aa02> aa02Lst = query.list();
/* 263 */     return ((Aa02)aa02Lst.get(aa02Lst.size() - 1)).getEaa023();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getEaa023() throws AppException {
/* 273 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 274 */     Double eaa023 = payBs.findEaa023();
/* 275 */     return eaa023;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long findlasttime(Long aac001, String aae140) throws AppException {
/* 285 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 286 */     return payBs.findlasttime(aac001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long findcuttime(Long aac001, String aae140) throws AppException {
/* 296 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 297 */     return payBs.findcuttime(aac001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long savejgb(AddRegVSDTO vsdto) throws Exception {
/* 305 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 306 */     logDto.setAaa121("A20002");
/* 307 */     Long aaz002 = null;
/*     */     try {
/* 309 */       aaz002 = BusinessLogBS.initializeBusLog("A20002", "1");
/* 310 */     } catch (Exception e) {
/* 311 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 313 */     vsdto.setAaz002(aaz002);
/* 314 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 315 */     Long aaz001 = null;
/*     */     try {
/* 317 */       aaz001 = upbs.getUnitsId(vsdto.getAab001());
/* 318 */     } catch (Exception exception) {}
/*     */ 
/*     */     
/* 321 */     if (aaz001 != null) {
/* 322 */       vsdto.setAaz001(aaz001);
/*     */     }
/* 324 */     AddRegEventBS bs = new AddRegEventBS();
/* 325 */     bs.save(vsdto);
/*     */ 
/*     */     
/* 328 */     YgDTO dto = new YgDTO();
/* 329 */     dto.setAaa121("A1601");
/* 330 */     dto.setAac001(vsdto.getAac001().toString());
/* 331 */     dto.setFunctionid("A1601");
/* 332 */     dto.setSyncStatus("I");
/* 333 */     dto.setSystemid("003");
/* 334 */     dto.setFromdata("0");
/* 335 */     dto.setEae024("0");
/*     */     
/* 337 */     YgBS ygbs = new YgBS();
/* 338 */     ygbs.shenbao(dto);
/*     */ 
/*     */     
/* 341 */     Thread.sleep(2000L);
/*     */ 
/*     */     
/* 344 */     YgDTO dto2 = new YgDTO();
/* 345 */     dto2.setAaa121("A1602");
/* 346 */     dto2.setAac001(vsdto.getAac001().toString());
/* 347 */     dto2.setFunctionid("A1602");
/* 348 */     dto2.setSyncStatus("I");
/* 349 */     dto2.setSystemid("003");
/* 350 */     dto2.setFromdata("0");
/* 351 */     dto2.setEae024("0");
/*     */     
/* 353 */     YgBS ygbs2 = new YgBS();
/* 354 */     ygbs2.shouli(dto2);
/*     */     
/* 356 */     if (aaz001.toString().equals("1169") || aaz001.toString().equals("3689") || 
/* 357 */       aaz001.toString().equals("246852") || aaz001.toString().equals("246853")) {
/* 358 */       PrintManager.addBillPrint("JX20800882", "", "AAZ002 " + aaz002, true, 1);
/*     */     }
/*     */     
/* 361 */     AuditManager.addAudit(aaz002);
/* 362 */     return aaz002;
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
/* 377 */     Long aac001 = Long.valueOf(0L);
/* 378 */     Long aae030 = Long.valueOf(0L);
/* 379 */     SysCal syscal = new SysCal();
/* 380 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 381 */     HBSession session = HBUtil.getHBSession();
/* 382 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 383 */     AddRegEventBS eventbs = new AddRegEventBS();
/* 384 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 385 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 386 */     query.setLong("aaz002", aaz002.longValue());
/* 387 */     List<Aa50> listAa50 = query.list();
/* 388 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 389 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 390 */     if (listAa50.size() <= 0) {
/* 391 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 393 */     String eac070 = null;
/* 394 */     for (int i = 0; i < listAa50.size(); i++) {
/* 395 */       Aa50 aa50 = listAa50.get(i);
/*     */       
/* 397 */       if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 398 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 399 */         Ac02DTO ac02 = new Ac02DTO();
/* 400 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 401 */         ac02.setEaz132("1");
/*     */         
/* 403 */         ac02.setAac008("1");
/* 404 */         ac02.setAae031(ac21.getAae030());
/* 405 */         list_ac02.add(ac02);
/* 406 */         aac001 = ac02.getAac001();
/* 407 */         eac070 = ac02.getEac070();
/* 408 */       } else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 409 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 410 */         Ac20DTO ac20 = new Ac20DTO();
/* 411 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 412 */         ac20.setEaz132("1");
/* 413 */         ac20.setAac031("1");
/* 414 */         ac20.setAae031(ac22.getAae030());
/* 415 */         list_ac20.add(ac20);
/* 416 */         aac001 = ac20.getAac001();
/* 417 */         if (ac20.getAae140().equals("20")) {
/* 418 */           aae030 = ac20.getAae030();
/*     */         }
/* 420 */       } else if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 421 */         eventbs.load(aa50.getAaz308());
/* 422 */         eventbs.audit();
/* 423 */       } else if ("AC30".equalsIgnoreCase(aa50.getAaz309())) {
/* 424 */         sxbs.load(aa50.getAaz308());
/* 425 */         sxbs.audit11();
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 430 */     bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 431 */     bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 432 */     session.flush();
/*     */     
/* 434 */     if (eac070 == null) {
/* 435 */       Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 436 */       query_ac02.setLong("aac001", aac001.longValue());
/* 437 */       List<Ac02> ac02Lst = query_ac02.list();
/* 438 */       if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 439 */         Ac02 ac02 = ac02Lst.get(0);
/* 440 */         eac070 = ac02.getEac070();
/*     */       } else {
/* 442 */         eac070 = "0";
/*     */       } 
/*     */     } 
/*     */     
/* 446 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 447 */     PropertyAlterDTO propertydto = ppbs.getPersonInfotoo(((Ac20DTO)list_ac20.get(0)).getAac001(), ((Ac20DTO)list_ac20.get(0)).getAaz001());
/*     */     
/* 449 */     Long aae002_1 = Long.valueOf(0L);
/* 450 */     if (propertydto.getEab014().equals("8")) {
/* 451 */       aae002_1 = aae030;
/*     */     } else {
/* 453 */       aae002_1 = syscal.getOpym();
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
/* 477 */     (new TaxParam()).getUnitRegs(aac001, aaz002, "2");
/* 478 */     Bjzt bjzt = eventbs.bjzt(aaz002);
/* 479 */     DeferredContrApplyBS dcbs = new DeferredContrApplyBS();
/* 480 */     Long maxmonth = Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1));
/* 481 */     SubsequentCollectionDTO scdto = new SubsequentCollectionDTO();
/* 482 */     if (propertydto.getEab014().equals("0")) {
/* 483 */       for (int m = 0; m < list_ac20.size(); m++) {
/* 484 */         if ((((Ac20DTO)list_ac20.get(m)).getAae140().equals("10") || ((Ac20DTO)list_ac20.get(m)).getAae140().equals("11") || (((Ac20DTO)list_ac20.get(m)).getAae140().equals("30") && "1".equals(bjzt.getBjzt()))) && ((
/* 485 */           (Ac20DTO)list_ac20.get(m)).getAae030().longValue() < maxmonth.longValue() || ((Ac20DTO)list_ac20.get(m)).getAae030().longValue() == maxmonth.longValue())) {
/*     */           
/* 487 */           scdto.setEaa035("1");
/*     */ 
/*     */ 
/*     */           
/* 491 */           scdto.setAaa115("8");
/* 492 */           scdto.setAab033("2");
/*     */           
/* 494 */           scdto.setAaa121("A20065");
/*     */ 
/*     */ 
/*     */           
/* 498 */           if (propertydto.getEab014().equals("0")) {
/* 499 */             scdto.setEaz133("1");
/*     */           } else {
/* 501 */             scdto.setEaz133("2");
/*     */           } 
/* 503 */           scdto.setSno(aaz002);
/* 504 */           scdto.setParameters(((Ac20DTO)list_ac20.get(m)).getAaz159(), ((Ac20DTO)list_ac20.get(m)).getAaz157(), ((Ac20DTO)list_ac20.get(0)).getAaz001(), ((Ac20DTO)list_ac20.get(0)).getAac001(), propertydto.getAac003(), ((Ac20DTO)list_ac20.get(m)).getAae140(), ((Ac20DTO)list_ac20.get(m)).getEzd001(), ((Ac20DTO)list_ac20.get(m)).getAic020().doubleValue(), ((Ac20DTO)list_ac20.get(m)).getAic020().doubleValue(), "7", ((Ac20DTO)list_ac20.get(m)).getAae030(), maxmonth);
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 509 */     dcbs.save(aaz002, scdto);
/*     */ 
/*     */     
/* 512 */     List<Ac45> ac45Lst = (new DeferredContrApplyBS(aaz002)).audit((SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS());
/* 513 */     Double sum = Double.valueOf(0.0D);
/* 514 */     if (ac45Lst != null && !ac45Lst.isEmpty()) {
/* 515 */       for (int m = 0; m < ac45Lst.size(); m++) {
/* 516 */         sum = Double.valueOf(sum.doubleValue() + ((Ac45)ac45Lst.get(m)).getAae022().doubleValue());
/*     */       }
/*     */     }
/* 519 */     this.sum = sum;
/*     */ 
/*     */     
/* 522 */     int h = 0;
/* 523 */     for (int j = 0; j < list_ac20.size(); j++) {
/* 524 */       if (((Ac20DTO)list_ac20.get(j)).getAae140().equals("20")) {
/*     */         
/* 526 */         String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 527 */         if (!flag.equalsIgnoreCase("false")) {
/*     */           
/* 529 */           BusinessEventDTO eventDto = new BusinessEventDTO();
/* 530 */           Ac23 ac23 = new Ac23();
/* 531 */           eventDto.setAaz002(aaz002);
/* 532 */           eventDto.setAaz309("AC23");
/* 533 */           Long aaz308 = null;
/*     */           try {
/* 535 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 536 */           } catch (Exception e) {
/* 537 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 539 */           ac23.setAaz308(aaz308);
/* 540 */           ac23.setAaz002(aaz002);
/* 541 */           ac23.setAac001(aac001);
/* 542 */           ac23.setEac159(Long.valueOf(flag));
/* 543 */           ac23.setAae030(syscal.getOpym());
/* 544 */           ac23.setEad164("0");
/* 545 */           session.save(ac23);
/*     */         } 
/* 547 */         h = 1;
/* 548 */       } else if (((Ac20DTO)list_ac20.get(j)).getAae140().substring(0, 1).equals("2") && !((Ac20DTO)list_ac20.get(j)).getAae140().equals("20") && !((Ac20DTO)list_ac20.get(j)).getAae140().equals("21")) {
/* 549 */         h = 1;
/*     */       } 
/*     */     } 
/*     */     
/* 553 */     if (h == 1) {
/* 554 */       String time = null;
/* 555 */       if (propertydto.getEab014().equals("8")) {
/* 556 */         time = String.valueOf(aae030 + "01");
/*     */       } else {
/* 558 */         time = String.valueOf(syscal.getOpym() + "01");
/*     */       } 
/* 560 */       Date aae035 = DateUtil.compactStringToDate(time);
/* 561 */       ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 562 */       PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 563 */       String akc021 = null;
/*     */       try {
/* 565 */         Long ai_flag = Long.valueOf(0L);
/* 566 */         List<CheckAae140DTO> li = checkAae140(aac001, "20");
/* 567 */         if (li != null) {
/* 568 */           ai_flag = Long.valueOf(1L);
/*     */         }
/* 570 */         akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), ai_flag);
/* 571 */       } catch (Exception e) {
/* 572 */         throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */       } 
/* 574 */       sxbs.audit3(aac001, akc021);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 582 */     YgDTO dto = new YgDTO();
/* 583 */     dto.setAaa121("A1603");
/* 584 */     dto.setAac001(aac001.toString());
/* 585 */     dto.setFunctionid("A1603");
/* 586 */     dto.setSyncStatus("I");
/* 587 */     dto.setSystemid("003");
/* 588 */     dto.setFromdata("0");
/* 589 */     dto.setEae024("0");
/*     */     
/* 591 */     YgBS ygbs = new YgBS();
/*     */     try {
/* 593 */       ygbs.banli(dto);
/* 594 */     } catch (Exception e) {
/*     */       
/* 596 */       e.printStackTrace();
/*     */     } 
/*     */     
/*     */     try {
/* 600 */       Thread.sleep(2000L);
/* 601 */     } catch (InterruptedException e1) {
/*     */       
/* 603 */       e1.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 607 */     YgDTO dto2 = new YgDTO();
/* 608 */     dto2.setAaa121("A1604");
/* 609 */     dto2.setAac001(aac001.toString());
/* 610 */     dto2.setFunctionid("A1604");
/* 611 */     dto2.setSyncStatus("I");
/* 612 */     dto2.setSystemid("003");
/* 613 */     dto2.setFromdata("0");
/* 614 */     dto2.setEae024("0");
/*     */     
/* 616 */     YgBS ygbs2 = new YgBS();
/*     */     try {
/* 618 */       ygbs2.banjie(dto2);
/* 619 */     } catch (Exception e) {
/*     */       
/* 621 */       e.printStackTrace();
/*     */     } 
/*     */     
/*     */     try {
/* 625 */       Thread.sleep(2000L);
/* 626 */     } catch (InterruptedException e1) {
/*     */       
/* 628 */       e1.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 632 */     YgDTO dto3 = new YgDTO();
/* 633 */     dto3.setAaa121("A1605");
/* 634 */     dto3.setAac001(aac001.toString());
/* 635 */     dto3.setFunctionid("A1605");
/* 636 */     dto3.setSyncStatus("I");
/* 637 */     dto3.setSystemid("003");
/* 638 */     dto3.setFromdata("0");
/* 639 */     dto3.setEae024("0");
/*     */     
/* 641 */     YgBS ygbs3 = new YgBS();
/*     */     try {
/* 643 */       ygbs3.songda(dto3);
/* 644 */     } catch (Exception e) {
/*     */       
/* 646 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 651 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */ 
/*     */     
/* 654 */     JYDJDTO dtdto = new JYDJDTO();
/* 655 */     for (int k = 0; k < list_ac20.size(); k++) {
/* 656 */       if ("50".equals(((Ac20DTO)list_ac20.get(k)).getAae140())) {
/* 657 */         Jcc1 jcc1 = (Jcc1)session.createQuery("from Jcc1 where aaz308='" + ((Ac20DTO)list_ac20.get(k)).getAaz308() + "' and aaz157='" + ((Ac20DTO)list_ac20.get(k)).getAaz157() + "'").uniqueResult();
/* 658 */         if (jcc1 == null) {
/*     */           break;
/*     */         }
/* 661 */         Ab01 ab01 = (Ab01)session.createQuery("from Ab01 where aaz001='" + ((Ac20DTO)list_ac20.get(k)).getAaz001() + "'").uniqueResult();
/* 662 */         Ae10 ae10 = (Ae10)session.createQuery("from Ae10 where aaz001='" + ((Ac20DTO)list_ac20.get(k)).getAaz001() + "'").uniqueResult();
/* 663 */         Ac01 ac01 = (Ac01)session.createQuery("from Ac01 where aac001='" + ((Ac20DTO)list_ac20.get(k)).getAac001() + "'").uniqueResult();
/* 664 */         dtdto.setIN_AAB046(ab01.getAab030());
/* 665 */         dtdto.setIN_AAB001(ab01.getAab001());
/* 666 */         dtdto.setIN_AAB004(ae10.getAab004());
/* 667 */         dtdto.setIN_AAC001(ac01.getEac001());
/* 668 */         dtdto.setIN_AAC003(ac01.getAac003());
/* 669 */         dtdto.setIN_AAC002(ac01.getAae135());
/* 670 */         dtdto.setIN_BCC03Z(((Ac20DTO)list_ac20.get(k)).getAae030().toString());
/* 671 */         dtdto.setIN_BCC9B2("1");
/* 672 */         dtdto.setIN_AAE030(jcc1.getEaa030().toString());
/* 673 */         dtdto.setIN_AAE031(jcc1.getEaa031().toString());
/* 674 */         dtdto.setIN_AAC013("");
/* 675 */         dtdto.setIN_ACC03G("008");
/* 676 */         dtdto.setIN_ACC03F(ac01.getAae135());
/* 677 */         dtdto.setIN_AAC011("10");
/* 678 */         dtdto.setIN_AAC030(ac01.getEac101());
/* 679 */         dtdto.setIN_TMP001("浜哄憳鍙備繚澧炲姞");
/* 680 */         dtdto.setIN_AAE011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 681 */         dtdto.setIN_ACC7G1(((Ac20DTO)list_ac20.get(k)).getAic020().toString());
/* 682 */         dtdto.setIN_AAE041(((Ac20DTO)list_ac20.get(k)).getAae030().toString());
/* 683 */         dtdto.setIN_MODSEQ(String.valueOf(OpLogManager.getOpseno()));
/* 684 */         dtdto.setIN_AAB301("330499");
/* 685 */         JyInterfaceBS jybs = new JyInterfaceBS();
/* 686 */         jybs.setJydjdto(dtdto);
/*     */       } 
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
/*     */     try {
/* 699 */       DxInterfaceBS.plcbdx_server(aaz002);
/* 700 */     } catch (Exception e) {
/*     */       
/* 702 */       throw new AppException("浜哄憳鍙傚姞淇濊皟鐢ㄧ煭鎭帴鍙ｅけ璐?);
/*     */     } 
/* 704 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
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
/*     */   public boolean checkac23(Long aac001) throws AppException {
/* 719 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 720 */     return payBs.checkac23(aac001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insurereg\AddRegjgbVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
