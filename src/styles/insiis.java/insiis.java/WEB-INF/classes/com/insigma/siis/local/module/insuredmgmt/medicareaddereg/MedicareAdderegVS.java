/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.medicareaddereg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AC01DTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonBatchInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsureBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.common.BatchOplog;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.medicareaddereg.MedicareAdderegEvenBS;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedicareAdderegVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Ab01 checkaaz001(Long aaz001) throws AppException {
/*  64 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  65 */     return bs.checkaaz001(aaz001);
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
/*     */   public List<KeyAndValueDTO<String, String>> findEac066(String aac012) throws AppException {
/*  77 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  78 */     List<KeyAndValueDTO<String, String>> insureList = bs.getEac066(aac012);
/*  79 */     return insureList;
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
/*     */   public List<UnitsInsureDTO> getUnitsInfo(Long aaz001, String eac066) throws AppException {
/*  96 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  97 */     SysCal syscal = new SysCal();
/*  98 */     Long aae035 = syscal.getOpym();
/*  99 */     List<UnitsInsureDTO> unitList = bs.findUnits(aaz001, eac066, aae035);
/* 100 */     return unitList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchInsureAndTerminateDTO> checkPersonBatchInsureInfo(String ac01Data, String aac012, Long aaz001, String ab02Data) throws AppException {
/* 111 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/* 112 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/* 113 */     PersonInsureBS personInsureCheckBS = new PersonInsureBS();
/* 114 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 115 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/* 116 */     JSONArray ac01List = JSONArray.fromObject(ac01Data);
/* 117 */     JSONArray ab02List = JSONArray.fromObject(ab02Data);
/* 118 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 119 */     SysCal syscal = new SysCal();
/* 120 */     Long sno = Long.valueOf(HBUtil.getSequence("SQ_SNO"));
/* 121 */     for (int i = 0; i < ac01List.size(); i++) {
/* 122 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 123 */       boolean checked = jObj.getBoolean("check");
/* 124 */       if (checked) {
/* 125 */         Long aac001 = null;
/* 126 */         BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/* 127 */         StringBuffer error = new StringBuffer();
/* 128 */         if (jObj.containsKey("aac003"))
/* 129 */         { dto.setAac003(jObj.getString("aac003"));
/*     */ 
/*     */ 
/*     */           
/* 133 */           dto.setAae135(jObj.getString("aae135"));
/* 134 */           if (jObj.containsKey("aac013")) {
/* 135 */             dto.setAac013(jObj.getString("aac013"));
/*     */           } else {
/* 137 */             error.append("鐢ㄥ伐褰㈠紡涓嶈兘涓虹┖ ");
/* 138 */             dto.setCheck(Boolean.valueOf(false));
/* 139 */             dto.setError(error.toString());
/* 140 */             batchList.add(dto);
/*     */             i++;
/*     */           } 
/* 143 */           if (jObj.containsKey("alerttime")) {
/* 144 */             dto.setAlerttime(Long.valueOf(jObj.getLong("alerttime")));
/*     */           }
/* 146 */           if (jObj.containsKey("aac009")) {
/* 147 */             dto.setAac009(jObj.getString("aac009"));
/*     */           } else {
/* 149 */             error.append("鎴风睄涓嶈兘涓虹┖ ");
/* 150 */             dto.setCheck(Boolean.valueOf(false));
/* 151 */             dto.setError(error.toString());
/* 152 */             batchList.add(dto);
/*     */             i++;
/*     */           } 
/* 155 */           if (jObj.containsKey("aic020")) {
/* 156 */             dto.setAic020(Double.valueOf(jObj.getString("aic020")));
/*     */           } else {
/* 158 */             dto.setAic020(Double.valueOf(0.0D));
/*     */           } 
/* 160 */           dto.setCheck(Boolean.valueOf(true));
/*     */           
/* 162 */           if (dto.getAlerttime().longValue() > syscal.getOpym().longValue())
/* 163 */           { error.append("澧炲姞鏃堕棿澶т簬涓氬姟鏈?");
/* 164 */             dto.setCheck(Boolean.valueOf(false));
/* 165 */             dto.setError(error.toString());
/* 166 */             batchList.add(dto); }
/*     */           
/*     */           else
/*     */           
/* 170 */           { String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 171 */             if (aae135.equalsIgnoreCase("Error"))
/* 172 */             { error.append("韬唤璇佹牸寮忎笉瀵?");
/* 173 */               dto.setCheck(Boolean.valueOf(false));
/* 174 */               dto.setError(error.toString());
/* 175 */               batchList.add(dto); }
/*     */             else
/*     */             
/* 178 */             { dto.setAae135(aae135);
/*     */ 
/*     */               
/* 181 */               List<Ac01> ac01Lst = personPublicBS.findcheckPersonInfoByIdCard(aae135);
/* 182 */               if (ac01Lst != null && !ac01Lst.isEmpty() && ac01Lst.size() > 1)
/* 183 */               { dto.setCheck(Boolean.valueOf(false));
/* 184 */                 dto.setError("浜哄憳鍩烘湰淇℃伅鐧昏瀛樺湪澶氭潯!");
/* 185 */                 batchList.add(dto);
/*     */                  }
/*     */               
/*     */               else
/*     */               
/* 190 */               { String sex = String.valueOf(idCardManageBS.getSexFromIdCard(dto.getAae135()));
/* 191 */                 String birthday = idCardManageBS.getBirthdayFromIdCard(dto.getAae135());
/* 192 */                 PersonPublicDTO personPubDto = personPublicBS.findPersonInfoByIdCard(dto.getAae135());
/* 193 */                 if (personPubDto == null) {
/* 194 */                   Long sysdate = DateUtil.sysDateToNum();
/* 195 */                   Long age = Long.valueOf(sysdate.longValue() - DateUtil.strDateToNum(birthday).longValue());
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/*     */                 }
/*     */                 else {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 207 */                   aac001 = personPubDto.getAac001();
/* 208 */                   dto.setEac001(personPubDto.getEac001());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 218 */                   if (!payBs.checkInsure(aac001)) {
/* 219 */                     error.append("璇ヤ汉鍛樺凡缁忓湪997233鎴?97333鍗曚綅涓弬鍔犱簡棰嗗彇澶变笟閲戝尰淇?");
/* 220 */                     dto.setCheck(Boolean.valueOf(false));
/*     */                   } 
/*     */ 
/*     */ 
/*     */                   
/* 225 */                   String aab001 = payBs.checkaab001(aac001, "10");
/* 226 */                   if (aab001 != null) {
/* 227 */                     error.append("鍏昏€佸凡缁忓湪" + aab001 + "鍙備繚缂磋垂!");
/* 228 */                     dto.setCheck(Boolean.valueOf(false));
/*     */                   } 
/*     */ 
/*     */                   
/* 232 */                   List<Ac20> ac20Lst = ppbs.findInsureInfothree(aac001);
/* 233 */                   if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 234 */                     error.append("鍖讳繚鍦ㄩ潪鑷皨鑱屼笟鍙備繚缂磋垂锛岃鏍稿疄!");
/* 235 */                     dto.setCheck(Boolean.valueOf(false));
/*     */                   } 
/*     */                 } 
/*     */                 
/* 239 */                 dto.setError(error.toString());
/* 240 */                 dto.setCheckid(i);
/* 241 */                 dto.setSno(sno);
/* 242 */                 dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 243 */                 batchList.add(dto); }  }  }  } else { break; }
/*     */       
/*     */       } 
/* 246 */     }  return batchList;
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
/*     */ 
/*     */   
/*     */   public String save(PersonBatchInsureDTO dto) throws AppException {
/* 268 */     String str1 = "";
/* 269 */     MedicareAdderegEvenBS bs = new MedicareAdderegEvenBS();
/* 270 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 271 */     String error_aac003 = "";
/* 272 */     String error_aae135 = "";
/* 273 */     HBSession session = HBUtil.getHBSession();
/* 274 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 275 */     BatchOplog blog = new BatchOplog();
/* 276 */     Long aaz001 = null;
/*     */     try {
/* 278 */       aaz001 = upbs.getUnitsId(dto.getAab001());
/* 279 */     } catch (Exception exception) {}
/*     */     
/* 281 */     if (aaz001 != null) {
/* 282 */       dto.setAaz001(aaz001);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 287 */     if (dto.getAc01List() != null && !dto.getAc01List().isEmpty()) {
/* 288 */       for (int i = 0; i < dto.getAc01List().size(); i++) {
/* 289 */         AC01DTO ac01dto = dto.getAc01List().get(i); try {
/*     */           long l;
/* 291 */           blog.begin();
/* 292 */           error_aac003 = ac01dto.getAac003();
/* 293 */           error_aae135 = ac01dto.getAae135();
/* 294 */           logDto.setAaa121("A21052");
/* 295 */           Long aaz002 = null;
/*     */           try {
/* 297 */             aaz002 = BusinessLogBS.initializeBusLog("A21052", "1");
/* 298 */           } catch (Exception e) {
/* 299 */             throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */           } 
/* 301 */           dto.setAaz002(aaz002);
/* 302 */           bs.save(ac01dto, dto, blog);
/*     */           
/* 304 */           if (i == 0)
/* 305 */           { l = OpLogManager.getOpseno(); }
/* 306 */           else { str1 = String.valueOf(l) + "," + OpLogManager.getOpseno(); }
/* 307 */            AuditManager.addAudit(aaz002);
/* 308 */           blog.end();
/*     */ 
/*     */         
/*     */         }
/* 312 */         catch (Exception e) {
/* 313 */           throw new AppException("韬唤璇侊細" + error_aae135 + ",濮撳悕锛? + 
/* 314 */               error_aac003 + ",閿欒淇℃伅锛? + e.toString());
/*     */         } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 350 */     System.out.println(str1);
/* 351 */     return str1;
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 369 */     HBSession session = HBUtil.getHBSession();
/* 370 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 371 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 372 */     SysCal syscal = new SysCal();
/* 373 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 374 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 375 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 376 */     query.setLong("aaz002", aaz002.longValue());
/* 377 */     List<Aa50> listAa50 = query.list();
/* 378 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 379 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 380 */     if (listAa50.size() <= 0) {
/* 381 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 383 */     for (int i = 0; i < listAa50.size(); i++) {
/* 384 */       Aa50 aa50 = listAa50.get(i);
/*     */       
/* 386 */       if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 387 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 388 */         Ac02DTO ac02 = new Ac02DTO();
/* 389 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 390 */         ac02.setEaz132("1");
/* 391 */         ac02.setEac070("0");
/* 392 */         ac02.setAac008("1");
/* 393 */         ac02.setAae031(ac21.getAae030());
/* 394 */         list_ac02.add(ac02);
/*     */       }
/* 396 */       else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 397 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 398 */         Ac20DTO ac20 = new Ac20DTO();
/* 399 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 400 */         ac20.setEaz132("1");
/* 401 */         ac20.setAac031("1");
/* 402 */         ac20.setAae031(ac22.getAae030());
/* 403 */         list_ac20.add(ac20);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 408 */     bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 409 */     bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 410 */     session.flush();
/*     */ 
/*     */     
/* 413 */     Long aae003 = Long.valueOf(syscal.getOpym().intValue());
/*     */     try {
/* 415 */       CallableStatement proc = session.connection().prepareCall(
/* 416 */           "{call SBP_FUNDCOLLECT.p_Medicareaccounthandle(?,?,?,?,?,?)}");
/* 417 */       proc.setLong(1, aaz002.longValue());
/* 418 */       proc.setLong(2, aae003.longValue());
/* 419 */       proc.setString(3, "0");
/* 420 */       proc.setString(4, aae011);
/* 421 */       proc.registerOutParameter(5, 4);
/* 422 */       proc.registerOutParameter(6, 12);
/* 423 */       proc.execute();
/* 424 */       int return_ret = proc.getInt(5);
/* 425 */       String return_msg = proc.getString(6);
/* 426 */       proc.close();
/* 427 */       if (return_ret == -1) {
/* 428 */         throw new AppException(return_msg);
/*     */       }
/* 430 */     } catch (Exception e) {
/* 431 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 436 */     Long time = Long.valueOf(String.valueOf(String.valueOf(aae003)) + "01");
/* 437 */     List<Long> Lst = new ArrayList<Long>();
/* 438 */     for (int j = 0; j < list_ac20.size(); j++) {
/* 439 */       Long aac001 = ((Ac20DTO)list_ac20.get(j)).getAac001();
/* 440 */       if (Lst == null || Lst.isEmpty()) {
/* 441 */         String akc021; Lst.add(aac001);
/* 442 */         PeopertyDTO dto_old = ppbs.getPeopertyDTO(aac001);
/* 443 */         Date aae035 = DateUtil.compactStringToDate(String.valueOf(time));
/*     */         
/*     */         try {
/* 446 */           akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 447 */         } catch (Exception e) {
/* 448 */           throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */         } 
/* 450 */         sxbs.audit3(aac001, akc021);
/*     */         
/*     */         try {
/* 453 */           CallableStatement proc = session.connection().prepareCall(
/* 454 */               "{call Personcalculate.p_UpdateKc51(?,?,?,?)}");
/* 455 */           proc.setLong(1, aac001.longValue());
/* 456 */           proc.setLong(2, syscal.getOpym().longValue());
/* 457 */           proc.registerOutParameter(3, 4);
/* 458 */           proc.registerOutParameter(4, 12);
/* 459 */           proc.execute();
/* 460 */           int return_ret = proc.getInt(3);
/* 461 */           String return_msg = proc.getString(4);
/* 462 */           proc.close();
/* 463 */           if (return_ret == -1) {
/* 464 */             throw new AppException(return_msg);
/*     */           }
/* 466 */         } catch (Exception e) {
/* 467 */           throw new AppException("璋冪敤鏇存柊澶变笟閲戦鍙栦汉鍛樼殑鍖讳繚寰呴亣浜彈鏃堕棿瀛樺偍杩囩▼寮傚父", e);
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/* 472 */         int k = 0;
/* 473 */         for (int m = 0; m < Lst.size(); m++) {
/* 474 */           if (((Long)Lst.get(m)).intValue() == aac001.intValue()) {
/* 475 */             k = 1;
/*     */             break;
/*     */           } 
/*     */         } 
/* 479 */         if (k == 0) {
/* 480 */           String akc021; Lst.add(aac001);
/* 481 */           PeopertyDTO dto_old = ppbs.getPeopertyDTO(aac001);
/* 482 */           Date aae035 = DateUtil.compactStringToDate(String.valueOf(time));
/*     */           
/*     */           try {
/* 485 */             akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 486 */           } catch (Exception e) {
/* 487 */             throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */           } 
/* 489 */           sxbs.audit3(aac001, akc021);
/*     */           
/*     */           try {
/* 492 */             CallableStatement proc = session.connection().prepareCall(
/* 493 */                 "{call Personcalculate.p_UpdateKc51(?,?,?,?)}");
/* 494 */             proc.setLong(1, aac001.longValue());
/* 495 */             proc.setLong(2, syscal.getOpym().longValue());
/* 496 */             proc.registerOutParameter(3, 4);
/* 497 */             proc.registerOutParameter(4, 12);
/* 498 */             proc.execute();
/* 499 */             int return_ret = proc.getInt(3);
/* 500 */             String return_msg = proc.getString(4);
/* 501 */             proc.close();
/* 502 */             if (return_ret == -1) {
/* 503 */               throw new AppException(return_msg);
/*     */             }
/* 505 */           } catch (Exception e) {
/* 506 */             throw new AppException("璋冪敤鏇存柊澶变笟閲戦鍙栦汉鍛樼殑鍖讳繚寰呴亣浜彈鏃堕棿瀛樺偍杩囩▼寮傚父", e);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 514 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 515 */     session.flush();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\medicareaddereg\MedicareAdderegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
