/*     */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccountJsonObjectDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldAgeAccountInterfaceBS;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageTransoutApplyDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic56;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac27;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic03;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.module.accoutmgmt.oldagetransoutapply.AccountInfoDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Calendar;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OldageTransoutApplyEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private OldageTransoutApplyDTO oldageTransoutApplyDTO;
/*     */   private Ic03 ic03;
/*     */   
/*     */   public void audit() throws AppException {
/*  65 */     HBSession sess = HBUtil.getHBSession();
/*  66 */     if (this.ic03 != null) {
/*  67 */       SysCal sysCal = new SysCal();
/*  68 */       OrgInfoPublicBS orgBs = new OrgInfoPublicBS();
/*  69 */       PersonPublicBS perBs = new PersonPublicBS();
/*  70 */       PersonPublicDTO perDto = perBs.findPersonInfo(this.ic03.getAac001());
/*  71 */       SaveOrgInsDTO orgDto = orgBs.getInfoByAaz001(this.ic03.getAaz001());
/*  72 */       AccountJsonObjectDTO dto = new AccountJsonObjectDTO();
/*  73 */       dto.getClass(); AccountJsonObjectDTO.MainInfoPara mp = new AccountJsonObjectDTO.MainInfoPara(dto);
/*  74 */       Ae02 ae02 = (Ae02)sess.load(Ae02.class, this.ic03.getAaz002());
/*  75 */       mp.setAaa121(ae02.getAaa121());
/*  76 */       mp.setAac001(this.ic03.getAac001());
/*  77 */       mp.setAae002(sysCal.getOpym());
/*  78 */       mp.setAae008(this.ic03.getAac080());
/*  79 */       mp.setAae009(this.ic03.getEac073());
/*  80 */       mp.setAae010(this.ic03.getAac078());
/*  81 */       mp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  82 */       mp.setAae145("21");
/*  83 */       mp.setAaz001(this.ic03.getAaz001());
/*  84 */       mp.setAaz002(this.ic03.getAaz002());
/*  85 */       mp.setEad031(Double.valueOf(this.ic03.getAic102().doubleValue()));
/*     */       
/*  87 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp = new AccountJsonObjectDTO.FinancePara(dto);
/*  88 */       if (ae02.getAaa121().equalsIgnoreCase("A20027") || ae02.getAaa121().equalsIgnoreCase("A20029")) {
/*  89 */         fp.setAaa157("100031");
/*     */       } else {
/*  91 */         fp.setAaa157("110033");
/*     */       } 
/*  93 */       fp.setEad018(Double.valueOf(this.ic03.getAic102().doubleValue()));
/*  94 */       List<AccountJsonObjectDTO.FinancePara> fpLst = new ArrayList<AccountJsonObjectDTO.FinancePara>();
/*  95 */       fpLst.add(fp);
/*  96 */       dto.getClass(); AccountJsonObjectDTO.BillOfDocumentPara bp = new AccountJsonObjectDTO.BillOfDocumentPara(dto);
/*  97 */       bp.setAac003(perDto.getAac003());
/*  98 */       bp.setAab004(orgDto.getAab004());
/*  99 */       bp.setAaz159(this.ic03.getAaz159());
/* 100 */       bp.setAab001(orgDto.getAab001());
/* 101 */       bp.setEac001(perDto.getEac001());
/* 102 */       bp.setAab019(orgDto.getAab019());
/* 103 */       dto.setBillOfDocumentPara(bp);
/* 104 */       dto.setFinanceParaLst(fpLst);
/* 105 */       dto.setMainInfoPara(mp);
/* 106 */       String backMsg = OldAgeAccountInterfaceBS.OldAgeAccountCollectApply(dto);
/* 107 */       JSONObject jObj = JSONObject.fromObject(backMsg);
/* 108 */       if (String.valueOf(jObj.getInt("ri_ret")).equalsIgnoreCase("0")) {
/* 109 */         Long ead001 = Long.valueOf(jObj.getLong("ead001"));
/* 110 */         this.ic03.setEad001(ead001);
/* 111 */         sess.update(this.ic03);
/*     */       } else {
/* 113 */         throw new AppException("璋冪敤璐㈠姟鎺ュ彛鎶ラ敊锛? + jObj.getString("rv_msg"));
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
/*     */   public void load(Long aaz308) throws AppException {
/* 125 */     HBSession sess = HBUtil.getHBSession();
/* 126 */     Query query = sess.createQuery("from Ic03 i where i.aaz308=:aaz308");
/* 127 */     query.setLong("aaz308", aaz308.longValue());
/* 128 */     List<Ic03> ic03Lst = query.list();
/* 129 */     if (ic03Lst.size() > 0) {
/* 130 */       this.ic03 = ic03Lst.get(0);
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
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/* 143 */     HBSession sess = HBUtil.getHBSession();
/* 144 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 145 */     UnitsPublicBS bs = new UnitsPublicBS();
/*     */     
/* 147 */     eventDto.setAaz002(this.oldageTransoutApplyDTO.getAaz002());
/* 148 */     eventDto.setAaz309("AC27");
/*     */ 
/*     */     
/*     */     try {
/* 152 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 153 */     } catch (Exception e) {
/* 154 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 156 */     Long aaz259 = new Long(HBUtil.getSequence("SQ_AAZ259"));
/* 157 */     Ac27 ac27 = new Ac27();
/* 158 */     Ic03 ic03 = new Ic03();
/* 159 */     CopyIgnoreProperty.copy(this.oldageTransoutApplyDTO, ac27);
/* 160 */     ac27.setAaz308(aaz308);
/* 161 */     ac27.setAae035(DateUtil.sysDateToNum());
/* 162 */     if (ac27.getAae160() == null || ac27.getAae160().equalsIgnoreCase("")) {
/* 163 */       ac27.setAae160("241");
/*     */     }
/* 165 */     sess.save(ac27);
/*     */     
/*     */     try {
/* 168 */       JSONArray jList = JSONArray.fromObject(this.oldageTransoutApplyDTO.getAccountoutData());
/* 169 */       for (int i = 0; i < jList.size(); i++) {
/* 170 */         JSONObject jo = jList.getJSONObject(i);
/* 171 */         Long eaz097 = new Long(HBUtil.getSequence("SQ_EAZ097"));
/* 172 */         Long aae041 = null;
/* 173 */         if (jo.containsKey("aae041")) {
/* 174 */           if (jo.getString("aae041") != null && !jo.getString("aae041").equals("")) {
/* 175 */             aae041 = Long.valueOf(jo.getLong("aae041"));
/*     */           } else {
/* 177 */             aae041 = null;
/*     */           } 
/*     */         } else {
/* 180 */           aae041 = null;
/*     */         } 
/* 182 */         Long aae042 = null;
/*     */         
/* 184 */         if (jo.containsKey("aae042")) {
/* 185 */           if (jo.getString("aae042") != null && !jo.getString("aae042").equals("")) {
/* 186 */             aae042 = Long.valueOf(jo.getLong("aae042"));
/*     */           } else {
/* 188 */             aae042 = null;
/*     */           } 
/*     */         } else {
/* 191 */           aae042 = null;
/*     */         } 
/* 193 */         Long eac003 = null;
/*     */         
/* 195 */         if (jo.containsKey("eac003")) {
/* 196 */           if (jo.getString("eac003") != null && !jo.getString("eac003").equals("")) {
/* 197 */             eac003 = Long.valueOf(jo.getLong("eac003"));
/*     */           } else {
/* 199 */             eac003 = null;
/*     */           } 
/*     */         } else {
/* 202 */           eac003 = null;
/*     */         } 
/* 204 */         Double aae180 = null;
/*     */         
/* 206 */         if (jo.containsKey("aae180")) {
/* 207 */           if (jo.getString("aae180") != null && !jo.getString("aae180").equals("")) {
/* 208 */             aae180 = Double.valueOf(jo.getDouble("aae180"));
/*     */           } else {
/* 210 */             aae180 = null;
/*     */           } 
/*     */         } else {
/* 213 */           aae180 = null;
/*     */         } 
/* 215 */         Double eae026 = null;
/*     */         
/* 217 */         Double eic004 = null;
/*     */         
/* 219 */         Long aae079 = null;
/*     */         
/* 221 */         if (jo.containsKey("aae079")) {
/* 222 */           if (jo.getString("aae079") != null && !jo.getString("aae079").equals("")) {
/* 223 */             aae079 = Long.valueOf(jo.getLong("aae079"));
/*     */           } else {
/* 225 */             aae079 = null;
/*     */           } 
/*     */         } else {
/* 228 */           aae079 = null;
/*     */         } 
/* 230 */         String aaa027 = null;
/*     */         
/* 232 */         if (jo.containsKey("aaa027")) {
/* 233 */           if (jo.getString("aaa027") != null && !jo.getString("aaa027").equals("")) {
/* 234 */             aaa027 = jo.getString("aaa027");
/*     */           } else {
/* 236 */             aaa027 = null;
/*     */           } 
/*     */         } else {
/* 239 */           aaa027 = null;
/*     */         } 
/* 241 */         Double aaa042 = null;
/*     */         
/* 243 */         if (jo.containsKey("aaa042")) {
/* 244 */           if (jo.getString("aaa042") != null && !jo.getString("aaa042").equals("")) {
/* 245 */             aaa042 = Double.valueOf(jo.getDouble("aaa042"));
/*     */           } else {
/* 247 */             aaa042 = null;
/*     */           } 
/*     */         } else {
/* 250 */           aaa042 = null;
/*     */         } 
/* 252 */         Double aaa041 = null;
/*     */         
/* 254 */         if (jo.containsKey("aaa041")) {
/* 255 */           if (jo.getString("aaa041") != null && !jo.getString("aaa041").equals("")) {
/* 256 */             aaa041 = Double.valueOf(jo.getDouble("aaa041"));
/*     */           } else {
/* 258 */             aaa041 = null;
/*     */           } 
/*     */         } else {
/* 261 */           aaa041 = null;
/*     */         } 
/* 263 */         Double eac021 = null;
/*     */         
/* 265 */         if (jo.containsKey("eac021")) {
/* 266 */           if (jo.getString("eac021") != null && !jo.getString("eac021").equals("")) {
/* 267 */             eac021 = Double.valueOf(jo.getDouble("eac021"));
/*     */           } else {
/* 269 */             eac021 = null;
/*     */           } 
/*     */         } else {
/* 272 */           eac021 = null;
/*     */         } 
/* 274 */         Double eac022 = null;
/*     */         
/* 276 */         if (jo.containsKey("eac022")) {
/* 277 */           if (jo.getString("eac022") != null && !jo.getString("eac022").equals("")) {
/* 278 */             eac022 = Double.valueOf(jo.getDouble("eac022"));
/*     */           } else {
/* 280 */             eac022 = null;
/*     */           } 
/*     */         } else {
/* 283 */           eac022 = null;
/*     */         } 
/* 285 */         Double eac023 = null;
/*     */         
/* 287 */         if (jo.containsKey("eac023")) {
/* 288 */           if (jo.getString("eac023") != null && !jo.getString("eac023").equals("")) {
/* 289 */             eac023 = Double.valueOf(jo.getDouble("eac023"));
/*     */           } else {
/* 291 */             eac023 = null;
/*     */           } 
/*     */         } else {
/* 294 */           eac023 = null;
/*     */         } 
/* 296 */         Double eac024 = null;
/*     */         
/* 298 */         if (jo.containsKey("eac024")) {
/* 299 */           if (jo.getString("eac024") != null && !jo.getString("eac024").equals("")) {
/* 300 */             eac024 = Double.valueOf(jo.getDouble("eac024"));
/*     */           } else {
/* 302 */             eac024 = null;
/*     */           } 
/*     */         } else {
/* 305 */           eac024 = null;
/*     */         } 
/* 307 */         Double eac027 = null;
/*     */         
/* 309 */         if (jo.containsKey("eac027")) {
/* 310 */           if (jo.getString("eac027") != null && !jo.getString("eac027").equals("")) {
/* 311 */             eac027 = Double.valueOf(jo.getDouble("eac027"));
/*     */           } else {
/* 313 */             eac027 = null;
/*     */           } 
/*     */         } else {
/* 316 */           eac027 = null;
/*     */         } 
/* 318 */         Double eac028 = null;
/*     */         
/* 320 */         if (jo.containsKey("eac028")) {
/* 321 */           if (jo.getString("eac028") != null && !jo.getString("eac028").equals("")) {
/* 322 */             eac028 = Double.valueOf(jo.getDouble("eac028"));
/*     */           } else {
/* 324 */             eac028 = null;
/*     */           } 
/*     */         } else {
/* 327 */           eac028 = null;
/*     */         } 
/* 329 */         Long aae001 = null;
/*     */         
/* 331 */         if (jo.containsKey("aae001")) {
/* 332 */           if (jo.getString("aae001") != null && !jo.getString("aae001").equals("")) {
/* 333 */             aae001 = Long.valueOf(jo.getLong("aae001"));
/*     */           } else {
/* 335 */             aae001 = null;
/*     */           } 
/*     */         } else {
/* 338 */           aae001 = null;
/*     */         } 
/* 340 */         Long aaz001 = null;
/* 341 */         aaz001 = this.oldageTransoutApplyDTO.getAaz001();
/* 342 */         Double aaa043 = null;
/*     */         
/* 344 */         if (jo.containsKey("aaa043")) {
/* 345 */           if (jo.getString("aaa043") != null && !jo.getString("aaa043").equals("")) {
/* 346 */             aaa043 = Double.valueOf(jo.getDouble("aaa043"));
/*     */           } else {
/* 348 */             aaa043 = null;
/*     */           } 
/*     */         } else {
/* 351 */           aaa043 = null;
/*     */         } 
/*     */         
/* 354 */         Ic56 ic56 = new Ic56();
/* 355 */         ic56.setEaz097(eaz097);
/* 356 */         ic56.setAaz308(aaz308);
/* 357 */         ic56.setAae041(aae041);
/* 358 */         ic56.setAae042(aae042);
/* 359 */         ic56.setEac003(eac003);
/* 360 */         ic56.setAae180(aae180);
/* 361 */         ic56.setEae026(eae026);
/* 362 */         ic56.setEic004(eic004);
/* 363 */         ic56.setAae079(aae079);
/* 364 */         ic56.setAaa027(aaa027);
/* 365 */         ic56.setAaa042(aaa042);
/* 366 */         ic56.setAaa041(aaa041);
/* 367 */         ic56.setEac021(eac021);
/* 368 */         ic56.setEac022(eac022);
/* 369 */         ic56.setEac023(eac023);
/* 370 */         ic56.setEac024(eac024);
/* 371 */         ic56.setEac027(eac027);
/* 372 */         ic56.setEac028(eac028);
/* 373 */         ic56.setAae001(aae001);
/* 374 */         ic56.setAaz001(aaz001);
/* 375 */         ic56.setAaa043(aaa043);
/* 376 */         sess.save(ic56);
/*     */       } 
/* 378 */     } catch (Exception e) {
/* 379 */       throw new AppException("淇濆瓨鍘嗗勾缂磋垂鍙婁釜浜鸿处鎴疯璐︿俊鎭け璐ワ紒", e);
/*     */     } 
/*     */     
/* 382 */     CopyIgnoreProperty.copy(this.oldageTransoutApplyDTO, ic03);
/* 383 */     ic03.setAaz259(aaz259);
/* 384 */     ic03.setAaz308(aaz308);
/* 385 */     ic03.setEad001(Long.valueOf(0L));
/* 386 */     ic03.setEad137(Long.valueOf(0L));
/* 387 */     ic03.setAae201(Long.valueOf(this.oldageTransoutApplyDTO.getAic042()));
/* 388 */     ic03.setAic102(Double.valueOf(Arith.add(this.oldageTransoutApplyDTO.getLateryearmoney().doubleValue(), this.oldageTransoutApplyDTO.getTcbf().doubleValue())));
/* 389 */     ic03.setAic334(this.oldageTransoutApplyDTO.getTcbf());
/* 390 */     ic03.setAae033(Long.valueOf(bs.findlasttime(this.oldageTransoutApplyDTO.getAaz159()) + "01"));
/* 391 */     ic03.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 392 */     ic03.setAae036(HBUtil.getSysdate());
/* 393 */     sess.save(ic03);
/* 394 */     return null;
/*     */   }
/*     */   
/*     */   public OldageTransoutApplyDTO getOldageTransoutApplyDTO() {
/* 398 */     return this.oldageTransoutApplyDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOldageTransoutApplyDTO(OldageTransoutApplyDTO oldageTransoutApplyDTO) {
/* 403 */     this.oldageTransoutApplyDTO = oldageTransoutApplyDTO;
/*     */   }
/*     */   public Ic03 getIc03() {
/* 406 */     return this.ic03;
/*     */   }
/*     */   
/*     */   public void setIc03(Ic03 ic03) {
/* 410 */     this.ic03 = ic03;
/*     */   }
/*     */ 
/*     */   
/*     */   public void OldAccountCalculate(Long aaz159, Long aae030, String eac040) throws AppException {
/*     */     try {
/* 416 */       Connection conn = HBUtil.getHBSession().connection();
/* 417 */       CallableStatement proc = conn
/* 418 */         .prepareCall("{ call SBP_ACCOUNT.p_Calculatepsaccountpri(?,?,?,?,?) }");
/* 419 */       proc.setLong(1, aaz159.longValue());
/* 420 */       proc.setLong(2, aae030.longValue());
/* 421 */       proc.setString(3, eac040);
/* 422 */       proc.registerOutParameter(4, 4);
/* 423 */       proc.registerOutParameter(5, 12);
/* 424 */       proc.execute();
/* 425 */       Integer retcode = Integer.valueOf(proc.getInt(4));
/* 426 */       if (retcode.intValue() < 0) {
/* 427 */         throw new AppException(proc.getString(5));
/*     */       }
/* 429 */       conn.commit();
/* 430 */     } catch (Exception e) {
/* 431 */       if (e instanceof AppException) {
/* 432 */         throw (AppException)e;
/*     */       }
/* 434 */       throw new AppException("鍏昏€佽处鎴风粨鎭け璐?, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public OldageTransoutApplyDTO getTransinformation(String aac078) throws AppException {
/* 440 */     OldageTransoutApplyDTO outDTO = new OldageTransoutApplyDTO();
/* 441 */     HBSession session = HBUtil.getHBSession();
/* 442 */     SQLQuery query = null;
/* 443 */     query = session.createSQLQuery("select aae008 aac080,aae009 eac073 from ad11 where ead001 = (select ead001 from (select ead001 from ad11 where aae010 = '" + 
/* 444 */         aac078 + "' order by ead001 desc) where rownum =1)");
/*     */     
/* 446 */     Object[] obj = (Object[])query.uniqueResult();
/* 447 */     if (obj != null) {
/* 448 */       if (obj[0] != null) {
/* 449 */         outDTO.setAac080(obj[0].toString());
/*     */       }
/* 451 */       if (obj[1] != null) {
/* 452 */         outDTO.setEac073(obj[1].toString());
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 459 */     SQLQuery queryIc03 = null;
/* 460 */     queryIc03 = session.createSQLQuery("select aac077 aac077,aac076 aac076,aac079 aac079,aae004 aae004,aac080 aac080,eac073 eac073 from ic03 where aaz259 = (select aaz259 from (select aaz259 from ic03 where aac078 = '" + 
/* 461 */         aac078 + "' order by aaz259 desc) where rownum =1)");
/*     */     
/* 463 */     Object[] objIc03 = (Object[])queryIc03.uniqueResult();
/* 464 */     if (objIc03 != null) {
/* 465 */       if (objIc03[0] != null) {
/* 466 */         outDTO.setAac077(objIc03[0].toString());
/*     */       }
/* 468 */       if (objIc03[1] != null) {
/* 469 */         outDTO.setAac076(objIc03[1].toString());
/*     */       }
/* 471 */       if (objIc03[2] != null) {
/* 472 */         outDTO.setAac079(objIc03[2].toString());
/*     */       }
/* 474 */       if (objIc03[3] != null) {
/* 475 */         outDTO.setAae004(objIc03[3].toString());
/*     */       }
/* 477 */       if (objIc03[4] != null) {
/* 478 */         outDTO.setAac080(objIc03[4].toString());
/*     */       }
/* 480 */       if (objIc03[5] != null) {
/* 481 */         outDTO.setEac073(objIc03[5].toString());
/*     */       }
/*     */     } 
/*     */     
/* 485 */     return outDTO;
/*     */   }
/*     */   
/*     */   public OldageTransoutApplyDTO getSIInfo(String aac079) throws AppException {
/* 489 */     OldageTransoutApplyDTO outDTO = new OldageTransoutApplyDTO();
/* 490 */     HBSession session = HBUtil.getHBSession();
/* 491 */     SQLQuery queryIc03 = null;
/* 492 */     queryIc03 = session.createSQLQuery("select aac077 aac077,aac076 aac076,aac079 aac079,aae004 aae004,aac080 aac080,eac073 eac073,aac078 aac078,aae013 aae013 from ic03 where aaz259 = (select aaz259 from (select aaz259 from ic03 where aac079 = '" + 
/* 493 */         aac079 + "' order by aaz259 desc) where rownum =1)");
/*     */     
/* 495 */     Object[] objIc03 = (Object[])queryIc03.uniqueResult();
/* 496 */     if (objIc03 != null) {
/* 497 */       if (objIc03[0] != null) {
/* 498 */         outDTO.setAac077(objIc03[0].toString());
/*     */       }
/* 500 */       if (objIc03[1] != null) {
/* 501 */         outDTO.setAac076(objIc03[1].toString());
/*     */       }
/* 503 */       if (objIc03[2] != null) {
/* 504 */         outDTO.setAac079(objIc03[2].toString());
/*     */       }
/* 506 */       if (objIc03[3] != null) {
/* 507 */         outDTO.setAae004(objIc03[3].toString());
/*     */       }
/* 509 */       if (objIc03[4] != null) {
/* 510 */         outDTO.setAac080(objIc03[4].toString());
/*     */       }
/* 512 */       if (objIc03[5] != null) {
/* 513 */         outDTO.setEac073(objIc03[5].toString());
/*     */       }
/* 515 */       if (objIc03[6] != null) {
/* 516 */         outDTO.setAac078(objIc03[6].toString());
/*     */       }
/* 518 */       if (objIc03[7] != null) {
/* 519 */         outDTO.setAae013(objIc03[7].toString());
/*     */       }
/*     */     } 
/* 522 */     return outDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<AccountInfoDTO> getAccountInfo(Long aac001, Long aaz159) throws AppException {
/* 527 */     Calendar cal = Calendar.getInstance();
/* 528 */     int myyear = cal.get(1);
/* 529 */     String dnnd = Integer.toString(myyear);
/* 530 */     List<AccountInfoDTO> aiLst = new ArrayList<AccountInfoDTO>();
/* 531 */     String sqlaa = "With aa As (select aaa027,aac001,aae001,jf,mons,aic020,dwhr,person,org from (select aaa027,aac001,aae001,aae077,jf,sum(mons) mons,round(aic020/decode(sum(mons),0,1,sum(mons)),2) aic020,decode(aae077,'1998',0.07,'1999',0.07,'2000',0.06,'2001',0.05,'2002',0.04,'2003',0.04,'2004',0.03,'2005',0.03,0) dwhr,avg(person) person,avg(org) org from(select a.aaa027,a.aac001,a.aae001,aae077,min(a.mon)||'~'||max(a.mon) jf,sum(a.eac003) mons,sum(a.aic020) aic020,sum(aae022) aae022,round(sum(aae022)/decode(sum(aic020),0,1,sum(aic020)),6) person,org from (select aaa027,aac001,aae001,aae077,mon,Personcalculate.f_Isnextaca6(aac001,mon,aae077||'12',aae140,aic020,'0') monmax,sum(eac003) eac003,sum(aae022) aae022,sum(aic020) aic020,avg(org) org,aae140 from(select aaa027,aac001,aae079 aae001,aae077,aae003 mon,aae140,sum(eac003) eac003,sum(aae022) aae022,sum(aic020) aic020,avg(org) org from (select nvl(c.aaa027,330400) aaa027,c.aac001,c.aae003,substr(c.aae003,0,4) aae077,to_char(c.aae079,'yyyy') aae079,c.eac003,decode(b.eab014,'8',c.aae020+c.aae022,c.aae022) aae022,c.aic020 aic020,c.aae140 aae140, decode(b.eab014,'8',0,decode(c.aic020,0,decode(substr(c.aae003,0,4),2010,(decode(substr(c.aae003,5,2),1,0.15,2,0.15,3,0.15,0.14)),2009,0.15,2008,0.18,0.20), decode(sign(substr(c.aae003,0,4)-2010),1, round(c.aae020/c.aic020,2),decode(substr(c.aae003,0,4),2010,(decode(substr(c.aae003,5,2),1,0.15,2,0.15,3,0.15,0.14)),2009,0.15,2008,0.18,0.20)))) org from ac43 c,ab01 b where c.aaz159=" + 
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
/* 545 */       aaz159 + 
/* 546 */       " and c.aae017='0' and c.eac002='0' and c.aaz001=b.aaz001  " + 
/*     */       
/* 548 */       " union all select '330400' aaa027, c.aac001, to_number(c.aae001 || '12') aae003, ''||c.aae001 aae077, ''||c.aae001 aae079," + 
/* 549 */       " 0 eac003, 0 aae022, 0 aic020, c.aaa119 aae140, 0 org from ic02 c  where c.aaz159 = " + aaz159 + 
/* 550 */       " and not exists (select 1 from ac43 d where d.aaz159 = c.aaz159 and d.eac002='0' and d.aae003 = c.aae001 || '12' and to_char(d.aae079,'yyyy')=c.aae001) and aae001 < to_char(sysdate, 'yyyy'))" + 
/*     */       
/* 552 */       "group by aaa027,aac001,aae077,aae079,aae003,aae140) group by aac001,aae001,aae077,aaa027,mon,aae140,aic020 order by aae001) a " + 
/* 553 */       "group by a.aac001,a.aic020,org,a.aae001,aae077,a.aaa027,a.monmax  order by a.aae001 ) " + 
/* 554 */       "group by aac001,aae001,jf,aic020,aaa027,aae077)) ";
/*     */     
/* 556 */     String sql01 = "select decode(aaa027,'330400','330499',0,'330499',nvl(aaa027,'330499')) 鍖轰唬鐮?Sbp_Public.f_Get_Codeview('AAA027', decode(aaa027,'330400','330499',0,'330499',nvl(aaa027,'330499'))) 鍚嶇О,i.aae001 骞村害,nvl(a1.jf,'') 鏃堕棿,a1.mons 鏈堟暟,a1.aic020 鏈堝熀鏁?a1.org 鍗曚綅姣斾緥,a1.dwhr 鍗曚綅鍒掑叆涓笎,a1.person*1 涓汉姣斾緥,decode(a1.jf,a2.jf,(i.aae262+i.eac033+i.eac021+i.aae264+i.eac017+i.eac022),null) 灏忚1,decode(a1.jf,a2.jf,(i.aae264+i.eac017+i.eac022),null) 涓汉1,decode(a1.jf,a2.jf,(i.aae263+i.eac034+i.eac023+i.aae265+i.eac018+i.eac024),null) 灏忚2,decode(a1.jf,a2.jf,(i.aae265+i.eac018+i.eac024),null) 涓汉2,decode(a1.jf,a2.jf,(i.eac027+i.eac029+i.eac028+i.eac030),null) 灏忚3,decode(a1.jf,a2.jf,(i.eac028+i.eac030),null) 涓汉3 from ic02 i,aa a1,(select aae001,max(jf) jf from aa group by aae001) a2 where i.aac001=a1.aac001(+) and i.aae001=a1.aae001(+) and i.aae001=a2.aae001(+) and i.aac001=" + 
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
/* 569 */       aac001 + " " + 
/* 570 */       "and i.aaz159=" + aaz159 + " " + 
/* 571 */       "and i.aae001>=1998 " + 
/* 572 */       "and ((i.aic079<>0 or i.eac013<>0) or i.aae001<to_char(sysdate,'yyyy'))";
/*     */     
/* 574 */     String sql02 = "select 鍖轰唬鐮?鍚嶇О,骞村害,max(鏃堕棿) 鏃堕棿,sum(nvl(鏈堟暟,0)) 鏈堟暟,sum(nvl(鏈堝熀鏁?0)) 鏈堝熀鏁?sum(nvl(鍗曚綅姣斾緥,0)) 鍗曚綅姣斾緥,sum(nvl(鍗曚綅鍒掑叆涓笎,0)) 鍗曚綅鍒掑叆涓笎,sum(nvl(涓汉姣斾緥,0)) 涓汉姣斾緥,灏忚1,涓汉1,灏忚2,涓汉2,灏忚3,涓汉3 from (select decode(aaa027,'330400','330499',0,'330499',nvl(aaa027,'330499')) 鍖轰唬鐮?Sbp_Public.f_Get_Codeview('AAA027', decode(aaa027,'330400','330499',0,'330499',nvl(aaa027,'330499'))) 鍚嶇О,i.aae001 骞村害,nvl(a1.jf,'') 鏃堕棿,a1.mons 鏈堟暟,a1.aic020 鏈堝熀鏁?a1.org 鍗曚綅姣斾緥,a1.dwhr 鍗曚綅鍒掑叆涓笎,a1.person*1 涓汉姣斾緥,decode(a1.jf,a2.jf,(i.aae262+i.eac033+i.eac021+i.aae264+i.eac017+i.eac022),null) 灏忚1,decode(a1.jf,a2.jf,(i.aae264+i.eac017+i.eac022),null) 涓汉1,decode(a1.jf,a2.jf,(i.aae263+i.eac034+i.eac023+i.aae265+i.eac018+i.eac024),null) 灏忚2,decode(a1.jf,a2.jf,(i.aae265+i.eac018+i.eac024),null) 涓汉2,decode(a1.jf,a2.jf,(i.eac027+i.eac029+i.eac028+i.eac030),null) 灏忚3,decode(a1.jf,a2.jf,(i.eac028+i.eac030),null) 涓汉3 from ic02 i,aa a1,(select aae001,max(jf) jf from aa group by aae001) a2 where i.aac001=a1.aac001(+) and i.aae001=a1.aae001(+) and i.aae001=a2.aae001(+) and i.aac001=" + 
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
/* 590 */       aac001 + " " + 
/* 591 */       "and i.aaz159=" + aaz159 + " " + 
/* 592 */       "and i.aae001<1998";
/*     */     
/* 594 */     String sql03 = "select '330499' 鍖轰唬鐮?Sbp_Public.f_Get_Codeview('AAA027', '330499') 鍚嶇О,c.aae001 骞村害,c.aae001||decode(sign(c.aic079-3),1,to_char('0'||(13-c.aic079)),to_char(13-c.aic079))||'~'||c.aae001||'12' 鏃堕棿,c.aic079 鏈堟暟,c.aic020 鏈堝熀鏁?0.20 鍗曚綅姣斾緥,0 鍗曚綅鍒掑叆涓笎,decode(c.aic080,0,null,round(i.aae264/c.aic080,6))*1 涓汉姣斾緥,(i.aae262+i.eac033+i.eac021+i.aae264+i.eac017+i.eac022) 灏忚1,(i.aae264+i.eac017+i.eac022) 涓汉1,(i.aae263+i.eac034+i.eac023+i.aae265+i.eac018+i.eac024) 灏忚2,(i.aae265+i.eac018+i.eac024) 涓汉2,(i.eac027+i.eac029+i.eac028+i.eac030) 灏忚3,(i.eac028+i.eac030) 涓汉3 from ica5 c,ic02 i where c.aac001=" + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 603 */       aac001 + " and c.aac001=i.aac001(+) and c.aae001<1998 and c.aae001=i.aae001(+) and i.aaz159=" + aaz159 + 
/*     */       
/* 605 */       "order by 骞村害,鏃堕棿) " + 
/* 606 */       "group by 鍖轰唬鐮?鍚嶇О,骞村害,灏忚1,涓汉1,灏忚2,涓汉2,灏忚3,涓汉3  order by 骞村害,鏃堕棿";
/* 607 */     String sql = String.valueOf(sqlaa) + sql01 + " union all " + sql02 + " union all " + sql03;
/*     */     
/* 609 */     HBSession sess = HBUtil.getHBSession();
/* 610 */     CommonQueryBS query = new CommonQueryBS();
/* 611 */     query.setConnection(sess.connection());
/* 612 */     query.setQuerySQL(sql);
/* 613 */     Vector<?> vector = query.query();
/* 614 */     Iterator<?> iterator = vector.iterator();
/* 615 */     if (iterator != null)
/*     */     {
/* 617 */       while (iterator.hasNext()) {
/*     */         
/* 619 */         HashMap tmp = (HashMap)iterator.next();
/* 620 */         String qdm = "";
/* 621 */         if (tmp.get("鍖轰唬鐮?) != null && !"".equals(tmp.get("鍖轰唬鐮?))) {
/* 622 */           qdm = tmp.get("鍖轰唬鐮?).toString();
/*     */         }
/* 624 */         String mc = "";
/* 625 */         if (tmp.get("鍚嶇О") != null && !"".equals(tmp.get("鍚嶇О"))) {
/* 626 */           mc = tmp.get("鍚嶇О").toString();
/*     */         }
/* 628 */         String nd = "";
/* 629 */         if (tmp.get("骞村害") != null && !"".equals(tmp.get("骞村害"))) {
/* 630 */           nd = tmp.get("骞村害").toString();
/*     */         }
/* 632 */         String sj = "";
/* 633 */         if (tmp.get("鏃堕棿") != null && !"".equals(tmp.get("鏃堕棿"))) {
/* 634 */           sj = tmp.get("鏃堕棿").toString();
/*     */         }
/* 636 */         String ys = "";
/* 637 */         if (tmp.get("鏈堟暟") != null && !"".equals(tmp.get("鏈堟暟"))) {
/* 638 */           ys = tmp.get("鏈堟暟").toString();
/*     */         }
/* 640 */         String yjs = "";
/* 641 */         if (tmp.get("鏈堝熀鏁?) != null && !"".equals(tmp.get("鏈堝熀鏁?))) {
/* 642 */           yjs = tmp.get("鏈堝熀鏁?).toString();
/*     */         }
/* 644 */         String dwbl = "";
/* 645 */         if (tmp.get("鍗曚綅姣斾緥") != null && !"".equals(tmp.get("鍗曚綅姣斾緥"))) {
/* 646 */           dwbl = tmp.get("鍗曚綅姣斾緥").toString();
/*     */         }
/* 648 */         String dwhrgz = "";
/* 649 */         if (tmp.get("鍗曚綅鍒掑叆涓笎") != null && !"".equals(tmp.get("鍗曚綅鍒掑叆涓笎"))) {
/* 650 */           dwhrgz = tmp.get("鍗曚綅鍒掑叆涓笎").toString();
/*     */         }
/* 652 */         String grbl = "";
/* 653 */         if (tmp.get("涓汉姣斾緥") != null && !"".equals(tmp.get("涓汉姣斾緥"))) {
/* 654 */           grbl = tmp.get("涓汉姣斾緥").toString();
/*     */         }
/* 656 */         String xj1 = "";
/* 657 */         if (tmp.get("灏忚1") != null && !"".equals(tmp.get("灏忚1"))) {
/* 658 */           xj1 = tmp.get("灏忚1").toString();
/*     */         }
/* 660 */         String gr1 = "";
/* 661 */         if (tmp.get("涓汉1") != null && !"".equals(tmp.get("涓汉1"))) {
/* 662 */           gr1 = tmp.get("涓汉1").toString();
/*     */         }
/* 664 */         String xj2 = "";
/* 665 */         if (tmp.get("灏忚2") != null && !"".equals(tmp.get("灏忚2"))) {
/* 666 */           xj2 = tmp.get("灏忚2").toString();
/*     */         }
/* 668 */         String gr2 = "";
/* 669 */         if (tmp.get("涓汉2") != null && !"".equals(tmp.get("涓汉2"))) {
/* 670 */           gr2 = tmp.get("涓汉2").toString();
/*     */         }
/* 672 */         String xj3 = "";
/* 673 */         if (tmp.get("灏忚3") != null && !"".equals(tmp.get("灏忚3"))) {
/* 674 */           xj3 = tmp.get("灏忚3").toString();
/*     */         }
/* 676 */         String gr3 = "";
/* 677 */         if (tmp.get("涓汉3") != null && !"".equals(tmp.get("涓汉3"))) {
/* 678 */           gr3 = tmp.get("涓汉3").toString();
/*     */         }
/* 680 */         String bz = "";
/*     */         
/* 682 */         AccountInfoDTO dto = new AccountInfoDTO();
/* 683 */         dto.setQdm(qdm);
/* 684 */         dto.setMc(mc);
/* 685 */         dto.setNd(nd);
/* 686 */         dto.setSj(sj);
/* 687 */         dto.setYs(ys);
/* 688 */         dto.setYjs(yjs);
/* 689 */         dto.setDwbl(dwbl);
/* 690 */         dto.setDwhrgz(dwhrgz);
/* 691 */         dto.setGrbl(grbl);
/* 692 */         dto.setXj1(xj1);
/* 693 */         dto.setGr1(gr1);
/* 694 */         dto.setXj2(xj2);
/* 695 */         dto.setGr2(gr2);
/* 696 */         if (dnnd != nd && !dnnd.equals(nd)) {
/* 697 */           dto.setXj3(xj3);
/* 698 */           dto.setGr3(gr3);
/*     */         } 
/* 700 */         dto.setBz(bz);
/* 701 */         aiLst.add(dto);
/*     */       } 
/*     */     }
/*     */     
/* 705 */     return aiLst;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\OldageTransoutApplyEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
