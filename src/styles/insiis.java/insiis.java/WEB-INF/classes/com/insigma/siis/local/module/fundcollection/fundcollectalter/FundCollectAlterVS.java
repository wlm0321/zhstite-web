/*     */ package WEB.com.insigma.siis.local.module.fundcollection.fundcollectalter;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.SysfunctionManager;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.sysmanager.comm.entity.Sysfunction;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CollectRuleDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PayBaseControlBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.AuditingBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac43DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FundCollectAlterBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FundCollectAlterDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class FundCollectAlterVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void checkeFundCollectIsAudit(Long aac001) throws AppException {
/*  57 */     if (!AuditingBS.checkPersonAuditingIsDoneOrNot(aac001, "CommonAudit", "A20104").booleanValue()) {
/*  58 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囩即璐规槑缁嗚皟鏁达紝浣嗘湭瀹℃牳锛岃鍘诲鏍哥獥鍙ｏ紒");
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
/*     */   public List<KeyAndValueDTO> getAae140KeyAndValue(Long aac001) throws AppException {
/*  70 */     PersonPublicBS bs = new PersonPublicBS();
/*  71 */     return bs.getAae140KeyAndValue(aac001);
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
/*     */   public ArchiveQueryDTO getPersonFundCollectInfo(Long aac001, String aae140, String aae078, Long aae003beg, Long aae003end) throws AppException {
/*  85 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*  86 */     return bs.getInsureCollectInfo(aac001, aae140, aae003beg, aae003end, aae078, "1", "0");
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac43DTO> getPersonFundCollectInfoByManualInsertTwo(String collectInfo) throws AppException {
/* 215 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 216 */     Double eaa023 = payBs.findEaa023();
/* 217 */     JSONObject jObj = JSONObject.fromObject(collectInfo);
/*     */ 
/*     */     
/* 220 */     String aaa027 = jObj.getString("aaa027");
/* 221 */     Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 222 */     Long aaz001 = Long.valueOf(jObj.getLong("aaz001"));
/* 223 */     String aae140 = jObj.getString("aae140");
/* 224 */     Double aic020 = Double.valueOf(jObj.getDouble("aic020"));
/* 225 */     String aab033 = jObj.getString("aab033");
/* 226 */     Long aae041_21 = Long.valueOf(jObj.getLong("aae041"));
/* 227 */     Long aae041 = Long.valueOf(jObj.getLong("aae041"));
/* 228 */     Long aae042 = Long.valueOf(jObj.getLong("aae042"));
/* 229 */     String eac002 = jObj.getString("eac002");
/* 230 */     String aae078 = jObj.getString("aae078");
/* 231 */     String aaa115 = jObj.getString("aaa115");
/* 232 */     Double a1 = Double.valueOf(jObj.getDouble("a1"));
/* 233 */     Double a2 = Double.valueOf(jObj.getDouble("a2"));
/* 234 */     Double a3 = Double.valueOf(jObj.getDouble("a3"));
/* 235 */     Double a4 = Double.valueOf(jObj.getDouble("a4"));
/* 236 */     Double eaa010 = Double.valueOf(jObj.getDouble("eaa010"));
/* 237 */     Double eaa007 = Double.valueOf(jObj.getDouble("eaa007"));
/* 238 */     Double eaa043 = Double.valueOf(jObj.getDouble("eaa043"));
/* 239 */     Double eaa042 = Double.valueOf(jObj.getDouble("eaa042"));
/* 240 */     String ezd001 = jObj.getString("ezd001");
/* 241 */     String aae079 = jObj.getString("aae079");
/* 242 */     Long aaz289 = Long.valueOf(jObj.getLong("aaz289"));
/* 243 */     Long eac003 = Long.valueOf(jObj.getLong("eac003"));
/* 244 */     PersonnelInsuranceBS personInsureBs = new PersonnelInsuranceBS();
/*     */ 
/*     */     
/* 247 */     Long aaz159 = Long.valueOf(0L);
/* 248 */     List<ArchiveregDTO.ArchiveInsurePara> pLst = personInsureBs.getPersonnelInsuranceInfo(aac001, null, null, aae140);
/* 249 */     ArchiveregDTO.ArchiveInsurePara p = null;
/* 250 */     if (pLst.size() > 0) {
/* 251 */       p = pLst.get(0);
/* 252 */       aaz159 = p.getAaz159();
/*     */     } else {
/* 254 */       throw new AppException("浜哄憳鏈弬淇? + CodeManager.getValueByCode("AAE140", aae140));
/*     */     } 
/* 256 */     List<Ac43DTO> dtoLst = new ArrayList<Ac43DTO>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 264 */     while (aae041.longValue() <= aae042.longValue()) {
/* 265 */       Ac43DTO ac43Dto = new Ac43DTO();
/* 266 */       Long aaz223 = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/*     */       
/* 268 */       ac43Dto.setAaa027(aaa027);
/* 269 */       ac43Dto.setAaz223(aaz223);
/* 270 */       ac43Dto.setEaz058(Long.valueOf(0L));
/* 271 */       ac43Dto.setEaz035(Long.valueOf(0L));
/* 272 */       ac43Dto.setAae002(aae041);
/* 273 */       ac43Dto.setAae003(aae041);
/* 274 */       ac43Dto.setAab033(aab033);
/* 275 */       ac43Dto.setAac001(aac001);
/* 276 */       ac43Dto.setAaz001(aaz001);
/* 277 */       ac43Dto.setAae140(aae140);
/* 278 */       ac43Dto.setEzd001(ezd001);
/* 279 */       ac43Dto.setEac002(eac002);
/*     */       
/* 281 */       ac43Dto.setEac003(eac003);
/*     */       
/* 283 */       ac43Dto.setAic020(aic020);
/*     */       
/* 285 */       if (aae140.equals("21")) {
/* 286 */         ac43Dto.setAae020(Double.valueOf(0.0D));
/* 287 */         ac43Dto.setAae022(Double.valueOf(0.0D));
/*     */       } else {
/*     */         
/* 290 */         ac43Dto.setAae020(Double.valueOf(Arith.add(Arith.mul(aic020.doubleValue(), Arith.div(a1.doubleValue(), 100.0D, 4)), eaa010.doubleValue())));
/* 291 */         ac43Dto.setAae022(Double.valueOf(Arith.add(Arith.mul(aic020.doubleValue(), Arith.div(a2.doubleValue(), 100.0D, 4)), eaa007.doubleValue())));
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 297 */       ac43Dto.setAae021(Double.valueOf(Arith.add(Arith.mul(aic020.doubleValue(), Arith.div(a3.doubleValue(), 100.0D, 4)), eaa043.doubleValue())));
/*     */       
/* 299 */       ac43Dto.setAae023(Double.valueOf(Arith.add(Arith.mul(aic020.doubleValue(), Arith.div(a4.doubleValue(), 100.0D, 4)), eaa042.doubleValue())));
/* 300 */       ac43Dto.setAae024(Double.valueOf(0.0D));
/* 301 */       ac43Dto.setAae025(Double.valueOf(0.0D));
/* 302 */       ac43Dto.setAae026(Double.valueOf(0.0D));
/* 303 */       ac43Dto.setAae027(Double.valueOf(0.0D));
/* 304 */       ac43Dto.setAae028(Double.valueOf(0.0D));
/* 305 */       ac43Dto.setAae029(Double.valueOf(0.0D));
/* 306 */       ac43Dto.setEac066(p.getEac066());
/* 307 */       ac43Dto.setAac013(p.getAac013());
/*     */       
/* 309 */       ac43Dto.setAaz159(aaz159);
/* 310 */       ac43Dto.setAaz157(p.getAaz157());
/* 311 */       ac43Dto.setAaz289(aaz289);
/* 312 */       if (aaz289.longValue() == 1009L) {
/* 313 */         ac43Dto.setAaa121("A20079");
/*     */       }
/* 315 */       ac43Dto.setAaz308(Long.valueOf(0L));
/* 316 */       ac43Dto.setAae078(aae078);
/*     */       
/* 318 */       if (aae079 != null && !"".equalsIgnoreCase(aae079)) {
/* 319 */         ac43Dto.setAae079(DateUtil.stringToDate(aae079, "yyyyMMdd"));
/*     */       }
/* 321 */       else if ("0".equalsIgnoreCase(aae078)) {
/* 322 */         ac43Dto.setAae079(null);
/*     */       } else {
/* 324 */         ac43Dto.setAae079(DateUtil.stringToDate(String.valueOf(aae041.toString()) + "01", "yyyyMMdd"));
/*     */       } 
/*     */       
/* 327 */       ac43Dto.setAaa115(aaa115);
/* 328 */       ac43Dto.setAae058(Double.valueOf(Arith.add(ac43Dto.getAae020().doubleValue(), ac43Dto.getAae022().doubleValue())));
/* 329 */       ac43Dto.setYear(ac43Dto.getAae003().toString().substring(0, 4));
/* 330 */       if (eac003.longValue() == 1L) {
/* 331 */         ArchiveQueryDTO aqdto = personInsureBs.getInsureCollectInfo(aac001, aae140, aae041, aae041, null, null, "0");
/* 332 */         if (aqdto.getAc43Lst() != null && aqdto.getAc43Lst().size() > 0) {
/* 333 */           Long eac003_sum = Long.valueOf(0L);
/* 334 */           for (int i = 0; i < aqdto.getAc43Lst().size(); i++) {
/* 335 */             ArchiveQueryDTO.ArchiveQueryCollectPara para = aqdto.getAc43Lst().get(i);
/* 336 */             eac003_sum = Long.valueOf(eac003_sum.longValue() + para.getEac003().longValue());
/*     */           } 
/* 338 */           if (eac003_sum.longValue() > 0L) {
/* 339 */             ac43Dto.setFlag(false);
/*     */           } else {
/* 341 */             ac43Dto.setFlag(true);
/*     */           } 
/*     */         } else {
/*     */           
/* 345 */           ac43Dto.setFlag(true);
/*     */         } 
/*     */       } else {
/*     */         
/* 349 */         ac43Dto.setFlag(true);
/*     */       } 
/*     */       
/* 352 */       dtoLst.add(ac43Dto);
/* 353 */       aae041 = Long.valueOf(DateUtil.addMonths(aae041.intValue(), 1));
/*     */     } 
/*     */     
/* 356 */     if (aae140 != null && aae140.equalsIgnoreCase("20") && !ezd001.equalsIgnoreCase("27")) {
/* 357 */       PayBaseControlBS bs = new PayBaseControlBS();
/* 358 */       while (aae041_21.longValue() <= aae042.longValue()) {
/* 359 */         CollectRuleDTO dto = bs.getCollectRuleInfo("21", aae041_21);
/* 360 */         Ac43DTO ac43Dto = new Ac43DTO();
/* 361 */         Long aaz223 = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/*     */         
/* 363 */         ac43Dto.setAaa027(aaa027);
/* 364 */         ac43Dto.setAaz223(aaz223);
/* 365 */         ac43Dto.setEaz058(Long.valueOf(0L));
/* 366 */         ac43Dto.setEaz035(Long.valueOf(0L));
/* 367 */         ac43Dto.setAae002(aae041_21);
/* 368 */         ac43Dto.setAae003(aae041_21);
/* 369 */         ac43Dto.setAab033(aab033);
/* 370 */         ac43Dto.setAac001(aac001);
/* 371 */         ac43Dto.setAaz001(aaz001);
/* 372 */         ac43Dto.setAae140("21");
/* 373 */         if (ezd001.equalsIgnoreCase("20") || ezd001.equalsIgnoreCase("24")) {
/* 374 */           ac43Dto.setEzd001("21");
/* 375 */           ac43Dto.setAae024(Double.valueOf(2.0D));
/* 376 */           ac43Dto.setAae020(Double.valueOf(1.0D));
/* 377 */           ac43Dto.setAae023(Double.valueOf(-1.0D));
/* 378 */           ac43Dto.setAae026(Double.valueOf(1.0D));
/* 379 */         } else if (ezd001.equalsIgnoreCase("29")) {
/* 380 */           ac43Dto.setEzd001("29");
/* 381 */           ac43Dto.setAae024(Double.valueOf(2.0D));
/* 382 */           ac43Dto.setAae020(Double.valueOf(1.0D));
/* 383 */           ac43Dto.setAae023(Double.valueOf(-1.0D));
/* 384 */           ac43Dto.setAae026(Double.valueOf(1.0D));
/*     */         } 
/*     */         
/* 387 */         ac43Dto.setEac002(eac002);
/* 388 */         ac43Dto.setEac003(Long.valueOf(1L));
/* 389 */         ac43Dto.setAic020(eaa023);
/* 390 */         ac43Dto.setAae021(Double.valueOf(0.0D));
/* 391 */         ac43Dto.setAae022(dto.getAaa041());
/* 392 */         ac43Dto.setAae025(Double.valueOf(0.0D));
/* 393 */         ac43Dto.setAae027(Double.valueOf(0.0D));
/* 394 */         ac43Dto.setAae028(Double.valueOf(0.0D));
/* 395 */         ac43Dto.setAae029(Double.valueOf(0.0D));
/* 396 */         ac43Dto.setEac066(p.getEac066());
/* 397 */         ac43Dto.setAac013(p.getAac013());
/*     */         
/* 399 */         ac43Dto.setAaz159(aaz159);
/* 400 */         ac43Dto.setAaz157(p.getAaz157());
/* 401 */         ac43Dto.setAaz289(Long.valueOf(0L));
/* 402 */         ac43Dto.setAaz308(Long.valueOf(0L));
/* 403 */         ac43Dto.setAae078(aae078);
/*     */         
/* 405 */         if (aae079 != null && !"".equalsIgnoreCase(aae079)) {
/* 406 */           ac43Dto.setAae079(DateUtil.stringToDate(aae079, "yyyyMMdd"));
/*     */         }
/* 408 */         else if ("0".equalsIgnoreCase(aae078)) {
/* 409 */           ac43Dto.setAae079(null);
/*     */         } else {
/* 411 */           ac43Dto.setAae079(DateUtil.stringToDate(String.valueOf(aae041_21.toString()) + "01", "yyyyMMdd"));
/*     */         } 
/* 413 */         ac43Dto.setAaa115(aaa115);
/* 414 */         ac43Dto.setAae058(Double.valueOf(Arith.add(ac43Dto.getAae020().doubleValue(), ac43Dto.getAae022().doubleValue())));
/* 415 */         ac43Dto.setYear(ac43Dto.getAae003().toString().substring(0, 4));
/* 416 */         ArchiveQueryDTO aqdto = personInsureBs.getInsureCollectInfo(aac001, "21", aae041_21, aae041_21, null, null, "0");
/* 417 */         if (aqdto.getAc43Lst() != null && aqdto.getAc43Lst().size() > 0) {
/* 418 */           ac43Dto.setFlag(false);
/*     */         } else {
/* 420 */           ac43Dto.setFlag(true);
/* 421 */         }  dtoLst.add(ac43Dto);
/* 422 */         aae041_21 = Long.valueOf(DateUtil.addMonths(aae041_21.intValue(), 1));
/*     */       } 
/*     */     } 
/*     */     
/* 426 */     return dtoLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(FundCollectAlterDTO dto) throws AppException {
/* 435 */     Long aaz002 = null;
/*     */     try {
/* 437 */       aaz002 = BusinessLogBS.initializeBusLog("A20104", "1");
/* 438 */     } catch (Exception e) {
/* 439 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 441 */     dto.setAaz002(aaz002);
/*     */     
/* 443 */     FundCollectAlterBS bs = new FundCollectAlterBS();
/* 444 */     bs.save(dto);
/* 445 */     AuditManager.addAudit(aaz002);
/* 446 */     Sysfunction sysfun = SysfunctionManager.getModuleSysfunction();
/* 447 */     if (!sysfun.getAuflag().equals("1") && dto.getAuflag().equals("1")) {
/* 448 */       AuditManager.audit(sysfun.getFunctionid(), new Long(OpLogManager.getOpseno()));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 459 */     FundCollectAlterBS bs = new FundCollectAlterBS();
/* 460 */     bs.audit(aaz002);
/*     */   }
/*     */   
/*     */   public String getAab004(String aab001) throws AppException {
/* 464 */     FundCollectAlterBS bs = new FundCollectAlterBS();
/* 465 */     return bs.getAab004(aab001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\fundcollectalter\FundCollectAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
