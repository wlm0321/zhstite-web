/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.medicaremovedelay;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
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
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.MedicaRemoveDelayBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.MedicaRemoveDelayDTO;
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
/*     */ import com.insigma.siis.local.common.BatchOplog;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesize.Ab02DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*     */ public class MedicaRemoveDelayVS
/*     */   extends VSSupport
/*     */ {
/*     */   public int checkAc39Ad10(Long aac001) throws AppException {
/*  65 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  66 */     List<Ad10> ad10Lst = bs.checkAc39Ad10(aac001);
/*  67 */     if (ad10Lst != null && !ad10Lst.isEmpty()) {
/*  68 */       if (((Ad10)ad10Lst.get(0)).getEad136().equalsIgnoreCase("0")) {
/*  69 */         return 1;
/*     */       }
/*  71 */       return 2;
/*     */     } 
/*     */     
/*  74 */     return 0;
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
/*     */   public void checkPerson(Long aac001) throws AppException {
/*  87 */     UnitsPublicBS upbs = new UnitsPublicBS();
/*  88 */     String flag4 = "0";
/*  89 */     List<Ac25> list1 = upbs.checkInsuPay(aac001);
/*  90 */     if (list1 != null && !list1.isEmpty()) {
/*  91 */       for (int j = 0; j < list1.size(); j++) {
/*  92 */         if (((Ac25)list1.get(j)).getAae140().equals("20")) {
/*  93 */           flag4 = "1";
/*     */         }
/*     */       } 
/*  96 */       if (flag4.equalsIgnoreCase("1")) {
/*  97 */         throw new AppException("鍖讳繚宸茬粡绉讳氦涓嶉渶瑕佸啀鍋氱Щ浜よ鏍稿疄");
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
/*     */   public List<Ab02DTO> checkaaz001(Long aaz001) throws AppException {
/* 109 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 110 */     return bs.insurecheck(aaz001);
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
/* 121 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/* 122 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/* 123 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 124 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 125 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/* 126 */     JSONArray ac01List = JSONArray.fromObject(ac01Data);
/* 127 */     Long sno = Long.valueOf(HBUtil.getSequence("SQ_SNO"));
/* 128 */     for (int i = 0; i < ac01List.size(); i++) {
/* 129 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 130 */       boolean checked = jObj.getBoolean("check");
/* 131 */       if (checked) {
/* 132 */         Long aac001 = null;
/* 133 */         BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/* 134 */         if (jObj.containsKey("aac003"))
/* 135 */         { dto.setAac003(jObj.getString("aac003"));
/*     */ 
/*     */ 
/*     */           
/* 139 */           if (jObj.containsKey("aae135"))
/* 140 */           { dto.setAae135(jObj.getString("aae135"));
/*     */ 
/*     */ 
/*     */             
/* 144 */             dto.setCheck(Boolean.valueOf(true));
/* 145 */             StringBuffer error = new StringBuffer();
/* 146 */             String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 147 */             if (aae135.equalsIgnoreCase("Error"))
/* 148 */             { error.append("韬唤璇佹牸寮忎笉瀵?");
/* 149 */               dto.setCheck(Boolean.valueOf(false));
/* 150 */               dto.setError(error.toString());
/* 151 */               batchList.add(dto); }
/*     */             else
/*     */             
/* 154 */             { dto.setAae135(aae135);
/*     */ 
/*     */               
/* 157 */               List<Ac01> ac01Lst = personPublicBS.findcheckPersonInfoByIdCard(aae135);
/* 158 */               if (ac01Lst != null && !ac01Lst.isEmpty() && ac01Lst.size() > 1)
/* 159 */               { dto.setCheck(Boolean.valueOf(false));
/* 160 */                 dto.setError("浜哄憳鍩烘湰淇℃伅鐧昏瀛樺湪澶氭潯!");
/* 161 */                 batchList.add(dto); }
/*     */               
/*     */               else
/*     */               
/* 165 */               { PersonPublicDTO personPubDto = personPublicBS.findPersonInfoByIdCard(dto.getAae135());
/* 166 */                 if (personPubDto == null)
/* 167 */                 { error.append("鏁版嵁搴撲腑鏃犳浜猴紒");
/* 168 */                   dto.setCheck(Boolean.valueOf(false));
/* 169 */                   dto.setError(error.toString());
/* 170 */                   batchList.add(dto); }
/*     */                 else
/*     */                 
/* 173 */                 { aac001 = personPubDto.getAac001();
/* 174 */                   dto.setAac001(aac001);
/*     */                   
/* 176 */                   String flag4 = "0";
/* 177 */                   List<Ac25> list1 = upbs.checkInsuPay(aac001);
/* 178 */                   if (list1 != null && !list1.isEmpty()) {
/* 179 */                     for (int j = 0; j < list1.size(); j++) {
/* 180 */                       if (((Ac25)list1.get(j)).getAae140().equals("20")) {
/* 181 */                         flag4 = "1";
/*     */                       }
/*     */                     } 
/*     */                   }
/* 185 */                   if (flag4.equalsIgnoreCase("1"))
/* 186 */                   { error.append("鍖讳繚宸茬粡绉讳氦涓嶉渶瑕佸啀鍋氱Щ浜よ鏍稿疄锛?);
/* 187 */                     dto.setCheck(Boolean.valueOf(false));
/* 188 */                     dto.setError(error.toString());
/* 189 */                     batchList.add(dto);
/*     */ 
/*     */ 
/*     */                     
/*     */                      }
/*     */                   
/* 195 */                   else if (!upbs.checkyl(aac001))
/* 196 */                   { error.append("鍏昏€侀€€鑱岀姸鎬侊紒");
/* 197 */                     dto.setCheck(Boolean.valueOf(false));
/* 198 */                     dto.setError(error.toString());
/* 199 */                     dto.setAac001(aac001);
/* 200 */                     batchList.add(dto);
/*     */ 
/*     */                     
/*     */                      }
/*     */                   
/* 205 */                   else if (!upbs.checkInsure(aac001))
/* 206 */                   { error.append("鍖讳繚鍦?97233澶变笟鍖讳繚鍗曚綅鍙備繚缂磋垂锛?);
/* 207 */                     dto.setCheck(Boolean.valueOf(false));
/* 208 */                     dto.setError(error.toString());
/* 209 */                     dto.setAac001(aac001);
/* 210 */                     batchList.add(dto);
/*     */                      }
/*     */                   
/*     */                   else
/*     */                   
/*     */                   { 
/* 216 */                     List<Ad10> ad10Lst = bs.checkAc39Ad10(aac001);
/* 217 */                     if (ad10Lst != null && !ad10Lst.isEmpty()) {
/* 218 */                       if (((Ad10)ad10Lst.get(0)).getEad136().equalsIgnoreCase("0")) {
/* 219 */                         error.append("璇ヤ汉鍛樺尰淇濈Щ浜よ垂鐢ㄦ湭鍒拌处锛岃涓氬姟鍒ゆ柇鏄惁缁х画锛?);
/* 220 */                         dto.setCheck(Boolean.valueOf(false));
/*     */                       } 
/*     */                     } else {
/* 223 */                       error.append("璇ヤ汉鍛樺尰淇濈Щ浜よ垂鐢ㄦ湭娴嬬畻锛岃涓氬姟鍒ゆ柇鏄惁缁х画锛?);
/* 224 */                       dto.setCheck(Boolean.valueOf(false));
/*     */                     } 
/*     */                     
/* 227 */                     boolean flag20 = bs.queryac20_check(aac001, Long.valueOf(47578L), "20");
/* 228 */                     if (!flag20) {
/* 229 */                       error.append("璇ヤ汉鍛樼洰鍓嶅湪200221鍗曚綅鍙備繚锛岃涓氬姟鍒ゆ柇鏄惁缁х画锛?);
/* 230 */                       dto.setCheck(Boolean.valueOf(false));
/*     */                     } 
/*     */ 
/*     */ 
/*     */                     
/* 235 */                     dto.setError(error.toString());
/* 236 */                     dto.setCheckid(i);
/* 237 */                     dto.setSno(sno);
/* 238 */                     dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 239 */                     batchList.add(dto); }  }  }  }  } else { break; }  } else { break; }
/*     */       
/*     */       } 
/* 242 */     }  return batchList;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save(MedicaRemoveDelayDTO dto) throws AppException {
/* 247 */     MedicaRemoveDelayBS bs = new MedicaRemoveDelayBS();
/* 248 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 249 */     String error_aac003 = "";
/* 250 */     String error_aae135 = "";
/* 251 */     HBSession session = HBUtil.getHBSession();
/* 252 */     BatchOplog blog = new BatchOplog();
/*     */     
/* 254 */     List<BatchInsureAndTerminateDTO> list = dto.getAc01Data();
/* 255 */     if (list == null || list.isEmpty()) {
/* 256 */       list = new ArrayList<BatchInsureAndTerminateDTO>();
/* 257 */       BatchInsureAndTerminateDTO ac01dto1 = new BatchInsureAndTerminateDTO();
/* 258 */       ac01dto1.setAac001(dto.getAac001());
/* 259 */       ac01dto1.setAac003(dto.getAac003());
/* 260 */       ac01dto1.setAae135(dto.getAae135());
/* 261 */       list.add(ac01dto1);
/*     */     } 
/* 263 */     for (int i = 0; i < list.size(); i++) {
/* 264 */       BatchInsureAndTerminateDTO ac01dto = list.get(i);
/*     */       try {
/* 266 */         blog.begin();
/* 267 */         error_aac003 = ac01dto.getAac003();
/* 268 */         error_aae135 = ac01dto.getAae135();
/* 269 */         logDto.setAaa121(dto.getAaa121());
/* 270 */         Long aaz002 = null;
/*     */         try {
/* 272 */           aaz002 = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 273 */         } catch (Exception e) {
/* 274 */           throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */         } 
/* 276 */         dto.setAaz002(aaz002);
/* 277 */         bs.save(ac01dto, dto, blog);
/* 278 */         AuditManager.addAudit(aaz002);
/* 279 */         blog.end();
/* 280 */         session.flush();
/* 281 */       } catch (Exception e) {
/* 282 */         throw new AppException("韬唤璇侊細" + error_aae135 + ",濮撳悕锛? + 
/* 283 */             error_aac003 + ",閿欒淇℃伅锛? + e.toString());
/*     */       } 
/*     */     } 
/* 286 */     return null;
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
/*     */     String akc021;
/* 302 */     PersonnelCollectBS pcbs = new PersonnelCollectBS();
/* 303 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 304 */     ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 305 */     SysCal syscal = new SysCal();
/* 306 */     Long aac001 = Long.valueOf(0L);
/* 307 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 308 */     HBSession session = HBUtil.getHBSession();
/* 309 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 310 */     InsurePayEventBS eventbs = new InsurePayEventBS();
/* 311 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 312 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 313 */     query.setLong("aaz002", aaz002.longValue());
/* 314 */     List<Aa50> listAa50 = query.list();
/* 315 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 316 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 317 */     if (listAa50.size() <= 0) {
/* 318 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 320 */     for (int i = 0; i < listAa50.size(); i++) {
/* 321 */       Aa50 aa50 = listAa50.get(i);
/* 322 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 323 */         eventbs.load(aa50.getAaz308());
/*     */       }
/*     */     } 
/* 326 */     eventbs.audit(aaz002);
/*     */     
/* 328 */     session.flush();
/*     */     
/* 330 */     Long aae030 = Long.valueOf(0L);
/* 331 */     for (int j = 0; j < listAa50.size(); j++) {
/* 332 */       Aa50 aa50 = listAa50.get(j);
/* 333 */       if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 334 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 335 */         Ac20DTO ac20 = new Ac20DTO();
/* 336 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 337 */         ac20.setEaz132("1");
/* 338 */         ac20.setAac031("1");
/* 339 */         ac20.setAae031(ac22.getAae030());
/* 340 */         aae030 = ac22.getAae030();
/* 341 */         list_ac20.add(ac20);
/* 342 */         eventbs.audit((Ac20)ac20);
/* 343 */         aac001 = ac20.getAac001();
/* 344 */       } else if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 345 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 346 */         Ac02DTO ac02 = new Ac02DTO();
/* 347 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 348 */         ac02.setEaz132("1");
/* 349 */         ac02.setAac008("1");
/* 350 */         ac02.setAae031(ac21.getAae030());
/* 351 */         list_ac02.add(ac02);
/*     */       } 
/*     */     } 
/* 354 */     session.flush();
/*     */ 
/*     */ 
/*     */     
/* 358 */     if (list_ac02 != null && !list_ac02.isEmpty()) {
/* 359 */       bs.insuredRelationMaintain(list_ac02, null, (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     }
/* 361 */     session.flush();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 370 */     KeyAndValueDTO<Long, Long> kvdto = new KeyAndValueDTO();
/* 371 */     kvdto.setKey(Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L));
/* 372 */     kvdto.setValue(Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L));
/* 373 */     kvdto.setKey(Long.valueOf(DateUtil.addMonths(Integer.valueOf(((Long)kvdto.getKey()).toString()).intValue(), 0)));
/* 374 */     kvdto.setValue(Long.valueOf(DateUtil.addMonths(Integer.valueOf(((Long)kvdto.getValue()).toString()).intValue(), 0)));
/*     */ 
/*     */ 
/*     */     
/* 378 */     String eac070 = eventbs.getEac070(aac001, "20");
/* 379 */     PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 380 */     Long aae079 = Long.valueOf(String.valueOf(String.valueOf(kvdto.getValue())) + "01");
/* 381 */     Date aae035 = DateUtil.compactStringToDate(String.valueOf(aae079));
/*     */     
/*     */     try {
/* 384 */       akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 385 */     } catch (Exception e) {
/* 386 */       throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */     } 
/* 388 */     sxbs.audit3(aac001, akc021);
/* 389 */     session.flush();
/*     */ 
/*     */     
/* 392 */     Ac23 ac23 = new Ac23();
/* 393 */     eventDto.setAaz002(aaz002);
/* 394 */     eventDto.setAaz309("AC23");
/* 395 */     Long aaz308 = null;
/*     */     try {
/* 397 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 398 */     } catch (Exception e) {
/* 399 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 401 */     ac23.setAaz308(aaz308);
/* 402 */     ac23.setAaz002(aaz002);
/* 403 */     ac23.setAac001(aac001);
/* 404 */     ac23.setEac159(Long.valueOf(0L));
/* 405 */     ac23.setAae030(Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L));
/* 406 */     ac23.setEad164("0");
/* 407 */     ac23.setEac171("1");
/* 408 */     session.save(ac23);
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 413 */       CallableStatement proc = session.connection().prepareCall(
/* 414 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 415 */       proc.setLong(1, aaz002.longValue());
/* 416 */       proc.setLong(2, Long.valueOf(((Long)kvdto.getKey()).toString().substring(0, 6)).longValue());
/* 417 */       proc.setString(3, "0");
/* 418 */       proc.setString(4, aae011);
/* 419 */       proc.registerOutParameter(5, 4);
/* 420 */       proc.registerOutParameter(6, 12);
/* 421 */       proc.execute();
/* 422 */       int return_ret = proc.getInt(5);
/* 423 */       String return_msg = proc.getString(6);
/* 424 */       proc.close();
/* 425 */       if (return_ret == -1) {
/* 426 */         throw new AppException(return_msg);
/*     */       }
/* 428 */     } catch (Exception e) {
/* 429 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 435 */       CallableStatement proc = session.connection().prepareCall(
/* 436 */           "{call Personcalculate.p_PersonAc57(?,?,?)}");
/* 437 */       proc.setLong(1, aac001.longValue());
/* 438 */       proc.registerOutParameter(2, 4);
/* 439 */       proc.registerOutParameter(3, 12);
/* 440 */       proc.execute();
/* 441 */       int return_ret = proc.getInt(2);
/* 442 */       String return_msg = proc.getString(3);
/* 443 */       proc.close();
/* 444 */       if (return_ret == -1) {
/* 445 */         throw new AppException(return_msg);
/*     */       }
/* 447 */     } catch (Exception e) {
/* 448 */       throw new AppException("璋冪敤鐩寸鐩存帴鍒掑叆璐︽埛瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */ 
/*     */     
/* 452 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 453 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\medicaremovedelay\MedicaRemoveDelayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
