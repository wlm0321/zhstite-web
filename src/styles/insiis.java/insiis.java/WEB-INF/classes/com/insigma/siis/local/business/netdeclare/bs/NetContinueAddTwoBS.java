/*     */ package WEB.com.insigma.siis.local.business.netdeclare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.SysfunctionManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.sysmanager.comm.entity.Sysfunction;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa05;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ea30;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.jyinterface.WSSBDY;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetConAddReg2DTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetConAddRegDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetDeclarePublicBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddRegVerifyBS;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE10;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE11;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NetAc22;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.AddRegVS;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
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
/*     */ public class NetContinueAddTwoBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List getConAddRegInfo(String aaz001, String cae005) throws AppException {
/*  62 */     HBSession sess = HBUtil.getHBSession();
/*  63 */     StringBuffer buff = new StringBuffer(
/*  64 */         "SELECT b.cae001,b.cae003,to_char(b.cae005,'yyyy-mm-dd') cae005,c.aab001,d.aab004,a.aab002,a.aac001,a.aac002,a.aac003,a.aac004,to_char(a.aac006,'yyyy-mm-dd'),to_char(a.aac007,'yyyy-mm-dd'),a.aac009,a.aac005,a.aae005,a.aae006,a.aac039,a.aac013,to_char(a.aae035,'yyyy-mm-dd'),a.aae160,a.aab001 aaz001,decode(nvl(a.aae147,'2'),'2','0',a.aae147) aae147  FROM netrep_jxv6.net_ac21@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ab01 c,ae10 d WHERE a.cae001=b.cae001 AND b.cae002='44' AND b.cae006='2' and b.cae004='1' and a.aac050='2' and c.aaz001=a.aab001 and d.aaz001=c.aaz001 ");
/*     */ 
/*     */     
/*  67 */     buff.append(" and 0<(select count(1) FROM netrep_jxv6.net_ac22@SB_NET_LINK  WHERE cae001=a.cae001 and aae140<>'30') ");
/*  68 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/*  69 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/*  71 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/*  72 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/*     */     
/*  75 */     buff.append(" order by cae005,a.aac001");
/*  76 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/*  77 */     List list = sQLQuery.list();
/*  78 */     if (list.size() <= 0) {
/*  79 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/*  81 */     return list;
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
/*     */   public String getError(Long aac001, String aaz001, String aae135) throws AppException {
/*  96 */     HBSession sess = HBUtil.getHBSession();
/*  97 */     String s = "3";
/*  98 */     String sql1 = "SELECT a FROM Ac20 a WHERE a.aac031='1' AND a.aae140 not in ('13','25') and  a.aac001=" + 
/*  99 */       aac001;
/* 100 */     String sql2 = "SELECT a FROM Ab01 a WHERE a.aaz001 in (SELECT b.aaz001 FROM Ac20 b WHERE b.aac031='1' and b.aae140 not in ('13','25') AND b.aac001=" + 
/* 101 */       aac001 + ")";
/* 102 */     String sql3 = "SELECT a FROM Ac01 a WHERE a.aae135='" + aae135 + "'";
/* 103 */     String sql4 = "SELECT a FROM Ac02 a WHERE a.aae140='12' and a.aac008='1' and a.aac001=" + aac001;
/* 104 */     Query query1 = sess.createQuery(sql1);
/* 105 */     Query query2 = sess.createQuery(sql2);
/* 106 */     Query query3 = sess.createQuery(sql3);
/* 107 */     Query query4 = sess.createQuery(sql4);
/* 108 */     List<Ac20> list1 = query1.list();
/* 109 */     List<Ab01> list2 = query2.list();
/* 110 */     List<Ac01> list3 = query3.list();
/* 111 */     List<Ac02> list4 = query4.list();
/*     */     
/* 113 */     if (list3.size() >= 2) {
/* 114 */       s = "2";
/*     */     }
/* 116 */     else if (list4 != null && !list4.isEmpty()) {
/* 117 */       s = "4";
/* 118 */       if (list2 != null && !list2.isEmpty()) {
/* 119 */         for (int i = 0; i < list2.size(); i++) {
/* 120 */           String aab001 = ((Ab01)list2.get(0)).getAab001().toString();
/* 121 */           if (aab001.equalsIgnoreCase("997000") || aab001.equalsIgnoreCase("00000000") || aab001.equalsIgnoreCase("997221")) {
/* 122 */             s = "5";
/*     */           }
/*     */         } 
/*     */       }
/* 126 */     } else if (list1.size() >= 1 && 
/* 127 */       list2.size() >= 1) {
/* 128 */       s = "";
/* 129 */       for (int i = 0; i < list2.size(); i++) {
/* 130 */         String aab001 = ((Ab01)list2.get(0)).getAab001().toString();
/* 131 */         if (aab001.equalsIgnoreCase("997000") || aab001.equalsIgnoreCase("997001") || aab001.equalsIgnoreCase("00000000") || aab001.equalsIgnoreCase("997221")) {
/* 132 */           s = "1"; break;
/*     */         } 
/* 134 */         if (aab001.equalsIgnoreCase("997233")) {
/* 135 */           s = "7";
/*     */           break;
/*     */         } 
/* 138 */         s = aab001;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 143 */     return s;
/*     */   }
/*     */ 
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/* 148 */     HBSession sess = HBUtil.getHBSession();
/* 149 */     StringBuffer buff = new StringBuffer(
/* 150 */         "SELECT distinct a.aab001 aaz001,c.aab001,d.aab004,c.aab023 FROM netrep_jxv6.net_ac21@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ab01 c,ae10 d WHERE a.cae001=b.cae001 AND b.cae002='44' AND b.cae006='2' and b.cae004='1' and a.aac050='2' and c.aaz001=a.aab001 and d.aaz001=c.aaz001");
/* 151 */     buff.append(" and 0<(select count(1) FROM netrep_jxv6.net_ac22@SB_NET_LINK  WHERE cae001=a.cae001 and aae140<>'30') ");
/* 152 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/* 153 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/* 155 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/* 156 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/* 158 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/* 159 */     List list = sQLQuery.list();
/* 160 */     return list;
/*     */   }
/*     */   
/*     */   public String getEzd001(Long aaz289) throws AppException {
/* 164 */     HBSession session = HBUtil.getHBSession();
/* 165 */     String sql = "SELECT a FROM Aa05 a WHERE a.aaz289=" + aaz289;
/* 166 */     Query query = session.createQuery(sql);
/* 167 */     List<Aa05> aa05Lst = query.list();
/* 168 */     String ezd001 = "00";
/* 169 */     if (aa05Lst != null && !aa05Lst.isEmpty()) {
/* 170 */       ezd001 = ((Aa05)aa05Lst.get(0)).getEzd001();
/*     */     }
/* 172 */     return ezd001;
/*     */   }
/*     */   
/*     */   public void save(List<NetConAddReg2DTO> dto, Long aaz002) throws AppException {
/* 176 */     SysCal syscal = new SysCal();
/* 177 */     HBSession sess = HBUtil.getHBSession();
/* 178 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 179 */     NetDeclarePublicBS ndpbs = new NetDeclarePublicBS();
/* 180 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 181 */     AddRegVS vs = new AddRegVS();
/* 182 */     NetNewAddRegVerifyBS netbs = new NetNewAddRegVerifyBS();
/* 183 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*     */     
/* 185 */     eventDto.setAaz002(aaz002);
/*     */     
/* 187 */     for (int i = 0; i < dto.size(); i++) {
/*     */       
/* 189 */       boolean checked = ((NetConAddReg2DTO)dto.get(i)).isCheck();
/* 190 */       if (checked) {
/* 191 */         String flag = ((NetConAddReg2DTO)dto.get(i)).getFlag();
/*     */         
/* 193 */         if (flag.equalsIgnoreCase("0") || flag.equalsIgnoreCase("3") || flag.equalsIgnoreCase("4") || flag.equalsIgnoreCase("5") || 
/* 194 */           flag.equalsIgnoreCase("6") || flag.equalsIgnoreCase("7")) {
/*     */           
/* 196 */           Long aac001 = Long.valueOf(((NetConAddReg2DTO)dto.get(i)).getAac001().trim());
/* 197 */           Long aab001 = Long.valueOf(((NetConAddReg2DTO)dto.get(i)).getAaz001().trim());
/* 198 */           ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 199 */           Sysfunction sysfun = SysfunctionManager.getModuleSysfunction();
/* 200 */           sxbs.recodeGG10(aac001, (new StringBuilder(String.valueOf(OpLogManager.getOpseno()))).toString(), sysfun.getFunctionid());
/* 201 */           if (flag.equalsIgnoreCase("3")) {
/* 202 */             updateAc20Ea31(aac001);
/* 203 */           } else if (flag.equalsIgnoreCase("4")) {
/* 204 */             updatePersonInfo(aac001);
/* 205 */           } else if (flag.equalsIgnoreCase("5")) {
/* 206 */             updateAc20Ea31(aac001);
/* 207 */             updatePersonInfo(aac001);
/* 208 */           } else if (flag.equalsIgnoreCase("6")) {
/* 209 */             modifyAc20Ea31(aac001);
/* 210 */           } else if (flag.equalsIgnoreCase("7")) {
/* 211 */             alertAc20Ea31(aac001);
/*     */           } 
/* 213 */           Long cae001 = Long.valueOf(((NetConAddReg2DTO)dto.get(i)).getCae001().trim());
/* 214 */           String cae006 = "5";
/* 215 */           ndpbs.updateNet_ae02(cae001, cae006);
/* 216 */           String aac013 = ((NetConAddReg2DTO)dto.get(i)).getAac013();
/* 217 */           String aae147 = ((NetConAddReg2DTO)dto.get(i)).getAae147();
/* 218 */           Double aic020 = Double.valueOf(((NetConAddReg2DTO)dto.get(i)).getAac039());
/* 219 */           List<NetAc22> netList = netbs.getRegInfo(cae001);
/*     */ 
/*     */           
/* 222 */           for (int j = 0; j < netList.size(); j++) {
/* 223 */             String aae140 = ((NetAc22)netList.get(j)).getAAE140();
/* 224 */             List<Ac25> Li_ac25 = sess.createQuery("from Ac25 where aac001=" + aac001 + "and aac031='1' and aae140='" + aae140 + "'").list();
/* 225 */             if (Li_ac25.size() > 0) {
/* 226 */               List<Aa10> li_aa10 = sess.createQuery("from Aa10 where aaa100='AAE140' and aaa102='" + aae140 + "'").list();
/* 227 */               throw new AppException("璇ヤ汉鍛樺瓨鍦? + ((Aa10)li_aa10.get(0)).getAaa103() + "闄╃姝ｅ父鍙備繚");
/*     */             } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 237 */             if (aae140.equals("50")) {
/* 238 */               WSSBDY.tongyonjiaoxinzeng(cae001, aic020, aac001, null, null, null);
/*     */             }
/* 240 */             Long aaz289 = ((NetAc22)netList.get(j)).getAAA042();
/* 241 */             String ezd001 = getEzd001(aaz289);
/* 242 */             Long aaz159 = getAaz159(aac001, aae140);
/* 243 */             String aac0300 = ((NetAc22)netList.get(j)).getAAC030();
/* 244 */             String[] aae = aac0300.split("-");
/* 245 */             String aac030 = String.valueOf(aae[0]) + aae[1] + aae[2];
/*     */             
/* 247 */             if (!CheckPersonInfo(aac001, aae140)) {
/* 248 */               eventDto.setAaz309("AC21");
/* 249 */               Long aaz308_ac21 = null;
/*     */               try {
/* 251 */                 aaz308_ac21 = BusinessLogBS.initializeBusEvent(eventDto);
/* 252 */               } catch (Exception e) {
/* 253 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */               } 
/* 255 */               Ac21 ac21 = new Ac21();
/* 256 */               ac21.setAaz159(aaz159);
/* 257 */               ac21.setAaz308(aaz308_ac21);
/* 258 */               ac21.setAac001(aac001);
/* 259 */               ac21.setAae140(aae140);
/* 260 */               ac21.setAaa027("330400");
/* 261 */               ac21.setAac050("01");
/* 262 */               ac21.setEac070("0");
/* 263 */               ac21.setAic001(Long.valueOf(0L));
/* 264 */               ac21.setAac033(syscal.getOpym());
/* 265 */               ac21.setAae030(syscal.getOpym());
/* 266 */               ac21.setAab050(syscal.getOpym());
/* 267 */               ac21.setAae206(syscal.getOpym());
/* 268 */               ac21.setAae036(HBUtil.getSysdate());
/* 269 */               ac21.setAae011(name);
/* 270 */               sess.save(ac21);
/*     */             } 
/*     */             
/* 273 */             String eab014 = "0";
/* 274 */             List<Ab01> li_ab01 = sess.createQuery("from Ab01 where aaz001=" + aab001).list();
/* 275 */             if (li_ab01.size() > 0) {
/* 276 */               eab014 = ((Ab01)li_ab01.get(0)).getEab014();
/*     */             }
/*     */             
/* 279 */             eventDto.setAaz309("AC22");
/* 280 */             Long aaz3081 = null;
/*     */             try {
/* 282 */               aaz3081 = 
/* 283 */                 BusinessLogBS.initializeBusEvent(eventDto);
/* 284 */             } catch (Exception e) {
/* 285 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 287 */             Ac22 ac22 = new Ac22();
/* 288 */             ac22.setAaz308(aaz3081);
/* 289 */             ac22.setAaz159(aaz159);
/* 290 */             ac22.setAaa027("330400");
/* 291 */             ac22.setAaz001(aab001);
/* 292 */             ac22.setAac001(aac001);
/* 293 */             ac22.setAae140(aae140);
/* 294 */             ac22.setEzd001(ezd001);
/* 295 */             ac22.setAac050("02");
/* 296 */             ac22.setAac013(aac013);
/* 297 */             ac22.setAaz289(aaz289);
/* 298 */             ac22.setAab033("2");
/* 299 */             if (aae147 != null && aae147.equals("1") && ac22.getAae140().equals("10")) {
/* 300 */               ac22.setAae030(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/*     */             } else {
/* 302 */               ac22.setAae030(syscal.getOpym());
/*     */             } 
/*     */             
/* 305 */             if (aae140.substring(0, 1).equalsIgnoreCase("2")) {
/* 306 */               if (eab014.equals("8") || aae140.equalsIgnoreCase("22") || aae140.equalsIgnoreCase("23")) {
/* 307 */                 ac22.setAic020(bs.getAic020ByPayBaseControl(aaz289, syscal.getOpym()).getAae180_lower());
/*     */               } else {
/* 309 */                 ac22.setAic020(aic020);
/*     */               } 
/*     */             } else {
/* 312 */               ac22.setAic020(aic020);
/*     */             } 
/*     */             
/* 315 */             ac22.setAaz157(Long.valueOf(
/* 316 */                   HBUtil.getSequence("SQ_AAZ157")));
/* 317 */             ac22.setAae036(HBUtil.getSysdate());
/* 318 */             ac22.setAae011(name);
/* 319 */             sess.save(ac22);
/*     */           } 
/*     */ 
/*     */           
/* 323 */           NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 324 */           net.setCAE006("5");
/* 325 */           net.setCAE009("瀹℃牳閫氳繃锛?);
/* 326 */           sess.update(net);
/* 327 */           NETAE11 ae11 = new NETAE11();
/* 328 */           ae11.setCae001(cae001);
/* 329 */           ae11.setCae006("5");
/* 330 */           ae11.setCae007(name);
/* 331 */           ae11.setCae008(HBUtil.getSysdate());
/* 332 */           sess.save(ae11);
/* 333 */           sess.flush();
/*     */         } 
/*     */       } 
/* 336 */       sess.flush();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean CheckPersonInfo(Long aac001, String aae140) throws AppException {
/* 342 */     HBSession sess = HBUtil.getHBSession();
/* 343 */     SysCal syscal = new SysCal();
/*     */     
/* 345 */     Query query_1 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/* 346 */     query_1.setLong("aac001", aac001.longValue());
/* 347 */     query_1.setString("aae140", aae140);
/* 348 */     List<Ac02> ac02Lst = query_1.list();
/* 349 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 350 */       return true;
/*     */     }
/* 352 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updatePersonInfo(Long aac001) throws AppException {
/* 359 */     HBSession sess = HBUtil.getHBSession();
/* 360 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 361 */     SysCal syscal = new SysCal();
/* 362 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 363 */     logDto.setAaa121("A21107");
/* 364 */     Long aaz002 = null;
/*     */     try {
/* 366 */       aaz002 = BusinessLogBS.initializeBusLog("A21007", "1");
/* 367 */     } catch (Exception e) {
/* 368 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 370 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 371 */     eventDto.setAaz002(aaz002);
/* 372 */     eventDto.setAaz309("AC05");
/* 373 */     Long aaz308 = null;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 378 */     Query query_1 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 in ('12','17') and a.aac008='1'");
/* 379 */     query_1.setLong("aac001", aac001.longValue());
/* 380 */     List<Ac02> ac02Lst = query_1.list();
/* 381 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 382 */       for (int i = 0; i < ac02Lst.size(); i++) {
/* 383 */         Ac02 ac02 = ac02Lst.get(i);
/*     */         try {
/* 385 */           aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 386 */         } catch (Exception e) {
/* 387 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 389 */         Ac05 ac05 = new Ac05();
/* 390 */         ac05.setAaz308(aaz308);
/* 391 */         ac05.setAac050("32");
/* 392 */         ac05.setAaz159(ac02.getAaz159());
/* 393 */         ac05.setAae035(syscal.getOpym());
/* 394 */         ac05.setAae160("101");
/* 395 */         ac05.setAae036(HBUtil.getSysdate());
/* 396 */         ac05.setAae011(name);
/* 397 */         sess.save(ac05);
/* 398 */         Ac24 ac24 = new Ac24();
/* 399 */         ac24.setAaz308(aaz308);
/* 400 */         ac24.setEae001("AC02");
/* 401 */         ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 402 */         ac24.setAae122("AAC008");
/* 403 */         ac24.setAae123("1");
/* 404 */         ac24.setAae124("4");
/* 405 */         ac24.setAae121("涓汉鍙備繚鐘舵€?);
/* 406 */         sess.save(ac24);
/*     */         
/* 408 */         Ea30 ea30 = new Ea30();
/* 409 */         CopyIgnoreProperty.copy(ac02, ea30);
/* 410 */         ac02.setAac008("4");
/* 411 */         ac02.setAaz308(aaz308);
/* 412 */         sess.update(ac02);
/* 413 */         ea30.setEac124(Long.valueOf(HBUtil.getSequence("SQ_EAC124")));
/* 414 */         ea30.setAae031(syscal.getOpym());
/* 415 */         ea30.setAaz308(aaz308);
/* 416 */         ea30.setAae002(syscal.getOpym());
/* 417 */         sess.save(ea30);
/*     */       } 
/*     */     }
/*     */     
/* 421 */     Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140 in ('12','17') and a.aac031='1'");
/* 422 */     query.setLong("aac001", aac001.longValue());
/* 423 */     List<Ac20> acLst = query.list();
/* 424 */     if (acLst != null && !acLst.isEmpty()) {
/* 425 */       for (int i = 0; i < acLst.size(); i++) {
/* 426 */         Ea31 ea31 = new Ea31();
/* 427 */         Ac20 ac20 = acLst.get(i);
/* 428 */         CopyIgnoreProperty.copy(ac20, ea31);
/* 429 */         ac20.setAac031("3");
/* 430 */         sess.update(ac20);
/* 431 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 432 */         ea31.setAae031(syscal.getOpym());
/* 433 */         ea31.setAae002(syscal.getOpym());
/* 434 */         sess.save(ea31);
/*     */       } 
/*     */     }
/* 437 */     sess.flush();
/* 438 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateAc20Ea31(Long aac001) throws AppException {
/* 443 */     HBSession sess = HBUtil.getHBSession();
/* 444 */     SysCal syscal = new SysCal();
/* 445 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 446 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 447 */     logDto.setAaa121("A21007");
/* 448 */     Long aaz002 = null;
/*     */     try {
/* 450 */       aaz002 = BusinessLogBS.initializeBusLog("A21007", "1");
/* 451 */     } catch (Exception e) {
/* 452 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 454 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 455 */     eventDto.setAaz002(aaz002);
/* 456 */     eventDto.setAaz309("AC05");
/* 457 */     Long aaz308 = null;
/* 458 */     Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz001 in (4837,1169,47206,47231,3689)");
/* 459 */     query.setLong("aac001", aac001.longValue());
/* 460 */     List<Ac20> acLst = query.list();
/* 461 */     if (acLst != null && !acLst.isEmpty()) {
/* 462 */       for (int i = 0; i < acLst.size(); i++) {
/* 463 */         Ac20 ac20 = acLst.get(i);
/*     */         
/*     */         try {
/* 466 */           aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 467 */         } catch (Exception e) {
/* 468 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 470 */         Ac05 ac05 = new Ac05();
/* 471 */         ac05.setAaz308(aaz308);
/* 472 */         ac05.setAac050("31");
/* 473 */         ac05.setAaz159(ac20.getAaz159());
/* 474 */         ac05.setAaz157(ac20.getAaz157());
/* 475 */         ac05.setAae035(syscal.getOpym());
/* 476 */         ac05.setAae160("100");
/* 477 */         ac05.setAae036(HBUtil.getSysdate());
/* 478 */         ac05.setAae011(name);
/* 479 */         sess.save(ac05);
/*     */         
/* 481 */         Ac24 ac24 = new Ac24();
/* 482 */         ac24.setAaz308(aaz308);
/* 483 */         ac24.setEae001("AC20");
/* 484 */         ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 485 */         ac24.setAae122("AAC031");
/* 486 */         ac24.setAae123("1");
/* 487 */         ac24.setAae124("3");
/* 488 */         ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 489 */         sess.save(ac24);
/*     */         
/* 491 */         Ea31 ea31 = new Ea31();
/* 492 */         CopyIgnoreProperty.copy(ac20, ea31);
/* 493 */         ac20.setAac031("3");
/* 494 */         ac20.setAaz308(aaz308);
/* 495 */         sess.update(ac20);
/* 496 */         ea31.setAaz308(aaz308);
/* 497 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 498 */         ea31.setAae031(syscal.getOpym());
/* 499 */         ea31.setAae002(syscal.getOpym());
/* 500 */         ea31.setAac031("3");
/* 501 */         sess.save(ea31);
/*     */       } 
/*     */     }
/* 504 */     sess.flush();
/*     */     
/*     */     try {
/* 507 */       CallableStatement proc = sess.connection().prepareCall(
/* 508 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandless(?,?,?,?,?,?)}");
/* 509 */       proc.setLong(1, aac001.longValue());
/* 510 */       proc.setLong(2, syscal.getOpym().longValue());
/* 511 */       proc.setString(3, "1");
/* 512 */       proc.setString(4, name);
/* 513 */       proc.registerOutParameter(5, 4);
/* 514 */       proc.registerOutParameter(6, 12);
/* 515 */       proc.execute();
/* 516 */       int return_ret = proc.getInt(5);
/* 517 */       String return_msg = proc.getString(6);
/* 518 */       proc.close();
/* 519 */       if (return_ret == -1) {
/* 520 */         throw new AppException(return_msg);
/*     */       }
/* 522 */     } catch (Exception e) {
/* 523 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/* 525 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ 
/*     */   
/*     */   public void modifyAc20Ea31(Long aac001) throws AppException {
/* 530 */     HBSession sess = HBUtil.getHBSession();
/* 531 */     SysCal syscal = new SysCal();
/* 532 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 533 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 534 */     logDto.setAaa121("A21010");
/* 535 */     Long aaz002 = null;
/*     */     try {
/* 537 */       aaz002 = BusinessLogBS.initializeBusLog("A21010", "1");
/* 538 */     } catch (Exception e) {
/* 539 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 541 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 542 */     eventDto.setAaz002(aaz002);
/* 543 */     eventDto.setAaz309("AC05");
/* 544 */     Long aaz308 = null;
/* 545 */     Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001");
/* 546 */     query.setLong("aac001", aac001.longValue());
/* 547 */     List<Ac20> acLst = query.list();
/* 548 */     if (acLst != null && !acLst.isEmpty()) {
/* 549 */       for (int i = 0; i < acLst.size(); i++) {
/* 550 */         Ac20 ac20 = acLst.get(i);
/*     */         
/*     */         try {
/* 553 */           aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 554 */         } catch (Exception e) {
/* 555 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 557 */         Ac05 ac05 = new Ac05();
/* 558 */         ac05.setAaz308(aaz308);
/* 559 */         ac05.setAac050("31");
/* 560 */         ac05.setAaz159(ac20.getAaz159());
/* 561 */         ac05.setAaz157(ac20.getAaz157());
/* 562 */         ac05.setAae035(syscal.getOpym());
/* 563 */         ac05.setAae160("100");
/* 564 */         ac05.setAae036(HBUtil.getSysdate());
/* 565 */         ac05.setAae011(name);
/* 566 */         sess.save(ac05);
/*     */         
/* 568 */         Ac24 ac24 = new Ac24();
/* 569 */         ac24.setAaz308(aaz308);
/* 570 */         ac24.setEae001("AC20");
/* 571 */         ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 572 */         ac24.setAae122("AAC031");
/* 573 */         ac24.setAae123("1");
/* 574 */         ac24.setAae124("3");
/* 575 */         ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 576 */         sess.save(ac24);
/*     */         
/* 578 */         Ea31 ea31 = new Ea31();
/* 579 */         CopyIgnoreProperty.copy(ac20, ea31);
/* 580 */         ac20.setAac031("3");
/* 581 */         ac20.setAaz308(aaz308);
/* 582 */         sess.update(ac20);
/* 583 */         ea31.setAaz308(aaz308);
/* 584 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 585 */         ea31.setAae031(syscal.getOpym());
/* 586 */         ea31.setAae002(syscal.getOpym());
/* 587 */         sess.save(ea31);
/*     */       } 
/*     */     }
/* 590 */     sess.flush();
/*     */     
/*     */     try {
/* 593 */       CallableStatement proc = sess.connection().prepareCall(
/* 594 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandless(?,?,?,?,?,?)}");
/* 595 */       proc.setLong(1, aac001.longValue());
/* 596 */       proc.setLong(2, syscal.getOpym().longValue());
/* 597 */       proc.setString(3, "1");
/* 598 */       proc.setString(4, name);
/* 599 */       proc.registerOutParameter(5, 4);
/* 600 */       proc.registerOutParameter(6, 12);
/* 601 */       proc.execute();
/* 602 */       int return_ret = proc.getInt(5);
/* 603 */       String return_msg = proc.getString(6);
/* 604 */       proc.close();
/* 605 */       if (return_ret == -1) {
/* 606 */         throw new AppException(return_msg);
/*     */       }
/* 608 */     } catch (Exception e) {
/* 609 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/* 611 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ 
/*     */   
/*     */   public void alertAc20Ea31(Long aac001) throws AppException {
/* 616 */     HBSession sess = HBUtil.getHBSession();
/* 617 */     Long aaz001 = null;
/* 618 */     SysCal syscal = new SysCal();
/* 619 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 620 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 621 */     logDto.setAaa121("A21011");
/* 622 */     Long aaz002 = null;
/*     */     try {
/* 624 */       aaz002 = BusinessLogBS.initializeBusLog("A21011", "1");
/* 625 */     } catch (Exception e) {
/* 626 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 628 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 629 */     eventDto.setAaz002(aaz002);
/* 630 */     eventDto.setAaz309("AC05");
/* 631 */     Long aaz308 = null;
/* 632 */     Query query = sess.createQuery("from Ac20 a where  a.aac001=:aac001");
/* 633 */     query.setLong("aac001", aac001.longValue());
/* 634 */     List<Ac20> acLst = query.list();
/* 635 */     if (acLst != null && !acLst.isEmpty()) {
/* 636 */       for (int i = 0; i < acLst.size(); i++) {
/* 637 */         Ac20 ac20 = acLst.get(i);
/*     */         
/*     */         try {
/* 640 */           aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 641 */         } catch (Exception e) {
/* 642 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 644 */         Ac05 ac05 = new Ac05();
/* 645 */         ac05.setAaz308(aaz308);
/* 646 */         ac05.setAac050("31");
/* 647 */         ac05.setAaz159(ac20.getAaz159());
/* 648 */         ac05.setAaz157(ac20.getAaz157());
/* 649 */         ac05.setAae035(syscal.getOpym());
/* 650 */         ac05.setAae160("100");
/* 651 */         ac05.setAae036(HBUtil.getSysdate());
/* 652 */         ac05.setAae011(name);
/* 653 */         sess.save(ac05);
/*     */         
/* 655 */         Ac24 ac24 = new Ac24();
/* 656 */         ac24.setAaz308(aaz308);
/* 657 */         ac24.setEae001("AC20");
/* 658 */         ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 659 */         ac24.setAae122("AAC031");
/* 660 */         ac24.setAae123("1");
/* 661 */         ac24.setAae124("3");
/* 662 */         ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 663 */         sess.save(ac24);
/*     */         
/* 665 */         Ea31 ea31 = new Ea31();
/* 666 */         CopyIgnoreProperty.copy(ac20, ea31);
/* 667 */         ac20.setAac031("3");
/* 668 */         ac20.setAaz308(aaz308);
/* 669 */         sess.update(ac20);
/* 670 */         ea31.setAaz308(aaz308);
/* 671 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 672 */         ea31.setAae031(syscal.getOpym());
/* 673 */         ea31.setAae002(syscal.getOpym());
/* 674 */         ea31.setAac031("3");
/* 675 */         sess.save(ea31);
/*     */       } 
/*     */     }
/* 678 */     sess.flush();
/*     */     
/*     */     try {
/* 681 */       CallableStatement proc = sess.connection().prepareCall(
/* 682 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandless(?,?,?,?,?,?)}");
/* 683 */       proc.setLong(1, aac001.longValue());
/* 684 */       proc.setLong(2, syscal.getOpym().longValue());
/* 685 */       proc.setString(3, "1");
/* 686 */       proc.setString(4, name);
/* 687 */       proc.registerOutParameter(5, 4);
/* 688 */       proc.registerOutParameter(6, 12);
/* 689 */       proc.execute();
/* 690 */       int return_ret = proc.getInt(5);
/* 691 */       String return_msg = proc.getString(6);
/* 692 */       proc.close();
/* 693 */       if (return_ret == -1) {
/* 694 */         throw new AppException(return_msg);
/*     */       }
/* 696 */     } catch (Exception e) {
/* 697 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getAaz159(Long aac001, String aae140) throws AppException {
/* 704 */     HBSession sess = HBUtil.getHBSession();
/* 705 */     Long aaz159 = Long.valueOf(0L);
/* 706 */     Query query = sess
/* 707 */       .createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/* 708 */     query.setLong("aac001", aac001.longValue());
/* 709 */     query.setString("aae140", aae140);
/* 710 */     List<Ac02> acLst = query.list();
/* 711 */     if (acLst.size() <= 0) {
/* 712 */       aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*     */     } else {
/* 714 */       aaz159 = ((Ac02)acLst.get(0)).getAaz159();
/*     */     } 
/* 716 */     return aaz159;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetConAddRegDTO dto) throws AppException {
/* 724 */     HBSession sess = HBUtil.getHBSession();
/* 725 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 726 */     for (int i = 0; i < jList.size(); i++) {
/* 727 */       JSONObject jObj = jList.getJSONObject(i);
/* 728 */       boolean checked = jObj.getBoolean("check");
/* 729 */       if (checked) {
/* 730 */         Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 731 */         String cae009 = jObj.getString("cae009");
/* 732 */         NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 733 */         net.setCAE006("6");
/* 734 */         net.setCAE009(cae009);
/* 735 */         sess.update(net);
/* 736 */         NETAE11 ae11 = new NETAE11();
/* 737 */         String name = SysUtil.getCacheCurrentUser().getUser()
/* 738 */           .getUsername();
/* 739 */         ae11.setCae001(cae001);
/* 740 */         ae11.setCae006("6");
/* 741 */         ae11.setCae007(name);
/* 742 */         ae11.setCae008(HBUtil.getSysdate());
/* 743 */         ae11.setCae009(cae009);
/* 744 */         sess.save(ae11);
/* 745 */         sess.flush();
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
/*     */   public String checkBujiao(Long aac001) throws AppException {
/* 758 */     String flag = "1";
/* 759 */     Long aae002 = (new SysCal()).getOpym();
/* 760 */     HBSession sess = HBUtil.getHBSession();
/* 761 */     Query query = sess.createQuery("from Ac43 a where a.aac001=" + aac001 + " and a.aae003=sbp_public.f_Add_Month(" + aae002 + ",-1) and a.aae140 in ('20','10') and a.aae017='0' and a.eac003<>0 ");
/* 762 */     if (query.list().size() >= 1) {
/* 763 */       flag = "2";
/*     */     }
/* 765 */     SQLQuery sQLQuery = sess.createSQLQuery("select a.* from Ac41 a where a.aac001=" + aac001 + " and a.aae003=sbp_public.f_Add_Month(" + aae002 + ",-1) and a.aae140 in ('11','10')");
/* 766 */     if (sQLQuery.list().size() >= 1) {
/* 767 */       flag = "3";
/*     */     }
/* 769 */     return flag;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netdeclare\bs\NetContinueAddTwoBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
