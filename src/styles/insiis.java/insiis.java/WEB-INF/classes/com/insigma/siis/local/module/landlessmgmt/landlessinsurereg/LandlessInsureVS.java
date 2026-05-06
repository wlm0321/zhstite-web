/*     */ package WEB.com.insigma.siis.local.module.landlessmgmt.landlessinsurereg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsureBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.LandlessInsureEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonBathInsureEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.landlessmgmt.landlessinsurereg.EACDTO;
/*     */ import com.insigma.siis.local.module.landlessmgmt.landlessinsurereg.InsureTakeLandDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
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
/*     */ 
/*     */ 
/*     */ public class LandlessInsureVS
/*     */   extends VSSupport
/*     */ {
/*     */   public PropertyAlterDTO getPersonJbInfo(Long aac001) throws AppException {
/*  65 */     PropertyAlterBS bs = new PropertyAlterBS();
/*  66 */     return bs.getPersonInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int checkAc43Aae140(Long aac001, String aae140) throws AppException {
/*  75 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  76 */     return bs.findinsurecheck(aac001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ab01 checkaaz001_bzd(Long aaz001) throws AppException {
/*  85 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  86 */     return bs.checkaaz001(aaz001);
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
/*  97 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  98 */     SysCal syscal = new SysCal();
/*  99 */     aae035 = syscal.getOpym();
/* 100 */     List<UnitsInsureDTO> unitList = bs.findUnitsJB(aaz001, eac066, aae035);
/* 101 */     List<UnitsInsureDTO> unitInsureList = new ArrayList<UnitsInsureDTO>();
/* 102 */     if (unitList == null || unitList.isEmpty()) {
/* 103 */       return null;
/*     */     }
/* 105 */     for (int i = 0; i < unitList.size(); i++) {
/* 106 */       UnitsInsureDTO dto = new UnitsInsureDTO();
/*     */       
/* 108 */       CopyIgnoreProperty.copy(unitList.get(i), dto);
/* 109 */       unitInsureList.add(dto);
/*     */     } 
/*     */ 
/*     */     
/* 113 */     if (unitInsureList == null || unitInsureList.isEmpty()) {
/* 114 */       return null;
/*     */     }
/* 116 */     return unitInsureList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchInsureAndTerminateDTO> checkPersonBatchInsureInfo(String list2Data, String aaa121) throws AppException {
/* 126 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 127 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/* 128 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/* 129 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 130 */     PersonInsureBS personInsureCheckBS = new PersonInsureBS();
/* 131 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/* 132 */     JSONArray ac01List = JSONArray.fromObject(list2Data);
/* 133 */     for (int i = 0; i < ac01List.size(); i++) {
/* 134 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 135 */       boolean checked = jObj.getBoolean("check");
/* 136 */       if (checked) {
/* 137 */         Long aac001 = null;
/* 138 */         BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/* 139 */         if (jObj.containsKey("aac003")) {
/* 140 */           dto.setAac003(jObj.getString("aac003"));
/*     */         }
/* 142 */         if (jObj.containsKey("aae135")) {
/* 143 */           dto.setAae135(jObj.getString("aae135"));
/* 144 */           System.out.println(jObj.getString("aae135"));
/*     */         } 
/* 146 */         if (jObj.containsKey("aab301")) {
/* 147 */           dto.setAab301(jObj.getString("aab301"));
/*     */         }
/* 149 */         if (jObj.containsKey("eab009")) {
/* 150 */           dto.setEab009(jObj.getString("eab009"));
/*     */         }
/* 152 */         if (jObj.containsKey("eab030")) {
/* 153 */           dto.setEab030(jObj.getString("eab030"));
/*     */         }
/* 155 */         if (jObj.containsKey("eaa082")) {
/* 156 */           dto.setEaa082(Long.valueOf(jObj.getLong("eaa082")));
/*     */         }
/* 158 */         if (jObj.containsKey("eaa083")) {
/* 159 */           dto.setEaa083(Long.valueOf(jObj.getLong("eaa083")));
/*     */         }
/* 161 */         if (jObj.containsKey("aac009")) {
/* 162 */           dto.setAac009(jObj.getString("aac009"));
/*     */         }
/* 164 */         if (jObj.containsKey("eac101")) {
/* 165 */           dto.setEac101(jObj.getString("eac101"));
/*     */         }
/*     */         
/* 168 */         dto.setCheck(Boolean.valueOf(true));
/* 169 */         StringBuffer error = new StringBuffer();
/* 170 */         String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 171 */         if (aae135.equalsIgnoreCase("Error")) {
/* 172 */           error.append("韬唤璇佹牸寮忎笉瀵?");
/* 173 */           dto.setCheck(Boolean.valueOf(false));
/* 174 */           dto.setError(error.toString());
/* 175 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 178 */         dto.setAae135(aae135);
/*     */         
/* 180 */         String sex = String.valueOf(idCardManageBS.getSexFromIdCard(dto.getAae135()));
/* 181 */         String birthday = idCardManageBS.getBirthdayFromIdCard(dto.getAae135());
/* 182 */         PersonPublicDTO personPubDto = personPublicBS.findPersonInfoByIdCard(dto.getAae135());
/* 183 */         if (personPubDto == null) {
/* 184 */           Long sysdate = DateUtil.sysDateToNum();
/* 185 */           Long age = Long.valueOf(sysdate.longValue() - DateUtil.strDateToNum(birthday).longValue());
/* 186 */           if ((age.longValue() < 160000L || age.longValue() > 600000L) && sex.equals("1")) {
/* 187 */             error.append("鍙備繚鐨勫勾榫勪笉鍦?6锛?0鍛ㄥ瞾涔嬮棿 ");
/* 188 */             dto.setCheck(Boolean.valueOf(false));
/* 189 */             dto.setError(error.toString());
/* 190 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/* 193 */           if ((age.longValue() < 160000L || age.longValue() > 500000L) && sex.equals("2")) {
/* 194 */             error.append("鍙備繚鐨勫勾榫勪笉鍦?6锛?0鍛ㄥ瞾涔嬮棿 ");
/* 195 */             dto.setCheck(Boolean.valueOf(false));
/* 196 */             dto.setError(error.toString());
/* 197 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/*     */         } else {
/* 201 */           aac001 = personPubDto.getAac001();
/* 202 */           if (!personInsureCheckBS.insureAgeCheck(aac001) && sex.equals("1")) {
/* 203 */             error.append("鍙備繚鐨勫勾榫勪笉鍦?6锛?0鍛ㄥ瞾涔嬮棿 ");
/* 204 */             dto.setCheck(Boolean.valueOf(false));
/* 205 */             dto.setError(error.toString());
/* 206 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/* 209 */           if (!personInsureCheckBS.insureAgeCheck(aac001) && sex.equals("2")) {
/* 210 */             error.append("鍙備繚鐨勫勾榫勪笉鍦?6锛?0鍛ㄥ瞾涔嬮棿 ");
/* 211 */             dto.setCheck(Boolean.valueOf(false));
/* 212 */             dto.setError(error.toString());
/* 213 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/* 216 */           String aac003 = personPubDto.getAac003();
/* 217 */           if (!aac003.equals(dto.getAac003())) {
/* 218 */             dto.setCheck(Boolean.valueOf(false));
/* 219 */             dto.setError("浜哄憳韬唤璇佺浉鍚屼絾濮撳悕涓嶅悓");
/* 220 */             batchList.add(dto);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             continue;
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 234 */         if (aac001 != null && !aac001.equals("")) {
/* 235 */           int flag = upbs.findinsurecheck(aac001, "13");
/* 236 */           if (flag == 1) {
/* 237 */             error.append("宸茬粡鍙傚姞琚緛鍦?");
/* 238 */             dto.setCheck(Boolean.valueOf(false));
/* 239 */             dto.setError(error.toString());
/* 240 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/* 243 */           if (flag == 2) {
/* 244 */             error.append("宸茬粡缂磋繃涓€娆¤寰佸湴 ");
/* 245 */             dto.setCheck(Boolean.valueOf(false));
/* 246 */             dto.setError(error.toString());
/* 247 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/*     */         } 
/* 251 */         String tip = checkTreadeRepead(aac001);
/* 252 */         if (tip != null) {
/* 253 */           throw new AppException(String.valueOf(dto.getAae135()) + tip);
/*     */         }
/* 255 */         dto.setAac001(aac001);
/* 256 */         batchList.add(dto);
/*     */       }  continue;
/*     */     } 
/* 259 */     return batchList;
/*     */   }
/*     */   public String checkTreadeRepead(Long aac001) {
/* 262 */     HBSession sess = HBUtil.getHBSession();
/* 263 */     List<Ac60> li = sess.createQuery(" from Ac60 where eae003 in('93','91','90') and aae116='0' and aac001=" + aac001).list();
/* 264 */     if (li.size() > 0)
/* 265 */       return "璇ヤ汉鍛樺湪浜彈宸ヤ激閬楀睘寰呴亣,浼佷笟渚涘吇閬楀睘鍜屼簨涓氫緵鍏婚仐灞炲緟閬?姝や笁绉嶅緟閬囧拰琚緛鍦板吇鑰佷笉鍙彔鍔犱韩鍙?; 
/* 266 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchInsureAndTerminateDTO> checkTXBatchInsureInfo(String list3Data, String aaa121) throws AppException {
/* 276 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 277 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/* 278 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/* 279 */     PersonInsureBS personInsureCheckBS = new PersonInsureBS();
/* 280 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/* 281 */     JSONArray ac01List = JSONArray.fromObject(list3Data);
/* 282 */     for (int i = 0; i < ac01List.size(); i++) {
/* 283 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 284 */       boolean checked = jObj.getBoolean("check");
/* 285 */       if (checked) {
/* 286 */         Long aac001 = null;
/* 287 */         BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/* 288 */         if (jObj.containsKey("aac003")) {
/* 289 */           dto.setAac003(jObj.getString("aac003"));
/*     */         }
/* 291 */         if (jObj.containsKey("aae135")) {
/* 292 */           dto.setAae135(jObj.getString("aae135"));
/*     */         }
/* 294 */         if (jObj.containsKey("aac004")) {
/* 295 */           dto.setAac004(jObj.getString("aac004"));
/*     */         }
/* 297 */         if (jObj.containsKey("aae030")) {
/* 298 */           dto.setAae030(jObj.getString("aae030"));
/*     */         }
/* 300 */         if (jObj.containsKey("aae031")) {
/* 301 */           dto.setAae031(jObj.getString("aae031"));
/*     */         }
/* 303 */         if (jObj.containsKey("eic022")) {
/* 304 */           dto.setEic022(Long.valueOf(jObj.getLong("eic022")));
/*     */         }
/* 306 */         if (jObj.containsKey("eic019")) {
/* 307 */           dto.setEic019(jObj.getString("eic019"));
/*     */         }
/* 309 */         if (jObj.containsKey("eab009")) {
/* 310 */           dto.setEab009(jObj.getString("eab009"));
/*     */         }
/* 312 */         if (jObj.containsKey("eab030")) {
/* 313 */           dto.setEab030(jObj.getString("eab030"));
/*     */         }
/*     */         
/* 316 */         if (jObj.containsKey("aae006")) {
/* 317 */           dto.setAae006(jObj.getString("aae006"));
/*     */         }
/* 319 */         if (jObj.containsKey("aae007")) {
/* 320 */           dto.setAae007(jObj.getString("aae007"));
/*     */         }
/* 322 */         if (jObj.containsKey("aae005")) {
/* 323 */           dto.setAae005(jObj.getString("aae005"));
/*     */         }
/* 325 */         if (jObj.containsKey("aab001")) {
/* 326 */           dto.setAab001(jObj.getString("aab001"));
/*     */         }
/* 328 */         if (jObj.containsKey("jfje")) {
/* 329 */           dto.setJfje(Double.valueOf(jObj.getDouble("jfje")));
/*     */         }
/* 331 */         if (jObj.containsKey("jfsj")) {
/* 332 */           dto.setJfsj(jObj.getString("jfsj"));
/*     */         }
/* 334 */         if (jObj.containsKey("aic162")) {
/* 335 */           dto.setAic162(jObj.getString("aic162"));
/*     */         }
/* 337 */         if (jObj.containsKey("ffje")) {
/* 338 */           dto.setFfje(Double.valueOf(jObj.getDouble("ffje")));
/*     */         }
/* 340 */         if (jObj.containsKey("eac063")) {
/* 341 */           dto.setEac063(Double.valueOf(jObj.getDouble("eac063")));
/*     */         }
/* 343 */         if (jObj.containsKey("aae008")) {
/* 344 */           dto.setAae008(jObj.getString("aae008"));
/*     */         }
/* 346 */         if (jObj.containsKey("aae010")) {
/* 347 */           dto.setAae010(jObj.getString("aae010"));
/*     */         }
/*     */         
/* 350 */         dto.setCheck(Boolean.valueOf(true));
/* 351 */         StringBuffer error = new StringBuffer();
/* 352 */         String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 353 */         if (aae135.equalsIgnoreCase("Error")) {
/* 354 */           error.append("韬唤璇佹牸寮忎笉瀵?");
/* 355 */           dto.setCheck(Boolean.valueOf(false));
/* 356 */           dto.setError(error.toString());
/* 357 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 360 */         dto.setAae135(aae135);
/*     */         
/* 362 */         PersonPublicDTO personPubDto = personPublicBS.findPersonInfoByIdCard(dto.getAae135());
/* 363 */         if (personPubDto != null) {
/* 364 */           aac001 = personPubDto.getAac001();
/* 365 */           String aac003 = personPubDto.getAac003();
/* 366 */           if (!aac003.equals(dto.getAac003())) {
/* 367 */             dto.setCheck(Boolean.valueOf(false));
/* 368 */             dto.setError("鏁版嵁搴撲腑瀛樺湪,浜哄憳韬唤璇佺浉鍚屼絾濮撳悕涓嶅悓");
/* 369 */             batchList.add(dto);
/*     */             
/*     */             continue;
/*     */           } 
/* 373 */           if (personPublicBS.checkPersonInseur(aac001)) {
/* 374 */             dto.setAac001(aac001);
/* 375 */             dto.setCheck(Boolean.valueOf(false));
/* 376 */             dto.setError("鍏昏€佸緟閬囪繕鍦ㄤ韩鍙?);
/* 377 */             batchList.add(dto);
/*     */             
/*     */             continue;
/*     */           } 
/* 381 */           if (personPublicBS.checkPersonInseurtwo(aac001)) {
/* 382 */             dto.setAac001(aac001);
/* 383 */             dto.setCheck(Boolean.valueOf(false));
/* 384 */             dto.setError("鍏昏€佹垨鍖讳繚鏈€€淇?);
/* 385 */             batchList.add(dto);
/*     */             
/*     */             continue;
/*     */           } 
/*     */         } 
/* 390 */         String birthday = idCardManageBS.getBirthdayFromIdCard(dto.getAae135());
/* 391 */         Long sysdate = DateUtil.sysDateToNum();
/* 392 */         Long age = Long.valueOf(sysdate.longValue() - DateUtil.strDateToNum(birthday).longValue());
/* 393 */         if (age.longValue() < 600000L && dto.getAac004().equals("1")) {
/* 394 */           error.append("鏈埌閫€浼戝勾榫?");
/* 395 */           dto.setCheck(Boolean.valueOf(false));
/* 396 */           dto.setError(error.toString());
/* 397 */           batchList.add(dto);
/*     */         
/*     */         }
/* 400 */         else if (age.longValue() < 500000L && dto.getAac004().equals("2")) {
/* 401 */           error.append("鏈埌閫€浼戝勾榫?");
/* 402 */           dto.setCheck(Boolean.valueOf(false));
/* 403 */           dto.setError(error.toString());
/* 404 */           batchList.add(dto);
/*     */         }
/*     */         else {
/*     */           
/* 408 */           List<Ac60> ac60Lst = personPublicBS.checkAc60Info(dto.getAae135());
/* 409 */           if (ac60Lst != null && !ac60Lst.isEmpty())
/* 410 */           { error.append("灞呬繚寰呴亣鍦ㄤ韩鍙?");
/* 411 */             dto.setCheck(Boolean.valueOf(false));
/* 412 */             dto.setError(error.toString());
/* 413 */             dto.setAac002(Long.valueOf(1L));
/* 414 */             batchList.add(dto); }
/*     */           else
/*     */           
/* 417 */           { HBSession sess = HBUtil.getHBSession();
/* 418 */             List<Object> liac60 = sess.createSQLQuery("select * from Ac60 where eae003 in('90','91','93') and aae116='0' and aac001=" + aac001).list();
/* 419 */             if (liac60.size() > 0)
/* 420 */             { error.append("璇ヤ汉鍛樻鍦ㄤ韩鍙楀伐浼ら仐灞炲緟閬囥€佷紒涓氫緵鍏婚仐灞炲拰浜嬩笟渚涘吇閬楀睘寰呴亣");
/* 421 */               dto.setCheck(Boolean.valueOf(false));
/* 422 */               dto.setError(error.toString());
/* 423 */               dto.setAac002(Long.valueOf(1L));
/* 424 */               batchList.add(dto); }
/*     */             
/*     */             else
/*     */             
/* 428 */             { if (dto.getAae008() == null || dto.getAae008().equals("") || dto.getAae010() == null || dto.getAae010().equals("")) {
/* 429 */                 List<Object[]> li_ac60 = sess.createSQLQuery("select BANK_ID,BANK_CARD_NO,BANK_CARD_TYPE from sb_qzsr_card_bank_bind where BDZT='0' and CLBZ='1' and CERT_NO='" + aae135 + "' order by CZSJ desc").list();
/*     */                 
/* 431 */                 if (li_ac60.size() > 0) {
/* 432 */                   List<Object[]> aa10 = sess.createSQLQuery("select * from Aa10 where aaa100='SZSBK' and aae100='1' and aaa102='" + ((Object[])li_ac60.get(0))[0].toString() + "'").list();
/* 433 */                   if (((Object[])li_ac60.get(0))[1] != null && ((Object[])li_ac60.get(0))[1] != "" && ((Object[])aa10.get(0))[4] != null && ((Object[])aa10.get(0))[4].equals("")) {
/* 434 */                     dto.setAae010(((Object[])li_ac60.get(0))[1].toString());
/* 435 */                     dto.setAae008(((Object[])aa10.get(0))[4].toString());
/*     */                   } else {
/* 437 */                     error.append("璇风粦瀹氶摱琛岃处鍙?");
/* 438 */                     dto.setCheck(Boolean.valueOf(false));
/* 439 */                     dto.setError(error.toString());
/* 440 */                     dto.setAac002(Long.valueOf(1L));
/* 441 */                     batchList.add(dto);
/*     */                     continue;
/*     */                   } 
/*     */                 } else {
/* 445 */                   error.append("璇风粦瀹氶摱琛岃处鍙?");
/* 446 */                   dto.setCheck(Boolean.valueOf(false));
/* 447 */                   dto.setError(error.toString());
/* 448 */                   dto.setAac002(Long.valueOf(1L));
/* 449 */                   batchList.add(dto);
/*     */                   continue;
/*     */                 } 
/*     */               } 
/* 453 */               if (dto.getAae008() == null || dto.getAae008().equals("") || dto.getAae010() == null || dto.getAae010().equals(""))
/* 454 */               { error.append("璇风粦瀹氶摱琛岃处鍙?");
/* 455 */                 dto.setCheck(Boolean.valueOf(false));
/* 456 */                 dto.setError(error.toString());
/* 457 */                 dto.setAac002(Long.valueOf(1L));
/* 458 */                 batchList.add(dto); }
/*     */               else
/*     */               
/* 461 */               { String tip = checkTreadeRepead(aac001);
/* 462 */                 if (tip != null) {
/* 463 */                   throw new AppException(String.valueOf(dto.getAae135()) + tip);
/*     */                 }
/*     */                 
/* 466 */                 dto.setAac001(aac001);
/* 467 */                 batchList.add(dto); }  }  } 
/*     */         } 
/*     */       }  continue;
/* 470 */     }  return batchList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EACDTO save(InsureTakeLandDTO dto) throws Exception {
/* 478 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 479 */     logDto.setAaa121(dto.getAaa121());
/* 480 */     Long aaz002 = null;
/*     */     try {
/* 482 */       aaz002 = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 483 */     } catch (Exception e) {
/* 484 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 486 */     dto.setAaz002(aaz002);
/* 487 */     LandlessInsureEventBS bs = new LandlessInsureEventBS();
/* 488 */     bs.save(dto);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 517 */     AuditManager.addAudit(aaz002);
/* 518 */     EACDTO aa = new EACDTO();
/* 519 */     aa.setAaz002(aaz002);
/* 520 */     aa.setOpseno(Long.valueOf(OpLogManager.getOpseno()));
/* 521 */     return aa;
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
/* 536 */     HBSession session = HBUtil.getHBSession();
/* 537 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 538 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 539 */     PersonBathInsureEventBS eventbs = new PersonBathInsureEventBS();
/* 540 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 541 */     query.setLong("aaz002", aaz002.longValue());
/* 542 */     List<Aa50> listAa50 = query.list();
/* 543 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 544 */     List<Ac20> list_ac20 = new ArrayList<Ac20>();
/* 545 */     List<Ac20> list_ac20_yb = new ArrayList<Ac20>();
/* 546 */     if (listAa50.size() <= 0) {
/* 547 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 549 */     for (int i = 0; i < listAa50.size(); i++) {
/* 550 */       Aa50 aa50 = listAa50.get(i);
/*     */       
/* 552 */       if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 553 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 554 */         Ac02DTO ac02 = new Ac02DTO();
/* 555 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 556 */         ac02.setEaz132("1");
/*     */         
/* 558 */         ac02.setAac008("1");
/* 559 */         ac02.setAae031(ac21.getAae030());
/* 560 */         list_ac02.add(ac02);
/*     */       }
/* 562 */       else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 563 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 564 */         Ac20DTO ac20 = new Ac20DTO();
/* 565 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 566 */         ac20.setAae031(ac22.getAae030());
/* 567 */         ac20.setEaz132("1");
/* 568 */         ac20.setAac031("1");
/* 569 */         if (ac20.getAae140().equals("13")) {
/* 570 */           list_ac20.add(ac20);
/*     */         } else {
/* 572 */           ac20.setAac031("3");
/* 573 */           list_ac20_yb.add(ac20);
/*     */         }
/*     */       
/* 576 */       } else if ("AC17".equalsIgnoreCase(aa50.getAaz309())) {
/* 577 */         eventbs.load1(aa50.getAaz308());
/* 578 */         eventbs.audit1();
/* 579 */       } else if ("AC30".equalsIgnoreCase(aa50.getAaz309())) {
/* 580 */         sxbs.load(aa50.getAaz308());
/* 581 */         sxbs.audit2();
/*     */       } 
/*     */     } 
/* 584 */     bs.insuredRelationMaintain(list_ac02, ((Ac20)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 585 */     bs.entrustRelationMaintain(list_ac20, ((Ac20)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     
/* 587 */     for (Ac20 ac20 : list_ac20_yb) {
/* 588 */       Ac20 ac20_new = new Ac20();
/* 589 */       BeanUtil.propertyCopy(ac20, ac20_new);
/* 590 */       session.save(ac20_new);
/*     */     } 
/*     */     
/* 593 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 594 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\landlessinsurereg\LandlessInsureVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
