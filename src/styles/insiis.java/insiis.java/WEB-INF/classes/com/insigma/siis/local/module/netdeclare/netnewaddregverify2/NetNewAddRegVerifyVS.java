/*     */ package WEB.com.insigma.siis.local.module.netdeclare.netnewaddregverify2;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.SysfunctionManager;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.sysmanager.comm.entity.Sysfunction;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsueAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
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
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredContrApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffSubsequentCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddReg2DTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddRegDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddRegVerifyBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddRegVerifyTwoBS;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NetAc22;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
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
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NetNewAddRegVerifyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List getNewAddRegInfo(String aaz001, String cae005) throws AppException {
/*  61 */     NetNewAddRegVerifyTwoBS bs = new NetNewAddRegVerifyTwoBS();
/*  62 */     return bs.getNewAddRegInfo(aaz001, cae005);
/*     */   }
/*     */   
/*     */   public List<NetAc22> getRegInfo(Long cae001) throws AppException {
/*  66 */     NetNewAddRegVerifyBS bs = new NetNewAddRegVerifyBS();
/*  67 */     return bs.getRegInfo(cae001);
/*     */   }
/*     */ 
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/*  72 */     NetNewAddRegVerifyBS bs = new NetNewAddRegVerifyBS();
/*  73 */     return bs.getOrganizationInfo(aaz001, cae005);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List getCheck(List<Object[]> list) throws AppException {
/*  81 */     NetNewAddRegVerifyBS bs = new NetNewAddRegVerifyBS();
/*  82 */     IdCardManageBS idbs = new IdCardManageBS();
/*  83 */     PersonInsueAlterEventBS alertbs = new PersonInsueAlterEventBS();
/*  84 */     ShuXingAlterBS alert = new ShuXingAlterBS();
/*     */     
/*  86 */     List<NetNewAddReg2DTO> rtList = new ArrayList<NetNewAddReg2DTO>();
/*  87 */     boolean bool = false;
/*  88 */     if (list != null && !list.isEmpty()) {
/*  89 */       int count = 0;
/*  90 */       for (int i = 0; i < list.size(); i++) {
/*     */ 
/*     */         
/*  93 */         Object[] obj = list.get(i);
/*  94 */         String aaz001 = null;
/*  95 */         String aae135 = null;
/*  96 */         NetNewAddReg2DTO dto = new NetNewAddReg2DTO();
/*  97 */         dto.setCheck(true);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 104 */         if (obj[0] != null) {
/* 105 */           dto.setCae001(obj[0].toString());
/*     */         } else {
/* 107 */           dto.setCae001("");
/*     */         } 
/* 109 */         if (obj[1] != null) {
/* 110 */           dto.setCae003(obj[1].toString());
/*     */         } else {
/* 112 */           dto.setCae003("");
/*     */         } 
/* 114 */         if (obj[2] != null) {
/* 115 */           dto.setCae0005(obj[2].toString());
/*     */         } else {
/* 117 */           dto.setCae0005("");
/*     */         } 
/* 119 */         if (obj[3] != null) {
/* 120 */           dto.setAab001(obj[3].toString());
/*     */         } else {
/* 122 */           dto.setAab001("");
/*     */         } 
/* 124 */         if (obj[4] != null) {
/* 125 */           dto.setAab004(obj[4].toString());
/*     */         } else {
/* 127 */           dto.setAab004("");
/*     */         } 
/* 129 */         if (obj[5] != null) {
/* 130 */           dto.setAab002(obj[5].toString());
/*     */         } else {
/* 132 */           dto.setAab002("");
/*     */         } 
/* 134 */         if (obj[6] != null) {
/* 135 */           dto.setAac002(obj[6].toString());
/*     */         } else {
/* 137 */           dto.setAac002("");
/*     */         } 
/* 139 */         if (obj[7] != null) {
/* 140 */           dto.setAac003(obj[7].toString());
/*     */         } else {
/* 142 */           dto.setAac003("");
/*     */         } 
/* 144 */         if (obj[8] != null) {
/* 145 */           dto.setAac004(obj[8].toString());
/*     */         } else {
/* 147 */           dto.setAac004("");
/*     */         } 
/* 149 */         if (obj[9] != null) {
/* 150 */           dto.setAac006(obj[9].toString());
/*     */         } else {
/* 152 */           dto.setAac006("");
/*     */         } 
/* 154 */         if (obj[10] != null) {
/* 155 */           dto.setAac007(obj[10].toString());
/*     */         } else {
/* 157 */           dto.setAac007("");
/*     */         } 
/* 159 */         if (obj[11] != null) {
/* 160 */           dto.setAac009(obj[11].toString());
/*     */         } else {
/* 162 */           dto.setAac009("");
/*     */         } 
/* 164 */         if (obj[12] != null) {
/* 165 */           dto.setAac005(obj[12].toString());
/*     */         } else {
/* 167 */           dto.setAac005("");
/*     */         } 
/* 169 */         if (obj[13] != null) {
/* 170 */           dto.setAae005(obj[13].toString());
/*     */         } else {
/* 172 */           dto.setAae005("");
/*     */         } 
/* 174 */         if (obj[14] != null) {
/* 175 */           dto.setAae006(obj[14].toString());
/*     */         } else {
/* 177 */           dto.setAae006("");
/*     */         } 
/* 179 */         if (obj[15] != null) {
/* 180 */           dto.setAac039(obj[15].toString());
/*     */         } else {
/* 182 */           dto.setAac039("");
/*     */         } 
/* 184 */         if (obj[16] != null) {
/* 185 */           dto.setAac013(obj[16].toString());
/*     */         } else {
/* 187 */           dto.setAac013("");
/*     */         } 
/* 189 */         if (obj[17] != null) {
/* 190 */           dto.setAae035(obj[17].toString());
/*     */         } else {
/* 192 */           dto.setAae035("");
/*     */         } 
/* 194 */         if (obj[18] != null) {
/* 195 */           dto.setAae160(obj[18].toString());
/*     */         } else {
/* 197 */           dto.setAae160("");
/*     */         } 
/* 199 */         if (obj[19] != null) {
/* 200 */           dto.setAaz001(obj[19].toString());
/*     */         } else {
/* 202 */           dto.setAaz001("");
/*     */         } 
/* 204 */         if (obj[20] != null) {
/* 205 */           dto.setAae147(obj[20].toString());
/*     */         } else {
/* 207 */           dto.setAae147("");
/*     */         } 
/*     */         
/* 210 */         bool = dto.isCheck();
/* 211 */         if (bool) {
/* 212 */           aaz001 = dto.getAaz001();
/* 213 */           aae135 = dto.getAac002();
/*     */           
/* 215 */           String idcard = idbs.checkIdCard(aae135);
/* 216 */           if (!idcard.equalsIgnoreCase("Error")) {
/*     */ 
/*     */             
/* 219 */             if ("1".equals(dto.getAae147().trim())) {
/* 220 */               dto.setError("鍏昏€佽ˉ缂翠汉鍛?);
/* 221 */               dto.setCae009("鍏昏€佽ˉ缂翠汉鍛?);
/* 222 */               dto.setCheck(false);
/*     */             } 
/*     */ 
/*     */             
/* 226 */             String msg = bs.getCheck(aaz001, idcard);
/* 227 */             if (msg == "0") {
/* 228 */               dto.setError("鍙互瀹℃牳锛?);
/* 229 */               dto.setFlag("0");
/* 230 */               dto.setAac002(idcard);
/* 231 */               dto.setCae009("");
/* 232 */             } else if (msg == "1") {
/* 233 */               dto.setError("姝や汉闇€绐楀彛鍔炵悊");
/* 234 */               dto.setCae009("姝や汉闇€绐楀彛鍔炵悊");
/* 235 */               dto.setCheck(false);
/* 236 */               dto.setAac002(idcard);
/* 237 */               dto.setFlag("1");
/* 238 */             } else if (msg == "2") {
/* 239 */               dto.setError("鍙互瀹℃牳锛?);
/* 240 */               dto.setAac002(idcard);
/* 241 */               dto.setFlag("0");
/* 242 */               dto.setCae009("");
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
/* 254 */               Long aac001 = bs.getAac001(idcard);
/* 255 */               String mark = alert.medicalInsuranceInterrupt(aac001, "20");
/* 256 */               if (!mark.equals("false")) {
/* 257 */                 dto.setError("鍖荤枟涓柇瓒呰繃3涓湀");
/* 258 */                 dto.setCheck(false);
/* 259 */                 dto.setAac002(idcard);
/* 260 */                 dto.setCae009("鍖荤枟涓柇瓒呰繃3涓湀");
/* 261 */                 dto.setFlag("1");
/*     */               }
/* 263 */               else if (msg.equalsIgnoreCase("997000")) {
/* 264 */                 dto.setError("鑷皨鑱屼笟鍦ㄤ繚");
/* 265 */                 dto.setCheck(false);
/* 266 */                 dto.setAac002(idcard);
/* 267 */                 dto.setFlag("1");
/* 268 */                 dto.setCae009("鑷皨鑱屼笟鍦ㄤ繚");
/*     */               } else {
/* 270 */                 dto.setError(String.valueOf(msg) + " 鍗曚綅鍦ㄤ繚");
/* 271 */                 dto.setCheck(false);
/* 272 */                 dto.setAac002(idcard);
/* 273 */                 dto.setFlag("1");
/* 274 */                 dto.setCae009(String.valueOf(msg) + " 鍗曚綅鍦ㄤ繚");
/*     */               }
/*     */             
/*     */             }
/*     */           
/* 279 */           } else if (!bs.insureAgeCheck(aae135)) {
/* 280 */             dto.setError("骞撮緞涓嶇鍚堣姹?);
/* 281 */             dto.setCheck(false);
/* 282 */             dto.setFlag("1");
/* 283 */             dto.setCae009("骞撮緞涓嶇鍚堣姹?);
/*     */           } else {
/* 285 */             dto.setError("韬唤璇佹牸寮忎笉瀵?);
/* 286 */             dto.setCheck(false);
/* 287 */             dto.setCae009("韬唤璇佹牸寮忎笉瀵?);
/* 288 */             dto.setFlag("1");
/*     */           } 
/*     */           
/* 291 */           String tempInsurance = CheckInsurance(Long.valueOf(dto.getCae001()));
/*     */           
/* 293 */           if (!tempInsurance.equals("")) {
/* 294 */             dto.setError(tempInsurance);
/* 295 */             dto.setCheck(false);
/* 296 */             dto.setCae009(tempInsurance);
/* 297 */             dto.setFlag("1");
/*     */           } 
/* 299 */           if (checkAac003(idcard, dto.getAac003()).booleanValue()) {
/* 300 */             dto.setError("浜哄憳濮撳悕鏈夎!");
/* 301 */             dto.setFlag("1");
/* 302 */             dto.setAac002(idcard);
/* 303 */             dto.setCae009("浜哄憳濮撳悕鏈夎!");
/*     */           } 
/*     */         } else {
/* 306 */           dto.setError("");
/* 307 */           dto.setFlag("");
/* 308 */           dto.setCae009("");
/*     */         } 
/* 310 */         if (dto.isCheck()) {
/* 311 */           count++;
/* 312 */           if (count > 100) {
/*     */             break;
/*     */           }
/* 315 */           rtList.add(dto);
/*     */         } 
/*     */       } 
/*     */     } 
/* 319 */     return rtList;
/*     */   }
/*     */   public Boolean checkAac003(String aae135, String aac003) {
/* 322 */     HBSession sess = HBUtil.getHBSession();
/* 323 */     List<Ac01> li = sess.createQuery("from Ac01 where aae135='" + aae135 + "'").list();
/* 324 */     if (li.size() <= 0 || li.isEmpty()) {
/* 325 */       return Boolean.valueOf(false);
/*     */     }
/* 327 */     if (((Ac01)li.get(0)).getAac003() == null || !((Ac01)li.get(0)).getAac003().equals(aac003)) {
/* 328 */       return Boolean.valueOf(true);
/*     */     }
/* 330 */     return Boolean.valueOf(false);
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
/*     */   public void save() throws AppException {
/* 343 */     List list = getNewAddRegInfo("", "");
/* 344 */     List<NetNewAddReg2DTO> list1 = getCheck(list);
/* 345 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 346 */     logDto.setAaa121("A40009");
/* 347 */     Long aaz002 = null;
/*     */     try {
/* 349 */       aaz002 = BusinessLogBS.initializeBusLog("A40009", "1");
/* 350 */     } catch (Exception e) {
/* 351 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*     */     
/* 354 */     NetNewAddRegVerifyTwoBS bs = new NetNewAddRegVerifyTwoBS();
/* 355 */     bs.save(list1, aaz002);
/* 356 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 364 */     HBSession session = HBUtil.getHBSession();
/* 365 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 366 */     Long aac001f = Long.valueOf(0L);
/* 367 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 368 */     query.setLong("aaz002", aaz002.longValue());
/* 369 */     List<Aa50> listAa50 = query.list();
/* 370 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 371 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 372 */     if (listAa50.size() <= 0) {
/* 373 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 375 */     for (int i = 0; i < listAa50.size(); i++) {
/* 376 */       Aa50 aa50 = listAa50.get(i);
/* 377 */       if ("AC17".equalsIgnoreCase(aa50.getAaz309())) {
/* 378 */         NetNewAddRegVerifyBS verifybs = new NetNewAddRegVerifyBS();
/* 379 */         verifybs.load(aa50.getAaz308());
/*     */         
/* 381 */         verifybs.audit();
/* 382 */         Sysfunction sysfun = SysfunctionManager.getModuleSysfunction();
/* 383 */         ShuXingAlterEventBS shuXingAlterEventBS = new ShuXingAlterEventBS();
/* 384 */         shuXingAlterEventBS.recodeGG10(verifybs.getAc().getAac001(), (new StringBuilder(String.valueOf(OpLogManager.getOpseno()))).toString(), sysfun.getFunctionid());
/*     */ 
/*     */       
/*     */       }
/* 388 */       else if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 389 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 390 */         Ac02DTO ac02 = new Ac02DTO();
/* 391 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 392 */         ac02.setEaz132("1");
/*     */         
/* 394 */         ac02.setAac008("1");
/* 395 */         ac02.setAae031(ac21.getAae030());
/* 396 */         list_ac02.add(ac02);
/*     */       }
/* 398 */       else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 399 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 400 */         Ac20DTO ac20 = new Ac20DTO();
/* 401 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 402 */         ac20.setEaz132("1");
/* 403 */         ac20.setAac031("1");
/* 404 */         ac20.setAae031(ac22.getAae030());
/* 405 */         list_ac20.add(ac20);
/*     */       } 
/*     */     } 
/* 408 */     bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 409 */     bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 410 */     session.flush();
/*     */     
/* 412 */     SysCal syscal = new SysCal();
/* 413 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*     */     try {
/* 415 */       CallableStatement proc = session.connection().prepareCall(
/* 416 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 417 */       proc.setLong(1, aaz002.longValue());
/* 418 */       proc.setLong(2, syscal.getOpym().longValue());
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
/* 433 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/*     */     
/* 435 */     PropertyAlterDTO propertydto = ppbs.getPersonInfotoo(((Ac20DTO)list_ac20.get(0)).getAac001(), ((Ac20DTO)list_ac20.get(0)).getAaz001());
/* 436 */     DeferredContrApplyBS dcbs = new DeferredContrApplyBS();
/* 437 */     Long begin_bj = Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1));
/*     */     
/* 439 */     if (propertydto.getEab014().equals("0")) {
/* 440 */       for (int k = 0; k < list_ac20.size(); k++) {
/* 441 */         if (((Ac20DTO)list_ac20.get(k)).getAae140().equals("10") && (
/* 442 */           (Ac20DTO)list_ac20.get(k)).getAae030().longValue() == begin_bj.longValue()) {
/* 443 */           SubsequentCollectionDTO scdto = new SubsequentCollectionDTO();
/* 444 */           scdto.setEaa035("1");
/* 445 */           scdto.setAaa115("8");
/* 446 */           scdto.setAab033("2");
/* 447 */           scdto.setAaa121("A20107");
/* 448 */           if (propertydto.getEab014().equals("0")) {
/* 449 */             scdto.setEaz133("1");
/*     */           } else {
/* 451 */             scdto.setEaz133("2");
/*     */           } 
/* 453 */           scdto.setSno(aaz002);
/* 454 */           scdto.setParameters(((Ac20DTO)list_ac20.get(k)).getAaz159(), ((Ac20DTO)list_ac20.get(k)).getAaz157(), ((Ac20DTO)list_ac20.get(k)).getAaz001(), ((Ac20DTO)list_ac20.get(k)).getAac001(), propertydto.getAac003(), ((Ac20DTO)list_ac20.get(k)).getAae140(), ((Ac20DTO)list_ac20.get(k)).getEzd001(), ((Ac20DTO)list_ac20.get(k)).getAic020().doubleValue(), ((Ac20DTO)list_ac20.get(k)).getAic020().doubleValue(), "7", ((Ac20DTO)list_ac20.get(k)).getAae030(), begin_bj);
/* 455 */           dcbs.save(aaz002, scdto);
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 461 */     (new DeferredContrApplyBS(aaz002)).audit((SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS());
/*     */ 
/*     */ 
/*     */     
/* 465 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 466 */     int h = 0;
/* 467 */     for (int j = 0; j < list_ac20.size(); j++) {
/* 468 */       if (((Ac20DTO)list_ac20.get(j)).getAae140().substring(0, 1).equals("2")) {
/* 469 */         h = 1;
/*     */         break;
/*     */       } 
/*     */     } 
/* 473 */     if (h == 1) {
/* 474 */       Long time = Long.valueOf(String.valueOf(String.valueOf(syscal.getOpym())) + "01");
/* 475 */       List<Long> Lst = new ArrayList<Long>();
/* 476 */       for (int k = 0; k < list_ac20.size(); k++) {
/* 477 */         Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 478 */         if (Lst == null || Lst.isEmpty()) {
/* 479 */           Lst.add(aac001);
/* 480 */           PeopertyDTO dto_old = ppbs.getPeopertyDTO(aac001);
/* 481 */           Date aae035 = DateUtil.compactStringToDate(String.valueOf(time));
/*     */ 
/*     */           
/* 484 */           String eac070 = "0";
/* 485 */           Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 486 */           query_ac02.setLong("aac001", aac001.longValue());
/* 487 */           List<Ac02> ac02Lst = query_ac02.list();
/* 488 */           if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 489 */             Ac02 ac02 = ac02Lst.get(0);
/* 490 */             eac070 = ac02.getEac070();
/*     */           } 
/*     */           
/* 493 */           String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 494 */           if (!flag.equalsIgnoreCase("false")) {
/*     */             String akc021;
/* 496 */             Ac23 ac23 = new Ac23();
/* 497 */             ac23.setAaz308(Long.valueOf(HBUtil.getSequence("SQ_AAZ308")));
/* 498 */             ac23.setAaz002(aaz002);
/* 499 */             ac23.setAac001(aac001);
/* 500 */             ac23.setEac159(Long.valueOf(flag));
/* 501 */             ac23.setEad164("0");
/* 502 */             ac23.setAae030(syscal.getOpym());
/* 503 */             session.save(ac23);
/*     */             try {
/* 505 */               akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(1L));
/* 506 */             } catch (Exception e) {
/* 507 */               throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */             } 
/* 509 */             sxbs.audit3(aac001, akc021);
/*     */           } else {
/*     */             String akc021; try {
/* 512 */               akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 513 */             } catch (Exception e) {
/* 514 */               throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */             } 
/* 516 */             sxbs.audit3(aac001, akc021);
/*     */           } 
/*     */         } else {
/* 519 */           int m = 0;
/* 520 */           for (int n = 0; n < Lst.size(); n++) {
/* 521 */             if (((Long)Lst.get(n)).intValue() == aac001.intValue()) {
/* 522 */               m = 1;
/*     */               break;
/*     */             } 
/*     */           } 
/* 526 */           if (m == 0) {
/* 527 */             Lst.add(aac001);
/* 528 */             PeopertyDTO dto_old = ppbs.getPeopertyDTO(aac001);
/* 529 */             Date aae035 = DateUtil.compactStringToDate(String.valueOf(time));
/*     */ 
/*     */             
/* 532 */             String eac070 = "0";
/* 533 */             Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 534 */             query_ac02.setLong("aac001", aac001.longValue());
/* 535 */             List<Ac02> ac02Lst = query_ac02.list();
/* 536 */             if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 537 */               Ac02 ac02 = ac02Lst.get(0);
/* 538 */               eac070 = ac02.getEac070();
/*     */             } 
/*     */             
/* 541 */             String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 542 */             if (!flag.equalsIgnoreCase("false")) {
/*     */               String akc021;
/* 544 */               Ac23 ac23 = new Ac23();
/* 545 */               ac23.setAaz308(Long.valueOf(HBUtil.getSequence("SQ_AAZ308")));
/* 546 */               ac23.setAaz002(aaz002);
/* 547 */               ac23.setAac001(aac001);
/* 548 */               ac23.setEac159(Long.valueOf(flag));
/* 549 */               ac23.setEad164("0");
/* 550 */               ac23.setAae030(syscal.getOpym());
/* 551 */               session.save(ac23);
/*     */               try {
/* 553 */                 akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 554 */               } catch (Exception e) {
/* 555 */                 throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */               } 
/* 557 */               sxbs.audit3(aac001, akc021);
/*     */             } else {
/*     */               String akc021; try {
/* 560 */                 akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 561 */               } catch (Exception e) {
/* 562 */                 throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */               } 
/* 564 */               sxbs.audit3(aac001, akc021);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 571 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */   
/*     */   public void saveToNet(Long cae001) throws AppException {
/* 575 */     NetNewAddRegVerifyBS bs = new NetNewAddRegVerifyBS();
/* 576 */     bs.saveToNet(cae001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetNewAddRegDTO dto) throws AppException {
/* 585 */     NetNewAddRegVerifyBS bs = new NetNewAddRegVerifyBS();
/* 586 */     bs.saveFail(dto);
/*     */   }
/*     */   
/*     */   public String CheckInsurance(Long cae001) throws AppException {
/* 590 */     String temp1 = "";
/* 591 */     int temp2 = 0;
/* 592 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "10").equals("1")) {
/* 593 */       temp1 = String.valueOf(temp1) + "浼佷笟鍏昏€?";
/* 594 */       temp2++;
/*     */     } 
/* 596 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "20").equals("1")) {
/* 597 */       temp1 = String.valueOf(temp1) + "鑱屽伐鍖讳繚,";
/* 598 */       temp2++;
/*     */     } 
/* 600 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "30").equals("1")) {
/* 601 */       temp1 = String.valueOf(temp1) + "宸ヤ激,";
/* 602 */       temp2++;
/*     */     } 
/* 604 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "40").equals("1")) {
/* 605 */       temp1 = String.valueOf(temp1) + "鐢熻偛,";
/* 606 */       temp2++;
/*     */     } 
/* 608 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "50").equals("1")) {
/* 609 */       temp1 = String.valueOf(temp1) + "澶变笟,";
/* 610 */       temp2++;
/*     */     } 
/* 612 */     if (temp2 > 0) {
/* 613 */       return temp1;
/*     */     }
/* 615 */     return "";
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netnewaddregverify2\NetNewAddRegVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
