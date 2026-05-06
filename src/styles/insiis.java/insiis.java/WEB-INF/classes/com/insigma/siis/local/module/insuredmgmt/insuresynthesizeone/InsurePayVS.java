/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.insuresynthesizeone;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.entity.Operationaudit;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac23;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.InsurePayEventOneBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad10;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.CheckAae140DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesize.Ab02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesizeone.InsurePayDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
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
/*     */ public class InsurePayVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<Ab02DTO> checkaaz001(Long aaz001) throws AppException {
/*  65 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  66 */     return bs.insurecheck(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int checkAc39Ad10(Long aac001) throws AppException {
/*  76 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  77 */     List<Ad10> ad10Lst = bs.checkAc39Ad10(aac001);
/*  78 */     return 2;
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
/*     */   public Ac20DTO checkPerson(Long aac001) throws AppException {
/*  98 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  99 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 100 */     List<Ac20DTO> list = bs.checkPerson(aac001);
/* 101 */     Ac20DTO dto = new Ac20DTO();
/* 102 */     int s = 0, ss = 0;
/* 103 */     if (list == null || list.isEmpty()) {
/* 104 */       dto.setFlag5(s);
/* 105 */       dto.setFlag6(ss);
/*     */     } else {
/* 107 */       for (int i = 0; i < list.size(); i++) {
/* 108 */         if (((Ac20DTO)list.get(i)).getAae140().equals("10") && (((Ac20DTO)list.get(i)).getAac031().equals("1") || ((Ac20DTO)list.get(i)).getAac031().equals("2"))) {
/* 109 */           s = 1;
/* 110 */         } else if (((Ac20DTO)list.get(i)).getAae140().equals("10") && ((Ac20DTO)list.get(i)).getAac008().equals("1")) {
/* 111 */           s = 2;
/*     */         } 
/* 113 */         if (((Ac20DTO)list.get(i)).getAae140().equals("20") && (((Ac20DTO)list.get(i)).getAac031().equals("1") || ((Ac20DTO)list.get(i)).getAac031().equals("2"))) {
/* 114 */           ss = 1;
/* 115 */         } else if (((Ac20DTO)list.get(i)).getAae140().equals("20") && ((Ac20DTO)list.get(i)).getAac008().equals("1")) {
/* 116 */           ss = 2;
/*     */         } 
/*     */       } 
/* 119 */       dto.setFlag5(s);
/* 120 */       dto.setFlag6(ss);
/*     */     } 
/* 122 */     String flag3 = "0";
/* 123 */     String flag4 = "0";
/* 124 */     List<Ac25> list1 = upbs.checkInsuPay(aac001);
/* 125 */     if (list1 != null && !list1.isEmpty()) {
/* 126 */       for (int j = 0; j < list1.size(); j++) {
/* 127 */         if (((Ac25)list1.get(j)).getAae140().equals("10")) {
/* 128 */           flag3 = "1";
/*     */         }
/* 130 */         if (((Ac25)list1.get(j)).getAae140().equals("20")) {
/* 131 */           flag4 = "1";
/*     */         }
/*     */       } 
/* 134 */       dto.setFlag3(flag3);
/* 135 */       dto.setFlag4(flag4);
/*     */     } 
/*     */ 
/*     */     
/* 139 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac20DTO> checkaac001(Long aac001, Long aaz001) throws AppException {
/* 149 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 150 */     List<Ac20DTO> list = bs.personinsurecheck(aac001, aaz001);
/* 151 */     List<Ac25> list1 = bs.checkInsuPay(aac001);
/* 152 */     if (list == null && list.isEmpty()) {
/* 153 */       return null;
/*     */     }
/* 155 */     String flag3 = "0";
/* 156 */     String flag4 = "0"; int i;
/* 157 */     for (i = 0; i < list.size(); i++) {
/* 158 */       if (((Ac20DTO)list.get(i)).getAae140().equals("10") && (((Ac20DTO)list.get(i)).getAaz289().longValue() == 1009L || (
/* 159 */         (Ac20DTO)list.get(i)).getAaz289().longValue() == 1010L || (
/* 160 */         (Ac20DTO)list.get(i)).getAaz289().longValue() == 2009L || (
/* 161 */         (Ac20DTO)list.get(i)).getAaz289().longValue() == 2010L)) {
/* 162 */         flag3 = "1";
/* 163 */       } else if (((Ac20DTO)list.get(i)).getAae140().equals("20") && (((Ac20DTO)list.get(i)).getAaz289().longValue() == 1009L || (
/* 164 */         (Ac20DTO)list.get(i)).getAaz289().longValue() == 1010L || (
/* 165 */         (Ac20DTO)list.get(i)).getAaz289().longValue() == 2009L || (
/* 166 */         (Ac20DTO)list.get(i)).getAaz289().longValue() == 2010L)) {
/* 167 */         flag4 = "1";
/*     */       } 
/*     */     } 
/* 170 */     if (list1 != null && !list1.isEmpty()) {
/* 171 */       for (int j = 0; j < list1.size(); j++) {
/* 172 */         if (((Ac25)list1.get(j)).getAae140().equals("10")) {
/* 173 */           flag3 = "1";
/* 174 */         } else if (((Ac25)list1.get(j)).getAae140().equals("20")) {
/* 175 */           flag4 = "1";
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 180 */     for (i = 0; i < list.size(); i++) {
/* 181 */       ((Ac20DTO)list.get(i)).setFlag3(flag3);
/* 182 */       ((Ac20DTO)list.get(i)).setFlag4(flag4);
/*     */     } 
/* 184 */     return list;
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
/*     */   public List<BatchInsureAndTerminateDTO> getPersonInfoByAaz001(Long aaz001) throws AppException {
/* 196 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 197 */     return bs.checkPersonUnits(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchInsureAndTerminateDTO> checkPersonInsureInfo(String ac01Data, Long aaz001) throws AppException {
/* 207 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/* 208 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/* 209 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 210 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 211 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/* 212 */     JSONArray ac01List = JSONArray.fromObject(ac01Data);
/* 213 */     Long sno = Long.valueOf(HBUtil.getSequence("SQ_SNO"));
/* 214 */     for (int i = 0; i < ac01List.size(); i++) {
/* 215 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 216 */       boolean checked = jObj.getBoolean("check");
/* 217 */       if (checked) {
/* 218 */         Long aac001 = null;
/* 219 */         BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/* 220 */         if (jObj.containsKey("aac003"))
/* 221 */         { dto.setAac003(jObj.getString("aac003"));
/*     */ 
/*     */ 
/*     */           
/* 225 */           if (jObj.containsKey("aae135"))
/* 226 */           { dto.setAae135(jObj.getString("aae135"));
/*     */ 
/*     */ 
/*     */             
/* 230 */             if (jObj.containsKey("aae035"))
/* 231 */             { dto.setAae035(Long.valueOf(jObj.getLong("aae035")));
/*     */ 
/*     */ 
/*     */               
/* 235 */               dto.setCheck(Boolean.valueOf(true));
/* 236 */               StringBuffer error = new StringBuffer();
/* 237 */               String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 238 */               if (aae135.equalsIgnoreCase("Error"))
/* 239 */               { error.append("韬唤璇佹牸寮忎笉瀵?");
/* 240 */                 dto.setCheck(Boolean.valueOf(false));
/* 241 */                 dto.setError(error.toString());
/* 242 */                 batchList.add(dto); }
/*     */               else
/*     */               
/* 245 */               { dto.setAae135(aae135);
/*     */ 
/*     */                 
/* 248 */                 List<Ac01> ac01Lst = personPublicBS.findcheckPersonInfoByIdCard(aae135);
/* 249 */                 if (ac01Lst != null && !ac01Lst.isEmpty() && ac01Lst.size() > 1)
/* 250 */                 { dto.setCheck(Boolean.valueOf(false));
/* 251 */                   dto.setError("浜哄憳鍩烘湰淇℃伅鐧昏瀛樺湪澶氭潯!");
/* 252 */                   batchList.add(dto); }
/*     */                 
/*     */                 else
/*     */                 
/* 256 */                 { String sex = String.valueOf(idCardManageBS.getSexFromIdCard(dto.getAae135()));
/* 257 */                   PersonPublicDTO personPubDto = personPublicBS.findPersonInfoByIdCard(dto.getAae135());
/* 258 */                   if (personPubDto == null)
/* 259 */                   { error.append("鏁版嵁搴撲腑鏃犳浜猴紒");
/* 260 */                     dto.setCheck(Boolean.valueOf(false));
/* 261 */                     dto.setError(error.toString());
/* 262 */                     batchList.add(dto); }
/*     */                   else
/*     */                   
/* 265 */                   { aac001 = personPubDto.getAac001();
/* 266 */                     dto.setAac001(aac001);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/* 282 */                     String flag1 = "0";
/* 283 */                     String flag2 = "0";
/* 284 */                     List<Ac20DTO> list = bs.checkPerson(aac001);
/* 285 */                     if (list == null || list.isEmpty()) {
/* 286 */                       dto.setFlag1(flag1);
/* 287 */                       dto.setFlag2(flag2);
/*     */                     } else {
/* 289 */                       for (int k = 0; k < list.size(); k++) {
/* 290 */                         if (((Ac20DTO)list.get(k)).getAae140().equals("10") && (((Ac20DTO)list.get(k)).getAac031().equals("1") || ((Ac20DTO)list.get(k)).getAac031().equals("2"))) {
/* 291 */                           flag1 = "1";
/* 292 */                         } else if (((Ac20DTO)list.get(k)).getAae140().equals("10") && ((Ac20DTO)list.get(k)).getAac008().equals("1")) {
/* 293 */                           flag1 = "2";
/*     */                         } 
/* 295 */                         if (((Ac20DTO)list.get(k)).getAae140().equals("20") && (((Ac20DTO)list.get(k)).getAac031().equals("1") || ((Ac20DTO)list.get(k)).getAac031().equals("2"))) {
/* 296 */                           flag2 = "1";
/* 297 */                         } else if (((Ac20DTO)list.get(k)).getAae140().equals("20") && ((Ac20DTO)list.get(k)).getAac008().equals("1")) {
/* 298 */                           flag2 = "2";
/*     */                         } 
/*     */                       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                       
/* 306 */                       dto.setFlag1(flag1);
/* 307 */                       dto.setFlag2(flag2);
/*     */                     } 
/*     */                     
/* 310 */                     String flag3 = "0";
/* 311 */                     String flag4 = "0";
/* 312 */                     List<Ac25> list1 = upbs.checkInsuPay(aac001);
/* 313 */                     if (list1 != null && !list1.isEmpty()) {
/* 314 */                       for (int j = 0; j < list1.size(); j++) {
/* 315 */                         if (((Ac25)list1.get(j)).getAae140().equals("10")) {
/* 316 */                           flag3 = "1";
/*     */                         }
/* 318 */                         if (((Ac25)list1.get(j)).getAae140().equals("20")) {
/* 319 */                           flag4 = "1";
/*     */                         }
/*     */                       } 
/*     */                     }
/* 323 */                     dto.setFlag3(flag3);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/* 339 */                     if (!upbs.checkyl(aac001)) {
/* 340 */                       error.append("鍏昏€侀€€鑱岀姸鎬侊紒");
/*     */                     }
/*     */ 
/*     */                     
/* 344 */                     if (!upbs.checkInsure(aac001)) {
/* 345 */                       error.append("鍖讳繚鍦?97233澶变笟鍖讳繚鍗曚綅鍙備繚缂磋垂锛?);
/* 346 */                       dto.setCheck(Boolean.valueOf(false));
/*     */                     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/* 362 */                     boolean flag20 = bs.queryac20_check(aac001, Long.valueOf(47578L), "20");
/* 363 */                     if (!flag20) {
/* 364 */                       error.append("璇ヤ汉鍛樼洰鍓嶅湪200221鍗曚綅鍙備繚锛岃涓氬姟鍒ゆ柇鏄惁缁х画锛?);
/* 365 */                       dto.setCheck(Boolean.valueOf(false));
/*     */                     } 
/*     */ 
/*     */ 
/*     */                     
/* 370 */                     dto.setError(error.toString());
/* 371 */                     dto.setCheckid(i);
/* 372 */                     dto.setSno(sno);
/* 373 */                     dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 374 */                     batchList.add(dto); }  }  }  } else { break; }  } else { break; }  } else { break; }
/*     */       
/*     */       } 
/* 377 */     }  return batchList;
/*     */   }
/*     */   
/*     */   public void saveInsurePay(InsurePayDTO dto) throws AppException {
/* 381 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 382 */     logDto.setAaa121(dto.getAaa121());
/* 383 */     Long aaz002 = null;
/*     */     try {
/* 385 */       aaz002 = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 386 */     } catch (Exception e) {
/* 387 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 389 */     dto.setAaz002(aaz002);
/* 390 */     InsurePayEventOneBS bs = new InsurePayEventOneBS();
/* 391 */     bs.save(dto);
/* 392 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 408 */     PersonnelCollectBS pcbs = new PersonnelCollectBS();
/* 409 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 410 */     ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 411 */     SysCal syscal = new SysCal();
/* 412 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 413 */     HBSession session = HBUtil.getHBSession();
/* 414 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 415 */     InsurePayEventOneBS eventbs = new InsurePayEventOneBS();
/* 416 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 417 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 418 */     query.setLong("aaz002", aaz002.longValue());
/* 419 */     List<Aa50> listAa50 = query.list();
/* 420 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 421 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 422 */     if (listAa50.size() <= 0) {
/* 423 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 425 */     for (int i = 0; i < listAa50.size(); i++) {
/* 426 */       Aa50 aa50 = listAa50.get(i);
/* 427 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 428 */         eventbs.load(aa50.getAaz308());
/*     */       }
/*     */     } 
/* 431 */     eventbs.audit(aaz002);
/*     */     
/* 433 */     session.flush();
/*     */ 
/*     */ 
/*     */     
/* 437 */     Long aae030 = Long.valueOf(0L); int j;
/* 438 */     for (j = 0; j < listAa50.size(); j++) {
/* 439 */       Aa50 aa50 = listAa50.get(j);
/* 440 */       if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 441 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 442 */         Ac20DTO ac20 = new Ac20DTO();
/* 443 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 444 */         ac20.setEaz132("1");
/* 445 */         ac20.setAac031("1");
/* 446 */         ac20.setAae031(ac22.getAae030());
/* 447 */         aae030 = ac22.getAae030();
/* 448 */         list_ac20.add(ac20);
/* 449 */         eventbs.audit((Ac20)ac20);
/* 450 */       } else if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 451 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 452 */         Ac02DTO ac02 = new Ac02DTO();
/* 453 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 454 */         ac02.setEaz132("1");
/* 455 */         ac02.setAac008("1");
/* 456 */         ac02.setAae031(ac21.getAae030());
/* 457 */         list_ac02.add(ac02);
/*     */       } 
/*     */     } 
/* 460 */     session.flush();
/*     */ 
/*     */ 
/*     */     
/* 464 */     if (list_ac02 != null && !list_ac02.isEmpty()) {
/* 465 */       bs.insuredRelationMaintain(list_ac02, null, (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     }
/* 467 */     session.flush();
/*     */     
/* 469 */     for (j = 0; j < listAa50.size(); j++) {
/* 470 */       Aa50 aa50 = listAa50.get(j);
/* 471 */       if ("AC30".equalsIgnoreCase(aa50.getAaz309())) {
/* 472 */         sxbs.load(aa50.getAaz308());
/* 473 */         sxbs.audit2();
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 478 */     int flag2 = 0;
/* 479 */     List<Long> list1 = new ArrayList<Long>();
/* 480 */     for (int k = 0; k < list_ac20.size(); k++) {
/* 481 */       Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 482 */       Long tueixTime = sxAlter.getAic162(aac001);
/* 483 */       aae030 = ((Ac20DTO)list_ac20.get(k)).getAae030();
/* 484 */       if (tueixTime.longValue() != 0L) {
/* 485 */         int tueixTImes = Integer.valueOf(tueixTime.toString().substring(0, 6)).intValue();
/* 486 */         Long newtime = Long.valueOf(DateUtil.addMonths(Integer.parseInt(aae030.toString()), -3));
/* 487 */         if (newtime.longValue() > tueixTImes) {
/* 488 */           flag2 = 1;
/*     */         }
/*     */       } 
/*     */       
/* 492 */       Long aaz001 = ((Ac20DTO)list_ac20.get(k)).getAaz001();
/* 493 */       int s = 0;
/* 494 */       String eac070 = eventbs.getEac070(aac001, "20");
/* 495 */       if (list1 == null || list1.isEmpty()) {
/*     */         String akc021;
/* 497 */         List<CheckAae140DTO> list = pcbs.getdDiscontinueThreeMonths(aac001, "20");
/* 498 */         if ((list != null && !list.isEmpty()) || aaz001.longValue() == 19908L || aaz001.longValue() == 20505L || aaz001.longValue() == 50582L) {
/*     */ 
/*     */           
/* 501 */           Ac23 ac23 = new Ac23();
/* 502 */           eventDto.setAaz002(aaz002);
/* 503 */           eventDto.setAaz309("AC23");
/* 504 */           Long aaz308 = null;
/*     */           try {
/* 506 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 507 */           } catch (Exception e) {
/* 508 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 510 */           ac23.setAaz308(aaz308);
/* 511 */           ac23.setAaz002(aaz002);
/* 512 */           ac23.setAac001(aac001);
/* 513 */           ac23.setAae030(syscal.getOpym());
/* 514 */           if (list != null && !list.isEmpty()) {
/* 515 */             ac23.setEac159(Long.valueOf(list.size()));
/*     */           } else {
/* 517 */             ac23.setEac159(Long.valueOf(0L));
/*     */           } 
/*     */           
/* 520 */           ac23.setEad164("0");
/* 521 */           session.save(ac23);
/*     */         } 
/*     */ 
/*     */         
/* 525 */         PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 526 */         if (String.valueOf(aae030).length() == 6)
/* 527 */           aae030 = Long.valueOf(String.valueOf(String.valueOf(aae030)) + "01"); 
/* 528 */         Date aae035 = DateUtil.compactStringToDate(String.valueOf(aae030));
/*     */         
/*     */         try {
/* 531 */           akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 532 */         } catch (Exception e) {
/* 533 */           throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */         } 
/* 535 */         sxbs.audit3(aac001, akc021);
/* 536 */         list1.add(aac001);
/*     */       } else {
/* 538 */         for (int m = 0; m < list1.size(); m++) {
/* 539 */           if (((Long)list1.get(m)).equals(aac001)) {
/* 540 */             s = 1;
/*     */             break;
/*     */           } 
/*     */         } 
/* 544 */         if (s == 0) {
/*     */           String akc021;
/* 546 */           List<CheckAae140DTO> list = pcbs.getdDiscontinueThreeMonths(aac001, "20");
/* 547 */           if ((list != null && !list.isEmpty()) || aaz001.longValue() == 19908L || aaz001.longValue() == 20505L || aaz001.longValue() == 50582L) {
/*     */             
/* 549 */             Ac23 ac23 = new Ac23();
/* 550 */             eventDto.setAaz002(aaz002);
/* 551 */             eventDto.setAaz309("AC23");
/* 552 */             Long aaz308 = null;
/*     */             try {
/* 554 */               aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 555 */             } catch (Exception e) {
/* 556 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", akc021);
/*     */             } 
/* 558 */             ac23.setAaz308(aaz308);
/* 559 */             ac23.setAaz002(aaz002);
/* 560 */             ac23.setAac001(aac001);
/* 561 */             if (list != null && !list.isEmpty()) {
/* 562 */               ac23.setEac159(Long.valueOf(list.size()));
/*     */             } else {
/* 564 */               ac23.setEac159(Long.valueOf(0L));
/*     */             } 
/* 566 */             ac23.setEad164("0");
/* 567 */             ac23.setAae030(syscal.getOpym());
/* 568 */             session.save(ac23);
/*     */           } 
/*     */ 
/*     */           
/* 572 */           PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 573 */           if (String.valueOf(aae030).length() == 6)
/* 574 */             aae030 = Long.valueOf(String.valueOf(String.valueOf(aae030)) + "01"); 
/* 575 */           Date aae035 = DateUtil.compactStringToDate(String.valueOf(aae030));
/*     */           
/*     */           try {
/* 578 */             akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 579 */           } catch (Exception e) {
/* 580 */             throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */           } 
/* 582 */           sxbs.audit3(aac001, akc021);
/* 583 */           list1.add(aac001);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 588 */     session.flush();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 617 */       CallableStatement proc = session.connection().prepareCall(
/* 618 */           "{call SBP_FUNDCOLLECT.P_PERSONMEDACCOUNTHANDLE_ZG(?,?,?,?,?,?)}");
/* 619 */       proc.setLong(1, aaz002.longValue());
/* 620 */       proc.setLong(2, Long.valueOf(aae030.toString().substring(0, 6)).longValue());
/* 621 */       proc.setString(3, "0");
/* 622 */       proc.setString(4, aae011);
/* 623 */       proc.registerOutParameter(5, 4);
/* 624 */       proc.registerOutParameter(6, 12);
/* 625 */       proc.execute();
/* 626 */       int return_ret = proc.getInt(5);
/* 627 */       String return_msg = proc.getString(6);
/* 628 */       proc.close();
/* 629 */       if (return_ret == -1) {
/* 630 */         throw new AppException(return_msg);
/*     */       }
/* 632 */     } catch (Exception e) {
/* 633 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/* 635 */     session.flush();
/* 636 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 637 */     Operationaudit audit = (Operationaudit)session.createQuery("from Operationaudit o where o.seno=:seno").setLong("seno", aaz002.longValue()).uniqueResult();
/* 638 */     audit.setAuopseno(Long.valueOf(OpLogManager.getOpseno()));
/* 639 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insuresynthesizeone\InsurePayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
