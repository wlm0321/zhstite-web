/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.insuresynthesizetowns;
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
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.InsuresynthesizeTownsBS;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InsuresynthesizeTownsVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Ac20DTO checkPerson(Long aac001) throws AppException {
/*  68 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  69 */     UnitsPublicBS upbs = new UnitsPublicBS();
/*  70 */     List<Ac20DTO> list = bs.checkPerson(aac001);
/*  71 */     Ac20DTO dto = new Ac20DTO();
/*  72 */     int s = 0, ss = 0;
/*  73 */     if (list == null || list.isEmpty()) {
/*  74 */       dto.setFlag5(s);
/*  75 */       dto.setFlag6(ss);
/*     */     } else {
/*  77 */       for (int i = 0; i < list.size(); i++) {
/*  78 */         if (((Ac20DTO)list.get(i)).getAae140().equals("10") && (((Ac20DTO)list.get(i)).getAac031().equals("1") || ((Ac20DTO)list.get(i)).getAac031().equals("2"))) {
/*  79 */           s = 1;
/*  80 */         } else if (((Ac20DTO)list.get(i)).getAae140().equals("10") && ((Ac20DTO)list.get(i)).getAac008().equals("1")) {
/*  81 */           s = 2;
/*     */         } 
/*  83 */         if (((Ac20DTO)list.get(i)).getAae140().equals("20") && (((Ac20DTO)list.get(i)).getAac031().equals("1") || ((Ac20DTO)list.get(i)).getAac031().equals("2"))) {
/*  84 */           ss = 1;
/*  85 */         } else if (((Ac20DTO)list.get(i)).getAae140().equals("20") && ((Ac20DTO)list.get(i)).getAac008().equals("1")) {
/*  86 */           ss = 2;
/*     */         } 
/*     */       } 
/*  89 */       dto.setFlag5(s);
/*  90 */       dto.setFlag6(ss);
/*     */     } 
/*  92 */     String flag3 = "0";
/*  93 */     String flag4 = "0";
/*  94 */     List<Ac25> list1 = upbs.checkInsuPay(aac001);
/*  95 */     if (list1 != null && !list1.isEmpty()) {
/*  96 */       for (int j = 0; j < list1.size(); j++) {
/*  97 */         if (((Ac25)list1.get(j)).getAae140().equals("10")) {
/*  98 */           flag3 = "1";
/*     */         }
/* 100 */         if (((Ac25)list1.get(j)).getAae140().equals("20")) {
/* 101 */           flag4 = "1";
/*     */         }
/*     */       } 
/* 104 */       dto.setFlag3(flag3);
/* 105 */       dto.setFlag4(flag4);
/*     */     } 
/*     */ 
/*     */     
/* 109 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkPersonInsuredInStraightpipeunits(Long aac001) throws AppException {
/* 118 */     return (new InsuresynthesizeTownsBS()).checkPersonInsuredInStraightpipeunits(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ab02DTO> checkaaz001(Long aaz001) throws AppException {
/* 128 */     InsuresynthesizeTownsBS insuresynthesizeTownsBS = new InsuresynthesizeTownsBS();
/* 129 */     insuresynthesizeTownsBS.judgeStraightpipeunits(aaz001);
/*     */     
/* 131 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 132 */     return bs.insurecheck(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int checkAc39Ad10(Long aac001) throws AppException {
/* 142 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 143 */     List<Ad10> ad10Lst = bs.checkAc39Ad10(aac001);
/* 144 */     if (ad10Lst != null && !ad10Lst.isEmpty()) {
/* 145 */       if (((Ad10)ad10Lst.get(0)).getEad136().equalsIgnoreCase("0")) {
/* 146 */         return 1;
/*     */       }
/* 148 */       return 2;
/*     */     } 
/*     */     
/* 151 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchInsureAndTerminateDTO> checkPersonInsureInfo(String ac01Data, Long aaz001) throws AppException {
/* 162 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/* 163 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/* 164 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 165 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 166 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/* 167 */     JSONArray ac01List = JSONArray.fromObject(ac01Data);
/* 168 */     Long sno = Long.valueOf(HBUtil.getSequence("SQ_SNO"));
/* 169 */     for (int i = 0; i < ac01List.size(); i++) {
/* 170 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 171 */       boolean checked = jObj.getBoolean("check");
/* 172 */       if (checked) {
/* 173 */         Long aac001 = null;
/* 174 */         BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/* 175 */         if (jObj.containsKey("aac003"))
/* 176 */         { dto.setAac003(jObj.getString("aac003"));
/*     */ 
/*     */ 
/*     */           
/* 180 */           if (jObj.containsKey("aae135"))
/* 181 */           { dto.setAae135(jObj.getString("aae135"));
/*     */ 
/*     */ 
/*     */             
/* 185 */             if (jObj.containsKey("aae035"))
/* 186 */             { dto.setAae035(Long.valueOf(jObj.getLong("aae035")));
/*     */ 
/*     */ 
/*     */               
/* 190 */               dto.setCheck(Boolean.valueOf(true));
/* 191 */               StringBuffer error = new StringBuffer();
/* 192 */               String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 193 */               if (aae135.equalsIgnoreCase("Error"))
/* 194 */               { error.append("韬唤璇佹牸寮忎笉瀵?");
/* 195 */                 dto.setCheck(Boolean.valueOf(false));
/* 196 */                 dto.setError(error.toString());
/* 197 */                 batchList.add(dto); }
/*     */               else
/*     */               
/* 200 */               { dto.setAae135(aae135);
/*     */ 
/*     */                 
/* 203 */                 List<Ac01> ac01Lst = personPublicBS.findcheckPersonInfoByIdCard(aae135);
/* 204 */                 if (ac01Lst != null && !ac01Lst.isEmpty() && ac01Lst.size() > 1)
/* 205 */                 { dto.setCheck(Boolean.valueOf(false));
/* 206 */                   dto.setError("浜哄憳鍩烘湰淇℃伅鐧昏瀛樺湪澶氭潯!");
/* 207 */                   batchList.add(dto); }
/*     */                 
/*     */                 else
/*     */                 
/* 211 */                 { String sex = String.valueOf(idCardManageBS.getSexFromIdCard(dto.getAae135()));
/* 212 */                   PersonPublicDTO personPubDto = personPublicBS.findPersonInfoByIdCard(dto.getAae135());
/* 213 */                   if (personPubDto == null)
/* 214 */                   { error.append("鏁版嵁搴撲腑鏃犳浜猴紒");
/* 215 */                     dto.setCheck(Boolean.valueOf(false));
/* 216 */                     dto.setError(error.toString());
/* 217 */                     batchList.add(dto); }
/*     */                   else
/*     */                   
/* 220 */                   { aac001 = personPubDto.getAac001();
/* 221 */                     dto.setAac001(aac001);
/* 222 */                     String flag1 = "0";
/* 223 */                     String flag2 = "0";
/* 224 */                     List<Ac20DTO> list = bs.checkPerson(aac001);
/* 225 */                     if (list == null || list.isEmpty()) {
/* 226 */                       dto.setFlag1(flag1);
/* 227 */                       dto.setFlag2(flag2);
/*     */                     } else {
/* 229 */                       for (int k = 0; k < list.size(); k++) {
/* 230 */                         if (((Ac20DTO)list.get(k)).getAae140().equals("10") && (((Ac20DTO)list.get(k)).getAac031().equals("1") || ((Ac20DTO)list.get(k)).getAac031().equals("2"))) {
/* 231 */                           flag1 = "1";
/* 232 */                         } else if (((Ac20DTO)list.get(k)).getAae140().equals("10") && ((Ac20DTO)list.get(k)).getAac008().equals("1")) {
/* 233 */                           flag1 = "2";
/*     */                         } 
/* 235 */                         if (((Ac20DTO)list.get(k)).getAae140().equals("20") && (((Ac20DTO)list.get(k)).getAac031().equals("1") || ((Ac20DTO)list.get(k)).getAac031().equals("2"))) {
/* 236 */                           flag2 = "1";
/* 237 */                         } else if (((Ac20DTO)list.get(k)).getAae140().equals("20") && ((Ac20DTO)list.get(k)).getAac008().equals("1")) {
/* 238 */                           flag2 = "2";
/*     */                         } 
/*     */                       } 
/* 241 */                       dto.setFlag1(flag1);
/* 242 */                       dto.setFlag2(flag2);
/*     */                     } 
/*     */                     
/* 245 */                     String flag3 = "0";
/* 246 */                     String flag4 = "0";
/* 247 */                     List<Ac25> list1 = upbs.checkInsuPay(aac001);
/* 248 */                     if (list1 != null && !list1.isEmpty()) {
/* 249 */                       for (int j = 0; j < list1.size(); j++) {
/* 250 */                         if (((Ac25)list1.get(j)).getAae140().equals("10")) {
/* 251 */                           flag3 = "1";
/*     */                         }
/* 253 */                         if (((Ac25)list1.get(j)).getAae140().equals("20")) {
/* 254 */                           flag4 = "1";
/*     */                         }
/*     */                       } 
/*     */                     }
/* 258 */                     dto.setFlag3(flag3);
/*     */ 
/*     */                     
/* 261 */                     boolean boo = (new InsuresynthesizeTownsBS()).checkPersonInsuredInStraightpipeunits2(dto.getAae135().trim());
/* 262 */                     if (boo)
/* 263 */                     { dto.setCheck(Boolean.valueOf(false));
/* 264 */                       dto.setError("浜哄憳宸茬粡鏄洿绠″湪淇濅汉鍛樹簡!");
/* 265 */                       batchList.add(dto); }
/*     */                     
/*     */                     else
/*     */                     
/* 269 */                     { String str = (new InsuresynthesizeTownsBS()).checkAac003AndAae135(dto.getAac003(), dto.getAae135());
/* 270 */                       if ("1".equals(str))
/* 271 */                       { dto.setCheck(Boolean.valueOf(false));
/* 272 */                         dto.setError("浜哄憳鐨勫鍚嶅拰韬唤璇佹棤娉曞搴?");
/* 273 */                         batchList.add(dto);
/*     */                          }
/*     */                       
/*     */                       else
/*     */                       
/* 278 */                       { if (!upbs.checkyl(aac001)) {
/* 279 */                           error.append("鍏昏€侀€€鑱岀姸鎬侊紒");
/*     */                         }
/*     */ 
/*     */                         
/* 283 */                         if (!upbs.checkInsure(aac001)) {
/* 284 */                           error.append("鍖讳繚鍦?97233澶变笟鍖讳繚鍗曚綅鍙備繚缂磋垂锛?);
/* 285 */                           dto.setCheck(Boolean.valueOf(false));
/*     */                         } 
/*     */ 
/*     */ 
/*     */                         
/* 290 */                         List<Ad10> ad10Lst = bs.checkAc39Ad10(aac001);
/* 291 */                         if (ad10Lst != null && !ad10Lst.isEmpty()) {
/* 292 */                           if (((Ad10)ad10Lst.get(0)).getEad136().equalsIgnoreCase("0")) {
/* 293 */                             error.append("璇ヤ汉鍛樺尰淇濈Щ浜よ垂鐢ㄦ湭鍒拌处!");
/* 294 */                             dto.setCheck(Boolean.valueOf(false));
/*     */                           } 
/*     */                         } else {
/* 297 */                           error.append("璇ヤ汉鍛樺尰淇濈Щ浜よ垂鐢ㄦ湭娴嬬畻!");
/* 298 */                           dto.setCheck(Boolean.valueOf(false));
/*     */                         } 
/*     */                         
/* 301 */                         boolean flag20 = bs.queryac20_check(aac001, Long.valueOf(47578L), "20");
/* 302 */                         if (!flag20) {
/* 303 */                           error.append("璇ヤ汉鍛樼洰鍓嶅湪200221鍗曚綅鍙備繚锛岃涓氬姟鍒ゆ柇鏄惁缁х画锛?);
/* 304 */                           dto.setCheck(Boolean.valueOf(false));
/*     */                         } 
/*     */ 
/*     */ 
/*     */                         
/* 309 */                         dto.setError(error.toString());
/* 310 */                         dto.setCheckid(i);
/* 311 */                         dto.setSno(sno);
/* 312 */                         dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 313 */                         batchList.add(dto); }  }  }  }  }  } else { break; }  } else { break; }  } else { break; }
/*     */       
/*     */       } 
/* 316 */     }  return batchList;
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
/* 328 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 329 */     return bs.checkPersonUnits(aaz001);
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveInsurePay(InsurePayDTO dto) throws AppException {
/* 334 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 335 */     logDto.setAaa121(dto.getAaa121());
/* 336 */     Long aaz002 = null;
/*     */     try {
/* 338 */       aaz002 = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 339 */     } catch (Exception e) {
/* 340 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 342 */     dto.setAaz002(aaz002);
/* 343 */     InsurePayEventBS bs = new InsurePayEventBS();
/* 344 */     bs.save(dto);
/* 345 */     AuditManager.addAudit(aaz002);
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
/* 361 */     PersonnelCollectBS pcbs = new PersonnelCollectBS();
/* 362 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 363 */     ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 364 */     SysCal syscal = new SysCal();
/* 365 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 366 */     HBSession session = HBUtil.getHBSession();
/* 367 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 368 */     InsurePayEventBS eventbs = new InsurePayEventBS();
/* 369 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 370 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 371 */     query.setLong("aaz002", aaz002.longValue());
/* 372 */     List<Aa50> listAa50 = query.list();
/* 373 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 374 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 375 */     if (listAa50.size() <= 0) {
/* 376 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 378 */     for (int i = 0; i < listAa50.size(); i++) {
/* 379 */       Aa50 aa50 = listAa50.get(i);
/* 380 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 381 */         eventbs.load(aa50.getAaz308());
/*     */       }
/*     */     } 
/* 384 */     eventbs.audit(aaz002);
/*     */     
/* 386 */     session.flush();
/*     */ 
/*     */ 
/*     */     
/* 390 */     Long aae030 = Long.valueOf(0L); int j;
/* 391 */     for (j = 0; j < listAa50.size(); j++) {
/* 392 */       Aa50 aa50 = listAa50.get(j);
/* 393 */       if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 394 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 395 */         Ac20DTO ac20 = new Ac20DTO();
/* 396 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 397 */         ac20.setEaz132("1");
/* 398 */         ac20.setAac031("1");
/* 399 */         ac20.setAae031(ac22.getAae030());
/* 400 */         aae030 = ac22.getAae030();
/* 401 */         list_ac20.add(ac20);
/* 402 */         eventbs.audit((Ac20)ac20);
/* 403 */       } else if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 404 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 405 */         Ac02DTO ac02 = new Ac02DTO();
/* 406 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 407 */         ac02.setEaz132("1");
/* 408 */         ac02.setAac008("1");
/* 409 */         ac02.setAae031(ac21.getAae030());
/* 410 */         list_ac02.add(ac02);
/*     */       } 
/*     */     } 
/* 413 */     session.flush();
/*     */ 
/*     */ 
/*     */     
/* 417 */     if (list_ac02 != null && !list_ac02.isEmpty()) {
/* 418 */       bs.insuredRelationMaintain(list_ac02, null, (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     }
/* 420 */     session.flush();
/*     */     
/* 422 */     for (j = 0; j < listAa50.size(); j++) {
/* 423 */       Aa50 aa50 = listAa50.get(j);
/* 424 */       if ("AC30".equalsIgnoreCase(aa50.getAaz309())) {
/* 425 */         sxbs.load(aa50.getAaz308());
/* 426 */         sxbs.audit2();
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 431 */     int flag2 = 0;
/* 432 */     List<Long> list1 = new ArrayList<Long>();
/* 433 */     for (int k = 0; k < list_ac20.size(); k++) {
/* 434 */       Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/*     */       
/* 436 */       Long tueixTime = sxAlter.getAic162(aac001);
/* 437 */       aae030 = ((Ac20DTO)list_ac20.get(k)).getAae030();
/* 438 */       if (tueixTime.longValue() != 0L) {
/* 439 */         int tueixTImes = Integer.valueOf(tueixTime.toString().substring(0, 6)).intValue();
/* 440 */         Long newtime = Long.valueOf(DateUtil.addMonths(Integer.parseInt(aae030.toString()), -3));
/* 441 */         if (newtime.longValue() > tueixTImes) {
/* 442 */           flag2 = 1;
/*     */         }
/*     */       } 
/*     */       
/* 446 */       Long aaz001 = ((Ac20DTO)list_ac20.get(k)).getAaz001();
/* 447 */       int s = 0;
/* 448 */       String eac070 = eventbs.getEac070(aac001, "20");
/* 449 */       if (list1 == null || list1.isEmpty()) {
/*     */         String akc021;
/* 451 */         List<CheckAae140DTO> list = pcbs.getdDiscontinueThreeMonths(aac001, "20");
/* 452 */         if ((list != null && !list.isEmpty()) || aaz001.longValue() == 19908L || aaz001.longValue() == 20505L || aaz001.longValue() == 50582L) {
/*     */ 
/*     */           
/* 455 */           Ac23 ac23 = new Ac23();
/* 456 */           eventDto.setAaz002(aaz002);
/* 457 */           eventDto.setAaz309("AC23");
/* 458 */           Long aaz308 = null;
/*     */           try {
/* 460 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 461 */           } catch (Exception e) {
/* 462 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 464 */           ac23.setAaz308(aaz308);
/* 465 */           ac23.setAaz002(aaz002);
/* 466 */           ac23.setAac001(aac001);
/* 467 */           ac23.setAae030(syscal.getOpym());
/* 468 */           if (list != null && !list.isEmpty()) {
/* 469 */             ac23.setEac159(Long.valueOf(list.size()));
/*     */           } else {
/* 471 */             ac23.setEac159(Long.valueOf(0L));
/*     */           } 
/*     */           
/* 474 */           ac23.setEad164("0");
/* 475 */           session.save(ac23);
/*     */         } 
/*     */ 
/*     */         
/* 479 */         PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 480 */         if (String.valueOf(aae030).length() == 6)
/* 481 */           aae030 = Long.valueOf(String.valueOf(String.valueOf(aae030)) + "01"); 
/* 482 */         Date aae035 = DateUtil.compactStringToDate(String.valueOf(aae030));
/*     */         
/*     */         try {
/* 485 */           akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 486 */         } catch (Exception e) {
/* 487 */           throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊" + aac001, e);
/*     */         } 
/* 489 */         sxbs.audit3(aac001, akc021);
/* 490 */         list1.add(aac001);
/*     */       } else {
/* 492 */         for (int m = 0; m < list1.size(); m++) {
/* 493 */           if (((Long)list1.get(m)).equals(aac001)) {
/* 494 */             s = 1;
/*     */             break;
/*     */           } 
/*     */         } 
/* 498 */         if (s == 0) {
/*     */           String akc021;
/* 500 */           List<CheckAae140DTO> list = pcbs.getdDiscontinueThreeMonths(aac001, "20");
/* 501 */           if ((list != null && !list.isEmpty()) || aaz001.longValue() == 19908L || aaz001.longValue() == 20505L || aaz001.longValue() == 50582L) {
/*     */             
/* 503 */             Ac23 ac23 = new Ac23();
/* 504 */             eventDto.setAaz002(aaz002);
/* 505 */             eventDto.setAaz309("AC23");
/* 506 */             Long aaz308 = null;
/*     */             try {
/* 508 */               aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 509 */             } catch (Exception e) {
/* 510 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", akc021);
/*     */             } 
/* 512 */             ac23.setAaz308(aaz308);
/* 513 */             ac23.setAaz002(aaz002);
/* 514 */             ac23.setAac001(aac001);
/* 515 */             if (list != null && !list.isEmpty()) {
/* 516 */               ac23.setEac159(Long.valueOf(list.size()));
/*     */             } else {
/* 518 */               ac23.setEac159(Long.valueOf(0L));
/*     */             } 
/* 520 */             ac23.setEad164("0");
/* 521 */             ac23.setAae030(syscal.getOpym());
/* 522 */             session.save(ac23);
/*     */           } 
/*     */ 
/*     */           
/* 526 */           PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 527 */           if (String.valueOf(aae030).length() == 6)
/* 528 */             aae030 = Long.valueOf(String.valueOf(String.valueOf(aae030)) + "01"); 
/* 529 */           Date aae035 = DateUtil.compactStringToDate(String.valueOf(aae030));
/*     */           
/*     */           try {
/* 532 */             akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 533 */           } catch (Exception e) {
/* 534 */             throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊:" + aac001, e);
/*     */           } 
/* 536 */           sxbs.audit3(aac001, akc021);
/* 537 */           list1.add(aac001);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 542 */     session.flush();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 571 */       CallableStatement proc = session.connection().prepareCall(
/* 572 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 573 */       proc.setLong(1, aaz002.longValue());
/* 574 */       proc.setLong(2, Long.valueOf(aae030.toString().substring(0, 6)).longValue());
/* 575 */       proc.setString(3, "0");
/* 576 */       proc.setString(4, aae011);
/* 577 */       proc.registerOutParameter(5, 4);
/* 578 */       proc.registerOutParameter(6, 12);
/* 579 */       proc.execute();
/* 580 */       int return_ret = proc.getInt(5);
/* 581 */       String return_msg = proc.getString(6);
/* 582 */       proc.close();
/* 583 */       if (return_ret == -1) {
/* 584 */         throw new AppException(return_msg);
/*     */       }
/* 586 */     } catch (Exception e) {
/* 587 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */     
/* 590 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 591 */     Operationaudit audit = (Operationaudit)session.createQuery("from Operationaudit o where o.seno=:seno").setLong("seno", aaz002.longValue()).uniqueResult();
/* 592 */     audit.setAuopseno(Long.valueOf(OpLogManager.getOpseno()));
/* 593 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insuresynthesizetowns\InsuresynthesizeTownsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
