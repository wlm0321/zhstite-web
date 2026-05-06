/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.insureregverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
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
/*     */ import com.insigma.siis.local.business.common.entity.Dslw;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredContrApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffSubsequentCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.common.Tax.TaxParam;
/*     */ import com.insigma.siis.local.common.Tax.TaxService;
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
/*     */ public class AddRegTownVS
/*     */   extends VSSupport {
/*     */   private Double sum;
/*     */   
/*     */   public Double getSum() {
/*  64 */     return this.sum;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkInsure(Long aac001) throws AppException {
/*  74 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  75 */     return bs.checkInsure(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkJBInsure(Long aac001) throws AppException {
/*  85 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  86 */     return bs.checkJBInsure(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CheckAae140DTO> checkAae140(Long aac001, String aae140) throws AppException {
/*  96 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  97 */     String flag = bs.medicalInsuranceInterrupt(aac001, aae140);
/*     */     
/*  99 */     if (flag.equalsIgnoreCase("false")) {
/* 100 */       return null;
/*     */     }
/* 102 */     List<CheckAae140DTO> list = new ArrayList<CheckAae140DTO>();
/* 103 */     CheckAae140DTO dto = new CheckAae140DTO();
/* 104 */     dto.setAae140(aae140);
/* 105 */     dto.setFlag2(true);
/* 106 */     list.add(dto);
/* 107 */     return list;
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
/* 120 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 121 */     Ab01 ab01 = bs.checkaaz001(aaz001);
/* 122 */     if (!ab01.getEab014().equals("8")) {
/* 123 */       throw new AppException("璇ュ崟浣嶉潪鑷皨鑱屼笟鍗曚綅锛屼笉鍏佽杩涜鎿嶄綔锛?);
/*     */     }
/* 125 */     return ab01;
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
/* 136 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 137 */     return bs.getPersonnelShuXing(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonInsuranceDTO> getPersonReg(Long aac001) throws AppException {
/* 147 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 148 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 149 */     List<PersonInsuranceDTO> list = bs.getPeopleInsureInfo(aac001);
/* 150 */     if (list != null && !list.isEmpty()) {
/* 151 */       List<PersonInsuranceDTO> dtolist = new ArrayList<PersonInsuranceDTO>();
/* 152 */       for (int i = 0; i < list.size(); i++) {
/* 153 */         PersonInsuranceDTO dto = new PersonInsuranceDTO();
/* 154 */         CopyEventBeanExtends.copy(list.get(i), dto);
/* 155 */         dto.setLasttime(payBs.findlasttime(aac001, ((PersonInsuranceDTO)list.get(i)).getAae140()));
/* 156 */         dtolist.add(dto);
/*     */       } 
/* 158 */       return dtolist;
/*     */     } 
/* 160 */     return null;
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
/* 174 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 175 */     List<KeyAndValueDTO<String, String>> insureList = bs.getEac066(aac012);
/* 176 */     return insureList;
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
/* 187 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 188 */     List<UnitsInsureDTO> list = new ArrayList<UnitsInsureDTO>();
/* 189 */     SysCal syscal = new SysCal();
/* 190 */     aae035 = syscal.getOpym();
/* 191 */     List<UnitsInsureDTO> unitList = bs.findUnits(aaz001, eac066, aae035);
/* 192 */     for (int i = 0; i < unitList.size(); i++) {
/* 193 */       if (!((UnitsInsureDTO)unitList.get(i)).getAae140().equals("13")) {
/* 194 */         list.add(unitList.get(i));
/*     */       }
/*     */     } 
/* 197 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double setAic020Value() throws AppException {
/* 204 */     HBSession sess = HBUtil.getHBSession();
/* 205 */     Query query = sess.createQuery("from Aa02 a where a.eaa022='46' order by a.eaa021 asc");
/* 206 */     List<Aa02> aa02Lst = query.list();
/* 207 */     return ((Aa02)aa02Lst.get(aa02Lst.size() - 1)).getEaa023();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getEaa023() throws AppException {
/* 217 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 218 */     Double eaa023 = payBs.findEaa023();
/* 219 */     return eaa023;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long findlasttime(Long aac001, String aae140) throws AppException {
/* 229 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 230 */     return payBs.findlasttime(aac001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long findcuttime(Long aac001, String aae140) throws AppException {
/* 240 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 241 */     return payBs.findcuttime(aac001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(AddRegVSDTO vsdto) throws AppException {
/* 249 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 250 */     logDto.setAaa121("A20002");
/* 251 */     Long aaz002 = null;
/*     */     try {
/* 253 */       aaz002 = BusinessLogBS.initializeBusLog("A20002", "1");
/* 254 */     } catch (Exception e) {
/* 255 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 257 */     vsdto.setAaz002(aaz002);
/* 258 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 259 */     Long aaz001 = null;
/*     */     try {
/* 261 */       aaz001 = upbs.getUnitsId(vsdto.getAab001());
/* 262 */     } catch (Exception exception) {}
/*     */ 
/*     */     
/* 265 */     if (aaz001 != null) {
/* 266 */       vsdto.setAaz001(aaz001);
/*     */     }
/* 268 */     AddRegEventBS bs = new AddRegEventBS();
/* 269 */     bs.save(vsdto);
/* 270 */     AuditManager.addAudit(aaz002);
/* 271 */     PrintManager.addBillPrint("JX11061401", "", "AAC0011 " + vsdto.getAac001(), true, 2);
/* 272 */     return aaz002;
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
/* 286 */     Long aac001 = Long.valueOf(0L);
/* 287 */     Long aae030 = Long.valueOf(0L);
/* 288 */     SysCal syscal = new SysCal();
/* 289 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 290 */     HBSession session = HBUtil.getHBSession();
/* 291 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 292 */     AddRegEventBS eventbs = new AddRegEventBS();
/* 293 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 294 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 295 */     query.setLong("aaz002", aaz002.longValue());
/* 296 */     List<Aa50> listAa50 = query.list();
/* 297 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 298 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 299 */     if (listAa50.size() <= 0) {
/* 300 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 302 */     String eac070 = null;
/* 303 */     for (int i = 0; i < listAa50.size(); i++) {
/* 304 */       Aa50 aa50 = listAa50.get(i);
/*     */       
/* 306 */       if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 307 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 308 */         Ac02DTO ac02 = new Ac02DTO();
/* 309 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 310 */         ac02.setEaz132("1");
/*     */         
/* 312 */         ac02.setAac008("1");
/* 313 */         ac02.setAae031(ac21.getAae030());
/* 314 */         list_ac02.add(ac02);
/* 315 */         aac001 = ac02.getAac001();
/* 316 */         eac070 = ac02.getEac070();
/* 317 */       } else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 318 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 319 */         Ac20DTO ac20 = new Ac20DTO();
/* 320 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 321 */         ac20.setEaz132("1");
/* 322 */         ac20.setAac031("1");
/* 323 */         ac20.setAae031(ac22.getAae030());
/* 324 */         list_ac20.add(ac20);
/* 325 */         aac001 = ac20.getAac001();
/* 326 */         if (ac20.getAae140().equals("20")) {
/* 327 */           aae030 = ac20.getAae030();
/*     */         }
/* 329 */       } else if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 330 */         eventbs.load(aa50.getAaz308());
/* 331 */         eventbs.audit();
/* 332 */       } else if ("AC30".equalsIgnoreCase(aa50.getAaz309())) {
/* 333 */         sxbs.load(aa50.getAaz308());
/* 334 */         sxbs.audit11();
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 339 */     bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 340 */     bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 341 */     session.flush();
/*     */     
/* 343 */     if (eac070 == null) {
/* 344 */       Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 345 */       query_ac02.setLong("aac001", aac001.longValue());
/* 346 */       List<Ac02> ac02Lst = query_ac02.list();
/* 347 */       if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 348 */         Ac02 ac02 = ac02Lst.get(0);
/* 349 */         eac070 = ac02.getEac070();
/*     */       } else {
/* 351 */         eac070 = "0";
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/* 357 */       CallableStatement proc = session.connection().prepareCall(
/* 358 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 359 */       proc.setLong(1, aaz002.longValue());
/* 360 */       proc.setLong(2, syscal.getOpym().longValue());
/* 361 */       proc.setString(3, "0");
/* 362 */       proc.setString(4, aae011);
/* 363 */       proc.registerOutParameter(5, 4);
/* 364 */       proc.registerOutParameter(6, 12);
/* 365 */       proc.execute();
/* 366 */       int return_ret = proc.getInt(5);
/* 367 */       String return_msg = proc.getString(6);
/* 368 */       proc.close();
/* 369 */       if (return_ret == -1) {
/* 370 */         throw new AppException(return_msg);
/*     */       }
/* 372 */     } catch (Exception e) {
/* 373 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */     
/* 376 */     (new TaxParam()).getUnitRegs(aac001, aaz002, "2");
/* 377 */     DeferredContrApplyBS dcbs = new DeferredContrApplyBS();
/* 378 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 379 */     PropertyAlterDTO propertydto = ppbs.getPersonInfotoo(((Ac20DTO)list_ac20.get(0)).getAac001(), ((Ac20DTO)list_ac20.get(0)).getAaz001());
/* 380 */     Long maxmonth = Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1));
/* 381 */     SubsequentCollectionDTO scdto = new SubsequentCollectionDTO();
/* 382 */     if (propertydto.getEab014().equals("0")) {
/* 383 */       for (int m = 0; m < list_ac20.size(); m++) {
/* 384 */         if ((((Ac20DTO)list_ac20.get(m)).getAae140().equals("10") || ((Ac20DTO)list_ac20.get(m)).getAae140().equals("11")) && ((
/* 385 */           (Ac20DTO)list_ac20.get(m)).getAae030().longValue() < maxmonth.longValue() || ((Ac20DTO)list_ac20.get(m)).getAae030().longValue() == maxmonth.longValue())) {
/*     */           
/* 387 */           scdto.setEaa035("1");
/*     */ 
/*     */ 
/*     */           
/* 391 */           scdto.setAaa115("8");
/* 392 */           scdto.setAab033("2");
/*     */           
/* 394 */           scdto.setAaa121("A20065");
/*     */ 
/*     */ 
/*     */           
/* 398 */           if (propertydto.getEab014().equals("0")) {
/* 399 */             scdto.setEaz133("1");
/*     */           } else {
/* 401 */             scdto.setEaz133("2");
/*     */           } 
/* 403 */           scdto.setSno(aaz002);
/* 404 */           scdto.setParameters(((Ac20DTO)list_ac20.get(m)).getAaz159(), ((Ac20DTO)list_ac20.get(m)).getAaz157(), ((Ac20DTO)list_ac20.get(0)).getAaz001(), ((Ac20DTO)list_ac20.get(0)).getAac001(), propertydto.getAac003(), ((Ac20DTO)list_ac20.get(m)).getAae140(), ((Ac20DTO)list_ac20.get(m)).getEzd001(), ((Ac20DTO)list_ac20.get(m)).getAic020().doubleValue(), ((Ac20DTO)list_ac20.get(m)).getAic020().doubleValue(), "7", ((Ac20DTO)list_ac20.get(m)).getAae030(), maxmonth);
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 409 */     dcbs.save(aaz002, scdto);
/*     */ 
/*     */     
/* 412 */     List<Ac45> ac45Lst = (new DeferredContrApplyBS(aaz002)).audit((SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS());
/* 413 */     Double sum = Double.valueOf(0.0D);
/* 414 */     if (ac45Lst != null && !ac45Lst.isEmpty()) {
/* 415 */       for (int m = 0; m < ac45Lst.size(); m++) {
/* 416 */         sum = Double.valueOf(sum.doubleValue() + ((Ac45)ac45Lst.get(m)).getAae022().doubleValue());
/*     */       }
/*     */     }
/* 419 */     this.sum = sum;
/*     */ 
/*     */     
/* 422 */     int h = 0;
/* 423 */     for (int j = 0; j < list_ac20.size(); j++) {
/* 424 */       if (((Ac20DTO)list_ac20.get(j)).getAae140().equals("20")) {
/*     */         
/* 426 */         String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 427 */         if (!flag.equalsIgnoreCase("false")) {
/*     */           
/* 429 */           BusinessEventDTO eventDto = new BusinessEventDTO();
/* 430 */           Ac23 ac23 = new Ac23();
/* 431 */           eventDto.setAaz002(aaz002);
/* 432 */           eventDto.setAaz309("AC23");
/* 433 */           Long aaz308 = null;
/*     */           try {
/* 435 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 436 */           } catch (Exception e) {
/* 437 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 439 */           ac23.setAaz308(aaz308);
/* 440 */           ac23.setAaz002(aaz002);
/* 441 */           ac23.setAac001(aac001);
/* 442 */           ac23.setEac159(Long.valueOf(flag));
/* 443 */           ac23.setAae030(syscal.getOpym());
/* 444 */           ac23.setEad164("0");
/* 445 */           session.save(ac23);
/*     */         } 
/* 447 */         h = 1;
/* 448 */       } else if (((Ac20DTO)list_ac20.get(j)).getAae140().substring(0, 1).equals("2") && !((Ac20DTO)list_ac20.get(j)).getAae140().equals("20") && !((Ac20DTO)list_ac20.get(j)).getAae140().equals("21")) {
/* 449 */         h = 1;
/*     */       } 
/*     */     } 
/*     */     
/* 453 */     if (h == 1) {
/* 454 */       String time = null;
/* 455 */       if (propertydto.getEab014().equals("8")) {
/* 456 */         time = String.valueOf(aae030 + "01");
/*     */       } else {
/* 458 */         time = String.valueOf(syscal.getOpym() + "01");
/*     */       } 
/* 460 */       Date aae035 = DateUtil.compactStringToDate(time);
/* 461 */       ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 462 */       PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 463 */       String akc021 = null;
/*     */       try {
/* 465 */         akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 466 */       } catch (Exception e) {
/* 467 */         throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */       } 
/* 469 */       sxbs.audit3(aac001, akc021);
/*     */     } 
/*     */     
/* 472 */     int ss = 0;
/* 473 */     for (int k = 0; k < list_ac20.size(); k++) {
/* 474 */       if (((Ac20DTO)list_ac20.get(k)).getAaz001().toString().equals("1169") || ((Ac20DTO)list_ac20.get(k)).getAaz001().toString().equals("3689") || ((Ac20DTO)list_ac20.get(k)).getAaz001().toString().equals("246852") || ((Ac20DTO)list_ac20.get(k)).getAaz001().toString().equals("246853")) {
/* 475 */         ss = 1;
/*     */         break;
/*     */       } 
/*     */     } 
/* 479 */     if (ss == 1) {
/* 480 */       PrintManager.addBillPrint("JX20800882", "", "AAZ002 " + aaz002, true, 1);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 485 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 486 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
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
/* 502 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 503 */     return payBs.checkac23(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String saveDslw(Long aac001) throws AppException {
/* 511 */     HBSession sess = HBUtil.getHBSession();
/* 512 */     TaxService tax = new TaxService();
/* 513 */     HBTransaction trans = null;
/* 514 */     trans = sess.beginTransaction();
/* 515 */     String msg = (new TaxParam()).getPerson(aac001);
/* 516 */     trans.commit();
/* 517 */     String x = tax.request(msg);
/* 518 */     String[] a = x.split("\\|");
/* 519 */     String eac151 = null;
/* 520 */     String tt = null;
/* 521 */     System.out.println(a);
/* 522 */     if (a != null && a.length > 0) {
/* 523 */       eac151 = a[13];
/* 524 */       tt = a[1];
/* 525 */       if (tt.equalsIgnoreCase("00")) {
/*     */         
/* 527 */         trans = sess.beginTransaction();
/* 528 */         Query query_ac01 = sess.createQuery("from Dslw a where a.aac001=:aac001 and a.flag='0' and a.eac151=:eac151");
/* 529 */         query_ac01.setLong("aac001", aac001.longValue());
/* 530 */         query_ac01.setString("eac151", eac151);
/* 531 */         Dslw dslw = query_ac01.list().get(0);
/* 532 */         dslw.setFlag("1");
/* 533 */         sess.update(dslw);
/* 534 */         trans.commit();
/*     */       } 
/*     */       
/* 537 */       System.out.println(x);
/*     */       
/* 539 */       if (!tt.equalsIgnoreCase("00")) {
/* 540 */         throw new AppException("璇ヤ汉鍦ㄥ悜鍦扮◣浼犻€佺◣鍙蜂笉鎴愬姛锛?);
/*     */       }
/*     */     } 
/*     */     
/* 544 */     return "";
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
/*     */   public String ybcbxy(Long aac001, Long aae140, Long flag) throws AppException {
/* 556 */     String aae011 = null;
/*     */     try {
/* 558 */       aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 559 */     } catch (Exception e) {
/* 560 */       aae011 = "admin";
/*     */     } 
/*     */ 
/*     */     
/* 564 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 565 */     jdbc.getConnection();
/* 566 */     CallableStatement proc = null;
/* 567 */     String msg = "";
/*     */     try {
/* 569 */       proc = jdbc.getConn().prepareCall("{call ybcbxy(?,?,?,?,?)}");
/* 570 */       proc.setLong(1, aac001.longValue());
/* 571 */       proc.setLong(2, aae140.longValue());
/* 572 */       proc.setLong(3, flag.longValue());
/* 573 */       proc.registerOutParameter(4, 4);
/* 574 */       proc.registerOutParameter(5, 12);
/* 575 */       proc.execute();
/*     */       
/* 577 */       int ret = proc.getInt(4);
/* 578 */       msg = proc.getString(5);
/*     */       
/* 580 */       if (ret < 0) {
/* 581 */         throw new AppException(msg);
/*     */       }
/*     */ 
/*     */       
/* 585 */       if (jdbc.getConn() != null) {
/* 586 */         jdbc.getConn().close();
/*     */       }
/* 588 */       if (proc != null) {
/* 589 */         proc.close();
/* 590 */         proc = null;
/*     */       }
/*     */     
/*     */     }
/* 594 */     catch (Exception e) {
/* 595 */       throw new AppException(e.getMessage());
/*     */     } finally {
/*     */       
/*     */       try {
/* 599 */         if (jdbc.getConn() != null) {
/* 600 */           jdbc.getConn().close();
/*     */         }
/* 602 */         if (proc != null) {
/* 603 */           proc.close();
/* 604 */           proc = null;
/*     */         }
/*     */       
/* 607 */       } catch (Exception e) {
/* 608 */         System.out.println(e);
/*     */       } 
/*     */     } 
/* 611 */     return msg;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insureregverify\AddRegTownVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
