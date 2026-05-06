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
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddReg2DTO;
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
/*     */ public class NetNewAddRegVerifyTwoBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Ac17 ac;
/*     */   
/*     */   public List getNewAddRegInfo(String aaz001, String cae005) throws AppException {
/*  52 */     HBSession sess = HBUtil.getHBSession();
/*  53 */     StringBuffer buff = new StringBuffer("SELECT a.aac014,a.aac011,a.aac015,a.aac257,b.cae001,b.cae003,to_char(b.cae005,'yyyy-mm-dd') cae005,c.aab001,d.aab004,a.aab002,a.aac002,a.aac003,a.aac004,to_char(a.aac006,'yyyy-mm-dd'),to_char(a.aac007,'yyyy-mm-dd'),a.aac009,a.aac005,a.aae005,a.aae006,a.aac039,a.aac013,to_char(a.aae035,'yyyy-mm-dd'),a.aae160,a.aab001 aaz001,decode(nvl(a.aae147,'2'),'2','0',a.aae147) aae147  FROM netrep_jxv6.net_ac21@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ab01 c,ae10 d WHERE a.cae001=b.cae001 AND b.cae002='43' AND b.cae006='2' and b.cae004='1' and a.aac050='1' and c.aaz001=a.aab001 and d.aaz001=c.aaz001");
/*     */ 
/*     */     
/*  56 */     buff.append(" and 0<(select count(1) FROM netrep_jxv6.net_ac22@SB_NET_LINK  WHERE cae001=a.cae001 and aae140<>'30') ");
/*  57 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/*  58 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/*  60 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/*  61 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/*     */     
/*  64 */     buff.append(" order by cae005");
/*     */     
/*  66 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/*  67 */     List list = sQLQuery.list();
/*  68 */     if (list.size() <= 0) {
/*  69 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/*  71 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean insureAgeCheck(String aae135) throws AppException {
/*  80 */     PersonPublicBS dto = new PersonPublicBS();
/*  81 */     String sex = aae135.substring(16, 17).toString();
/*  82 */     String aac006 = aae135.substring(6, 14).toString();
/*  83 */     Long birthday = Long.valueOf(Long.parseLong(aac006.toString().substring(0, 4)) * 12L * 30L + Long.parseLong(aac006.toString().substring(4, 6)) * 30L + Long.parseLong(aac006.toString().substring(6, 8)));
/*  84 */     Long sysdate = DateUtil.sysDateToNum();
/*  85 */     Long age = Long.valueOf(sysdate.longValue() - birthday.longValue());
/*  86 */     return insureAgeCheck(age, sex);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean insureAgeCheck(Long age, String sex) throws AppException {
/*  96 */     if (sex.equalsIgnoreCase("1") && 
/*  97 */       age.longValue() >= 160000L && age.longValue() <= 600000L) {
/*  98 */       return true;
/*     */     }
/*     */     
/* 101 */     if (sex.equalsIgnoreCase("2") && 
/* 102 */       age.longValue() >= 160000L && age.longValue() <= 500000L) {
/* 103 */       return true;
/*     */     }
/*     */     
/* 106 */     return false;
/*     */   }
/*     */   
/*     */   public Long getAac001(String aae135) throws AppException {
/* 110 */     HBSession sess = HBUtil.getHBSession();
/* 111 */     Query query = sess.createQuery("from Ac01 a where a.aae135=:aae135");
/* 112 */     query.setString("aae135", aae135);
/* 113 */     List<Ac01> list = query.list();
/* 114 */     if (list != null && !list.isEmpty()) {
/* 115 */       return ((Ac01)list.get(0)).getAac001();
/*     */     }
/* 117 */     return null;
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
/* 132 */     HBSession sess = HBUtil.getHBSession();
/* 133 */     String s = "0";
/* 134 */     String sql2 = "select a.* from ac02 a,ac01 b WHERE a.aac001=b.aac001 and b.aae135='" + aae135 + "' and a.aac008<>'0'";
/* 135 */     String sql1 = "select * from ac01 where aae135='" + aae135 + "'";
/* 136 */     String sql3 = "SELECT a.* FROM Ac02 a,Ac01 b where a.aac001=b.aac001 and b.aae135='" + aae135 + "' and a.aac008<>'4'";
/* 137 */     String sql4 = "SELECT a.aab001 FROM ab01 a WHERE a.aaz001 = (SELECT distinct b.aaz001 FROM ac20 b,ac01 c WHERE b.aac031='1' AND b.aac001=c.aac001 and b.aae140 not in ('13','25') and c.aae135='" + 
/* 138 */       aae135 + "')";
/*     */     
/* 140 */     SQLQuery sQLQuery1 = sess.createSQLQuery(sql1);
/* 141 */     SQLQuery sQLQuery2 = sess.createSQLQuery(sql2);
/* 142 */     SQLQuery sQLQuery3 = sess.createSQLQuery(sql3);
/* 143 */     SQLQuery sQLQuery4 = sess.createSQLQuery(sql4);
/* 144 */     List list1 = sQLQuery1.list();
/* 145 */     List list2 = sQLQuery2.list();
/* 146 */     List list3 = sQLQuery3.list();
/* 147 */     List<String> list4 = sQLQuery4.list();
/* 148 */     if (list1.size() < 1) {
/* 149 */       s = "0";
/* 150 */     } else if (list1.size() > 1) {
/* 151 */       s = "1";
/*     */     }
/* 153 */     else if (list2.size() < 1) {
/* 154 */       s = "2";
/*     */     }
/* 156 */     else if (list3.size() > 0 && 
/* 157 */       list4.size() > 0) {
/* 158 */       s = ((String)list4.get(0)).toString();
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 163 */     return s;
/*     */   }
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/* 167 */     HBSession sess = HBUtil.getHBSession();
/* 168 */     StringBuffer buff = new StringBuffer(
/* 169 */         "SELECT distinct a.aab001 aaz001,c.aab001,d.aab004,c.aab023  FROM netrep_jxv6.net_ac21@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ab01 c,ae10 d WHERE a.cae001=b.cae001 AND b.cae002='43' AND b.cae006='2' and b.cae004='1' and a.aac050='1' and c.aaz001=a.aab001 and d.aaz001=c.aaz001");
/*     */     
/* 171 */     buff.append(" and 0<(select count(1) FROM netrep_jxv6.net_ac22@SB_NET_LINK  WHERE cae001=a.cae001 and aae140<>'30') ");
/* 172 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/* 173 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/* 175 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/* 176 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/* 178 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/* 179 */     List list = sQLQuery.list();
/* 180 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getEzd001(Long aaz289) throws AppException {
/* 185 */     HBSession session = HBUtil.getHBSession();
/* 186 */     String sql = "SELECT a FROM Aa05 a WHERE a.aaz289=" + aaz289;
/* 187 */     Query query = session.createQuery(sql);
/* 188 */     List<Aa05> aa05Lst = query.list();
/* 189 */     String ezd001 = "00";
/* 190 */     if (aa05Lst != null && !aa05Lst.isEmpty()) {
/* 191 */       ezd001 = ((Aa05)aa05Lst.get(0)).getEzd001();
/*     */     }
/* 193 */     return ezd001;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<NetAc22> getRegInfo(Long cae001) throws AppException {
/* 198 */     SQLQuery query = HBUtil.getHBSession().createSQLQuery("SELECT a.cae001 cae001, a.aae140 aae140,a.aaa042 aaa042,to_char(a.aac030,'yyyy-mm-dd') aac030,decode(a.azz001,'1','鏂板','鍑忓皯') azz001 FROM netrep_jxv6.net_ac22@SB_NET_LINK a WHERE a.cae001=:cae001");
/*     */     
/* 200 */     query.setLong("cae001", cae001.longValue());
/* 201 */     List<NetAc22> list = query.list();
/* 202 */     List<NetAc22> Ac22Lst = new ArrayList<NetAc22>();
/* 203 */     Iterator<NetAc22> it = list.iterator();
/* 204 */     while (it.hasNext()) {
/* 205 */       NetAc22 ac22 = new NetAc22();
/* 206 */       Object[] obj = (Object[])it.next();
/* 207 */       if (obj[0] != null) {
/* 208 */         ac22.setCAE001(Long.valueOf(obj[0].toString()));
/*     */       }
/* 210 */       if (obj[1] != null) {
/* 211 */         ac22.setAAE140(obj[1].toString());
/*     */       }
/* 213 */       if (obj[2] != null) {
/* 214 */         ac22.setAAA042(Long.valueOf(obj[2].toString()));
/*     */       }
/* 216 */       if (obj[3] != null) {
/* 217 */         ac22.setAAC030(obj[3].toString());
/*     */       }
/* 219 */       if (obj[4] != null) {
/* 220 */         ac22.setAZZ001(obj[4].toString());
/*     */       }
/*     */       
/* 223 */       Ac22Lst.add(ac22);
/*     */     } 
/* 225 */     if (Ac22Lst.size() <= 0) {
/* 226 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/* 228 */     return Ac22Lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(List<NetNewAddReg2DTO> dto, Long aaz002) throws AppException {
/* 237 */     HBSession sess = HBUtil.getHBSession();
/* 238 */     SysCal syscal = new SysCal();
/* 239 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 240 */     NetDeclarePublicBS ndpbs = new NetDeclarePublicBS();
/* 241 */     NetContinueAddBS ncabs = new NetContinueAddBS();
/* 242 */     PersonPublicBS pbs = new PersonPublicBS();
/* 243 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 244 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*     */     
/* 246 */     eventDto.setAaz002(aaz002);
/*     */     
/* 248 */     for (int i = 0; i < dto.size(); i++) {
/*     */ 
/*     */       
/* 251 */       boolean checked = ((NetNewAddReg2DTO)dto.get(i)).isCheck();
/* 252 */       if (checked) {
/* 253 */         String flag = ((NetNewAddReg2DTO)dto.get(i)).getFlag();
/*     */         
/* 255 */         if (flag.equalsIgnoreCase("0")) {
/* 256 */           ArchiveRegVSDTO vsdto = new ArchiveRegVSDTO();
/* 257 */           Long aaz308 = null;
/* 258 */           Long cae001 = Long.valueOf(((NetNewAddReg2DTO)dto.get(i)).getCae001().trim());
/* 259 */           String cae006 = "5";
/* 260 */           ndpbs.updateNet_ae02(cae001, cae006);
/* 261 */           Long aab001 = Long.valueOf(((NetNewAddReg2DTO)dto.get(i)).getAaz001().trim());
/*     */ 
/*     */           
/* 264 */           String aac003 = ((NetNewAddReg2DTO)dto.get(i)).getAac003();
/* 265 */           String aac002 = ((NetNewAddReg2DTO)dto.get(i)).getAac002();
/* 266 */           String aac004 = ((NetNewAddReg2DTO)dto.get(i)).getAac004();
/* 267 */           String aac0006 = ((NetNewAddReg2DTO)dto.get(i)).getAac006();
/* 268 */           String[] aa = aac0006.split("-");
/* 269 */           String aac006 = String.valueOf(aa[0]) + aa[1] + aa[2];
/* 270 */           String aac0007 = ((NetNewAddReg2DTO)dto.get(i)).getAac007();
/* 271 */           String[] aaa = aac0007.split("-");
/* 272 */           String aac007 = String.valueOf(aaa[0]) + aaa[1] + aaa[2];
/* 273 */           String aac009 = ((NetNewAddReg2DTO)dto.get(i)).getAac009();
/* 274 */           String aac005 = ((NetNewAddReg2DTO)dto.get(i)).getAac005();
/* 275 */           String aae005 = ((NetNewAddReg2DTO)dto.get(i)).getAae005();
/* 276 */           String aae006 = ((NetNewAddReg2DTO)dto.get(i)).getAae006();
/* 277 */           String aac013 = ((NetNewAddReg2DTO)dto.get(i)).getAac013();
/* 278 */           String aac011 = ((NetNewAddReg2DTO)dto.get(i)).getAac011();
/*     */           
/* 280 */           String aac014 = ((NetNewAddReg2DTO)dto.get(i)).getAac014();
/* 281 */           String aac015 = ((NetNewAddReg2DTO)dto.get(i)).getAac015();
/* 282 */           String aac257 = ((NetNewAddReg2DTO)dto.get(i)).getAac257();
/*     */ 
/*     */           
/* 285 */           Double aic020 = Double.valueOf(((NetNewAddReg2DTO)dto.get(i)).getAac039().trim());
/* 286 */           String aae147 = ((NetNewAddReg2DTO)dto.get(i)).getAae147();
/* 287 */           vsdto.setAaa029("1");
/* 288 */           vsdto.setAaa084("1");
/* 289 */           vsdto.setAae147(aae147);
/* 290 */           vsdto.setAae135(aac002);
/* 291 */           vsdto.setAac004(aac004);
/* 292 */           vsdto.setAac003(aac003);
/* 293 */           vsdto.setAac006(Long.valueOf(aac006));
/* 294 */           vsdto.setAac007(Long.valueOf(aac007));
/* 295 */           vsdto.setAac009(aac009);
/* 296 */           vsdto.setAac005(aac005);
/* 297 */           vsdto.setAae005(aae005);
/* 298 */           vsdto.setAae006(aae006);
/* 299 */           vsdto.setAac011(aac011);
/* 300 */           vsdto.setAac014(aac014);
/* 301 */           vsdto.setAac015(aac015);
/* 302 */           String eac001 = pbs.createEac001();
/* 303 */           vsdto.setEac001(eac001);
/*     */           
/* 305 */           Long aac001 = checkPersonInfo(aac002);
/* 306 */           if (aac001.longValue() == 0L) {
/* 307 */             eventDto.setAaz309("AC17");
/*     */             try {
/* 309 */               aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 310 */             } catch (Exception e) {
/* 311 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 313 */             Ac17 ac17 = new Ac17();
/*     */             try {
/* 315 */               CopyIgnoreProperty.copy(vsdto, ac17);
/* 316 */               aac001 = Long.valueOf(HBUtil.getSequence("SQ_AAC001"));
/* 317 */               ac17.setAac001(aac001);
/* 318 */               ac17.setAac028("0");
/* 319 */               ac17.setAaz308(aaz308);
/* 320 */             } catch (Exception e) {
/* 321 */               throw new AppException("浠嶥TO鍒癆c17澶嶅埗灞炴€уけ璐?, e);
/*     */             } 
/* 323 */             sess.save(ac17);
/* 324 */             aac001 = ac17.getAac001();
/*     */           } 
/* 326 */           List<Ac10> li_ac10 = sess.createQuery("from Ac10 where aac155='AAC257' and aac001=" + aac001).list();
/* 327 */           if (li_ac10.isEmpty() || li_ac10.size() == 0) {
/* 328 */             Ac10 ac10 = new Ac10();
/* 329 */             ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 330 */             ac10.setAac155("AAC257");
/* 331 */             ac10.setAac001(aac001);
/* 332 */             ac10.setAac156(aac257);
/* 333 */             sess.save(ac10);
/*     */           } else {
/* 335 */             ((Ac10)li_ac10.get(0)).setAac156(aac257);
/* 336 */             sess.update(li_ac10.get(0));
/*     */           } 
/* 338 */           ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 339 */           Sysfunction sysfun = SysfunctionManager.getModuleSysfunction();
/* 340 */           sxbs.recodeGG10(aac001, (new StringBuilder(String.valueOf(OpLogManager.getOpseno()))).toString(), sysfun.getFunctionid());
/* 341 */           List<NetAc22> netList = getRegInfo(cae001);
/*     */ 
/*     */           
/* 344 */           for (int j = 0; j < netList.size(); j++) {
/*     */             
/* 346 */             String aae140 = ((NetAc22)netList.get(j)).getAAE140();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 355 */             if (aae140.equals("50")) {
/* 356 */               WSSBDY.tongyonjiaoxinzeng(cae001, aic020, aac001, aac003, aac002, eac001);
/*     */             }
/* 358 */             Long aaz289 = ((NetAc22)netList.get(j)).getAAA042();
/* 359 */             String ezd001 = getEzd001(aaz289);
/* 360 */             Long aaa042 = ((NetAc22)netList.get(j)).getAAA042();
/* 361 */             String aac0300 = ((NetAc22)netList.get(j)).getAAC030();
/* 362 */             String[] aae = aac0300.split("-");
/* 363 */             String aac030 = String.valueOf(aae[0]) + aae[1] + aae[2];
/*     */             
/* 365 */             Long aaz159 = CheckPersonInfo(aac001, aae140);
/* 366 */             if (aaz159.longValue() == 0L) {
/* 367 */               eventDto.setAaz309("AC21");
/* 368 */               Long aaz308_ac21 = null;
/*     */               try {
/* 370 */                 aaz308_ac21 = BusinessLogBS.initializeBusEvent(eventDto);
/* 371 */               } catch (Exception e) {
/* 372 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */               } 
/* 374 */               Ac21 ac21 = new Ac21();
/* 375 */               aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 376 */               ac21.setAaz159(aaz159);
/* 377 */               ac21.setAaz308(aaz308_ac21);
/* 378 */               ac21.setAac001(aac001);
/* 379 */               ac21.setAae140(aae140);
/* 380 */               ac21.setAac050("01");
/* 381 */               ac21.setEac070("0");
/* 382 */               ac21.setAaa027("330400");
/* 383 */               ac21.setAic001(Long.valueOf(0L));
/* 384 */               if (aae147 != null && aae147.equals("1") && ac21.getAae140().equals("10")) {
/* 385 */                 ac21.setAac033(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/* 386 */                 ac21.setAae030(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/* 387 */                 ac21.setAab050(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/* 388 */                 ac21.setAae206(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/*     */               } else {
/*     */                 
/* 391 */                 ac21.setAac033(syscal.getOpym());
/* 392 */                 ac21.setAae030(syscal.getOpym());
/* 393 */                 ac21.setAab050(syscal.getOpym());
/* 394 */                 ac21.setAae206(syscal.getOpym());
/*     */               } 
/* 396 */               ac21.setAae036(HBUtil.getSysdate());
/* 397 */               ac21.setAae011(name);
/* 398 */               sess.save(ac21);
/*     */             } 
/*     */             
/* 401 */             String eab014 = "0";
/* 402 */             List<Ab01> li_ab01 = sess.createQuery("from Ab01 where aaz001=" + aab001).list();
/* 403 */             if (li_ab01.size() > 0) {
/* 404 */               eab014 = ((Ab01)li_ab01.get(0)).getEab014();
/*     */             }
/*     */ 
/*     */ 
/*     */             
/* 409 */             eventDto.setAaz309("AC22");
/* 410 */             Long aaz308_ac22 = null;
/*     */             try {
/* 412 */               aaz308_ac22 = 
/* 413 */                 BusinessLogBS.initializeBusEvent(eventDto);
/* 414 */             } catch (Exception e) {
/* 415 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 417 */             Ac22 ac22 = new Ac22();
/* 418 */             ac22.setAaz308(aaz308_ac22);
/* 419 */             ac22.setAaz159(aaz159);
/* 420 */             ac22.setAaz001(aab001);
/* 421 */             ac22.setAac001(aac001);
/* 422 */             ac22.setAae140(aae140);
/* 423 */             ac22.setEzd001(ezd001);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 429 */             aaz289 = ((NetAc22)netList.get(j)).getAAA042();
/* 430 */             ac22.setAaz289(aaz289);
/* 431 */             ac22.setAac013(aac013);
/* 432 */             ac22.setAab033("2");
/* 433 */             if (aae147 != null && aae147.equals("1") && ac22.getAae140().equals("10")) {
/* 434 */               ac22.setAae030(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/*     */             } else {
/* 436 */               ac22.setAae030(syscal.getOpym());
/*     */             } 
/* 438 */             ac22.setAac050("01");
/* 439 */             if (aae140.substring(0, 1).equalsIgnoreCase("2")) {
/* 440 */               if (eab014.equals("8") || aae140.equalsIgnoreCase("22") || aae140.equalsIgnoreCase("23")) {
/* 441 */                 ac22.setAic020(bs.getAic020ByPayBaseControl(aaz289, syscal.getOpym()).getAae180_lower());
/*     */               } else {
/* 443 */                 ac22.setAic020(aic020);
/*     */               } 
/*     */             } else {
/* 446 */               ac22.setAic020(aic020);
/*     */             } 
/* 448 */             ac22.setAaz157(
/* 449 */                 Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 450 */             ac22.setAae036(HBUtil.getSysdate());
/* 451 */             ac22.setAae011(name);
/* 452 */             sess.save(ac22);
/*     */           } 
/* 454 */           sess.flush();
/*     */           
/* 456 */           NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 457 */           net.setCAE006("5");
/* 458 */           net.setCAE009("瀹℃牳閫氳繃锛?);
/* 459 */           sess.update(net);
/* 460 */           sess.flush();
/* 461 */           NETAE11 ae11 = new NETAE11();
/* 462 */           ae11.setCae001(cae001);
/* 463 */           ae11.setCae006("5");
/* 464 */           ae11.setCae007(name);
/* 465 */           ae11.setCae008(HBUtil.getSysdate());
/* 466 */           sess.save(ae11);
/* 467 */           sess.flush();
/*     */         } 
/*     */       } 
/*     */     } 
/* 471 */     sess.flush();
/*     */   }
/*     */ 
/*     */   
/*     */   public Long checkPersonInfo(String aae135) throws AppException {
/* 476 */     Query query = HBUtil.getHBSession().createQuery(
/* 477 */         "from Ac01 a where a.aae135=:aae135");
/* 478 */     query.setString("aae135", aae135);
/* 479 */     List<Ac01> ac01Lst = query.list();
/* 480 */     if (ac01Lst != null && !ac01Lst.isEmpty()) {
/* 481 */       return ((Ac01)ac01Lst.get(0)).getAac001();
/*     */     }
/* 483 */     return Long.valueOf(0L);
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
/* 497 */     Query query = HBUtil.getHBSession().createQuery(
/* 498 */         "from Ac17 a where a.aaz308=:aaz308");
/* 499 */     query.setLong("aaz308", aaz308.longValue());
/* 500 */     List<Ac17> list = query.list();
/* 501 */     this.ac = list.get(0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 510 */     Ac01 ac01 = new Ac01();
/* 511 */     Ac10 ac10 = new Ac10();
/*     */     
/* 513 */     HBSession sess = HBUtil.getHBSession();
/* 514 */     if (this.ac.getEac101() != null && 
/* 515 */       !this.ac.getEac101().toString().equalsIgnoreCase("")) {
/* 516 */       String aaz305 = HBUtil.getSequence("SQ_AAZ305");
/* 517 */       ac10.setAaz305(Long.valueOf(aaz305));
/* 518 */       ac10.setAac155("EAC101");
/* 519 */       ac10.setAac156(this.ac.getEac101());
/* 520 */       sess.save(ac10);
/*     */     } 
/* 522 */     BeanUtil.propertyCopy(this.ac, ac01);
/* 523 */     sess.save(ac01);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveToNet(Long cae001) throws AppException {
/* 532 */     HBSession sess = HBUtil.getHBSession();
/* 533 */     NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 534 */     net.setCAE006("5");
/* 535 */     net.setCAE009("瀹℃牳閫氳繃锛?);
/* 536 */     sess.update(net);
/* 537 */     NETAE11 ae11 = new NETAE11();
/* 538 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 539 */     ae11.setCae001(cae001);
/* 540 */     ae11.setCae006("5");
/* 541 */     ae11.setCae007(name);
/* 542 */     ae11.setCae008(HBUtil.getSysdate());
/* 543 */     sess.save(ae11);
/* 544 */     sess.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetNewAddRegDTO dto) throws AppException {
/* 552 */     HBSession sess = HBUtil.getHBSession();
/* 553 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 554 */     for (int i = 0; i < jList.size(); i++) {
/* 555 */       JSONObject jObj = jList.getJSONObject(i);
/* 556 */       boolean checked = jObj.getBoolean("check");
/* 557 */       if (checked) {
/* 558 */         Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 559 */         String cae009 = jObj.getString("cae009");
/* 560 */         NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 561 */         net.setCAE006("6");
/* 562 */         net.setCAE009(cae009);
/* 563 */         sess.update(net);
/* 564 */         NETAE11 ae11 = new NETAE11();
/* 565 */         String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 566 */         ae11.setCae001(cae001);
/* 567 */         ae11.setCae006("6");
/* 568 */         ae11.setCae007(name);
/* 569 */         ae11.setCae008(HBUtil.getSysdate());
/* 570 */         ae11.setCae009(cae009);
/* 571 */         sess.save(ae11);
/* 572 */         sess.flush();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long CheckPersonInfo(Long aac001, String aae140) throws AppException {
/* 580 */     HBSession sess = HBUtil.getHBSession();
/* 581 */     SysCal syscal = new SysCal();
/*     */     
/* 583 */     Query query_1 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/* 584 */     query_1.setLong("aac001", aac001.longValue());
/* 585 */     query_1.setString("aae140", aae140);
/* 586 */     List<Ac02> ac02Lst = query_1.list();
/* 587 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 588 */       return ((Ac02)ac02Lst.get(0)).getAaz159();
/*     */     }
/* 590 */     return Long.valueOf(0L);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netdeclare\bs\NetNewAddRegVerifyTwoBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
