/*     */ package WEB.com.insigma.siis.local.business.netdeclare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.SysfunctionManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.sysmanager.comm.entity.Sysfunction;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac17;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa05;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.jyinterface.WSSBDY;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetContinueAddBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetDeclarePublicBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddRegDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE10;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE11;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NetAc22;
/*     */ import com.insigma.siis.local.module.insuredmgmt.archivereg.ArchiveRegVSDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NetNewAddRegVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Ac17 ac;
/*     */   
/*     */   public Ac17 getAc() {
/*  52 */     return this.ac;
/*     */   }
/*     */   
/*     */   public void setAc(Ac17 ac) {
/*  56 */     this.ac = ac;
/*     */   }
/*     */   
/*     */   public String getAaz001(String aab001) {
/*  60 */     HBSession sess = HBUtil.getHBSession();
/*  61 */     String sql = "select aaz001 from ab01 where aab001='" + aab001 + "'";
/*  62 */     String aaz001 = sess.createSQLQuery(sql).uniqueResult().toString();
/*  63 */     return aaz001;
/*     */   }
/*     */ 
/*     */   
/*     */   public List getNewAddRegInfo(String aaz001, String cae005) throws AppException {
/*  68 */     HBSession sess = HBUtil.getHBSession();
/*  69 */     StringBuffer buff = new StringBuffer("SELECT b.cae001,b.cae003,to_char(b.cae005,'yyyy-mm-dd') cae005,c.aab001,d.aab004,a.aab002,a.aac002,a.aac003,a.aac004,to_char(a.aac006,'yyyy-mm-dd'),to_char(a.aac007,'yyyy-mm-dd'),a.aac009,a.aac005,a.aae005,a.aae006,a.aac039,a.aac013,to_char(a.aae035,'yyyy-mm-dd'),a.aae160,a.aab001 aaz001,decode(nvl(a.aae147,'2'),'2','0',a.aae147) aae147,a.aac014,a.aac011,a.aac015,a.aac257  FROM netrep_jxv6.net_ac21@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ab01 c,ae10 d WHERE a.cae001=b.cae001 AND b.cae002='43' AND b.cae006='2' and b.cae004='1' and a.aac050='1' and c.aaz001=a.aab001 and d.aaz001=c.aaz001");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  74 */     buff.append(" and 0<(select count(1) FROM netrep_jxv6.net_ac22@SB_NET_LINK  WHERE cae001=a.cae001 and aae140 in ('20','21','22','23','25','27','40')) ");
/*     */     
/*  76 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/*  77 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/*  79 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/*  80 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/*     */     
/*  83 */     buff.append(" order by cae005");
/*     */     
/*  85 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/*  86 */     List list = sQLQuery.list();
/*  87 */     if (list.size() <= 0) {
/*  88 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/*  90 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean insureAgeCheck(String aae135) throws AppException {
/*  99 */     PersonPublicBS dto = new PersonPublicBS();
/* 100 */     String sex = aae135.substring(16, 17).toString();
/* 101 */     String aac006 = aae135.substring(6, 14).toString();
/* 102 */     Long birthday = Long.valueOf(Long.parseLong(aac006.toString().substring(0, 4)) * 12L * 30L + Long.parseLong(aac006.toString().substring(4, 6)) * 30L + Long.parseLong(aac006.toString().substring(6, 8)));
/* 103 */     Long sysdate = DateUtil.sysDateToNum();
/* 104 */     Long age = Long.valueOf(sysdate.longValue() - birthday.longValue());
/* 105 */     return insureAgeCheck(age, sex);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean insureAgeCheck(Long age, String sex) throws AppException {
/* 115 */     if (sex.equalsIgnoreCase("1") && 
/* 116 */       age.longValue() >= 160000L && age.longValue() <= 600000L) {
/* 117 */       return true;
/*     */     }
/*     */     
/* 120 */     if (sex.equalsIgnoreCase("2") && 
/* 121 */       age.longValue() >= 160000L && age.longValue() <= 500000L) {
/* 122 */       return true;
/*     */     }
/*     */     
/* 125 */     return false;
/*     */   }
/*     */   
/*     */   public Long getAac001(String aae135) throws AppException {
/* 129 */     HBSession sess = HBUtil.getHBSession();
/* 130 */     Query query = sess.createQuery("from Ac01 a where a.aae135=:aae135");
/* 131 */     query.setString("aae135", aae135);
/* 132 */     List<Ac01> list = query.list();
/* 133 */     if (list != null && !list.isEmpty()) {
/* 134 */       return ((Ac01)list.get(0)).getAac001();
/*     */     }
/* 136 */     return null;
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
/*     */   public String getCheck(String aaz001, String aae135) throws AppException {
/* 151 */     HBSession sess = HBUtil.getHBSession();
/* 152 */     String s = "0";
/* 153 */     String sql2 = "select a.* from ac02 a,ac01 b WHERE a.aac001=b.aac001 and b.aae135='" + aae135 + "' and a.aac008<>'0'";
/* 154 */     String sql1 = "select * from ac01 where aae135='" + aae135 + "'";
/* 155 */     String sql3 = "SELECT a.* FROM Ac02 a,Ac01 b where a.aac001=b.aac001 and b.aae135='" + aae135 + "' and a.aac008<>'4' and (a.aae140 like '2%' or a.aae140='40') and a.aae140 not in ('25','27')";
/* 156 */     String sql4 = "SELECT a.aab001 FROM ab01 a WHERE a.aaz001 = (SELECT distinct b.aaz001 FROM ac20 b,ac01 c WHERE b.aac031='1' AND b.aac001=c.aac001 and b.aae140 not in ('13','25','27','12','14') and c.aae135='" + 
/* 157 */       aae135 + "')";
/*     */     
/* 159 */     SQLQuery sQLQuery1 = sess.createSQLQuery(sql1);
/* 160 */     SQLQuery sQLQuery2 = sess.createSQLQuery(sql2);
/* 161 */     SQLQuery sQLQuery3 = sess.createSQLQuery(sql3);
/* 162 */     SQLQuery sQLQuery4 = sess.createSQLQuery(sql4);
/* 163 */     List list1 = sQLQuery1.list();
/* 164 */     List list2 = sQLQuery2.list();
/* 165 */     List list3 = sQLQuery3.list();
/* 166 */     List<String> list4 = sQLQuery4.list();
/* 167 */     if (list1.size() < 1) {
/* 168 */       s = "0";
/* 169 */     } else if (list1.size() > 1) {
/* 170 */       s = "1";
/*     */     }
/* 172 */     else if (list2.size() < 1) {
/* 173 */       s = "2";
/*     */     }
/* 175 */     else if (list3.size() > 0 && 
/* 176 */       list4.size() > 0) {
/* 177 */       s = ((String)list4.get(0)).toString();
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 182 */     return s;
/*     */   }
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/* 186 */     HBSession sess = HBUtil.getHBSession();
/* 187 */     StringBuffer buff = new StringBuffer(
/* 188 */         "SELECT distinct a.aab001 aaz001,c.aab001,d.aab004,c.eab009,d.aab301  FROM netrep_jxv6.net_ac21@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ab01 c,ae10 d WHERE a.cae001=b.cae001 AND b.cae002='43' AND b.cae006='2' and b.cae004='1' and a.aac050='1' and c.aaz001=a.aab001 and d.aaz001=c.aaz001");
/*     */ 
/*     */ 
/*     */     
/* 192 */     buff.append(" and 0<(select count(1) FROM netrep_jxv6.net_ac22@SB_NET_LINK  WHERE cae001=a.cae001 and aae140 in ('20','21','22','23','25','27','40')) ");
/*     */     
/* 194 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/* 195 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/* 197 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/* 198 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/* 200 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/* 201 */     List list = sQLQuery.list();
/* 202 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getEzd001(Long aaz289) throws AppException {
/* 207 */     HBSession session = HBUtil.getHBSession();
/* 208 */     String sql = "SELECT a FROM Aa05 a WHERE a.aaz289=" + aaz289;
/* 209 */     Query query = session.createQuery(sql);
/* 210 */     List<Aa05> aa05Lst = query.list();
/* 211 */     String ezd001 = "00";
/* 212 */     if (aa05Lst != null && !aa05Lst.isEmpty()) {
/* 213 */       ezd001 = ((Aa05)aa05Lst.get(0)).getEzd001();
/*     */     }
/* 215 */     return ezd001;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<NetAc22> getRegInfo(Long cae001) throws AppException {
/* 220 */     SQLQuery query = HBUtil.getHBSession().createSQLQuery("SELECT a.cae001 cae001, a.aae140 aae140,a.aaa042 aaa042,to_char(a.aac030,'yyyy-mm-dd') aac030,decode(a.azz001,'1','鏂板','鍑忓皯') azz001 FROM netrep_jxv6.net_ac22@SB_NET_LINK a WHERE a.cae001=:cae001");
/*     */     
/* 222 */     query.setLong("cae001", cae001.longValue());
/* 223 */     List<NetAc22> list = query.list();
/* 224 */     List<NetAc22> Ac22Lst = new ArrayList<NetAc22>();
/* 225 */     Iterator<NetAc22> it = list.iterator();
/* 226 */     while (it.hasNext()) {
/* 227 */       NetAc22 ac22 = new NetAc22();
/* 228 */       Object[] obj = (Object[])it.next();
/* 229 */       if (obj[0] != null) {
/* 230 */         ac22.setCAE001(Long.valueOf(obj[0].toString()));
/*     */       }
/* 232 */       if (obj[1] != null) {
/* 233 */         ac22.setAAE140(obj[1].toString());
/*     */       }
/* 235 */       if (obj[2] != null) {
/* 236 */         ac22.setAAA042(Long.valueOf(obj[2].toString()));
/*     */       }
/* 238 */       if (obj[3] != null) {
/* 239 */         ac22.setAAC030(obj[3].toString());
/*     */       }
/* 241 */       if (obj[4] != null) {
/* 242 */         ac22.setAZZ001(obj[4].toString());
/*     */       }
/*     */       
/* 245 */       Ac22Lst.add(ac22);
/*     */     } 
/* 247 */     if (Ac22Lst.size() <= 0) {
/* 248 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/* 250 */     return Ac22Lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(NetNewAddRegDTO dto) throws AppException {
/* 259 */     HBSession sess = HBUtil.getHBSession();
/* 260 */     SysCal syscal = new SysCal();
/* 261 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 262 */     NetDeclarePublicBS ndpbs = new NetDeclarePublicBS();
/* 263 */     NetContinueAddBS ncabs = new NetContinueAddBS();
/* 264 */     PersonPublicBS pbs = new PersonPublicBS();
/* 265 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 266 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 267 */     eventDto.setAaz002(dto.getAaz002());
/* 268 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 269 */     for (int i = 0; i < jList.size(); i++) {
/* 270 */       JSONObject jObj = jList.getJSONObject(i);
/* 271 */       boolean checked = jObj.getBoolean("check");
/* 272 */       if (checked) {
/* 273 */         String flag = jObj.getString("flag");
/*     */         
/* 275 */         if (flag.equalsIgnoreCase("0")) {
/* 276 */           ArchiveRegVSDTO vsdto = new ArchiveRegVSDTO();
/* 277 */           Long aaz308 = null;
/* 278 */           Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 279 */           String cae006 = "5";
/* 280 */           ndpbs.updateNet_ae02(cae001, cae006);
/* 281 */           Long aab001 = Long.valueOf(jObj.getLong("aaz001"));
/*     */ 
/*     */           
/* 284 */           String aac003 = jObj.getString("aac003");
/* 285 */           String aac002 = jObj.getString("aac002");
/* 286 */           String aac004 = jObj.getString("aac004");
/* 287 */           String aac0006 = jObj.getString("aac006");
/* 288 */           String[] aa = aac0006.split("-");
/* 289 */           String aac006 = String.valueOf(aa[0]) + aa[1] + aa[2];
/* 290 */           String aac0007 = jObj.getString("aac007");
/* 291 */           String[] aaa = aac0007.split("-");
/* 292 */           String aac007 = String.valueOf(aaa[0]) + aaa[1] + aaa[2];
/* 293 */           String aac009 = jObj.getString("aac009");
/* 294 */           String aac005 = jObj.getString("aac005");
/* 295 */           if (aac005.equals("061"))
/* 296 */             aac005 = "06"; 
/* 297 */           String aae005 = jObj.getString("aae005");
/* 298 */           String aae006 = jObj.getString("aae006");
/* 299 */           String aac013 = jObj.getString("aac013");
/*     */ 
/*     */           
/* 302 */           Double aic020 = Double.valueOf(jObj.getDouble("aac039"));
/* 303 */           String aae147 = jObj.getString("aae147");
/* 304 */           String aac011 = jObj.getString("aac011");
/* 305 */           String aac014 = jObj.getString("aac014");
/* 306 */           if (aac014 != null && (aac014.equals("null") || aac014.equals("NULL"))) {
/* 307 */             aac014 = "";
/*     */           }
/* 309 */           String aac015 = jObj.getString("aac015");
/* 310 */           if (aac015 != null && (aac015.equals("null") || aac015.equals("NULL"))) {
/* 311 */             aac015 = "";
/*     */           }
/* 313 */           String aac257 = jObj.getString("aac257");
/* 314 */           vsdto.setAaa029("1");
/* 315 */           vsdto.setAaa084("1");
/* 316 */           vsdto.setAae147(aae147);
/* 317 */           vsdto.setAae135(aac002);
/* 318 */           vsdto.setAac004(aac004);
/* 319 */           vsdto.setAac003(aac003);
/* 320 */           vsdto.setAac006(Long.valueOf(aac006));
/* 321 */           vsdto.setAac007(Long.valueOf(aac007));
/* 322 */           vsdto.setAac009(aac009);
/* 323 */           vsdto.setAac005(aac005);
/* 324 */           vsdto.setAae005(aae005);
/* 325 */           vsdto.setAae006(aae006);
/* 326 */           vsdto.setAac011(aac011);
/* 327 */           vsdto.setAac014(aac014);
/* 328 */           vsdto.setAac015(aac015);
/* 329 */           String eac001 = pbs.createEac001();
/* 330 */           vsdto.setEac001(eac001);
/*     */           
/* 332 */           Long aac001 = checkPersonInfo(aac002);
/* 333 */           if (aac001.longValue() == 0L) {
/* 334 */             eventDto.setAaz309("AC17");
/*     */             try {
/* 336 */               aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 337 */             } catch (Exception e) {
/* 338 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 340 */             Ac17 ac17 = new Ac17();
/*     */             try {
/* 342 */               CopyIgnoreProperty.copy(vsdto, ac17);
/* 343 */               ac17.setAac001(Long.valueOf(HBUtil.getSequence("SQ_AAC001")));
/* 344 */               ac17.setAac028("0");
/* 345 */               ac17.setAaz308(aaz308);
/* 346 */             } catch (Exception e) {
/* 347 */               throw new AppException("浠嶥TO鍒癆c17澶嶅埗灞炴€уけ璐?, e);
/*     */             } 
/* 349 */             sess.save(ac17);
/* 350 */             aac001 = ac17.getAac001();
/*     */           } else {
/* 352 */             List<Ac01> li_ac01 = sess.createQuery("from Ac01 where aac001=" + aac001).list();
/* 353 */             if (li_ac01.size() > 0) {
/* 354 */               ((Ac01)li_ac01.get(0)).setAac011(aac011);
/* 355 */               ((Ac01)li_ac01.get(0)).setAac014(aac014);
/* 356 */               ((Ac01)li_ac01.get(0)).setAac015(aac015);
/* 357 */               sess.update(li_ac01.get(0));
/*     */             } 
/*     */           } 
/*     */           
/* 361 */           List<Ac10> li_ac10 = sess.createQuery("from Ac10 where aac155='AAC257' and aac001=" + aac001).list();
/* 362 */           if (li_ac10.isEmpty() || (li_ac10.size() == 0 && aac257 != null && !aac257.equals(""))) {
/* 363 */             Ac10 ac10 = new Ac10();
/* 364 */             ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 365 */             ac10.setAac155("AAC257");
/* 366 */             ac10.setAac001(aac001);
/* 367 */             ac10.setAac156(aac257);
/* 368 */             sess.save(ac10);
/*     */           } else {
/* 370 */             ((Ac10)li_ac10.get(0)).setAac156(aac257);
/* 371 */             sess.update(li_ac10.get(0));
/*     */           } 
/*     */           
/* 374 */           List<NetAc22> netList = getRegInfo(cae001);
/*     */ 
/*     */           
/* 377 */           for (int j = 0; j < netList.size(); j++) {
/* 378 */             String aae140 = ((NetAc22)netList.get(j)).getAAE140();
/* 379 */             Long aaz289 = ((NetAc22)netList.get(j)).getAAA042();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 388 */             String ezd001 = getEzd001(aaz289);
/* 389 */             Long aaa042 = ((NetAc22)netList.get(j)).getAAA042();
/* 390 */             String aac0300 = ((NetAc22)netList.get(j)).getAAC030();
/* 391 */             String[] aae = aac0300.split("-");
/* 392 */             String aac030 = String.valueOf(aae[0]) + aae[1] + aae[2];
/*     */             
/* 394 */             Long aaz159 = CheckPersonInfo(aac001, aae140);
/* 395 */             if (aaz159.longValue() == 0L) {
/* 396 */               eventDto.setAaz309("AC21");
/* 397 */               Long aaz308_ac21 = null;
/*     */               try {
/* 399 */                 aaz308_ac21 = BusinessLogBS.initializeBusEvent(eventDto);
/* 400 */               } catch (Exception e) {
/* 401 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */               } 
/* 403 */               Ac21 ac21 = new Ac21();
/* 404 */               aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 405 */               ac21.setAaz159(aaz159);
/* 406 */               ac21.setAaz308(aaz308_ac21);
/* 407 */               ac21.setAac001(aac001);
/* 408 */               ac21.setAae140(aae140);
/* 409 */               ac21.setAac050("01");
/* 410 */               ac21.setEac070("0");
/* 411 */               ac21.setAaa027("330400");
/* 412 */               ac21.setAic001(Long.valueOf(0L));
/* 413 */               if (aae147 != null && aae147.equals("1") && ac21.getAae140().equals("10")) {
/* 414 */                 ac21.setAac033(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/* 415 */                 ac21.setAae030(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/* 416 */                 ac21.setAab050(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/* 417 */                 ac21.setAae206(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/*     */               } else {
/*     */                 
/* 420 */                 ac21.setAac033(syscal.getOpym());
/* 421 */                 ac21.setAae030(syscal.getOpym());
/* 422 */                 ac21.setAab050(syscal.getOpym());
/* 423 */                 ac21.setAae206(syscal.getOpym());
/*     */               } 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 429 */               ac21.setAae036(HBUtil.getSysdate());
/* 430 */               ac21.setAae011(name);
/* 431 */               sess.save(ac21);
/*     */             } 
/*     */             
/* 434 */             String eab014 = "0";
/* 435 */             List<Ab01> li_ab01 = sess.createQuery("from Ab01 where aaz001=" + aab001).list();
/* 436 */             if (li_ab01.size() > 0) {
/* 437 */               eab014 = ((Ab01)li_ab01.get(0)).getEab014();
/*     */             }
/*     */ 
/*     */ 
/*     */             
/* 442 */             eventDto.setAaz309("AC22");
/* 443 */             Long aaz308_ac22 = null;
/*     */             try {
/* 445 */               aaz308_ac22 = 
/* 446 */                 BusinessLogBS.initializeBusEvent(eventDto);
/* 447 */             } catch (Exception e) {
/* 448 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 450 */             Ac22 ac22 = new Ac22();
/* 451 */             ac22.setAaz308(aaz308_ac22);
/* 452 */             ac22.setAaz159(aaz159);
/* 453 */             ac22.setAaz001(aab001);
/* 454 */             ac22.setAac001(aac001);
/* 455 */             ac22.setAae140(aae140);
/* 456 */             ac22.setEzd001(ezd001);
/* 457 */             aaz289 = ((NetAc22)netList.get(j)).getAAA042();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 464 */             ac22.setAaz289(aaz289);
/* 465 */             ac22.setAac013(aac013);
/* 466 */             ac22.setAab033("2");
/* 467 */             if (aae147 != null && aae147.equals("1") && ac22.getAae140().equals("10")) {
/* 468 */               ac22.setAae030(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/*     */             } else {
/* 470 */               ac22.setAae030(syscal.getOpym());
/*     */             } 
/* 472 */             ac22.setAac050("01");
/* 473 */             if (aae140.substring(0, 1).equalsIgnoreCase("2")) {
/* 474 */               if (eab014.equals("8") || aae140.equalsIgnoreCase("22") || aae140.equalsIgnoreCase("23")) {
/* 475 */                 ac22.setAic020(bs.getAic020ByPayBaseControl(aaz289, syscal.getOpym()).getAae180_lower());
/*     */               } else {
/* 477 */                 ac22.setAic020(aic020);
/*     */               } 
/*     */             } else {
/* 480 */               ac22.setAic020(aic020);
/* 481 */               if (aae140.equals("50")) {
/* 482 */                 WSSBDY.tongyonjiaoxinzeng(cae001, aic020, aac001, aac003, aac002, eac001);
/*     */               }
/*     */             } 
/* 485 */             ac22.setAaz157(
/* 486 */                 Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 487 */             ac22.setAae036(HBUtil.getSysdate());
/* 488 */             ac22.setAae011(name);
/* 489 */             sess.save(ac22);
/*     */           } 
/* 491 */           sess.flush();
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
/* 508 */           NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 509 */           net.setCAE006("5");
/* 510 */           net.setCAE009("瀹℃牳閫氳繃锛?);
/* 511 */           sess.update(net);
/* 512 */           sess.flush();
/* 513 */           NETAE11 ae11 = new NETAE11();
/* 514 */           ae11.setCae001(cae001);
/* 515 */           ae11.setCae006("5");
/* 516 */           ae11.setCae007(name);
/* 517 */           ae11.setCae008(HBUtil.getSysdate());
/* 518 */           sess.save(ae11);
/* 519 */           sess.flush();
/* 520 */           ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 521 */           Sysfunction sysfun = SysfunctionManager.getModuleSysfunction();
/* 522 */           sxbs.recodeGG10(aac001, (new StringBuilder(String.valueOf(OpLogManager.getOpseno()))).toString(), sysfun.getFunctionid());
/*     */         } 
/*     */       } 
/*     */     } 
/* 526 */     sess.flush();
/*     */   }
/*     */ 
/*     */   
/*     */   public Long checkPersonInfo(String aae135) throws AppException {
/* 531 */     Query query = HBUtil.getHBSession().createQuery(
/* 532 */         "from Ac01 a where a.aae135=:aae135");
/* 533 */     query.setString("aae135", aae135);
/* 534 */     List<Ac01> ac01Lst = query.list();
/* 535 */     if (ac01Lst != null && !ac01Lst.isEmpty()) {
/* 536 */       return ((Ac01)ac01Lst.get(0)).getAac001();
/*     */     }
/* 538 */     return Long.valueOf(0L);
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
/*     */   public void load(Long aaz308) throws AppException {
/* 552 */     Query query = HBUtil.getHBSession().createQuery(
/* 553 */         "from Ac17 a where a.aaz308=:aaz308");
/* 554 */     query.setLong("aaz308", aaz308.longValue());
/* 555 */     List<Ac17> list = query.list();
/* 556 */     this.ac = list.get(0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 565 */     Ac01 ac01 = new Ac01();
/* 566 */     Ac10 ac10 = new Ac10();
/*     */     
/* 568 */     HBSession sess = HBUtil.getHBSession();
/* 569 */     if (this.ac.getEac101() != null && 
/* 570 */       !this.ac.getEac101().toString().equalsIgnoreCase("")) {
/* 571 */       String aaz305 = HBUtil.getSequence("SQ_AAZ305");
/* 572 */       ac10.setAaz305(Long.valueOf(aaz305));
/* 573 */       ac10.setAac155("EAC101");
/* 574 */       ac10.setAac156(this.ac.getEac101());
/* 575 */       sess.save(ac10);
/*     */     } 
/* 577 */     BeanUtil.propertyCopy(this.ac, ac01);
/* 578 */     sess.save(ac01);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveToNet(Long cae001) throws AppException {
/* 589 */     HBSession sess = HBUtil.getHBSession();
/* 590 */     NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 591 */     net.setCAE006("5");
/* 592 */     net.setCAE009("瀹℃牳閫氳繃锛?);
/* 593 */     sess.update(net);
/* 594 */     NETAE11 ae11 = new NETAE11();
/* 595 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 596 */     ae11.setCae001(cae001);
/* 597 */     ae11.setCae006("5");
/* 598 */     ae11.setCae007(name);
/* 599 */     ae11.setCae008(HBUtil.getSysdate());
/* 600 */     sess.save(ae11);
/* 601 */     sess.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetNewAddRegDTO dto) throws AppException {
/* 609 */     HBSession sess = HBUtil.getHBSession();
/* 610 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 611 */     for (int i = 0; i < jList.size(); i++) {
/* 612 */       JSONObject jObj = jList.getJSONObject(i);
/* 613 */       boolean checked = jObj.getBoolean("check");
/* 614 */       if (checked) {
/* 615 */         Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 616 */         String cae009 = jObj.getString("cae009");
/* 617 */         NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 618 */         net.setCAE006("6");
/* 619 */         net.setCAE009(cae009);
/* 620 */         sess.update(net);
/* 621 */         NETAE11 ae11 = new NETAE11();
/* 622 */         String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 623 */         ae11.setCae001(cae001);
/* 624 */         ae11.setCae006("6");
/* 625 */         ae11.setCae007(name);
/* 626 */         ae11.setCae008(HBUtil.getSysdate());
/* 627 */         ae11.setCae009(cae009);
/* 628 */         sess.save(ae11);
/* 629 */         sess.flush();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long CheckPersonInfo(Long aac001, String aae140) throws AppException {
/* 637 */     HBSession sess = HBUtil.getHBSession();
/* 638 */     SysCal syscal = new SysCal();
/*     */     
/* 640 */     Query query_1 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/* 641 */     query_1.setLong("aac001", aac001.longValue());
/* 642 */     query_1.setString("aae140", aae140);
/* 643 */     List<Ac02> ac02Lst = query_1.list();
/* 644 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 645 */       return ((Ac02)ac02Lst.get(0)).getAaz159();
/*     */     }
/* 647 */     return Long.valueOf(0L);
/*     */   }
/*     */ 
/*     */   
/*     */   public String CheckInsurance(Long cae001, String aae140) throws AppException {
/* 652 */     HBSession sess = HBUtil.getHBSession();
/* 653 */     SQLQuery query = sess.createSQLQuery("SELECT a.cae001 cae001, a.aae140 aae140,a.aaa042 aaa042,to_char(a.aac030,'yyyy-mm-dd') aac030 FROM netrep_jxv6.net_ac22@SB_NET_LINK a WHERE a.cae001=:cae001 and a.azz001='1' and a.aae140=:aae140");
/*     */ 
/*     */ 
/*     */     
/* 657 */     query.setLong("cae001", cae001.longValue());
/* 658 */     query.setString("aae140", aae140);
/* 659 */     List<NetAc22> list = query.list();
/* 660 */     Iterator<NetAc22> it = list.iterator();
/* 661 */     if (it.hasNext()) {
/* 662 */       return "0";
/*     */     }
/* 664 */     return "1";
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netdeclare\bs\NetNewAddRegVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
