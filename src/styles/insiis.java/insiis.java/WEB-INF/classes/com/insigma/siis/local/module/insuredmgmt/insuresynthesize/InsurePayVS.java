/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.insuresynthesize;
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
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.InsurePayEventBS;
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
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesize.InsurePayDTO;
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
/*     */ public class InsurePayVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<Ab02DTO> checkaaz001(Long aaz001) throws AppException {
/*  64 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  65 */     return bs.insurecheck(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int checkAc39Ad10(Long aac001) throws AppException {
/*  75 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  76 */     List<Ad10> ad10Lst = bs.checkAc39Ad10(aac001);
/*  77 */     if (ad10Lst != null && !ad10Lst.isEmpty()) {
/*  78 */       if (((Ad10)ad10Lst.get(0)).getEad136().equalsIgnoreCase("0")) {
/*  79 */         return 1;
/*     */       }
/*  81 */       return 2;
/*     */     } 
/*     */     
/*  84 */     return 0;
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
/*     */   public Ac20DTO checkPerson(Long aac001) throws AppException {
/*  96 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  97 */     UnitsPublicBS upbs = new UnitsPublicBS();
/*  98 */     List<Ac20DTO> list = bs.checkPerson(aac001);
/*  99 */     Ac20DTO dto = new Ac20DTO();
/* 100 */     int s = 0, ss = 0;
/* 101 */     if (list == null || list.isEmpty()) {
/* 102 */       dto.setFlag5(s);
/* 103 */       dto.setFlag6(ss);
/*     */     } else {
/* 105 */       for (int i = 0; i < list.size(); i++) {
/* 106 */         if (((Ac20DTO)list.get(i)).getAae140().equals("10") && (((Ac20DTO)list.get(i)).getAac031().equals("1") || ((Ac20DTO)list.get(i)).getAac031().equals("2"))) {
/* 107 */           s = 1;
/* 108 */         } else if (((Ac20DTO)list.get(i)).getAae140().equals("10") && ((Ac20DTO)list.get(i)).getAac008().equals("1")) {
/* 109 */           s = 2;
/*     */         } 
/* 111 */         if (((Ac20DTO)list.get(i)).getAae140().equals("20") && (((Ac20DTO)list.get(i)).getAac031().equals("1") || ((Ac20DTO)list.get(i)).getAac031().equals("2"))) {
/* 112 */           ss = 1;
/* 113 */         } else if (((Ac20DTO)list.get(i)).getAae140().equals("20") && ((Ac20DTO)list.get(i)).getAac008().equals("1")) {
/* 114 */           ss = 2;
/*     */         } 
/*     */       } 
/* 117 */       dto.setFlag5(s);
/* 118 */       dto.setFlag6(ss);
/*     */     } 
/* 120 */     String flag3 = "0";
/* 121 */     String flag4 = "0";
/* 122 */     List<Ac25> list1 = upbs.checkInsuPay(aac001);
/* 123 */     if (list1 != null && !list1.isEmpty()) {
/* 124 */       for (int j = 0; j < list1.size(); j++) {
/* 125 */         if (((Ac25)list1.get(j)).getAae140().equals("10")) {
/* 126 */           flag3 = "1";
/*     */         }
/* 128 */         if (((Ac25)list1.get(j)).getAae140().equals("20")) {
/* 129 */           flag4 = "1";
/*     */         }
/*     */       } 
/* 132 */       dto.setFlag3(flag3);
/* 133 */       dto.setFlag4(flag4);
/*     */     } 
/*     */ 
/*     */     
/* 137 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac20DTO> checkaac001(Long aac001, Long aaz001) throws AppException {
/* 147 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 148 */     List<Ac20DTO> list = bs.personinsurecheck(aac001, aaz001);
/* 149 */     List<Ac25> list1 = bs.checkInsuPay(aac001);
/* 150 */     if (list == null && list.isEmpty()) {
/* 151 */       return null;
/*     */     }
/* 153 */     String flag3 = "0";
/* 154 */     String flag4 = "0"; int i;
/* 155 */     for (i = 0; i < list.size(); i++) {
/* 156 */       if (((Ac20DTO)list.get(i)).getAae140().equals("10") && (((Ac20DTO)list.get(i)).getAaz289().longValue() == 1009L || (
/* 157 */         (Ac20DTO)list.get(i)).getAaz289().longValue() == 1010L || (
/* 158 */         (Ac20DTO)list.get(i)).getAaz289().longValue() == 2009L || (
/* 159 */         (Ac20DTO)list.get(i)).getAaz289().longValue() == 2010L)) {
/* 160 */         flag3 = "1";
/* 161 */       } else if (((Ac20DTO)list.get(i)).getAae140().equals("20") && (((Ac20DTO)list.get(i)).getAaz289().longValue() == 1009L || (
/* 162 */         (Ac20DTO)list.get(i)).getAaz289().longValue() == 1010L || (
/* 163 */         (Ac20DTO)list.get(i)).getAaz289().longValue() == 2009L || (
/* 164 */         (Ac20DTO)list.get(i)).getAaz289().longValue() == 2010L)) {
/* 165 */         flag4 = "1";
/*     */       } 
/*     */     } 
/* 168 */     if (list1 != null && !list1.isEmpty()) {
/* 169 */       for (int j = 0; j < list1.size(); j++) {
/* 170 */         if (((Ac25)list1.get(j)).getAae140().equals("10")) {
/* 171 */           flag3 = "1";
/* 172 */         } else if (((Ac25)list1.get(j)).getAae140().equals("20")) {
/* 173 */           flag4 = "1";
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 178 */     for (i = 0; i < list.size(); i++) {
/* 179 */       ((Ac20DTO)list.get(i)).setFlag3(flag3);
/* 180 */       ((Ac20DTO)list.get(i)).setFlag4(flag4);
/*     */     } 
/* 182 */     return list;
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
/* 194 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 195 */     return bs.checkPersonUnits(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchInsureAndTerminateDTO> checkPersonInsureInfo(String ac01Data, Long aaz001) throws AppException {
/* 205 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/* 206 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/* 207 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 208 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 209 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/* 210 */     JSONArray ac01List = JSONArray.fromObject(ac01Data);
/* 211 */     Long sno = Long.valueOf(HBUtil.getSequence("SQ_SNO"));
/* 212 */     for (int i = 0; i < ac01List.size(); i++) {
/* 213 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 214 */       boolean checked = jObj.getBoolean("check");
/* 215 */       if (checked) {
/* 216 */         Long aac001 = null;
/* 217 */         BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/* 218 */         if (jObj.containsKey("aac003"))
/* 219 */         { dto.setAac003(jObj.getString("aac003"));
/*     */ 
/*     */ 
/*     */           
/* 223 */           if (jObj.containsKey("aae135"))
/* 224 */           { dto.setAae135(jObj.getString("aae135"));
/*     */ 
/*     */ 
/*     */             
/* 228 */             if (jObj.containsKey("aae035"))
/* 229 */             { dto.setAae035(Long.valueOf(jObj.getLong("aae035")));
/*     */ 
/*     */ 
/*     */               
/* 233 */               dto.setCheck(Boolean.valueOf(true));
/* 234 */               StringBuffer error = new StringBuffer();
/* 235 */               String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 236 */               if (aae135.equalsIgnoreCase("Error"))
/* 237 */               { error.append("韬唤璇佹牸寮忎笉瀵?");
/* 238 */                 dto.setCheck(Boolean.valueOf(false));
/* 239 */                 dto.setError(error.toString());
/* 240 */                 batchList.add(dto); }
/*     */               else
/*     */               
/* 243 */               { dto.setAae135(aae135);
/*     */ 
/*     */                 
/* 246 */                 List<Ac01> ac01Lst = personPublicBS.findcheckPersonInfoByIdCard(aae135);
/* 247 */                 if (ac01Lst != null && !ac01Lst.isEmpty() && ac01Lst.size() > 1)
/* 248 */                 { dto.setCheck(Boolean.valueOf(false));
/* 249 */                   dto.setError("浜哄憳鍩烘湰淇℃伅鐧昏瀛樺湪澶氭潯!");
/* 250 */                   batchList.add(dto); }
/*     */                 
/*     */                 else
/*     */                 
/* 254 */                 { String sex = String.valueOf(idCardManageBS.getSexFromIdCard(dto.getAae135()));
/* 255 */                   PersonPublicDTO personPubDto = personPublicBS.findPersonInfoByIdCard(dto.getAae135());
/* 256 */                   if (personPubDto == null)
/* 257 */                   { error.append("鏁版嵁搴撲腑鏃犳浜猴紒");
/* 258 */                     dto.setCheck(Boolean.valueOf(false));
/* 259 */                     dto.setError(error.toString());
/* 260 */                     batchList.add(dto); }
/*     */                   else
/*     */                   
/* 263 */                   { aac001 = personPubDto.getAac001();
/* 264 */                     dto.setAac001(aac001);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/* 280 */                     String flag1 = "0";
/* 281 */                     String flag2 = "0";
/* 282 */                     List<Ac20DTO> list = bs.checkPerson(aac001);
/* 283 */                     if (list == null || list.isEmpty()) {
/* 284 */                       dto.setFlag1(flag1);
/* 285 */                       dto.setFlag2(flag2);
/*     */                     } else {
/* 287 */                       for (int k = 0; k < list.size(); k++) {
/* 288 */                         if (((Ac20DTO)list.get(k)).getAae140().equals("10") && (((Ac20DTO)list.get(k)).getAac031().equals("1") || ((Ac20DTO)list.get(k)).getAac031().equals("2"))) {
/* 289 */                           flag1 = "1";
/* 290 */                         } else if (((Ac20DTO)list.get(k)).getAae140().equals("10") && ((Ac20DTO)list.get(k)).getAac008().equals("1")) {
/* 291 */                           flag1 = "2";
/*     */                         } 
/* 293 */                         if (((Ac20DTO)list.get(k)).getAae140().equals("20") && (((Ac20DTO)list.get(k)).getAac031().equals("1") || ((Ac20DTO)list.get(k)).getAac031().equals("2"))) {
/* 294 */                           flag2 = "1";
/* 295 */                         } else if (((Ac20DTO)list.get(k)).getAae140().equals("20") && ((Ac20DTO)list.get(k)).getAac008().equals("1")) {
/* 296 */                           flag2 = "2";
/*     */                         } 
/*     */                       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                       
/* 304 */                       dto.setFlag1(flag1);
/* 305 */                       dto.setFlag2(flag2);
/*     */                     } 
/*     */                     
/* 308 */                     String flag3 = "0";
/* 309 */                     String flag4 = "0";
/* 310 */                     List<Ac25> list1 = upbs.checkInsuPay(aac001);
/* 311 */                     if (list1 != null && !list1.isEmpty()) {
/* 312 */                       for (int j = 0; j < list1.size(); j++) {
/* 313 */                         if (((Ac25)list1.get(j)).getAae140().equals("10")) {
/* 314 */                           flag3 = "1";
/*     */                         }
/* 316 */                         if (((Ac25)list1.get(j)).getAae140().equals("20")) {
/* 317 */                           flag4 = "1";
/*     */                         }
/*     */                       } 
/*     */                     }
/* 321 */                     dto.setFlag3(flag3);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/* 337 */                     if (!upbs.checkyl(aac001)) {
/* 338 */                       error.append("鍏昏€侀€€鑱岀姸鎬侊紒");
/*     */                     }
/*     */ 
/*     */                     
/* 342 */                     if (!upbs.checkInsure(aac001)) {
/* 343 */                       error.append("鍖讳繚鍦?97233澶变笟鍖讳繚鍗曚綅鍙備繚缂磋垂锛?);
/* 344 */                       dto.setCheck(Boolean.valueOf(false));
/*     */                     } 
/*     */ 
/*     */ 
/*     */                     
/* 349 */                     List<Ad10> ad10Lst = bs.checkAc39Ad10(aac001);
/* 350 */                     if (ad10Lst != null && !ad10Lst.isEmpty()) {
/* 351 */                       if (((Ad10)ad10Lst.get(0)).getEad136().equalsIgnoreCase("0")) {
/* 352 */                         error.append("璇ヤ汉鍛樺尰淇濈Щ浜よ垂鐢ㄦ湭鍒拌处锛岃涓氬姟鍒ゆ柇鏄惁缁х画锛?);
/* 353 */                         dto.setCheck(Boolean.valueOf(false));
/*     */                       } 
/*     */                     } else {
/* 356 */                       error.append("璇ヤ汉鍛樺尰淇濈Щ浜よ垂鐢ㄦ湭娴嬬畻锛岃涓氬姟鍒ゆ柇鏄惁缁х画锛?);
/* 357 */                       dto.setCheck(Boolean.valueOf(false));
/*     */                     } 
/*     */                     
/* 360 */                     boolean flag20 = bs.queryac20_check(aac001, Long.valueOf(47578L), "20");
/* 361 */                     if (!flag20) {
/* 362 */                       error.append("璇ヤ汉鍛樼洰鍓嶅湪200221鍗曚綅鍙備繚锛岃涓氬姟鍒ゆ柇鏄惁缁х画锛?);
/* 363 */                       dto.setCheck(Boolean.valueOf(false));
/*     */                     } 
/*     */ 
/*     */ 
/*     */                     
/* 368 */                     dto.setError(error.toString());
/* 369 */                     dto.setCheckid(i);
/* 370 */                     dto.setSno(sno);
/* 371 */                     dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 372 */                     batchList.add(dto); }  }  }  } else { break; }  } else { break; }  } else { break; }
/*     */       
/*     */       } 
/* 375 */     }  return batchList;
/*     */   }
/*     */   
/*     */   public void saveInsurePay(InsurePayDTO dto) throws AppException {
/* 379 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 380 */     logDto.setAaa121(dto.getAaa121());
/* 381 */     Long aaz002 = null;
/*     */     try {
/* 383 */       aaz002 = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 384 */     } catch (Exception e) {
/* 385 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 387 */     dto.setAaz002(aaz002);
/* 388 */     InsurePayEventBS bs = new InsurePayEventBS();
/* 389 */     bs.save(dto);
/* 390 */     AuditManager.addAudit(aaz002);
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
/* 406 */     PersonnelCollectBS pcbs = new PersonnelCollectBS();
/* 407 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 408 */     ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 409 */     SysCal syscal = new SysCal();
/* 410 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 411 */     HBSession session = HBUtil.getHBSession();
/* 412 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 413 */     InsurePayEventBS eventbs = new InsurePayEventBS();
/* 414 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 415 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 416 */     query.setLong("aaz002", aaz002.longValue());
/* 417 */     List<Aa50> listAa50 = query.list();
/* 418 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 419 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 420 */     if (listAa50.size() <= 0) {
/* 421 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 423 */     for (int i = 0; i < listAa50.size(); i++) {
/* 424 */       Aa50 aa50 = listAa50.get(i);
/* 425 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 426 */         eventbs.load(aa50.getAaz308());
/*     */       }
/*     */     } 
/* 429 */     eventbs.audit(aaz002);
/*     */     
/* 431 */     session.flush();
/*     */     
/* 433 */     Long aae030 = Long.valueOf(0L); int j;
/* 434 */     for (j = 0; j < listAa50.size(); j++) {
/* 435 */       Aa50 aa50 = listAa50.get(j);
/* 436 */       if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 437 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 438 */         Ac20DTO ac20 = new Ac20DTO();
/* 439 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 440 */         ac20.setEaz132("1");
/* 441 */         ac20.setAac031("1");
/* 442 */         ac20.setAae031(ac22.getAae030());
/* 443 */         aae030 = ac22.getAae030();
/* 444 */         list_ac20.add(ac20);
/* 445 */         eventbs.audit((Ac20)ac20);
/* 446 */       } else if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 447 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 448 */         Ac02DTO ac02 = new Ac02DTO();
/* 449 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 450 */         ac02.setEaz132("1");
/* 451 */         ac02.setAac008("1");
/* 452 */         ac02.setAae031(ac21.getAae030());
/* 453 */         list_ac02.add(ac02);
/*     */       } 
/*     */     } 
/* 456 */     session.flush();
/*     */     
/* 458 */     if (list_ac02 != null && !list_ac02.isEmpty()) {
/* 459 */       bs.insuredRelationMaintain(list_ac02, null, (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     }
/* 461 */     session.flush();
/*     */     
/* 463 */     for (j = 0; j < listAa50.size(); j++) {
/* 464 */       Aa50 aa50 = listAa50.get(j);
/* 465 */       if ("AC30".equalsIgnoreCase(aa50.getAaz309())) {
/* 466 */         sxbs.load(aa50.getAaz308());
/* 467 */         sxbs.audit2();
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 472 */     int flag2 = 0;
/* 473 */     List<Long> list1 = new ArrayList<Long>();
/* 474 */     for (int k = 0; k < list_ac20.size(); k++) {
/* 475 */       Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 476 */       Long tueixTime = sxAlter.getAic162(aac001);
/* 477 */       aae030 = ((Ac20DTO)list_ac20.get(k)).getAae030();
/* 478 */       if (tueixTime.longValue() != 0L) {
/* 479 */         int tueixTImes = Integer.valueOf(tueixTime.toString().substring(0, 6)).intValue();
/* 480 */         Long newtime = Long.valueOf(DateUtil.addMonths(Integer.parseInt(aae030.toString()), -3));
/* 481 */         if (newtime.longValue() > tueixTImes) {
/* 482 */           flag2 = 1;
/*     */         }
/*     */       } 
/*     */       
/* 486 */       Long aaz001 = ((Ac20DTO)list_ac20.get(k)).getAaz001();
/* 487 */       int s = 0;
/* 488 */       String eac070 = eventbs.getEac070(aac001, "20");
/*     */ 
/*     */       
/* 491 */       if (aaz001.toString().equals("124821") || aaz001.toString().equals("125741")) {
/*     */         try {
/* 493 */           CallableStatement proc = session.connection().prepareCall(
/* 494 */               "{call personcalculate.p_zhongbang(?,?,?)}");
/* 495 */           proc.setLong(1, aaz002.longValue());
/* 496 */           proc.registerOutParameter(2, 4);
/* 497 */           proc.registerOutParameter(3, 12);
/* 498 */           proc.execute();
/* 499 */           int return_ret = proc.getInt(2);
/* 500 */           String return_msg = proc.getString(3);
/* 501 */           proc.close();
/* 502 */           if (return_ret == -1) {
/* 503 */             throw new AppException(return_msg);
/*     */           }
/* 505 */         } catch (Exception e) {
/* 506 */           throw new AppException("澶勭悊鍖讳繚寰呴亣琛ㄥ嚭閿?, e);
/*     */         } 
/*     */       }
/*     */ 
/*     */       
/* 511 */       if (list1 == null || list1.isEmpty()) {
/*     */         String akc021;
/* 513 */         List<CheckAae140DTO> list = pcbs.getdDiscontinueThreeMonths(aac001, "20");
/* 514 */         if ((list != null && !list.isEmpty()) || aaz001.longValue() == 19908L || aaz001.longValue() == 20505L || aaz001.longValue() == 50582L) {
/*     */ 
/*     */           
/* 517 */           Ac23 ac23 = new Ac23();
/* 518 */           eventDto.setAaz002(aaz002);
/* 519 */           eventDto.setAaz309("AC23");
/* 520 */           Long aaz308 = null;
/*     */           try {
/* 522 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 523 */           } catch (Exception e) {
/* 524 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 526 */           ac23.setAaz308(aaz308);
/* 527 */           ac23.setAaz002(aaz002);
/* 528 */           ac23.setAac001(aac001);
/* 529 */           ac23.setAae030(syscal.getOpym());
/* 530 */           if (list != null && !list.isEmpty()) {
/* 531 */             ac23.setEac159(Long.valueOf(list.size()));
/*     */           } else {
/* 533 */             ac23.setEac159(Long.valueOf(0L));
/*     */           } 
/*     */           
/* 536 */           ac23.setEad164("0");
/* 537 */           session.save(ac23);
/*     */         } 
/*     */ 
/*     */         
/* 541 */         PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 542 */         if (String.valueOf(aae030).length() == 6)
/* 543 */           aae030 = Long.valueOf(String.valueOf(String.valueOf(aae030)) + "01"); 
/* 544 */         Date aae035 = DateUtil.compactStringToDate(String.valueOf(aae030));
/*     */         
/*     */         try {
/* 547 */           akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 548 */         } catch (Exception e) {
/* 549 */           throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊" + aac001, e);
/*     */         } 
/* 551 */         sxbs.audit3(aac001, akc021);
/* 552 */         list1.add(aac001);
/*     */       } else {
/* 554 */         for (int m = 0; m < list1.size(); m++) {
/* 555 */           if (((Long)list1.get(m)).equals(aac001)) {
/* 556 */             s = 1;
/*     */             break;
/*     */           } 
/*     */         } 
/* 560 */         if (s == 0) {
/*     */           String akc021;
/* 562 */           List<CheckAae140DTO> list = pcbs.getdDiscontinueThreeMonths(aac001, "20");
/* 563 */           if ((list != null && !list.isEmpty()) || aaz001.longValue() == 19908L || aaz001.longValue() == 20505L || aaz001.longValue() == 50582L) {
/*     */             
/* 565 */             Ac23 ac23 = new Ac23();
/* 566 */             eventDto.setAaz002(aaz002);
/* 567 */             eventDto.setAaz309("AC23");
/* 568 */             Long aaz308 = null;
/*     */             try {
/* 570 */               aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 571 */             } catch (Exception e) {
/* 572 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", akc021);
/*     */             } 
/* 574 */             ac23.setAaz308(aaz308);
/* 575 */             ac23.setAaz002(aaz002);
/* 576 */             ac23.setAac001(aac001);
/* 577 */             if (list != null && !list.isEmpty()) {
/* 578 */               ac23.setEac159(Long.valueOf(list.size()));
/*     */             } else {
/* 580 */               ac23.setEac159(Long.valueOf(0L));
/*     */             } 
/* 582 */             ac23.setEad164("0");
/* 583 */             ac23.setAae030(syscal.getOpym());
/* 584 */             session.save(ac23);
/*     */           } 
/*     */ 
/*     */           
/* 588 */           PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 589 */           if (String.valueOf(aae030).length() == 6)
/* 590 */             aae030 = Long.valueOf(String.valueOf(String.valueOf(aae030)) + "01"); 
/* 591 */           Date aae035 = DateUtil.compactStringToDate(String.valueOf(aae030));
/*     */           
/*     */           try {
/* 594 */             akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 595 */           } catch (Exception e) {
/* 596 */             throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊" + aac001, e);
/*     */           } 
/* 598 */           sxbs.audit3(aac001, akc021);
/* 599 */           list1.add(aac001);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 604 */     session.flush();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 633 */       CallableStatement proc = session.connection().prepareCall(
/* 634 */           "{call SBP_FUNDCOLLECT.P_PERSONMEDACCOUNTHANDLE_ZG(?,?,?,?,?,?)}");
/* 635 */       proc.setLong(1, aaz002.longValue());
/* 636 */       proc.setLong(2, Long.valueOf(aae030.toString().substring(0, 6)).longValue());
/* 637 */       proc.setString(3, "0");
/* 638 */       proc.setString(4, aae011);
/* 639 */       proc.registerOutParameter(5, 4);
/* 640 */       proc.registerOutParameter(6, 12);
/* 641 */       proc.execute();
/* 642 */       int return_ret = proc.getInt(5);
/* 643 */       String return_msg = proc.getString(6);
/* 644 */       proc.close();
/* 645 */       if (return_ret == -1) {
/* 646 */         throw new AppException(return_msg);
/*     */       }
/* 648 */     } catch (Exception e) {
/* 649 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */     
/* 652 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */ 
/*     */     
/* 655 */     Operationaudit audit = (Operationaudit)session.createQuery("from Operationaudit o where o.seno=:seno").setLong("seno", aaz002.longValue()).uniqueResult();
/* 656 */     audit.setAuopseno(Long.valueOf(OpLogManager.getOpseno()));
/* 657 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insuresynthesize\InsurePayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
