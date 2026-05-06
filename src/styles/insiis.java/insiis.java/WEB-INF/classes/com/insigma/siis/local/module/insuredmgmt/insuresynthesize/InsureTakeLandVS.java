/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.insuresynthesize;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsuranceDTO;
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
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.InsureTakeLandEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonBathInsureEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac43InfoDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesize.TakeLandDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*     */ public class InsureTakeLandVS
/*     */   extends VSSupport
/*     */ {
/*     */   public boolean checkAc43Aae140(Long aac001, String aae140) throws AppException {
/*  60 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  61 */     List<Ac20DTO> ac20list = bs.personinsurecheck(aac001, aae140);
/*  62 */     if (ac20list != null && !ac20list.isEmpty()) {
/*  63 */       return true;
/*     */     }
/*  65 */     return false;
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
/*     */   public List<UnitsInsureDTO> getJBUnits(Long aaz001, String eac066) throws AppException {
/*  79 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  80 */     SysCal syscal = new SysCal();
/*  81 */     Long aae035 = syscal.getOpym();
/*  82 */     List<UnitsInsureDTO> unitList = bs.findUnits(aaz001, eac066, aae035);
/*  83 */     List<UnitsInsureDTO> unitInsureList = new ArrayList<UnitsInsureDTO>();
/*  84 */     for (int i = 0; i < unitList.size(); i++) {
/*  85 */       UnitsInsureDTO dto = new UnitsInsureDTO();
/*  86 */       if (((UnitsInsureDTO)unitList.get(i)).getAae140().equals("12") || ((UnitsInsureDTO)unitList.get(i)).getAae140().equals("17")) {
/*  87 */         CopyIgnoreProperty.copy(unitList.get(i), dto);
/*  88 */         unitInsureList.add(dto);
/*     */       } 
/*     */     } 
/*  91 */     return unitInsureList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<UnitsInsureDTO> getNHZQUnits(Long aaz001, String eac066) throws AppException {
/* 102 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 103 */     SysCal syscal = new SysCal();
/* 104 */     Long aae035 = syscal.getOpym();
/* 105 */     List<UnitsInsureDTO> unitList = bs.findUnits(aaz001, eac066, aae035);
/* 106 */     List<UnitsInsureDTO> unitInsureList = new ArrayList<UnitsInsureDTO>();
/* 107 */     if (unitList != null && !unitList.isEmpty()) {
/* 108 */       for (int i = 0; i < unitList.size(); i++) {
/* 109 */         UnitsInsureDTO dto = new UnitsInsureDTO();
/* 110 */         if (((UnitsInsureDTO)unitList.get(i)).getAae140().equals("16")) {
/* 111 */           CopyIgnoreProperty.copy(unitList.get(i), dto);
/* 112 */           unitInsureList.add(dto);
/*     */         } 
/*     */       } 
/*     */     } else {
/* 116 */       throw new AppException("璇ュ崟浣嶆棤闄╃鍙傚姞");
/*     */     } 
/*     */     
/* 119 */     return unitInsureList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getUnitsInfo(String eab014) throws AppException {
/* 128 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 129 */     return bs.getUnitsInfo(eab014);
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
/* 140 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 141 */     SysCal syscal = new SysCal();
/* 142 */     aae035 = syscal.getOpym();
/* 143 */     List<UnitsInsureDTO> unitList = bs.findUnits(aaz001, eac066, aae035);
/* 144 */     List<UnitsInsureDTO> unitInsureList = new ArrayList<UnitsInsureDTO>();
/* 145 */     if (unitList == null || unitList.isEmpty()) {
/* 146 */       return null;
/*     */     }
/* 148 */     for (int i = 0; i < unitList.size(); i++) {
/* 149 */       UnitsInsureDTO dto = new UnitsInsureDTO();
/* 150 */       if (((UnitsInsureDTO)unitList.get(i)).getAae140().equals("13")) {
/* 151 */         CopyIgnoreProperty.copy(unitList.get(i), dto);
/* 152 */         unitInsureList.add(dto);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 157 */     if (unitInsureList == null || unitInsureList.isEmpty()) {
/* 158 */       return null;
/*     */     }
/* 160 */     return unitInsureList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PropertyAlterDTO getPersonJbInfo(Long aac001) throws AppException {
/* 171 */     PropertyAlterBS bs = new PropertyAlterBS();
/* 172 */     return bs.getPersonInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonInsuranceDTO> getPersonReg(Long aac001) throws AppException {
/* 182 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 183 */     return bs.getPeopleQTInsureInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchInsureAndTerminateDTO> checkPersonBatchInsureInfo(String ac01Data, String aaa121) throws AppException {
/* 193 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 194 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/* 195 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/* 196 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 197 */     PersonInsureBS personInsureCheckBS = new PersonInsureBS();
/* 198 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/* 199 */     JSONArray ac01List = JSONArray.fromObject(ac01Data);
/* 200 */     Long sno = Long.valueOf(HBUtil.getSequence("SQ_SNO"));
/* 201 */     for (int i = 0; i < ac01List.size(); i++) {
/* 202 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 203 */       boolean checked = jObj.getBoolean("check");
/* 204 */       if (checked) {
/* 205 */         Long aac001 = null;
/* 206 */         BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/* 207 */         if (jObj.containsKey("aac003")) {
/* 208 */           dto.setAac003(jObj.getString("aac003"));
/*     */ 
/*     */ 
/*     */           
/* 212 */           dto.setAae135(jObj.getString("aae135"));
/* 213 */           if (jObj.containsKey("aac013")) {
/* 214 */             dto.setAac013(jObj.getString("aac013"));
/*     */           }
/* 216 */           if (jObj.containsKey("aac007")) {
/* 217 */             dto.setAac007(Long.valueOf(jObj.getLong("aac007")));
/*     */           }
/* 219 */           if (jObj.containsKey("aab301")) {
/* 220 */             dto.setAab301(jObj.getString("aab301"));
/*     */           }
/* 222 */           if (jObj.containsKey("eab009")) {
/* 223 */             dto.setEab009(jObj.getString("eab009"));
/*     */           }
/* 225 */           if (jObj.containsKey("eab030")) {
/* 226 */             dto.setEab030(jObj.getString("eab030"));
/*     */           }
/* 228 */           if (jObj.containsKey("aac009")) {
/* 229 */             dto.setAac009(jObj.getString("aac009"));
/*     */           }
/* 231 */           if (jObj.containsKey("aae006")) {
/* 232 */             dto.setAae006(jObj.getString("aae006"));
/*     */           }
/*     */           
/* 235 */           if (jObj.containsKey("eac101")) {
/* 236 */             dto.setEac101(jObj.getString("eac101"));
/*     */           }
/* 238 */           if (jObj.containsKey("eaa082")) {
/* 239 */             dto.setEaa082(Long.valueOf(jObj.getLong("eaa082")));
/*     */           }
/* 241 */           if (jObj.containsKey("eaa083")) {
/* 242 */             dto.setEaa083(Long.valueOf(jObj.getLong("eaa083")));
/*     */           }
/* 244 */           dto.setCheck(Boolean.valueOf(true));
/* 245 */           StringBuffer error = new StringBuffer();
/* 246 */           String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 247 */           if (aae135.equalsIgnoreCase("Error")) {
/* 248 */             error.append("韬唤璇佹牸寮忎笉瀵?");
/* 249 */             dto.setCheck(Boolean.valueOf(false));
/* 250 */             dto.setError(error.toString());
/* 251 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/* 254 */           dto.setAae135(aae135);
/*     */           
/* 256 */           String sex = String.valueOf(idCardManageBS.getSexFromIdCard(dto.getAae135()));
/* 257 */           String birthday = idCardManageBS.getBirthdayFromIdCard(dto.getAae135());
/* 258 */           PersonPublicDTO personPubDto = personPublicBS.findPersonInfoByIdCard(dto.getAae135());
/* 259 */           if (personPubDto == null) {
/* 260 */             Long sysdate = DateUtil.sysDateToNum();
/* 261 */             Long age = Long.valueOf(sysdate.longValue() - DateUtil.strDateToNum(birthday).longValue());
/* 262 */             if ((age.longValue() < 160000L || age.longValue() > 600000L) && sex.equals("1")) {
/* 263 */               error.append("鍙備繚鐨勫勾榫勪笉鍦?6锛?0鍛ㄥ瞾涔嬮棿 ");
/* 264 */               dto.setCheck(Boolean.valueOf(false));
/* 265 */               dto.setError(error.toString());
/* 266 */               batchList.add(dto);
/*     */               continue;
/*     */             } 
/* 269 */             if ((age.longValue() < 160000L || age.longValue() > 500000L) && sex.equals("2")) {
/* 270 */               error.append("鍙備繚鐨勫勾榫勪笉鍦?6锛?0鍛ㄥ瞾涔嬮棿 ");
/* 271 */               dto.setCheck(Boolean.valueOf(false));
/* 272 */               dto.setError(error.toString());
/* 273 */               batchList.add(dto);
/*     */               continue;
/*     */             } 
/*     */           } else {
/* 277 */             aac001 = personPubDto.getAac001();
/* 278 */             if (!personInsureCheckBS.insureAgeCheck(aac001) && sex.equals("1")) {
/* 279 */               error.append("鍙備繚鐨勫勾榫勪笉鍦?6锛?0鍛ㄥ瞾涔嬮棿 ");
/* 280 */               dto.setCheck(Boolean.valueOf(false));
/*     */             }
/* 282 */             else if (!personInsureCheckBS.insureAgeCheck(aac001) && sex.equals("2")) {
/* 283 */               error.append("鍙備繚鐨勫勾榫勪笉鍦?6锛?0鍛ㄥ瞾涔嬮棿 ");
/* 284 */               dto.setCheck(Boolean.valueOf(false));
/*     */             } 
/*     */           } 
/* 287 */           if (jObj.containsKey("eac101") && 
/* 288 */             !bs.checkPhone(jObj.getString("eac101"))) {
/* 289 */             error.append("鎵嬫満鏍煎紡涓嶅 ");
/* 290 */             dto.setCheck(Boolean.valueOf(false));
/* 291 */             dto.setError(error.toString());
/* 292 */             batchList.add(dto);
/*     */             
/*     */             continue;
/*     */           } 
/* 296 */           if (aac001 != null && !aac001.equals("")) {
/* 297 */             if (aaa121.equals("A20067")) {
/* 298 */               List<Ac43InfoDTO> ac43Lst = upbs.checkAc43Aae140(aac001, "13");
/* 299 */               List<Ac20DTO> ac20list = upbs.personinsurecheck(aac001, "13");
/* 300 */               if (ac20list != null && !ac20list.isEmpty()) {
/* 301 */                 error.append("宸茬粡鍙傚姞杩囦竴娆¤寰佸湴 ");
/* 302 */                 dto.setCheck(Boolean.valueOf(false));
/* 303 */                 dto.setError(error.toString());
/* 304 */                 batchList.add(dto);
/*     */                 continue;
/*     */               } 
/* 307 */               if (ac43Lst != null && !ac43Lst.isEmpty()) {
/* 308 */                 error.append("宸茬粡缂磋繃涓€娆¤寰佸湴 ");
/* 309 */                 dto.setCheck(Boolean.valueOf(false));
/* 310 */                 dto.setError(error.toString());
/* 311 */                 batchList.add(dto);
/*     */                 continue;
/*     */               } 
/* 314 */             } else if (aaa121.equals("A20069")) {
/* 315 */               List<Ac43InfoDTO> ac43Lst = upbs.checkAc43Aae140(aac001, "12");
/* 316 */               List<Ac20DTO> ac20list = upbs.personinsurecheck(aac001, "12");
/* 317 */               if (ac20list != null && !ac20list.isEmpty()) {
/* 318 */                 error.append("宸茬粡鍙傚姞杩囦竴娆″煄涔″眳淇?");
/* 319 */                 dto.setCheck(Boolean.valueOf(false));
/* 320 */                 dto.setError(error.toString());
/* 321 */                 batchList.add(dto);
/*     */                 continue;
/*     */               } 
/* 324 */               if (ac43Lst != null && !ac43Lst.isEmpty()) {
/* 325 */                 error.append("宸茬粡缂磋繃涓€娆″煄涔″眳淇?");
/* 326 */                 dto.setCheck(Boolean.valueOf(false));
/* 327 */                 dto.setError(error.toString());
/* 328 */                 batchList.add(dto);
/*     */                 continue;
/*     */               } 
/* 331 */             } else if (aaa121.equals("A20109")) {
/* 332 */               List<Ac20DTO> ac20list = upbs.personinsurecheck(aac001, "16");
/* 333 */               if (ac20list != null && !ac20list.isEmpty()) {
/* 334 */                 error.append("宸茬粡鍙傚姞杩囦竴娆″啘濠氱煡闈掑吇鑰?);
/* 335 */                 dto.setCheck(Boolean.valueOf(false));
/* 336 */                 dto.setError(error.toString());
/* 337 */                 batchList.add(dto);
/*     */                 continue;
/*     */               } 
/* 340 */               List<Ac43InfoDTO> ac43Lst = upbs.checkAc43Aae140(aac001, "16");
/* 341 */               if (ac43Lst != null && !ac43Lst.isEmpty()) {
/* 342 */                 error.append("宸茬粡缂磋繃涓€娆″啘濠氱煡闈掑吇鑰?");
/* 343 */                 dto.setCheck(Boolean.valueOf(false));
/* 344 */                 dto.setError(error.toString());
/* 345 */                 batchList.add(dto);
/*     */                 continue;
/*     */               } 
/* 348 */               List<Ac02DTO> ac02Lst = bs.findInsureInfo2(aac001);
/* 349 */               if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 350 */                 int w = 0;
/* 351 */                 for (int k = 0; k < ac02Lst.size(); k++) {
/* 352 */                   if (((Ac02DTO)ac02Lst.get(k)).getAae140().equals("10") || ((Ac02DTO)ac02Lst.get(k)).getAae140().equals("11")) {
/* 353 */                     w = 1;
/*     */                     break;
/*     */                   } 
/*     */                 } 
/* 357 */                 if (w == 1) {
/* 358 */                   error.append("宸茬粡鍙傚姞浜嗕紒涓氭垨浜嬩笟鍏昏€佷笉鑳藉啀鍙傚姞鍐滃鐭ラ潚鍏昏€?");
/* 359 */                   dto.setCheck(Boolean.valueOf(false));
/* 360 */                   dto.setError(error.toString());
/* 361 */                   batchList.add(dto);
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/*     */                   continue;
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           }
/*     */ 
/*     */ 
/*     */           
/* 374 */           dto.setError(error.toString());
/* 375 */           dto.setCheckid(i);
/* 376 */           dto.setSno(sno);
/* 377 */           dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 378 */           batchList.add(dto); continue;
/*     */         }  break;
/*     */       }  continue;
/* 381 */     }  return batchList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ab01 checkaaz001_bzd(Long aaz001) throws AppException {
/* 391 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 392 */     return bs.checkaaz001(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(TakeLandDTO dto) throws AppException {
/* 400 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 401 */     logDto.setAaa121(dto.getAaa121());
/* 402 */     Long aaz002 = null;
/*     */     try {
/* 404 */       aaz002 = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 405 */     } catch (Exception e) {
/* 406 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 408 */     dto.setAaz002(aaz002);
/* 409 */     InsureTakeLandEventBS bs = new InsureTakeLandEventBS();
/* 410 */     bs.save(dto);
/* 411 */     AuditManager.addAudit(aaz002);
/* 412 */     return aaz002;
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
/* 427 */     HBSession session = HBUtil.getHBSession();
/* 428 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 429 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 430 */     PersonBathInsureEventBS eventbs = new PersonBathInsureEventBS();
/* 431 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 432 */     query.setLong("aaz002", aaz002.longValue());
/* 433 */     List<Aa50> listAa50 = query.list();
/* 434 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 435 */     List<Ac20> list_ac20 = new ArrayList<Ac20>();
/*     */     
/* 437 */     if (listAa50.size() <= 0)
/* 438 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?"); 
/*     */     int i;
/* 440 */     for (i = 0; i < listAa50.size(); i++) {
/* 441 */       Aa50 aa50 = listAa50.get(i);
/*     */       
/* 443 */       if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 444 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 445 */         Ac02DTO ac02 = new Ac02DTO();
/* 446 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 447 */         ac02.setEaz132("1");
/* 448 */         ac02.setEac070("0");
/* 449 */         ac02.setAac008("1");
/* 450 */         ac02.setAae031(ac21.getAae030());
/* 451 */         list_ac02.add(ac02);
/*     */       }
/* 453 */       else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 454 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 455 */         Ac20DTO ac20 = new Ac20DTO();
/* 456 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 457 */         ac20.setAae031(ac22.getAae030());
/* 458 */         ac20.setEaz132("1");
/* 459 */         ac20.setAac031("1");
/* 460 */         list_ac20.add(ac20);
/*     */       } 
/*     */     } 
/*     */     
/* 464 */     bs.insuredRelationMaintain(list_ac02, ((Ac20)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 465 */     bs.entrustRelationMaintain(list_ac20, ((Ac20)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 466 */     session.flush();
/* 467 */     for (i = 0; i < listAa50.size(); i++) {
/* 468 */       Aa50 aa50 = listAa50.get(i);
/* 469 */       if ("AC17".equalsIgnoreCase(aa50.getAaz309())) {
/* 470 */         eventbs.load1(aa50.getAaz308());
/* 471 */         eventbs.audit1();
/* 472 */       } else if ("AC30".equalsIgnoreCase(aa50.getAaz309())) {
/* 473 */         sxbs.load(aa50.getAaz308());
/* 474 */         sxbs.audit2();
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 479 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insuresynthesize\InsureTakeLandVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
