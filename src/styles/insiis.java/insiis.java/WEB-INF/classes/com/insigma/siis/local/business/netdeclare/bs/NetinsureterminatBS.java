/*     */ package WEB.com.insigma.siis.local.business.netdeclare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.SysfunctionManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.sysmanager.comm.entity.Sysfunction;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveregEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation2;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.jyinterface.WSSBDY;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetAb02DTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetDeclarePublicBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetInsureTerminatDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE10;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE11;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NetAc22;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.Iterator;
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
/*     */ public class NetinsureterminatBS
/*     */   extends BSSupport
/*     */ {
/*     */   private List<Ac05> ac05List;
/*     */   private Long aaz308_all;
/*     */   private List<Long> aaz308Lst;
/*     */   
/*     */   public NetinsureterminatBS() {
/*  63 */     if (this.ac05List == null)
/*  64 */       this.ac05List = new ArrayList<Ac05>(); 
/*  65 */     if (this.aaz308Lst == null)
/*  66 */       this.aaz308Lst = new ArrayList<Long>(); 
/*     */   }
/*     */   
/*     */   public String getAaz001(String aab001) {
/*  70 */     HBSession sess = HBUtil.getHBSession();
/*  71 */     String sql = "select aaz001 from ab01 where aab001='" + aab001 + "'";
/*  72 */     String aaz001 = sess.createSQLQuery(sql).uniqueResult().toString();
/*  73 */     return aaz001;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getError(String aac001, String aaz001, String aae135) throws AppException {
/*  79 */     HBSession sess = HBUtil.getHBSession();
/*  80 */     String s = "4";
/*     */     
/*  82 */     String sql9 = "SELECT a FROM Ac02 a WHERE a.aac008='1' and eac070='2' and a.aac001=" + 
/*  83 */       aac001 + " and a.aae140 ='20'";
/*  84 */     Query query9 = sess.createQuery(sql9);
/*  85 */     List<Ac02> list9 = query9.list();
/*  86 */     if (list9.size() > 0) {
/*  87 */       s = "9";
/*     */     }
/*     */     
/*  90 */     String sql3 = "SELECT a FROM Ac20 a WHERE a.aac001=" + aac001 + 
/*  91 */       " and a.aaz001=" + aaz001;
/*  92 */     Query query3 = sess.createQuery(sql3);
/*  93 */     List<Ac20> list3 = query3.list();
/*     */     
/*  95 */     if (list3.size() <= 0) {
/*  96 */       s = "0";
/*     */     } else {
/*     */       
/*  99 */       String sql4 = "SELECT a FROM Ac01 a WHERE a.aae135='" + aae135 + 
/* 100 */         "'";
/* 101 */       Query query4 = sess.createQuery(sql4);
/* 102 */       List<Ac20> list4 = query4.list();
/* 103 */       if (list4.size() <= 1) {
/* 104 */         String sql2 = "SELECT a FROM Ac02 a WHERE a.aac008='1' and a.aac001=" + 
/* 105 */           aac001 + " and a.aae140 is not null";
/* 106 */         Query query2 = sess.createQuery(sql2);
/* 107 */         List<Ac02> list2 = query2.list();
/* 108 */         if (list2.size() <= 0) {
/* 109 */           s = "1";
/*     */         } else {
/* 111 */           String sql1 = "SELECT a FROM Ac20 a WHERE a.aac031='1' and a.aac001=" + 
/* 112 */             aac001 + 
/* 113 */             " and a.aaz001=" + 
/* 114 */             aaz001 + 
/* 115 */             " and a.aae140 is not null";
/* 116 */           Query query1 = sess.createQuery(sql1);
/* 117 */           List<Ac20> list1 = query1.list();
/* 118 */           if (list1.size() <= 0) {
/* 119 */             s = "2";
/*     */           }
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/* 125 */         s = "3";
/*     */       } 
/*     */     } 
/*     */     
/* 129 */     return s;
/*     */   }
/*     */   public String checkAae140_30(String aac001) {
/* 132 */     HBSession sess = HBUtil.getHBSession();
/* 133 */     List<Ac20> li = sess.createQuery("from Ac20 where aae140='30' and aac031='1' and eac066='130' and aac001=" + aac001).list();
/* 134 */     if (li.isEmpty() || li.size() == 0) {
/* 135 */       return null;
/*     */     }
/* 137 */     return "璇峰厛鍑忓皯璇ヤ汉鍛樼殑鍗曠嫭宸ヤ激";
/*     */   }
/*     */   
/*     */   public List getRegInfo(String aaz001, String aae135) throws AppException {
/* 141 */     SQLQuery query = 
/* 142 */       HBUtil.getHBSession()
/* 143 */       .createSQLQuery(
/* 144 */         "select a.aae140 aae140,a.aaz289 aaz289,c.aab050 aac030 FROM ac20 a,ac01 b,ac02 c WHERE c.aac001=b.aac001 and a.aaz159=c.aaz159 and a.aaz001=" + 
/*     */         
/* 146 */         aaz001 + " and b.aae135='" + 
/* 147 */         aae135 + "'");
/* 148 */     List list = query.list();
/* 149 */     List<NetAc22> Ac22Lst = new ArrayList();
/* 150 */     Iterator<Object[]> it = list.iterator();
/* 151 */     while (it.hasNext()) {
/* 152 */       NetAc22 ac22 = new NetAc22();
/* 153 */       Object[] obj = it.next();
/* 154 */       if (obj[0] != null) {
/* 155 */         ac22.setAAE140(obj[0].toString());
/*     */       }
/* 157 */       if (obj[1] != null) {
/* 158 */         ac22.setAAA042(Long.valueOf(obj[1].toString()));
/*     */       }
/* 160 */       if (obj[2] != null) {
/* 161 */         ac22.setAAC030(obj[2].toString());
/*     */       }
/* 163 */       Ac22Lst.add(ac22);
/*     */     } 
/* 165 */     if (Ac22Lst.size() <= 0) {
/* 166 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/* 168 */     return Ac22Lst;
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
/*     */   public List getPerInsuerTerminatInfo(String aac001, String aaz001, String cae005) throws AppException {
/* 184 */     HBSession sess = HBUtil.getHBSession();
/* 185 */     StringBuffer buff = new StringBuffer(
/* 186 */         "SELECT  a.cae001,to_char(b.cae005,'yyyy-mm-dd') cae005,c.eac001,c.aac001,d.aab001,e.aab004,c.aac003,c.aae135,to_char(a.aae035,'yyyy-mm-dd'),a.aae160,a.aab001 aaz001,a.aae160 aae160s from netrep_jxv6.net_ac23@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ac01 c,ab01 d,ae10 e WHERE a.cae001=b.cae001 AND a.aac001=c.aac001 and d.aaz001=a.aab001 and e.aaz001=d.aaz001 and b.cae002 in ('45') and b.cae006='2' and b.cae004='1'");
/*     */ 
/*     */ 
/*     */     
/* 190 */     if (aac001 != null && !"".equalsIgnoreCase(aac001)) {
/* 191 */       buff.append(" and a.aac001='" + aac001 + "'");
/*     */     }
/* 193 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/* 194 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/* 196 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/* 197 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/* 199 */     buff.append(" order by cae005,c.eac001");
/* 200 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/* 201 */     List list = sQLQuery.list();
/* 202 */     if (list.size() <= 0) {
/* 203 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/* 205 */     return list;
/*     */   }
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/* 209 */     HBSession sess = HBUtil.getHBSession();
/* 210 */     StringBuffer buff = new StringBuffer(
/* 211 */         "SELECT distinct a.aab001 aaz001,d.aab001,e.aab004,d.eab009,e.aab301 from netrep_jxv6.net_ac23@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ac01 c,ab01 d,ae10 e WHERE a.cae001=b.cae001 AND a.aac001=c.aac001 and d.aaz001=a.aab001 and e.aaz001=d.aaz001 and b.cae002 in ('45') and b.cae006='2' and b.cae004='1'");
/*     */ 
/*     */ 
/*     */     
/* 215 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/* 216 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/* 218 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/* 219 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/* 221 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/* 222 */     List list = sQLQuery.list();
/* 223 */     return list;
/*     */   }
/*     */   
/*     */   public void save(NetInsureTerminatDTO dto) throws AppException {
/* 227 */     HBSession sess = HBUtil.getHBSession();
/* 228 */     NetDeclarePublicBS ndpbs = new NetDeclarePublicBS();
/* 229 */     SysCal syscal = new SysCal();
/* 230 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 231 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 232 */     OrgArchiveregEventBS bs = new OrgArchiveregEventBS();
/* 233 */     for (int i = 0; i < jList.size(); i++) {
/* 234 */       ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 235 */       JSONObject jObj = jList.getJSONObject(i);
/* 236 */       String aae011 = SysUtil.getCacheCurrentUser().getUser()
/* 237 */         .getUsername();
/* 238 */       Date aae036 = (new SysCal()).getSysdate();
/* 239 */       boolean checked = jObj.getBoolean("check");
/* 240 */       if (checked) {
/* 241 */         Long aaz308 = null;
/* 242 */         Long aaz001 = Long.valueOf(jObj.getLong("aaz001"));
/* 243 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 244 */         Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 245 */         String flag = jObj.getString("flag");
/* 246 */         String cae006 = "5";
/* 247 */         ndpbs.updateNet_ae02(cae001, cae006);
/* 248 */         String aae0035 = jObj.getString("aae035");
/* 249 */         String[] aae = aae0035.split("-");
/* 250 */         String aae035 = String.valueOf(aae[0]) + aae[1] + aae[2];
/* 251 */         String aae160 = jObj.getString("aae160");
/* 252 */         ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 253 */         Sysfunction sysfun = SysfunctionManager.getModuleSysfunction();
/* 254 */         sxbs.recodeGG10(aac001, (new StringBuilder(String.valueOf(OpLogManager.getOpseno()))).toString(), sysfun.getFunctionid());
/* 255 */         if (flag.equalsIgnoreCase("0")) {
/* 256 */           List<Ac20> ac20List = findInsureInfo(aac001, aaz001);
/*     */           
/* 258 */           if (ac20List != null && !ac20List.isEmpty()) {
/* 259 */             for (int j = 0; j < ac20List.size(); j++) {
/* 260 */               if (((Ac20)ac20List.get(j)).getAae140().equals("50")) {
/* 261 */                 WSSBDY.tongyonjiaoyizhongduan(cae001);
/*     */               }
/* 263 */               eventDto.setAaz002(dto.getAaz002());
/* 264 */               eventDto.setAaz309("AC05");
/* 265 */               Ac05 ac05 = new Ac05();
/*     */               try {
/* 267 */                 aaz308 = 
/* 268 */                   BusinessLogBS.initializeBusEvent(eventDto);
/* 269 */               } catch (Exception e) {
/* 270 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */               } 
/* 272 */               ac05.setAaz308(aaz308);
/* 273 */               ac05.setAae035(Long.valueOf(aae035));
/* 274 */               ac05.setAaz159(Long.valueOf((
/* 275 */                     (Ac20)ac20List.get(j)).getAaz159().longValue()));
/* 276 */               ac05.setAaz157(Long.valueOf((
/* 277 */                     (Ac20)ac20List.get(j)).getAaz157().longValue()));
/* 278 */               ac05.setAae160(aae160);
/* 279 */               ac05.setAae036(aae036);
/* 280 */               ac05.setAae011(aae011);
/* 281 */               sess.save(ac05);
/*     */               
/* 283 */               Ac24 ac24 = new Ac24();
/* 284 */               ac24.setAaz308(aaz308);
/* 285 */               ac24.setEae001("AC20");
/* 286 */               ac24.setAaz162(Long.valueOf(
/* 287 */                     HBUtil.getSequence("SQ_AAZ162")));
/* 288 */               ac24.setAae122("AAC031");
/* 289 */               String aac031 = ((Ac20)ac20List.get(j)).getAac031();
/* 290 */               ac24.setAae123(aac031);
/* 291 */               ac24.setAae124("3");
/* 292 */               ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 293 */               sess.save(ac24);
/*     */             } 
/*     */           }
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
/* 314 */           NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 315 */           net.setCAE006("5");
/* 316 */           net.setCAE009("瀹℃牳閫氳繃锛?);
/* 317 */           sess.update(net);
/* 318 */           NETAE11 ae11 = new NETAE11();
/* 319 */           String name = SysUtil.getCacheCurrentUser().getUser()
/* 320 */             .getUsername();
/* 321 */           ae11.setCae001(cae001);
/* 322 */           ae11.setCae006("5");
/* 323 */           ae11.setCae007(name);
/* 324 */           ae11.setCae008(HBUtil.getSysdate());
/* 325 */           sess.save(ae11);
/* 326 */           sess.flush();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<NetAb02DTO> getAae140ByAaz001(Long aaz001) throws AppException {
/* 337 */     HBSession sess = HBUtil.getHBSession();
/* 338 */     StringBuffer buff = new StringBuffer(
/* 339 */         "SELECT a.aab001,a.aae140,a.aab050,a.aab051,a.aaa042 FROM netrep_jxv6.net_ab02@SB_NET_LINK a");
/* 340 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/* 341 */     List<NetAb02DTO> list = sQLQuery.list();
/* 342 */     if (list.size() <= 0) {
/* 343 */       throw new AppException("璇ュ崟浣嶄笅娌℃湁鍙備繚闄╃锛?);
/*     */     }
/* 345 */     return list;
/*     */   }
/*     */   
/*     */   public String getEaa035ByAab033(String aab033) throws AppException {
/* 349 */     String eaa035 = null;
/* 350 */     if (aab033 == "2" || aab033 == "6" || aab033 == "7") {
/* 351 */       eaa035 = "1";
/*     */     } else {
/* 353 */       eaa035 = "2";
/*     */     } 
/* 355 */     return eaa035;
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
/*     */   public List<Ac20> findInsureInfo(Long aac001, Long aaz001) throws AppException {
/* 368 */     Query query = 
/* 369 */       HBUtil.getHBSession()
/* 370 */       .createQuery(
/* 371 */         "Select a from Ac20 a,Ac02 b where a.aaz159=b.aaz159  and  a.aaz001=:aaz001 and a.aac031 in ('1','2') and  a.aac001=:aac001 ");
/* 372 */     query.setLong("aac001", aac001.longValue());
/* 373 */     query.setLong("aaz001", aaz001.longValue());
/* 374 */     List<Ac20> ac20Lst = query.list();
/* 375 */     if (ac20Lst == null || ac20Lst.isEmpty()) {
/* 376 */       return null;
/*     */     }
/* 378 */     return ac20Lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetInsureTerminatDTO dto) throws AppException {
/* 387 */     HBSession sess = HBUtil.getHBSession();
/* 388 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 389 */     for (int i = 0; i < jList.size(); i++) {
/* 390 */       JSONObject jObj = jList.getJSONObject(i);
/* 391 */       boolean checked = jObj.getBoolean("check");
/* 392 */       if (checked) {
/* 393 */         Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 394 */         String cae009 = jObj.getString("cae009");
/* 395 */         List<NETAE10> li = sess.createQuery("from NETAE10 where cae001=" + cae001).list();
/* 396 */         if (li.size() > 0) {
/* 397 */           ((NETAE10)li.get(0)).setCAE006("6");
/* 398 */           ((NETAE10)li.get(0)).setCAE009(cae009);
/* 399 */           sess.update(li.get(0));
/* 400 */           NETAE11 ae11 = new NETAE11();
/* 401 */           String name = SysUtil.getCacheCurrentUser().getUser()
/* 402 */             .getUsername();
/* 403 */           ae11.setCae001(cae001);
/* 404 */           ae11.setCae006("6");
/* 405 */           ae11.setCae007(name);
/* 406 */           ae11.setCae008(HBUtil.getSysdate());
/* 407 */           ae11.setCae009(cae009);
/* 408 */           sess.saveOrUpdate(ae11);
/* 409 */           sess.flush();
/*     */         } 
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 422 */     HBSession session = HBUtil.getHBSession();
/* 423 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 424 */     SysCal syscal = new SysCal();
/* 425 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 426 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>(); int i;
/* 427 */     for (i = 0; i < this.ac05List.size(); i++) {
/* 428 */       Long aaz157 = ((Ac05)this.ac05List.get(i)).getAaz157();
/* 429 */       Query query_ac20 = session
/* 430 */         .createQuery("from Ac20 a where a.aaz157=:aaz157");
/* 431 */       query_ac20.setLong("aaz157", aaz157.longValue());
/* 432 */       List<Ac20> ac20Lst = query_ac20.list();
/* 433 */       if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 434 */         Ac20 ac20 = ac20Lst.get(0);
/* 435 */         Ac20DTO ac20dto = new Ac20DTO();
/* 436 */         CopyEventBeanExtends.copy(ac20, ac20dto);
/* 437 */         ac20dto.setAac031("3");
/* 438 */         ac20dto.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 439 */         ac20dto.setAaz308(((Ac05)this.ac05List.get(i)).getAaz308());
/* 440 */         ac20dto.setAae011(
/* 441 */             SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 442 */         ac20dto.setAae036(HBUtil.getSysdate());
/* 443 */         list_ac20.add(ac20dto);
/* 444 */         Sysfunction sysfun = SysfunctionManager.getModuleSysfunction();
/* 445 */         ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 446 */         sxbs.recodeGG10(ac20.getAac001(), (new StringBuilder(String.valueOf(OpLogManager.getOpseno()))).toString(), sysfun.getFunctionid());
/*     */       } else {
/* 448 */         Query query_ac25 = session
/* 449 */           .createQuery("from Ac25 a where a.aaz157=:aaz157");
/* 450 */         query_ac25.setLong("aaz157", aaz157.longValue());
/* 451 */         List<Ac25> ac25Lst = query_ac25.list();
/* 452 */         Ac25 ac25 = ac25Lst.get(0);
/* 453 */         Ea31 ea31 = new Ea31();
/* 454 */         CopyEventBeanExtends.copy(ac25, ea31);
/* 455 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 456 */         ea31.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 457 */         ea31.setAae002(syscal.getOpym());
/* 458 */         session.save(ea31);
/* 459 */         ac25.setAac031("3");
/* 460 */         ac25.setAae002(syscal.getOpym());
/* 461 */         session.update(ac25);
/* 462 */         Sysfunction sysfun = SysfunctionManager.getModuleSysfunction();
/* 463 */         ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 464 */         sxbs.recodeGG10(ac25.getAac001(), (new StringBuilder(String.valueOf(OpLogManager.getOpseno()))).toString(), sysfun.getFunctionid());
/*     */       } 
/*     */     } 
/* 467 */     if (list_ac20 != null && !list_ac20.isEmpty()) {
/* 468 */       bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), 
/* 469 */           (InsuranceRelationInterFace)new InsuranceRelation2());
/*     */     }
/*     */     
/* 472 */     session.flush();
/*     */     
/*     */     try {
/* 475 */       CallableStatement proc = session
/* 476 */         .connection()
/* 477 */         .prepareCall(
/* 478 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 479 */       proc.setLong(1, aaz002.longValue());
/* 480 */       proc.setLong(2, syscal.getOpym().longValue());
/* 481 */       proc.setString(3, "1");
/* 482 */       proc.setString(4, aae011);
/* 483 */       proc.registerOutParameter(5, 4);
/* 484 */       proc.registerOutParameter(6, 12);
/* 485 */       proc.execute();
/* 486 */       int return_ret = proc.getInt(5);
/* 487 */       String return_msg = proc.getString(6);
/* 488 */       proc.close();
/* 489 */       if (return_ret == -1) {
/* 490 */         throw new AppException(return_msg);
/*     */       }
/* 492 */     } catch (Exception e) {
/* 493 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */     
/* 496 */     if (this.aaz308Lst != null && !this.aaz308Lst.isEmpty()) {
/* 497 */       for (i = 0; i < this.aaz308Lst.size(); i++) {
/*     */         
/* 499 */         Long aae002 = Long.valueOf(0L);
/* 500 */         String aaa121 = "A20022";
/* 501 */         aae002 = syscal.getOpym();
/*     */         try {
/* 503 */           CallableStatement proc = session.connection().prepareCall(
/* 504 */               "{call SBP_FUNDCOLLECT.p_Backfee(?,?,?,?,?,?)}");
/* 505 */           proc.setLong(1, ((Long)this.aaz308Lst.get(i)).longValue());
/* 506 */           proc.setLong(2, aae002.longValue());
/* 507 */           proc.setString(3, aaa121);
/* 508 */           proc.setString(4, aae011);
/* 509 */           proc.registerOutParameter(5, 4);
/* 510 */           proc.registerOutParameter(6, 12);
/* 511 */           proc.execute();
/* 512 */           int return_ret = proc.getInt(5);
/* 513 */           String return_msg = proc.getString(6);
/* 514 */           proc.close();
/* 515 */           if (return_ret == -1) {
/* 516 */             throw new AppException(return_msg);
/*     */           }
/* 518 */         } catch (Exception e) {
/* 519 */           throw new AppException("璋冪敤鍩洪噾閫€杩樺瓨鍌ㄨ繃绋嬪紓甯?, e);
/*     */         }
/*     */       
/*     */       } 
/* 523 */     } else if (this.aaz308_all != null) {
/* 524 */       Long aae002 = Long.valueOf(0L);
/* 525 */       String aaa121 = "A20022";
/* 526 */       aae002 = syscal.getOpym();
/*     */       try {
/* 528 */         CallableStatement proc = session.connection().prepareCall(
/* 529 */             "{call SBP_FUNDCOLLECT.p_Backfee(?,?,?,?,?,?)}");
/* 530 */         proc.setLong(1, this.aaz308_all.longValue());
/* 531 */         proc.setLong(2, aae002.longValue());
/* 532 */         proc.setString(3, aaa121);
/* 533 */         proc.setString(4, aae011);
/* 534 */         proc.registerOutParameter(5, 4);
/* 535 */         proc.registerOutParameter(6, 12);
/* 536 */         proc.execute();
/* 537 */         int return_ret = proc.getInt(5);
/* 538 */         String return_msg = proc.getString(6);
/* 539 */         proc.close();
/* 540 */         if (return_ret == -1) {
/* 541 */           throw new AppException(return_msg);
/*     */         }
/* 543 */       } catch (Exception e) {
/* 544 */         throw new AppException("璋冪敤鍩洪噾閫€杩樺瓨鍌ㄨ繃绋嬪紓甯?, e);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 549 */     int h = 0;
/* 550 */     for (int j = 0; j < list_ac20.size(); j++) {
/* 551 */       if (((Ac20DTO)list_ac20.get(j)).getAae140().substring(0, 1).equals("2")) {
/* 552 */         h = 1;
/*     */         break;
/*     */       } 
/*     */     } 
/* 556 */     if (h == 1) {
/* 557 */       List<Long> aac001Lst = new ArrayList<Long>();
/* 558 */       for (int k = 0; k < list_ac20.size(); k++) {
/* 559 */         if (aac001Lst == null || aac001Lst.isEmpty()) {
/* 560 */           String akc021; Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 561 */           ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 562 */           PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 563 */           Date aae035 = DateUtil.compactStringToDate(
/* 564 */               String.valueOf(syscal.getOpym() + "01"));
/*     */           
/*     */           try {
/* 567 */             akc021 = MedicalCommonBS.getChangeQualification(
/* 568 */                 String.valueOf(aac001), "2", dto_old.getEac076(), 
/* 569 */                 dto_old.getEac078(), dto_old.getEac077(), "0", 
/* 570 */                 aae035, 
/* 571 */                 SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 572 */           } catch (Exception e) {
/* 573 */             throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */           } 
/* 575 */           if (akc021 != null) {
/* 576 */             if (dto_old.getAkc021() != null && 
/* 577 */               !dto_old.getAkc021().equals("akc021")) {
/* 578 */               Query query_ac10 = session
/* 579 */                 .createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 580 */               query_ac10.setLong("aac001", aac001.longValue());
/* 581 */               Ac10 ac10 = query_ac10.list().get(0);
/* 582 */               ac10.setAac156(akc021);
/* 583 */               session.update(ac10);
/* 584 */             } else if (dto_old.getAkc021() == null) {
/* 585 */               Ac10 ac10 = new Ac10();
/* 586 */               ac10.setAac155("AKC021");
/* 587 */               ac10.setAac156(akc021);
/* 588 */               ac10.setAac001(aac001);
/* 589 */               ac10.setAaz305(Long.valueOf(
/* 590 */                     HBUtil.getSequence("SQ_AAZ305")));
/* 591 */               session.save(ac10);
/*     */             } 
/*     */           }
/* 594 */           aac001Lst.add(aac001);
/*     */         } else {
/* 596 */           int s = 0;
/* 597 */           Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 598 */           for (int m = 0; m < aac001Lst.size(); m++) {
/* 599 */             if (((Long)aac001Lst.get(m)).longValue() == aac001.longValue()) {
/* 600 */               s = 1;
/*     */               break;
/*     */             } 
/*     */           } 
/* 604 */           if (s == 0) {
/* 605 */             String akc021; ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 606 */             PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 607 */             Date aae035 = DateUtil.compactStringToDate(
/* 608 */                 String.valueOf(syscal.getOpym() + "01"));
/*     */             
/*     */             try {
/* 611 */               akc021 = MedicalCommonBS.getChangeQualification(
/* 612 */                   String.valueOf(aac001), "2", 
/* 613 */                   dto_old.getEac076(), dto_old.getEac078(), 
/* 614 */                   dto_old.getEac077(), "0", aae035, 
/* 615 */                   SysUtil.getCacheCurrentUser().getUser()
/* 616 */                   .getUsername(), Long.valueOf(0L));
/* 617 */             } catch (Exception e) {
/* 618 */               throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */             } 
/* 620 */             if (akc021 != null) {
/* 621 */               if (dto_old.getAkc021() != null && 
/* 622 */                 !dto_old.getAkc021().equals("akc021")) {
/* 623 */                 Query query_ac10 = session
/* 624 */                   .createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 625 */                 query_ac10.setLong("aac001", aac001.longValue());
/* 626 */                 Ac10 ac10 = query_ac10.list().get(0);
/* 627 */                 ac10.setAac156(akc021);
/* 628 */                 session.update(ac10);
/* 629 */               } else if (dto_old.getAkc021() == null) {
/* 630 */                 Ac10 ac10 = new Ac10();
/* 631 */                 ac10.setAac155("AKC021");
/* 632 */                 ac10.setAac156(akc021);
/* 633 */                 ac10.setAac001(aac001);
/* 634 */                 ac10.setAaz305(Long.valueOf(
/* 635 */                       HBUtil.getSequence("SQ_AAZ305")));
/* 636 */                 session.save(ac10);
/*     */               } 
/*     */             }
/* 639 */             aac001Lst.add(aac001);
/*     */           } 
/*     */         } 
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
/* 654 */     Query query_ac05 = HBUtil.getHBSession().createQuery(
/* 655 */         "from Ac05 a where a.aaz308=:aaz308");
/* 656 */     query_ac05.setLong("aaz308", aaz308.longValue());
/* 657 */     List<Ac05> ac05Lst = query_ac05.list();
/* 658 */     if (ac05Lst != null && !ac05Lst.isEmpty()) {
/* 659 */       this.ac05List.addAll(ac05Lst);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void load1(Long aaz308) throws AppException {
/* 666 */     List<Long> list = new ArrayList<Long>();
/* 667 */     list.add(aaz308);
/* 668 */     this.aaz308Lst.addAll(list);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netdeclare\bs\NetinsureterminatBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
