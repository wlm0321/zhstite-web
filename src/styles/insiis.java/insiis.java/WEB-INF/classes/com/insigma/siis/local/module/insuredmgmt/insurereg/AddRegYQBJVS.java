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
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class AddRegYQBJVS extends VSSupport {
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
/* 194 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 195 */     List<KeyAndValueDTO<String, String>> insureList = bs.getEac066(aac012);
/* 196 */     return insureList;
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
/* 207 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 208 */     List<UnitsInsureDTO> list = new ArrayList<UnitsInsureDTO>();
/* 209 */     SysCal syscal = new SysCal();
/* 210 */     aae035 = syscal.getOpym();
/* 211 */     List<UnitsInsureDTO> unitList = bs.findUnits(aaz001, eac066, aae035);
/* 212 */     for (int i = 0; i < unitList.size(); i++) {
/* 213 */       if (!((UnitsInsureDTO)unitList.get(i)).getAae140().equals("13")) {
/* 214 */         list.add(unitList.get(i));
/*     */       }
/*     */     } 
/* 217 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double setAic020Value() throws AppException {
/* 224 */     HBSession sess = HBUtil.getHBSession();
/* 225 */     Query query = sess.createQuery("from Aa02 a where a.eaa022='46' order by eaa021 asc");
/* 226 */     List<Aa02> aa02Lst = query.list();
/* 227 */     return ((Aa02)aa02Lst.get(aa02Lst.size() - 1)).getEaa023();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getEaa023() throws AppException {
/* 237 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 238 */     Double eaa023 = payBs.findEaa023();
/* 239 */     return eaa023;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long findlasttime(Long aac001, String aae140) throws AppException {
/* 249 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 250 */     return payBs.findlasttime(aac001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long findcuttime(Long aac001, String aae140) throws AppException {
/* 260 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 261 */     return payBs.findcuttime(aac001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long saveYQBJ(AddRegVSDTO vsdto) throws Exception {
/* 269 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 270 */     logDto.setAaa121("A20165");
/* 271 */     Long aaz002 = null;
/*     */     try {
/* 273 */       aaz002 = BusinessLogBS.initializeBusLog("A20002", "1");
/* 274 */     } catch (Exception e) {
/* 275 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 277 */     vsdto.setAaz002(aaz002);
/* 278 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 279 */     Long aaz001 = null;
/*     */     try {
/* 281 */       aaz001 = upbs.getUnitsId(vsdto.getAab001());
/* 282 */     } catch (Exception exception) {}
/*     */ 
/*     */     
/* 285 */     if (aaz001 != null) {
/* 286 */       vsdto.setAaz001(aaz001);
/*     */     }
/* 288 */     AddRegEventBS bs = new AddRegEventBS();
/* 289 */     bs.save(vsdto);
/*     */ 
/*     */     
/* 292 */     YgDTO dto = new YgDTO();
/* 293 */     dto.setAaa121("A1601");
/* 294 */     dto.setAac001(vsdto.getAac001().toString());
/* 295 */     dto.setFunctionid("A1601");
/* 296 */     dto.setSyncStatus("I");
/* 297 */     dto.setSystemid("003");
/* 298 */     dto.setFromdata("0");
/* 299 */     dto.setEae024("0");
/*     */     
/* 301 */     YgBS ygbs = new YgBS();
/* 302 */     ygbs.shenbao(dto);
/*     */ 
/*     */     
/* 305 */     Thread.sleep(2000L);
/*     */ 
/*     */     
/* 308 */     YgDTO dto2 = new YgDTO();
/* 309 */     dto2.setAaa121("A1602");
/* 310 */     dto2.setAac001(vsdto.getAac001().toString());
/* 311 */     dto2.setFunctionid("A1602");
/* 312 */     dto2.setSyncStatus("I");
/* 313 */     dto2.setSystemid("003");
/* 314 */     dto2.setFromdata("0");
/* 315 */     dto2.setEae024("0");
/*     */     
/* 317 */     YgBS ygbs2 = new YgBS();
/* 318 */     ygbs2.shouli(dto2);
/*     */     
/* 320 */     if (aaz001.toString().equals("1169") || aaz001.toString().equals("3689") || 
/* 321 */       aaz001.toString().equals("246852") || aaz001.toString().equals("246853")) {
/* 322 */       PrintManager.addBillPrint("JX20800882", "", "AAZ002 " + aaz002, true, 1);
/*     */     }
/*     */     
/* 325 */     AuditManager.addAudit(aaz002);
/* 326 */     return aaz002;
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
/* 341 */     Long aac001 = Long.valueOf(0L);
/* 342 */     Long aae030 = Long.valueOf(0L);
/* 343 */     SysCal syscal = new SysCal();
/* 344 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 345 */     HBSession session = HBUtil.getHBSession();
/* 346 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 347 */     AddRegEventBS eventbs = new AddRegEventBS();
/* 348 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 349 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 350 */     query.setLong("aaz002", aaz002.longValue());
/* 351 */     List<Aa50> listAa50 = query.list();
/* 352 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 353 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 354 */     if (listAa50.size() <= 0) {
/* 355 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 357 */     String eac070 = null;
/* 358 */     for (int i = 0; i < listAa50.size(); i++) {
/* 359 */       Aa50 aa50 = listAa50.get(i);
/*     */       
/* 361 */       if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 362 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 363 */         Ac02DTO ac02 = new Ac02DTO();
/* 364 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 365 */         ac02.setEaz132("1");
/*     */         
/* 367 */         ac02.setAac008("1");
/* 368 */         ac02.setAae031(ac21.getAae030());
/* 369 */         list_ac02.add(ac02);
/* 370 */         aac001 = ac02.getAac001();
/* 371 */         eac070 = ac02.getEac070();
/* 372 */       } else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 373 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 374 */         Ac20DTO ac20 = new Ac20DTO();
/* 375 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 376 */         ac20.setEaz132("1");
/* 377 */         ac20.setAac031("1");
/* 378 */         ac20.setAae031(ac22.getAae030());
/* 379 */         list_ac20.add(ac20);
/* 380 */         aac001 = ac20.getAac001();
/* 381 */         if (ac20.getAae140().equals("20")) {
/* 382 */           aae030 = ac20.getAae030();
/*     */         }
/* 384 */       } else if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 385 */         eventbs.load(aa50.getAaz308());
/* 386 */         eventbs.audit();
/* 387 */       } else if ("AC30".equalsIgnoreCase(aa50.getAaz309())) {
/* 388 */         sxbs.load(aa50.getAaz308());
/* 389 */         sxbs.audit11();
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 394 */     bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 395 */     bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 396 */     session.flush();
/*     */     
/* 398 */     if (eac070 == null) {
/* 399 */       Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 400 */       query_ac02.setLong("aac001", aac001.longValue());
/* 401 */       List<Ac02> ac02Lst = query_ac02.list();
/* 402 */       if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 403 */         Ac02 ac02 = ac02Lst.get(0);
/* 404 */         eac070 = ac02.getEac070();
/*     */       } else {
/* 406 */         eac070 = "0";
/*     */       } 
/*     */     } 
/*     */     
/* 410 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 411 */     PropertyAlterDTO propertydto = ppbs.getPersonInfotoo(((Ac20DTO)list_ac20.get(0)).getAac001(), ((Ac20DTO)list_ac20.get(0)).getAaz001());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 416 */     (new TaxParam()).getUnitRegs(aac001, aaz002, "2");
/* 417 */     Bjzt bjzt = eventbs.bjzt(aaz002);
/* 418 */     DeferredContrApplyBS dcbs = new DeferredContrApplyBS();
/* 419 */     Long maxmonth = Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1));
/* 420 */     SubsequentCollectionDTO scdto = new SubsequentCollectionDTO();
/* 421 */     double aic020_10 = 0.0D;
/* 422 */     if (propertydto.getEab014().equals("0") || propertydto.getEab014().equals("8")) {
/* 423 */       for (int m = 0; m < list_ac20.size(); m++) {
/* 424 */         if (!((Ac20DTO)list_ac20.get(m)).getAae140().equals("30") && ((
/* 425 */           (Ac20DTO)list_ac20.get(m)).getAae030().longValue() < maxmonth.longValue() || ((Ac20DTO)list_ac20.get(m)).getAae030().longValue() == maxmonth.longValue())) {
/*     */           
/* 427 */           if (((Ac20DTO)list_ac20.get(m)).getAae140().equals("10")) {
/* 428 */             aic020_10 = ((Ac20DTO)list_ac20.get(m)).getAic020().doubleValue();
/*     */           }
/*     */ 
/*     */           
/* 432 */           scdto.setEaa035("1");
/*     */ 
/*     */ 
/*     */           
/* 436 */           scdto.setAaa115("8");
/* 437 */           scdto.setAab033("2");
/*     */           
/* 439 */           scdto.setAaa121("A20165");
/*     */ 
/*     */ 
/*     */           
/* 443 */           if (propertydto.getEab014().equals("0")) {
/* 444 */             scdto.setEaz133("1");
/*     */           } else {
/* 446 */             scdto.setEaz133("2");
/*     */           } 
/* 448 */           scdto.setSno(aaz002);
/* 449 */           if (((Ac20DTO)list_ac20.get(m)).getAae140().equals("20")) {
/* 450 */             scdto.setParameters(((Ac20DTO)list_ac20.get(m)).getAaz159(), ((Ac20DTO)list_ac20.get(m)).getAaz157(), ((Ac20DTO)list_ac20.get(0)).getAaz001(), ((Ac20DTO)list_ac20.get(0)).getAac001(), propertydto.getAac003(), ((Ac20DTO)list_ac20.get(m)).getAae140(), ((Ac20DTO)list_ac20.get(m)).getEzd001(), aic020_10, ((Ac20DTO)list_ac20.get(m)).getAic020().doubleValue(), "2", ((Ac20DTO)list_ac20.get(m)).getAae030(), maxmonth);
/*     */           } else {
/* 452 */             scdto.setParameters(((Ac20DTO)list_ac20.get(m)).getAaz159(), ((Ac20DTO)list_ac20.get(m)).getAaz157(), ((Ac20DTO)list_ac20.get(0)).getAaz001(), ((Ac20DTO)list_ac20.get(0)).getAac001(), propertydto.getAac003(), ((Ac20DTO)list_ac20.get(m)).getAae140(), ((Ac20DTO)list_ac20.get(m)).getEzd001(), ((Ac20DTO)list_ac20.get(m)).getAic020().doubleValue(), ((Ac20DTO)list_ac20.get(m)).getAic020().doubleValue(), "2", ((Ac20DTO)list_ac20.get(m)).getAae030(), maxmonth);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 458 */     dcbs.save(aaz002, scdto);
/*     */ 
/*     */     
/* 461 */     List<Ac45> ac45Lst = (new DeferredContrApplyBS(aaz002)).audit((SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS());
/* 462 */     Double sum = Double.valueOf(0.0D);
/* 463 */     if (ac45Lst != null && !ac45Lst.isEmpty()) {
/* 464 */       for (int m = 0; m < ac45Lst.size(); m++) {
/* 465 */         sum = Double.valueOf(sum.doubleValue() + ((Ac45)ac45Lst.get(m)).getAae022().doubleValue());
/*     */       }
/*     */     }
/* 468 */     this.sum = sum;
/*     */     
/* 470 */     Long aae002_1 = Long.valueOf(0L);
/* 471 */     if (propertydto.getEab014().equals("8") || propertydto.getEab014().equals("0")) {
/* 472 */       aae002_1 = aae030;
/*     */     } else {
/* 474 */       aae002_1 = syscal.getOpym();
/*     */     } 
/*     */     try {
/* 477 */       CallableStatement proc = session.connection().prepareCall(
/* 478 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 479 */       proc.setLong(1, aaz002.longValue());
/* 480 */       proc.setLong(2, aae002_1.longValue());
/* 481 */       proc.setString(3, "0");
/* 482 */       proc.setString(4, aae011);
/* 483 */       proc.registerOutParameter(5, 4);
/* 484 */       proc.registerOutParameter(6, 12);
/* 485 */       proc.execute();
/* 486 */       int return_ret = proc.getInt(5);
/* 487 */       String return_msg = proc.getString(6);
/* 488 */       proc.close();
/* 489 */       if (return_ret == -1) {
/* 490 */         throw new AppException(return_msg);
/*     */       }
/* 492 */     } catch (Exception e) {
/* 493 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 498 */     int h = 0;
/* 499 */     for (int j = 0; j < list_ac20.size(); j++) {
/* 500 */       if (((Ac20DTO)list_ac20.get(j)).getAae140().equals("20")) {
/*     */         
/* 502 */         String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 503 */         if (!flag.equalsIgnoreCase("false")) {
/*     */           
/* 505 */           BusinessEventDTO eventDto = new BusinessEventDTO();
/* 506 */           Ac23 ac23 = new Ac23();
/* 507 */           eventDto.setAaz002(aaz002);
/* 508 */           eventDto.setAaz309("AC23");
/* 509 */           Long aaz308 = null;
/*     */           try {
/* 511 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 512 */           } catch (Exception e) {
/* 513 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 515 */           ac23.setAaz308(aaz308);
/* 516 */           ac23.setAaz002(aaz002);
/* 517 */           ac23.setAac001(aac001);
/* 518 */           ac23.setEac159(Long.valueOf(flag));
/* 519 */           ac23.setAae030(syscal.getOpym());
/* 520 */           ac23.setEad164("0");
/* 521 */           session.save(ac23);
/*     */         } 
/* 523 */         h = 1;
/* 524 */       } else if (((Ac20DTO)list_ac20.get(j)).getAae140().substring(0, 1).equals("2") && !((Ac20DTO)list_ac20.get(j)).getAae140().equals("20") && !((Ac20DTO)list_ac20.get(j)).getAae140().equals("21")) {
/* 525 */         h = 1;
/*     */       } 
/*     */     } 
/*     */     
/* 529 */     if (h == 1) {
/* 530 */       String time = null;
/* 531 */       if (propertydto.getEab014().equals("8") || propertydto.getEab014().equals("0")) {
/* 532 */         time = String.valueOf(aae030 + "01");
/*     */       } else {
/* 534 */         time = String.valueOf(syscal.getOpym() + "01");
/*     */       } 
/* 536 */       Date aae035 = DateUtil.compactStringToDate(time);
/* 537 */       ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 538 */       PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 539 */       String akc021 = null;
/*     */       try {
/* 541 */         Long ai_flag = Long.valueOf(0L);
/* 542 */         List<CheckAae140DTO> li = checkAae140(aac001, "20");
/* 543 */         if (li != null) {
/* 544 */           ai_flag = Long.valueOf(1L);
/*     */         }
/* 546 */         akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), ai_flag);
/* 547 */       } catch (Exception e) {
/* 548 */         throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */       } 
/* 550 */       sxbs.audit3(aac001, akc021);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 558 */     YgDTO dto = new YgDTO();
/* 559 */     dto.setAaa121("A1603");
/* 560 */     dto.setAac001(aac001.toString());
/* 561 */     dto.setFunctionid("A1603");
/* 562 */     dto.setSyncStatus("I");
/* 563 */     dto.setSystemid("003");
/* 564 */     dto.setFromdata("0");
/* 565 */     dto.setEae024("0");
/*     */     
/* 567 */     YgBS ygbs = new YgBS();
/*     */     try {
/* 569 */       ygbs.banli(dto);
/* 570 */     } catch (Exception e) {
/*     */       
/* 572 */       e.printStackTrace();
/*     */     } 
/*     */     
/*     */     try {
/* 576 */       Thread.sleep(2000L);
/* 577 */     } catch (InterruptedException e1) {
/*     */       
/* 579 */       e1.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 583 */     YgDTO dto2 = new YgDTO();
/* 584 */     dto2.setAaa121("A1604");
/* 585 */     dto2.setAac001(aac001.toString());
/* 586 */     dto2.setFunctionid("A1604");
/* 587 */     dto2.setSyncStatus("I");
/* 588 */     dto2.setSystemid("003");
/* 589 */     dto2.setFromdata("0");
/* 590 */     dto2.setEae024("0");
/*     */     
/* 592 */     YgBS ygbs2 = new YgBS();
/*     */     try {
/* 594 */       ygbs2.banjie(dto2);
/* 595 */     } catch (Exception e) {
/*     */       
/* 597 */       e.printStackTrace();
/*     */     } 
/*     */     
/*     */     try {
/* 601 */       Thread.sleep(2000L);
/* 602 */     } catch (InterruptedException e1) {
/*     */       
/* 604 */       e1.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 608 */     YgDTO dto3 = new YgDTO();
/* 609 */     dto3.setAaa121("A1605");
/* 610 */     dto3.setAac001(aac001.toString());
/* 611 */     dto3.setFunctionid("A1605");
/* 612 */     dto3.setSyncStatus("I");
/* 613 */     dto3.setSystemid("003");
/* 614 */     dto3.setFromdata("0");
/* 615 */     dto3.setEae024("0");
/*     */     
/* 617 */     YgBS ygbs3 = new YgBS();
/*     */     try {
/* 619 */       ygbs3.songda(dto3);
/* 620 */     } catch (Exception e) {
/*     */       
/* 622 */       e.printStackTrace();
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
/* 649 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */ 
/*     */     
/* 652 */     JYDJDTO dtdto = new JYDJDTO();
/* 653 */     for (int k = 0; k < list_ac20.size(); k++) {
/* 654 */       if ("50".equals(((Ac20DTO)list_ac20.get(k)).getAae140())) {
/* 655 */         Jcc1 jcc1 = (Jcc1)session.createQuery("from Jcc1 where aaz308='" + ((Ac20DTO)list_ac20.get(k)).getAaz308() + "' and aaz157='" + ((Ac20DTO)list_ac20.get(k)).getAaz157() + "'").uniqueResult();
/* 656 */         if (jcc1 == null) {
/*     */           break;
/*     */         }
/* 659 */         Ab01 ab01 = (Ab01)session.createQuery("from Ab01 where aaz001='" + ((Ac20DTO)list_ac20.get(k)).getAaz001() + "'").uniqueResult();
/* 660 */         Ae10 ae10 = (Ae10)session.createQuery("from Ae10 where aaz001='" + ((Ac20DTO)list_ac20.get(k)).getAaz001() + "'").uniqueResult();
/* 661 */         Ac01 ac01 = (Ac01)session.createQuery("from Ac01 where aac001='" + ((Ac20DTO)list_ac20.get(k)).getAac001() + "'").uniqueResult();
/* 662 */         dtdto.setIN_AAB046(ab01.getAab030());
/* 663 */         dtdto.setIN_AAB001(ab01.getAab001());
/* 664 */         dtdto.setIN_AAB004(ae10.getAab004());
/* 665 */         dtdto.setIN_AAC001(ac01.getEac001());
/* 666 */         dtdto.setIN_AAC003(ac01.getAac003());
/* 667 */         dtdto.setIN_AAC002(ac01.getAae135());
/* 668 */         dtdto.setIN_BCC03Z(((Ac20DTO)list_ac20.get(k)).getAae030().toString());
/* 669 */         dtdto.setIN_BCC9B2("1");
/* 670 */         dtdto.setIN_AAE030(jcc1.getEaa030().toString());
/* 671 */         dtdto.setIN_AAE031(jcc1.getEaa031().toString());
/* 672 */         dtdto.setIN_AAC013("");
/* 673 */         dtdto.setIN_ACC03G("008");
/* 674 */         dtdto.setIN_ACC03F(ac01.getAae135());
/* 675 */         dtdto.setIN_AAC011("10");
/* 676 */         dtdto.setIN_AAC030(ac01.getEac101());
/* 677 */         dtdto.setIN_TMP001("浜哄憳鍙備繚澧炲姞");
/* 678 */         dtdto.setIN_AAE011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 679 */         dtdto.setIN_ACC7G1(((Ac20DTO)list_ac20.get(k)).getAic020().toString());
/* 680 */         dtdto.setIN_AAE041(((Ac20DTO)list_ac20.get(k)).getAae030().toString());
/* 681 */         dtdto.setIN_MODSEQ(String.valueOf(OpLogManager.getOpseno()));
/* 682 */         dtdto.setIN_AAB301("330499");
/* 683 */         JyInterfaceBS jybs = new JyInterfaceBS();
/* 684 */         jybs.setJydjdto(dtdto);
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
/* 697 */       DxInterfaceBS.plcbdx_server(aaz002);
/* 698 */     } catch (Exception e) {
/*     */       
/* 700 */       throw new AppException("浜哄憳鍙傚姞淇濊皟鐢ㄧ煭鎭帴鍙ｅけ璐?);
/*     */     } 
/* 702 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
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
/*     */   public boolean checkac23(Long aac001) throws AppException {
/* 718 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 719 */     return payBs.checkac23(aac001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insurereg\AddRegYQBJVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
