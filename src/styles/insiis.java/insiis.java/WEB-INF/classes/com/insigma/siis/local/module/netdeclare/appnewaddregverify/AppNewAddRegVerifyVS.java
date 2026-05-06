/*     */ package WEB.com.insigma.siis.local.module.netdeclare.appnewaddregverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsueAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac23;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Sbac21app;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredContrApplyBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.AppNewAddRegVerifyBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddReg2DTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddRegDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddRegVerifyBS;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NetAc22;
/*     */ import com.insigma.siis.local.common.Tax.TaxParam;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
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
/*     */ public class AppNewAddRegVerifyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List getNewAddRegInfo(String aaz001, String cae005, String aac003, String eac001, String aae135) throws AppException {
/*  63 */     AppNewAddRegVerifyBS bs = new AppNewAddRegVerifyBS();
/*  64 */     return bs.getNewAddRegInfo(aaz001, cae005, aac003, eac001, aae135);
/*     */   }
/*     */   
/*     */   public List<NetAc22> getRegInfo(Long cae001) throws AppException {
/*  68 */     NetNewAddRegVerifyBS bs = new NetNewAddRegVerifyBS();
/*  69 */     return bs.getRegInfo(cae001);
/*     */   }
/*     */ 
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/*  74 */     AppNewAddRegVerifyBS bs = new AppNewAddRegVerifyBS();
/*  75 */     return bs.getOrganizationInfo(aaz001, cae005);
/*     */   }
/*     */   
/*     */   public List getCheck(String gridData) throws AppException {
/*  79 */     NetNewAddRegVerifyBS bs = new NetNewAddRegVerifyBS();
/*  80 */     IdCardManageBS idbs = new IdCardManageBS();
/*  81 */     PersonInsueAlterEventBS alertbs = new PersonInsueAlterEventBS();
/*  82 */     ShuXingAlterBS alert = new ShuXingAlterBS();
/*  83 */     JSONArray list = JSONArray.fromObject(gridData);
/*  84 */     List<NetNewAddReg2DTO> rtList = new ArrayList<NetNewAddReg2DTO>();
/*  85 */     boolean bool = false;
/*  86 */     if (list != null && !list.isEmpty()) {
/*  87 */       for (int i = 0; i < list.size(); i++) {
/*  88 */         JSONObject jObj = list.getJSONObject(i);
/*  89 */         String aaz001 = null;
/*  90 */         String aae135 = null;
/*  91 */         NetNewAddReg2DTO dto = new NetNewAddReg2DTO();
/*  92 */         dto.setCheck(jObj.getBoolean("check"));
/*  93 */         dto.setCae001(jObj.getString("cae001"));
/*  94 */         dto.setCae003(jObj.getString("cae003"));
/*  95 */         dto.setCae0005(jObj.getString("cae0005"));
/*  96 */         dto.setAaz001(jObj.getString("aaz001"));
/*  97 */         dto.setAab002(jObj.getString("aab002"));
/*  98 */         dto.setAab001(jObj.getString("aab001"));
/*  99 */         dto.setAab004(jObj.getString("aab004"));
/* 100 */         dto.setAac003(jObj.getString("aac003"));
/* 101 */         dto.setAac002(jObj.getString("aac002"));
/* 102 */         dto.setAac004(jObj.getString("aac004"));
/* 103 */         dto.setAac006(jObj.getString("aac006"));
/* 104 */         dto.setAac007(jObj.getString("aac007").equals("null") ? "1900101" : jObj.getString("aac007"));
/* 105 */         dto.setAac009(jObj.getString("aac009").equals("null") ? "11" : jObj.getString("aac009"));
/* 106 */         dto.setAac005(jObj.getString("aac005").equals("null") ? "01" : jObj.getString("aac005"));
/* 107 */         dto.setAae005(jObj.getString("aae005"));
/* 108 */         dto.setAae006(jObj.getString("aae006").equals("null") ? "鏃? : jObj.getString("aae006"));
/* 109 */         dto.setAac013(jObj.getString("aac013").equals("null") ? "2" : jObj.getString("aac013"));
/* 110 */         dto.setAac039(jObj.getString("aac039"));
/* 111 */         dto.setAae035(jObj.getString("aae035"));
/* 112 */         dto.setAae160(jObj.getString("aae160").equals("null") ? "浜哄憳鏂板" : jObj.getString("aae160"));
/* 113 */         dto.setAae147(jObj.getString("aae147"));
/* 114 */         dto.setAae303(jObj.getString("aae303"));
/* 115 */         dto.setAae304(jObj.getString("aae304"));
/* 116 */         dto.setEac001(jObj.getString("eac001"));
/* 117 */         bool = jObj.getBoolean("check");
/* 118 */         if (bool) {
/* 119 */           aaz001 = jObj.getString("aaz001");
/* 120 */           aae135 = jObj.getString("aac002");
/* 121 */           String idcard = idbs.checkIdCard(aae135);
/* 122 */           if (!idcard.equalsIgnoreCase("Error")) {
/* 123 */             String msg = bs.getCheck(aaz001, idcard);
/* 124 */             if (msg == "0") {
/* 125 */               dto.setError("鍙互瀹℃牳锛?);
/* 126 */               dto.setFlag("0");
/* 127 */               dto.setAac002(idcard);
/* 128 */               dto.setCae009("");
/* 129 */             } else if (msg == "1") {
/* 130 */               dto.setError("姝や汉闇€绐楀彛鍔炵悊");
/* 131 */               dto.setCae009("姝や汉闇€绐楀彛鍔炵悊");
/* 132 */               dto.setCheck(false);
/* 133 */               dto.setAac002(idcard);
/* 134 */               dto.setFlag("1");
/* 135 */             } else if (msg == "2") {
/* 136 */               dto.setError("鍙互瀹℃牳锛?);
/* 137 */               dto.setAac002(idcard);
/* 138 */               dto.setFlag("0");
/* 139 */               dto.setCae009("");
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             }
/*     */             else {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 151 */               Long aac001 = bs.getAac001(idcard);
/* 152 */               String mark = alert.medicalInsuranceInterrupt(aac001, "20");
/* 153 */               if (!mark.equals("false")) {
/* 154 */                 dto.setError("鍖荤枟涓柇瓒呰繃3涓湀");
/* 155 */                 dto.setCheck(false);
/* 156 */                 dto.setAac002(idcard);
/* 157 */                 dto.setCae009("鍖荤枟涓柇瓒呰繃3涓湀");
/* 158 */                 dto.setFlag("1");
/* 159 */               }  if (msg.equalsIgnoreCase("172255") || msg.equalsIgnoreCase("172257") || msg.equalsIgnoreCase("172258") || msg.equalsIgnoreCase("172259") || msg.equalsIgnoreCase("172260") || msg.equalsIgnoreCase("172261") || 
/* 160 */                 msg.equalsIgnoreCase("172262") || msg.equalsIgnoreCase("172263") || msg.equalsIgnoreCase("172264") || msg.equalsIgnoreCase("172265") || msg.equalsIgnoreCase("172266") || 
/* 161 */                 msg.equalsIgnoreCase("172267") || msg.equalsIgnoreCase("172268") || msg.equalsIgnoreCase("172269") || msg.equalsIgnoreCase("172270") || msg.equalsIgnoreCase("172271") || 
/* 162 */                 msg.equalsIgnoreCase("172272") || msg.equalsIgnoreCase("172273") || msg.equalsIgnoreCase("172274") || msg.equalsIgnoreCase("172275") || msg.equalsIgnoreCase("172276") || msg.equalsIgnoreCase("172277")) {
/*     */                 
/* 164 */                 dto.setError("鍐滀繚鍦ㄤ繚浜哄憳");
/* 165 */                 dto.setFlag("0");
/* 166 */                 dto.setAac002(idcard);
/* 167 */                 dto.setCae009("");
/*     */               
/*     */               }
/* 170 */               else if (msg.equalsIgnoreCase("997000")) {
/* 171 */                 dto.setError("鑷皨鑱屼笟鍦ㄤ繚");
/* 172 */                 dto.setCheck(false);
/* 173 */                 dto.setAac002(idcard);
/* 174 */                 dto.setFlag("1");
/* 175 */                 dto.setCae009("鑷皨鑱屼笟鍦ㄤ繚");
/*     */               } else {
/* 177 */                 dto.setError(String.valueOf(msg) + " 鍗曚綅鍦ㄤ繚");
/* 178 */                 dto.setCheck(false);
/* 179 */                 dto.setAac002(idcard);
/* 180 */                 dto.setFlag("1");
/* 181 */                 dto.setCae009(String.valueOf(msg) + " 鍗曚綅鍦ㄤ繚");
/*     */               }
/*     */             
/*     */             }
/*     */           
/* 186 */           } else if (!bs.insureAgeCheck(aae135)) {
/* 187 */             dto.setError("骞撮緞涓嶇鍚堣姹?);
/* 188 */             dto.setCheck(false);
/* 189 */             dto.setFlag("1");
/* 190 */             dto.setCae009("骞撮緞涓嶇鍚堣姹?);
/*     */           } else {
/* 192 */             dto.setError("韬唤璇佹牸寮忎笉瀵?);
/* 193 */             dto.setCheck(false);
/* 194 */             dto.setCae009("韬唤璇佹牸寮忎笉瀵?);
/* 195 */             dto.setFlag("1");
/*     */           } 
/*     */           
/* 198 */           String tempInsurance = CheckInsurance(Long.valueOf(dto.getCae001()));
/*     */           
/* 200 */           if (!tempInsurance.equals("")) {
/* 201 */             dto.setError(tempInsurance);
/* 202 */             dto.setCheck(false);
/* 203 */             dto.setCae009(tempInsurance);
/* 204 */             dto.setFlag("1");
/*     */           } 
/*     */         } else {
/*     */           
/* 208 */           dto.setError("");
/* 209 */           dto.setFlag("");
/* 210 */           dto.setCae009("");
/*     */         } 
/* 212 */         rtList.add(dto);
/*     */       } 
/*     */     }
/*     */     
/* 216 */     return rtList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(NetNewAddRegDTO dto) throws AppException {
/* 227 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 228 */     logDto.setAaa121("A40003");
/* 229 */     Long aaz002 = null;
/*     */     try {
/* 231 */       aaz002 = BusinessLogBS.initializeBusLog("A40003", "1");
/* 232 */     } catch (Exception e) {
/* 233 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 235 */     dto.setAaz002(aaz002);
/* 236 */     AppNewAddRegVerifyBS bs = new AppNewAddRegVerifyBS();
/* 237 */     bs.save(dto);
/* 238 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 242 */     HBSession session = HBUtil.getHBSession();
/* 243 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 244 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 245 */     query.setLong("aaz002", aaz002.longValue());
/* 246 */     List<Aa50> listAa50 = query.list();
/* 247 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 248 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 249 */     if (listAa50.size() <= 0) {
/* 250 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 252 */     for (int i = 0; i < listAa50.size(); i++) {
/* 253 */       Aa50 aa50 = listAa50.get(i);
/* 254 */       if ("AC17".equalsIgnoreCase(aa50.getAaz309())) {
/* 255 */         NetNewAddRegVerifyBS verifybs = new NetNewAddRegVerifyBS();
/* 256 */         verifybs.load(aa50.getAaz308());
/* 257 */         verifybs.audit();
/*     */       
/*     */       }
/* 260 */       else if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 261 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 262 */         Ac02DTO ac02 = new Ac02DTO();
/* 263 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 264 */         ac02.setEaz132("1");
/*     */         
/* 266 */         ac02.setAac008("1");
/* 267 */         ac02.setAae031(ac21.getAae030());
/* 268 */         list_ac02.add(ac02);
/*     */       }
/* 270 */       else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 271 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 272 */         Ac20DTO ac20 = new Ac20DTO();
/* 273 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 274 */         ac20.setEaz132("1");
/* 275 */         ac20.setAac031("1");
/* 276 */         ac20.setAae031(ac22.getAae030());
/* 277 */         list_ac20.add(ac20);
/*     */       } 
/*     */     } 
/* 280 */     bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 281 */     bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 282 */     session.flush();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 289 */     SysCal syscal = new SysCal();
/* 290 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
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
/* 311 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/*     */     
/* 313 */     PropertyAlterDTO propertydto = ppbs.getPersonInfotoo(((Ac20DTO)list_ac20.get(0)).getAac001(), ((Ac20DTO)list_ac20.get(0)).getAaz001());
/* 314 */     DeferredContrApplyBS dcbs = new DeferredContrApplyBS();
/*     */ 
/*     */     
/* 317 */     List<Ac10> list_ac10 = session.createQuery("from Ac10 where aac001='" + ((Ac20DTO)list_ac20.get(0)).getAac001() + "' and aac155='EAC151'").list();
/* 318 */     if (list_ac10.size() == 0) {
/* 319 */       Ac01 ac01 = (Ac01)session.createQuery("from Ac01 a where aac001='" + ((Ac20DTO)list_ac20.get(0)).getAac001() + "'").uniqueResult();
/* 320 */       Ac10 ac10 = new Ac10();
/* 321 */       ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 322 */       ac10.setAac001(((Ac20DTO)list_ac20.get(0)).getAac001());
/* 323 */       ac10.setAac155("EAC151");
/* 324 */       ac10.setAac156(ac01.getAae135());
/* 325 */       session.save(ac10);
/*     */     } 
/*     */     
/* 328 */     (new TaxParam()).getUnitRegs(((Ac20DTO)list_ac20.get(0)).getAac001(), aaz002, "2");
/*     */ 
/*     */ 
/*     */     
/* 332 */     for (int j = 0; j < list_ac20.size(); j++) {
/* 333 */       Sbac21app ac21app = new Sbac21app();
/* 334 */       ac21app = (Sbac21app)session.createQuery("from Sbac21app a where a.aaz002='" + aaz002 + "'").uniqueResult();
/* 335 */       if ((((Ac20DTO)list_ac20.get(j)).getAae140().equals("10") && ac21app != null) || ("20".equals(((Ac20DTO)list_ac20.get(j)).getAae140()) && ac21app != null) || ("21".equals(((Ac20DTO)list_ac20.get(j)).getAae140()) && ac21app != null)) {
/*     */         
/*     */         try {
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
/* 353 */           CallableStatement proc = session.connection().prepareCall(
/* 354 */               "{call Personcalculate_bj(?,?,?,?,?)}");
/* 355 */           proc.setLong(1, aaz002.longValue());
/* 356 */           proc.setLong(2, syscal.getOpym().longValue());
/* 357 */           proc.setString(3, ((Ac20DTO)list_ac20.get(j)).getAae140());
/* 358 */           proc.registerOutParameter(4, 4);
/* 359 */           proc.registerOutParameter(5, 12);
/* 360 */           proc.execute();
/* 361 */           int return_ret = proc.getInt(4);
/* 362 */           String return_msg = proc.getString(5);
/* 363 */           proc.close();
/* 364 */           if (return_ret == -1) {
/* 365 */             throw new AppException(return_msg);
/*     */           }
/* 367 */         } catch (Exception e) {
/* 368 */           throw new AppException("璋冪敤涓綋琛ョ即瀛樺偍杩囩▼寮傚父", e);
/*     */         } 
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 378 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 379 */     int h = 0;
/* 380 */     for (int k = 0; k < list_ac20.size(); k++) {
/* 381 */       if (((Ac20DTO)list_ac20.get(k)).getAae140().substring(0, 1).equals("2")) {
/* 382 */         h = 1;
/*     */         break;
/*     */       } 
/*     */     } 
/* 386 */     if (h == 1) {
/* 387 */       Long time = Long.valueOf(String.valueOf(String.valueOf(syscal.getOpym())) + "01");
/* 388 */       List<Long> Lst = new ArrayList<Long>();
/* 389 */       for (int m = 0; m < list_ac20.size(); m++) {
/* 390 */         Long aac001 = ((Ac20DTO)list_ac20.get(m)).getAac001();
/* 391 */         if (Lst == null || Lst.isEmpty()) {
/* 392 */           Lst.add(aac001);
/* 393 */           PeopertyDTO dto_old = ppbs.getPeopertyDTO(aac001);
/* 394 */           Date aae035 = DateUtil.compactStringToDate(String.valueOf(time));
/*     */ 
/*     */           
/* 397 */           String eac070 = "0";
/* 398 */           Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 399 */           query_ac02.setLong("aac001", aac001.longValue());
/* 400 */           List<Ac02> ac02Lst = query_ac02.list();
/* 401 */           if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 402 */             Ac02 ac02 = ac02Lst.get(0);
/* 403 */             eac070 = ac02.getEac070();
/*     */           } 
/*     */           
/* 406 */           String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 407 */           if (!flag.equalsIgnoreCase("false")) {
/*     */             String akc021;
/* 409 */             Ac23 ac23 = new Ac23();
/* 410 */             ac23.setAaz308(Long.valueOf(HBUtil.getSequence("SQ_AAZ308")));
/* 411 */             ac23.setAaz002(aaz002);
/* 412 */             ac23.setAac001(aac001);
/* 413 */             ac23.setEac159(Long.valueOf(flag));
/* 414 */             ac23.setEad164("0");
/* 415 */             ac23.setAae030(syscal.getOpym());
/* 416 */             session.save(ac23);
/*     */             try {
/* 418 */               akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(1L));
/* 419 */             } catch (Exception e) {
/* 420 */               throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */             } 
/* 422 */             sxbs.audit3(aac001, akc021);
/*     */           } else {
/*     */             String akc021; try {
/* 425 */               akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 426 */             } catch (Exception e) {
/* 427 */               throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */             } 
/* 429 */             sxbs.audit3(aac001, akc021);
/*     */           } 
/*     */         } else {
/* 432 */           int n = 0;
/* 433 */           for (int i1 = 0; i1 < Lst.size(); i1++) {
/* 434 */             if (((Long)Lst.get(i1)).intValue() == aac001.intValue()) {
/* 435 */               n = 1;
/*     */               break;
/*     */             } 
/*     */           } 
/* 439 */           if (n == 0) {
/* 440 */             Lst.add(aac001);
/* 441 */             PeopertyDTO dto_old = ppbs.getPeopertyDTO(aac001);
/* 442 */             Date aae035 = DateUtil.compactStringToDate(String.valueOf(time));
/*     */ 
/*     */             
/* 445 */             String eac070 = "0";
/* 446 */             Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 447 */             query_ac02.setLong("aac001", aac001.longValue());
/* 448 */             List<Ac02> ac02Lst = query_ac02.list();
/* 449 */             if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 450 */               Ac02 ac02 = ac02Lst.get(0);
/* 451 */               eac070 = ac02.getEac070();
/*     */             } 
/*     */             
/* 454 */             String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 455 */             if (!flag.equalsIgnoreCase("false")) {
/*     */               String akc021;
/* 457 */               Ac23 ac23 = new Ac23();
/* 458 */               ac23.setAaz308(Long.valueOf(HBUtil.getSequence("SQ_AAZ308")));
/* 459 */               ac23.setAaz002(aaz002);
/* 460 */               ac23.setAac001(aac001);
/* 461 */               ac23.setEac159(Long.valueOf(flag));
/* 462 */               ac23.setEad164("0");
/* 463 */               ac23.setAae030(syscal.getOpym());
/* 464 */               session.save(ac23);
/*     */               try {
/* 466 */                 akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 467 */               } catch (Exception e) {
/* 468 */                 throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */               } 
/* 470 */               sxbs.audit3(aac001, akc021);
/*     */             } else {
/*     */               String akc021; try {
/* 473 */                 akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 474 */               } catch (Exception e) {
/* 475 */                 throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */               } 
/* 477 */               sxbs.audit3(aac001, akc021);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveToNet(Long cae001) throws AppException {
/* 489 */     NetNewAddRegVerifyBS bs = new NetNewAddRegVerifyBS();
/* 490 */     bs.saveToNet(cae001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetNewAddRegDTO dto) throws AppException {
/* 499 */     AppNewAddRegVerifyBS bs = new AppNewAddRegVerifyBS();
/* 500 */     bs.saveFail(dto);
/*     */   }
/*     */   
/*     */   public String CheckInsurance(Long cae001) throws AppException {
/* 504 */     String temp1 = "";
/* 505 */     int temp2 = 0;
/* 506 */     if ((new AppNewAddRegVerifyBS()).CheckInsurance(cae001, "10").equals("1")) {
/* 507 */       temp1 = String.valueOf(temp1) + "浼佷笟鍏昏€?";
/* 508 */       temp2++;
/*     */     } 
/* 510 */     if ((new AppNewAddRegVerifyBS()).CheckInsurance(cae001, "20").equals("1")) {
/* 511 */       temp1 = String.valueOf(temp1) + "鑱屽伐鍖讳繚,";
/* 512 */       temp2++;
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
/* 526 */     if (temp2 > 0) {
/* 527 */       return temp1;
/*     */     }
/* 529 */     return "";
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\appnewaddregverify\AppNewAddRegVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
