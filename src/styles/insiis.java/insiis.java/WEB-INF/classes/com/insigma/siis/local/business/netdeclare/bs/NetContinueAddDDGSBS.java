/*     */ package WEB.com.insigma.siis.local.business.netdeclare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa05;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ea30;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetConAddRegDDGS2DTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetConAddRegDDGSDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetDeclarePublicBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddRegVerifyDDGSBS;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE10;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE11;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NetAc22;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NetContinueAddDDGSBS
/*     */ {
/*     */   public List getConAddRegInfo(String aaz001, String cae005) throws AppException {
/*  55 */     HBSession sess = HBUtil.getHBSession();
/*  56 */     StringBuffer buff = new StringBuffer(
/*  57 */         "SELECT b.cae001,b.cae003,to_char(b.cae005,'yyyy-mm-dd') cae005,c.aab001,d.aab004,a.aab002,a.aac001,a.aac002,a.aac003,a.aac004,to_char(a.aac006,'yyyy-mm-dd'),to_char(a.aac007,'yyyy-mm-dd'),a.aac009,a.aac005,a.aae005,a.aae006,a.aac039,a.aac013,to_char(a.aae035,'yyyy-mm-dd'),a.aae160,a.aab001 aaz001,decode(nvl(a.aae147,'2'),'2','0',a.aae147) aae147  FROM netrepdb_jx.net_ac21@SB_NET_LINK a,netrepdb_jx.net_ae10@SB_NET_LINK b,ab01 c,ae10 d WHERE a.cae001=b.cae001 AND b.cae002='44' AND b.cae006='2' and b.cae004='1' and a.aac050='2' and c.aaz001=a.aab001 and d.aaz001=c.aaz001");
/*     */ 
/*     */     
/*  60 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/*  61 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/*  63 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/*  64 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/*     */     
/*  67 */     buff.append(" order by cae005,a.aac001");
/*  68 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/*  69 */     List list = sQLQuery.list();
/*  70 */     if (list.size() <= 0) {
/*  71 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/*  73 */     return list;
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
/*  88 */     HBSession sess = HBUtil.getHBSession();
/*  89 */     String s = "3";
/*  90 */     String sql1 = "SELECT a FROM Ac20 a WHERE a.aac031='1' AND a.aae140 not in ('13','25') and  a.aac001=" + 
/*  91 */       aac001;
/*  92 */     String sql2 = "SELECT a FROM Ab01 a WHERE a.aaz001 in (SELECT b.aaz001 FROM Ac20 b WHERE b.aac031='1' and b.aae140 not in ('13','25','27') AND b.aac001=" + 
/*  93 */       aac001 + ")";
/*  94 */     String sql3 = "SELECT a FROM Ac01 a WHERE a.aae135='" + aae135 + "'";
/*  95 */     String sql4 = "SELECT a FROM Ac02 a WHERE a.aae140='12' and a.aac008='1' and a.aac001=" + aac001;
/*  96 */     Query query1 = sess.createQuery(sql1);
/*  97 */     Query query2 = sess.createQuery(sql2);
/*  98 */     Query query3 = sess.createQuery(sql3);
/*  99 */     Query query4 = sess.createQuery(sql4);
/* 100 */     List<Ac20> list1 = query1.list();
/* 101 */     List<Ab01> list2 = query2.list();
/* 102 */     List<Ac01> list3 = query3.list();
/* 103 */     List<Ac02> list4 = query4.list();
/*     */     
/* 105 */     if (list3.size() >= 2) {
/* 106 */       s = "2";
/*     */     }
/* 108 */     else if (list4 != null && !list4.isEmpty()) {
/* 109 */       s = "4";
/* 110 */       if (list2 != null && !list2.isEmpty()) {
/* 111 */         for (int i = 0; i < list2.size(); i++) {
/* 112 */           String aab001 = ((Ab01)list2.get(0)).getAab001().toString();
/* 113 */           if (aab001.equalsIgnoreCase("997000") || aab001.equalsIgnoreCase("00000000") || aab001.equalsIgnoreCase("997221")) {
/* 114 */             s = "5";
/*     */           }
/*     */         } 
/*     */       }
/* 118 */     } else if (list1.size() >= 1 && 
/* 119 */       list2.size() >= 1) {
/* 120 */       s = "";
/* 121 */       for (int i = 0; i < list2.size(); i++) {
/* 122 */         String aab001 = ((Ab01)list2.get(0)).getAab001().toString();
/* 123 */         if (aab001.equalsIgnoreCase("997000") || aab001.equalsIgnoreCase("997001") || aab001.equalsIgnoreCase("00000000") || aab001.equalsIgnoreCase("997221")) {
/* 124 */           s = "1"; break;
/*     */         } 
/* 126 */         if (aab001.equalsIgnoreCase("997233")) {
/* 127 */           s = "7"; break;
/*     */         } 
/* 129 */         if (aab001.equalsIgnoreCase("172255") || aab001.equalsIgnoreCase("172257") || aab001.equalsIgnoreCase("172258") || aab001.equalsIgnoreCase("172259") || aab001.equalsIgnoreCase("172260") || aab001.equalsIgnoreCase("172261") || 
/* 130 */           aab001.equalsIgnoreCase("172262") || aab001.equalsIgnoreCase("172263") || aab001.equalsIgnoreCase("172264") || aab001.equalsIgnoreCase("172265") || aab001.equalsIgnoreCase("172266") || 
/* 131 */           aab001.equalsIgnoreCase("172267") || aab001.equalsIgnoreCase("172268") || aab001.equalsIgnoreCase("172269") || aab001.equalsIgnoreCase("172270") || aab001.equalsIgnoreCase("172271") || 
/* 132 */           aab001.equalsIgnoreCase("172272") || aab001.equalsIgnoreCase("172273") || aab001.equalsIgnoreCase("172274") || aab001.equalsIgnoreCase("172275") || aab001.equalsIgnoreCase("172276") || aab001.equalsIgnoreCase("172277")) {
/* 133 */           s = "8";
/*     */           break;
/*     */         } 
/* 136 */         s = aab001;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 141 */     return s;
/*     */   }
/*     */ 
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/* 146 */     HBSession sess = HBUtil.getHBSession();
/* 147 */     StringBuffer buff = new StringBuffer(
/* 148 */         "SELECT distinct a.aab001 aaz001,c.aab001,d.aab004,c.aab023 FROM netrepdb_jx.net_ac21@SB_NET_LINK a,netrepdb_jx.net_ae10@SB_NET_LINK b,ab01 c,ae10 d WHERE a.cae001=b.cae001 AND b.cae002='44' AND b.cae006='2' and b.cae004='1' and a.aac050='2' and c.aaz001=a.aab001 and d.aaz001=c.aaz001");
/*     */     
/* 150 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/* 151 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/* 153 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/* 154 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/* 156 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/* 157 */     List list = sQLQuery.list();
/* 158 */     return list;
/*     */   }
/*     */   
/*     */   public String getEzd001(Long aaz289) throws AppException {
/* 162 */     HBSession session = HBUtil.getHBSession();
/* 163 */     String sql = "SELECT a FROM Aa05 a WHERE a.aaz289=" + aaz289;
/* 164 */     Query query = session.createQuery(sql);
/* 165 */     List<Aa05> aa05Lst = query.list();
/* 166 */     String ezd001 = "00";
/* 167 */     if (aa05Lst != null && !aa05Lst.isEmpty()) {
/* 168 */       ezd001 = ((Aa05)aa05Lst.get(0)).getEzd001();
/*     */     }
/* 170 */     return ezd001;
/*     */   }
/*     */   
/*     */   public void save(NetConAddRegDDGSDTO dto) throws AppException {
/* 174 */     SysCal syscal = new SysCal();
/* 175 */     HBSession sess = HBUtil.getHBSession();
/* 176 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 177 */     NetDeclarePublicBS ndpbs = new NetDeclarePublicBS();
/* 178 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 179 */     NetNewAddRegVerifyDDGSBS netbs = new NetNewAddRegVerifyDDGSBS();
/* 180 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 181 */     eventDto.setAaz002(dto.getAaz002());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 187 */     List<NetConAddRegDDGS2DTO> jList = DateFactory.JsonOne(NetConAddRegDDGS2DTO.class, dto.getAaa(), null);
/* 188 */     for (int i = 0; i < jList.size(); i++) {
/*     */       
/* 190 */       if (((NetConAddRegDDGS2DTO)jList.get(i)).isCheck()) {
/* 191 */         Long aac001 = Long.valueOf(Long.parseLong(((NetConAddRegDDGS2DTO)jList.get(i)).getAac001()));
/* 192 */         Long aaz001 = Long.valueOf(Long.parseLong(((NetConAddRegDDGS2DTO)jList.get(i)).getAaz001()));
/* 193 */         Long cae001 = Long.valueOf(Long.parseLong(((NetConAddRegDDGS2DTO)jList.get(i)).getCae001()));
/* 194 */         Long aaz159 = null;
/* 195 */         if (((NetConAddRegDDGS2DTO)jList.get(i)).getFlag().equals("0")) {
/* 196 */           List<Ac02> Li_ac20 = sess.createQuery("from Ac02 where aac001=" + aac001 + " and aae140='30'").list();
/* 197 */           if (Li_ac20.isEmpty() || Li_ac20.size() == 0) {
/*     */             
/* 199 */             aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*     */           } else {
/* 201 */             aaz159 = ((Ac02)Li_ac20.get(0)).getAaz159();
/*     */           } 
/* 203 */           List<Ac20> Li_ac20_2 = sess.createQuery("from Ac20 where aac001=" + aac001 + " and aae140='30'" + 
/* 204 */               " and eac066='130' and aaz001=" + aaz001).list();
/* 205 */           if (Li_ac20_2.size() > 1) {
/* 206 */             throw new AppException("璇ヤ汉鍛樺湪璇ュ崟浣嶄笅瀛樺湪涓や釜鍗曠嫭宸ヤ激");
/*     */           }
/*     */           
/* 209 */           List<NetAc22> netList = netbs.getRegInfo(cae001);
/*     */ 
/*     */           
/* 212 */           for (int j = 0; j < netList.size(); j++) {
/*     */             
/* 214 */             Long aaz289 = ((NetAc22)netList.get(j)).getAAA042();
/* 215 */             String ezd001 = getEzd001(aaz289);
/*     */             
/* 217 */             String aac030 = ((NetAc22)netList.get(j)).getAAC030().replaceAll("-", "");
/* 218 */             eventDto.setAaz309("AC21");
/* 219 */             Long aaz308_ac21 = null;
/*     */             try {
/* 221 */               aaz308_ac21 = BusinessLogBS.initializeBusEvent(eventDto);
/* 222 */             } catch (Exception e) {
/* 223 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 225 */             Ac21 ac21 = new Ac21();
/* 226 */             ac21.setAaz159(aaz159);
/* 227 */             ac21.setAaz308(aaz308_ac21);
/* 228 */             ac21.setAac001(aac001);
/* 229 */             ac21.setAae140("30");
/* 230 */             ac21.setAaa027("330400");
/* 231 */             ac21.setAac050("01");
/* 232 */             ac21.setEac070("0");
/* 233 */             ac21.setAic001(Long.valueOf(0L));
/* 234 */             ac21.setAac033(syscal.getOpym());
/* 235 */             ac21.setAae030(syscal.getOpym());
/* 236 */             ac21.setAab050(syscal.getOpym());
/* 237 */             ac21.setAae206(syscal.getOpym());
/* 238 */             ac21.setAae036(HBUtil.getSysdate());
/* 239 */             ac21.setAae011(name);
/* 240 */             sess.save(ac21);
/*     */             
/* 242 */             eventDto.setAaz309("AC22");
/* 243 */             Long aaz3081 = null;
/*     */             try {
/* 245 */               aaz3081 = 
/* 246 */                 BusinessLogBS.initializeBusEvent(eventDto);
/* 247 */             } catch (Exception e) {
/* 248 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 250 */             Ac22 ac22 = new Ac22();
/* 251 */             ac22.setAaz308(aaz3081);
/* 252 */             ac22.setAaz159(aaz159);
/* 253 */             ac22.setAaa027("330400");
/* 254 */             ac22.setAaz001(aaz001);
/* 255 */             ac22.setAac001(aac001);
/* 256 */             ac22.setAae140("30");
/* 257 */             ac22.setEzd001(ezd001);
/* 258 */             ac22.setAac050("02");
/* 259 */             ac22.setEac066("130");
/* 260 */             ac22.setAac013(((NetConAddRegDDGS2DTO)jList.get(i)).getAac013());
/* 261 */             ac22.setAaz289(aaz289);
/* 262 */             ac22.setAab033("2");
/* 263 */             ac22.setAae030(syscal.getOpym());
/* 264 */             ac22.setAic020(Double.valueOf(Double.parseDouble(((NetConAddRegDDGS2DTO)jList.get(i)).getAac039())));
/* 265 */             ac22.setAaz157(Long.valueOf(
/* 266 */                   HBUtil.getSequence("SQ_AAZ157")));
/* 267 */             ac22.setAae036(HBUtil.getSysdate());
/* 268 */             ac22.setAae011(name);
/* 269 */             sess.save(ac22);
/* 270 */             Ac30 ac30 = new Ac30();
/* 271 */             ac30.setAaz308(aaz3081);
/* 272 */             ac30.setAac001(aac001);
/* 273 */             ac30.setAae035(DateFactory.DateTranLong8(new Date()));
/* 274 */             ac30.setAae160("102");
/* 275 */             ac30.setAae036(HBUtil.getSysdate());
/* 276 */             ac30.setAae011(name);
/* 277 */             sess.save(ac30);
/*     */           } 
/*     */ 
/*     */           
/* 281 */           NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 282 */           net.setCAE006("5");
/* 283 */           net.setCAE009("瀹℃牳閫氳繃锛?);
/* 284 */           sess.update(net);
/* 285 */           NETAE11 ae11 = new NETAE11();
/* 286 */           ae11.setCae001(cae001);
/* 287 */           ae11.setCae006("5");
/* 288 */           ae11.setCae007(name);
/* 289 */           ae11.setCae008(HBUtil.getSysdate());
/* 290 */           sess.saveOrUpdate(ae11);
/* 291 */           sess.flush();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean CheckPersonInfo(Long aac001, String aae140) throws AppException {
/* 300 */     HBSession sess = HBUtil.getHBSession();
/* 301 */     SysCal syscal = new SysCal();
/*     */     
/* 303 */     Query query_1 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/* 304 */     query_1.setLong("aac001", aac001.longValue());
/* 305 */     query_1.setString("aae140", aae140);
/* 306 */     List<Ac02> ac02Lst = query_1.list();
/* 307 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 308 */       return true;
/*     */     }
/* 310 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updatePersonInfo(Long aac001) throws AppException {
/* 317 */     HBSession sess = HBUtil.getHBSession();
/* 318 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 319 */     SysCal syscal = new SysCal();
/* 320 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 321 */     logDto.setAaa121("A21107");
/* 322 */     Long aaz002 = null;
/*     */     try {
/* 324 */       aaz002 = BusinessLogBS.initializeBusLog("A21007", "1");
/* 325 */     } catch (Exception e) {
/* 326 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 328 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 329 */     eventDto.setAaz002(aaz002);
/* 330 */     eventDto.setAaz309("AC05");
/* 331 */     Long aaz308 = null;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 336 */     Query query_1 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 in ('12','17') and a.aac008='1'");
/* 337 */     query_1.setLong("aac001", aac001.longValue());
/* 338 */     List<Ac02> ac02Lst = query_1.list();
/* 339 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 340 */       for (int i = 0; i < ac02Lst.size(); i++) {
/* 341 */         Ac02 ac02 = ac02Lst.get(i);
/*     */         try {
/* 343 */           aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 344 */         } catch (Exception e) {
/* 345 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 347 */         Ac05 ac05 = new Ac05();
/* 348 */         ac05.setAaz308(aaz308);
/* 349 */         ac05.setAac050("32");
/* 350 */         ac05.setAaz159(ac02.getAaz159());
/* 351 */         ac05.setAae035(syscal.getOpym());
/* 352 */         ac05.setAae160("101");
/* 353 */         ac05.setAae036(HBUtil.getSysdate());
/* 354 */         ac05.setAae011(name);
/* 355 */         sess.save(ac05);
/* 356 */         Ac24 ac24 = new Ac24();
/* 357 */         ac24.setAaz308(aaz308);
/* 358 */         ac24.setEae001("AC02");
/* 359 */         ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 360 */         ac24.setAae122("AAC008");
/* 361 */         ac24.setAae123("1");
/* 362 */         ac24.setAae124("4");
/* 363 */         ac24.setAae121("涓汉鍙備繚鐘舵€?);
/* 364 */         sess.save(ac24);
/*     */         
/* 366 */         Ea30 ea30 = new Ea30();
/* 367 */         CopyIgnoreProperty.copy(ac02, ea30);
/* 368 */         ac02.setAac008("4");
/* 369 */         ac02.setAaz308(aaz308);
/* 370 */         sess.update(ac02);
/* 371 */         ea30.setEac124(Long.valueOf(HBUtil.getSequence("SQ_EAC124")));
/* 372 */         ea30.setAae031(syscal.getOpym());
/* 373 */         ea30.setAaz308(aaz308);
/* 374 */         ea30.setAae002(syscal.getOpym());
/* 375 */         sess.save(ea30);
/*     */       } 
/*     */     }
/*     */     
/* 379 */     Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140 in ('12','17') and a.aac031='1'");
/* 380 */     query.setLong("aac001", aac001.longValue());
/* 381 */     List<Ac20> acLst = query.list();
/* 382 */     if (acLst != null && !acLst.isEmpty()) {
/* 383 */       for (int i = 0; i < acLst.size(); i++) {
/* 384 */         Ea31 ea31 = new Ea31();
/* 385 */         Ac20 ac20 = acLst.get(i);
/* 386 */         CopyIgnoreProperty.copy(ac20, ea31);
/* 387 */         ac20.setAac031("3");
/* 388 */         sess.update(ac20);
/* 389 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 390 */         ea31.setAae031(syscal.getOpym());
/* 391 */         ea31.setAae002(syscal.getOpym());
/* 392 */         sess.save(ea31);
/*     */       } 
/*     */     }
/* 395 */     sess.flush();
/* 396 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateAc20Ea31(Long aac001) throws AppException {
/* 401 */     HBSession sess = HBUtil.getHBSession();
/* 402 */     SysCal syscal = new SysCal();
/* 403 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 404 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 405 */     logDto.setAaa121("A21007");
/* 406 */     Long aaz002 = null;
/*     */     try {
/* 408 */       aaz002 = BusinessLogBS.initializeBusLog("A21007", "1");
/* 409 */     } catch (Exception e) {
/* 410 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 412 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 413 */     eventDto.setAaz002(aaz002);
/* 414 */     eventDto.setAaz309("AC05");
/* 415 */     Long aaz308 = null;
/* 416 */     Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz001 in (4837,1169,47206,47231,3689)");
/* 417 */     query.setLong("aac001", aac001.longValue());
/* 418 */     List<Ac20> acLst = query.list();
/* 419 */     if (acLst != null && !acLst.isEmpty()) {
/* 420 */       for (int i = 0; i < acLst.size(); i++) {
/* 421 */         Ac20 ac20 = acLst.get(i);
/*     */         
/*     */         try {
/* 424 */           aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 425 */         } catch (Exception e) {
/* 426 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 428 */         Ac05 ac05 = new Ac05();
/* 429 */         ac05.setAaz308(aaz308);
/* 430 */         ac05.setAac050("31");
/* 431 */         ac05.setAaz159(ac20.getAaz159());
/* 432 */         ac05.setAaz157(ac20.getAaz157());
/* 433 */         ac05.setAae035(syscal.getOpym());
/* 434 */         ac05.setAae160("100");
/* 435 */         ac05.setAae036(HBUtil.getSysdate());
/* 436 */         ac05.setAae011(name);
/* 437 */         sess.save(ac05);
/*     */         
/* 439 */         Ac24 ac24 = new Ac24();
/* 440 */         ac24.setAaz308(aaz308);
/* 441 */         ac24.setEae001("AC20");
/* 442 */         ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 443 */         ac24.setAae122("AAC031");
/* 444 */         ac24.setAae123("1");
/* 445 */         ac24.setAae124("3");
/* 446 */         ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 447 */         sess.save(ac24);
/*     */         
/* 449 */         Ea31 ea31 = new Ea31();
/* 450 */         CopyIgnoreProperty.copy(ac20, ea31);
/* 451 */         ac20.setAac031("3");
/* 452 */         ac20.setAaz308(aaz308);
/* 453 */         sess.update(ac20);
/* 454 */         ea31.setAaz308(aaz308);
/* 455 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 456 */         ea31.setAae031(syscal.getOpym());
/* 457 */         ea31.setAae002(syscal.getOpym());
/* 458 */         ea31.setAac031("3");
/* 459 */         sess.save(ea31);
/*     */       } 
/*     */     }
/* 462 */     sess.flush();
/*     */     
/*     */     try {
/* 465 */       CallableStatement proc = sess.connection().prepareCall(
/* 466 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandless(?,?,?,?,?,?)}");
/* 467 */       proc.setLong(1, aac001.longValue());
/* 468 */       proc.setLong(2, syscal.getOpym().longValue());
/* 469 */       proc.setString(3, "1");
/* 470 */       proc.setString(4, name);
/* 471 */       proc.registerOutParameter(5, 4);
/* 472 */       proc.registerOutParameter(6, 12);
/* 473 */       proc.execute();
/* 474 */       int return_ret = proc.getInt(5);
/* 475 */       String return_msg = proc.getString(6);
/* 476 */       proc.close();
/* 477 */       if (return_ret == -1) {
/* 478 */         throw new AppException(return_msg);
/*     */       }
/* 480 */     } catch (Exception e) {
/* 481 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/* 483 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ 
/*     */   
/*     */   public void modifyAc20Ea31(Long aac001) throws AppException {
/* 488 */     HBSession sess = HBUtil.getHBSession();
/* 489 */     SysCal syscal = new SysCal();
/* 490 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 491 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 492 */     logDto.setAaa121("A21010");
/* 493 */     Long aaz002 = null;
/*     */     try {
/* 495 */       aaz002 = BusinessLogBS.initializeBusLog("A21010", "1");
/* 496 */     } catch (Exception e) {
/* 497 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 499 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 500 */     eventDto.setAaz002(aaz002);
/* 501 */     eventDto.setAaz309("AC05");
/* 502 */     Long aaz308 = null;
/* 503 */     Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001");
/* 504 */     query.setLong("aac001", aac001.longValue());
/* 505 */     List<Ac20> acLst = query.list();
/* 506 */     if (acLst != null && !acLst.isEmpty()) {
/* 507 */       for (int i = 0; i < acLst.size(); i++) {
/* 508 */         Ac20 ac20 = acLst.get(i);
/*     */         
/*     */         try {
/* 511 */           aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 512 */         } catch (Exception e) {
/* 513 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 515 */         Ac05 ac05 = new Ac05();
/* 516 */         ac05.setAaz308(aaz308);
/* 517 */         ac05.setAac050("31");
/* 518 */         ac05.setAaz159(ac20.getAaz159());
/* 519 */         ac05.setAaz157(ac20.getAaz157());
/* 520 */         ac05.setAae035(syscal.getOpym());
/* 521 */         ac05.setAae160("100");
/* 522 */         ac05.setAae036(HBUtil.getSysdate());
/* 523 */         ac05.setAae011(name);
/* 524 */         sess.save(ac05);
/*     */         
/* 526 */         Ac24 ac24 = new Ac24();
/* 527 */         ac24.setAaz308(aaz308);
/* 528 */         ac24.setEae001("AC20");
/* 529 */         ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 530 */         ac24.setAae122("AAC031");
/* 531 */         ac24.setAae123("1");
/* 532 */         ac24.setAae124("3");
/* 533 */         ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 534 */         sess.save(ac24);
/*     */         
/* 536 */         Ea31 ea31 = new Ea31();
/* 537 */         CopyIgnoreProperty.copy(ac20, ea31);
/* 538 */         ac20.setAac031("3");
/* 539 */         ac20.setAaz308(aaz308);
/* 540 */         sess.update(ac20);
/* 541 */         ea31.setAaz308(aaz308);
/* 542 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 543 */         ea31.setAae031(syscal.getOpym());
/* 544 */         ea31.setAae002(syscal.getOpym());
/* 545 */         sess.save(ea31);
/*     */       } 
/*     */     }
/* 548 */     sess.flush();
/*     */     
/*     */     try {
/* 551 */       CallableStatement proc = sess.connection().prepareCall(
/* 552 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandless(?,?,?,?,?,?)}");
/* 553 */       proc.setLong(1, aac001.longValue());
/* 554 */       proc.setLong(2, syscal.getOpym().longValue());
/* 555 */       proc.setString(3, "1");
/* 556 */       proc.setString(4, name);
/* 557 */       proc.registerOutParameter(5, 4);
/* 558 */       proc.registerOutParameter(6, 12);
/* 559 */       proc.execute();
/* 560 */       int return_ret = proc.getInt(5);
/* 561 */       String return_msg = proc.getString(6);
/* 562 */       proc.close();
/* 563 */       if (return_ret == -1) {
/* 564 */         throw new AppException(return_msg);
/*     */       }
/* 566 */     } catch (Exception e) {
/* 567 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/* 569 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ 
/*     */   
/*     */   public void alertAc20Ea31(Long aac001) throws AppException {
/* 574 */     HBSession sess = HBUtil.getHBSession();
/* 575 */     Long aaz001 = null;
/* 576 */     SysCal syscal = new SysCal();
/* 577 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 578 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 579 */     logDto.setAaa121("A21011");
/* 580 */     Long aaz002 = null;
/*     */     try {
/* 582 */       aaz002 = BusinessLogBS.initializeBusLog("A21011", "1");
/* 583 */     } catch (Exception e) {
/* 584 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 586 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 587 */     eventDto.setAaz002(aaz002);
/* 588 */     eventDto.setAaz309("AC05");
/* 589 */     Long aaz308 = null;
/* 590 */     Query query = sess.createQuery("from Ac20 a where  a.aac001=:aac001");
/* 591 */     query.setLong("aac001", aac001.longValue());
/* 592 */     List<Ac20> acLst = query.list();
/* 593 */     if (acLst != null && !acLst.isEmpty()) {
/* 594 */       for (int i = 0; i < acLst.size(); i++) {
/* 595 */         Ac20 ac20 = acLst.get(i);
/*     */         
/*     */         try {
/* 598 */           aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 599 */         } catch (Exception e) {
/* 600 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 602 */         Ac05 ac05 = new Ac05();
/* 603 */         ac05.setAaz308(aaz308);
/* 604 */         ac05.setAac050("31");
/* 605 */         ac05.setAaz159(ac20.getAaz159());
/* 606 */         ac05.setAaz157(ac20.getAaz157());
/* 607 */         ac05.setAae035(syscal.getOpym());
/* 608 */         ac05.setAae160("100");
/* 609 */         ac05.setAae036(HBUtil.getSysdate());
/* 610 */         ac05.setAae011(name);
/* 611 */         sess.save(ac05);
/*     */         
/* 613 */         Ac24 ac24 = new Ac24();
/* 614 */         ac24.setAaz308(aaz308);
/* 615 */         ac24.setEae001("AC20");
/* 616 */         ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 617 */         ac24.setAae122("AAC031");
/* 618 */         ac24.setAae123("1");
/* 619 */         ac24.setAae124("3");
/* 620 */         ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 621 */         sess.save(ac24);
/*     */         
/* 623 */         Ea31 ea31 = new Ea31();
/* 624 */         CopyIgnoreProperty.copy(ac20, ea31);
/* 625 */         ac20.setAac031("3");
/* 626 */         ac20.setAaz308(aaz308);
/* 627 */         sess.update(ac20);
/* 628 */         ea31.setAaz308(aaz308);
/* 629 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 630 */         ea31.setAae031(syscal.getOpym());
/* 631 */         ea31.setAae002(syscal.getOpym());
/* 632 */         ea31.setAac031("3");
/* 633 */         sess.save(ea31);
/*     */       } 
/*     */     }
/* 636 */     sess.flush();
/*     */     
/*     */     try {
/* 639 */       CallableStatement proc = sess.connection().prepareCall(
/* 640 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandless(?,?,?,?,?,?)}");
/* 641 */       proc.setLong(1, aac001.longValue());
/* 642 */       proc.setLong(2, syscal.getOpym().longValue());
/* 643 */       proc.setString(3, "1");
/* 644 */       proc.setString(4, name);
/* 645 */       proc.registerOutParameter(5, 4);
/* 646 */       proc.registerOutParameter(6, 12);
/* 647 */       proc.execute();
/* 648 */       int return_ret = proc.getInt(5);
/* 649 */       String return_msg = proc.getString(6);
/* 650 */       proc.close();
/* 651 */       if (return_ret == -1) {
/* 652 */         throw new AppException(return_msg);
/*     */       }
/* 654 */     } catch (Exception e) {
/* 655 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getAaz159(Long aac001, String aae140) throws AppException {
/* 662 */     HBSession sess = HBUtil.getHBSession();
/* 663 */     Long aaz159 = Long.valueOf(0L);
/* 664 */     Query query = sess
/* 665 */       .createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/* 666 */     query.setLong("aac001", aac001.longValue());
/* 667 */     query.setString("aae140", aae140);
/* 668 */     List<Ac02> acLst = query.list();
/* 669 */     if (acLst.size() <= 0) {
/* 670 */       aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*     */     } else {
/* 672 */       aaz159 = ((Ac02)acLst.get(0)).getAaz159();
/*     */     } 
/* 674 */     return aaz159;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetConAddRegDDGSDTO dto) throws AppException {
/* 682 */     HBSession sess = HBUtil.getHBSession();
/* 683 */     JSONArray jList = JSONArray.fromObject(dto.getAaa());
/* 684 */     for (int i = 0; i < jList.size(); i++) {
/* 685 */       JSONObject jObj = jList.getJSONObject(i);
/* 686 */       boolean checked = jObj.getBoolean("check");
/* 687 */       if (checked) {
/* 688 */         Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 689 */         String cae009 = jObj.getString("cae009");
/* 690 */         NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 691 */         net.setCAE006("6");
/* 692 */         net.setCAE009(cae009);
/* 693 */         sess.update(net);
/* 694 */         NETAE11 ae11 = new NETAE11();
/* 695 */         String name = SysUtil.getCacheCurrentUser().getUser()
/* 696 */           .getUsername();
/* 697 */         ae11.setCae001(cae001);
/* 698 */         ae11.setCae006("6");
/* 699 */         ae11.setCae007(name);
/* 700 */         ae11.setCae008(HBUtil.getSysdate());
/* 701 */         ae11.setCae009(cae009);
/* 702 */         sess.save(ae11);
/* 703 */         sess.flush();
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
/* 716 */     String flag = "1";
/* 717 */     Long aae002 = (new SysCal()).getOpym();
/* 718 */     HBSession sess = HBUtil.getHBSession();
/* 719 */     Query query = sess.createQuery("from Ac43 a where a.aac001=" + aac001 + " and a.aae003=sbp_public.f_Add_Month(" + aae002 + ",-1) and a.aae140 in ('20','10') and a.aae017='0' and a.eac003<>0 ");
/* 720 */     if (query.list().size() >= 1) {
/* 721 */       flag = "2";
/*     */     }
/* 723 */     SQLQuery sQLQuery = sess.createSQLQuery("select a.* from Ac41 a where a.aac001=" + aac001 + " and a.aae003=sbp_public.f_Add_Month(" + aae002 + ",-1) and a.aae140 in ('11','10')");
/* 724 */     if (sQLQuery.list().size() >= 1) {
/* 725 */       flag = "3";
/*     */     }
/* 727 */     return flag;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netdeclare\bs\NetContinueAddDDGSBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
