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
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetInsureTerminat2DTO;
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
/*     */ public class NetinsureterminatTwoBS
/*     */   extends BSSupport
/*     */ {
/*     */   private List<Ac05> ac05List;
/*     */   private Long aaz308_all;
/*     */   private List<Long> aaz308Lst;
/*     */   
/*     */   public NetinsureterminatTwoBS() {
/*  62 */     if (this.ac05List == null)
/*  63 */       this.ac05List = new ArrayList<Ac05>(); 
/*  64 */     if (this.aaz308Lst == null) {
/*  65 */       this.aaz308Lst = new ArrayList<Long>();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public String getError(String aac001, String aaz001, String aae135) throws AppException {
/*  71 */     HBSession sess = HBUtil.getHBSession();
/*  72 */     String s = "4";
/*  73 */     String sql3 = "SELECT a FROM Ac20 a WHERE a.aac001=" + aac001 + 
/*  74 */       " and a.aaz001=" + aaz001;
/*  75 */     Query query3 = sess.createQuery(sql3);
/*  76 */     List<Ac20> list3 = query3.list();
/*     */     
/*  78 */     if (list3.size() <= 0) {
/*  79 */       s = "0";
/*     */     } else {
/*     */       
/*  82 */       String sql4 = "SELECT a FROM Ac01 a WHERE a.aae135='" + aae135 + 
/*  83 */         "'";
/*  84 */       Query query4 = sess.createQuery(sql4);
/*  85 */       List<Ac20> list4 = query4.list();
/*  86 */       if (list4.size() <= 1) {
/*  87 */         String sql2 = "SELECT a FROM Ac02 a WHERE a.aac008='1' and a.aac001=" + 
/*  88 */           aac001 + " and a.aae140 is not null";
/*  89 */         Query query2 = sess.createQuery(sql2);
/*  90 */         List<Ac02> list2 = query2.list();
/*  91 */         if (list2.size() <= 0) {
/*  92 */           s = "1";
/*     */         } else {
/*  94 */           String sql1 = "SELECT a FROM Ac20 a WHERE a.aac031='1' and a.aac001=" + 
/*  95 */             aac001 + 
/*  96 */             " and a.aaz001=" + 
/*  97 */             aaz001 + 
/*  98 */             " and a.aae140 is not null";
/*  99 */           Query query1 = sess.createQuery(sql1);
/* 100 */           List<Ac20> list1 = query1.list();
/* 101 */           if (list1.size() <= 0) {
/* 102 */             s = "2";
/*     */           }
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/* 108 */         s = "3";
/*     */       } 
/*     */     } 
/*     */     
/* 112 */     return s;
/*     */   }
/*     */   
/*     */   public List getRegInfo(String aaz001, String aae135) throws AppException {
/* 116 */     SQLQuery query = 
/* 117 */       HBUtil.getHBSession()
/* 118 */       .createSQLQuery(
/* 119 */         "select a.aae140 aae140,a.aaz289 aaz289,c.aab050 aac030 FROM ac20 a,ac01 b,ac02 c WHERE c.aac001=b.aac001 and a.aaz159=c.aaz159 and a.aaz001=" + 
/*     */         
/* 121 */         aaz001 + " and b.aae135='" + 
/* 122 */         aae135 + "'");
/* 123 */     List list = query.list();
/* 124 */     List<NetAc22> Ac22Lst = new ArrayList();
/* 125 */     Iterator<Object[]> it = list.iterator();
/* 126 */     while (it.hasNext()) {
/* 127 */       NetAc22 ac22 = new NetAc22();
/* 128 */       Object[] obj = it.next();
/* 129 */       if (obj[0] != null) {
/* 130 */         ac22.setAAE140(obj[0].toString());
/*     */       }
/* 132 */       if (obj[1] != null) {
/* 133 */         ac22.setAAA042(Long.valueOf(obj[1].toString()));
/*     */       }
/* 135 */       if (obj[2] != null) {
/* 136 */         ac22.setAAC030(obj[2].toString());
/*     */       }
/* 138 */       Ac22Lst.add(ac22);
/*     */     } 
/* 140 */     if (Ac22Lst.size() <= 0) {
/* 141 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/* 143 */     return Ac22Lst;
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
/* 159 */     HBSession sess = HBUtil.getHBSession();
/* 160 */     StringBuffer buff = new StringBuffer(
/* 161 */         "SELECT  a.cae001,to_char(b.cae005,'yyyy-mm-dd') cae005,c.eac001,c.aac001,d.aab001,e.aab004,c.aac003,c.aae135,to_char(a.aae035,'yyyy-mm-dd'),Sbp_Public.f_Get_Codeview('AAE160', a.aae160) aae160,a.aab001 aaz001 from netrep_jxv6.net_ac23@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ac01 c,ab01 d,ae10 e WHERE a.cae001=b.cae001 AND a.aac001=c.aac001 and d.aaz001=a.aab001 and e.aaz001=d.aaz001 and b.cae002 in ('45') and b.cae006='2' and b.cae004='1' ");
/*     */ 
/*     */ 
/*     */     
/* 165 */     if (aac001 != null && !"".equalsIgnoreCase(aac001)) {
/* 166 */       buff.append(" and a.aac001='" + aac001 + "'");
/*     */     }
/* 168 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/* 169 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/* 171 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/* 172 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/* 174 */     buff.append(" order by cae005,c.eac001");
/* 175 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/* 176 */     List list = sQLQuery.list();
/* 177 */     if (list.size() <= 0) {
/* 178 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/* 180 */     return list;
/*     */   }
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/* 184 */     HBSession sess = HBUtil.getHBSession();
/* 185 */     StringBuffer buff = new StringBuffer(
/* 186 */         "SELECT distinct a.aab001 aaz001,d.aab001,e.aab004,d.aab023 from netrep_jxv6.net_ac23@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ac01 c,ab01 d,ae10 e WHERE a.cae001=b.cae001 AND a.aac001=c.aac001 and d.aaz001=a.aab001 and e.aaz001=d.aaz001 and b.cae002 in ('45') and b.cae006='2' and b.cae004='1'");
/*     */ 
/*     */ 
/*     */     
/* 190 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/* 191 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/* 193 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/* 194 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/* 196 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/* 197 */     List list = sQLQuery.list();
/* 198 */     return list;
/*     */   }
/*     */   
/*     */   public void save(List<NetInsureTerminat2DTO> dto, Long aaz002) throws AppException {
/* 202 */     HBSession sess = HBUtil.getHBSession();
/* 203 */     NetDeclarePublicBS ndpbs = new NetDeclarePublicBS();
/* 204 */     SysCal syscal = new SysCal();
/* 205 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*     */     
/* 207 */     OrgArchiveregEventBS bs = new OrgArchiveregEventBS();
/* 208 */     for (int i = 0; i < dto.size(); i++) {
/* 209 */       ShuXingAlterBS ppbs = new ShuXingAlterBS();
/*     */       
/* 211 */       String aae011 = SysUtil.getCacheCurrentUser().getUser()
/* 212 */         .getUsername();
/* 213 */       Date aae036 = (new SysCal()).getSysdate();
/*     */       
/* 215 */       boolean checked = ((NetInsureTerminat2DTO)dto.get(i)).isCheck();
/* 216 */       if (checked) {
/* 217 */         Long aaz308 = null;
/* 218 */         Long aaz001 = Long.valueOf(((NetInsureTerminat2DTO)dto.get(i)).getAaz001().trim());
/* 219 */         Long aac001 = Long.valueOf(((NetInsureTerminat2DTO)dto.get(i)).getAac001().trim());
/* 220 */         Long cae001 = Long.valueOf(((NetInsureTerminat2DTO)dto.get(i)).getCae001().trim());
/* 221 */         String flag = ((NetInsureTerminat2DTO)dto.get(i)).getFlag();
/* 222 */         String cae006 = "5";
/* 223 */         ndpbs.updateNet_ae02(cae001, cae006);
/* 224 */         String aae0035 = ((NetInsureTerminat2DTO)dto.get(i)).getAae035();
/* 225 */         String[] aae = aae0035.split("-");
/* 226 */         String aae035 = String.valueOf(aae[0]) + aae[1] + aae[2];
/* 227 */         String aae160 = ((NetInsureTerminat2DTO)dto.get(i)).getAae160();
/* 228 */         ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 229 */         Sysfunction sysfun = SysfunctionManager.getModuleSysfunction();
/* 230 */         sxbs.recodeGG10(aac001, (new StringBuilder(String.valueOf(OpLogManager.getOpseno()))).toString(), sysfun.getFunctionid());
/* 231 */         if (flag.equalsIgnoreCase("0")) {
/* 232 */           List<Ac20> ac20List = findInsureInfo(aac001, aaz001);
/*     */           
/* 234 */           if (ac20List != null && !ac20List.isEmpty()) {
/* 235 */             for (int j = 0; j < ac20List.size(); j++) {
/* 236 */               if (((Ac20)ac20List.get(j)).getAae140().equals("50")) {
/* 237 */                 WSSBDY.tongyonjiaoyizhongduan(cae001);
/*     */               }
/* 239 */               eventDto.setAaz002(aaz002);
/* 240 */               eventDto.setAaz309("AC05");
/* 241 */               Ac05 ac05 = new Ac05();
/*     */               try {
/* 243 */                 aaz308 = 
/* 244 */                   BusinessLogBS.initializeBusEvent(eventDto);
/* 245 */               } catch (Exception e) {
/* 246 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */               } 
/*     */               
/* 249 */               System.out.println("aaz002 " + aaz002);
/* 250 */               System.out.println("aaz308 " + aaz308);
/*     */               
/* 252 */               ac05.setAaz308(aaz308);
/* 253 */               ac05.setAae035(Long.valueOf(aae035));
/* 254 */               ac05.setAaz159(Long.valueOf((
/* 255 */                     (Ac20)ac20List.get(j)).getAaz159().longValue()));
/* 256 */               ac05.setAaz157(Long.valueOf((
/* 257 */                     (Ac20)ac20List.get(j)).getAaz157().longValue()));
/* 258 */               ac05.setAae160(aae160);
/* 259 */               ac05.setAae036(aae036);
/* 260 */               ac05.setAae011(aae011);
/* 261 */               sess.save(ac05);
/*     */               
/* 263 */               Ac24 ac24 = new Ac24();
/* 264 */               ac24.setAaz308(aaz308);
/* 265 */               ac24.setEae001("AC20");
/* 266 */               ac24.setAaz162(Long.valueOf(
/* 267 */                     HBUtil.getSequence("SQ_AAZ162")));
/* 268 */               ac24.setAae122("AAC031");
/* 269 */               String aac031 = ((Ac20)ac20List.get(j)).getAac031();
/* 270 */               ac24.setAae123(aac031);
/* 271 */               ac24.setAae124("3");
/* 272 */               ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 273 */               sess.save(ac24);
/*     */             } 
/*     */           }
/*     */ 
/*     */ 
/*     */           
/* 279 */           NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 280 */           net.setCAE006("5");
/* 281 */           net.setCAE009("瀹℃牳閫氳繃锛?);
/* 282 */           sess.update(net);
/* 283 */           NETAE11 ae11 = new NETAE11();
/* 284 */           String name = SysUtil.getCacheCurrentUser().getUser()
/* 285 */             .getUsername();
/* 286 */           ae11.setCae001(cae001);
/* 287 */           ae11.setCae006("5");
/* 288 */           ae11.setCae007(name);
/* 289 */           ae11.setCae008(HBUtil.getSysdate());
/* 290 */           sess.save(ae11);
/* 291 */           sess.flush();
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
/* 302 */     HBSession sess = HBUtil.getHBSession();
/* 303 */     StringBuffer buff = new StringBuffer(
/* 304 */         "SELECT a.aab001,a.aae140,a.aab050,a.aab051,a.aaa042 FROM netrep_jxv6.net_ab02@SB_NET_LINK a");
/* 305 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/* 306 */     List<NetAb02DTO> list = sQLQuery.list();
/* 307 */     if (list.size() <= 0) {
/* 308 */       throw new AppException("璇ュ崟浣嶄笅娌℃湁鍙備繚闄╃锛?);
/*     */     }
/* 310 */     return list;
/*     */   }
/*     */   
/*     */   public String getEaa035ByAab033(String aab033) throws AppException {
/* 314 */     String eaa035 = null;
/* 315 */     if (aab033 == "2" || aab033 == "6" || aab033 == "7") {
/* 316 */       eaa035 = "1";
/*     */     } else {
/* 318 */       eaa035 = "2";
/*     */     } 
/* 320 */     return eaa035;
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
/* 333 */     Query query = 
/* 334 */       HBUtil.getHBSession()
/* 335 */       .createQuery(
/* 336 */         "Select a from Ac20 a,Ac02 b where a.aaz159=b.aaz159  and  a.aaz001=:aaz001 and a.aac031 in ('1','2') and  a.aac001=:aac001 ");
/* 337 */     query.setLong("aac001", aac001.longValue());
/* 338 */     query.setLong("aaz001", aaz001.longValue());
/* 339 */     List<Ac20> ac20Lst = query.list();
/* 340 */     if (ac20Lst == null || ac20Lst.isEmpty()) {
/* 341 */       return null;
/*     */     }
/* 343 */     return ac20Lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetInsureTerminatDTO dto) throws AppException {
/* 352 */     HBSession sess = HBUtil.getHBSession();
/* 353 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 354 */     for (int i = 0; i < jList.size(); i++) {
/* 355 */       JSONObject jObj = jList.getJSONObject(i);
/* 356 */       boolean checked = jObj.getBoolean("check");
/* 357 */       if (checked) {
/* 358 */         Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 359 */         String cae009 = jObj.getString("cae009");
/* 360 */         NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 361 */         net.setCAE006("6");
/* 362 */         net.setCAE009(cae009);
/* 363 */         sess.update(net);
/* 364 */         NETAE11 ae11 = new NETAE11();
/* 365 */         String name = SysUtil.getCacheCurrentUser().getUser()
/* 366 */           .getUsername();
/* 367 */         ae11.setCae001(cae001);
/* 368 */         ae11.setCae006("6");
/* 369 */         ae11.setCae007(name);
/* 370 */         ae11.setCae008(HBUtil.getSysdate());
/* 371 */         ae11.setCae009(cae009);
/* 372 */         sess.save(ae11);
/* 373 */         sess.flush();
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 386 */     HBSession session = HBUtil.getHBSession();
/* 387 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 388 */     SysCal syscal = new SysCal();
/* 389 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 390 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>(); int i;
/* 391 */     for (i = 0; i < this.ac05List.size(); i++) {
/* 392 */       Long aaz157 = ((Ac05)this.ac05List.get(i)).getAaz157();
/* 393 */       Query query_ac20 = session
/* 394 */         .createQuery("from Ac20 a where a.aaz157=:aaz157");
/* 395 */       query_ac20.setLong("aaz157", aaz157.longValue());
/* 396 */       List<Ac20> ac20Lst = query_ac20.list();
/* 397 */       if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 398 */         Ac20 ac20 = ac20Lst.get(0);
/* 399 */         Ac20DTO ac20dto = new Ac20DTO();
/* 400 */         CopyEventBeanExtends.copy(ac20, ac20dto);
/* 401 */         ac20dto.setAac031("3");
/* 402 */         ac20dto.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 403 */         ac20dto.setAaz308(((Ac05)this.ac05List.get(i)).getAaz308());
/* 404 */         ac20dto.setAae011(
/* 405 */             SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 406 */         ac20dto.setAae036(HBUtil.getSysdate());
/* 407 */         list_ac20.add(ac20dto);
/*     */       } else {
/* 409 */         Query query_ac25 = session
/* 410 */           .createQuery("from Ac25 a where a.aaz157=:aaz157");
/* 411 */         query_ac25.setLong("aaz157", aaz157.longValue());
/* 412 */         List<Ac25> ac25Lst = query_ac25.list();
/* 413 */         Ac25 ac25 = ac25Lst.get(0);
/* 414 */         Ea31 ea31 = new Ea31();
/* 415 */         CopyEventBeanExtends.copy(ac25, ea31);
/* 416 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 417 */         ea31.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 418 */         ea31.setAae002(syscal.getOpym());
/* 419 */         session.save(ea31);
/* 420 */         ac25.setAac031("3");
/* 421 */         ac25.setAae002(syscal.getOpym());
/* 422 */         session.update(ac25);
/*     */       } 
/*     */     } 
/* 425 */     if (list_ac20 != null && !list_ac20.isEmpty()) {
/* 426 */       bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), 
/* 427 */           (InsuranceRelationInterFace)new InsuranceRelation2());
/*     */     }
/*     */     
/* 430 */     session.flush();
/*     */     
/*     */     try {
/* 433 */       CallableStatement proc = session
/* 434 */         .connection()
/* 435 */         .prepareCall(
/* 436 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 437 */       proc.setLong(1, aaz002.longValue());
/* 438 */       proc.setLong(2, syscal.getOpym().longValue());
/* 439 */       proc.setString(3, "1");
/* 440 */       proc.setString(4, aae011);
/* 441 */       proc.registerOutParameter(5, 4);
/* 442 */       proc.registerOutParameter(6, 12);
/* 443 */       proc.execute();
/* 444 */       int return_ret = proc.getInt(5);
/* 445 */       String return_msg = proc.getString(6);
/* 446 */       proc.close();
/* 447 */       if (return_ret == -1) {
/* 448 */         throw new AppException(return_msg);
/*     */       }
/* 450 */     } catch (Exception e) {
/* 451 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */     
/* 454 */     if (this.aaz308Lst != null && !this.aaz308Lst.isEmpty()) {
/* 455 */       for (i = 0; i < this.aaz308Lst.size(); i++) {
/*     */         
/* 457 */         Long aae002 = Long.valueOf(0L);
/* 458 */         String aaa121 = "A20022";
/* 459 */         aae002 = syscal.getOpym();
/*     */         try {
/* 461 */           CallableStatement proc = session.connection().prepareCall(
/* 462 */               "{call SBP_FUNDCOLLECT.p_Backfee(?,?,?,?,?,?)}");
/* 463 */           proc.setLong(1, ((Long)this.aaz308Lst.get(i)).longValue());
/* 464 */           proc.setLong(2, aae002.longValue());
/* 465 */           proc.setString(3, aaa121);
/* 466 */           proc.setString(4, aae011);
/* 467 */           proc.registerOutParameter(5, 4);
/* 468 */           proc.registerOutParameter(6, 12);
/* 469 */           proc.execute();
/* 470 */           int return_ret = proc.getInt(5);
/* 471 */           String return_msg = proc.getString(6);
/* 472 */           proc.close();
/* 473 */           if (return_ret == -1) {
/* 474 */             throw new AppException(return_msg);
/*     */           }
/* 476 */         } catch (Exception e) {
/* 477 */           throw new AppException("璋冪敤鍩洪噾閫€杩樺瓨鍌ㄨ繃绋嬪紓甯?, e);
/*     */         }
/*     */       
/*     */       } 
/* 481 */     } else if (this.aaz308_all != null) {
/* 482 */       Long aae002 = Long.valueOf(0L);
/* 483 */       String aaa121 = "A20022";
/* 484 */       aae002 = syscal.getOpym();
/*     */       try {
/* 486 */         CallableStatement proc = session.connection().prepareCall(
/* 487 */             "{call SBP_FUNDCOLLECT.p_Backfee(?,?,?,?,?,?)}");
/* 488 */         proc.setLong(1, this.aaz308_all.longValue());
/* 489 */         proc.setLong(2, aae002.longValue());
/* 490 */         proc.setString(3, aaa121);
/* 491 */         proc.setString(4, aae011);
/* 492 */         proc.registerOutParameter(5, 4);
/* 493 */         proc.registerOutParameter(6, 12);
/* 494 */         proc.execute();
/* 495 */         int return_ret = proc.getInt(5);
/* 496 */         String return_msg = proc.getString(6);
/* 497 */         proc.close();
/* 498 */         if (return_ret == -1) {
/* 499 */           throw new AppException(return_msg);
/*     */         }
/* 501 */       } catch (Exception e) {
/* 502 */         throw new AppException("璋冪敤鍩洪噾閫€杩樺瓨鍌ㄨ繃绋嬪紓甯?, e);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 507 */     int h = 0;
/* 508 */     for (int j = 0; j < list_ac20.size(); j++) {
/* 509 */       if (((Ac20DTO)list_ac20.get(j)).getAae140().substring(0, 1).equals("2")) {
/* 510 */         h = 1;
/*     */         break;
/*     */       } 
/*     */     } 
/* 514 */     if (h == 1) {
/* 515 */       List<Long> aac001Lst = new ArrayList<Long>();
/* 516 */       for (int k = 0; k < list_ac20.size(); k++) {
/* 517 */         if (aac001Lst == null || aac001Lst.isEmpty()) {
/* 518 */           String akc021; Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 519 */           ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 520 */           PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 521 */           Date aae035 = DateUtil.compactStringToDate(
/* 522 */               String.valueOf(syscal.getOpym() + "01"));
/*     */           
/*     */           try {
/* 525 */             akc021 = MedicalCommonBS.getChangeQualification(
/* 526 */                 String.valueOf(aac001), "2", dto_old.getEac076(), 
/* 527 */                 dto_old.getEac078(), dto_old.getEac077(), "0", 
/* 528 */                 aae035, 
/* 529 */                 SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 530 */           } catch (Exception e) {
/* 531 */             throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */           } 
/* 533 */           if (akc021 != null) {
/* 534 */             if (dto_old.getAkc021() != null && 
/* 535 */               !dto_old.getAkc021().equals("akc021")) {
/* 536 */               Query query_ac10 = session
/* 537 */                 .createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 538 */               query_ac10.setLong("aac001", aac001.longValue());
/* 539 */               Ac10 ac10 = query_ac10.list().get(0);
/* 540 */               ac10.setAac156(akc021);
/* 541 */               session.update(ac10);
/* 542 */             } else if (dto_old.getAkc021() == null) {
/* 543 */               Ac10 ac10 = new Ac10();
/* 544 */               ac10.setAac155("AKC021");
/* 545 */               ac10.setAac156(akc021);
/* 546 */               ac10.setAac001(aac001);
/* 547 */               ac10.setAaz305(Long.valueOf(
/* 548 */                     HBUtil.getSequence("SQ_AAZ305")));
/* 549 */               session.save(ac10);
/*     */             } 
/*     */           }
/* 552 */           aac001Lst.add(aac001);
/*     */         } else {
/* 554 */           int s = 0;
/* 555 */           Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 556 */           for (int m = 0; m < aac001Lst.size(); m++) {
/* 557 */             if (((Long)aac001Lst.get(m)).longValue() == aac001.longValue()) {
/* 558 */               s = 1;
/*     */               break;
/*     */             } 
/*     */           } 
/* 562 */           if (s == 0) {
/* 563 */             String akc021; ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 564 */             PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 565 */             Date aae035 = DateUtil.compactStringToDate(
/* 566 */                 String.valueOf(syscal.getOpym() + "01"));
/*     */             
/*     */             try {
/* 569 */               akc021 = MedicalCommonBS.getChangeQualification(
/* 570 */                   String.valueOf(aac001), "2", 
/* 571 */                   dto_old.getEac076(), dto_old.getEac078(), 
/* 572 */                   dto_old.getEac077(), "0", aae035, 
/* 573 */                   SysUtil.getCacheCurrentUser().getUser()
/* 574 */                   .getUsername(), Long.valueOf(0L));
/* 575 */             } catch (Exception e) {
/* 576 */               throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */             } 
/* 578 */             if (akc021 != null) {
/* 579 */               if (dto_old.getAkc021() != null && 
/* 580 */                 !dto_old.getAkc021().equals("akc021")) {
/* 581 */                 Query query_ac10 = session
/* 582 */                   .createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 583 */                 query_ac10.setLong("aac001", aac001.longValue());
/* 584 */                 Ac10 ac10 = query_ac10.list().get(0);
/* 585 */                 ac10.setAac156(akc021);
/* 586 */                 session.update(ac10);
/* 587 */               } else if (dto_old.getAkc021() == null) {
/* 588 */                 Ac10 ac10 = new Ac10();
/* 589 */                 ac10.setAac155("AKC021");
/* 590 */                 ac10.setAac156(akc021);
/* 591 */                 ac10.setAac001(aac001);
/* 592 */                 ac10.setAaz305(Long.valueOf(
/* 593 */                       HBUtil.getSequence("SQ_AAZ305")));
/* 594 */                 session.save(ac10);
/*     */               } 
/*     */             }
/* 597 */             aac001Lst.add(aac001);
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
/* 612 */     Query query_ac05 = HBUtil.getHBSession().createQuery(
/* 613 */         "from Ac05 a where a.aaz308=:aaz308");
/* 614 */     query_ac05.setLong("aaz308", aaz308.longValue());
/* 615 */     List<Ac05> ac05Lst = query_ac05.list();
/* 616 */     if (ac05Lst != null && !ac05Lst.isEmpty()) {
/* 617 */       this.ac05List.addAll(ac05Lst);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void load1(Long aaz308) throws AppException {
/* 624 */     List<Long> list = new ArrayList<Long>();
/* 625 */     list.add(aaz308);
/* 626 */     this.aaz308Lst.addAll(list);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netdeclare\bs\NetinsureterminatTwoBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
