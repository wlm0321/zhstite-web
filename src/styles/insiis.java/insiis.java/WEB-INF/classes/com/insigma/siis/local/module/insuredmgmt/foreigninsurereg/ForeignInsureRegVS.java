/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.foreigninsurereg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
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
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.insuredmgmt.foreigninsurereg.ForeignInsureRegDTO;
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
/*     */ public class ForeignInsureRegVS extends VSSupport {
/*     */   private Double sum;
/*     */   
/*     */   public Double getSum() {
/*  60 */     return this.sum;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkInsure(Long aac001) throws AppException {
/*  95 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  96 */     SysCal syscal = new SysCal();
/*  97 */     Long aae002 = syscal.getOpym();
/*  98 */     return bs.checkInsuretwo(aac001, aae002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkJBInsure(Long aac001) throws AppException {
/* 108 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 109 */     return bs.checkJBInsure(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkAac001(Long aac001, Long aaz001) throws AppException {
/* 118 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 119 */     SysCal syscal = new SysCal();
/* 120 */     Long aae002 = syscal.getOpym();
/* 121 */     return bs.checkAac001(aac001, aaz001, aae002);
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
/* 134 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 135 */     return bs.checkaaz001(aaz001);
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
/* 146 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 147 */     return bs.getPersonnelShuXing(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonInsuranceDTO> getPersonReg(Long aac001) throws AppException {
/* 157 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 158 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 159 */     List<PersonInsuranceDTO> list = bs.getPeopleInsureInfo(aac001);
/* 160 */     if (list != null && !list.isEmpty()) {
/* 161 */       List<PersonInsuranceDTO> dtolist = new ArrayList<PersonInsuranceDTO>();
/* 162 */       for (int i = 0; i < list.size(); i++) {
/* 163 */         PersonInsuranceDTO dto = new PersonInsuranceDTO();
/* 164 */         CopyEventBeanExtends.copy(list.get(i), dto);
/* 165 */         dto.setLasttime(payBs.findlasttime(aac001, ((PersonInsuranceDTO)list.get(i)).getAae140()));
/* 166 */         dtolist.add(dto);
/*     */       } 
/* 168 */       return dtolist;
/*     */     } 
/* 170 */     return null;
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
/* 184 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 185 */     List<KeyAndValueDTO<String, String>> insureList = bs.getEac066(aac012);
/* 186 */     return insureList;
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
/* 197 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 198 */     List<UnitsInsureDTO> list = new ArrayList<UnitsInsureDTO>();
/* 199 */     SysCal syscal = new SysCal();
/* 200 */     aae035 = syscal.getOpym();
/* 201 */     List<UnitsInsureDTO> unitList = bs.findUnits(aaz001, eac066, aae035);
/* 202 */     for (int i = 0; i < unitList.size(); i++) {
/* 203 */       if (!((UnitsInsureDTO)unitList.get(i)).getAae140().equals("13")) {
/* 204 */         list.add(unitList.get(i));
/*     */       }
/*     */     } 
/* 207 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double setAic020Value() throws AppException {
/* 214 */     HBSession sess = HBUtil.getHBSession();
/* 215 */     Query query = sess.createQuery("from Aa02 a where a.eaa022='46' order by eaa021 asc");
/* 216 */     List<Aa02> aa02Lst = query.list();
/* 217 */     return ((Aa02)aa02Lst.get(aa02Lst.size() - 1)).getEaa023();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getEaa023() throws AppException {
/* 227 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 228 */     Double eaa023 = payBs.findEaa023();
/* 229 */     return eaa023;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long findlasttime(Long aac001, String aae140) throws AppException {
/* 239 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 240 */     return payBs.findlasttime(aac001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long findcuttime(Long aac001, String aae140) throws AppException {
/* 250 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 251 */     return payBs.findcuttime(aac001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(ForeignInsureRegDTO dto) throws AppException {
/* 259 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 260 */     logDto.setAaa121("A20002");
/* 261 */     Long aaz002 = null;
/*     */     try {
/* 263 */       aaz002 = BusinessLogBS.initializeBusLog("A20002", "1");
/* 264 */     } catch (Exception e) {
/* 265 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 267 */     AddRegVSDTO vsdto = new AddRegVSDTO();
/* 268 */     BeanUtil.propertyCopy(dto, vsdto);
/* 269 */     vsdto.setAaz002(aaz002);
/* 270 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 271 */     Long aaz001 = null;
/*     */     try {
/* 273 */       aaz001 = upbs.getUnitsId(vsdto.getAab001());
/* 274 */     } catch (Exception exception) {}
/*     */ 
/*     */     
/* 277 */     if (aaz001 != null) {
/* 278 */       vsdto.setAaz001(aaz001);
/*     */     }
/* 280 */     AddRegEventBS bs = new AddRegEventBS();
/* 281 */     bs.save(vsdto);
/* 282 */     AuditManager.addAudit(aaz002);
/* 283 */     return aaz002;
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 297 */     Long aac001 = Long.valueOf(0L);
/* 298 */     Long aae030 = Long.valueOf(0L);
/* 299 */     SysCal syscal = new SysCal();
/* 300 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 301 */     HBSession session = HBUtil.getHBSession();
/* 302 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 303 */     AddRegEventBS eventbs = new AddRegEventBS();
/* 304 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 305 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 306 */     query.setLong("aaz002", aaz002.longValue());
/* 307 */     List<Aa50> listAa50 = query.list();
/* 308 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 309 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 310 */     if (listAa50.size() <= 0) {
/* 311 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 313 */     String eac070 = null;
/* 314 */     for (int i = 0; i < listAa50.size(); i++) {
/* 315 */       Aa50 aa50 = listAa50.get(i);
/*     */       
/* 317 */       if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 318 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 319 */         Ac02DTO ac02 = new Ac02DTO();
/* 320 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 321 */         ac02.setEaz132("1");
/*     */         
/* 323 */         ac02.setAac008("1");
/* 324 */         ac02.setAae031(ac21.getAae030());
/* 325 */         list_ac02.add(ac02);
/* 326 */         aac001 = ac02.getAac001();
/* 327 */         eac070 = ac02.getEac070();
/* 328 */       } else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 329 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 330 */         Ac20DTO ac20 = new Ac20DTO();
/* 331 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 332 */         ac20.setEaz132("1");
/* 333 */         ac20.setAac031("1");
/* 334 */         ac20.setAae031(ac22.getAae030());
/* 335 */         list_ac20.add(ac20);
/* 336 */         aac001 = ac20.getAac001();
/* 337 */         if (ac20.getAae140().equals("20")) {
/* 338 */           aae030 = ac20.getAae030();
/*     */         }
/* 340 */       } else if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 341 */         eventbs.load(aa50.getAaz308());
/* 342 */         eventbs.audit();
/* 343 */       } else if ("AC30".equalsIgnoreCase(aa50.getAaz309())) {
/* 344 */         sxbs.load(aa50.getAaz308());
/* 345 */         sxbs.audit11();
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 350 */     bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 351 */     bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 352 */     session.flush();
/*     */     
/* 354 */     if (eac070 == null) {
/* 355 */       Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 356 */       query_ac02.setLong("aac001", aac001.longValue());
/* 357 */       List<Ac02> ac02Lst = query_ac02.list();
/* 358 */       if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 359 */         Ac02 ac02 = ac02Lst.get(0);
/* 360 */         eac070 = ac02.getEac070();
/*     */       } else {
/* 362 */         eac070 = "0";
/*     */       } 
/*     */     } 
/*     */     
/* 366 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 367 */     PropertyAlterDTO propertydto = ppbs.getPersonInfotoo(((Ac20DTO)list_ac20.get(0)).getAac001(), ((Ac20DTO)list_ac20.get(0)).getAaz001());
/*     */     
/* 369 */     Long aae002_1 = Long.valueOf(0L);
/* 370 */     if (propertydto.getEab014().equals("8")) {
/* 371 */       aae002_1 = aae030;
/*     */     } else {
/* 373 */       aae002_1 = syscal.getOpym();
/*     */     } 
/*     */     try {
/* 376 */       CallableStatement proc = session.connection().prepareCall(
/* 377 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 378 */       proc.setLong(1, aaz002.longValue());
/* 379 */       proc.setLong(2, aae002_1.longValue());
/* 380 */       proc.setString(3, "0");
/* 381 */       proc.setString(4, aae011);
/* 382 */       proc.registerOutParameter(5, 4);
/* 383 */       proc.registerOutParameter(6, 12);
/* 384 */       proc.execute();
/* 385 */       int return_ret = proc.getInt(5);
/* 386 */       String return_msg = proc.getString(6);
/* 387 */       proc.close();
/* 388 */       if (return_ret == -1) {
/* 389 */         throw new AppException(return_msg);
/*     */       }
/* 391 */     } catch (Exception e) {
/* 392 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 398 */     DeferredContrApplyBS dcbs = new DeferredContrApplyBS();
/* 399 */     Long maxmonth = Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1));
/* 400 */     SubsequentCollectionDTO scdto = new SubsequentCollectionDTO();
/* 401 */     if (propertydto.getEab014().equals("0")) {
/* 402 */       for (int m = 0; m < list_ac20.size(); m++) {
/* 403 */         if ((((Ac20DTO)list_ac20.get(m)).getAae140().equals("10") || ((Ac20DTO)list_ac20.get(m)).getAae140().equals("11")) && ((
/* 404 */           (Ac20DTO)list_ac20.get(m)).getAae030().longValue() < maxmonth.longValue() || ((Ac20DTO)list_ac20.get(m)).getAae030().longValue() == maxmonth.longValue())) {
/*     */           
/* 406 */           scdto.setEaa035("1");
/*     */ 
/*     */ 
/*     */           
/* 410 */           scdto.setAaa115("8");
/* 411 */           scdto.setAab033("2");
/*     */           
/* 413 */           scdto.setAaa121("A20065");
/*     */ 
/*     */ 
/*     */           
/* 417 */           if (propertydto.getEab014().equals("0")) {
/* 418 */             scdto.setEaz133("1");
/*     */           } else {
/* 420 */             scdto.setEaz133("2");
/*     */           } 
/* 422 */           scdto.setSno(aaz002);
/* 423 */           scdto.setParameters(((Ac20DTO)list_ac20.get(m)).getAaz159(), ((Ac20DTO)list_ac20.get(m)).getAaz157(), ((Ac20DTO)list_ac20.get(0)).getAaz001(), ((Ac20DTO)list_ac20.get(0)).getAac001(), propertydto.getAac003(), ((Ac20DTO)list_ac20.get(m)).getAae140(), ((Ac20DTO)list_ac20.get(m)).getEzd001(), ((Ac20DTO)list_ac20.get(m)).getAic020().doubleValue(), ((Ac20DTO)list_ac20.get(m)).getAic020().doubleValue(), "7", ((Ac20DTO)list_ac20.get(m)).getAae030(), maxmonth);
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 428 */     dcbs.save(aaz002, scdto);
/*     */ 
/*     */     
/* 431 */     List<Ac45> ac45Lst = (new DeferredContrApplyBS(aaz002)).audit((SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS());
/* 432 */     Double sum = Double.valueOf(0.0D);
/* 433 */     if (ac45Lst != null && !ac45Lst.isEmpty()) {
/* 434 */       for (int m = 0; m < ac45Lst.size(); m++) {
/* 435 */         sum = Double.valueOf(sum.doubleValue() + ((Ac45)ac45Lst.get(m)).getAae022().doubleValue());
/*     */       }
/*     */     }
/* 438 */     this.sum = sum;
/*     */ 
/*     */     
/* 441 */     int h = 0;
/* 442 */     for (int j = 0; j < list_ac20.size(); j++) {
/* 443 */       if (((Ac20DTO)list_ac20.get(j)).getAae140().equals("20")) {
/*     */         
/* 445 */         String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 446 */         if (!flag.equalsIgnoreCase("false")) {
/*     */           
/* 448 */           BusinessEventDTO eventDto = new BusinessEventDTO();
/* 449 */           Ac23 ac23 = new Ac23();
/* 450 */           eventDto.setAaz002(aaz002);
/* 451 */           eventDto.setAaz309("AC23");
/* 452 */           Long aaz308 = null;
/*     */           try {
/* 454 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 455 */           } catch (Exception e) {
/* 456 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 458 */           ac23.setAaz308(aaz308);
/* 459 */           ac23.setAaz002(aaz002);
/* 460 */           ac23.setAac001(aac001);
/* 461 */           ac23.setEac159(Long.valueOf(flag));
/* 462 */           ac23.setAae030(syscal.getOpym());
/* 463 */           ac23.setEad164("0");
/* 464 */           session.save(ac23);
/*     */         } 
/* 466 */         h = 1;
/* 467 */       } else if (((Ac20DTO)list_ac20.get(j)).getAae140().substring(0, 1).equals("2") && !((Ac20DTO)list_ac20.get(j)).getAae140().equals("20") && !((Ac20DTO)list_ac20.get(j)).getAae140().equals("21")) {
/* 468 */         h = 1;
/*     */       } 
/*     */     } 
/*     */     
/* 472 */     if (h == 1) {
/* 473 */       String time = null;
/* 474 */       if (propertydto.getEab014().equals("8")) {
/* 475 */         time = String.valueOf(aae030 + "01");
/*     */       } else {
/* 477 */         time = String.valueOf(syscal.getOpym() + "01");
/*     */       } 
/* 479 */       Date aae035 = DateUtil.compactStringToDate(time);
/* 480 */       ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 481 */       PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 482 */       String akc021 = null;
/*     */       try {
/* 484 */         Long ai_flag = Long.valueOf(0L);
/* 485 */         List<CheckAae140DTO> li = checkAae140(aac001, "20");
/* 486 */         if (li != null) {
/* 487 */           ai_flag = Long.valueOf(1L);
/*     */         }
/* 489 */         akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), ai_flag);
/* 490 */       } catch (Exception e) {
/* 491 */         throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */       } 
/* 493 */       sxbs.audit3(aac001, akc021);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 498 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */     
/* 500 */     int ss = 0;
/* 501 */     for (int k = 0; k < list_ac02.size(); k++) {
/* 502 */       if (((Ac02DTO)list_ac02.get(k)).getAae140().equals("10") || ((Ac02DTO)list_ac02.get(k)).equals("11")) {
/* 503 */         ss = 1;
/*     */         break;
/*     */       } 
/*     */     } 
/* 507 */     if (ss == 1)
/*     */     {
/* 509 */       PrintManager.addBillPrint("YW01010006", "", "AAC0011 " + ((Ac02DTO)list_ac02.get(0)).getAac001(), true, 1);
/*     */     }
/*     */     
/* 512 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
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
/*     */   public boolean checkac23(Long aac001) throws AppException {
/* 526 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 527 */     return payBs.checkac23(aac001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\foreigninsurereg\ForeignInsureRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
