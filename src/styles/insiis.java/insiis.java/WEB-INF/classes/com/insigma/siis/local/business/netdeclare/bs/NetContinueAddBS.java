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
/*     */ 
/*     */ 
/*     */ public class NetContinueAddBS
/*     */   extends BSSupport
/*     */ {
/*     */   public String getAaz001(String aab001) {
/*  63 */     HBSession sess = HBUtil.getHBSession();
/*  64 */     String sql = "select aaz001 from ab01 where aab001='" + aab001 + "'";
/*  65 */     String aaz001 = sess.createSQLQuery(sql).uniqueResult().toString();
/*  66 */     return aaz001;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List getConAddRegInfo(String aaz001, String cae005) throws AppException {
/*  72 */     HBSession sess = HBUtil.getHBSession();
/*  73 */     StringBuffer buff = new StringBuffer(
/*  74 */         "SELECT b.cae001,b.cae003,to_char(b.cae005,'yyyy-mm-dd') cae005,c.aab001,d.aab004,a.aab002,a.aac001,a.aac002,a.aac003,a.aac004,to_char(a.aac006,'yyyy-mm-dd'),to_char(a.aac007,'yyyy-mm-dd'),a.aac009,a.aac005,a.aae005,a.aae006,a.aac039,a.aac013,to_char(a.aae035,'yyyy-mm-dd'),a.aae160,a.aab001 aaz001,decode(nvl(a.aae147,'2'),'2','0',a.aae147) aae147  FROM netrep_jxv6.net_ac21@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ab01 c,ae10 d WHERE a.cae001=b.cae001 AND b.cae002='44' AND b.cae006='2' and b.cae004='1' and a.aac050='2' and c.aaz001=a.aab001 and d.aaz001=c.aaz001");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  79 */     buff.append(" and 0<(select count(1) FROM netrep_jxv6.net_ac22@SB_NET_LINK  WHERE cae001=a.cae001 and aae140 in ('20','21','22','23','25','27','40')) ");
/*     */     
/*  81 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/*  82 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/*  84 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/*  85 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/*     */     
/*  88 */     buff.append(" order by cae005,a.aac001");
/*  89 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/*  90 */     List list = sQLQuery.list();
/*  91 */     if (list.size() <= 0) {
/*  92 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/*  94 */     return list;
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
/* 109 */     HBSession sess = HBUtil.getHBSession();
/* 110 */     String s = "3";
/* 111 */     String sql1 = "SELECT a FROM Ac20 a WHERE a.aac031='1' AND a.aae140 in ('20','21','22','23','40') and  a.aac001=" + 
/* 112 */       aac001;
/* 113 */     String sql2 = "SELECT a FROM Ab01 a WHERE a.aaz001 in (SELECT b.aaz001 FROM Ac20 b WHERE b.aac031='1' and b.aae140 in ('20','21','22','23','40') AND b.aac001=" + 
/* 114 */       aac001 + ")";
/* 115 */     String sql3 = "SELECT a FROM Ac01 a WHERE a.aae135='" + aae135 + "'";
/* 116 */     String sql4 = "SELECT a FROM Ac02 a WHERE a.aae140='120' and a.aac008='1' and a.aac001=" + aac001;
/* 117 */     Query query1 = sess.createQuery(sql1);
/* 118 */     Query query2 = sess.createQuery(sql2);
/* 119 */     Query query3 = sess.createQuery(sql3);
/* 120 */     Query query4 = sess.createQuery(sql4);
/* 121 */     List<Ac20> list1 = query1.list();
/* 122 */     List<Ab01> list2 = query2.list();
/* 123 */     List<Ac01> list3 = query3.list();
/* 124 */     List<Ac02> list4 = query4.list();
/*     */     
/* 126 */     if (list3.size() >= 2) {
/* 127 */       s = "2";
/*     */     }
/* 129 */     else if (list4 != null && !list4.isEmpty()) {
/* 130 */       s = "4";
/* 131 */       if (list2 != null && !list2.isEmpty()) {
/* 132 */         for (int i = 0; i < list2.size(); i++) {
/* 133 */           String aab001 = ((Ab01)list2.get(0)).getAab001().toString();
/* 134 */           if (aab001.equalsIgnoreCase("997000") || aab001.equalsIgnoreCase("00000000") || aab001.equalsIgnoreCase("997221")) {
/* 135 */             s = "5";
/*     */           }
/*     */         } 
/*     */       }
/* 139 */     } else if (list1.size() >= 1 && 
/* 140 */       list2.size() >= 1) {
/* 141 */       s = "";
/* 142 */       for (int i = 0; i < list2.size(); i++) {
/* 143 */         String aab001 = ((Ab01)list2.get(0)).getAab001().toString();
/* 144 */         List<Aa10> li_aa10 = sess.createQuery("from Aa10 where aaa100='WSSBDW' and aaa102='" + aab001 + "' and aaa105='1'").list();
/* 145 */         if (li_aa10.size() > 0) {
/* 146 */           s = ((Aa10)li_aa10.get(0)).getAaa103();
/*     */           break;
/*     */         } 
/* 149 */         s = aab001;
/*     */       } 
/*     */     } 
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
/* 169 */     return s;
/*     */   }
/*     */ 
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/* 174 */     HBSession sess = HBUtil.getHBSession();
/* 175 */     StringBuffer buff = new StringBuffer(
/* 176 */         "SELECT distinct a.aab001 aaz001,c.aab001,d.aab004,c.eab009,d.aab301 FROM netrep_jxv6.net_ac21@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ab01 c,ae10 d WHERE a.cae001=b.cae001 AND b.cae002='44' AND b.cae006='2' and b.cae004='1' and a.aac050='2' and c.aaz001=a.aab001 and d.aaz001=c.aaz001");
/*     */ 
/*     */     
/* 179 */     buff.append(" and 0<(select count(1) FROM netrep_jxv6.net_ac22@SB_NET_LINK  WHERE cae001=a.cae001 and aae140 in ('20','21','22','23','25','27','40')) ");
/* 180 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/* 181 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/* 183 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/* 184 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/* 186 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/* 187 */     List list = sQLQuery.list();
/* 188 */     return list;
/*     */   }
/*     */   
/*     */   public String getEzd001(Long aaz289) throws AppException {
/* 192 */     HBSession session = HBUtil.getHBSession();
/* 193 */     String sql = "SELECT a FROM Aa05 a WHERE a.aaz289=" + aaz289;
/* 194 */     Query query = session.createQuery(sql);
/* 195 */     List<Aa05> aa05Lst = query.list();
/* 196 */     String ezd001 = "00";
/* 197 */     if (aa05Lst != null && !aa05Lst.isEmpty()) {
/* 198 */       ezd001 = ((Aa05)aa05Lst.get(0)).getEzd001();
/*     */     }
/* 200 */     return ezd001;
/*     */   }
/*     */   
/*     */   public void save(NetConAddRegDTO dto) throws AppException {
/* 204 */     SysCal syscal = new SysCal();
/* 205 */     HBSession sess = HBUtil.getHBSession();
/* 206 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 207 */     NetDeclarePublicBS ndpbs = new NetDeclarePublicBS();
/* 208 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 209 */     AddRegVS vs = new AddRegVS();
/* 210 */     NetNewAddRegVerifyBS netbs = new NetNewAddRegVerifyBS();
/* 211 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 212 */     eventDto.setAaz002(dto.getAaz002());
/* 213 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 214 */     for (int i = 0; i < jList.size(); i++) {
/* 215 */       JSONObject jObj = jList.getJSONObject(i);
/* 216 */       boolean checked = jObj.getBoolean("check");
/* 217 */       if (checked) {
/* 218 */         String flag = jObj.getString("flag");
/*     */         
/* 220 */         if (flag.equalsIgnoreCase("0") || flag.equalsIgnoreCase("3") || flag.equalsIgnoreCase("4") || flag.equalsIgnoreCase("5") || 
/* 221 */           flag.equalsIgnoreCase("6") || flag.equalsIgnoreCase("7") || flag.equalsIgnoreCase("8")) {
/*     */           
/* 223 */           Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 224 */           Long aab001 = Long.valueOf(jObj.getString("aaz001"));
/* 225 */           ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 226 */           Sysfunction sysfun = SysfunctionManager.getModuleSysfunction();
/* 227 */           sxbs.recodeGG10(aac001, (new StringBuilder(String.valueOf(OpLogManager.getOpseno()))).toString(), sysfun.getFunctionid());
/* 228 */           if (flag.equalsIgnoreCase("3")) {
/* 229 */             updateAc20Ea31(aac001);
/* 230 */           } else if (flag.equalsIgnoreCase("4")) {
/* 231 */             updatePersonInfo(aac001);
/* 232 */           } else if (flag.equalsIgnoreCase("5")) {
/* 233 */             updateAc20Ea31(aac001);
/* 234 */             updatePersonInfo(aac001);
/* 235 */           } else if (flag.equalsIgnoreCase("6")) {
/* 236 */             modifyAc20Ea31(aac001);
/* 237 */           } else if (flag.equalsIgnoreCase("7")) {
/* 238 */             alertAc20Ea31(aac001);
/*     */           } 
/* 240 */           Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 241 */           String cae006 = "5";
/* 242 */           ndpbs.updateNet_ae02(cae001, cae006);
/* 243 */           String aac013 = jObj.getString("aac013");
/* 244 */           String aae147 = jObj.getString("aae147");
/* 245 */           Double aic020 = Double.valueOf(jObj.getDouble("aac039"));
/* 246 */           List<NetAc22> netList = netbs.getRegInfo(cae001);
/*     */ 
/*     */           
/* 249 */           for (int j = 0; j < netList.size(); j++) {
/* 250 */             String aae140 = ((NetAc22)netList.get(j)).getAAE140();
/* 251 */             List<Ac25> Li_ac25 = sess.createQuery("from Ac25 where aac001=" + aac001 + "and aac031='1' and aae140='" + aae140 + "'").list();
/* 252 */             if (Li_ac25.size() > 0) {
/* 253 */               List<Aa10> li_aa10 = sess.createQuery("from Aa10 where aaa100='AAE140' and aaa102='" + aae140 + "'").list();
/* 254 */               throw new AppException("璇ヤ汉鍛樺瓨鍦? + ((Aa10)li_aa10.get(0)).getAaa103() + "闄╃姝ｅ父鍙備繚");
/*     */             } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 264 */             if (aae140.equals("50")) {
/* 265 */               WSSBDY.tongyonjiaoxinzeng(cae001, aic020, aac001, null, null, null);
/*     */             }
/* 267 */             Long aaz289 = ((NetAc22)netList.get(j)).getAAA042();
/* 268 */             String ezd001 = getEzd001(aaz289);
/* 269 */             Long aaz159 = getAaz159(aac001, aae140);
/* 270 */             String aac0300 = ((NetAc22)netList.get(j)).getAAC030();
/* 271 */             String[] aae = aac0300.split("-");
/* 272 */             String aac030 = String.valueOf(aae[0]) + aae[1] + aae[2];
/*     */             
/* 274 */             if (!CheckPersonInfo(aac001, aae140)) {
/* 275 */               eventDto.setAaz309("AC21");
/* 276 */               Long aaz308_ac21 = null;
/*     */               try {
/* 278 */                 aaz308_ac21 = BusinessLogBS.initializeBusEvent(eventDto);
/* 279 */               } catch (Exception e) {
/* 280 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */               } 
/* 282 */               Ac21 ac21 = new Ac21();
/* 283 */               ac21.setAaz159(aaz159);
/* 284 */               ac21.setAaz308(aaz308_ac21);
/* 285 */               ac21.setAac001(aac001);
/* 286 */               ac21.setAae140(aae140);
/* 287 */               ac21.setAaa027("330400");
/* 288 */               ac21.setAac050("01");
/* 289 */               ac21.setEac070("0");
/* 290 */               ac21.setAic001(Long.valueOf(0L));
/* 291 */               ac21.setAac033(syscal.getOpym());
/* 292 */               ac21.setAae030(syscal.getOpym());
/* 293 */               ac21.setAab050(syscal.getOpym());
/* 294 */               ac21.setAae206(syscal.getOpym());
/* 295 */               ac21.setAae036(HBUtil.getSysdate());
/* 296 */               ac21.setAae011(name);
/* 297 */               sess.save(ac21);
/*     */             } 
/*     */             
/* 300 */             String eab014 = "0";
/* 301 */             List<Ab01> li_ab01 = sess.createQuery("from Ab01 where aaz001=" + aab001).list();
/* 302 */             if (li_ab01.size() > 0) {
/* 303 */               eab014 = ((Ab01)li_ab01.get(0)).getEab014();
/*     */             }
/*     */             
/* 306 */             eventDto.setAaz309("AC22");
/* 307 */             Long aaz3081 = null;
/*     */             try {
/* 309 */               aaz3081 = 
/* 310 */                 BusinessLogBS.initializeBusEvent(eventDto);
/* 311 */             } catch (Exception e) {
/* 312 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 314 */             Ac22 ac22 = new Ac22();
/* 315 */             ac22.setAaz308(aaz3081);
/* 316 */             ac22.setAaz159(aaz159);
/* 317 */             ac22.setAaa027("330400");
/* 318 */             ac22.setAaz001(aab001);
/* 319 */             ac22.setAac001(aac001);
/* 320 */             ac22.setAae140(aae140);
/* 321 */             ac22.setEzd001(ezd001);
/* 322 */             ac22.setAac050("02");
/* 323 */             ac22.setAac013(aac013);
/* 324 */             ac22.setAaz289(aaz289);
/* 325 */             ac22.setAab033("2");
/* 326 */             if (aae147 != null && aae147.equals("1") && ac22.getAae140().equals("10")) {
/* 327 */               ac22.setAae030(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/*     */             } else {
/* 329 */               ac22.setAae030(syscal.getOpym());
/*     */             } 
/*     */             
/* 332 */             if (aae140.substring(0, 1).equalsIgnoreCase("2")) {
/* 333 */               if (eab014.equals("8") || aae140.equalsIgnoreCase("22") || aae140.equalsIgnoreCase("23")) {
/* 334 */                 ac22.setAic020(bs.getAic020ByPayBaseControl(aaz289, syscal.getOpym()).getAae180_lower());
/*     */               } else {
/* 336 */                 ac22.setAic020(aic020);
/*     */               } 
/*     */             } else {
/* 339 */               ac22.setAic020(aic020);
/*     */             } 
/*     */             
/* 342 */             ac22.setAaz157(Long.valueOf(
/* 343 */                   HBUtil.getSequence("SQ_AAZ157")));
/* 344 */             ac22.setAae036(HBUtil.getSysdate());
/* 345 */             ac22.setAae011(name);
/* 346 */             sess.save(ac22);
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
/* 364 */           NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 365 */           net.setCAE006("5");
/* 366 */           net.setCAE009("瀹℃牳閫氳繃锛?);
/* 367 */           sess.update(net);
/* 368 */           NETAE11 ae11 = new NETAE11();
/* 369 */           ae11.setCae001(cae001);
/* 370 */           ae11.setCae006("5");
/* 371 */           ae11.setCae007(name);
/* 372 */           ae11.setCae008(HBUtil.getSysdate());
/* 373 */           sess.saveOrUpdate(ae11);
/* 374 */           sess.flush();
/*     */         } 
/*     */       } 
/* 377 */       sess.flush();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean CheckPersonInfo(Long aac001, String aae140) throws AppException {
/* 383 */     HBSession sess = HBUtil.getHBSession();
/* 384 */     SysCal syscal = new SysCal();
/*     */     
/* 386 */     Query query_1 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/* 387 */     query_1.setLong("aac001", aac001.longValue());
/* 388 */     query_1.setString("aae140", aae140);
/* 389 */     List<Ac02> ac02Lst = query_1.list();
/* 390 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 391 */       return true;
/*     */     }
/* 393 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updatePersonInfo(Long aac001) throws AppException {
/* 400 */     HBSession sess = HBUtil.getHBSession();
/* 401 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 402 */     SysCal syscal = new SysCal();
/* 403 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 404 */     logDto.setAaa121("A21107");
/* 405 */     Long aaz002 = null;
/*     */     try {
/* 407 */       aaz002 = BusinessLogBS.initializeBusLog("A21007", "1");
/* 408 */     } catch (Exception e) {
/* 409 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 411 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 412 */     eventDto.setAaz002(aaz002);
/* 413 */     eventDto.setAaz309("AC05");
/* 414 */     Long aaz308 = null;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 419 */     Query query_1 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 in ('12','17') and a.aac008='1'");
/* 420 */     query_1.setLong("aac001", aac001.longValue());
/* 421 */     List<Ac02> ac02Lst = query_1.list();
/* 422 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 423 */       for (int i = 0; i < ac02Lst.size(); i++) {
/* 424 */         Ac02 ac02 = ac02Lst.get(i);
/*     */         try {
/* 426 */           aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 427 */         } catch (Exception e) {
/* 428 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 430 */         Ac05 ac05 = new Ac05();
/* 431 */         ac05.setAaz308(aaz308);
/* 432 */         ac05.setAac050("32");
/* 433 */         ac05.setAaz159(ac02.getAaz159());
/* 434 */         ac05.setAae035(syscal.getOpym());
/* 435 */         ac05.setAae160("101");
/* 436 */         ac05.setAae036(HBUtil.getSysdate());
/* 437 */         ac05.setAae011(name);
/* 438 */         sess.save(ac05);
/* 439 */         Ac24 ac24 = new Ac24();
/* 440 */         ac24.setAaz308(aaz308);
/* 441 */         ac24.setEae001("AC02");
/* 442 */         ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 443 */         ac24.setAae122("AAC008");
/* 444 */         ac24.setAae123("1");
/* 445 */         ac24.setAae124("4");
/* 446 */         ac24.setAae121("涓汉鍙備繚鐘舵€?);
/* 447 */         sess.save(ac24);
/*     */         
/* 449 */         Ea30 ea30 = new Ea30();
/* 450 */         CopyIgnoreProperty.copy(ac02, ea30);
/* 451 */         ac02.setAac008("4");
/* 452 */         ac02.setAaz308(aaz308);
/* 453 */         sess.update(ac02);
/* 454 */         ea30.setEac124(Long.valueOf(HBUtil.getSequence("SQ_EAC124")));
/* 455 */         ea30.setAae031(syscal.getOpym());
/* 456 */         ea30.setAaz308(aaz308);
/* 457 */         ea30.setAae002(syscal.getOpym());
/* 458 */         sess.save(ea30);
/*     */       } 
/*     */     }
/*     */     
/* 462 */     Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140 in ('12','17') and a.aac031='1'");
/* 463 */     query.setLong("aac001", aac001.longValue());
/* 464 */     List<Ac20> acLst = query.list();
/* 465 */     if (acLst != null && !acLst.isEmpty()) {
/* 466 */       for (int i = 0; i < acLst.size(); i++) {
/* 467 */         Ea31 ea31 = new Ea31();
/* 468 */         Ac20 ac20 = acLst.get(i);
/* 469 */         CopyIgnoreProperty.copy(ac20, ea31);
/* 470 */         ac20.setAac031("3");
/* 471 */         sess.update(ac20);
/* 472 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 473 */         ea31.setAae031(syscal.getOpym());
/* 474 */         ea31.setAae002(syscal.getOpym());
/* 475 */         sess.save(ea31);
/*     */       } 
/*     */     }
/* 478 */     sess.flush();
/* 479 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateAc20Ea31(Long aac001) throws AppException {
/* 484 */     HBSession sess = HBUtil.getHBSession();
/* 485 */     SysCal syscal = new SysCal();
/* 486 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 487 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 488 */     logDto.setAaa121("A21007");
/* 489 */     Long aaz002 = null;
/*     */     try {
/* 491 */       aaz002 = BusinessLogBS.initializeBusLog("A21007", "1");
/* 492 */     } catch (Exception e) {
/* 493 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 495 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 496 */     eventDto.setAaz002(aaz002);
/* 497 */     eventDto.setAaz309("AC05");
/* 498 */     Long aaz308 = null;
/* 499 */     Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz001 in (4837,1169,47206,47231,3689,246853,246852,246854,246860)");
/* 500 */     query.setLong("aac001", aac001.longValue());
/* 501 */     List<Ac20> acLst = query.list();
/* 502 */     if (acLst != null && !acLst.isEmpty()) {
/* 503 */       for (int i = 0; i < acLst.size(); i++) {
/* 504 */         Ac20 ac20 = acLst.get(i);
/*     */         
/*     */         try {
/* 507 */           aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 508 */         } catch (Exception e) {
/* 509 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 511 */         Ac05 ac05 = new Ac05();
/* 512 */         ac05.setAaz308(aaz308);
/* 513 */         ac05.setAac050("31");
/* 514 */         ac05.setAaz159(ac20.getAaz159());
/* 515 */         ac05.setAaz157(ac20.getAaz157());
/* 516 */         ac05.setAae035(syscal.getOpym());
/* 517 */         ac05.setAae160("100");
/* 518 */         ac05.setAae036(HBUtil.getSysdate());
/* 519 */         ac05.setAae011(name);
/* 520 */         sess.save(ac05);
/*     */         
/* 522 */         Ac24 ac24 = new Ac24();
/* 523 */         ac24.setAaz308(aaz308);
/* 524 */         ac24.setEae001("AC20");
/* 525 */         ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 526 */         ac24.setAae122("AAC031");
/* 527 */         ac24.setAae123("1");
/* 528 */         ac24.setAae124("3");
/* 529 */         ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 530 */         sess.save(ac24);
/*     */         
/* 532 */         Ea31 ea31 = new Ea31();
/* 533 */         CopyIgnoreProperty.copy(ac20, ea31);
/* 534 */         ac20.setAac031("3");
/* 535 */         ac20.setAaz308(aaz308);
/* 536 */         sess.update(ac20);
/* 537 */         ea31.setAaz308(aaz308);
/* 538 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 539 */         ea31.setAae031(syscal.getOpym());
/* 540 */         ea31.setAae002(syscal.getOpym());
/* 541 */         ea31.setAac031("3");
/* 542 */         sess.save(ea31);
/*     */       } 
/*     */     }
/* 545 */     sess.flush();
/*     */     
/*     */     try {
/* 548 */       CallableStatement proc = sess.connection().prepareCall(
/* 549 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandless(?,?,?,?,?,?)}");
/* 550 */       proc.setLong(1, aac001.longValue());
/* 551 */       proc.setLong(2, syscal.getOpym().longValue());
/* 552 */       proc.setString(3, "1");
/* 553 */       proc.setString(4, name);
/* 554 */       proc.registerOutParameter(5, 4);
/* 555 */       proc.registerOutParameter(6, 12);
/* 556 */       proc.execute();
/* 557 */       int return_ret = proc.getInt(5);
/* 558 */       String return_msg = proc.getString(6);
/* 559 */       proc.close();
/* 560 */       if (return_ret == -1) {
/* 561 */         throw new AppException(return_msg);
/*     */       }
/* 563 */     } catch (Exception e) {
/* 564 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/* 566 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ 
/*     */   
/*     */   public void modifyAc20Ea31(Long aac001) throws AppException {
/* 571 */     HBSession sess = HBUtil.getHBSession();
/* 572 */     SysCal syscal = new SysCal();
/* 573 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 574 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 575 */     logDto.setAaa121("A21010");
/* 576 */     Long aaz002 = null;
/*     */     try {
/* 578 */       aaz002 = BusinessLogBS.initializeBusLog("A21010", "1");
/* 579 */     } catch (Exception e) {
/* 580 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 582 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 583 */     eventDto.setAaz002(aaz002);
/* 584 */     eventDto.setAaz309("AC05");
/* 585 */     Long aaz308 = null;
/* 586 */     Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001");
/* 587 */     query.setLong("aac001", aac001.longValue());
/* 588 */     List<Ac20> acLst = query.list();
/* 589 */     if (acLst != null && !acLst.isEmpty()) {
/* 590 */       for (int i = 0; i < acLst.size(); i++) {
/* 591 */         Ac20 ac20 = acLst.get(i);
/*     */         
/*     */         try {
/* 594 */           aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 595 */         } catch (Exception e) {
/* 596 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 598 */         Ac05 ac05 = new Ac05();
/* 599 */         ac05.setAaz308(aaz308);
/* 600 */         ac05.setAac050("31");
/* 601 */         ac05.setAaz159(ac20.getAaz159());
/* 602 */         ac05.setAaz157(ac20.getAaz157());
/* 603 */         ac05.setAae035(syscal.getOpym());
/* 604 */         ac05.setAae160("100");
/* 605 */         ac05.setAae036(HBUtil.getSysdate());
/* 606 */         ac05.setAae011(name);
/* 607 */         sess.save(ac05);
/*     */         
/* 609 */         Ac24 ac24 = new Ac24();
/* 610 */         ac24.setAaz308(aaz308);
/* 611 */         ac24.setEae001("AC20");
/* 612 */         ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 613 */         ac24.setAae122("AAC031");
/* 614 */         ac24.setAae123("1");
/* 615 */         ac24.setAae124("3");
/* 616 */         ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 617 */         sess.save(ac24);
/*     */         
/* 619 */         Ea31 ea31 = new Ea31();
/* 620 */         CopyIgnoreProperty.copy(ac20, ea31);
/* 621 */         ac20.setAac031("3");
/* 622 */         ac20.setAaz308(aaz308);
/* 623 */         sess.update(ac20);
/* 624 */         ea31.setAaz308(aaz308);
/* 625 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 626 */         ea31.setAae031(syscal.getOpym());
/* 627 */         ea31.setAae002(syscal.getOpym());
/* 628 */         sess.save(ea31);
/*     */       } 
/*     */     }
/* 631 */     sess.flush();
/*     */     
/*     */     try {
/* 634 */       CallableStatement proc = sess.connection().prepareCall(
/* 635 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandless(?,?,?,?,?,?)}");
/* 636 */       proc.setLong(1, aac001.longValue());
/* 637 */       proc.setLong(2, syscal.getOpym().longValue());
/* 638 */       proc.setString(3, "1");
/* 639 */       proc.setString(4, name);
/* 640 */       proc.registerOutParameter(5, 4);
/* 641 */       proc.registerOutParameter(6, 12);
/* 642 */       proc.execute();
/* 643 */       int return_ret = proc.getInt(5);
/* 644 */       String return_msg = proc.getString(6);
/* 645 */       proc.close();
/* 646 */       if (return_ret == -1) {
/* 647 */         throw new AppException(return_msg);
/*     */       }
/* 649 */     } catch (Exception e) {
/* 650 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/* 652 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ 
/*     */   
/*     */   public void alertAc20Ea31(Long aac001) throws AppException {
/* 657 */     HBSession sess = HBUtil.getHBSession();
/* 658 */     Long aaz001 = null;
/* 659 */     SysCal syscal = new SysCal();
/* 660 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 661 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 662 */     logDto.setAaa121("A21011");
/* 663 */     Long aaz002 = null;
/*     */     try {
/* 665 */       aaz002 = BusinessLogBS.initializeBusLog("A21011", "1");
/* 666 */     } catch (Exception e) {
/* 667 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 669 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 670 */     eventDto.setAaz002(aaz002);
/* 671 */     eventDto.setAaz309("AC05");
/* 672 */     Long aaz308 = null;
/* 673 */     Query query = sess.createQuery("from Ac20 a where  a.aac001=:aac001");
/* 674 */     query.setLong("aac001", aac001.longValue());
/* 675 */     List<Ac20> acLst = query.list();
/* 676 */     if (acLst != null && !acLst.isEmpty()) {
/* 677 */       for (int i = 0; i < acLst.size(); i++) {
/* 678 */         Ac20 ac20 = acLst.get(i);
/*     */         
/*     */         try {
/* 681 */           aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 682 */         } catch (Exception e) {
/* 683 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 685 */         Ac05 ac05 = new Ac05();
/* 686 */         ac05.setAaz308(aaz308);
/* 687 */         ac05.setAac050("31");
/* 688 */         ac05.setAaz159(ac20.getAaz159());
/* 689 */         ac05.setAaz157(ac20.getAaz157());
/* 690 */         ac05.setAae035(syscal.getOpym());
/* 691 */         ac05.setAae160("100");
/* 692 */         ac05.setAae036(HBUtil.getSysdate());
/* 693 */         ac05.setAae011(name);
/* 694 */         sess.save(ac05);
/*     */         
/* 696 */         Ac24 ac24 = new Ac24();
/* 697 */         ac24.setAaz308(aaz308);
/* 698 */         ac24.setEae001("AC20");
/* 699 */         ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 700 */         ac24.setAae122("AAC031");
/* 701 */         ac24.setAae123("1");
/* 702 */         ac24.setAae124("3");
/* 703 */         ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 704 */         sess.save(ac24);
/*     */         
/* 706 */         Ea31 ea31 = new Ea31();
/* 707 */         CopyIgnoreProperty.copy(ac20, ea31);
/* 708 */         ac20.setAac031("3");
/* 709 */         ac20.setAaz308(aaz308);
/* 710 */         sess.update(ac20);
/* 711 */         ea31.setAaz308(aaz308);
/* 712 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 713 */         ea31.setAae031(syscal.getOpym());
/* 714 */         ea31.setAae002(syscal.getOpym());
/* 715 */         ea31.setAac031("3");
/* 716 */         sess.save(ea31);
/*     */       } 
/*     */     }
/* 719 */     sess.flush();
/*     */     
/*     */     try {
/* 722 */       CallableStatement proc = sess.connection().prepareCall(
/* 723 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandless(?,?,?,?,?,?)}");
/* 724 */       proc.setLong(1, aac001.longValue());
/* 725 */       proc.setLong(2, syscal.getOpym().longValue());
/* 726 */       proc.setString(3, "1");
/* 727 */       proc.setString(4, name);
/* 728 */       proc.registerOutParameter(5, 4);
/* 729 */       proc.registerOutParameter(6, 12);
/* 730 */       proc.execute();
/* 731 */       int return_ret = proc.getInt(5);
/* 732 */       String return_msg = proc.getString(6);
/* 733 */       proc.close();
/* 734 */       if (return_ret == -1) {
/* 735 */         throw new AppException(return_msg);
/*     */       }
/* 737 */     } catch (Exception e) {
/* 738 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getAaz159(Long aac001, String aae140) throws AppException {
/* 745 */     HBSession sess = HBUtil.getHBSession();
/* 746 */     Long aaz159 = Long.valueOf(0L);
/* 747 */     Query query = sess
/* 748 */       .createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/* 749 */     query.setLong("aac001", aac001.longValue());
/* 750 */     query.setString("aae140", aae140);
/* 751 */     List<Ac02> acLst = query.list();
/* 752 */     if (acLst.size() <= 0) {
/* 753 */       aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*     */     } else {
/* 755 */       aaz159 = ((Ac02)acLst.get(0)).getAaz159();
/*     */     } 
/* 757 */     return aaz159;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetConAddRegDTO dto) throws AppException {
/* 765 */     HBSession sess = HBUtil.getHBSession();
/* 766 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 767 */     for (int i = 0; i < jList.size(); i++) {
/* 768 */       JSONObject jObj = jList.getJSONObject(i);
/* 769 */       boolean checked = jObj.getBoolean("check");
/* 770 */       if (checked) {
/* 771 */         Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 772 */         String cae009 = jObj.getString("cae009");
/* 773 */         NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 774 */         net.setCAE006("6");
/* 775 */         net.setCAE009(cae009);
/* 776 */         sess.update(net);
/* 777 */         NETAE11 ae11 = new NETAE11();
/* 778 */         String name = SysUtil.getCacheCurrentUser().getUser()
/* 779 */           .getUsername();
/* 780 */         ae11.setCae001(cae001);
/* 781 */         ae11.setCae006("6");
/* 782 */         ae11.setCae007(name);
/* 783 */         ae11.setCae008(HBUtil.getSysdate());
/* 784 */         ae11.setCae009(cae009);
/* 785 */         sess.save(ae11);
/* 786 */         sess.flush();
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
/*     */   
/*     */   public String checkBujiao(Long aac001) throws AppException {
/* 800 */     String flag = "1";
/* 801 */     Long aae002 = (new SysCal()).getOpym();
/* 802 */     HBSession sess = HBUtil.getHBSession();
/* 803 */     Query query = sess.createQuery("from Ac43 a where a.aac001=" + aac001 + " and a.aae003=sbp_public.f_Add_Month(" + aae002 + ",-1) and a.aae140 in ('20','10') and a.aae017='0' and a.eac003<>0 ");
/* 804 */     if (query.list().size() >= 1) {
/* 805 */       flag = "2";
/*     */     }
/* 807 */     SQLQuery sQLQuery = sess.createSQLQuery("select a.* from Ac41 a where a.aac001=" + aac001 + " and a.aae003=sbp_public.f_Add_Month(" + aae002 + ",-1) and a.aae140 in ('11','10')");
/* 808 */     if (sQLQuery.list().size() >= 1) {
/* 809 */       flag = "3";
/*     */     }
/* 811 */     return flag;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netdeclare\bs\NetContinueAddBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
