/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.medicaremove;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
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
/*     */ import com.insigma.siis.local.common.BatchOplog;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesize.Ab02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.medicaremove.MedicareMoveBS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.medicaremove.MedicareMoveDTO;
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
/*     */ public class MedicareMoveVS
/*     */   extends VSSupport
/*     */ {
/*     */   public int checkAc39Ad10(Long aac001) throws AppException {
/*  61 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  62 */     List<Ad10> ad10Lst = bs.checkAc39Ad10(aac001);
/*  63 */     if (ad10Lst != null && !ad10Lst.isEmpty()) {
/*  64 */       if (((Ad10)ad10Lst.get(0)).getEad136().equalsIgnoreCase("0")) {
/*  65 */         return 1;
/*     */       }
/*  67 */       return 2;
/*     */     } 
/*     */     
/*  70 */     return 0;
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
/*  83 */     UnitsPublicBS upbs = new UnitsPublicBS();
/*  84 */     String flag4 = "0";
/*  85 */     List<Ac25> list1 = upbs.checkInsuPay(aac001);
/*  86 */     if (list1 != null && !list1.isEmpty()) {
/*  87 */       for (int j = 0; j < list1.size(); j++) {
/*  88 */         if (((Ac25)list1.get(j)).getAae140().equals("20")) {
/*  89 */           flag4 = "1";
/*     */         }
/*     */       } 
/*  92 */       if (flag4.equalsIgnoreCase("1")) {
/*  93 */         throw new AppException("鍖讳繚宸茬粡绉讳氦涓嶉渶瑕佸啀鍋氱Щ浜よ鏍稿疄");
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
/* 105 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 106 */     return bs.insurecheck(aaz001);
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
/* 117 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/* 118 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/* 119 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 120 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 121 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/* 122 */     JSONArray ac01List = JSONArray.fromObject(ac01Data);
/* 123 */     Long sno = Long.valueOf(HBUtil.getSequence("SQ_SNO"));
/* 124 */     for (int i = 0; i < ac01List.size(); i++) {
/* 125 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 126 */       boolean checked = jObj.getBoolean("check");
/* 127 */       if (checked) {
/* 128 */         Long aac001 = null;
/* 129 */         BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/* 130 */         if (jObj.containsKey("aac003"))
/* 131 */         { dto.setAac003(jObj.getString("aac003"));
/*     */ 
/*     */ 
/*     */           
/* 135 */           if (jObj.containsKey("aae135"))
/* 136 */           { dto.setAae135(jObj.getString("aae135"));
/*     */ 
/*     */ 
/*     */             
/* 140 */             dto.setCheck(Boolean.valueOf(true));
/* 141 */             StringBuffer error = new StringBuffer();
/* 142 */             String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 143 */             if (aae135.equalsIgnoreCase("Error"))
/* 144 */             { error.append("韬唤璇佹牸寮忎笉瀵?");
/* 145 */               dto.setCheck(Boolean.valueOf(false));
/* 146 */               dto.setError(error.toString());
/* 147 */               batchList.add(dto); }
/*     */             else
/*     */             
/* 150 */             { dto.setAae135(aae135);
/*     */ 
/*     */               
/* 153 */               List<Ac01> ac01Lst = personPublicBS.findcheckPersonInfoByIdCard(aae135);
/* 154 */               if (ac01Lst != null && !ac01Lst.isEmpty() && ac01Lst.size() > 1)
/* 155 */               { dto.setCheck(Boolean.valueOf(false));
/* 156 */                 dto.setError("浜哄憳鍩烘湰淇℃伅鐧昏瀛樺湪澶氭潯!");
/* 157 */                 batchList.add(dto); }
/*     */               
/*     */               else
/*     */               
/* 161 */               { PersonPublicDTO personPubDto = personPublicBS.findPersonInfoByIdCard(dto.getAae135());
/* 162 */                 if (personPubDto == null)
/* 163 */                 { error.append("鏁版嵁搴撲腑鏃犳浜猴紒");
/* 164 */                   dto.setCheck(Boolean.valueOf(false));
/* 165 */                   dto.setError(error.toString());
/* 166 */                   batchList.add(dto); }
/*     */                 else
/*     */                 
/* 169 */                 { aac001 = personPubDto.getAac001();
/* 170 */                   dto.setAac001(aac001);
/*     */                   
/* 172 */                   String flag4 = "0";
/* 173 */                   List<Ac25> list1 = upbs.checkInsuPay(aac001);
/* 174 */                   if (list1 != null && !list1.isEmpty()) {
/* 175 */                     for (int j = 0; j < list1.size(); j++) {
/* 176 */                       if (((Ac25)list1.get(j)).getAae140().equals("20")) {
/* 177 */                         flag4 = "1";
/*     */                       }
/*     */                     } 
/*     */                   }
/* 181 */                   if (flag4.equalsIgnoreCase("1"))
/* 182 */                   { error.append("鍖讳繚宸茬粡绉讳氦涓嶉渶瑕佸啀鍋氱Щ浜よ鏍稿疄锛?);
/* 183 */                     dto.setCheck(Boolean.valueOf(false));
/* 184 */                     dto.setError(error.toString());
/* 185 */                     batchList.add(dto);
/*     */ 
/*     */ 
/*     */                     
/*     */                      }
/*     */                   
/* 191 */                   else if (!upbs.checkyl(aac001))
/* 192 */                   { error.append("鍏昏€侀€€鑱岀姸鎬侊紒");
/* 193 */                     dto.setCheck(Boolean.valueOf(false));
/* 194 */                     dto.setError(error.toString());
/* 195 */                     dto.setAac001(aac001);
/* 196 */                     batchList.add(dto);
/*     */ 
/*     */                     
/*     */                      }
/*     */                   
/* 201 */                   else if (!upbs.checkInsure(aac001))
/* 202 */                   { error.append("鍖讳繚鍦?97233澶变笟鍖讳繚鍗曚綅鍙備繚缂磋垂锛?);
/* 203 */                     dto.setCheck(Boolean.valueOf(false));
/* 204 */                     dto.setError(error.toString());
/* 205 */                     dto.setAac001(aac001);
/* 206 */                     batchList.add(dto);
/*     */                      }
/*     */                   
/*     */                   else
/*     */                   
/*     */                   { 
/* 212 */                     List<Ad10> ad10Lst = bs.checkAc39Ad10(aac001);
/* 213 */                     if (ad10Lst != null && !ad10Lst.isEmpty()) {
/* 214 */                       if (((Ad10)ad10Lst.get(0)).getEad136().equalsIgnoreCase("0")) {
/* 215 */                         error.append("璇ヤ汉鍛樺尰淇濈Щ浜よ垂鐢ㄦ湭鍒拌处锛岃涓氬姟鍒ゆ柇鏄惁缁х画锛?);
/* 216 */                         dto.setCheck(Boolean.valueOf(false));
/*     */                       } 
/*     */                     } else {
/* 219 */                       error.append("璇ヤ汉鍛樺尰淇濈Щ浜よ垂鐢ㄦ湭娴嬬畻锛岃涓氬姟鍒ゆ柇鏄惁缁х画锛?);
/* 220 */                       dto.setCheck(Boolean.valueOf(false));
/*     */                     } 
/*     */                     
/* 223 */                     boolean flag20 = bs.queryac20_check(aac001, Long.valueOf(47578L), "20");
/* 224 */                     if (!flag20) {
/* 225 */                       error.append("璇ヤ汉鍛樼洰鍓嶅湪200221鍗曚綅鍙備繚锛岃涓氬姟鍒ゆ柇鏄惁缁х画锛?);
/* 226 */                       dto.setCheck(Boolean.valueOf(false));
/*     */                     } 
/*     */ 
/*     */ 
/*     */                     
/* 231 */                     dto.setError(error.toString());
/* 232 */                     dto.setCheckid(i);
/* 233 */                     dto.setSno(sno);
/* 234 */                     dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 235 */                     batchList.add(dto); }  }  }  }  } else { break; }  } else { break; }
/*     */       
/*     */       } 
/* 238 */     }  return batchList;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save(MedicareMoveDTO dto) throws AppException {
/* 243 */     MedicareMoveBS bs = new MedicareMoveBS();
/* 244 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 245 */     String error_aac003 = "";
/* 246 */     String error_aae135 = "";
/* 247 */     HBSession session = HBUtil.getHBSession();
/* 248 */     BatchOplog blog = new BatchOplog();
/*     */     
/* 250 */     List<BatchInsureAndTerminateDTO> list = dto.getAc01Data();
/* 251 */     if (list == null || list.isEmpty()) {
/* 252 */       BatchInsureAndTerminateDTO ac01dto1 = new BatchInsureAndTerminateDTO();
/* 253 */       ac01dto1.setAac001(dto.getAac001());
/* 254 */       ac01dto1.setAac003(dto.getAac003());
/* 255 */       ac01dto1.setAae135(dto.getAae135());
/* 256 */       list.add(ac01dto1);
/*     */     } 
/* 258 */     for (int i = 0; i < list.size(); i++) {
/* 259 */       BatchInsureAndTerminateDTO ac01dto = list.get(i);
/*     */       try {
/* 261 */         blog.begin();
/* 262 */         error_aac003 = ac01dto.getAac003();
/* 263 */         error_aae135 = ac01dto.getAae135();
/* 264 */         logDto.setAaa121(dto.getAaa121());
/* 265 */         Long aaz002 = null;
/*     */         try {
/* 267 */           aaz002 = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 268 */         } catch (Exception e) {
/* 269 */           throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */         } 
/* 271 */         dto.setAaz002(aaz002);
/* 272 */         bs.save(ac01dto, dto, blog);
/* 273 */         AuditManager.addAudit(aaz002);
/* 274 */         blog.end();
/* 275 */         session.flush();
/* 276 */       } catch (Exception e) {
/* 277 */         throw new AppException("韬唤璇侊細" + error_aae135 + ",濮撳悕锛? + 
/* 278 */             error_aac003 + ",閿欒淇℃伅锛? + e.toString());
/*     */       } 
/*     */     } 
/* 281 */     return null;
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
/* 297 */     PersonnelCollectBS pcbs = new PersonnelCollectBS();
/* 298 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 299 */     ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 300 */     SysCal syscal = new SysCal();
/* 301 */     Long aac001 = Long.valueOf(0L);
/* 302 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 303 */     HBSession session = HBUtil.getHBSession();
/* 304 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 305 */     InsurePayEventBS eventbs = new InsurePayEventBS();
/* 306 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 307 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 308 */     query.setLong("aaz002", aaz002.longValue());
/* 309 */     List<Aa50> listAa50 = query.list();
/* 310 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 311 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 312 */     if (listAa50.size() <= 0) {
/* 313 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 315 */     for (int i = 0; i < listAa50.size(); i++) {
/* 316 */       Aa50 aa50 = listAa50.get(i);
/* 317 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 318 */         eventbs.load(aa50.getAaz308());
/*     */       }
/*     */     } 
/* 321 */     eventbs.audit(aaz002);
/*     */     
/* 323 */     session.flush();
/*     */     
/* 325 */     Long aae030 = Long.valueOf(0L);
/* 326 */     for (int j = 0; j < listAa50.size(); j++) {
/* 327 */       Aa50 aa50 = listAa50.get(j);
/* 328 */       if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 329 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 330 */         Ac20DTO ac20 = new Ac20DTO();
/* 331 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 332 */         ac20.setEaz132("1");
/* 333 */         ac20.setAac031("1");
/* 334 */         ac20.setAae031(ac22.getAae030());
/* 335 */         aae030 = ac22.getAae030();
/* 336 */         list_ac20.add(ac20);
/* 337 */         eventbs.audit((Ac20)ac20);
/* 338 */         aac001 = ac20.getAac001();
/* 339 */       } else if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 340 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 341 */         Ac02DTO ac02 = new Ac02DTO();
/* 342 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 343 */         ac02.setEaz132("1");
/* 344 */         ac02.setAac008("1");
/* 345 */         ac02.setAae031(ac21.getAae030());
/* 346 */         list_ac02.add(ac02);
/*     */       } 
/*     */     } 
/* 349 */     session.flush();
/*     */ 
/*     */ 
/*     */     
/* 353 */     if (list_ac02 != null && !list_ac02.isEmpty()) {
/* 354 */       bs.insuredRelationMaintain(list_ac02, null, (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     }
/* 356 */     session.flush();
/*     */ 
/*     */     
/* 359 */     KeyAndValueDTO<Long, Long> kvdto = sxAlter.getAae030(aac001);
/* 360 */     if (((Long)kvdto.getKey()).longValue() == 0L) {
/* 361 */       kvdto.setKey(aae030);
/*     */     }
/*     */ 
/*     */     
/* 365 */     String eac070 = eventbs.getEac070(aac001, "20");
/* 366 */     PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 367 */     Long aae079 = Long.valueOf(String.valueOf(String.valueOf(kvdto.getValue())) + "01");
/* 368 */     Date aae035 = DateUtil.compactStringToDate(String.valueOf(aae079));
/*     */     
/*     */     try {
/* 371 */       akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 372 */     } catch (Exception e) {
/* 373 */       throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */     } 
/* 375 */     sxbs.audit3(aac001, akc021);
/* 376 */     session.flush();
/*     */ 
/*     */     
/*     */     try {
/* 380 */       CallableStatement proc = session.connection().prepareCall(
/* 381 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 382 */       proc.setLong(1, aaz002.longValue());
/* 383 */       proc.setLong(2, Long.valueOf(((Long)kvdto.getKey()).toString().substring(0, 6)).longValue());
/* 384 */       proc.setString(3, "0");
/* 385 */       proc.setString(4, aae011);
/* 386 */       proc.registerOutParameter(5, 4);
/* 387 */       proc.registerOutParameter(6, 12);
/* 388 */       proc.execute();
/* 389 */       int return_ret = proc.getInt(5);
/* 390 */       String return_msg = proc.getString(6);
/* 391 */       proc.close();
/* 392 */       if (return_ret == -1) {
/* 393 */         throw new AppException(return_msg);
/*     */       }
/* 395 */     } catch (Exception e) {
/* 396 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 402 */       CallableStatement proc = session.connection().prepareCall(
/* 403 */           "{call Personcalculate.p_PersonAc57(?,?,?)}");
/* 404 */       proc.setLong(1, aac001.longValue());
/* 405 */       proc.registerOutParameter(2, 4);
/* 406 */       proc.registerOutParameter(3, 12);
/* 407 */       proc.execute();
/* 408 */       int return_ret = proc.getInt(2);
/* 409 */       String return_msg = proc.getString(3);
/* 410 */       proc.close();
/* 411 */       if (return_ret == -1) {
/* 412 */         throw new AppException(return_msg);
/*     */       }
/* 414 */     } catch (Exception e) {
/* 415 */       throw new AppException("璋冪敤鐩寸鐩存帴鍒掑叆璐︽埛瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */ 
/*     */     
/* 419 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\medicaremove\MedicareMoveVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
