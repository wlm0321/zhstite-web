/*     */ package WEB.com.insigma.siis.local.module.netdeclare.netdgs;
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
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetContinueAddBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetDeclarePublicBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddRegDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE10;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE11;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NetAc22;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgNewBS;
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
/*     */ 
/*     */ public class NetDgsBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Ac17 ac;
/*     */   
/*     */   public Ac17 getAc() {
/*  54 */     return this.ac;
/*     */   }
/*     */   
/*     */   public void setAc(Ac17 ac) {
/*  58 */     this.ac = ac;
/*     */   }
/*     */ 
/*     */   
/*     */   public List getNewAddRegInfo(String aaz001, String cae005) throws AppException {
/*  63 */     HBSession sess = HBUtil.getHBSession();
/*  64 */     StringBuffer buff = new StringBuffer("SELECT b.cae001,b.cae003,to_char(b.cae005,'yyyy-mm-dd') cae005,c.aab001,d.aab004,a.aab002,a.aac002,a.aac003,a.aac004,to_char(a.aac006,'yyyy-mm-dd'),to_char(a.aac007,'yyyy-mm-dd'),a.aac009,a.aac005,a.aae005,a.aae006,a.aac039,a.aac013,to_char(a.aae035,'yyyy-mm-dd'),a.aae160,a.aab001 aaz001,null aae147,a.aac014,a.aac011,a.aac015,null aac257  FROM netrep_jxv6.net_ac26@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ab01 c,ae10 d WHERE a.cae001=b.cae001 AND b.cae002='52' AND b.cae006='2' and b.cae004='1'  and c.aaz001=a.aab001 and d.aaz001=c.aaz001");
/*     */ 
/*     */     
/*  67 */     buff.append(" and 0<(select count(1) FROM netrep_jxv6.net_ac22@SB_NET_LINK  WHERE cae001=a.cae001 and aae140='30') ");
/*  68 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/*  69 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/*  71 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/*  72 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/*     */     
/*  75 */     buff.append(" order by cae005");
/*     */     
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
/*     */   
/*     */   public boolean insureAgeCheck(String aae135) throws AppException {
/*  92 */     PersonPublicBS dto = new PersonPublicBS();
/*  93 */     String sex = aae135.substring(16, 17).toString();
/*  94 */     String aac006 = aae135.substring(6, 14).toString();
/*  95 */     Long birthday = Long.valueOf(Long.parseLong(aac006.toString().substring(0, 4)) * 12L * 30L + Long.parseLong(aac006.toString().substring(4, 6)) * 30L + Long.parseLong(aac006.toString().substring(6, 8)));
/*  96 */     Long sysdate = DateUtil.sysDateToNum();
/*  97 */     Long age = Long.valueOf(sysdate.longValue() - birthday.longValue());
/*  98 */     return insureAgeCheck(age, sex);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean insureAgeCheck(Long age, String sex) throws AppException {
/* 108 */     if (sex.equalsIgnoreCase("1") && 
/* 109 */       age.longValue() >= 160000L && age.longValue() <= 600000L) {
/* 110 */       return true;
/*     */     }
/*     */     
/* 113 */     if (sex.equalsIgnoreCase("2") && 
/* 114 */       age.longValue() >= 160000L && age.longValue() <= 500000L) {
/* 115 */       return true;
/*     */     }
/*     */     
/* 118 */     return false;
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
/* 133 */     HBSession sess = HBUtil.getHBSession();
/* 134 */     String s = "0";
/* 135 */     String sql2 = "select a.* from ac02 a,ac01 b WHERE a.aac001=b.aac001 and b.aae135='" + aae135 + "' and a.aac008<>'0'";
/* 136 */     String sql1 = "select * from ac01 where aae135='" + aae135 + "'";
/* 137 */     String sql3 = "SELECT a.* FROM Ac02 a,Ac01 b where a.aac001=b.aac001 and b.aae135='" + aae135 + "' and a.aac008<>'4'";
/* 138 */     String sql4 = "SELECT a.aab001 FROM ab01 a WHERE a.aaz001 = (SELECT distinct b.aaz001 FROM ac20 b,ac01 c WHERE b.aac031='1' AND b.aac001=c.aac001 and b.aae140 not in ('13','25','27') and c.aae135='" + 
/* 139 */       aae135 + "')";
/*     */     
/* 141 */     SQLQuery sQLQuery1 = sess.createSQLQuery(sql1);
/* 142 */     SQLQuery sQLQuery2 = sess.createSQLQuery(sql2);
/* 143 */     SQLQuery sQLQuery3 = sess.createSQLQuery(sql3);
/* 144 */     SQLQuery sQLQuery4 = sess.createSQLQuery(sql4);
/* 145 */     List list1 = sQLQuery1.list();
/* 146 */     List list2 = sQLQuery2.list();
/* 147 */     List list3 = sQLQuery3.list();
/* 148 */     List<String> list4 = null;
/*     */     try {
/* 150 */       list4 = sQLQuery4.list();
/*     */       
/* 152 */       if (list1.size() < 1) {
/* 153 */         s = "0";
/* 154 */       } else if (list1.size() > 1) {
/* 155 */         s = "1";
/*     */       }
/* 157 */       else if (list2.size() < 1) {
/* 158 */         s = "2";
/*     */       }
/* 160 */       else if (list3.size() > 0 && 
/* 161 */         list4.size() > 0) {
/* 162 */         s = ((String)list4.get(0)).toString();
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 167 */     catch (Exception e) {
/* 168 */       s = "0";
/*     */     } 
/* 170 */     return s;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<NetAc22> getRegInfo(Long cae001) throws AppException {
/* 175 */     SQLQuery query = HBUtil.getHBSession().createSQLQuery("SELECT a.cae001 cae001, a.aae140 aae140,a.aaa042 aaa042,to_char(a.aac030,'yyyy-mm-dd') aac030,decode(a.azz001,'1','鏂板','鍑忓皯') azz001 FROM netrep_jxv6.net_ac22@SB_NET_LINK a WHERE a.cae001=:cae001");
/*     */     
/* 177 */     query.setLong("cae001", cae001.longValue());
/* 178 */     List<NetAc22> list = query.list();
/* 179 */     List<NetAc22> Ac22Lst = new ArrayList<NetAc22>();
/* 180 */     Iterator<NetAc22> it = list.iterator();
/* 181 */     while (it.hasNext()) {
/* 182 */       NetAc22 ac22 = new NetAc22();
/* 183 */       Object[] obj = (Object[])it.next();
/* 184 */       if (obj[0] != null) {
/* 185 */         ac22.setCAE001(Long.valueOf(obj[0].toString()));
/*     */       }
/* 187 */       if (obj[1] != null) {
/* 188 */         ac22.setAAE140(obj[1].toString());
/*     */       }
/* 190 */       if (obj[2] != null) {
/* 191 */         ac22.setAAA042(Long.valueOf(obj[2].toString()));
/*     */       }
/* 193 */       if (obj[3] != null) {
/* 194 */         ac22.setAAC030(obj[3].toString());
/*     */       }
/* 196 */       if (obj[4] != null) {
/* 197 */         ac22.setAZZ001(obj[4].toString());
/*     */       }
/*     */       
/* 200 */       Ac22Lst.add(ac22);
/*     */     } 
/* 202 */     if (Ac22Lst.size() <= 0) {
/* 203 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/* 205 */     return Ac22Lst;
/*     */   }
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/* 209 */     HBSession sess = HBUtil.getHBSession();
/* 210 */     StringBuffer buff = new StringBuffer(
/* 211 */         "SELECT distinct a.aab001 aaz001,c.aab001,d.aab004,c.eab009,d.aab301  FROM netrep_jxv6.net_ac26@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ab01 c,ae10 d WHERE a.cae001=b.cae001 AND b.cae002='52' AND b.cae006='2' and b.cae004='1'  and c.aaz001=a.aab001 and d.aaz001=c.aaz001");
/*     */     
/* 213 */     buff.append(" and 0<(select count(1) FROM netrep_jxv6.net_ac22@SB_NET_LINK  WHERE cae001=a.cae001 and aae140='30') ");
/* 214 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/* 215 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/* 217 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/* 218 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/* 220 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/* 221 */     List list = sQLQuery.list();
/* 222 */     return list;
/*     */   }
/*     */   
/*     */   public String getEzd001(Long aaz289) throws AppException {
/* 226 */     HBSession session = HBUtil.getHBSession();
/* 227 */     String sql = "SELECT a FROM Aa05 a WHERE a.aaz289=" + aaz289;
/* 228 */     Query query = session.createQuery(sql);
/* 229 */     List<Aa05> aa05Lst = query.list();
/* 230 */     String ezd001 = "00";
/* 231 */     if (aa05Lst != null && !aa05Lst.isEmpty()) {
/* 232 */       ezd001 = ((Aa05)aa05Lst.get(0)).getEzd001();
/*     */     }
/* 234 */     return ezd001;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(NetNewAddRegDTO dto) throws AppException {
/* 244 */     HBSession sess = HBUtil.getHBSession();
/* 245 */     SysCal syscal = new SysCal();
/* 246 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 247 */     NetDeclarePublicBS ndpbs = new NetDeclarePublicBS();
/* 248 */     NetContinueAddBS ncabs = new NetContinueAddBS();
/* 249 */     PersonPublicBS pbs = new PersonPublicBS();
/* 250 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 251 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 252 */     eventDto.setAaz002(dto.getAaz002());
/* 253 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 254 */     for (int i = 0; i < jList.size(); i++) {
/* 255 */       JSONObject jObj = jList.getJSONObject(i);
/* 256 */       boolean checked = jObj.getBoolean("check");
/* 257 */       if (checked) {
/* 258 */         String flag = jObj.getString("flag");
/*     */ 
/*     */         
/* 261 */         ArchiveRegVSDTO vsdto = new ArchiveRegVSDTO();
/* 262 */         Long aaz308 = null;
/* 263 */         Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 264 */         String cae006 = "5";
/* 265 */         ndpbs.updateNet_ae02(cae001, cae006);
/* 266 */         Long aab001 = Long.valueOf(jObj.getLong("aaz001"));
/*     */ 
/*     */         
/* 269 */         String aac003 = jObj.getString("aac003");
/* 270 */         String aac002 = jObj.getString("aac002");
/* 271 */         String aac004 = jObj.getString("aac004");
/* 272 */         String aac0006 = jObj.getString("aac006");
/* 273 */         String[] aa = aac0006.split("-");
/* 274 */         String aac006 = String.valueOf(aa[0]) + aa[1] + aa[2];
/* 275 */         String aac0007 = (jObj.getString("aac007") == null) ? "" : DateUtil.formatDate(HBUtil.getSysdate());
/* 276 */         String[] aaa = aac0007.split("-");
/* 277 */         String aac007 = String.valueOf(aaa[0]) + aaa[1] + aaa[2];
/*     */         
/* 279 */         String aac009 = jObj.getString("aac009");
/* 280 */         String aac005 = jObj.getString("aac005");
/* 281 */         if (aac005.equals("061"))
/* 282 */           aac005 = "06"; 
/* 283 */         String aae005 = jObj.getString("aae005");
/* 284 */         String aae006 = jObj.getString("aae006");
/* 285 */         String aac013 = jObj.getString("aac013");
/*     */ 
/*     */         
/* 288 */         Double aic020 = Double.valueOf(jObj.getDouble("aac039"));
/* 289 */         String aae147 = jObj.getString("aae147");
/* 290 */         String aac011 = jObj.getString("aac011");
/* 291 */         String aac014 = jObj.getString("aac014");
/* 292 */         String aac015 = jObj.getString("aac015");
/* 293 */         String aac257 = jObj.getString("aac257");
/* 294 */         vsdto.setAaa029("1");
/* 295 */         vsdto.setAaa084("1");
/* 296 */         vsdto.setAae147(aae147);
/* 297 */         vsdto.setAae135(aac002);
/* 298 */         vsdto.setAac004(aac004);
/* 299 */         vsdto.setAac003(aac003);
/* 300 */         vsdto.setAac006(Long.valueOf(aac006));
/* 301 */         vsdto.setAac007(Long.valueOf(aac007));
/* 302 */         vsdto.setAac009(aac009);
/* 303 */         vsdto.setAac005(aac005);
/* 304 */         vsdto.setAae005(aae005);
/* 305 */         vsdto.setAae006(aae006);
/* 306 */         vsdto.setAac011(aac011);
/* 307 */         vsdto.setAac014(aac014);
/* 308 */         vsdto.setAac015(aac015);
/* 309 */         String eac001 = pbs.createEac001();
/* 310 */         vsdto.setEac001(eac001);
/*     */         
/* 312 */         Long aac001 = checkPersonInfo(aac002);
/* 313 */         if (aac001.longValue() == 0L) {
/* 314 */           eventDto.setAaz309("AC17");
/*     */           try {
/* 316 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 317 */           } catch (Exception e) {
/* 318 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 320 */           Ac17 ac17 = new Ac17();
/*     */           try {
/* 322 */             CopyIgnoreProperty.copy(vsdto, ac17);
/* 323 */             ac17.setAac001(Long.valueOf(HBUtil.getSequence("SQ_AAC001")));
/* 324 */             ac17.setAac028("0");
/* 325 */             ac17.setAaz308(aaz308);
/* 326 */           } catch (Exception e) {
/* 327 */             throw new AppException("浠嶥TO鍒癆c17澶嶅埗灞炴€уけ璐?, e);
/*     */           } 
/* 329 */           sess.save(ac17);
/* 330 */           aac001 = ac17.getAac001();
/*     */         } else {
/* 332 */           List<Ac01> li_ac01 = sess.createQuery("from Ac01 where aac001=" + aac001).list();
/* 333 */           if (li_ac01.size() > 0)
/*     */           {
/*     */ 
/*     */             
/* 337 */             sess.update(li_ac01.get(0));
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
/* 354 */         List<NetAc22> netList = getRegInfo(cae001);
/*     */ 
/*     */         
/* 357 */         for (int j = 0; j < netList.size(); j++) {
/* 358 */           String aae140 = ((NetAc22)netList.get(j)).getAAE140();
/* 359 */           Long aaz289 = ((NetAc22)netList.get(j)).getAAA042();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 368 */           String ezd001 = getEzd001(aaz289);
/* 369 */           Long aaa042 = ((NetAc22)netList.get(j)).getAAA042();
/* 370 */           String aac0300 = ((NetAc22)netList.get(j)).getAAC030();
/* 371 */           String[] aae = aac0300.split("-");
/* 372 */           String aac030 = String.valueOf(aae[0]) + aae[1] + aae[2];
/*     */           
/* 374 */           Long aaz159 = CheckPersonInfo(aac001, aae140);
/* 375 */           if (aaz159.longValue() == 0L) {
/* 376 */             eventDto.setAaz309("AC21");
/* 377 */             Long aaz308_ac21 = null;
/*     */             try {
/* 379 */               aaz308_ac21 = BusinessLogBS.initializeBusEvent(eventDto);
/* 380 */             } catch (Exception e) {
/* 381 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 383 */             Ac21 ac21 = new Ac21();
/* 384 */             aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 385 */             ac21.setAaz159(aaz159);
/* 386 */             ac21.setAaz308(aaz308_ac21);
/* 387 */             ac21.setAac001(aac001);
/* 388 */             ac21.setAae140(aae140);
/* 389 */             if (flag.equalsIgnoreCase("0")) {
/* 390 */               ac21.setAac050("01");
/*     */             } else {
/* 392 */               ac21.setAac050("02");
/*     */             } 
/*     */             
/* 395 */             ac21.setEac070("0");
/* 396 */             ac21.setAaa027("330400");
/* 397 */             ac21.setAic001(Long.valueOf(0L));
/* 398 */             if (aae147 != null && aae147.equals("1") && ac21.getAae140().equals("10")) {
/* 399 */               ac21.setAac033(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/* 400 */               ac21.setAae030(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/* 401 */               ac21.setAab050(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/* 402 */               ac21.setAae206(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/*     */             } else {
/*     */               
/* 405 */               ac21.setAac033(syscal.getOpym());
/* 406 */               ac21.setAae030(syscal.getOpym());
/* 407 */               ac21.setAab050(syscal.getOpym());
/* 408 */               ac21.setAae206(syscal.getOpym());
/*     */             } 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 414 */             ac21.setAae036(HBUtil.getSysdate());
/* 415 */             ac21.setAae011(name);
/* 416 */             sess.save(ac21);
/*     */           } 
/*     */           
/* 419 */           String eab014 = "0";
/* 420 */           List<Ab01> li_ab01 = sess.createQuery("from Ab01 where aaz001=" + aab001).list();
/* 421 */           if (li_ab01.size() > 0) {
/* 422 */             eab014 = ((Ab01)li_ab01.get(0)).getEab014();
/*     */           }
/*     */ 
/*     */ 
/*     */           
/* 427 */           eventDto.setAaz309("AC22");
/* 428 */           Long aaz308_ac22 = null;
/*     */           try {
/* 430 */             aaz308_ac22 = 
/* 431 */               BusinessLogBS.initializeBusEvent(eventDto);
/* 432 */           } catch (Exception e) {
/* 433 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 435 */           Ac22 ac22 = new Ac22();
/* 436 */           ac22.setAaz308(aaz308_ac22);
/* 437 */           ac22.setAaz159(aaz159);
/* 438 */           ac22.setAaz001(aab001);
/* 439 */           ac22.setAac001(aac001);
/* 440 */           ac22.setAae140(aae140);
/* 441 */           ac22.setEzd001(ezd001);
/* 442 */           aaz289 = ((NetAc22)netList.get(j)).getAAA042();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 449 */           ac22.setAaz289(aaz289);
/* 450 */           ac22.setAac013(aac013);
/* 451 */           ac22.setAab033("2");
/* 452 */           if (aae147 != null && aae147.equals("1") && ac22.getAae140().equals("10")) {
/* 453 */             ac22.setAae030(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/*     */           } else {
/* 455 */             ac22.setAae030(syscal.getOpym());
/*     */           } 
/*     */           
/* 458 */           if (flag.equalsIgnoreCase("0")) {
/* 459 */             ac22.setAac050("01");
/*     */           } else {
/* 461 */             ac22.setAac050("02");
/*     */           } 
/* 463 */           ac22.setAic020(aic020);
/* 464 */           ac22.setAaz157(
/* 465 */               Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 466 */           ac22.setAae036(HBUtil.getSysdate());
/* 467 */           ac22.setAae011(name);
/* 468 */           sess.save(ac22);
/*     */         } 
/* 470 */         sess.flush();
/*     */ 
/*     */         
/* 473 */         YgDTO ydto = new YgDTO();
/* 474 */         ydto.setAaa121("A1601");
/* 475 */         ydto.setAac001(aac001.toString());
/* 476 */         ydto.setAaz001(aab001.toString());
/* 477 */         ydto.setFunctionid("A1601");
/* 478 */         ydto.setSyncStatus("I");
/* 479 */         ydto.setSystemid("003");
/* 480 */         ydto.setFromdata("0");
/* 481 */         ydto.setEae024("0");
/* 482 */         ydto.setDataversion("2");
/* 483 */         YgNewBS ygnewbs = new YgNewBS();
/* 484 */         ygnewbs.save(ydto);
/*     */ 
/*     */         
/* 487 */         NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 488 */         net.setCAE006("5");
/* 489 */         net.setCAE009("瀹℃牳閫氳繃锛?);
/* 490 */         sess.update(net);
/* 491 */         sess.flush();
/* 492 */         NETAE11 ae11 = new NETAE11();
/* 493 */         ae11.setCae001(cae001);
/* 494 */         ae11.setCae006("5");
/* 495 */         ae11.setCae007(name);
/* 496 */         ae11.setCae008(HBUtil.getSysdate());
/* 497 */         sess.save(ae11);
/* 498 */         sess.flush();
/* 499 */         ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 500 */         Sysfunction sysfun = SysfunctionManager.getModuleSysfunction();
/* 501 */         sxbs.recodeGG10(aac001, (new StringBuilder(String.valueOf(OpLogManager.getOpseno()))).toString(), sysfun.getFunctionid());
/*     */       } 
/*     */     } 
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
/*     */ 
/*     */   
/*     */   public void saveToNet(Long cae001) throws AppException {
/* 568 */     HBSession sess = HBUtil.getHBSession();
/* 569 */     NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 570 */     net.setCAE006("5");
/* 571 */     net.setCAE009("瀹℃牳閫氳繃锛?);
/* 572 */     sess.update(net);
/* 573 */     NETAE11 ae11 = new NETAE11();
/* 574 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 575 */     ae11.setCae001(cae001);
/* 576 */     ae11.setCae006("5");
/* 577 */     ae11.setCae007(name);
/* 578 */     ae11.setCae008(HBUtil.getSysdate());
/* 579 */     sess.save(ae11);
/* 580 */     sess.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetNewAddRegDTO dto) throws AppException {
/* 588 */     HBSession sess = HBUtil.getHBSession();
/* 589 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 590 */     for (int i = 0; i < jList.size(); i++) {
/* 591 */       JSONObject jObj = jList.getJSONObject(i);
/* 592 */       boolean checked = jObj.getBoolean("check");
/* 593 */       if (checked) {
/* 594 */         Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 595 */         String cae009 = jObj.getString("cae009");
/* 596 */         NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 597 */         net.setCAE006("6");
/* 598 */         net.setCAE009(cae009);
/* 599 */         sess.update(net);
/* 600 */         NETAE11 ae11 = new NETAE11();
/* 601 */         String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 602 */         ae11.setCae001(cae001);
/* 603 */         ae11.setCae006("6");
/* 604 */         ae11.setCae007(name);
/* 605 */         ae11.setCae008(HBUtil.getSysdate());
/* 606 */         ae11.setCae009(cae009);
/* 607 */         sess.save(ae11);
/* 608 */         sess.flush();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long CheckPersonInfo(Long aac001, String aae140) throws AppException {
/* 616 */     HBSession sess = HBUtil.getHBSession();
/* 617 */     SysCal syscal = new SysCal();
/*     */     
/* 619 */     Query query_1 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/* 620 */     query_1.setLong("aac001", aac001.longValue());
/* 621 */     query_1.setString("aae140", aae140);
/* 622 */     List<Ac02> ac02Lst = query_1.list();
/* 623 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 624 */       return ((Ac02)ac02Lst.get(0)).getAaz159();
/*     */     }
/* 626 */     return Long.valueOf(0L);
/*     */   }
/*     */ 
/*     */   
/*     */   public String CheckInsurance(Long cae001, String aae140) throws AppException {
/* 631 */     HBSession sess = HBUtil.getHBSession();
/* 632 */     SQLQuery query = sess.createSQLQuery("SELECT a.cae001 cae001, a.aae140 aae140,a.aaa042 aaa042,to_char(a.aac030,'yyyy-mm-dd') aac030 FROM netrep_jxv6.net_ac22@SB_NET_LINK a WHERE a.cae001=:cae001 and a.azz001='1' and a.aae140=:aae140");
/*     */ 
/*     */ 
/*     */     
/* 636 */     query.setLong("cae001", cae001.longValue());
/* 637 */     query.setString("aae140", aae140);
/* 638 */     List<NetAc22> list = query.list();
/* 639 */     Iterator<NetAc22> it = list.iterator();
/* 640 */     if (it.hasNext()) {
/* 641 */       return "0";
/*     */     }
/* 643 */     return "1";
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netdgs\NetDgsBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
