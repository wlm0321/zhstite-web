/*     */ package WEB.com.insigma.siis.local.module.netdeclare.netdgs;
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
/*     */ import com.insigma.siis.local.module.netdeclare.netdgs.NetDgsBS;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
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
/*     */ public class NetDgsVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List getNewAddRegInfo(String aaz001, String cae005) throws AppException {
/*  56 */     NetDgsBS bs = new NetDgsBS();
/*  57 */     return bs.getNewAddRegInfo(aaz001, cae005);
/*     */   }
/*     */   
/*     */   public List<NetAc22> getRegInfo(Long cae001) throws AppException {
/*  61 */     NetDgsBS bs = new NetDgsBS();
/*  62 */     return bs.getRegInfo(cae001);
/*     */   }
/*     */   
/*     */   public String getAab301Info(Long aaz001) throws AppException {
/*  66 */     HBSession sess = HBUtil.getHBSession();
/*  67 */     List<String> aab301 = sess.createSQLQuery("select b.aaa103 from ae10 a,aa10 b where a.aab301=b.aaa102 and b.aaa100='AAB301' and a.aaz001=" + 
/*  68 */         aaz001).list();
/*  69 */     if (aab301 != null && aab301.size() > 0) {
/*  70 */       return aab301.get(0);
/*     */     }
/*  72 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/*  77 */     NetDgsBS bs = new NetDgsBS();
/*  78 */     return bs.getOrganizationInfo(aaz001, cae005);
/*     */   }
/*     */ 
/*     */   
/*     */   public List getOrganizationInfo2(String aaz001, String cae005, String aab301) throws AppException {
/*  83 */     HBSession sess = HBUtil.getHBSession();
/*  84 */     StringBuffer buff = new StringBuffer(
/*  85 */         "SELECT distinct a.aab001 aaz001,c.aab001,d.aab004,c.eab009,d.aab301  FROM netrep_jxv6.net_ac26@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ab01 c,ae10 d WHERE a.cae001=b.cae001 AND b.cae002='52' AND b.cae006='2' and b.cae004='1' and c.aaz001=a.aab001 and d.aaz001=c.aaz001");
/*     */     
/*  87 */     buff.append(" and 0<(select count(1) FROM netrep_jxv6.net_ac22@SB_NET_LINK  WHERE cae001=a.cae001 and aae140='30') ");
/*  88 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/*  89 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/*  91 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/*  92 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/*  94 */     if (cae005 != aab301 && !"".equalsIgnoreCase(aab301)) {
/*  95 */       buff.append(" and d.aab301='" + aab301 + "'");
/*     */     }
/*  97 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/*  98 */     List list = sQLQuery.list();
/*  99 */     return list;
/*     */   }
/*     */   public List getCheck(String gridData) throws AppException {
/* 102 */     NetDgsBS bs = new NetDgsBS();
/* 103 */     IdCardManageBS idbs = new IdCardManageBS();
/* 104 */     PersonInsueAlterEventBS alertbs = new PersonInsueAlterEventBS();
/* 105 */     ShuXingAlterBS alert = new ShuXingAlterBS();
/* 106 */     JSONArray list = JSONArray.fromObject(gridData);
/* 107 */     List<NetNewAddReg2DTO> rtList = new ArrayList<NetNewAddReg2DTO>();
/* 108 */     boolean bool = false;
/* 109 */     if (list != null && !list.isEmpty()) {
/* 110 */       for (int i = 0; i < list.size(); i++) {
/* 111 */         JSONObject jObj = list.getJSONObject(i);
/* 112 */         String aaz001 = null;
/* 113 */         String aae135 = null;
/* 114 */         NetNewAddReg2DTO dto = new NetNewAddReg2DTO();
/* 115 */         dto.setCheck(jObj.getBoolean("check"));
/* 116 */         dto.setCae001(jObj.getString("cae001"));
/* 117 */         dto.setCae003(jObj.getString("cae003"));
/* 118 */         dto.setCae0005(jObj.getString("cae0005"));
/* 119 */         dto.setAaz001(jObj.getString("aaz001"));
/* 120 */         dto.setAab002(jObj.getString("aab002"));
/* 121 */         dto.setAab001(jObj.getString("aab001"));
/* 122 */         dto.setAab004(jObj.getString("aab004"));
/* 123 */         dto.setAac003(jObj.getString("aac003"));
/* 124 */         dto.setAac002(jObj.getString("aac002"));
/* 125 */         dto.setAac004(jObj.getString("aac004"));
/* 126 */         dto.setAac006(jObj.getString("aac006"));
/* 127 */         if (jObj.getString("aac007") == null || "null".equals(jObj.getString("aac007"))) {
/* 128 */           dto.setAac007("");
/*     */         } else {
/* 130 */           dto.setAac007(jObj.getString("aac007"));
/*     */         } 
/* 132 */         dto.setAac009(jObj.getString("aac009"));
/* 133 */         dto.setAac005(jObj.getString("aac005"));
/*     */         
/* 135 */         if (jObj.getString("aae005") == null || "null".equals(jObj.getString("aae005"))) {
/* 136 */           dto.setAae005("");
/*     */         } else {
/* 138 */           dto.setAae005(jObj.getString("aae005"));
/*     */         } 
/* 140 */         if (jObj.getString("aae006") == null || "null".equals(jObj.getString("aae006"))) {
/* 141 */           dto.setAae006("");
/*     */         } else {
/* 143 */           dto.setAae006(jObj.getString("aae006"));
/*     */         } 
/*     */         
/* 146 */         dto.setAac013(jObj.getString("aac013"));
/* 147 */         dto.setAac039(jObj.getString("aac039"));
/* 148 */         dto.setAae035(jObj.getString("aae035"));
/* 149 */         dto.setAae160(jObj.getString("aae160"));
/* 150 */         if (jObj.getString("aae147") == null || "null".equals(jObj.getString("aae147"))) {
/* 151 */           dto.setAae147("1");
/*     */         } else {
/* 153 */           dto.setAae147(jObj.getString("aae147"));
/*     */         } 
/*     */         
/* 156 */         dto.setAac011(jObj.getString("aac011"));
/* 157 */         if (jObj.getString("aac014") == null || "null".equals(jObj.getString("aac014"))) {
/* 158 */           dto.setAac014("");
/*     */         } else {
/* 160 */           dto.setAac014(jObj.getString("aac014"));
/*     */         } 
/*     */         
/* 163 */         if (jObj.getString("aac015") == null || "null".equals(jObj.getString("aac015"))) {
/* 164 */           dto.setAac015("");
/*     */         } else {
/* 166 */           dto.setAac015(jObj.getString("aac015"));
/*     */         } 
/*     */         
/* 169 */         if (jObj.getString("aac257") == null || "null".equals(jObj.getString("aac257"))) {
/* 170 */           dto.setAac257("");
/*     */         } else {
/* 172 */           dto.setAac257(jObj.getString("aac257"));
/*     */         } 
/*     */         
/* 175 */         bool = jObj.getBoolean("check");
/* 176 */         if (bool) {
/* 177 */           aaz001 = jObj.getString("aaz001");
/* 178 */           aae135 = jObj.getString("aac002");
/* 179 */           String idcard = idbs.checkIdCard(aae135);
/*     */           
/* 181 */           if (!idcard.equalsIgnoreCase("Error")) {
/* 182 */             String msg = bs.getCheck(aaz001, idcard);
/* 183 */             if (msg == "0") {
/* 184 */               dto.setError("鍙互瀹℃牳锛?);
/* 185 */               dto.setFlag("0");
/* 186 */               dto.setAac002(idcard);
/* 187 */               dto.setCae009("");
/*     */             } else {
/* 189 */               dto.setError("鍙互瀹℃牳锛?);
/* 190 */               dto.setFlag("1");
/* 191 */               dto.setAac002(idcard);
/* 192 */               dto.setCae009("");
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
/* 257 */           else if (!bs.insureAgeCheck(aae135)) {
/* 258 */             dto.setError("骞撮緞涓嶇鍚堣姹?);
/* 259 */             dto.setCheck(false);
/* 260 */             dto.setFlag("1");
/* 261 */             dto.setCae009("骞撮緞涓嶇鍚堣姹?);
/*     */           } else {
/* 263 */             dto.setError("韬唤璇佹牸寮忎笉瀵?);
/* 264 */             dto.setCheck(false);
/* 265 */             dto.setCae009("韬唤璇佹牸寮忎笉瀵?);
/* 266 */             dto.setFlag("1");
/*     */           } 
/*     */ 
/*     */           
/* 270 */           String tempInsurance = "";
/*     */           
/* 272 */           if (!tempInsurance.equals("")) {
/* 273 */             dto.setError(tempInsurance);
/* 274 */             dto.setCheck(false);
/* 275 */             dto.setCae009(tempInsurance);
/* 276 */             dto.setFlag("1");
/*     */           } 
/* 278 */           if (checkAac003(idcard, dto.getAac003()).booleanValue()) {
/* 279 */             dto.setError("浜哄憳濮撳悕鏈夎!");
/* 280 */             dto.setFlag("1");
/* 281 */             dto.setAac002(idcard);
/* 282 */             dto.setCae009("浜哄憳濮撳悕鏈夎!");
/*     */           } 
/*     */         } else {
/* 285 */           dto.setError("");
/* 286 */           dto.setFlag("");
/* 287 */           dto.setCae009("");
/*     */         } 
/*     */         
/* 290 */         rtList.add(dto);
/*     */       } 
/*     */     }
/*     */     
/* 294 */     return rtList;
/*     */   }
/*     */   public Boolean checkAac003(String aae135, String aac003) {
/* 297 */     HBSession sess = HBUtil.getHBSession();
/* 298 */     List<Ac01> li = sess.createQuery("from Ac01 where aae135='" + aae135 + "'").list();
/* 299 */     if (li.size() <= 0 || li.isEmpty()) {
/* 300 */       return Boolean.valueOf(false);
/*     */     }
/* 302 */     if (((Ac01)li.get(0)).getAac003() == null || !((Ac01)li.get(0)).getAac003().equals(aac003)) {
/* 303 */       return Boolean.valueOf(true);
/*     */     }
/* 305 */     return Boolean.valueOf(false);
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
/* 317 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 318 */     logDto.setAaa121("A40014");
/* 319 */     Long aaz002 = null;
/*     */     try {
/* 321 */       aaz002 = BusinessLogBS.initializeBusLog("A40014", "1");
/* 322 */     } catch (Exception e) {
/* 323 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 325 */     dto.setAaz002(aaz002);
/* 326 */     NetDgsBS bs = new NetDgsBS();
/* 327 */     bs.save(dto);
/* 328 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 332 */     HBSession session = HBUtil.getHBSession();
/* 333 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 334 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 335 */     query.setLong("aaz002", aaz002.longValue());
/* 336 */     List<Aa50> listAa50 = query.list();
/* 337 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 338 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 339 */     if (listAa50.size() <= 0) {
/* 340 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 342 */     for (int i = 0; i < listAa50.size(); i++) {
/* 343 */       Aa50 aa50 = listAa50.get(i);
/* 344 */       if ("AC17".equalsIgnoreCase(aa50.getAaz309())) {
/* 345 */         NetDgsBS verifybs = new NetDgsBS();
/* 346 */         verifybs.load(aa50.getAaz308());
/* 347 */         verifybs.audit();
/*     */       
/*     */       }
/* 350 */       else if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 351 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 352 */         Ac02DTO ac02 = new Ac02DTO();
/* 353 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 354 */         ac02.setEaz132("1");
/*     */         
/* 356 */         ac02.setAac008("1");
/* 357 */         ac02.setAae031(ac21.getAae030());
/* 358 */         list_ac02.add(ac02);
/*     */       }
/* 360 */       else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 361 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 362 */         Ac20DTO ac20 = new Ac20DTO();
/* 363 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 364 */         ac20.setEaz132("1");
/* 365 */         ac20.setAac031("1");
/* 366 */         ac20.setAae031(ac22.getAae030());
/* 367 */         list_ac20.add(ac20);
/*     */       } 
/*     */     } 
/* 370 */     bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 371 */     bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 372 */     session.flush();
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 377 */       (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/* 378 */     } catch (AppException e) {
/*     */       
/* 380 */       session.getTransaction().rollback();
/* 381 */       throw new AppException(e.toString());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveToNet(Long cae001) throws AppException {
/* 387 */     NetNewAddRegVerifyBS bs = new NetNewAddRegVerifyBS();
/* 388 */     bs.saveToNet(cae001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetNewAddRegDTO dto) throws AppException {
/* 397 */     NetNewAddRegVerifyBS bs = new NetNewAddRegVerifyBS();
/* 398 */     bs.saveFail(dto);
/*     */   }
/*     */   
/*     */   public String CheckInsurance(Long cae001) throws AppException {
/* 402 */     String temp1 = "";
/* 403 */     int temp2 = 0;
/* 404 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "10").equals("1")) {
/* 405 */       temp1 = String.valueOf(temp1) + "浼佷笟鍏昏€?";
/* 406 */       temp2++;
/*     */     } 
/* 408 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "20").equals("1")) {
/* 409 */       temp1 = String.valueOf(temp1) + "鑱屽伐鍖讳繚,";
/* 410 */       temp2++;
/*     */     } 
/* 412 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "30").equals("1")) {
/* 413 */       temp1 = String.valueOf(temp1) + "宸ヤ激,";
/* 414 */       temp2++;
/*     */     } 
/* 416 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "40").equals("1")) {
/* 417 */       temp1 = String.valueOf(temp1) + "鐢熻偛,";
/* 418 */       temp2++;
/*     */     } 
/* 420 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "50").equals("1")) {
/* 421 */       temp1 = String.valueOf(temp1) + "澶变笟,";
/* 422 */       temp2++;
/*     */     } 
/* 424 */     if (temp2 > 0) {
/* 425 */       return temp1;
/*     */     }
/* 427 */     return "";
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netdgs\NetDgsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
