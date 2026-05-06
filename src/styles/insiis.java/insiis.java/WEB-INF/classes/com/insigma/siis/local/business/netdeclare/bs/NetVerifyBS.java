/*     */ package WEB.com.insigma.siis.local.business.netdeclare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ac01DTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveregEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab03;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindOrgInfoRtnDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ae18;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ae19;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetComUpdateDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetDeclarePublicBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetPersonAlterDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE10;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE11;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyEventBeanInterfaceTwo;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NetVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Ac30 ac30;
/*     */   private List<Ac31> ac31Lst;
/*  43 */   OrgArchiveregEventBS bs = new OrgArchiveregEventBS();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List getComAlterInfo(String aaz001, String cae005) throws AppException {
/*  52 */     HBSession sess = HBUtil.getHBSession();
/*  53 */     StringBuffer buff = new StringBuffer("select t.cae001,t.cae003,to_char(t.cae005,'yyyy-mm-dd'),a.aae005,a.aae006,c.aab001,b.aab004,a.aae007,a.aab016,a.aab017,a.aab001 aaz001,a.aea001 aea001銆€FROM netrep_jxv6.net_ae10@SB_NET_LINK t,netrep_jxv6.net_ab04@SB_NET_LINK a,ae10 b,ab01 c  WHERE t.cae001=a.cae001 AND a.aab001=b.aaz001 AND t.cae002='41' and t.cae006='2' and t.cae004='1' and b.aaz001=c.aaz001 ");
/*     */ 
/*     */     
/*  56 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/*  57 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/*  59 */     if (!"".equalsIgnoreCase(cae005)) {
/*  60 */       buff.append(" and to_char(t.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/*  62 */     buff.append(" order by t.cae005");
/*  63 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/*  64 */     List list = sQLQuery.list();
/*  65 */     if (list.size() <= 0) {
/*  66 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/*  68 */     return list;
/*     */   }
/*     */   
/*     */   public List getComInfo() throws AppException {
/*  72 */     HBSession sess = HBUtil.getHBSession();
/*  73 */     StringBuffer buff = new StringBuffer("select t.cae001,t.cae003,to_char(t.cae005,'yyyy-mm-dd'),a.aae005,a.aae006,c.aab001,b.aab004,a.aae007,a.aab016,a.aab017,a.aab001 aaz001,a.aea001 aea001,b.aab301銆€FROM netrep_jxv6.net_ae10@SB_NET_LINK t,netrep_jxv6.net_ab04@SB_NET_LINK a ,ae10 b,ab01 c WHERE t.cae001=a.cae001 AND a.aab001=b.aaz001 AND t.cae002='41' and t.cae006='2' and t.cae004='1' and c.aaz001=a.aab001");
/*     */ 
/*     */     
/*  76 */     buff.append(" order by t.cae005");
/*  77 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/*  78 */     List list = sQLQuery.list();
/*  79 */     if (list.size() <= 0) {
/*  80 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/*  82 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(NetComUpdateDTO dto) throws AppException {
/*  91 */     HBSession sess = HBUtil.getHBSession();
/*  92 */     NetDeclarePublicBS ndpbs = new NetDeclarePublicBS();
/*  93 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/*  94 */     for (int i = 0; i < jList.size(); i++) {
/*  95 */       JSONObject jObj = jList.getJSONObject(i);
/*  96 */       boolean checked = jObj.getBoolean("check");
/*  97 */       if (checked) {
/*  98 */         Ae18 ae18 = new Ae18();
/*  99 */         FindOrgInfoRtnDTO findOrgInfoRtnDTO = new FindOrgInfoRtnDTO();
/*     */         try {
/* 101 */           dto.setAaz308(this.bs.getAaz308(dto.getAaz002(), "AE18"));
/* 102 */         } catch (Exception e) {
/* 103 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */         } 
/* 105 */         ae18.setAaz308(dto.getAaz308());
/* 106 */         ae18.setAaa058("2");
/* 107 */         String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 108 */         Date aae036 = (new SysCal()).getSysdate();
/* 109 */         ae18.setAae011(aae011);
/* 110 */         ae18.setAae036(aae036);
/* 111 */         Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 112 */         Long aaz001 = Long.valueOf(jObj.getLong("aaz001"));
/* 113 */         String aae005 = jObj.getString("aae005");
/* 114 */         String aae006 = jObj.getString("aae006");
/* 115 */         String aae007 = jObj.getString("aae007");
/* 116 */         String aab016 = jObj.getString("aab016");
/* 117 */         String aab017 = jObj.getString("aab017");
/* 118 */         String aea001 = jObj.getString("aea001");
/* 119 */         String cae006 = "5";
/* 120 */         ndpbs.updateNet_ae02(cae001, cae006);
/* 121 */         Ae10 ae10 = (Ae10)sess.get(Ae10.class, aaz001);
/* 122 */         CopyEventBeanExtends.copy(ae10, findOrgInfoRtnDTO);
/*     */ 
/*     */         
/* 125 */         findOrgInfoRtnDTO.setAaz308(dto.getAaz308());
/* 126 */         findOrgInfoRtnDTO.setAae005(aae005);
/* 127 */         findOrgInfoRtnDTO.setAae006(aae006);
/* 128 */         findOrgInfoRtnDTO.setAae007(aae007);
/* 129 */         findOrgInfoRtnDTO.setAae004(aab016);
/* 130 */         findOrgInfoRtnDTO.setEac101(aab017);
/* 131 */         List<Ab03> li_ab03 = sess.createQuery("from Ab03 where aaz312='AEA001' and aaz001=" + aaz001).list();
/* 132 */         if (li_ab03.size() > 0) {
/* 133 */           if (aea001 != null && 
/* 134 */             !aea001.equals(((Ab03)li_ab03.get(0)).getAaz313()) && 
/* 135 */             !aea001.equals("")) {
/* 136 */             ((Ab03)li_ab03.get(0)).setAaz313(aea001);
/* 137 */             sess.update(li_ab03.get(0));
/*     */           } 
/* 139 */         } else if (aea001 != null && !aea001.equals("")) {
/* 140 */           Ab03 ab03 = new Ab03();
/* 141 */           ab03.setAaz001(aaz001);
/* 142 */           ab03.setAaz312("AEA001");
/* 143 */           ab03.setAaz313(aea001);
/* 144 */           ab03.setEab017(Long.valueOf(Long.parseLong((new StringBuilder(String.valueOf(HBUtil.getSequence("SQ_EAB017")))).toString())));
/* 145 */           sess.save(ab03);
/*     */         } 
/* 147 */         ae18.setAaz001(aaz001);
/* 148 */         sess.save(ae18);
/* 149 */         save(ae10, findOrgInfoRtnDTO);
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
/* 166 */         NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 167 */         net.setCAE006("5");
/* 168 */         net.setCAE009("瀹℃牳閫氳繃锛?);
/* 169 */         sess.update(net);
/* 170 */         NETAE11 ae11 = new NETAE11();
/* 171 */         String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 172 */         ae11.setCae001(cae001);
/* 173 */         ae11.setCae006("5");
/* 174 */         ae11.setCae007(name);
/* 175 */         ae11.setCae008(HBUtil.getSysdate());
/* 176 */         sess.save(ae11);
/* 177 */         sess.flush();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public <objecttype> void save(objecttype object, FindOrgInfoRtnDTO dto) throws AppException {
/* 188 */     HBSession sess = HBUtil.getHBSession();
/* 189 */     List<Ae19> ae19Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, object, dto, Ae19.class, (CopyEventBeanInterfaceTwo)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 199 */     if (ae19Lst.size() > 0) {
/*     */       
/* 201 */       for (int i = 0; i < ae19Lst.size(); i++) {
/* 202 */         ((Ae19)ae19Lst.get(i)).setAaz308(dto.getAaz308());
/* 203 */         ((Ae19)ae19Lst.get(i)).setAaz019(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ019"))));
/* 204 */         sess.save(ae19Lst.get(i));
/*     */       } 
/*     */     } else {
/*     */       
/* 208 */       throw new AppException("娌℃湁鍙洿鏂扮殑淇℃伅");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz308) throws AppException {
/* 216 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 219 */     Query query = sess.createQuery("from Ae18 a where a.aaz308=:aaz308");
/* 220 */     query.setLong("aaz308", aaz308.longValue());
/* 221 */     List<Ae18> ae18Lst = query.list();
/*     */     
/* 223 */     Ae10 ae10 = (Ae10)sess.get(Ae10.class, ((Ae18)ae18Lst.get(0)).getAaz001());
/* 224 */     Query ae19query = sess.createQuery("from Ae19 a where a.aaz308=:aaz308");
/* 225 */     ae19query.setLong("aaz308", aaz308.longValue());
/* 226 */     List<Ae19> ae19Lst = ae19query.list();
/*     */     
/* 228 */     ae10 = (Ae10)CopyEventBeanExtends.longitudinalsToSidelongTo(ae19Lst, ae10, "aae122", "aae124");
/* 229 */     if (ae10 != null) {
/* 230 */       sess.update(ae10);
/*     */     }
/*     */   }
/*     */   
/*     */   public List getPersonAlterInfo(String cae005) throws AppException {
/* 235 */     HBSession sess = HBUtil.getHBSession();
/* 236 */     StringBuffer buff = new StringBuffer("select t.cae001,t.cae003,to_char(t.cae005,'yyyy-mm-dd'),c.aac003,a.aae005,a.aae006,a.aac001,a.aae007,a.aae008,a.aae009 from netrep_jxv6.net_ae10@SB_NET_LINK t,netrep_jxv6.net_ac20@SB_NET_LINK a,ac01 c WHERE t.cae001=a.cae001 and a.aac001=c.aac001 AND t.cae002='42' and t.cae006='2' and t.cae004='1'");
/*     */ 
/*     */     
/* 239 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/* 240 */       buff.append(" and to_char(t.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/* 242 */     buff.append(" order by t.cae005");
/* 243 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/* 244 */     List list = sQLQuery.list();
/* 245 */     if (list.size() <= 0) {
/* 246 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/* 248 */     return list;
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
/*     */   public void onSave(NetPersonAlterDTO alterDTO) throws AppException {
/* 262 */     HBSession sess = HBUtil.getHBSession();
/* 263 */     NetDeclarePublicBS ndpbs = new NetDeclarePublicBS();
/* 264 */     JSONArray jList = JSONArray.fromObject(alterDTO.getGrid1Data());
/* 265 */     for (int i = 0; i < jList.size(); i++) {
/*     */       
/* 267 */       JSONObject jObj = jList.getJSONObject(i);
/* 268 */       boolean checked = jObj.getBoolean("check");
/* 269 */       if (checked) {
/*     */         try {
/* 271 */           alterDTO.setAaz308(this.bs.getAaz308(alterDTO.getAaz002(), "AC30"));
/* 272 */         } catch (Exception e) {
/* 273 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */         } 
/* 275 */         Long aaz308_final = alterDTO.getAaz308();
/* 276 */         PropertyAlterDTO propertyAlterDTO = new PropertyAlterDTO();
/* 277 */         Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 278 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 279 */         String aae005 = jObj.getString("aae005");
/* 280 */         String aae006 = jObj.getString("aae006");
/* 281 */         String aae007 = jObj.getString("aae007");
/* 282 */         String aae008 = jObj.getString("aae008");
/* 283 */         String aae009 = jObj.getString("aae009");
/*     */         
/* 285 */         String cae006 = "5";
/* 286 */         ndpbs.updateNet_ae02(cae001, cae006);
/* 287 */         propertyAlterDTO.setAac001(aac001);
/* 288 */         propertyAlterDTO.setAae005(aae005);
/* 289 */         propertyAlterDTO.setAae006(aae006);
/* 290 */         propertyAlterDTO.setAae007(aae007);
/* 291 */         propertyAlterDTO.setAac010(aae008);
/* 292 */         propertyAlterDTO.setEac101(aae009);
/*     */         
/* 294 */         PropertyAlterBS bs = new PropertyAlterBS();
/* 295 */         PropertyAlterDTO dto = bs.getPersonInfo(aac001);
/* 296 */         List<Ac31> ac31Lst = null;
/*     */         try {
/* 298 */           ac31Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, dto, 
/* 299 */               propertyAlterDTO, Ac31.class, 
/* 300 */               (CopyEventBeanInterfaceTwo)new Object(this, aaz308_final));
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
/*     */         }
/* 318 */         catch (Exception e) {
/* 319 */           throw new AppException("妯悜鍊兼斁鍏ヤ簨浠剁旱琛ㄥ嚭閿檣" + e.getMessage() + "}!");
/*     */         } 
/* 321 */         Ac30 ac30 = new Ac30();
/* 322 */         ac30.setAaz308(alterDTO.getAaz308());
/* 323 */         ac30.setAac001(aac001);
/* 324 */         sess.save(ac30);
/* 325 */         for (int j = 0; j < ac31Lst.size(); j++) {
/* 326 */           Ac31 ac31 = ac31Lst.get(j);
/* 327 */           if (ac31.getAaz205() != null)
/*     */           {
/*     */             
/* 330 */             sess.save(ac31);
/*     */           }
/*     */         } 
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
/* 347 */         NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 348 */         net.setCAE006("5");
/* 349 */         net.setCAE009("瀹℃牳閫氳繃锛?);
/* 350 */         sess.update(net);
/* 351 */         NETAE11 ae11 = new NETAE11();
/* 352 */         String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 353 */         ae11.setCae001(cae001);
/* 354 */         ae11.setCae006("5");
/* 355 */         ae11.setCae007(name);
/* 356 */         ae11.setCae008(HBUtil.getSysdate());
/* 357 */         sess.save(ae11);
/* 358 */         sess.flush();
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
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 371 */     Query query_ac30 = HBUtil.getHBSession().createQuery(
/* 372 */         "from Ac30 a where a.aaz308=:aaz308");
/* 373 */     query_ac30.setLong("aaz308", aaz308.longValue());
/* 374 */     this.ac30 = (Ac30)query_ac30.uniqueResult();
/* 375 */     Query query_ac31 = HBUtil.getHBSession().createQuery(
/* 376 */         "from Ac31 a where a.aaz308=:aaz308");
/* 377 */     query_ac31.setLong("aaz308", aaz308.longValue());
/* 378 */     this.ac31Lst = query_ac31.list();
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
/*     */   public void audit() throws AppException {
/* 391 */     HBSession sess = HBUtil.getHBSession();
/* 392 */     Ac01DTO ac01dto = new Ac01DTO();
/* 393 */     Long aac001 = this.ac30.getAac001();
/* 394 */     Ac01 ac01 = (Ac01)sess.get(Ac01.class, aac001);
/* 395 */     if (ac01 == null)
/* 396 */       throw new AppException("鏈壘鍒拌浜哄憳锛?); 
/* 397 */     CopyEventBeanExtends.copy(ac01, ac01dto);
/* 398 */     ac01dto = (Ac01DTO)CopyEventBeanExtends.longitudinalsToSidelongTo(this.ac31Lst, ac01dto, "aae122", "aae124");
/* 399 */     CopyEventBeanExtends.copy(ac01dto, ac01);
/* 400 */     sess.update(ac01);
/*     */   }
/*     */ 
/*     */   
/*     */   public List getPerInsuerTerminatInfo(String aac001, String aab001, String cae005) throws AppException {
/* 405 */     HBSession sess = HBUtil.getHBSession();
/* 406 */     StringBuffer buff = new StringBuffer("SELECT  DISTINCT a.cae001,b.cae003,to_char(b.cae005,'yyyy-mm-dd') cae005,c.eac001,c.aac001,c.aab001,c.aab002,c.aac002,c.aac003,c.aac157,to_char(a.aae035,'yyyy-mm-dd'),a.aae160 from netrep_jxv6.net_ac23@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,netrep_jxv6.net_ac01@SB_NET_LINK c WHERE a.cae001=b.cae001 AND a.aac001=c.aac001");
/*     */     
/* 408 */     if (aac001 != null && !"".equalsIgnoreCase(aac001)) {
/* 409 */       buff.append(" and a.aac001='" + aac001 + "'");
/*     */     }
/* 411 */     if (aab001 != null && !"".equalsIgnoreCase(aab001)) {
/* 412 */       buff.append(" and a.aab001='" + aab001 + "'");
/*     */     }
/* 414 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/* 415 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/* 417 */     buff.append(" order by cae005");
/* 418 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/* 419 */     List list = sQLQuery.list();
/* 420 */     if (list.size() <= 0) {
/* 421 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/* 423 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetComUpdateDTO dto) throws AppException {
/* 430 */     HBSession sess = HBUtil.getHBSession();
/* 431 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 432 */     for (int i = 0; i < jList.size(); i++) {
/* 433 */       JSONObject jObj = jList.getJSONObject(i);
/* 434 */       boolean checked = jObj.getBoolean("check");
/* 435 */       if (checked) {
/* 436 */         Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 437 */         String cae009 = jObj.getString("cae009");
/* 438 */         NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 439 */         net.setCAE006("6");
/* 440 */         net.setCAE009(cae009);
/* 441 */         sess.update(net);
/* 442 */         NETAE11 ae11 = new NETAE11();
/* 443 */         String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 444 */         ae11.setCae001(cae001);
/* 445 */         ae11.setCae006("6");
/* 446 */         ae11.setCae007(name);
/* 447 */         ae11.setCae008(HBUtil.getSysdate());
/* 448 */         ae11.setCae009(cae009);
/* 449 */         sess.save(ae11);
/* 450 */         sess.flush();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetPersonAlterDTO dto) throws AppException {
/* 461 */     HBSession sess = HBUtil.getHBSession();
/* 462 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 463 */     for (int i = 0; i < jList.size(); i++) {
/* 464 */       JSONObject jObj = jList.getJSONObject(i);
/* 465 */       boolean checked = jObj.getBoolean("check");
/* 466 */       if (checked) {
/* 467 */         Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 468 */         String cae009 = jObj.getString("cae009");
/* 469 */         NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 470 */         net.setCAE006("6");
/* 471 */         net.setCAE009(cae009);
/* 472 */         sess.update(net);
/* 473 */         NETAE11 ae11 = new NETAE11();
/* 474 */         String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 475 */         ae11.setCae001(cae001);
/* 476 */         ae11.setCae006("6");
/* 477 */         ae11.setCae007(name);
/* 478 */         ae11.setCae008(HBUtil.getSysdate());
/* 479 */         ae11.setCae009(cae009);
/* 480 */         sess.save(ae11);
/* 481 */         sess.flush();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netdeclare\bs\NetVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
