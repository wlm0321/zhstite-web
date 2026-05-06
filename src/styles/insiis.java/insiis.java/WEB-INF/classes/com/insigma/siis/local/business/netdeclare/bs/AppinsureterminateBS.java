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
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetAb02DTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetDeclarePublicBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetInsureTerminatDTO;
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
/*     */ public class AppinsureterminateBS
/*     */   extends BSSupport
/*     */ {
/*     */   private List<Ac05> ac05List;
/*     */   private Long aaz308_all;
/*     */   private List<Long> aaz308Lst;
/*     */   
/*     */   public AppinsureterminateBS() {
/*  59 */     if (this.ac05List == null)
/*  60 */       this.ac05List = new ArrayList<Ac05>(); 
/*  61 */     if (this.aaz308Lst == null) {
/*  62 */       this.aaz308Lst = new ArrayList<Long>();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public String getError(String aac001, String aaz001, String aae135) throws AppException {
/*  68 */     HBSession sess = HBUtil.getHBSession();
/*  69 */     String s = "4";
/*  70 */     String sql3 = "SELECT a FROM Ac20 a WHERE a.aac001=" + aac001 + 
/*  71 */       " and a.aaz001=" + aaz001;
/*  72 */     Query query3 = sess.createQuery(sql3);
/*  73 */     List<Ac20> list3 = query3.list();
/*     */     
/*  75 */     if (list3.size() <= 0) {
/*  76 */       s = "0";
/*     */     } else {
/*     */       
/*  79 */       String sql4 = "SELECT a FROM Ac01 a WHERE a.aae135='" + aae135 + 
/*  80 */         "'";
/*  81 */       Query query4 = sess.createQuery(sql4);
/*  82 */       List<Ac20> list4 = query4.list();
/*  83 */       if (list4.size() <= 1) {
/*  84 */         String sql2 = "SELECT a FROM Ac02 a WHERE a.aac008='1' and a.aac001=" + 
/*  85 */           aac001 + " and a.aae140 is not null";
/*  86 */         Query query2 = sess.createQuery(sql2);
/*  87 */         List<Ac02> list2 = query2.list();
/*  88 */         if (list2.size() <= 0) {
/*  89 */           s = "1";
/*     */         } else {
/*  91 */           String sql1 = "SELECT a FROM Ac20 a WHERE a.aac031='1' and a.aac001=" + 
/*  92 */             aac001 + 
/*  93 */             " and a.aaz001=" + 
/*  94 */             aaz001 + 
/*  95 */             " and a.aae140 is not null";
/*  96 */           Query query1 = sess.createQuery(sql1);
/*  97 */           List<Ac20> list1 = query1.list();
/*  98 */           if (list1.size() <= 0) {
/*  99 */             s = "2";
/*     */           }
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/* 105 */         s = "3";
/*     */       } 
/*     */     } 
/*     */     
/* 109 */     return s;
/*     */   }
/*     */   
/*     */   public List getRegInfo(String aaz001, String aae135) throws AppException {
/* 113 */     SQLQuery query = 
/* 114 */       HBUtil.getHBSession()
/* 115 */       .createSQLQuery(
/* 116 */         "select a.aae140 aae140,a.aaz289 aaz289,c.aab050 aac030 FROM ac20 a,ac01 b,ac02 c WHERE c.aac001=b.aac001 and a.aaz159=c.aaz159 and a.aaz001=" + 
/*     */         
/* 118 */         aaz001 + " and b.aae135='" + 
/* 119 */         aae135 + "'");
/* 120 */     List list = query.list();
/* 121 */     List<NetAc22> Ac22Lst = new ArrayList();
/* 122 */     Iterator<Object[]> it = list.iterator();
/* 123 */     while (it.hasNext()) {
/* 124 */       NetAc22 ac22 = new NetAc22();
/* 125 */       Object[] obj = it.next();
/* 126 */       if (obj[0] != null) {
/* 127 */         ac22.setAAE140(obj[0].toString());
/*     */       }
/* 129 */       if (obj[1] != null) {
/* 130 */         ac22.setAAA042(Long.valueOf(obj[1].toString()));
/*     */       }
/* 132 */       if (obj[2] != null) {
/* 133 */         ac22.setAAC030(obj[2].toString());
/*     */       }
/* 135 */       Ac22Lst.add(ac22);
/*     */     } 
/* 137 */     if (Ac22Lst.size() <= 0) {
/* 138 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/* 140 */     return Ac22Lst;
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
/*     */   public List getPerInsuerTerminatInfo(String aac001, String aaz001, String cae005, String aac003, String aae135, String eac001) throws AppException {
/* 156 */     HBSession sess = HBUtil.getHBSession();
/* 157 */     StringBuffer buff = new StringBuffer(
/* 158 */         "SELECT  a.cae001,to_char(b.cae005,'yyyy-mm-dd') cae005,c.eac001,c.aac001,d.aab001,e.aab004,c.aac003,c.aae135,to_char(a.aae035,'yyyy-mm-dd'),Sbp_Public.f_Get_Codeview('AAE160', a.aae160) aae160,a.aab001 aaz001 from sb_ac23_app@jxsmk31 a,sb_ae10_app@jxsmk31 b,ac01 c,ab01 d,ae10 e WHERE a.cae001=b.cae001 AND a.aac001=c.eac001 and d.aaz001=a.aab001 and e.aaz001=d.aaz001 and b.cae002='2' and b.cae006='2' and b.cae004='1'");
/*     */ 
/*     */     
/* 161 */     if (aac001 != null && !"".equalsIgnoreCase(aac001)) {
/* 162 */       buff.append(" and a.aac001='" + aac001 + "'");
/*     */     }
/* 164 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/* 165 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/* 167 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/* 168 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/* 170 */     if (aac003 != null && !"".equalsIgnoreCase(aac003)) {
/* 171 */       buff.append(" and c.aac003  like '%" + aac003 + "%'");
/*     */     }
/* 173 */     if (aae135 != null && !"".equalsIgnoreCase(aae135)) {
/* 174 */       buff.append(" and c.aae135='" + aae135 + "'");
/*     */     }
/* 176 */     if (eac001 != null && !"".equalsIgnoreCase(eac001)) {
/* 177 */       buff.append(" and c.eac001='" + eac001 + "'");
/*     */     }
/* 179 */     buff.append(" order by cae005,c.eac001");
/* 180 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/* 181 */     List list = sQLQuery.list();
/* 182 */     if (list.size() <= 0) {
/* 183 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/* 185 */     return list;
/*     */   }
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/* 189 */     HBSession sess = HBUtil.getHBSession();
/* 190 */     StringBuffer buff = new StringBuffer(
/* 191 */         "SELECT distinct a.aab001 aaz001,d.aab001,e.aab004,d.aab023 from sb_ac23_app@jxsmk31 a,sb_ae10_app@jxsmk31 b,ac01 c,ab01 d,ae10 e WHERE a.cae001=b.cae001 AND a.aac001=c.aac001 and d.aaz001=a.aab001 and e.aaz001=d.aaz001 and b.cae002 in ('45') and b.cae006='2' and b.cae004='1'");
/*     */ 
/*     */ 
/*     */     
/* 195 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/* 196 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/* 198 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/* 199 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/* 201 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/* 202 */     List list = sQLQuery.list();
/* 203 */     return list;
/*     */   }
/*     */   
/*     */   public void save(NetInsureTerminatDTO dto) throws AppException {
/* 207 */     HBSession sess = HBUtil.getHBSession();
/* 208 */     NetDeclarePublicBS ndpbs = new NetDeclarePublicBS();
/* 209 */     SysCal syscal = new SysCal();
/* 210 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 211 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 212 */     OrgArchiveregEventBS bs = new OrgArchiveregEventBS();
/* 213 */     for (int i = 0; i < jList.size(); i++) {
/* 214 */       ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 215 */       JSONObject jObj = jList.getJSONObject(i);
/* 216 */       String aae011 = SysUtil.getCacheCurrentUser().getUser()
/* 217 */         .getUsername();
/* 218 */       Date aae036 = (new SysCal()).getSysdate();
/* 219 */       boolean checked = jObj.getBoolean("check");
/* 220 */       if (checked) {
/* 221 */         Long aaz308 = null;
/* 222 */         Long aaz001 = Long.valueOf(jObj.getLong("aaz001"));
/* 223 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 224 */         Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 225 */         String flag = jObj.getString("flag");
/* 226 */         String cae006 = "5";
/*     */         
/* 228 */         String aae0035 = jObj.getString("aae035");
/* 229 */         String[] aae = aae0035.split("-");
/* 230 */         String aae035 = String.valueOf(aae[0]) + aae[1] + aae[2];
/* 231 */         String aae160 = jObj.getString("aae160");
/* 232 */         ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 233 */         Sysfunction sysfun = SysfunctionManager.getModuleSysfunction();
/* 234 */         sxbs.recodeGG10(aac001, (new StringBuilder(String.valueOf(OpLogManager.getOpseno()))).toString(), sysfun.getFunctionid());
/* 235 */         if (flag.equalsIgnoreCase("0")) {
/* 236 */           List<Ac20> ac20List = findInsureInfo(aac001, aaz001);
/*     */           
/* 238 */           if (ac20List != null && !ac20List.isEmpty()) {
/* 239 */             for (int j = 0; j < ac20List.size(); j++) {
/*     */               
/* 241 */               eventDto.setAaz002(dto.getAaz002());
/* 242 */               eventDto.setAaz309("AC05");
/* 243 */               Ac05 ac05 = new Ac05();
/*     */               try {
/* 245 */                 aaz308 = 
/* 246 */                   BusinessLogBS.initializeBusEvent(eventDto);
/* 247 */               } catch (Exception e) {
/* 248 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */               } 
/* 250 */               ac05.setAaz308(aaz308);
/* 251 */               ac05.setAae035(Long.valueOf(aae035));
/* 252 */               ac05.setAaz159(Long.valueOf((
/* 253 */                     (Ac20)ac20List.get(j)).getAaz159().longValue()));
/* 254 */               ac05.setAaz157(Long.valueOf((
/* 255 */                     (Ac20)ac20List.get(j)).getAaz157().longValue()));
/* 256 */               ac05.setAae160(aae160);
/* 257 */               ac05.setAae036(aae036);
/* 258 */               ac05.setAae011(aae011);
/* 259 */               sess.save(ac05);
/*     */               
/* 261 */               Ac24 ac24 = new Ac24();
/* 262 */               ac24.setAaz308(aaz308);
/* 263 */               ac24.setEae001("AC20");
/* 264 */               ac24.setAaz162(Long.valueOf(
/* 265 */                     HBUtil.getSequence("SQ_AAZ162")));
/* 266 */               ac24.setAae122("AAC031");
/* 267 */               String aac031 = ((Ac20)ac20List.get(j)).getAac031();
/* 268 */               ac24.setAae123(aac031);
/* 269 */               ac24.setAae124("3");
/* 270 */               ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 271 */               sess.save(ac24);
/*     */             } 
/*     */           }
/*     */ 
/*     */ 
/*     */           
/* 277 */           HBUtil.executeUpdate("Update sb_ae10_app@jxsmk31 set cae006='5',cae009='瀹℃牳閫氳繃',clbz='2',clsj=sysdate,cae013='" + OpLogManager.getOpseno() + "' where cae001='" + cae001 + "'");
/*     */ 
/*     */           
/* 280 */           HBUtil.executeUpdate("Update SB_AC23_APP@jxsmk31 set clbz='2',clsj=sysdate where cae001='" + cae001 + "'");
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 285 */           sess.flush();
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
/* 296 */     HBSession sess = HBUtil.getHBSession();
/* 297 */     StringBuffer buff = new StringBuffer(
/* 298 */         "SELECT a.aab001,a.aae140,a.aab050,a.aab051,a.aaa042 FROM netrepdb_jx.net_ab02@SB_NET_LINK a");
/* 299 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/* 300 */     List<NetAb02DTO> list = sQLQuery.list();
/* 301 */     if (list.size() <= 0) {
/* 302 */       throw new AppException("璇ュ崟浣嶄笅娌℃湁鍙備繚闄╃锛?);
/*     */     }
/* 304 */     return list;
/*     */   }
/*     */   
/*     */   public String getEaa035ByAab033(String aab033) throws AppException {
/* 308 */     String eaa035 = null;
/* 309 */     if (aab033 == "2" || aab033 == "6" || aab033 == "7") {
/* 310 */       eaa035 = "1";
/*     */     } else {
/* 312 */       eaa035 = "2";
/*     */     } 
/* 314 */     return eaa035;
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
/* 327 */     Query query = 
/* 328 */       HBUtil.getHBSession()
/* 329 */       .createQuery(
/* 330 */         "Select a from Ac20 a,Ac02 b where a.aaz159=b.aaz159  and  a.aaz001=:aaz001 and a.aac031 in ('1','2') and  a.aac001=:aac001 ");
/* 331 */     query.setLong("aac001", aac001.longValue());
/* 332 */     query.setLong("aaz001", aaz001.longValue());
/* 333 */     List<Ac20> ac20Lst = query.list();
/* 334 */     if (ac20Lst == null || ac20Lst.isEmpty()) {
/* 335 */       return null;
/*     */     }
/* 337 */     return ac20Lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetInsureTerminatDTO dto) throws AppException {
/* 346 */     HBSession sess = HBUtil.getHBSession();
/* 347 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 348 */     for (int i = 0; i < jList.size(); i++) {
/* 349 */       JSONObject jObj = jList.getJSONObject(i);
/* 350 */       boolean checked = jObj.getBoolean("check");
/* 351 */       if (checked) {
/* 352 */         Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 353 */         String cae009 = jObj.getString("cae009");
/*     */         
/* 355 */         HBUtil.executeUpdate("Update sb_ae10_app@jxsmk31 set cae006='6',cae009='" + cae009 + "',cae013='" + OpLogManager.getOpseno() + "',clbz='2',clsj=sysdate where cae001='" + cae001 + "'");
/*     */         
/* 357 */         HBUtil.executeUpdate("Update SB_AC23_APP@jxsmk31 set clbz='2',clsj=sysdate where cae001='" + cae001 + "'");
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 370 */     HBSession session = HBUtil.getHBSession();
/* 371 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 372 */     SysCal syscal = new SysCal();
/* 373 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 374 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>(); int i;
/* 375 */     for (i = 0; i < this.ac05List.size(); i++) {
/* 376 */       Long aaz157 = ((Ac05)this.ac05List.get(i)).getAaz157();
/* 377 */       Query query_ac20 = session
/* 378 */         .createQuery("from Ac20 a where a.aaz157=:aaz157");
/* 379 */       query_ac20.setLong("aaz157", aaz157.longValue());
/* 380 */       List<Ac20> ac20Lst = query_ac20.list();
/* 381 */       if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 382 */         Ac20 ac20 = ac20Lst.get(0);
/* 383 */         Ac20DTO ac20dto = new Ac20DTO();
/* 384 */         CopyEventBeanExtends.copy(ac20, ac20dto);
/* 385 */         ac20dto.setAac031("3");
/* 386 */         ac20dto.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 387 */         ac20dto.setAaz308(((Ac05)this.ac05List.get(i)).getAaz308());
/* 388 */         ac20dto.setAae011(
/* 389 */             SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 390 */         ac20dto.setAae036(HBUtil.getSysdate());
/* 391 */         list_ac20.add(ac20dto);
/* 392 */         Sysfunction sysfun = SysfunctionManager.getModuleSysfunction();
/* 393 */         ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 394 */         sxbs.recodeGG10(ac20.getAac001(), (new StringBuilder(String.valueOf(OpLogManager.getOpseno()))).toString(), sysfun.getFunctionid());
/*     */       } else {
/* 396 */         Query query_ac25 = session
/* 397 */           .createQuery("from Ac25 a where a.aaz157=:aaz157");
/* 398 */         query_ac25.setLong("aaz157", aaz157.longValue());
/* 399 */         List<Ac25> ac25Lst = query_ac25.list();
/* 400 */         Ac25 ac25 = ac25Lst.get(0);
/* 401 */         Ea31 ea31 = new Ea31();
/* 402 */         CopyEventBeanExtends.copy(ac25, ea31);
/* 403 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 404 */         ea31.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 405 */         ea31.setAae002(syscal.getOpym());
/* 406 */         session.save(ea31);
/* 407 */         ac25.setAac031("3");
/* 408 */         ac25.setAae002(syscal.getOpym());
/* 409 */         session.update(ac25);
/* 410 */         Sysfunction sysfun = SysfunctionManager.getModuleSysfunction();
/* 411 */         ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 412 */         sxbs.recodeGG10(ac25.getAac001(), (new StringBuilder(String.valueOf(OpLogManager.getOpseno()))).toString(), sysfun.getFunctionid());
/*     */       } 
/*     */     } 
/* 415 */     if (list_ac20 != null && !list_ac20.isEmpty()) {
/* 416 */       bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), 
/* 417 */           (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     }
/*     */     
/* 420 */     session.flush();
/*     */     
/*     */     try {
/* 423 */       CallableStatement proc = session
/* 424 */         .connection()
/* 425 */         .prepareCall(
/* 426 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 427 */       proc.setLong(1, aaz002.longValue());
/* 428 */       proc.setLong(2, syscal.getOpym().longValue());
/* 429 */       proc.setString(3, "1");
/* 430 */       proc.setString(4, aae011);
/* 431 */       proc.registerOutParameter(5, 4);
/* 432 */       proc.registerOutParameter(6, 12);
/* 433 */       proc.execute();
/* 434 */       int return_ret = proc.getInt(5);
/* 435 */       String return_msg = proc.getString(6);
/* 436 */       proc.close();
/* 437 */       if (return_ret == -1) {
/* 438 */         throw new AppException(return_msg);
/*     */       }
/* 440 */     } catch (Exception e) {
/* 441 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */     
/* 444 */     if (this.aaz308Lst != null && !this.aaz308Lst.isEmpty()) {
/* 445 */       for (i = 0; i < this.aaz308Lst.size(); i++) {
/*     */         
/* 447 */         Long aae002 = Long.valueOf(0L);
/* 448 */         String aaa121 = "A20022";
/* 449 */         aae002 = syscal.getOpym();
/*     */         try {
/* 451 */           CallableStatement proc = session.connection().prepareCall(
/* 452 */               "{call SBP_FUNDCOLLECT.p_Backfee(?,?,?,?,?,?)}");
/* 453 */           proc.setLong(1, ((Long)this.aaz308Lst.get(i)).longValue());
/* 454 */           proc.setLong(2, aae002.longValue());
/* 455 */           proc.setString(3, aaa121);
/* 456 */           proc.setString(4, aae011);
/* 457 */           proc.registerOutParameter(5, 4);
/* 458 */           proc.registerOutParameter(6, 12);
/* 459 */           proc.execute();
/* 460 */           int return_ret = proc.getInt(5);
/* 461 */           String return_msg = proc.getString(6);
/* 462 */           proc.close();
/* 463 */           if (return_ret == -1) {
/* 464 */             throw new AppException(return_msg);
/*     */           }
/* 466 */         } catch (Exception e) {
/* 467 */           throw new AppException("璋冪敤鍩洪噾閫€杩樺瓨鍌ㄨ繃绋嬪紓甯?, e);
/*     */         }
/*     */       
/*     */       } 
/* 471 */     } else if (this.aaz308_all != null) {
/* 472 */       Long aae002 = Long.valueOf(0L);
/* 473 */       String aaa121 = "A20022";
/* 474 */       aae002 = syscal.getOpym();
/*     */       try {
/* 476 */         CallableStatement proc = session.connection().prepareCall(
/* 477 */             "{call SBP_FUNDCOLLECT.p_Backfee(?,?,?,?,?,?)}");
/* 478 */         proc.setLong(1, this.aaz308_all.longValue());
/* 479 */         proc.setLong(2, aae002.longValue());
/* 480 */         proc.setString(3, aaa121);
/* 481 */         proc.setString(4, aae011);
/* 482 */         proc.registerOutParameter(5, 4);
/* 483 */         proc.registerOutParameter(6, 12);
/* 484 */         proc.execute();
/* 485 */         int return_ret = proc.getInt(5);
/* 486 */         String return_msg = proc.getString(6);
/* 487 */         proc.close();
/* 488 */         if (return_ret == -1) {
/* 489 */           throw new AppException(return_msg);
/*     */         }
/* 491 */       } catch (Exception e) {
/* 492 */         throw new AppException("璋冪敤鍩洪噾閫€杩樺瓨鍌ㄨ繃绋嬪紓甯?, e);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 497 */     int h = 0;
/* 498 */     for (int j = 0; j < list_ac20.size(); j++) {
/* 499 */       if (((Ac20DTO)list_ac20.get(j)).getAae140().substring(0, 1).equals("2")) {
/* 500 */         h = 1;
/*     */         break;
/*     */       } 
/*     */     } 
/* 504 */     if (h == 1) {
/* 505 */       List<Long> aac001Lst = new ArrayList<Long>();
/* 506 */       for (int k = 0; k < list_ac20.size(); k++) {
/* 507 */         if (aac001Lst == null || aac001Lst.isEmpty()) {
/* 508 */           String akc021; Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 509 */           ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 510 */           PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 511 */           Date aae035 = DateUtil.compactStringToDate(
/* 512 */               String.valueOf(syscal.getOpym() + "01"));
/*     */           
/*     */           try {
/* 515 */             akc021 = MedicalCommonBS.getChangeQualification(
/* 516 */                 String.valueOf(aac001), "2", dto_old.getEac076(), 
/* 517 */                 dto_old.getEac078(), dto_old.getEac077(), "0", 
/* 518 */                 aae035, 
/* 519 */                 SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 520 */           } catch (Exception e) {
/* 521 */             throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */           } 
/* 523 */           if (akc021 != null) {
/* 524 */             if (dto_old.getAkc021() != null && 
/* 525 */               !dto_old.getAkc021().equals("akc021")) {
/* 526 */               Query query_ac10 = session
/* 527 */                 .createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 528 */               query_ac10.setLong("aac001", aac001.longValue());
/* 529 */               Ac10 ac10 = query_ac10.list().get(0);
/* 530 */               ac10.setAac156(akc021);
/* 531 */               session.update(ac10);
/* 532 */             } else if (dto_old.getAkc021() == null) {
/* 533 */               Ac10 ac10 = new Ac10();
/* 534 */               ac10.setAac155("AKC021");
/* 535 */               ac10.setAac156(akc021);
/* 536 */               ac10.setAac001(aac001);
/* 537 */               ac10.setAaz305(Long.valueOf(
/* 538 */                     HBUtil.getSequence("SQ_AAZ305")));
/* 539 */               session.save(ac10);
/*     */             } 
/*     */           }
/* 542 */           aac001Lst.add(aac001);
/*     */         } else {
/* 544 */           int s = 0;
/* 545 */           Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 546 */           for (int m = 0; m < aac001Lst.size(); m++) {
/* 547 */             if (((Long)aac001Lst.get(m)).longValue() == aac001.longValue()) {
/* 548 */               s = 1;
/*     */               break;
/*     */             } 
/*     */           } 
/* 552 */           if (s == 0) {
/* 553 */             String akc021; ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 554 */             PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 555 */             Date aae035 = DateUtil.compactStringToDate(
/* 556 */                 String.valueOf(syscal.getOpym() + "01"));
/*     */             
/*     */             try {
/* 559 */               akc021 = MedicalCommonBS.getChangeQualification(
/* 560 */                   String.valueOf(aac001), "2", 
/* 561 */                   dto_old.getEac076(), dto_old.getEac078(), 
/* 562 */                   dto_old.getEac077(), "0", aae035, 
/* 563 */                   SysUtil.getCacheCurrentUser().getUser()
/* 564 */                   .getUsername(), Long.valueOf(0L));
/* 565 */             } catch (Exception e) {
/* 566 */               throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */             } 
/* 568 */             if (akc021 != null) {
/* 569 */               if (dto_old.getAkc021() != null && 
/* 570 */                 !dto_old.getAkc021().equals("akc021")) {
/* 571 */                 Query query_ac10 = session
/* 572 */                   .createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 573 */                 query_ac10.setLong("aac001", aac001.longValue());
/* 574 */                 Ac10 ac10 = query_ac10.list().get(0);
/* 575 */                 ac10.setAac156(akc021);
/* 576 */                 session.update(ac10);
/* 577 */               } else if (dto_old.getAkc021() == null) {
/* 578 */                 Ac10 ac10 = new Ac10();
/* 579 */                 ac10.setAac155("AKC021");
/* 580 */                 ac10.setAac156(akc021);
/* 581 */                 ac10.setAac001(aac001);
/* 582 */                 ac10.setAaz305(Long.valueOf(
/* 583 */                       HBUtil.getSequence("SQ_AAZ305")));
/* 584 */                 session.save(ac10);
/*     */               } 
/*     */             }
/* 587 */             aac001Lst.add(aac001);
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
/* 602 */     Query query_ac05 = HBUtil.getHBSession().createQuery(
/* 603 */         "from Ac05 a where a.aaz308=:aaz308");
/* 604 */     query_ac05.setLong("aaz308", aaz308.longValue());
/* 605 */     List<Ac05> ac05Lst = query_ac05.list();
/* 606 */     if (ac05Lst != null && !ac05Lst.isEmpty()) {
/* 607 */       this.ac05List.addAll(ac05Lst);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void load1(Long aaz308) throws AppException {
/* 614 */     List<Long> list = new ArrayList<Long>();
/* 615 */     list.add(aaz308);
/* 616 */     this.aaz308Lst.addAll(list);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netdeclare\bs\AppinsureterminateBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
