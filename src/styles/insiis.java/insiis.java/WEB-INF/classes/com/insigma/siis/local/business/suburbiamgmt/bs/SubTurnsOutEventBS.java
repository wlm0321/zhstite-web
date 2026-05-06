/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccountJsonObjectDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldAgeAccountInterfaceBS;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic56;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac27;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic18;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.SubTurnsOutDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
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
/*     */ public class SubTurnsOutEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private SubTurnsOutDTO subTurnsOutDTO;
/*     */   private Ic18 ic18;
/*     */   
/*     */   public void audit() throws AppException {
/*  50 */     HBSession sess = HBUtil.getHBSession();
/*  51 */     if (this.ic18 != null) {
/*  52 */       SysCal sysCal = new SysCal();
/*  53 */       OrgInfoPublicBS orgBs = new OrgInfoPublicBS();
/*  54 */       PersonPublicBS perBs = new PersonPublicBS();
/*  55 */       PersonPublicDTO perDto = perBs.findPersonInfo(this.ic18.getAac001());
/*  56 */       SaveOrgInsDTO orgDto = orgBs.getInfoByAaz001(this.ic18.getAaz001());
/*  57 */       AccountJsonObjectDTO dto = new AccountJsonObjectDTO();
/*  58 */       dto.getClass(); AccountJsonObjectDTO.MainInfoPara mp = new AccountJsonObjectDTO.MainInfoPara(dto);
/*     */       
/*  60 */       mp.setAaa121("A20047");
/*  61 */       mp.setAac001(this.ic18.getAac001());
/*  62 */       mp.setAae002(sysCal.getOpym());
/*  63 */       mp.setAae008(this.ic18.getAac080());
/*  64 */       mp.setAae009(this.ic18.getEac073());
/*  65 */       mp.setAae010(this.ic18.getAac078());
/*  66 */       mp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  67 */       mp.setAae145("21");
/*  68 */       mp.setAaz001(this.ic18.getAaz001());
/*  69 */       mp.setAaz002(this.ic18.getAaz002());
/*  70 */       mp.setEad031(Double.valueOf(this.ic18.getAic102().doubleValue()));
/*     */       
/*  72 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp = new AccountJsonObjectDTO.FinancePara(dto);
/*  73 */       fp.setAaa157("120572");
/*  74 */       fp.setEad018(Double.valueOf(this.ic18.getAic102().doubleValue()));
/*  75 */       List<AccountJsonObjectDTO.FinancePara> fpLst = new ArrayList<AccountJsonObjectDTO.FinancePara>();
/*  76 */       fpLst.add(fp);
/*  77 */       dto.getClass(); AccountJsonObjectDTO.BillOfDocumentPara bp = new AccountJsonObjectDTO.BillOfDocumentPara(dto);
/*  78 */       bp.setAac003(perDto.getAac003());
/*  79 */       bp.setAab004(orgDto.getAab004());
/*  80 */       bp.setAaz159(this.ic18.getAaz159());
/*  81 */       bp.setAab001(orgDto.getAab001());
/*  82 */       bp.setEac001(perDto.getEac001());
/*  83 */       bp.setAab019(orgDto.getAab019());
/*  84 */       dto.setBillOfDocumentPara(bp);
/*  85 */       dto.setFinanceParaLst(fpLst);
/*  86 */       dto.setMainInfoPara(mp);
/*  87 */       String backMsg = OldAgeAccountInterfaceBS.OldAgeAccountCollectApply(dto);
/*  88 */       JSONObject jObj = JSONObject.fromObject(backMsg);
/*  89 */       if (String.valueOf(jObj.getInt("ri_ret")).equalsIgnoreCase("0")) {
/*  90 */         Long ead001 = Long.valueOf(jObj.getLong("ead001"));
/*  91 */         this.ic18.setEad001(ead001);
/*  92 */         sess.update(this.ic18);
/*     */       } else {
/*  94 */         throw new AppException("璋冪敤璐㈠姟鎺ュ彛鎶ラ敊锛? + jObj.getString("rv_msg"));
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
/* 106 */     HBSession sess = HBUtil.getHBSession();
/* 107 */     Query query = sess.createQuery("from Ic18 i where i.aaz308=:aaz308");
/* 108 */     query.setLong("aaz308", aaz308.longValue());
/* 109 */     List<Ic18> ic18Lst = query.list();
/* 110 */     if (ic18Lst.size() > 0) {
/* 111 */       this.ic18 = ic18Lst.get(0);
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
/* 124 */     HBSession sess = HBUtil.getHBSession();
/* 125 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 126 */     UnitsPublicBS bs = new UnitsPublicBS();
/*     */     
/* 128 */     eventDto.setAaz002(this.subTurnsOutDTO.getAaz002());
/* 129 */     eventDto.setAaz309("AC27");
/*     */ 
/*     */     
/*     */     try {
/* 133 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 134 */     } catch (Exception e) {
/* 135 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 137 */     Long aaz259 = new Long(HBUtil.getSequence("SQ_AAZ259"));
/* 138 */     Ac27 ac27 = new Ac27();
/* 139 */     Ic18 ic18 = new Ic18();
/* 140 */     CopyIgnoreProperty.copy(this.subTurnsOutDTO, ac27);
/* 141 */     ac27.setAaz308(aaz308);
/* 142 */     ac27.setAae035(DateUtil.sysDateToNum());
/* 143 */     if (ac27.getAae160() == null || ac27.getAae160().equalsIgnoreCase("")) {
/* 144 */       ac27.setAae160("241");
/*     */     }
/* 146 */     sess.save(ac27);
/*     */     
/*     */     try {
/* 149 */       JSONArray jList = JSONArray.fromObject(this.subTurnsOutDTO.getAccountoutData());
/* 150 */       for (int i = 0; i < jList.size(); i++) {
/* 151 */         JSONObject jo = jList.getJSONObject(i);
/* 152 */         Long eaz097 = new Long(HBUtil.getSequence("SQ_EAZ097"));
/* 153 */         Long aae041 = null;
/* 154 */         if (jo.containsKey("aae041")) {
/* 155 */           if (jo.getString("aae041") != null && !jo.getString("aae041").equals("")) {
/* 156 */             aae041 = Long.valueOf(jo.getLong("aae041"));
/*     */           } else {
/* 158 */             aae041 = null;
/*     */           } 
/*     */         } else {
/* 161 */           aae041 = null;
/*     */         } 
/* 163 */         Long aae042 = null;
/* 164 */         if (jo.containsKey("aae042")) {
/* 165 */           if (jo.getString("aae042") != null && !jo.getString("aae042").equals("")) {
/* 166 */             aae042 = Long.valueOf(jo.getLong("aae042"));
/*     */           } else {
/* 168 */             aae042 = null;
/*     */           } 
/*     */         } else {
/* 171 */           aae042 = null;
/*     */         } 
/* 173 */         Long eac003 = null;
/* 174 */         if (jo.containsKey("eac003")) {
/* 175 */           if (jo.getString("eac003") != null && !jo.getString("eac003").equals("")) {
/* 176 */             eac003 = Long.valueOf(jo.getLong("eac003"));
/*     */           } else {
/* 178 */             eac003 = null;
/*     */           } 
/*     */         } else {
/* 181 */           eac003 = null;
/*     */         } 
/* 183 */         Double aae180 = null;
/* 184 */         if (jo.containsKey("aae180")) {
/* 185 */           if (jo.getString("aae180") != null && !jo.getString("aae180").equals("")) {
/* 186 */             aae180 = Double.valueOf(jo.getDouble("aae180"));
/*     */           } else {
/* 188 */             aae180 = null;
/*     */           } 
/*     */         } else {
/* 191 */           aae180 = null;
/*     */         } 
/* 193 */         Double eae026 = null;
/* 194 */         Double eic004 = null;
/* 195 */         Long aae079 = null;
/* 196 */         if (jo.containsKey("aae079")) {
/* 197 */           if (jo.getString("aae079") != null && !jo.getString("aae079").equals("")) {
/* 198 */             aae079 = Long.valueOf(jo.getLong("aae079"));
/*     */           } else {
/* 200 */             aae079 = null;
/*     */           } 
/*     */         } else {
/* 203 */           aae079 = null;
/*     */         } 
/* 205 */         String aaa027 = null;
/* 206 */         if (jo.containsKey("aaa027")) {
/* 207 */           if (jo.getString("aaa027") != null && !jo.getString("aaa027").equals("")) {
/* 208 */             aaa027 = jo.getString("aaa027");
/*     */           } else {
/* 210 */             aaa027 = null;
/*     */           } 
/*     */         } else {
/* 213 */           aaa027 = null;
/*     */         } 
/* 215 */         Double aaa042 = null;
/* 216 */         if (jo.containsKey("aaa042")) {
/* 217 */           if (jo.getString("aaa042") != null && !jo.getString("aaa042").equals("")) {
/* 218 */             aaa042 = Double.valueOf(jo.getDouble("aaa042"));
/*     */           } else {
/* 220 */             aaa042 = null;
/*     */           } 
/*     */         } else {
/* 223 */           aaa042 = null;
/*     */         } 
/* 225 */         Double aaa041 = null;
/* 226 */         if (jo.containsKey("aaa041")) {
/* 227 */           if (jo.getString("aaa041") != null && !jo.getString("aaa041").equals("")) {
/* 228 */             aaa041 = Double.valueOf(jo.getDouble("aaa041"));
/*     */           } else {
/* 230 */             aaa041 = null;
/*     */           } 
/*     */         } else {
/* 233 */           aaa041 = null;
/*     */         } 
/* 235 */         Double eac021 = null;
/* 236 */         if (jo.containsKey("eac021")) {
/* 237 */           if (jo.getString("eac021") != null && !jo.getString("eac021").equals("")) {
/* 238 */             eac021 = Double.valueOf(jo.getDouble("eac021"));
/*     */           } else {
/* 240 */             eac021 = null;
/*     */           } 
/*     */         } else {
/* 243 */           eac021 = null;
/*     */         } 
/* 245 */         Double eac022 = null;
/* 246 */         if (jo.containsKey("eac022")) {
/* 247 */           if (jo.getString("eac022") != null && !jo.getString("eac022").equals("")) {
/* 248 */             eac022 = Double.valueOf(jo.getDouble("eac022"));
/*     */           } else {
/* 250 */             eac022 = null;
/*     */           } 
/*     */         } else {
/* 253 */           eac022 = null;
/*     */         } 
/* 255 */         Double eac023 = null;
/* 256 */         if (jo.containsKey("eac023")) {
/* 257 */           if (jo.getString("eac023") != null && !jo.getString("eac023").equals("")) {
/* 258 */             eac023 = Double.valueOf(jo.getDouble("eac023"));
/*     */           } else {
/* 260 */             eac023 = null;
/*     */           } 
/*     */         } else {
/* 263 */           eac023 = null;
/*     */         } 
/* 265 */         Double eac024 = null;
/* 266 */         if (jo.containsKey("eac024")) {
/* 267 */           if (jo.getString("eac024") != null && !jo.getString("eac024").equals("")) {
/* 268 */             eac024 = Double.valueOf(jo.getDouble("eac024"));
/*     */           } else {
/* 270 */             eac024 = null;
/*     */           } 
/*     */         } else {
/* 273 */           eac024 = null;
/*     */         } 
/* 275 */         Double eac027 = null;
/* 276 */         if (jo.containsKey("eac027")) {
/* 277 */           if (jo.getString("eac027") != null && !jo.getString("eac027").equals("")) {
/* 278 */             eac027 = Double.valueOf(jo.getDouble("eac027"));
/*     */           } else {
/* 280 */             eac027 = null;
/*     */           } 
/*     */         } else {
/* 283 */           eac027 = null;
/*     */         } 
/* 285 */         Double eac028 = null;
/* 286 */         if (jo.containsKey("eac028")) {
/* 287 */           if (jo.getString("eac028") != null && !jo.getString("eac028").equals("")) {
/* 288 */             eac028 = Double.valueOf(jo.getDouble("eac028"));
/*     */           } else {
/* 290 */             eac028 = null;
/*     */           } 
/*     */         } else {
/* 293 */           eac028 = null;
/*     */         } 
/* 295 */         Long aae001 = null;
/* 296 */         if (jo.containsKey("aae001")) {
/* 297 */           if (jo.getString("aae001") != null && !jo.getString("aae001").equals("")) {
/* 298 */             aae001 = Long.valueOf(jo.getLong("aae001"));
/*     */           } else {
/* 300 */             aae001 = null;
/*     */           } 
/*     */         } else {
/* 303 */           aae001 = null;
/*     */         } 
/* 305 */         Long aaz001 = null;
/* 306 */         aaz001 = this.subTurnsOutDTO.getAaz001();
/* 307 */         Double aaa043 = null;
/* 308 */         if (jo.containsKey("aaa043")) {
/* 309 */           if (jo.getString("aaa043") != null && !jo.getString("aaa043").equals("")) {
/* 310 */             aaa043 = Double.valueOf(jo.getDouble("aaa043"));
/*     */           } else {
/* 312 */             aaa043 = null;
/*     */           } 
/*     */         } else {
/* 315 */           aaa043 = null;
/*     */         } 
/*     */         
/* 318 */         Ic56 ic56 = new Ic56();
/* 319 */         ic56.setEaz097(eaz097);
/* 320 */         ic56.setAaz308(aaz308);
/* 321 */         ic56.setAae041(aae041);
/* 322 */         ic56.setAae042(aae042);
/* 323 */         ic56.setEac003(eac003);
/* 324 */         ic56.setAae180(aae180);
/* 325 */         ic56.setEae026(eae026);
/* 326 */         ic56.setEic004(eic004);
/* 327 */         ic56.setAae079(aae079);
/* 328 */         ic56.setAaa027(aaa027);
/* 329 */         ic56.setAaa042(aaa042);
/* 330 */         ic56.setAaa041(aaa041);
/* 331 */         ic56.setEac021(eac021);
/* 332 */         ic56.setEac022(eac022);
/* 333 */         ic56.setEac023(eac023);
/* 334 */         ic56.setEac024(eac024);
/* 335 */         ic56.setEac027(eac027);
/* 336 */         ic56.setEac028(eac028);
/* 337 */         ic56.setAae001(aae001);
/* 338 */         ic56.setAaz001(aaz001);
/* 339 */         ic56.setAaa043(aaa043);
/* 340 */         sess.save(ic56);
/*     */       } 
/* 342 */     } catch (Exception e) {
/* 343 */       throw new AppException("淇濆瓨鍘嗗勾缂磋垂鍙婁釜浜鸿处鎴疯璐︿俊鎭け璐ワ紒", e);
/*     */     } 
/*     */     
/* 346 */     CopyIgnoreProperty.copy(this.subTurnsOutDTO, ic18);
/* 347 */     ic18.setAaz259(aaz259);
/* 348 */     ic18.setAaz308(aaz308);
/* 349 */     ic18.setEad001(Long.valueOf(0L));
/* 350 */     ic18.setEad137(Long.valueOf(0L));
/*     */     
/* 352 */     ic18.setAic102(this.subTurnsOutDTO.getLateryearmoney());
/* 353 */     ic18.setAic334(this.subTurnsOutDTO.getTcbf());
/* 354 */     ic18.setEac071("8");
/* 355 */     ic18.setAae033(Long.valueOf(bs.findlasttime(this.subTurnsOutDTO.getAaz159()) + "01"));
/* 356 */     ic18.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 357 */     ic18.setAae036(HBUtil.getSysdate());
/* 358 */     sess.save(ic18);
/* 359 */     return null;
/*     */   }
/*     */   
/*     */   public Ic18 getIc18() {
/* 363 */     return this.ic18;
/*     */   }
/*     */   
/*     */   public void setIc18(Ic18 ic18) {
/* 367 */     this.ic18 = ic18;
/*     */   }
/*     */ 
/*     */   
/*     */   public void OldAccountCalculate(Long aaz159, Long aae030, String eac040) throws AppException {
/*     */     try {
/* 373 */       Connection conn = HBUtil.getHBSession().connection();
/* 374 */       CallableStatement proc = conn
/* 375 */         .prepareCall("{ call SBP_ACCOUNT.p_Calculatepsaccountpri(?,?,?,?,?) }");
/* 376 */       proc.setLong(1, aaz159.longValue());
/* 377 */       proc.setLong(2, aae030.longValue());
/* 378 */       proc.setString(3, eac040);
/* 379 */       proc.registerOutParameter(4, 4);
/* 380 */       proc.registerOutParameter(5, 12);
/* 381 */       proc.execute();
/* 382 */       Integer retcode = Integer.valueOf(proc.getInt(4));
/* 383 */       if (retcode.intValue() < 0) {
/* 384 */         throw new AppException(proc.getString(5));
/*     */       }
/* 386 */       conn.commit();
/* 387 */     } catch (Exception e) {
/* 388 */       if (e instanceof AppException) {
/* 389 */         throw (AppException)e;
/*     */       }
/* 391 */       throw new AppException("鍏昏€佽处鎴风粨鎭け璐?, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public SubTurnsOutDTO getTransinformation(String aac078) throws AppException {
/* 397 */     SubTurnsOutDTO outDTO = new SubTurnsOutDTO();
/* 398 */     HBSession session = HBUtil.getHBSession();
/* 399 */     SQLQuery query = null;
/* 400 */     query = session.createSQLQuery("select aae008 aac080,aae009 eac073 from ad11 where ead001 = (select ead001 from (select ead001 from ad11 where aae010 = '" + 
/* 401 */         aac078 + "' order by ead001 desc) where rownum =1)");
/* 402 */     Object[] obj = (Object[])query.uniqueResult();
/* 403 */     if (obj != null) {
/* 404 */       if (obj[0] != null) {
/* 405 */         outDTO.setAac080(obj[0].toString());
/*     */       }
/* 407 */       if (obj[1] != null) {
/* 408 */         outDTO.setEac073(obj[1].toString());
/*     */       }
/*     */     } 
/*     */     
/* 412 */     SQLQuery queryIc03 = null;
/* 413 */     queryIc03 = session.createSQLQuery("select aac077 aac077,aac076 aac076,aac079 aac079,aae004 aae004,aac080 aac080,eac073 eac073 from ic03 where aaz259 = (select aaz259 from (select aaz259 from ic03 where aac078 = '" + 
/* 414 */         aac078 + "' order by aaz259 desc) where rownum =1)");
/* 415 */     Object[] objIc03 = (Object[])queryIc03.uniqueResult();
/* 416 */     if (objIc03 != null) {
/* 417 */       if (objIc03[0] != null) {
/* 418 */         outDTO.setAac077(objIc03[0].toString());
/*     */       }
/* 420 */       if (objIc03[1] != null) {
/* 421 */         outDTO.setAac076(objIc03[1].toString());
/*     */       }
/* 423 */       if (objIc03[2] != null) {
/* 424 */         outDTO.setAac079(objIc03[2].toString());
/*     */       }
/* 426 */       if (objIc03[3] != null) {
/* 427 */         outDTO.setAae004(objIc03[3].toString());
/*     */       }
/* 429 */       if (objIc03[4] != null) {
/* 430 */         outDTO.setAac080(objIc03[4].toString());
/*     */       }
/* 432 */       if (objIc03[5] != null) {
/* 433 */         outDTO.setEac073(objIc03[5].toString());
/*     */       }
/*     */     } 
/*     */     
/* 437 */     return outDTO;
/*     */   }
/*     */   
/*     */   public SubTurnsOutDTO getSIInfo(String aac079) throws AppException {
/* 441 */     SubTurnsOutDTO outDTO = new SubTurnsOutDTO();
/* 442 */     HBSession session = HBUtil.getHBSession();
/* 443 */     SQLQuery queryIc03 = null;
/* 444 */     queryIc03 = session.createSQLQuery("select aac077 aac077,aac076 aac076,aac079 aac079,aae004 aae004,aac080 aac080,eac073 eac073,aac078 aac078 from ic03 where aaz259 = (select aaz259 from (select aaz259 from ic03 where aac079 = '" + 
/* 445 */         aac079 + "' order by aaz259 desc) where rownum =1)");
/* 446 */     Object[] objIc03 = (Object[])queryIc03.uniqueResult();
/* 447 */     if (objIc03 != null) {
/* 448 */       if (objIc03[0] != null) {
/* 449 */         outDTO.setAac077(objIc03[0].toString());
/*     */       }
/* 451 */       if (objIc03[1] != null) {
/* 452 */         outDTO.setAac076(objIc03[1].toString());
/*     */       }
/* 454 */       if (objIc03[2] != null) {
/* 455 */         outDTO.setAac079(objIc03[2].toString());
/*     */       }
/* 457 */       if (objIc03[3] != null) {
/* 458 */         outDTO.setAae004(objIc03[3].toString());
/*     */       }
/* 460 */       if (objIc03[4] != null) {
/* 461 */         outDTO.setAac080(objIc03[4].toString());
/*     */       }
/* 463 */       if (objIc03[5] != null) {
/* 464 */         outDTO.setEac073(objIc03[5].toString());
/*     */       }
/* 466 */       if (objIc03[6] != null) {
/* 467 */         outDTO.setAac078(objIc03[6].toString());
/*     */       }
/*     */     } 
/* 470 */     return outDTO;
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
/*     */   public SubTurnsOutDTO getSubTurnsOutDTO() {
/* 499 */     return this.subTurnsOutDTO;
/*     */   }
/*     */   
/*     */   public void setSubTurnsOutDTO(SubTurnsOutDTO subTurnsOutDTO) {
/* 503 */     this.subTurnsOutDTO = subTurnsOutDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\SubTurnsOutEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
