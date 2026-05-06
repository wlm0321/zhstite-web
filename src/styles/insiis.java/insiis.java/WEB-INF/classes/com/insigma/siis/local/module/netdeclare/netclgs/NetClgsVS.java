/*     */ package WEB.com.insigma.siis.local.module.netdeclare.netclgs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsueAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddReg2DTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddRegDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddRegVerifyBS;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NetAc22;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.netdeclare.netclgs.NetClgsBS;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ public class NetClgsVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List getNewAddRegInfo(String aaz001, String cae005) throws AppException {
/*  42 */     NetClgsBS bs = new NetClgsBS();
/*  43 */     return bs.getNewAddRegInfo(aaz001, cae005);
/*     */   }
/*     */   
/*     */   public List<NetAc22> getRegInfo(Long cae001) throws AppException {
/*  47 */     NetClgsBS bs = new NetClgsBS();
/*  48 */     return bs.getRegInfo(cae001);
/*     */   }
/*     */   
/*     */   public String getAab301Info(Long aaz001) throws AppException {
/*  52 */     HBSession sess = HBUtil.getHBSession();
/*  53 */     List<String> aab301 = sess.createSQLQuery("select b.aaa103 from ae10 a,aa10 b where a.aab301=b.aaa102 and b.aaa100='AAB301' and a.aaz001=" + 
/*  54 */         aaz001).list();
/*  55 */     if (aab301 != null && aab301.size() > 0) {
/*  56 */       return aab301.get(0);
/*     */     }
/*  58 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/*  63 */     NetClgsBS bs = new NetClgsBS();
/*  64 */     return bs.getOrganizationInfo(aaz001, cae005);
/*     */   }
/*     */ 
/*     */   
/*     */   public List getOrganizationInfo2(String aaz001, String cae005, String aab301) throws AppException {
/*  69 */     HBSession sess = HBUtil.getHBSession();
/*  70 */     StringBuffer buff = new StringBuffer(
/*  71 */         "SELECT distinct a.aab001 aaz001,c.aab001,d.aab004,c.eab009,d.aab301,a.eac066  FROM netrep_jxv6.net_ac26@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ab01 c,ae10 d WHERE a.cae001=b.cae001 AND b.cae002='53' AND b.cae006='2' and b.cae004='1' and c.aaz001=a.aab001 and d.aaz001=c.aaz001");
/*     */     
/*  73 */     buff.append(" and 0<(select count(1) FROM netrep_jxv6.net_ac22@SB_NET_LINK  WHERE cae001=a.cae001 and aae140='30') ");
/*  74 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/*  75 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/*  77 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/*  78 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/*  80 */     if (cae005 != aab301 && !"".equalsIgnoreCase(aab301)) {
/*  81 */       buff.append(" and d.aab301='" + aab301 + "'");
/*     */     }
/*  83 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/*  84 */     List list = sQLQuery.list();
/*  85 */     return list;
/*     */   }
/*     */   public List getCheck(String gridData) throws AppException {
/*  88 */     NetClgsBS bs = new NetClgsBS();
/*  89 */     IdCardManageBS idbs = new IdCardManageBS();
/*  90 */     PersonInsueAlterEventBS alertbs = new PersonInsueAlterEventBS();
/*  91 */     ShuXingAlterBS alert = new ShuXingAlterBS();
/*  92 */     JSONArray list = JSONArray.fromObject(gridData);
/*  93 */     List<NetNewAddReg2DTO> rtList = new ArrayList<NetNewAddReg2DTO>();
/*  94 */     boolean bool = false;
/*  95 */     if (list != null && !list.isEmpty()) {
/*  96 */       for (int i = 0; i < list.size(); i++) {
/*  97 */         JSONObject jObj = list.getJSONObject(i);
/*  98 */         String aaz001 = null;
/*  99 */         String aae135 = null;
/* 100 */         NetNewAddReg2DTO dto = new NetNewAddReg2DTO();
/* 101 */         dto.setCheck(jObj.getBoolean("check"));
/* 102 */         dto.setCae001(jObj.getString("cae001"));
/* 103 */         dto.setCae003(jObj.getString("cae003"));
/* 104 */         dto.setCae0005(jObj.getString("cae0005"));
/* 105 */         dto.setAaz001(jObj.getString("aaz001"));
/* 106 */         dto.setAab002(jObj.getString("aab002"));
/* 107 */         dto.setAab001(jObj.getString("aab001"));
/* 108 */         dto.setAab004(jObj.getString("aab004"));
/* 109 */         dto.setAac003(jObj.getString("aac003"));
/* 110 */         dto.setAac002(jObj.getString("aac002"));
/* 111 */         dto.setAac004(jObj.getString("aac004"));
/* 112 */         dto.setAac006(jObj.getString("aac006"));
/*     */         
/* 114 */         if (jObj.getString("aac007") == null || "null".equals(jObj.getString("aac007"))) {
/* 115 */           dto.setAac007("");
/*     */         } else {
/* 117 */           dto.setAac007(jObj.getString("aac007"));
/*     */         } 
/* 119 */         dto.setAac009(jObj.getString("aac009"));
/* 120 */         dto.setAac005(jObj.getString("aac005"));
/* 121 */         if (jObj.getString("aae005") == null || "null".equals(jObj.getString("aae005"))) {
/* 122 */           dto.setAae005("");
/*     */         } else {
/* 124 */           dto.setAae005(jObj.getString("aae005"));
/*     */         } 
/* 126 */         if (jObj.getString("aae006") == null || "null".equals(jObj.getString("aae006"))) {
/* 127 */           dto.setAae006("");
/*     */         } else {
/* 129 */           dto.setAae006(jObj.getString("aae006"));
/*     */         } 
/*     */ 
/*     */         
/* 133 */         dto.setAac013(jObj.getString("aac013"));
/* 134 */         dto.setAac039(jObj.getString("aac039"));
/* 135 */         dto.setAae035(jObj.getString("aae035"));
/* 136 */         dto.setAae160(jObj.getString("aae160"));
/* 137 */         if (jObj.getString("aae147") == null || "null".equals(jObj.getString("aae147"))) {
/* 138 */           dto.setAae147("1");
/*     */         } else {
/* 140 */           dto.setAae147(jObj.getString("aae147"));
/*     */         } 
/*     */         
/* 143 */         dto.setAac011(jObj.getString("aac011"));
/*     */         
/* 145 */         if (jObj.getString("aac014") == null || "null".equals(jObj.getString("aac014"))) {
/* 146 */           dto.setAac014("");
/*     */         } else {
/* 148 */           dto.setAac014(jObj.getString("aac014"));
/*     */         } 
/*     */         
/* 151 */         if (jObj.getString("aac015") == null || "null".equals(jObj.getString("aac015"))) {
/* 152 */           dto.setAac015("");
/*     */         } else {
/* 154 */           dto.setAac015(jObj.getString("aac015"));
/*     */         } 
/*     */ 
/*     */         
/* 158 */         if (jObj.getString("aac257") == null || "null".equals(jObj.getString("aac257"))) {
/* 159 */           dto.setAac257("");
/*     */         } else {
/* 161 */           dto.setAac257(jObj.getString("aac257"));
/*     */         } 
/*     */         
/* 164 */         dto.setEac066(jObj.getString("eac066"));
/* 165 */         bool = jObj.getBoolean("check");
/* 166 */         if (bool) {
/* 167 */           aaz001 = jObj.getString("aaz001");
/* 168 */           aae135 = jObj.getString("aac002");
/* 169 */           String idcard = idbs.checkIdCard(aae135);
/*     */           
/* 171 */           if (!idcard.equalsIgnoreCase("Error")) {
/* 172 */             String msg = bs.getCheck(aaz001, idcard);
/* 173 */             if (msg == "0") {
/* 174 */               dto.setError("鍙互瀹℃牳锛?);
/* 175 */               dto.setFlag("0");
/* 176 */               dto.setAac002(idcard);
/* 177 */               dto.setCae009("");
/*     */             } else {
/* 179 */               dto.setError("鍙互瀹℃牳锛?);
/* 180 */               dto.setFlag("1");
/* 181 */               dto.setAac002(idcard);
/* 182 */               dto.setCae009("");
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
/*     */           }
/* 247 */           else if (!bs.insureAgeCheck(aae135)) {
/* 248 */             dto.setError("骞撮緞涓嶇鍚堣姹?);
/* 249 */             dto.setCheck(false);
/* 250 */             dto.setFlag("1");
/* 251 */             dto.setCae009("骞撮緞涓嶇鍚堣姹?);
/*     */           } else {
/* 253 */             dto.setError("韬唤璇佹牸寮忎笉瀵?);
/* 254 */             dto.setCheck(false);
/* 255 */             dto.setCae009("韬唤璇佹牸寮忎笉瀵?);
/* 256 */             dto.setFlag("1");
/*     */           } 
/*     */ 
/*     */           
/* 260 */           String tempInsurance = "";
/*     */           
/* 262 */           if (!tempInsurance.equals("")) {
/* 263 */             dto.setError(tempInsurance);
/* 264 */             dto.setCheck(false);
/* 265 */             dto.setCae009(tempInsurance);
/* 266 */             dto.setFlag("1");
/*     */           } 
/* 268 */           if (checkAac003(idcard, dto.getAac003()).booleanValue()) {
/* 269 */             dto.setError("浜哄憳濮撳悕鏈夎!");
/* 270 */             dto.setFlag("1");
/* 271 */             dto.setAac002(idcard);
/* 272 */             dto.setCae009("浜哄憳濮撳悕鏈夎!");
/*     */           } 
/*     */         } else {
/* 275 */           dto.setError("");
/* 276 */           dto.setFlag("");
/* 277 */           dto.setCae009("");
/*     */         } 
/*     */         
/* 280 */         rtList.add(dto);
/*     */       } 
/*     */     }
/*     */     
/* 284 */     return rtList;
/*     */   }
/*     */   public Boolean checkAac003(String aae135, String aac003) {
/* 287 */     HBSession sess = HBUtil.getHBSession();
/* 288 */     List<Ac01> li = sess.createQuery("from Ac01 where aae135='" + aae135 + "'").list();
/* 289 */     if (li.size() <= 0 || li.isEmpty()) {
/* 290 */       return Boolean.valueOf(false);
/*     */     }
/* 292 */     if (((Ac01)li.get(0)).getAac003() == null || !((Ac01)li.get(0)).getAac003().equals(aac003)) {
/* 293 */       return Boolean.valueOf(true);
/*     */     }
/* 295 */     return Boolean.valueOf(false);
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
/* 307 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 308 */     logDto.setAaa121("A40015");
/* 309 */     Long aaz002 = null;
/*     */     try {
/* 311 */       aaz002 = BusinessLogBS.initializeBusLog("A40015", "1");
/* 312 */     } catch (Exception e) {
/* 313 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 315 */     dto.setAaz002(aaz002);
/* 316 */     NetClgsBS bs = new NetClgsBS();
/* 317 */     bs.save(dto);
/* 318 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 322 */     HBSession session = HBUtil.getHBSession();
/* 323 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 324 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 325 */     query.setLong("aaz002", aaz002.longValue());
/* 326 */     List<Aa50> listAa50 = query.list();
/* 327 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 328 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 329 */     if (listAa50.size() <= 0) {
/* 330 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 332 */     for (int i = 0; i < listAa50.size(); i++) {
/* 333 */       Aa50 aa50 = listAa50.get(i);
/* 334 */       if ("AC17".equalsIgnoreCase(aa50.getAaz309())) {
/* 335 */         NetClgsBS verifybs = new NetClgsBS();
/* 336 */         verifybs.load(aa50.getAaz308());
/* 337 */         verifybs.audit();
/*     */       
/*     */       }
/* 340 */       else if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 341 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 342 */         Ac02DTO ac02 = new Ac02DTO();
/* 343 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 344 */         ac02.setEaz132("1");
/*     */         
/* 346 */         ac02.setAac008("1");
/* 347 */         ac02.setAae031(ac21.getAae030());
/* 348 */         list_ac02.add(ac02);
/*     */       }
/* 350 */       else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 351 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 352 */         Ac20DTO ac20 = new Ac20DTO();
/* 353 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 354 */         ac20.setEaz132("1");
/* 355 */         ac20.setAac031("1");
/* 356 */         ac20.setAae031(ac22.getAae030());
/* 357 */         list_ac20.add(ac20);
/*     */       } 
/*     */     } 
/* 360 */     bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 361 */     bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 362 */     session.flush();
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 367 */       (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/* 368 */     } catch (AppException e) {
/*     */       
/* 370 */       session.getTransaction().rollback();
/* 371 */       throw new AppException(e.toString());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveToNet(Long cae001) throws AppException {
/* 377 */     NetNewAddRegVerifyBS bs = new NetNewAddRegVerifyBS();
/* 378 */     bs.saveToNet(cae001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetNewAddRegDTO dto) throws AppException {
/* 387 */     NetNewAddRegVerifyBS bs = new NetNewAddRegVerifyBS();
/* 388 */     bs.saveFail(dto);
/*     */   }
/*     */   
/*     */   public String CheckInsurance(Long cae001) throws AppException {
/* 392 */     String temp1 = "";
/* 393 */     int temp2 = 0;
/* 394 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "10").equals("1")) {
/* 395 */       temp1 = String.valueOf(temp1) + "浼佷笟鍏昏€?";
/* 396 */       temp2++;
/*     */     } 
/* 398 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "20").equals("1")) {
/* 399 */       temp1 = String.valueOf(temp1) + "鑱屽伐鍖讳繚,";
/* 400 */       temp2++;
/*     */     } 
/* 402 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "30").equals("1")) {
/* 403 */       temp1 = String.valueOf(temp1) + "宸ヤ激,";
/* 404 */       temp2++;
/*     */     } 
/* 406 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "40").equals("1")) {
/* 407 */       temp1 = String.valueOf(temp1) + "鐢熻偛,";
/* 408 */       temp2++;
/*     */     } 
/* 410 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "50").equals("1")) {
/* 411 */       temp1 = String.valueOf(temp1) + "澶变笟,";
/* 412 */       temp2++;
/*     */     } 
/* 414 */     if (temp2 > 0) {
/* 415 */       return temp1;
/*     */     }
/* 417 */     return "";
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netclgs\NetClgsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
