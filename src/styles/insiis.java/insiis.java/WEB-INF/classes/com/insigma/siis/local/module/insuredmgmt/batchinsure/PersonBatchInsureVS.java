/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.batchinsure;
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
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonBatchInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsureBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsureCheckBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac23;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonBathInsureEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.common.entity.Jcc1;
/*     */ import com.insigma.siis.local.business.dxinterface.DxInterfaceBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac43DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredContrApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffSubsequentCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.business.jyinterface.JYDJDTO;
/*     */ import com.insigma.siis.local.business.jyinterface.JyInterfaceBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.AddRegVS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.CheckAae140DTO;
/*     */ import com.insigma.siis.local.module.netdeclare.netcontinueaddverify.NetContinueAddVS;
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
/*     */ public class PersonBatchInsureVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Double sum;
/*     */   
/*     */   public Double getSum() {
/*  76 */     return this.sum;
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
/*     */   public List<UnitsInsureDTO> getUnitsInfo(Long aaz001, String eac066) throws AppException {
/*  91 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  92 */     SysCal syscal = new SysCal();
/*  93 */     Long aae035 = syscal.getOpym();
/*  94 */     List<UnitsInsureDTO> unitList = bs.findUnits(aaz001, eac066, aae035);
/*  95 */     return unitList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ab01 checkaaz001(Long aaz001) throws AppException {
/* 105 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 106 */     return bs.checkaaz001(aaz001);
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
/* 118 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 119 */     List<KeyAndValueDTO<String, String>> insureList = bs.getEac066(aac012);
/* 120 */     return insureList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkAge(Long aac001) throws AppException {
/* 131 */     PersonInsureCheckBS bs = new PersonInsureCheckBS();
/* 132 */     return bs.insureAgeCheck(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkIdCard(String idCard) throws AppException {
/* 141 */     IdCardManageBS bs = new IdCardManageBS();
/* 142 */     return bs.checkIdCard(idCard);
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
/*     */   public Long getAac001ByEac001(String eac001) throws AppException {
/* 154 */     PersonPublicBS bs = new PersonPublicBS();
/* 155 */     return bs.getAac001(eac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchInsureAndTerminateDTO> checkPersonBatchInsureInfo(String ac01Data, String aac012, Long aaz001, String ab02Data) throws AppException {
/* 165 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/* 166 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/* 167 */     PersonInsureBS personInsureCheckBS = new PersonInsureBS();
/* 168 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 169 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/* 170 */     JSONArray ac01List = JSONArray.fromObject(ac01Data);
/* 171 */     JSONArray ab02List = JSONArray.fromObject(ab02Data);
/* 172 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 173 */     SysCal syscal = new SysCal();
/* 174 */     Long sno = Long.valueOf(HBUtil.getSequence("SQ_SNO"));
/* 175 */     for (int i = 0; i < ac01List.size(); i++) {
/* 176 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 177 */       boolean checked = jObj.getBoolean("check");
/* 178 */       if (checked) {
/* 179 */         Long aac001 = null;
/* 180 */         BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/* 181 */         StringBuffer error = new StringBuffer();
/* 182 */         if (jObj.containsKey("aac003")) {
/* 183 */           dto.setAac003(jObj.getString("aac003"));
/*     */ 
/*     */ 
/*     */           
/* 187 */           dto.setAae135(jObj.getString("aae135"));
/* 188 */           if (jObj.containsKey("aac013")) {
/* 189 */             dto.setAac013(jObj.getString("aac013"));
/*     */           } else {
/* 191 */             error.append("鐢ㄥ伐褰㈠紡涓嶈兘涓虹┖ ");
/* 192 */             dto.setCheck(Boolean.valueOf(false));
/* 193 */             dto.setError(error.toString());
/* 194 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/* 197 */           if (jObj.containsKey("alerttime")) {
/* 198 */             dto.setAlerttime(Long.valueOf(jObj.getLong("alerttime")));
/*     */           }
/* 200 */           if (jObj.containsKey("aac009")) {
/* 201 */             dto.setAac009(jObj.getString("aac009"));
/*     */           } else {
/* 203 */             error.append("鎴风睄涓嶈兘涓虹┖ ");
/* 204 */             dto.setCheck(Boolean.valueOf(false));
/* 205 */             dto.setError(error.toString());
/* 206 */             batchList.add(dto);
/*     */             
/*     */             continue;
/*     */           } 
/*     */           
/* 211 */           if (jObj.containsKey("aic020")) {
/* 212 */             dto.setAic020(Double.valueOf(jObj.getString("aic020")));
/*     */           } else {
/* 214 */             dto.setAic020(Double.valueOf(0.0D));
/*     */           } 
/* 216 */           dto.setCheck(Boolean.valueOf(true));
/*     */           
/* 218 */           if (dto.getAlerttime().longValue() > syscal.getOpym().longValue()) {
/* 219 */             error.append("澧炲姞鏃堕棿澶т簬涓氬姟鏈?");
/* 220 */             dto.setCheck(Boolean.valueOf(false));
/* 221 */             dto.setError(error.toString());
/* 222 */             batchList.add(dto);
/*     */             
/*     */             continue;
/*     */           } 
/* 226 */           String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 227 */           if (aae135.equalsIgnoreCase("Error")) {
/* 228 */             error.append("韬唤璇佹牸寮忎笉瀵?");
/* 229 */             dto.setCheck(Boolean.valueOf(false));
/* 230 */             dto.setError(error.toString());
/* 231 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/* 234 */           dto.setAae135(aae135);
/*     */ 
/*     */ 
/*     */           
/* 238 */           String retmsg = (new NetContinueAddVS()).ybcbxy(Long.valueOf(0L), Long.valueOf(20L), Long.valueOf(1L), dto.getAae135());
/* 239 */           if (!"".equals(retmsg)) {
/* 240 */             error.append(retmsg);
/* 241 */             dto.setCheck(Boolean.valueOf(false));
/* 242 */             dto.setError(error.toString());
/* 243 */             batchList.add(dto);
/*     */             
/*     */             continue;
/*     */           } 
/*     */           
/* 248 */           List<Ac01> ac01Lst = personPublicBS.findcheckPersonInfoByIdCard(aae135);
/* 249 */           if (ac01Lst != null && !ac01Lst.isEmpty() && ac01Lst.size() > 1) {
/* 250 */             dto.setCheck(Boolean.valueOf(false));
/* 251 */             dto.setError("浜哄憳鍩烘湰淇℃伅鐧昏瀛樺湪澶氭潯!");
/* 252 */             batchList.add(dto);
/*     */             
/*     */             continue;
/*     */           } 
/*     */           
/* 257 */           String sex = String.valueOf(idCardManageBS.getSexFromIdCard(dto.getAae135()));
/* 258 */           String birthday = idCardManageBS.getBirthdayFromIdCard(dto.getAae135());
/* 259 */           PersonPublicDTO personPubDto = personPublicBS.findPersonInfoByIdCard(dto.getAae135());
/* 260 */           if (personPubDto == null) {
/* 261 */             Long sysdate = DateUtil.sysDateToNum();
/* 262 */             Long age = Long.valueOf(sysdate.longValue() - DateUtil.strDateToNum(birthday).longValue());
/* 263 */             if ((age.longValue() < 160000L || age.longValue() > 600000L) && sex.equals("1")) {
/* 264 */               error.append("骞撮緞涓嶅湪16锛?0鍛ㄥ瞾!");
/* 265 */               dto.setCheck(Boolean.valueOf(false));
/*     */             } 
/*     */             
/* 268 */             if ((age.longValue() < 160000L || age.longValue() > 500000L) && sex.equals("2")) {
/* 269 */               error.append("骞撮緞涓嶅湪16锛?0鍛ㄥ瞾!");
/* 270 */               dto.setCheck(Boolean.valueOf(false));
/*     */             } 
/*     */           } else {
/*     */             
/* 274 */             aac001 = personPubDto.getAac001();
/* 275 */             dto.setEac001(personPubDto.getEac001());
/* 276 */             if (!personInsureCheckBS.insureAgeCheck(aac001) && sex.equals("1")) {
/* 277 */               error.append("骞撮緞涓嶅湪16锛?0鍛ㄥ瞾!");
/* 278 */               dto.setCheck(Boolean.valueOf(false));
/*     */             }
/* 280 */             else if (!personInsureCheckBS.insureAgeCheck(aac001) && sex.equals("2")) {
/* 281 */               error.append("骞撮緞涓嶅湪16锛?0鍛ㄥ瞾!");
/* 282 */               dto.setCheck(Boolean.valueOf(false));
/*     */             } 
/*     */             
/* 285 */             List<String> aae140Lst = new ArrayList<String>();
/* 286 */             for (int j = 0; j < ab02List.size(); j++) {
/* 287 */               JSONObject jObj1 = ab02List.getJSONObject(j);
/* 288 */               boolean check = jObj1.getBoolean("check");
/* 289 */               if (check) {
/* 290 */                 String aae140 = jObj1.getString("aae140");
/* 291 */                 aae140Lst.add(aae140);
/*     */               } 
/*     */             } 
/*     */             
/* 295 */             if (!payBs.checkInsuretwo(aac001, syscal.getOpym())) {
/* 296 */               error.append("璇ヤ汉鍛樿繖涓湀鍙傚姞浜嗛鍙栧け涓氶噾鍖讳繚璇峰洖閫€鍏?");
/* 297 */               dto.setCheck(Boolean.valueOf(false));
/*     */             } 
/*     */ 
/*     */             
/* 301 */             if (aae140Lst != null && !aae140Lst.isEmpty()) {
/* 302 */               List<KeyAndValueDTO<Long, String>> dtoLst = payBs.checkac20Lst(aac001, aae140Lst);
/* 303 */               if (dtoLst != null && !dtoLst.isEmpty()) {
/* 304 */                 error.append("闄╃鍦ㄥ弬淇濈即璐?");
/* 305 */                 dto.setCheck(Boolean.valueOf(false));
/*     */               } 
/*     */             } 
/*     */ 
/*     */             
/* 310 */             List<Ac25> ac25list = payBs.checkInsuPay(aac001);
/* 311 */             if (ac25list != null && !ac25list.isEmpty()) {
/* 312 */               error.append("鐩寸鍗曚綅鍦ㄤ繚缂磋垂!");
/* 313 */               dto.setCheck(Boolean.valueOf(false));
/*     */             } 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 319 */             if (payBs.checkJBInsure(aac001)) {
/* 320 */               error.append("灞呬繚鍦ㄥ弬淇?");
/* 321 */               dto.setCheck(Boolean.valueOf(false));
/*     */             } 
/*     */ 
/*     */             
/* 325 */             List<Ac20DTO> dtolist = payBs.checkPersonInsure(aac001, aaz001);
/* 326 */             if (dtolist != null && !dtolist.isEmpty()) {
/* 327 */               Ab01 ab01 = payBs.checkaaz001(((Ac20DTO)dtolist.get(0)).getAaz001());
/* 328 */               error.append("鍦ㄥ崟浣? + ab01.getAab001() + "鍦ㄤ繚!");
/* 329 */               dto.setCheck(Boolean.valueOf(false));
/*     */             } 
/*     */             
/* 332 */             List<Ac20DTO> nowlist = payBs.checkAaz001now(aac001, aaz001);
/* 333 */             if (nowlist != null && !nowlist.isEmpty()) {
/* 334 */               error.append("鏈崟浣嶅吇鑰佸湪淇?");
/* 335 */               dto.setCheck(Boolean.valueOf(false));
/*     */             } 
/*     */             
/* 338 */             boolean bool = ppbs.getInjury(aac001);
/* 339 */             if (bool) {
/* 340 */               error.append("璇峰厛鍑忓皯鍗曠嫭宸ヤ激闄╃锛屽湪鍋氬鍔?");
/* 341 */               dto.setCheck(Boolean.valueOf(false));
/*     */             } 
/* 343 */             List<Ac43DTO> ac43Lst = payBs.getAc43Lst(aac001);
/* 344 */             if (ac43Lst != null && !ac43Lst.isEmpty()) {
/* 345 */               String str = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 346 */               if (!str.equalsIgnoreCase("false")) {
/* 347 */                 error.append("鑱屽伐鍩烘湰鍖荤枟鏈変腑鏂秴杩囷紦涓湀锛?);
/* 348 */                 dto.setCheck(Boolean.valueOf(false));
/*     */               } 
/*     */             } 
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
/* 365 */             Long aae0031 = payBs.findlasttime(aac001, "10");
/* 366 */             if (aae0031.longValue() != 0L) {
/* 367 */               aae0031 = Long.valueOf(aae0031.toString().substring(0, 6));
/* 368 */               if (dto.getAlerttime().longValue() < aae0031.longValue() || dto.getAlerttime().longValue() == aae0031.longValue()) {
/* 369 */                 error.append("鍏昏€佺殑鏈€鍚庝竴娆＄即璐规椂闂? + aae0031 + "澶т簬鍙備繚骞存湀!");
/* 370 */                 dto.setCheck(Boolean.valueOf(false));
/*     */               } else {
/* 372 */                 Long aae0041 = payBs.findcuttime(aac001, "10");
/* 373 */                 if (aae0041 != null) {
/* 374 */                   aae0041 = Long.valueOf(aae0041.toString().substring(0, 6));
/* 375 */                   if (aae0041.longValue() > dto.getAlerttime().longValue()) {
/* 376 */                     error.append("涓柇鏃堕棿" + aae0041 + "澶т簬鍙備繚骞存湀!");
/* 377 */                     dto.setCheck(Boolean.valueOf(false));
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } else {
/* 382 */               Long aae0032 = payBs.findlasttime(aac001, "11");
/* 383 */               if (aae0032.longValue() != 0L) {
/* 384 */                 aae0032 = Long.valueOf(aae0032.toString().substring(0, 6));
/* 385 */                 if (dto.getAlerttime().longValue() < aae0032.longValue() || dto.getAlerttime().longValue() == aae0032.longValue()) {
/* 386 */                   error.append("鍏昏€佺殑鏈€鍚庣即璐规椂闂? + aae0032 + "澶т簬鍙備繚骞存湀锛?);
/* 387 */                   dto.setCheck(Boolean.valueOf(false));
/*     */                 } else {
/* 389 */                   Long aae0042 = payBs.findcuttime(aac001, "11");
/* 390 */                   if (aae0042 != null) {
/* 391 */                     aae0042 = Long.valueOf(aae0042.toString().substring(0, 6));
/* 392 */                     if (aae0042.longValue() > dto.getAlerttime().longValue()) {
/* 393 */                       error.append("涓柇鏃堕棿" + aae0042 + "澶т簬鍙備繚骞存湀锛?);
/* 394 */                       dto.setCheck(Boolean.valueOf(false));
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */ 
/*     */ 
/*     */             
/* 403 */             boolean flag = payBs.checkAac001(aac001, aaz001, syscal.getOpym());
/* 404 */             if (!flag) {
/* 405 */               error.append("鍦ㄥ悓涓€涓笟鍔℃湡鍚屼竴涓崟浣嶅仛杩囧鍑忓彉鍔紒");
/*     */             }
/*     */           } 
/*     */ 
/*     */ 
/*     */           
/* 411 */           if (jObj.containsKey("eaa030")) {
/* 412 */             dto.setEaa030(jObj.getString("eaa030"));
/* 413 */             if (jObj.containsKey("eaa031")) {
/* 414 */               Long eaa031 = Long.valueOf(Long.parseLong(jObj.getString("eaa031")));
/* 415 */               Long eaa030 = Long.valueOf(Long.parseLong(jObj.getString("eaa030")));
/* 416 */               if (eaa031.longValue() < eaa030.longValue()) {
/* 417 */                 error.append("鍔冲姩鍚堝悓缁撴潫鏃堕棿灏忎簬寮€濮嬫椂闂?璇风‘璁?");
/* 418 */                 dto.setCheck(Boolean.valueOf(false));
/* 419 */                 dto.setError(error.toString());
/* 420 */                 batchList.add(dto);
/*     */                 continue;
/*     */               } 
/*     */             } 
/*     */           } else {
/* 425 */             error.append("鍔冲姩鍚堝悓寮€濮嬫椂闂翠负绌?璇风‘璁?);
/* 426 */             dto.setCheck(Boolean.valueOf(false));
/* 427 */             dto.setError(error.toString());
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 433 */           if (jObj.containsKey("eaa031")) {
/* 434 */             dto.setEaa031(jObj.getString("eaa031"));
/*     */           } else {
/* 436 */             error.append("鍔冲姩鍚堝悓缁撴潫鏃堕棿涓嶈兘涓虹┖,璇风‘璁?);
/* 437 */             dto.setCheck(Boolean.valueOf(false));
/* 438 */             dto.setError(error.toString());
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 444 */           if (jObj.containsKey("eac101")) {
/* 445 */             dto.setEac101(jObj.getString("eac101"));
/*     */           } else {
/* 447 */             error.append("鎵嬫満鍙风爜涓嶈兘涓虹┖,璇风‘璁?);
/* 448 */             dto.setCheck(Boolean.valueOf(false));
/* 449 */             dto.setError(error.toString());
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 455 */           if (jObj.containsKey("aac011")) {
/* 456 */             dto.setAac011(jObj.getString("aac011"));
/*     */           } else {
/* 458 */             error.append("瀛﹀巻涓嶈兘涓虹┖,璇风‘璁?);
/* 459 */             dto.setCheck(Boolean.valueOf(false));
/* 460 */             dto.setError(error.toString());
/*     */           } 
/*     */ 
/*     */           
/* 464 */           dto.setError(error.toString());
/* 465 */           dto.setCheckid(i);
/* 466 */           dto.setSno(sno);
/* 467 */           dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 468 */           batchList.add(dto); continue;
/*     */         }  break;
/*     */       }  continue;
/*     */     } 
/* 472 */     return batchList;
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
/*     */ 
/*     */   
/*     */   public Long save(PersonBatchInsureDTO dto) throws AppException {
/* 496 */     Long aaz002 = null;
/*     */     try {
/* 498 */       aaz002 = BusinessLogBS.initializeBusLog("A20052", "1");
/* 499 */     } catch (Exception e) {
/* 500 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*     */     
/* 503 */     dto.setAaz002(aaz002);
/*     */     
/* 505 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 506 */     Long aaz001 = null;
/*     */     try {
/* 508 */       aaz001 = upbs.getUnitsId(dto.getAab001());
/* 509 */     } catch (Exception exception) {}
/*     */ 
/*     */     
/* 512 */     if (aaz001 != null) {
/* 513 */       dto.setAaz001(aaz001);
/*     */     }
/* 515 */     PersonBathInsureEventBS bs = new PersonBathInsureEventBS();
/* 516 */     bs.save(dto);
/* 517 */     AuditManager.addAudit(aaz002);
/* 518 */     return aaz002;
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
/* 533 */     HBSession session = HBUtil.getHBSession();
/* 534 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 535 */     SysCal syscal = new SysCal();
/* 536 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 537 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 538 */     PersonBathInsureEventBS eventbs = new PersonBathInsureEventBS();
/* 539 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 540 */     query.setLong("aaz002", aaz002.longValue());
/* 541 */     List<Aa50> listAa50 = query.list();
/* 542 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 543 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 544 */     if (listAa50.size() <= 0) {
/* 545 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 547 */     for (int i = 0; i < listAa50.size(); i++) {
/* 548 */       Aa50 aa50 = listAa50.get(i);
/*     */       
/* 550 */       if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 551 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 552 */         Ac02DTO ac02 = new Ac02DTO();
/* 553 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 554 */         ac02.setEaz132("1");
/*     */         
/* 556 */         ac02.setAac008("1");
/* 557 */         ac02.setAae031(ac21.getAae030());
/* 558 */         list_ac02.add(ac02);
/*     */       }
/* 560 */       else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 561 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 562 */         Ac20DTO ac20 = new Ac20DTO();
/* 563 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 564 */         ac20.setEaz132("1");
/* 565 */         ac20.setAac031("1");
/* 566 */         ac20.setAae031(ac22.getAae030());
/* 567 */         list_ac20.add(ac20);
/*     */       }
/* 569 */       else if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 570 */         eventbs.load(aa50.getAaz308());
/* 571 */         eventbs.audit();
/* 572 */       } else if ("AC17".equalsIgnoreCase(aa50.getAaz309())) {
/* 573 */         eventbs.load1(aa50.getAaz308());
/* 574 */         eventbs.audit1();
/* 575 */       } else if ("AC30".equalsIgnoreCase(aa50.getAaz309())) {
/* 576 */         sxbs.load(aa50.getAaz308());
/* 577 */         sxbs.audit2();
/*     */       } 
/*     */     } 
/* 580 */     bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 581 */     bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 582 */     session.flush();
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
/* 599 */       CallableStatement proc = session.connection().prepareCall(
/* 600 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 601 */       proc.setLong(1, aaz002.longValue());
/* 602 */       proc.setLong(2, syscal.getOpym().longValue());
/* 603 */       proc.setString(3, "0");
/* 604 */       proc.setString(4, aae011);
/* 605 */       proc.registerOutParameter(5, 4);
/* 606 */       proc.registerOutParameter(6, 12);
/* 607 */       proc.execute();
/* 608 */       int return_ret = proc.getInt(5);
/* 609 */       String return_msg = proc.getString(6);
/* 610 */       proc.close();
/* 611 */       if (return_ret == -1) {
/* 612 */         throw new AppException(return_msg);
/*     */       }
/* 614 */     } catch (Exception e) {
/* 615 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */ 
/*     */     
/* 619 */     DeferredContrApplyBS dcbs = new DeferredContrApplyBS();
/* 620 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/*     */     
/* 622 */     Long maxmonth = Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1));
/* 623 */     if (ppbs.getEab014(((Ac20DTO)list_ac20.get(0)).getAaz001()).equalsIgnoreCase("0")) {
/* 624 */       for (int m = 0; m < list_ac20.size(); m++) {
/* 625 */         if ((((Ac20DTO)list_ac20.get(m)).getAae140().equals("10") || ((Ac20DTO)list_ac20.get(m)).getAae140().equals("11")) && (
/* 626 */           (Ac20DTO)list_ac20.get(m)).getAae030().longValue() < syscal.getOpym().longValue()) {
/* 627 */           PropertyAlterDTO propertydto = ppbs.getPersonInfotoo(((Ac20DTO)list_ac20.get(m)).getAac001(), ((Ac20DTO)list_ac20.get(m)).getAaz001());
/* 628 */           SubsequentCollectionDTO scdto = new SubsequentCollectionDTO();
/* 629 */           String aab033 = "2";
/* 630 */           if (aab033.equals("2") || aab033.equals("6") || aab033.equals("7")) {
/* 631 */             scdto.setEaa035("1");
/*     */           } else {
/* 633 */             scdto.setEaa035("2");
/*     */           } 
/* 635 */           scdto.setAaa115("8");
/* 636 */           scdto.setAab033(aab033);
/* 637 */           scdto.setAaa121("A20065");
/* 638 */           if (propertydto.getEab014().equals("0")) {
/* 639 */             scdto.setEaz133("1");
/*     */           } else {
/* 641 */             scdto.setEaz133("2");
/*     */           } 
/* 643 */           scdto.setSno(aaz002);
/* 644 */           scdto.setParameters(((Ac20DTO)list_ac20.get(m)).getAaz159(), ((Ac20DTO)list_ac20.get(m)).getAaz157(), ((Ac20DTO)list_ac20.get(m)).getAaz001(), ((Ac20DTO)list_ac20.get(m)).getAac001(), propertydto.getAac003(), ((Ac20DTO)list_ac20.get(m)).getAae140(), ((Ac20DTO)list_ac20.get(m)).getEzd001(), ((Ac20DTO)list_ac20.get(m)).getAic020().doubleValue(), ((Ac20DTO)list_ac20.get(m)).getAic020().doubleValue(), aab033, ((Ac20DTO)list_ac20.get(m)).getAae030(), maxmonth);
/* 645 */           dcbs.save(aaz002, scdto);
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 650 */       (new DeferredContrApplyBS(aaz002)).audit((SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS());
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 655 */     int h = 0;
/* 656 */     for (int j = 0; j < list_ac20.size(); j++) {
/* 657 */       if (((Ac20DTO)list_ac20.get(j)).getAae140().substring(0, 1).equals("2")) {
/* 658 */         h = 1;
/*     */         break;
/*     */       } 
/*     */     } 
/* 662 */     if (h == 1) {
/* 663 */       Long time = Long.valueOf(String.valueOf(String.valueOf(syscal.getOpym())) + "01");
/* 664 */       List<Long> Lst = new ArrayList<Long>();
/* 665 */       for (int m = 0; m < list_ac20.size(); m++) {
/* 666 */         Long aac001 = ((Ac20DTO)list_ac20.get(m)).getAac001();
/* 667 */         if (Lst == null || Lst.isEmpty()) {
/* 668 */           Lst.add(aac001);
/* 669 */           PeopertyDTO dto_old = ppbs.getPeopertyDTO(aac001);
/* 670 */           Date aae035 = DateUtil.compactStringToDate(String.valueOf(time));
/*     */ 
/*     */           
/* 673 */           String eac070 = "0";
/* 674 */           Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 675 */           query_ac02.setLong("aac001", aac001.longValue());
/* 676 */           List<Ac02> ac02Lst = query_ac02.list();
/* 677 */           if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 678 */             Ac02 ac02 = ac02Lst.get(0);
/* 679 */             eac070 = ac02.getEac070();
/*     */           } 
/*     */           
/* 682 */           String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 683 */           if (!flag.equalsIgnoreCase("false")) {
/*     */             String akc021;
/* 685 */             Ac23 ac23 = new Ac23();
/* 686 */             ac23.setAaz308(Long.valueOf(HBUtil.getSequence("SQ_AAZ308")));
/* 687 */             ac23.setAaz002(aaz002);
/* 688 */             ac23.setAac001(aac001);
/* 689 */             ac23.setEac159(Long.valueOf(flag));
/* 690 */             ac23.setEad164("0");
/* 691 */             ac23.setAae030(syscal.getOpym());
/* 692 */             session.save(ac23);
/*     */             try {
/* 694 */               akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(1L));
/* 695 */             } catch (Exception e) {
/* 696 */               throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */             } 
/* 698 */             sxbs.audit3(aac001, akc021);
/*     */           } else {
/*     */             String akc021; try {
/* 701 */               akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 702 */             } catch (Exception e) {
/* 703 */               throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */             } 
/* 705 */             sxbs.audit3(aac001, akc021);
/*     */           } 
/*     */         } else {
/* 708 */           int n = 0;
/* 709 */           for (int i1 = 0; i1 < Lst.size(); i1++) {
/* 710 */             if (((Long)Lst.get(i1)).intValue() == aac001.intValue()) {
/* 711 */               n = 1;
/*     */               break;
/*     */             } 
/*     */           } 
/* 715 */           if (n == 0) {
/* 716 */             Lst.add(aac001);
/* 717 */             PeopertyDTO dto_old = ppbs.getPeopertyDTO(aac001);
/* 718 */             Date aae035 = DateUtil.compactStringToDate(String.valueOf(time));
/*     */ 
/*     */             
/* 721 */             String eac070 = "0";
/* 722 */             Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 723 */             query_ac02.setLong("aac001", aac001.longValue());
/* 724 */             List<Ac02> ac02Lst = query_ac02.list();
/* 725 */             if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 726 */               Ac02 ac02 = ac02Lst.get(0);
/* 727 */               eac070 = ac02.getEac070();
/*     */             } 
/*     */             
/* 730 */             String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 731 */             if (!flag.equalsIgnoreCase("false")) {
/*     */               String akc021;
/* 733 */               Ac23 ac23 = new Ac23();
/* 734 */               ac23.setAaz308(Long.valueOf(HBUtil.getSequence("SQ_AAZ308")));
/* 735 */               ac23.setAaz002(aaz002);
/* 736 */               ac23.setAac001(aac001);
/* 737 */               ac23.setEac159(Long.valueOf(flag));
/* 738 */               ac23.setEad164("0");
/* 739 */               ac23.setAae030(syscal.getOpym());
/* 740 */               session.save(ac23);
/*     */               try {
/* 742 */                 Long ai_flag = Long.valueOf(0L);
/* 743 */                 List<CheckAae140DTO> li = (new AddRegVS()).checkAae140(aac001, "20");
/* 744 */                 if (li != null) {
/* 745 */                   ai_flag = Long.valueOf(1L);
/*     */                 }
/* 747 */                 akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), ai_flag);
/* 748 */               } catch (Exception e) {
/* 749 */                 throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */               } 
/* 751 */               sxbs.audit3(aac001, akc021);
/*     */             } else {
/*     */               String akc021; try {
/* 754 */                 Long ai_flag = Long.valueOf(0L);
/* 755 */                 List<CheckAae140DTO> li = (new AddRegVS()).checkAae140(aac001, "20");
/* 756 */                 if (li != null) {
/* 757 */                   ai_flag = Long.valueOf(1L);
/*     */                 }
/* 759 */                 akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), ai_flag);
/* 760 */               } catch (Exception e) {
/* 761 */                 throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */               } 
/* 763 */               sxbs.audit3(aac001, akc021);
/*     */             } 
/*     */           } 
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
/* 778 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 779 */     Operationaudit audit = (Operationaudit)session.createQuery("from Operationaudit o where o.seno=:seno").setLong("seno", aaz002.longValue()).uniqueResult();
/* 780 */     audit.setAuopseno(Long.valueOf(OpLogManager.getOpseno()));
/* 781 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */ 
/*     */     
/* 784 */     JYDJDTO dtdto = new JYDJDTO();
/* 785 */     for (int k = 0; k < list_ac20.size(); k++) {
/* 786 */       if ("50".equals(((Ac20DTO)list_ac20.get(k)).getAae140())) {
/* 787 */         Jcc1 jcc1 = (Jcc1)session.createQuery("from Jcc1 where aaz308='" + ((Ac20DTO)list_ac20.get(k)).getAaz308() + "' and aaz157='" + ((Ac20DTO)list_ac20.get(k)).getAaz157() + "'").uniqueResult();
/* 788 */         if (jcc1 == null) {
/*     */           break;
/*     */         }
/* 791 */         Ab01 ab01 = (Ab01)session.createQuery("from Ab01 where aaz001='" + ((Ac20DTO)list_ac20.get(k)).getAaz001() + "'").uniqueResult();
/* 792 */         Ae10 ae10 = (Ae10)session.createQuery("from Ae10 where aaz001='" + ((Ac20DTO)list_ac20.get(k)).getAaz001() + "'").uniqueResult();
/* 793 */         Ac01 ac01 = (Ac01)session.createQuery("from Ac01 where aac001='" + ((Ac20DTO)list_ac20.get(k)).getAac001() + "'").uniqueResult();
/* 794 */         dtdto.setIN_AAB046(ab01.getAab030());
/* 795 */         dtdto.setIN_AAB001(ab01.getAab001());
/* 796 */         dtdto.setIN_AAB004(ae10.getAab004());
/* 797 */         dtdto.setIN_AAC001(ac01.getEac001());
/* 798 */         dtdto.setIN_AAC003(ac01.getAac003());
/* 799 */         dtdto.setIN_AAC002(ac01.getAae135());
/* 800 */         dtdto.setIN_BCC03Z(((Ac20DTO)list_ac20.get(k)).getAae030().toString());
/* 801 */         dtdto.setIN_BCC9B2("1");
/* 802 */         dtdto.setIN_AAE030(jcc1.getEaa030().toString());
/* 803 */         dtdto.setIN_AAE031(jcc1.getEaa031().toString());
/* 804 */         dtdto.setIN_AAC013("");
/* 805 */         dtdto.setIN_ACC03G("008");
/* 806 */         dtdto.setIN_ACC03F(ac01.getAae135());
/* 807 */         dtdto.setIN_AAC011("10");
/* 808 */         dtdto.setIN_AAC030(ac01.getEac101());
/* 809 */         dtdto.setIN_TMP001("浜哄憳鍙備繚鎵归噺澧炲姞");
/* 810 */         dtdto.setIN_AAE011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 811 */         dtdto.setIN_ACC7G1(((Ac20DTO)list_ac20.get(k)).getAic020().toString());
/* 812 */         dtdto.setIN_AAE041(((Ac20DTO)list_ac20.get(k)).getAae030().toString());
/* 813 */         dtdto.setIN_MODSEQ(String.valueOf(OpLogManager.getOpseno()));
/* 814 */         dtdto.setIN_AAB301("330499");
/* 815 */         JyInterfaceBS jybs = new JyInterfaceBS();
/* 816 */         jybs.setJydjdto(dtdto);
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
/* 829 */       DxInterfaceBS.plcbdx_server(aaz002);
/* 830 */     } catch (Exception e) {
/*     */       
/* 832 */       throw new AppException("浜哄憳鍙傚姞淇濊皟鐢ㄧ煭鎭帴鍙ｅけ璐?);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\batchinsure\PersonBatchInsureVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
