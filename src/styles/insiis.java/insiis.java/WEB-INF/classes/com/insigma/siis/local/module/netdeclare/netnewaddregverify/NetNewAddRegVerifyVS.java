/*     */ package WEB.com.insigma.siis.local.module.netdeclare.netnewaddregverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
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
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NetAc22;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.netdeclare.netcontinueaddverify.NetContinueAddVS;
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
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ public class NetNewAddRegVerifyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public String getAaz001(String aab001) {
/*  57 */     NetNewAddRegVerifyBS bs = new NetNewAddRegVerifyBS();
/*     */     
/*  59 */     return bs.getAaz001(aab001);
/*     */   }
/*     */   
/*     */   public List getNewAddRegInfo(String aaz001, String cae005) throws AppException {
/*  63 */     NetNewAddRegVerifyBS bs = new NetNewAddRegVerifyBS();
/*  64 */     return bs.getNewAddRegInfo(aaz001, cae005);
/*     */   }
/*     */   
/*     */   public List<NetAc22> getRegInfo(Long cae001) throws AppException {
/*  68 */     NetNewAddRegVerifyBS bs = new NetNewAddRegVerifyBS();
/*  69 */     return bs.getRegInfo(cae001);
/*     */   }
/*     */   
/*     */   public String getAab301Info(Long aaz001) throws AppException {
/*  73 */     HBSession sess = HBUtil.getHBSession();
/*  74 */     List<String> aab301 = sess.createSQLQuery("select b.aaa103 from ae10 a,aa10 b where a.aab301=b.aaa102 and b.aaa100='AAB301' and a.aaz001=" + 
/*  75 */         aaz001).list();
/*  76 */     if (aab301 != null && aab301.size() > 0) {
/*  77 */       return aab301.get(0);
/*     */     }
/*  79 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/*  84 */     NetNewAddRegVerifyBS bs = new NetNewAddRegVerifyBS();
/*  85 */     return bs.getOrganizationInfo(aaz001, cae005);
/*     */   }
/*     */   public List getOrganizationInfo2(String aaz001, String cae005, String aab301) throws AppException {
/*  88 */     HBSession sess = HBUtil.getHBSession();
/*  89 */     StringBuffer buff = new StringBuffer(
/*  90 */         "SELECT distinct a.aab001 aaz001,c.aab001,d.aab004,c.eab009,d.aab301  FROM netrep_jxv6.net_ac21@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ab01 c,ae10 d WHERE a.cae001=b.cae001 AND b.cae002='43' AND b.cae006='2' and b.cae004='1' and a.aac050='1' and c.aaz001=a.aab001 and d.aaz001=c.aaz001");
/*     */     
/*  92 */     buff.append(" and 0<(select count(1) FROM netrep_jxv6.net_ac22@SB_NET_LINK  WHERE cae001=a.cae001 and aae140<>'30') ");
/*  93 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/*  94 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/*  96 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/*  97 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/*  99 */     if (cae005 != aab301 && !"".equalsIgnoreCase(aab301)) {
/* 100 */       buff.append(" and d.aab301='" + aab301 + "'");
/*     */     }
/* 102 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/* 103 */     List list = sQLQuery.list();
/* 104 */     return list;
/*     */   }
/*     */   public List getCheck(String gridData) throws AppException {
/* 107 */     NetNewAddRegVerifyBS bs = new NetNewAddRegVerifyBS();
/* 108 */     IdCardManageBS idbs = new IdCardManageBS();
/* 109 */     PersonInsueAlterEventBS alertbs = new PersonInsueAlterEventBS();
/* 110 */     ShuXingAlterBS alert = new ShuXingAlterBS();
/* 111 */     JSONArray list = JSONArray.fromObject(gridData);
/* 112 */     List<NetNewAddReg2DTO> rtList = new ArrayList<NetNewAddReg2DTO>();
/* 113 */     boolean bool = false;
/* 114 */     if (list != null && !list.isEmpty()) {
/* 115 */       for (int i = 0; i < list.size(); i++) {
/* 116 */         JSONObject jObj = list.getJSONObject(i);
/* 117 */         String aaz001 = null;
/* 118 */         String aae135 = null;
/* 119 */         String aac011 = null;
/* 120 */         NetNewAddReg2DTO dto = new NetNewAddReg2DTO();
/* 121 */         dto.setCheck(jObj.getBoolean("check"));
/* 122 */         dto.setCae001(jObj.getString("cae001"));
/* 123 */         dto.setCae003(jObj.getString("cae003"));
/* 124 */         dto.setCae0005(jObj.getString("cae0005"));
/* 125 */         dto.setAaz001(jObj.getString("aaz001"));
/* 126 */         dto.setAab002(jObj.getString("aab002"));
/* 127 */         dto.setAab001(jObj.getString("aab001"));
/* 128 */         dto.setAab004(jObj.getString("aab004"));
/* 129 */         dto.setAac003(jObj.getString("aac003"));
/* 130 */         dto.setAac002(jObj.getString("aac002"));
/* 131 */         dto.setAac004(jObj.getString("aac004"));
/* 132 */         dto.setAac006(jObj.getString("aac006"));
/* 133 */         dto.setAac007(jObj.getString("aac007"));
/* 134 */         dto.setAac009(jObj.getString("aac009"));
/* 135 */         dto.setAac005(jObj.getString("aac005"));
/* 136 */         dto.setAae005(jObj.getString("aae005"));
/* 137 */         dto.setAae006(jObj.getString("aae006"));
/* 138 */         dto.setAac013(jObj.getString("aac013"));
/* 139 */         dto.setAac039(jObj.getString("aac039"));
/* 140 */         dto.setAae035(jObj.getString("aae035"));
/* 141 */         dto.setAae160(jObj.getString("aae160"));
/* 142 */         dto.setAae147(jObj.getString("aae147"));
/* 143 */         dto.setAac011(jObj.getString("aac011"));
/* 144 */         dto.setAac014(jObj.getString("aac014"));
/* 145 */         dto.setAac015(jObj.getString("aac015"));
/* 146 */         dto.setAac257(jObj.getString("aac257"));
/* 147 */         bool = jObj.getBoolean("check");
/* 148 */         if (bool)
/*     */         
/* 150 */         { String retmsg = (new NetContinueAddVS()).ybcbxy(Long.valueOf(0L), Long.valueOf(20L), Long.valueOf(1L), dto.getAac002());
/* 151 */           if (!"".equals(retmsg))
/* 152 */           { dto.setError(retmsg);
/* 153 */             dto.setCae009(retmsg);
/* 154 */             dto.setFlag("1");
/* 155 */             dto.setCheck(false);
/* 156 */             rtList.add(dto); }
/*     */           
/*     */           else
/*     */           
/* 160 */           { aaz001 = jObj.getString("aaz001");
/* 161 */             aae135 = jObj.getString("aac002");
/* 162 */             String idcard = idbs.checkIdCard(aae135);
/* 163 */             aac011 = jObj.getString("aac011");
/*     */             
/* 165 */             if (!idcard.equalsIgnoreCase("Error")) {
/* 166 */               String msg = bs.getCheck(aaz001, idcard);
/*     */               
/* 168 */               if (msg == "0") {
/* 169 */                 dto.setError("鍙互瀹℃牳锛?);
/* 170 */                 dto.setFlag("0");
/* 171 */                 dto.setAac002(idcard);
/* 172 */                 dto.setCae009("");
/* 173 */               } else if (msg == "1") {
/* 174 */                 dto.setError("姝や汉闇€绐楀彛鍔炵悊");
/* 175 */                 dto.setCae009("姝や汉闇€绐楀彛鍔炵悊");
/* 176 */                 dto.setCheck(false);
/* 177 */                 dto.setAac002(idcard);
/* 178 */                 dto.setFlag("1");
/* 179 */               } else if (msg == "2") {
/* 180 */                 dto.setError("鍙互瀹℃牳锛?);
/* 181 */                 dto.setAac002(idcard);
/* 182 */                 dto.setFlag("0");
/* 183 */                 dto.setCae009("");
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*     */               }
/*     */               else {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 195 */                 Long aac001 = bs.getAac001(idcard);
/* 196 */                 String mark = alert.medicalInsuranceInterrupt(aac001, "20");
/* 197 */                 if (!mark.equals("false")) {
/* 198 */                   dto.setError("鍖荤枟涓柇瓒呰繃3涓湀");
/* 199 */                   dto.setCheck(false);
/* 200 */                   dto.setAac002(idcard);
/* 201 */                   dto.setCae009("鍖荤枟涓柇瓒呰繃3涓湀");
/* 202 */                   dto.setFlag("1");
/* 203 */                 }  if (msg.equalsIgnoreCase("172255") || msg.equalsIgnoreCase("172257") || msg.equalsIgnoreCase("172258") || msg.equalsIgnoreCase("172259") || msg.equalsIgnoreCase("172260") || msg.equalsIgnoreCase("172261") || 
/* 204 */                   msg.equalsIgnoreCase("172262") || msg.equalsIgnoreCase("172263") || msg.equalsIgnoreCase("172264") || msg.equalsIgnoreCase("172265") || msg.equalsIgnoreCase("172266") || 
/* 205 */                   msg.equalsIgnoreCase("172267") || msg.equalsIgnoreCase("172268") || msg.equalsIgnoreCase("172269") || msg.equalsIgnoreCase("172270") || msg.equalsIgnoreCase("172271") || 
/* 206 */                   msg.equalsIgnoreCase("172272") || msg.equalsIgnoreCase("172273") || msg.equalsIgnoreCase("172274") || msg.equalsIgnoreCase("172275") || msg.equalsIgnoreCase("172276") || msg.equalsIgnoreCase("172277")) {
/*     */                   
/* 208 */                   dto.setError("鍐滀繚鍦ㄤ繚浜哄憳");
/* 209 */                   dto.setFlag("0");
/* 210 */                   dto.setAac002(idcard);
/* 211 */                   dto.setCae009("");
/*     */                 
/*     */                 }
/* 214 */                 else if (msg.equalsIgnoreCase("997000")) {
/* 215 */                   dto.setError("鑷皨鑱屼笟鍦ㄤ繚");
/* 216 */                   dto.setCheck(false);
/* 217 */                   dto.setAac002(idcard);
/* 218 */                   dto.setFlag("1");
/* 219 */                   dto.setCae009("鑷皨鑱屼笟鍦ㄤ繚");
/*     */                 } else {
/* 221 */                   dto.setError(String.valueOf(msg) + " 鍗曚綅鍦ㄤ繚");
/* 222 */                   dto.setCheck(false);
/* 223 */                   dto.setAac002(idcard);
/* 224 */                   dto.setFlag("1");
/* 225 */                   dto.setCae009(String.valueOf(msg) + " 鍗曚綅鍦ㄤ繚");
/*     */                 }
/*     */               
/*     */               }
/*     */             
/* 230 */             } else if (!bs.insureAgeCheck(aae135)) {
/* 231 */               dto.setError("骞撮緞涓嶇鍚堣姹?);
/* 232 */               dto.setCheck(false);
/* 233 */               dto.setFlag("1");
/* 234 */               dto.setCae009("骞撮緞涓嶇鍚堣姹?);
/*     */             } else {
/* 236 */               dto.setError("韬唤璇佹牸寮忎笉瀵?);
/* 237 */               dto.setCheck(false);
/* 238 */               dto.setCae009("韬唤璇佹牸寮忎笉瀵?);
/* 239 */               dto.setFlag("1");
/*     */             } 
/*     */             
/* 242 */             String tempInsurance = CheckInsurance(Long.valueOf(dto.getCae001()));
/*     */             
/* 244 */             if (!tempInsurance.equals("")) {
/* 245 */               dto.setError(tempInsurance);
/* 246 */               dto.setCheck(false);
/* 247 */               dto.setCae009(tempInsurance);
/* 248 */               dto.setFlag("1");
/*     */             } 
/* 250 */             if (checkAac003(idcard, dto.getAac003()).booleanValue()) {
/* 251 */               dto.setError("浜哄憳濮撳悕鏈夎!");
/* 252 */               dto.setFlag("1");
/* 253 */               dto.setAac002(idcard);
/* 254 */               dto.setCae009("浜哄憳濮撳悕鏈夎!");
/*     */             } 
/* 256 */             if (!"null".equals(aac011) && aac011 != null && (aac011.getBytes()).length > 3) {
/* 257 */               dto.setError("瀛﹀巻鏍煎紡涓嶅");
/* 258 */               dto.setCheck(false);
/* 259 */               dto.setCae009("瀛﹀巻鏍煎紡涓嶅");
/* 260 */               dto.setFlag("1");
/*     */             } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 268 */             rtList.add(dto); }  } else { dto.setError(""); dto.setFlag(""); dto.setCae009(""); rtList.add(dto); }
/*     */       
/*     */       } 
/*     */     }
/* 272 */     return rtList;
/*     */   }
/*     */   public Boolean checkAac003(String aae135, String aac003) {
/* 275 */     HBSession sess = HBUtil.getHBSession();
/* 276 */     List<Ac01> li = sess.createQuery("from Ac01 where aae135='" + aae135 + "'").list();
/* 277 */     if (li.size() <= 0 || li.isEmpty()) {
/* 278 */       return Boolean.valueOf(false);
/*     */     }
/* 280 */     if (((Ac01)li.get(0)).getAac003() == null || !((Ac01)li.get(0)).getAac003().equals(aac003)) {
/* 281 */       return Boolean.valueOf(true);
/*     */     }
/* 283 */     return Boolean.valueOf(false);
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
/*     */   public void save(NetNewAddRegDTO dto) throws AppException {
/* 295 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 296 */     logDto.setAaa121("A40003");
/* 297 */     Long aaz002 = null;
/*     */     try {
/* 299 */       aaz002 = BusinessLogBS.initializeBusLog("A40003", "1");
/* 300 */     } catch (Exception e) {
/* 301 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 303 */     dto.setAaz002(aaz002);
/* 304 */     NetNewAddRegVerifyBS bs = new NetNewAddRegVerifyBS();
/* 305 */     bs.save(dto);
/* 306 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 310 */     HBSession session = HBUtil.getHBSession();
/* 311 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 312 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 313 */     query.setLong("aaz002", aaz002.longValue());
/* 314 */     List<Aa50> listAa50 = query.list();
/* 315 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 316 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 317 */     if (listAa50.size() <= 0) {
/* 318 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 320 */     for (int i = 0; i < listAa50.size(); i++) {
/* 321 */       Aa50 aa50 = listAa50.get(i);
/* 322 */       if ("AC17".equalsIgnoreCase(aa50.getAaz309())) {
/* 323 */         NetNewAddRegVerifyBS verifybs = new NetNewAddRegVerifyBS();
/* 324 */         verifybs.load(aa50.getAaz308());
/* 325 */         verifybs.audit();
/*     */       
/*     */       }
/* 328 */       else if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 329 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 330 */         Ac02DTO ac02 = new Ac02DTO();
/* 331 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 332 */         ac02.setEaz132("1");
/*     */         
/* 334 */         ac02.setAac008("1");
/* 335 */         ac02.setAae031(ac21.getAae030());
/* 336 */         list_ac02.add(ac02);
/*     */       }
/* 338 */       else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 339 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 340 */         Ac20DTO ac20 = new Ac20DTO();
/* 341 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 342 */         ac20.setEaz132("1");
/* 343 */         ac20.setAac031("1");
/* 344 */         ac20.setAae031(ac22.getAae030());
/* 345 */         list_ac20.add(ac20);
/*     */       } 
/*     */     } 
/* 348 */     bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 349 */     bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 350 */     session.flush();
/*     */     
/* 352 */     SysCal syscal = new SysCal();
/* 353 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*     */     try {
/* 355 */       CallableStatement proc = session.connection().prepareCall(
/* 356 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 357 */       proc.setLong(1, aaz002.longValue());
/* 358 */       proc.setLong(2, syscal.getOpym().longValue());
/* 359 */       proc.setString(3, "0");
/* 360 */       proc.setString(4, aae011);
/* 361 */       proc.registerOutParameter(5, 4);
/* 362 */       proc.registerOutParameter(6, 12);
/* 363 */       proc.execute();
/* 364 */       int return_ret = proc.getInt(5);
/* 365 */       String return_msg = proc.getString(6);
/* 366 */       proc.close();
/* 367 */       if (return_ret == -1) {
/* 368 */         throw new AppException(return_msg);
/*     */       }
/* 370 */     } catch (Exception e) {
/* 371 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/* 373 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/*     */     
/* 375 */     PropertyAlterDTO propertydto = ppbs.getPersonInfotoo(((Ac20DTO)list_ac20.get(0)).getAac001(), ((Ac20DTO)list_ac20.get(0)).getAaz001());
/* 376 */     DeferredContrApplyBS dcbs = new DeferredContrApplyBS();
/* 377 */     Long begin_bj = Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1));
/*     */     
/* 379 */     if (propertydto.getEab014().equals("0")) {
/* 380 */       for (int k = 0; k < list_ac20.size(); k++) {
/* 381 */         if (((Ac20DTO)list_ac20.get(k)).getAae140().equals("10") && (
/* 382 */           (Ac20DTO)list_ac20.get(k)).getAae030().longValue() == begin_bj.longValue()) {
/* 383 */           SubsequentCollectionDTO scdto = new SubsequentCollectionDTO();
/* 384 */           scdto.setEaa035("1");
/* 385 */           scdto.setAaa115("8");
/* 386 */           scdto.setAab033("2");
/* 387 */           scdto.setAaa121("A20107");
/* 388 */           if (propertydto.getEab014().equals("0")) {
/* 389 */             scdto.setEaz133("1");
/*     */           } else {
/* 391 */             scdto.setEaz133("2");
/*     */           } 
/* 393 */           scdto.setSno(aaz002);
/* 394 */           scdto.setParameters(((Ac20DTO)list_ac20.get(k)).getAaz159(), ((Ac20DTO)list_ac20.get(k)).getAaz157(), ((Ac20DTO)list_ac20.get(k)).getAaz001(), ((Ac20DTO)list_ac20.get(k)).getAac001(), propertydto.getAac003(), ((Ac20DTO)list_ac20.get(k)).getAae140(), ((Ac20DTO)list_ac20.get(k)).getEzd001(), ((Ac20DTO)list_ac20.get(k)).getAic020().doubleValue(), ((Ac20DTO)list_ac20.get(k)).getAic020().doubleValue(), "7", ((Ac20DTO)list_ac20.get(k)).getAae030(), begin_bj);
/* 395 */           dcbs.save(aaz002, scdto);
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 401 */     (new DeferredContrApplyBS(aaz002)).audit((SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS());
/*     */ 
/*     */ 
/*     */     
/* 405 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 406 */     int h = 0;
/* 407 */     for (int j = 0; j < list_ac20.size(); j++) {
/* 408 */       if (((Ac20DTO)list_ac20.get(j)).getAae140().substring(0, 1).equals("2")) {
/* 409 */         h = 1;
/*     */         break;
/*     */       } 
/*     */     } 
/* 413 */     if (h == 1) {
/* 414 */       Long time = Long.valueOf(String.valueOf(String.valueOf(syscal.getOpym())) + "01");
/* 415 */       List<Long> Lst = new ArrayList<Long>();
/* 416 */       for (int k = 0; k < list_ac20.size(); k++) {
/* 417 */         Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 418 */         if (Lst == null || Lst.isEmpty()) {
/* 419 */           Lst.add(aac001);
/* 420 */           PeopertyDTO dto_old = ppbs.getPeopertyDTO(aac001);
/* 421 */           Date aae035 = DateUtil.compactStringToDate(String.valueOf(time));
/*     */ 
/*     */           
/* 424 */           String eac070 = "0";
/* 425 */           Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 426 */           query_ac02.setLong("aac001", aac001.longValue());
/* 427 */           List<Ac02> ac02Lst = query_ac02.list();
/* 428 */           if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 429 */             Ac02 ac02 = ac02Lst.get(0);
/* 430 */             eac070 = ac02.getEac070();
/*     */           } 
/*     */           
/* 433 */           String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 434 */           if (!flag.equalsIgnoreCase("false")) {
/*     */             String akc021;
/* 436 */             Ac23 ac23 = new Ac23();
/* 437 */             ac23.setAaz308(Long.valueOf(HBUtil.getSequence("SQ_AAZ308")));
/* 438 */             ac23.setAaz002(aaz002);
/* 439 */             ac23.setAac001(aac001);
/* 440 */             ac23.setEac159(Long.valueOf(flag));
/* 441 */             ac23.setEad164("0");
/* 442 */             ac23.setAae030(syscal.getOpym());
/* 443 */             session.save(ac23);
/*     */             try {
/* 445 */               akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(1L));
/* 446 */             } catch (Exception e) {
/* 447 */               throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */             } 
/* 449 */             sxbs.audit3(aac001, akc021);
/*     */           } else {
/*     */             String akc021; try {
/* 452 */               akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 453 */             } catch (Exception e) {
/* 454 */               throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */             } 
/* 456 */             sxbs.audit3(aac001, akc021);
/*     */           } 
/*     */         } else {
/* 459 */           int m = 0;
/* 460 */           for (int n = 0; n < Lst.size(); n++) {
/* 461 */             if (((Long)Lst.get(n)).intValue() == aac001.intValue()) {
/* 462 */               m = 1;
/*     */               break;
/*     */             } 
/*     */           } 
/* 466 */           if (m == 0) {
/* 467 */             Lst.add(aac001);
/* 468 */             PeopertyDTO dto_old = ppbs.getPeopertyDTO(aac001);
/* 469 */             Date aae035 = DateUtil.compactStringToDate(String.valueOf(time));
/*     */ 
/*     */             
/* 472 */             String eac070 = "0";
/* 473 */             Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 474 */             query_ac02.setLong("aac001", aac001.longValue());
/* 475 */             List<Ac02> ac02Lst = query_ac02.list();
/* 476 */             if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 477 */               Ac02 ac02 = ac02Lst.get(0);
/* 478 */               eac070 = ac02.getEac070();
/*     */             } 
/*     */             
/* 481 */             String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 482 */             if (!flag.equalsIgnoreCase("false")) {
/*     */               String akc021;
/* 484 */               Ac23 ac23 = new Ac23();
/* 485 */               ac23.setAaz308(Long.valueOf(HBUtil.getSequence("SQ_AAZ308")));
/* 486 */               ac23.setAaz002(aaz002);
/* 487 */               ac23.setAac001(aac001);
/* 488 */               ac23.setEac159(Long.valueOf(flag));
/* 489 */               ac23.setEad164("0");
/* 490 */               ac23.setAae030(syscal.getOpym());
/* 491 */               session.save(ac23);
/*     */               try {
/* 493 */                 akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 494 */               } catch (Exception e) {
/* 495 */                 throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */               } 
/* 497 */               sxbs.audit3(aac001, akc021);
/*     */             } else {
/*     */               String akc021; try {
/* 500 */                 akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 501 */               } catch (Exception e) {
/* 502 */                 throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */               } 
/* 504 */               sxbs.audit3(aac001, akc021);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 513 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveToNet(Long cae001) throws AppException {
/* 523 */     NetNewAddRegVerifyBS bs = new NetNewAddRegVerifyBS();
/* 524 */     bs.saveToNet(cae001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetNewAddRegDTO dto) throws AppException {
/* 533 */     NetNewAddRegVerifyBS bs = new NetNewAddRegVerifyBS();
/* 534 */     bs.saveFail(dto);
/*     */   }
/*     */   
/*     */   public String CheckInsurance(Long cae001) throws AppException {
/* 538 */     String temp1 = "";
/* 539 */     int temp2 = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 544 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "20").equals("1")) {
/* 545 */       temp1 = String.valueOf(temp1) + "鑱屽伐鍖讳繚,";
/* 546 */       temp2++;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 552 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "40").equals("1")) {
/* 553 */       temp1 = String.valueOf(temp1) + "鐢熻偛,";
/* 554 */       temp2++;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 560 */     if (temp2 > 0) {
/* 561 */       return temp1;
/*     */     }
/* 563 */     return "";
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netnewaddregverify\NetNewAddRegVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
