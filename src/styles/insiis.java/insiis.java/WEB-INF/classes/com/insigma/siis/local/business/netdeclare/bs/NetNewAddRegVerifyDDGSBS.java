/*     */ package WEB.com.insigma.siis.local.business.netdeclare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac17;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa05;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetContinueAddBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetDeclarePublicBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddRegDDGS2DTO;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE10;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE11;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NetAc22;
/*     */ import com.insigma.siis.local.module.insuredmgmt.archivereg.ArchiveRegVSDTO;
/*     */ import com.insigma.siis.local.module.netdeclare.netnewaddregverifyDDGS.CheckDTO;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NetNewAddRegVerifyDDGSBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Ac17 ac;
/*     */   
/*     */   public Ac17 getAc() {
/*  50 */     return this.ac;
/*     */   }
/*     */   
/*     */   public void setAc(Ac17 ac) {
/*  54 */     this.ac = ac;
/*     */   }
/*     */   
/*     */   public CheckDTO checkBaseInfo(String aae135, String aac003) throws AppException {
/*  58 */     HBSession sess = HBUtil.getHBSession();
/*  59 */     CheckDTO dto = new CheckDTO();
/*  60 */     String err = "";
/*  61 */     List<Ac01> li_ac01 = sess.createQuery("from Ac01 where aae135='" + aae135 + "'").list();
/*  62 */     if (li_ac01.size() > 1) {
/*  63 */       dto.setErr("璇ヤ汉鍛樺瓨鍦ㄤ袱鏉″強涓ゆ潯浠ヤ笂韬唤淇℃伅");
/*  64 */       return dto;
/*     */     } 
/*  66 */     if (li_ac01.size() == 1) {
/*  67 */       if (!((Ac01)li_ac01.get(0)).getAac003().equals(aac003)) {
/*  68 */         dto.setErr("璇ヤ汉鍛樺瓨鍦ㄦ湰鍦板簱淇℃伅涓庢湰娆′笂浼犵殑濮撳悕涓嶅尮閰?);
/*     */       } else {
/*  70 */         dto.setAac001(((Ac01)li_ac01.get(0)).getAac001());
/*  71 */         dto.setSex(((Ac01)li_ac01.get(0)).getAac004());
/*  72 */         Long birthday = ((Ac01)li_ac01.get(0)).getAac006();
/*  73 */         Long sysdate = DateUtil.sysDateToNum();
/*  74 */         dto.setAge(Long.valueOf(sysdate.longValue() - birthday.longValue()));
/*     */       } 
/*  76 */       return dto;
/*     */     } 
/*  78 */     return null;
/*     */   }
/*     */   
/*     */   public List getNewAddRegInfo(String aaz001, String cae005) throws AppException {
/*  82 */     HBSession sess = HBUtil.getHBSession();
/*  83 */     StringBuffer buff = new StringBuffer("SELECT b.cae001,b.cae003,to_char(b.cae005,'yyyy-mm-dd') cae005,c.aab001,d.aab004,a.aab002,a.aac002,a.aac003,a.aac004,to_char(a.aac006,'yyyy-mm-dd'),to_char(a.aac007,'yyyy-mm-dd'),a.aac009,a.aac005,a.aae005,a.aae006,a.aac039,a.aac013,to_char(a.aae035,'yyyy-mm-dd'),a.aae160,a.aab001 aaz001,decode(nvl(a.aae147,'2'),'2','0',a.aae147) aae147  FROM netrepdb_jx.net_ac21@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ab01 c,ae10 d WHERE a.cae001=b.cae001 AND b.cae002='43' AND b.cae006='2' and b.cae004='1' and a.aac050='1' and c.aaz001=a.aab001 and d.aaz001=c.aaz001");
/*     */ 
/*     */     
/*  86 */     buff.append(" and 0=(select count(1) FROM netrep_jxv6.net_ac22@SB_NET_LINK  WHERE cae001=a.cae001 and aae140<>'30')");
/*  87 */     buff.append(" and 1=(select count(1) FROM netrep_jxv6.net_ac22@SB_NET_LINK  WHERE cae001=a.cae001 ");
/*  88 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/*  89 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/*  91 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/*  92 */       buff.append(" and a.aab001 in(" + aaz001 + ")");
/*     */     }
/*     */     
/*  95 */     buff.append(" order by cae005");
/*     */     
/*  97 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/*  98 */     List list = sQLQuery.list();
/*  99 */     if (list.size() <= 0) {
/* 100 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/* 102 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean insureAgeCheck(String aae135) throws AppException {
/* 111 */     PersonPublicBS dto = new PersonPublicBS();
/* 112 */     String sex = aae135.substring(16, 17).toString();
/* 113 */     String aac006 = aae135.substring(6, 14).toString();
/* 114 */     Long birthday = Long.valueOf(Long.parseLong(aac006.toString().substring(0, 4)) * 12L * 30L + Long.parseLong(aac006.toString().substring(4, 6)) * 30L + Long.parseLong(aac006.toString().substring(6, 8)));
/* 115 */     Long sysdate = DateUtil.sysDateToNum();
/* 116 */     Long age = Long.valueOf(sysdate.longValue() - birthday.longValue());
/* 117 */     return insureAgeCheck(age, sex);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean insureAgeCheck(Long age, String sex) throws AppException {
/* 127 */     if (sex.equalsIgnoreCase("1") && 
/* 128 */       age.longValue() >= 160000L && age.longValue() <= 600000L) {
/* 129 */       return true;
/*     */     }
/*     */     
/* 132 */     if (sex.equalsIgnoreCase("2") && 
/* 133 */       age.longValue() >= 160000L && age.longValue() <= 500000L) {
/* 134 */       return true;
/*     */     }
/*     */     
/* 137 */     return false;
/*     */   }
/*     */   
/*     */   public Long getAac001(String aae135) throws AppException {
/* 141 */     HBSession sess = HBUtil.getHBSession();
/* 142 */     Query query = sess.createQuery("from Ac01 a where a.aae135=:aae135");
/* 143 */     query.setString("aae135", aae135);
/* 144 */     List<Ac01> list = query.list();
/* 145 */     if (list != null && !list.isEmpty()) {
/* 146 */       return ((Ac01)list.get(0)).getAac001();
/*     */     }
/* 148 */     return null;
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
/* 163 */     HBSession sess = HBUtil.getHBSession();
/* 164 */     String s = "0";
/* 165 */     String sql2 = "select a.* from ac02 a,ac01 b WHERE a.aac001=b.aac001 and b.aae135='" + aae135 + "' and a.aac008<>'0'";
/* 166 */     String sql1 = "select * from ac01 where aae135='" + aae135 + "'";
/* 167 */     String sql3 = "SELECT a.* FROM Ac02 a,Ac01 b where a.aac001=b.aac001 and b.aae135='" + aae135 + "' and a.aac008<>'4'";
/* 168 */     String sql4 = "SELECT a.aab001 FROM ab01 a WHERE a.aaz001 = (SELECT distinct b.aaz001 FROM ac20 b,ac01 c WHERE b.aac031='1' AND b.aac001=c.aac001 and b.aae140 not in ('13','25','27') and c.aae135='" + 
/* 169 */       aae135 + "')";
/*     */     
/* 171 */     SQLQuery sQLQuery1 = sess.createSQLQuery(sql1);
/* 172 */     SQLQuery sQLQuery2 = sess.createSQLQuery(sql2);
/* 173 */     SQLQuery sQLQuery3 = sess.createSQLQuery(sql3);
/* 174 */     SQLQuery sQLQuery4 = sess.createSQLQuery(sql4);
/* 175 */     List list1 = sQLQuery1.list();
/* 176 */     List list2 = sQLQuery2.list();
/* 177 */     List list3 = sQLQuery3.list();
/* 178 */     List<String> list4 = sQLQuery4.list();
/* 179 */     if (list1.size() < 1) {
/* 180 */       s = "0";
/* 181 */     } else if (list1.size() > 1) {
/* 182 */       s = "1";
/*     */     }
/* 184 */     else if (list2.size() < 1) {
/* 185 */       s = "2";
/*     */     }
/* 187 */     else if (list3.size() > 0 && 
/* 188 */       list4.size() > 0) {
/* 189 */       s = ((String)list4.get(0)).toString();
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 194 */     return s;
/*     */   }
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/* 198 */     HBSession sess = HBUtil.getHBSession();
/* 199 */     StringBuffer buff = new StringBuffer(
/* 200 */         "SELECT distinct a.aab001 aaz001,c.aab001,d.aab004,c.aab023  FROM netrep_jxv6.net_ac21@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ab01 c,ae10 d WHERE a.cae001=b.cae001 AND b.cae002='43' AND b.cae006='2' and b.cae004='1' and a.aac050='1' and c.aaz001=a.aab001 and d.aaz001=c.aaz001");
/*     */ 
/*     */     
/* 203 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/* 204 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/* 206 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/* 207 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/* 209 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/* 210 */     List list = sQLQuery.list();
/* 211 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getEzd001(Long aaz289) throws AppException {
/* 216 */     HBSession session = HBUtil.getHBSession();
/* 217 */     String sql = "SELECT a FROM Aa05 a WHERE a.aaz289=" + aaz289;
/* 218 */     Query query = session.createQuery(sql);
/* 219 */     List<Aa05> aa05Lst = query.list();
/* 220 */     String ezd001 = "00";
/* 221 */     if (aa05Lst != null && !aa05Lst.isEmpty()) {
/* 222 */       ezd001 = ((Aa05)aa05Lst.get(0)).getEzd001();
/*     */     }
/* 224 */     return ezd001;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<NetAc22> getRegInfo(Long cae001) throws AppException {
/* 229 */     SQLQuery query = HBUtil.getHBSession().createSQLQuery("SELECT a.cae001 cae001, a.aae140 aae140,a.aaa042 aaa042,to_char(a.aac030,'yyyy-mm-dd') aac030,decode(a.azz001,'1','鏂板','鍑忓皯') azz001 FROM netrep_jxv6.net_ac22@SB_NET_LINK a WHERE a.cae001=:cae001");
/*     */     
/* 231 */     query.setLong("cae001", cae001.longValue());
/* 232 */     List<NetAc22> list = query.list();
/* 233 */     List<NetAc22> Ac22Lst = new ArrayList<NetAc22>();
/* 234 */     Iterator<NetAc22> it = list.iterator();
/* 235 */     while (it.hasNext()) {
/* 236 */       NetAc22 ac22 = new NetAc22();
/* 237 */       Object[] obj = (Object[])it.next();
/* 238 */       if (obj[0] != null) {
/* 239 */         ac22.setCAE001(Long.valueOf(obj[0].toString()));
/*     */       }
/* 241 */       if (obj[1] != null) {
/* 242 */         ac22.setAAE140(obj[1].toString());
/*     */       }
/* 244 */       if (obj[2] != null) {
/* 245 */         ac22.setAAA042(Long.valueOf(obj[2].toString()));
/*     */       }
/* 247 */       if (obj[3] != null) {
/* 248 */         ac22.setAAC030(obj[3].toString());
/*     */       }
/* 250 */       if (obj[4] != null) {
/* 251 */         ac22.setAZZ001(obj[4].toString());
/*     */       }
/*     */       
/* 254 */       Ac22Lst.add(ac22);
/*     */     } 
/* 256 */     if (Ac22Lst.size() <= 0) {
/* 257 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/* 259 */     return Ac22Lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(NetNewAddRegDDGS2DTO dto) throws AppException {
/* 268 */     HBSession sess = HBUtil.getHBSession();
/* 269 */     SysCal syscal = new SysCal();
/* 270 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 271 */     NetDeclarePublicBS ndpbs = new NetDeclarePublicBS();
/* 272 */     NetContinueAddBS ncabs = new NetContinueAddBS();
/* 273 */     PersonPublicBS pbs = new PersonPublicBS();
/* 274 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 275 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 276 */     eventDto.setAaz002(dto.getAaz002());
/* 277 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 278 */     for (int i = 0; i < jList.size(); i++) {
/* 279 */       JSONObject jObj = jList.getJSONObject(i);
/* 280 */       boolean checked = jObj.getBoolean("check");
/* 281 */       if (checked) {
/* 282 */         String flag = jObj.getString("flag");
/*     */         
/* 284 */         if (flag.equalsIgnoreCase("0")) {
/* 285 */           ArchiveRegVSDTO vsdto = new ArchiveRegVSDTO();
/* 286 */           Long aaz308 = null;
/* 287 */           Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 288 */           String cae006 = "5";
/* 289 */           ndpbs.updateNet_ae02(cae001, cae006);
/* 290 */           Long aab001 = Long.valueOf(jObj.getLong("aaz001"));
/*     */ 
/*     */           
/* 293 */           String aac003 = jObj.getString("aac003");
/* 294 */           String aac002 = jObj.getString("aac002");
/* 295 */           String aac004 = jObj.getString("aac004");
/* 296 */           String aac006 = jObj.getString("aac006").replaceAll("-", "");
/*     */ 
/*     */           
/* 299 */           String aac0007 = jObj.getString("aac007");
/* 300 */           String[] aaa = aac0007.split("-");
/* 301 */           String aac007 = String.valueOf(aaa[0]) + aaa[1] + aaa[2];
/* 302 */           String aac009 = jObj.getString("aac009");
/* 303 */           String aac005 = jObj.getString("aac005");
/* 304 */           if (aac005.equals("061"))
/* 305 */             aac005 = "06"; 
/* 306 */           String aae005 = jObj.getString("aae005");
/* 307 */           String aae006 = jObj.getString("aae006");
/* 308 */           String aac013 = jObj.getString("aac013");
/*     */ 
/*     */           
/* 311 */           Double aic020 = Double.valueOf(jObj.getDouble("aac039"));
/* 312 */           String aae147 = jObj.getString("aae147");
/* 313 */           String aac011 = jObj.getString("aac011");
/*     */           
/* 315 */           String aac014 = jObj.getString("aac014");
/* 316 */           String aac015 = jObj.getString("aac015");
/* 317 */           String aac257 = jObj.getString("aac257");
/* 318 */           vsdto.setAaa029("1");
/* 319 */           vsdto.setAaa084("1");
/* 320 */           vsdto.setAae147(aae147);
/* 321 */           vsdto.setAae135(aac002);
/* 322 */           vsdto.setAac004(aac004);
/* 323 */           vsdto.setAac003(aac003);
/* 324 */           vsdto.setAac006(Long.valueOf(aac006));
/* 325 */           vsdto.setAac007(Long.valueOf(aac007));
/* 326 */           vsdto.setAac009(aac009);
/* 327 */           vsdto.setAac005(aac005);
/* 328 */           vsdto.setAae005(aae005);
/* 329 */           vsdto.setAae006(aae006);
/* 330 */           vsdto.setAac011(aac011);
/* 331 */           vsdto.setAac014(aac014);
/* 332 */           vsdto.setAac015(aac015);
/*     */           
/* 334 */           String eac001 = pbs.createEac001();
/* 335 */           vsdto.setEac001(eac001);
/*     */           
/* 337 */           Long aac001 = checkPersonInfo(aac002);
/* 338 */           if (aac001.longValue() == 0L) {
/* 339 */             eventDto.setAaz309("AC17");
/*     */             try {
/* 341 */               aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 342 */             } catch (Exception e) {
/* 343 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 345 */             Ac17 ac17 = new Ac17();
/*     */             try {
/* 347 */               CopyIgnoreProperty.copy(vsdto, ac17);
/* 348 */               ac17.setAac001(Long.valueOf(HBUtil.getSequence("SQ_AAC001")));
/* 349 */               ac17.setAac028("0");
/* 350 */               ac17.setAaz308(aaz308);
/* 351 */             } catch (Exception e) {
/* 352 */               throw new AppException("浠嶥TO鍒癆c17澶嶅埗灞炴€уけ璐?, e);
/*     */             } 
/* 354 */             sess.save(ac17);
/* 355 */             aac001 = ac17.getAac001();
/*     */           } else {
/* 357 */             List<Ac01> li_ac01 = sess.createQuery("from Ac01 where aac001=" + aac001).list();
/* 358 */             if (li_ac01.size() > 0) {
/* 359 */               ((Ac01)li_ac01.get(0)).setAac011(aac011);
/* 360 */               ((Ac01)li_ac01.get(0)).setAac014(aac014);
/* 361 */               ((Ac01)li_ac01.get(0)).setAac015(aac015);
/* 362 */               sess.update(li_ac01.get(0));
/*     */             } 
/*     */           } 
/* 365 */           List<Ac10> li_ac10 = sess.createQuery("from Ac10 where aac155='AAC257' and aac001=" + aac001).list();
/* 366 */           if (li_ac10.isEmpty() || li_ac10.size() == 0) {
/* 367 */             Ac10 ac10 = new Ac10();
/* 368 */             ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 369 */             ac10.setAac155("AAC257");
/* 370 */             ac10.setAac001(aac001);
/* 371 */             ac10.setAac156(aac257);
/* 372 */             sess.save(ac10);
/*     */           } else {
/* 374 */             ((Ac10)li_ac10.get(0)).setAac156(aac257);
/* 375 */             sess.update(li_ac10.get(0));
/*     */           } 
/*     */           
/* 378 */           List<NetAc22> netList = getRegInfo(cae001);
/*     */ 
/*     */           
/* 381 */           for (int j = 0; j < netList.size(); j++) {
/* 382 */             String aae140 = ((NetAc22)netList.get(j)).getAAE140();
/* 383 */             Long aaz289 = ((NetAc22)netList.get(j)).getAAA042();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 392 */             String ezd001 = getEzd001(aaz289);
/* 393 */             Long aaa042 = ((NetAc22)netList.get(j)).getAAA042();
/* 394 */             String aac030 = ((NetAc22)netList.get(j)).getAAC030().replaceAll("-", "");
/*     */ 
/*     */ 
/*     */             
/* 398 */             Long aaz159 = CheckPersonInfo(aac001, aae140);
/* 399 */             if (aaz159.longValue() == 0L) {
/* 400 */               eventDto.setAaz309("AC21");
/* 401 */               Long aaz308_ac21 = null;
/*     */               try {
/* 403 */                 aaz308_ac21 = BusinessLogBS.initializeBusEvent(eventDto);
/* 404 */               } catch (Exception e) {
/* 405 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */               } 
/* 407 */               Ac21 ac21 = new Ac21();
/* 408 */               aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 409 */               ac21.setAaz159(aaz159);
/* 410 */               ac21.setAaz308(aaz308_ac21);
/* 411 */               ac21.setAac001(aac001);
/* 412 */               ac21.setAae140(aae140);
/* 413 */               ac21.setAac050("01");
/* 414 */               ac21.setEac070("0");
/* 415 */               ac21.setAaa027("330400");
/* 416 */               ac21.setAic001(Long.valueOf(0L));
/* 417 */               if (aae147 != null && aae147.equals("1") && ac21.getAae140().equals("10")) {
/* 418 */                 ac21.setAac033(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/* 419 */                 ac21.setAae030(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/* 420 */                 ac21.setAab050(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/* 421 */                 ac21.setAae206(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/*     */               } else {
/*     */                 
/* 424 */                 ac21.setAac033(syscal.getOpym());
/* 425 */                 ac21.setAae030(syscal.getOpym());
/* 426 */                 ac21.setAab050(syscal.getOpym());
/* 427 */                 ac21.setAae206(syscal.getOpym());
/*     */               } 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 433 */               ac21.setAae036(HBUtil.getSysdate());
/* 434 */               ac21.setAae011(name);
/* 435 */               sess.save(ac21);
/*     */             } 
/*     */ 
/*     */ 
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
/* 456 */             ac22.setEac066("130");
/* 457 */             ac22.setEzd001(ezd001);
/* 458 */             aaz289 = ((NetAc22)netList.get(j)).getAAA042();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 465 */             ac22.setAaz289(aaz289);
/* 466 */             ac22.setAac013(aac013);
/* 467 */             ac22.setAab033("2");
/* 468 */             if (aae147 != null && aae147.equals("1") && ac22.getAae140().equals("10")) {
/* 469 */               ac22.setAae030(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/*     */             } else {
/* 471 */               ac22.setAae030(syscal.getOpym());
/*     */             } 
/* 473 */             ac22.setAac050("01");
/* 474 */             if (aae140.substring(0, 1).equalsIgnoreCase("2")) {
/* 475 */               ac22.setAic020(bs.getAic020ByPayBaseControl(aaz289, syscal.getOpym()).getAae180_lower());
/*     */             } else {
/* 477 */               ac22.setAic020(aic020);
/*     */             } 
/* 479 */             ac22.setAaz157(
/* 480 */                 Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 481 */             ac22.setAae036(HBUtil.getSysdate());
/* 482 */             ac22.setAae011(name);
/* 483 */             sess.save(ac22);
/*     */           } 
/* 485 */           sess.flush();
/*     */           
/* 487 */           NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 488 */           net.setCAE006("5");
/* 489 */           net.setCAE009("瀹℃牳閫氳繃锛?);
/* 490 */           sess.update(net);
/* 491 */           sess.flush();
/* 492 */           NETAE11 ae11 = new NETAE11();
/* 493 */           ae11.setCae001(cae001);
/* 494 */           ae11.setCae006("5");
/* 495 */           ae11.setCae007(name);
/* 496 */           ae11.setCae008(HBUtil.getSysdate());
/* 497 */           sess.save(ae11);
/* 498 */           sess.flush();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 505 */     sess.flush();
/*     */   }
/*     */ 
/*     */   
/*     */   public Long checkPersonInfo(String aae135) throws AppException {
/* 510 */     Query query = HBUtil.getHBSession().createQuery(
/* 511 */         "from Ac01 a where a.aae135=:aae135");
/* 512 */     query.setString("aae135", aae135);
/* 513 */     List<Ac01> ac01Lst = query.list();
/* 514 */     if (ac01Lst != null && !ac01Lst.isEmpty()) {
/* 515 */       return ((Ac01)ac01Lst.get(0)).getAac001();
/*     */     }
/* 517 */     return Long.valueOf(0L);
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
/* 531 */     Query query = HBUtil.getHBSession().createQuery(
/* 532 */         "from Ac17 a where a.aaz308=:aaz308");
/* 533 */     query.setLong("aaz308", aaz308.longValue());
/* 534 */     List<Ac17> list = query.list();
/* 535 */     this.ac = list.get(0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 544 */     Ac01 ac01 = new Ac01();
/* 545 */     Ac10 ac10 = new Ac10();
/*     */     
/* 547 */     HBSession sess = HBUtil.getHBSession();
/* 548 */     if (this.ac.getEac101() != null && 
/* 549 */       !this.ac.getEac101().toString().equalsIgnoreCase("")) {
/* 550 */       String aaz305 = HBUtil.getSequence("SQ_AAZ305");
/* 551 */       ac10.setAaz305(Long.valueOf(aaz305));
/* 552 */       ac10.setAac155("EAC101");
/* 553 */       ac10.setAac156(this.ac.getEac101());
/* 554 */       sess.save(ac10);
/*     */     } 
/* 556 */     BeanUtil.propertyCopy(this.ac, ac01);
/* 557 */     sess.save(ac01);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveToNet(Long cae001) throws AppException {
/* 566 */     HBSession sess = HBUtil.getHBSession();
/* 567 */     NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 568 */     net.setCAE006("5");
/* 569 */     net.setCAE009("瀹℃牳閫氳繃锛?);
/* 570 */     sess.update(net);
/* 571 */     NETAE11 ae11 = new NETAE11();
/* 572 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 573 */     ae11.setCae001(cae001);
/* 574 */     ae11.setCae006("5");
/* 575 */     ae11.setCae007(name);
/* 576 */     ae11.setCae008(HBUtil.getSysdate());
/* 577 */     sess.save(ae11);
/* 578 */     sess.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetNewAddRegDDGS2DTO dto) throws AppException {
/* 586 */     HBSession sess = HBUtil.getHBSession();
/* 587 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 588 */     for (int i = 0; i < jList.size(); i++) {
/* 589 */       JSONObject jObj = jList.getJSONObject(i);
/* 590 */       boolean checked = jObj.getBoolean("check");
/* 591 */       if (checked) {
/* 592 */         Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 593 */         String cae009 = jObj.getString("cae009");
/* 594 */         NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 595 */         net.setCAE006("6");
/* 596 */         net.setCAE009(cae009);
/* 597 */         sess.update(net);
/* 598 */         NETAE11 ae11 = new NETAE11();
/* 599 */         String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 600 */         ae11.setCae001(cae001);
/* 601 */         ae11.setCae006("6");
/* 602 */         ae11.setCae007(name);
/* 603 */         ae11.setCae008(HBUtil.getSysdate());
/* 604 */         ae11.setCae009(cae009);
/* 605 */         sess.save(ae11);
/* 606 */         sess.flush();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long CheckPersonInfo(Long aac001, String aae140) throws AppException {
/* 614 */     HBSession sess = HBUtil.getHBSession();
/* 615 */     SysCal syscal = new SysCal();
/*     */     
/* 617 */     Query query_1 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/* 618 */     query_1.setLong("aac001", aac001.longValue());
/* 619 */     query_1.setString("aae140", aae140);
/* 620 */     List<Ac02> ac02Lst = query_1.list();
/* 621 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 622 */       return ((Ac02)ac02Lst.get(0)).getAaz159();
/*     */     }
/* 624 */     return Long.valueOf(0L);
/*     */   }
/*     */ 
/*     */   
/*     */   public String CheckInsurance(Long cae001, String aae140) throws AppException {
/* 629 */     HBSession sess = HBUtil.getHBSession();
/* 630 */     SQLQuery query = sess.createSQLQuery("SELECT a.cae001 cae001, a.aae140 aae140,a.aaa042 aaa042,to_char(a.aac030,'yyyy-mm-dd') aac030 FROM netrep_jxv6.net_ac22@SB_NET_LINK a WHERE a.cae001=:cae001 and a.azz001='1' and a.aae140=:aae140");
/*     */ 
/*     */ 
/*     */     
/* 634 */     query.setLong("cae001", cae001.longValue());
/* 635 */     query.setString("aae140", aae140);
/* 636 */     List<NetAc22> list = query.list();
/* 637 */     Iterator<NetAc22> it = list.iterator();
/* 638 */     if (it.hasNext()) {
/* 639 */       return "0";
/*     */     }
/* 641 */     return "1";
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netdeclare\bs\NetNewAddRegVerifyDDGSBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
