/*     */ package WEB.com.insigma.siis.local.business.netdeclare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.SysfunctionManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.sysmanager.comm.entity.Sysfunction;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac17;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa05;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Sbac21app;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetContinueAddBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetDeclarePublicBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddRegDTO;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AppNewAddRegVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List getNewAddRegInfo(String aaz001, String cae005, String aac003, String eac001, String aae135) throws AppException {
/*  50 */     HBSession sess = HBUtil.getHBSession();
/*  51 */     StringBuffer buff = new StringBuffer("SELECT b.cae001,b.cae003,to_char(b.cae005,'yyyy-mm-dd') cae005,c.aab001,d.aab004,a.aab002,a.aac002,a.aac003,a.aac004,to_char(a.aac006,'yyyy-mm-dd'),e.aac007,a.aac009,a.aac005,a.aae005,a.aae006,a.aac039,a.aac013,to_char(a.aae035,'yyyy-mm-dd'), null aae160,a.aab001 aaz001,nvl(a.aae302,'1') aae147,a.aae303,a.aae304,e.eac001,e.aac001  FROM SB_AC21_APP@jxsmk31 a,SB_AE10_APP@jxsmk31 b,ab01 c,ae10 d,ac01 e WHERE a.aac003=e.aac003(+) and a.aac002=e.aae135(+) and a.cae001=b.cae001 AND b.cae002='1' AND b.cae006='2' and b.cae004='1'  and c.aaz001=a.aab001 and d.aaz001=c.aaz001");
/*     */ 
/*     */     
/*  54 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/*  55 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/*  57 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/*  58 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/*  60 */     if (aac003 != null && !"".equalsIgnoreCase(aac003)) {
/*  61 */       buff.append(" and a.aac003 like '%" + aac003 + "%'");
/*     */     }
/*  63 */     if (aae135 != null && !"".equalsIgnoreCase(aae135)) {
/*  64 */       buff.append(" and a.aac002 = '" + aae135 + "'");
/*     */     }
/*  66 */     buff.append(" order by cae005");
/*     */     
/*  68 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/*  69 */     List list = sQLQuery.list();
/*  70 */     if (list.size() <= 0) {
/*  71 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/*  73 */     return list;
/*     */   }
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/*  77 */     HBSession sess = HBUtil.getHBSession();
/*  78 */     StringBuffer buff = new StringBuffer(
/*  79 */         "SELECT distinct a.aab001 aaz001,c.aab001,d.aab004,c.aab023  FROM SB_AC21_APP@jxsmk31 a,SB_AE10_APP@jxsmk31 b,ab01 c,ae10 d WHERE a.cae001=b.cae001 AND b.cae002='1' AND b.cae006='2' and b.cae004='1'   and c.aaz001=a.aab001 and d.aaz001=c.aaz001");
/*     */ 
/*     */     
/*  82 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/*  83 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/*  85 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/*  86 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/*  88 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/*  89 */     List list = sQLQuery.list();
/*  90 */     return list;
/*     */   }
/*     */   
/*     */   public String CheckInsurance(Long cae001, String aae140) throws AppException {
/*  94 */     HBSession sess = HBUtil.getHBSession();
/*  95 */     SQLQuery query = sess.createSQLQuery("SELECT a.cae001 cae001, a.aae140 aae140,a.aaa042 aaa042,to_char(a.aac030,'yyyy-mm-dd') aac030 FROM SB_AC22_APP@JXSMK31 a WHERE a.cae001=:cae001  and a.aae140=:aae140");
/*     */ 
/*     */ 
/*     */     
/*  99 */     query.setLong("cae001", cae001.longValue());
/* 100 */     query.setString("aae140", aae140);
/* 101 */     List<NetAc22> list = query.list();
/* 102 */     Iterator<NetAc22> it = list.iterator();
/* 103 */     if (it.hasNext()) {
/* 104 */       return "0";
/*     */     }
/* 106 */     return "1";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long checkPersonInfo(String aae135) throws AppException {
/* 112 */     Query query = HBUtil.getHBSession().createQuery(
/* 113 */         "from Ac01 a where a.aae135=:aae135");
/* 114 */     query.setString("aae135", aae135);
/* 115 */     List<Ac01> ac01Lst = query.list();
/* 116 */     if (ac01Lst != null && !ac01Lst.isEmpty()) {
/* 117 */       return ((Ac01)ac01Lst.get(0)).getAac001();
/*     */     }
/* 119 */     return Long.valueOf(0L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<NetAc22> getRegInfo(Long cae001) throws AppException {
/* 126 */     SQLQuery query = HBUtil.getHBSession().createSQLQuery("SELECT a.cae001 cae001, a.aae140 aae140,a.aaa042 aaa042,to_char(a.aac030,'yyyy-mm-dd') aac030,decode(nvl(a.azz001,'1'),'1','鏂板','鍑忓皯') azz001 FROM sb_ac22_app@jxsmk31 a WHERE a.cae001=:cae001");
/*     */     
/* 128 */     query.setLong("cae001", cae001.longValue());
/* 129 */     List<NetAc22> list = query.list();
/* 130 */     List<NetAc22> Ac22Lst = new ArrayList<NetAc22>();
/* 131 */     Iterator<NetAc22> it = list.iterator();
/* 132 */     while (it.hasNext()) {
/* 133 */       NetAc22 ac22 = new NetAc22();
/* 134 */       Object[] obj = (Object[])it.next();
/* 135 */       if (obj[0] != null) {
/* 136 */         ac22.setCAE001(Long.valueOf(obj[0].toString()));
/*     */       }
/* 138 */       if (obj[1] != null) {
/* 139 */         ac22.setAAE140(obj[1].toString());
/*     */       }
/* 141 */       if (obj[2] != null) {
/* 142 */         ac22.setAAA042(Long.valueOf(obj[2].toString()));
/*     */       }
/* 144 */       if (obj[3] != null) {
/* 145 */         ac22.setAAC030(obj[3].toString());
/*     */       }
/* 147 */       if (obj[4] != null) {
/* 148 */         ac22.setAZZ001(obj[4].toString());
/*     */       }
/*     */       
/* 151 */       Ac22Lst.add(ac22);
/*     */     } 
/* 153 */     if (Ac22Lst.size() <= 0) {
/* 154 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/* 156 */     return Ac22Lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(NetNewAddRegDTO dto) throws AppException {
/* 165 */     HBSession sess = HBUtil.getHBSession();
/* 166 */     SysCal syscal = new SysCal();
/* 167 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 168 */     NetDeclarePublicBS ndpbs = new NetDeclarePublicBS();
/* 169 */     NetContinueAddBS ncabs = new NetContinueAddBS();
/* 170 */     PersonPublicBS pbs = new PersonPublicBS();
/* 171 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 172 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 173 */     eventDto.setAaz002(dto.getAaz002());
/* 174 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 175 */     for (int i = 0; i < jList.size(); i++) {
/* 176 */       JSONObject jObj = jList.getJSONObject(i);
/* 177 */       boolean checked = jObj.getBoolean("check");
/* 178 */       if (checked) {
/* 179 */         String flag = jObj.getString("flag");
/*     */         
/* 181 */         if (flag.equalsIgnoreCase("0")) {
/* 182 */           ArchiveRegVSDTO vsdto = new ArchiveRegVSDTO();
/* 183 */           Long aaz308 = null;
/* 184 */           Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 185 */           String cae006 = "5";
/*     */           
/* 187 */           Long aab001 = Long.valueOf(jObj.getLong("aaz001"));
/*     */ 
/*     */           
/* 190 */           String aac003 = jObj.getString("aac003");
/* 191 */           String aac002 = jObj.getString("aac002");
/* 192 */           String aac004 = jObj.getString("aac004");
/* 193 */           String aac0006 = jObj.getString("aac006");
/* 194 */           String[] aa = aac0006.split("-");
/* 195 */           String aac006 = String.valueOf(aa[0]) + aa[1] + aa[2];
/* 196 */           String aac007 = jObj.getString("aac007");
/*     */ 
/*     */           
/* 199 */           String aac009 = jObj.getString("aac009");
/* 200 */           String aac005 = jObj.getString("aac005");
/* 201 */           if (aac005.equals("061"))
/* 202 */             aac005 = "06"; 
/* 203 */           String aae005 = jObj.getString("aae005");
/* 204 */           String aae006 = jObj.getString("aae006");
/* 205 */           String aac013 = jObj.getString("aac013");
/*     */ 
/*     */           
/* 208 */           Double aic020 = Double.valueOf(jObj.getDouble("aac039"));
/* 209 */           String aae147 = jObj.getString("aae147");
/* 210 */           vsdto.setAaa029("1");
/* 211 */           vsdto.setAaa084("1");
/* 212 */           vsdto.setAae147(aae147);
/* 213 */           vsdto.setAae135(aac002);
/* 214 */           vsdto.setAac004(aac004);
/* 215 */           vsdto.setAac003(aac003);
/* 216 */           vsdto.setAac006(Long.valueOf(aac006));
/*     */           
/* 218 */           vsdto.setAac009(aac009);
/* 219 */           vsdto.setAac005(aac005);
/* 220 */           vsdto.setAae005(aae005);
/* 221 */           vsdto.setAae006(aae006);
/* 222 */           String eac001 = pbs.createEac001();
/* 223 */           vsdto.setEac001(eac001);
/*     */           
/* 225 */           Long aac001 = checkPersonInfo(aac002);
/* 226 */           if (aac001.longValue() == 0L) {
/* 227 */             eventDto.setAaz309("AC17");
/*     */             try {
/* 229 */               aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 230 */             } catch (Exception e) {
/* 231 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 233 */             Ac17 ac17 = new Ac17();
/*     */             try {
/* 235 */               CopyIgnoreProperty.copy(vsdto, ac17);
/* 236 */               ac17.setAac001(Long.valueOf(HBUtil.getSequence("SQ_AAC001")));
/* 237 */               ac17.setAac028("0");
/* 238 */               ac17.setAaz308(aaz308);
/* 239 */             } catch (Exception e) {
/* 240 */               throw new AppException("浠嶥TO鍒癆c17澶嶅埗灞炴€уけ璐?, e);
/*     */             } 
/* 242 */             sess.save(ac17);
/* 243 */             aac001 = ac17.getAac001();
/*     */           } 
/*     */ 
/*     */           
/* 247 */           List<NetAc22> netList = getRegInfo(cae001);
/*     */ 
/*     */           
/* 250 */           for (int j = 0; j < netList.size(); j++) {
/* 251 */             Long aaz289; String aae140 = ((NetAc22)netList.get(j)).getAAE140();
/* 252 */             if (aae140.equals("50") && aac013.equals("2")) {
/* 253 */               aaz289 = Long.valueOf(5001L);
/* 254 */             } else if (aae140.equals("50") && aac013.equals("3")) {
/* 255 */               aaz289 = Long.valueOf(5002L);
/*     */             } else {
/* 257 */               aaz289 = ((NetAc22)netList.get(j)).getAAA042();
/*     */             } 
/*     */             
/* 260 */             String ezd001 = getEzd001(aaz289);
/* 261 */             Long aaa042 = ((NetAc22)netList.get(j)).getAAA042();
/* 262 */             String aac0300 = ((NetAc22)netList.get(j)).getAAC030();
/* 263 */             String[] aae = aac0300.split("-");
/* 264 */             String aac030 = String.valueOf(aae[0]) + aae[1] + aae[2];
/*     */             
/* 266 */             Long aaz159 = CheckPersonInfo(aac001, aae140);
/* 267 */             if (aaz159.longValue() == 0L) {
/* 268 */               eventDto.setAaz309("AC21");
/* 269 */               Long aaz308_ac21 = null;
/*     */               try {
/* 271 */                 aaz308_ac21 = BusinessLogBS.initializeBusEvent(eventDto);
/* 272 */               } catch (Exception e) {
/* 273 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */               } 
/* 275 */               Ac21 ac21 = new Ac21();
/* 276 */               aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 277 */               ac21.setAaz159(aaz159);
/* 278 */               ac21.setAaz308(aaz308_ac21);
/* 279 */               ac21.setAac001(aac001);
/* 280 */               ac21.setAae140(aae140);
/* 281 */               ac21.setAac050("01");
/* 282 */               ac21.setEac070("0");
/* 283 */               ac21.setAaa027("330400");
/* 284 */               ac21.setAic001(Long.valueOf(0L));
/* 285 */               if (aae147 != null && aae147.equals("0") && ac21.getAae140().equals("10")) {
/* 286 */                 ac21.setAac033(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/* 287 */                 ac21.setAae030(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/* 288 */                 ac21.setAab050(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/* 289 */                 ac21.setAae206(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/*     */               } else {
/*     */                 
/* 292 */                 ac21.setAac033(syscal.getOpym());
/* 293 */                 ac21.setAae030(syscal.getOpym());
/* 294 */                 ac21.setAab050(syscal.getOpym());
/* 295 */                 ac21.setAae206(syscal.getOpym());
/*     */               } 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 301 */               ac21.setAae036(HBUtil.getSysdate());
/* 302 */               ac21.setAae011(name);
/* 303 */               sess.save(ac21);
/*     */             } 
/* 305 */             if (aae147 != null && aae147.equals("0") && aae140.equals("10")) {
/* 306 */               Sbac21app ac21 = new Sbac21app();
/* 307 */               ac21.setAaz002(dto.getAaz002());
/* 308 */               ac21.setAac001(aac001);
/* 309 */               ac21.setAae140(aae140);
/* 310 */               ac21.setAic020(aic020);
/* 311 */               ac21.setEaa048(aic020);
/* 312 */               ac21.setEaz036(Long.valueOf(jObj.getLong("aae303")));
/* 313 */               ac21.setEaz037(Long.valueOf(jObj.getLong("aae304")));
/* 314 */               ac21.setAac003(vsdto.getAac003());
/* 315 */               sess.save(ac21);
/*     */             } 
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
/* 349 */             eventDto.setAaz309("AC22");
/* 350 */             Long aaz308_ac22 = null;
/*     */             try {
/* 352 */               aaz308_ac22 = 
/* 353 */                 BusinessLogBS.initializeBusEvent(eventDto);
/* 354 */             } catch (Exception e) {
/* 355 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 357 */             Ac22 ac22 = new Ac22();
/* 358 */             ac22.setAaz308(aaz308_ac22);
/* 359 */             ac22.setAaz159(aaz159);
/* 360 */             ac22.setAaz001(aab001);
/* 361 */             ac22.setAac001(aac001);
/* 362 */             ac22.setAae140(aae140);
/* 363 */             ac22.setEzd001(ezd001);
/* 364 */             if (aae140.equals("50") && aac013.equals("2")) {
/* 365 */               aaz289 = Long.valueOf(5001L);
/* 366 */             } else if (aae140.equals("50") && aac013.equals("3")) {
/* 367 */               aaz289 = Long.valueOf(5002L);
/*     */             } 
/*     */             
/* 370 */             ac22.setAaz289(aaz289);
/* 371 */             ac22.setAac013(aac013);
/* 372 */             ac22.setAab033("2");
/* 373 */             if ((aae147 != null && aae147.equals("0") && ac22.getAae140().equals("10")) || (aae147 != null && aae147.equals("0") && ac22.getAae140().equals("20")) || (aae147 != null && aae147.equals("0") && ac22.getAae140().equals("21"))) {
/* 374 */               ac22.setAae030(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/*     */             } else {
/* 376 */               ac22.setAae030(syscal.getOpym());
/*     */             } 
/* 378 */             ac22.setAac050("01");
/* 379 */             if (aae140.substring(0, 1).equalsIgnoreCase("2")) {
/* 380 */               ac22.setAic020(bs.getAic020ByPayBaseControl(aaz289, syscal.getOpym()).getAae180_lower());
/*     */             } else {
/* 382 */               ac22.setAic020(aic020);
/*     */             } 
/* 384 */             ac22.setAaz157(
/* 385 */                 Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 386 */             ac22.setAae036(HBUtil.getSysdate());
/* 387 */             ac22.setAae011(name);
/* 388 */             sess.save(ac22);
/*     */           } 
/* 390 */           sess.flush();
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
/* 405 */           HBUtil.executeUpdate("Update sb_ae10_app@jxsmk31 set cae006='5',cae009='瀹℃牳閫氳繃',clbz='2',clsj=sysdate,cae013='" + OpLogManager.getOpseno() + "' where cae001='" + cae001 + "'");
/*     */ 
/*     */           
/* 408 */           HBUtil.executeUpdate("Update SB_AC21_APP@jxsmk31 set clbz='2',clsj=sysdate where cae001='" + cae001 + "'");
/*     */ 
/*     */           
/* 411 */           HBUtil.executeUpdate("Update SB_AC22_APP@jxsmk31 set clbz='2',clsj=sysdate where cae001='" + cae001 + "'");
/*     */           
/* 413 */           sess.flush();
/* 414 */           ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 415 */           Sysfunction sysfun = SysfunctionManager.getModuleSysfunction();
/* 416 */           sxbs.recodeGG10(aac001, (new StringBuilder(String.valueOf(OpLogManager.getOpseno()))).toString(), sysfun.getFunctionid());
/*     */         } 
/*     */       } 
/*     */     } 
/* 420 */     sess.flush();
/*     */   }
/*     */   
/*     */   public String getEzd001(Long aaz289) throws AppException {
/* 424 */     HBSession session = HBUtil.getHBSession();
/* 425 */     String sql = "SELECT a FROM Aa05 a WHERE a.aaz289=" + aaz289;
/* 426 */     Query query = session.createQuery(sql);
/* 427 */     List<Aa05> aa05Lst = query.list();
/* 428 */     String ezd001 = "00";
/* 429 */     if (aa05Lst != null && !aa05Lst.isEmpty()) {
/* 430 */       ezd001 = ((Aa05)aa05Lst.get(0)).getEzd001();
/*     */     }
/* 432 */     return ezd001;
/*     */   }
/*     */   
/*     */   public Long CheckPersonInfo(Long aac001, String aae140) throws AppException {
/* 436 */     HBSession sess = HBUtil.getHBSession();
/* 437 */     SysCal syscal = new SysCal();
/*     */     
/* 439 */     Query query_1 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/* 440 */     query_1.setLong("aac001", aac001.longValue());
/* 441 */     query_1.setString("aae140", aae140);
/* 442 */     List<Ac02> ac02Lst = query_1.list();
/* 443 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 444 */       return ((Ac02)ac02Lst.get(0)).getAaz159();
/*     */     }
/* 446 */     return Long.valueOf(0L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetNewAddRegDTO dto) throws AppException {
/* 455 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 456 */     for (int i = 0; i < jList.size(); i++) {
/* 457 */       JSONObject jObj = jList.getJSONObject(i);
/* 458 */       boolean checked = jObj.getBoolean("check");
/* 459 */       if (checked) {
/* 460 */         Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 461 */         String cae009 = jObj.getString("cae009");
/*     */ 
/*     */         
/* 464 */         HBUtil.executeUpdate("Update sb_ae10_app@jxsmk31 set cae006='6',cae009='" + cae009 + "',cae013='" + OpLogManager.getOpseno() + "',clbz='2',clsj=sysdate where cae001='" + cae001 + "'");
/*     */ 
/*     */         
/* 467 */         HBUtil.executeUpdate("Update SB_AC21_APP@jxsmk31 set clbz='2',clsj=sysdate where cae001='" + cae001 + "'");
/*     */ 
/*     */         
/* 470 */         HBUtil.executeUpdate("Update SB_AC22_APP@jxsmk31 set clbz='2',clsj=sysdate where cae001='" + cae001 + "'");
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netdeclare\bs\AppNewAddRegVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
