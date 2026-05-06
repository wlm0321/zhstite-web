/*     */ package WEB.com.insigma.siis.local.module.fundcollection.landpayment;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac38;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac39;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad10;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad12;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad18;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.module.fundcollection.landpayment.LandPayMentDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.medicareback.MedicareBackDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class LandPayMentBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void save(LandPayMentDTO dto) throws AppException {
/*  39 */     HBSession sess = HBUtil.getHBSession();
/*  40 */     SysCal syscal = new SysCal();
/*  41 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  42 */     eventDto.setAaz002(dto.getAaz002());
/*  43 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  44 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  45 */     List<String> aab301 = sess.createSQLQuery("select  aab301 from ac20 ac20,ae10 ae10 where ac20.aaz001=ae10.aaz001 and ac20.aae140='13'  and ac20.aac001= " + dto.getAac001()).list();
/*  46 */     Long aaz001 = Long.valueOf(251051L);
/*  47 */     if (aab301.size() > 0) {
/*  48 */       if (((String)aab301.get(0)).equals("330400"))
/*     */       {
/*  50 */         aaz001 = Long.valueOf(251051L);
/*     */       }
/*  52 */       if (((String)aab301.get(0)).equals("330402"))
/*     */       {
/*  54 */         aaz001 = Long.valueOf(251052L);
/*     */       }
/*  56 */       if (((String)aab301.get(0)).equals("330411"))
/*     */       {
/*  58 */         aaz001 = Long.valueOf(251053L);
/*     */       }
/*     */     } 
/*  61 */     List<Ac02> ac02Lst = bs.checkInsureInfotwo(dto.getAac001(), "10");
/*  62 */     eventDto.setAaz309("AC45");
/*  63 */     Long aaz308 = null;
/*     */     try {
/*  65 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  66 */     } catch (Exception e) {
/*  67 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*     */     
/*  70 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/*  71 */       Ac45 ac45 = new Ac45();
/*  72 */       ac45.setAaz308(aaz308);
/*  73 */       ac45.setAaa121(dto.getAaa121());
/*  74 */       ac45.setAaz157(Long.valueOf(0L));
/*  75 */       ac45.setAaz159(((Ac02)ac02Lst.get(0)).getAaz159());
/*  76 */       ac45.setAaz001(aaz001);
/*  77 */       ac45.setAac001(dto.getAac001());
/*  78 */       ac45.setAae140("10");
/*  79 */       ac45.setAab033(dto.getAab033());
/*  80 */       ac45.setEaa035(dto.getEaa035());
/*  81 */       ac45.setEaz133(dto.getEaz133());
/*  82 */       ac45.setAaa115("8");
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  87 */       ac45.setEaz036(Long.valueOf(200410L));
/*  88 */       ac45.setEaz037(Long.valueOf(201909L));
/*  89 */       ac45.setEac003(Long.valueOf(180L));
/*  90 */       if (dto.getAaa116().doubleValue() == 0.0D) {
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
/* 106 */         ac45.setAic020(Double.valueOf(11111.11D));
/* 107 */         ac45.setEaa048(Double.valueOf(11111.11D));
/* 108 */         ac45.setAae022(Double.valueOf(888.89D));
/* 109 */         ac45.setAae023(Double.valueOf(888.89D));
/* 110 */         ac45.setAae020(Double.valueOf(1111.11D));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */       else {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 127 */         ac45.setAic020(Double.valueOf(Arith.mul(11111.11D, dto.getAaa116().doubleValue())));
/* 128 */         ac45.setEaa048(Double.valueOf(Arith.mul(11111.11D, dto.getAaa116().doubleValue())));
/* 129 */         ac45.setAae022(Double.valueOf(Math.round(Arith.mul(888.89D, dto.getAaa116().doubleValue()) * 100.0D) * 0.01D));
/* 130 */         ac45.setAae023(Double.valueOf(Math.round(Arith.mul(888.89D, dto.getAaa116().doubleValue()) * 100.0D) * 0.01D));
/*     */         
/* 132 */         ac45.setAae020(Double.valueOf(Arith.mul(2000.0D, dto.getAaa116().doubleValue()) - ac45.getAae022().doubleValue()));
/*     */       } 
/* 134 */       ac45.setAae021(Double.valueOf(0.0D));
/* 135 */       ac45.setAae024(Double.valueOf(0.0D));
/* 136 */       ac45.setAae025(Double.valueOf(0.0D));
/* 137 */       ac45.setAae026(Double.valueOf(0.0D));
/* 138 */       ac45.setAae027(Double.valueOf(0.0D));
/* 139 */       ac45.setAae028(Double.valueOf(0.0D));
/* 140 */       ac45.setAae029(Double.valueOf(0.0D));
/* 141 */       ac45.setEzd001("00");
/* 142 */       sess.save(ac45);
/*     */     }
/*     */     else {
/*     */       
/* 146 */       Query query = HBUtil.getHBSession().createQuery(
/* 147 */           " from Ac02 a where a.aac001=:aac001 and a.aae140='10'");
/* 148 */       query.setLong("aac001", dto.getAac001().longValue());
/* 149 */       List<Ac02> ac02lst = query.list();
/* 150 */       if (ac02lst != null && !ac02lst.isEmpty()) {
/* 151 */         sess.delete(ac02lst.get(0));
/*     */       }
/* 153 */       sess.flush();
/*     */       
/* 155 */       Query query_2 = HBUtil.getHBSession().createQuery(
/* 156 */           " from Ac20 a where a.aac001=:aac001 and a.aae140='10'");
/* 157 */       query_2.setLong("aac001", dto.getAac001().longValue());
/* 158 */       List<Ac20> ac20lst = query_2.list();
/* 159 */       if (ac20lst != null && !ac20lst.isEmpty()) {
/* 160 */         sess.delete(ac20lst.get(0));
/*     */       }
/* 162 */       sess.flush();
/*     */       
/* 164 */       Ac02 ac02 = new Ac02();
/* 165 */       Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 166 */       ac02.setAaz159(aaz159);
/* 167 */       ac02.setAaz308(Long.valueOf(0L));
/* 168 */       ac02.setEaz132("1");
/* 169 */       ac02.setAaa027("330400");
/* 170 */       ac02.setAac001(dto.getAac001());
/* 171 */       ac02.setAae140("10");
/* 172 */       ac02.setAae030(syscal.getOpym());
/* 173 */       ac02.setAic001(Long.valueOf(0L));
/* 174 */       ac02.setAac033(syscal.getOpym());
/* 175 */       ac02.setAae206(syscal.getOpym());
/* 176 */       ac02.setEac070("0");
/* 177 */       ac02.setAac008("1");
/* 178 */       ac02.setAab050(syscal.getOpym());
/* 179 */       ac02.setAae011(name);
/* 180 */       ac02.setAae036(HBUtil.getSysdate());
/* 181 */       ac02.setEac086("1");
/* 182 */       ac02.setAae002(syscal.getOpym());
/* 183 */       sess.save(ac02);
/* 184 */       sess.flush();
/*     */       
/* 186 */       Ac20 ac20 = new Ac20();
/* 187 */       ac20.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 188 */       ac20.setAaz159(aaz159);
/* 189 */       ac20.setAaz308(Long.valueOf(0L));
/* 190 */       ac20.setEaz132("1");
/* 191 */       ac20.setAaa027("330400");
/* 192 */       ac20.setAaz001(aaz001);
/* 193 */       ac20.setAac001(dto.getAac001());
/* 194 */       ac20.setAae140("10");
/* 195 */       ac20.setEac066("10");
/* 196 */       ac20.setAac013("2");
/* 197 */       ac20.setAaz289(Long.valueOf("1001"));
/* 198 */       ac20.setAab033("2");
/* 199 */       ac20.setAae030(syscal.getOpym());
/* 200 */       ac20.setAic020(Double.valueOf(61.72D));
/* 201 */       ac20.setAac031("3");
/* 202 */       ac20.setAae011(name);
/* 203 */       ac20.setAae036(HBUtil.getSysdate());
/* 204 */       ac20.setEzd001("00");
/* 205 */       ac20.setAae002(syscal.getOpym());
/* 206 */       sess.save(ac20);
/* 207 */       sess.flush();
/*     */       
/* 209 */       Ac45 ac45 = new Ac45();
/* 210 */       ac45.setAaz308(aaz308);
/* 211 */       ac45.setAaa121(dto.getAaa121());
/* 212 */       ac45.setAaz157(Long.valueOf(0L));
/* 213 */       ac45.setAaz159(aaz159);
/* 214 */       ac45.setAaz001(aaz001);
/* 215 */       ac45.setAac001(dto.getAac001());
/* 216 */       ac45.setAae140("10");
/* 217 */       ac45.setAab033(dto.getAab033());
/* 218 */       ac45.setEaa035(dto.getEaa035());
/* 219 */       ac45.setEaz133(dto.getEaz133());
/* 220 */       ac45.setAaa115("8");
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 225 */       ac45.setEaz036(Long.valueOf(200410L));
/* 226 */       ac45.setEaz037(Long.valueOf(201909L));
/* 227 */       ac45.setEac003(Long.valueOf(180L));
/* 228 */       if (dto.getAaa116().doubleValue() == 0.0D) {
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
/* 244 */         ac45.setAic020(Double.valueOf(11111.11D));
/* 245 */         ac45.setEaa048(Double.valueOf(11111.11D));
/* 246 */         ac45.setAae022(Double.valueOf(888.89D));
/* 247 */         ac45.setAae023(Double.valueOf(888.89D));
/* 248 */         ac45.setAae020(Double.valueOf(1111.11D));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */       else {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 266 */         ac45.setAic020(Double.valueOf(Arith.mul(11111.11D, dto.getAaa116().doubleValue())));
/* 267 */         ac45.setEaa048(Double.valueOf(Arith.mul(11111.11D, dto.getAaa116().doubleValue())));
/* 268 */         ac45.setAae022(Double.valueOf(Math.round(Arith.mul(888.89D, dto.getAaa116().doubleValue()) * 100.0D) * 0.01D));
/* 269 */         ac45.setAae023(Double.valueOf(Math.round(Arith.mul(888.89D, dto.getAaa116().doubleValue()) * 100.0D) * 0.01D));
/*     */         
/* 271 */         ac45.setAae020(Double.valueOf(Arith.mul(2000.0D, dto.getAaa116().doubleValue()) - ac45.getAae022().doubleValue()));
/*     */       } 
/* 273 */       ac45.setAae021(Double.valueOf(0.0D));
/* 274 */       ac45.setAae024(Double.valueOf(0.0D));
/* 275 */       ac45.setAae025(Double.valueOf(0.0D));
/* 276 */       ac45.setAae026(Double.valueOf(0.0D));
/* 277 */       ac45.setAae027(Double.valueOf(0.0D));
/* 278 */       ac45.setAae028(Double.valueOf(0.0D));
/* 279 */       ac45.setAae029(Double.valueOf(0.0D));
/* 280 */       ac45.setEzd001("00");
/* 281 */       sess.save(ac45);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void farmersave(LandPayMentDTO dto) throws AppException {
/* 288 */     HBSession sess = HBUtil.getHBSession();
/* 289 */     SysCal syscal = new SysCal();
/* 290 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 291 */     eventDto.setAaz002(dto.getAaz002());
/* 292 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 293 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 294 */     List<Ac02> ac02Lst = bs.checkInsureInfotwo(dto.getAac001(), "10");
/* 295 */     eventDto.setAaz309("AC43");
/* 296 */     Long aaz308 = null;
/*     */     try {
/* 298 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 299 */     } catch (Exception e) {
/* 300 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 302 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 303 */       for (int i = 0; i < 58; i++) {
/* 304 */         Ac43 ac43 = new Ac43();
/* 305 */         ac43.setAaz223(Long.valueOf(
/* 306 */               HBUtil.getSequence("SQ_AAZ223").toString()));
/* 307 */         ac43.setEaz058(Long.valueOf(0L));
/* 308 */         ac43.setEaz035(Long.valueOf(0L));
/* 309 */         ac43.setAaa027("330400");
/* 310 */         ac43.setAae002(syscal.getOpym());
/* 311 */         Long aae003 = Long.valueOf(DateUtil.addMonths(200611, i));
/* 312 */         ac43.setAae003(aae003);
/* 313 */         ac43.setAaa115("1");
/* 314 */         ac43.setEac066(null);
/* 315 */         ac43.setAac013(null);
/* 316 */         ac43.setAab033("0");
/* 317 */         ac43.setAac001(dto.getAac001());
/* 318 */         ac43.setAaz001(dto.getAaz001());
/* 319 */         ac43.setAae140("10");
/* 320 */         ac43.setEac003(Long.valueOf(1L));
/* 321 */         ac43.setEac002("0");
/* 322 */         ac43.setAaz289(Long.valueOf(1001L));
/* 323 */         ac43.setAic020(Double.valueOf(1916.0D));
/* 324 */         ac43.setAae020(Double.valueOf(0.0D));
/* 325 */         ac43.setAae021(Double.valueOf(0.0D));
/* 326 */         ac43.setAae022(Double.valueOf(0.0D));
/*     */         
/* 328 */         ac43.setAae024(Double.valueOf(0.0D));
/* 329 */         ac43.setAae025(Double.valueOf(0.0D));
/* 330 */         ac43.setAae026(Double.valueOf(0.0D));
/* 331 */         ac43.setAae027(Double.valueOf(0.0D));
/* 332 */         ac43.setAae028(Double.valueOf(0.0D));
/* 333 */         ac43.setAae029(Double.valueOf(0.0D));
/* 334 */         ac43.setAae023(Double.valueOf(ac43.getAic020().doubleValue() * 0.08D));
/*     */         
/* 336 */         ac43.setAae058(ac43.getAae023());
/* 337 */         ac43.setAae017("0");
/* 338 */         ac43.setAae078("1");
/* 339 */         ac43.setAaz159(((Ac02)ac02Lst.get(0)).getAaz159());
/* 340 */         ac43.setAaz157(Long.valueOf(0L));
/* 341 */         ac43.setEzd001("00");
/* 342 */         ac43.setAaz308(Long.valueOf(0L));
/* 343 */         ac43.setAae079(HBUtil.getSysdate());
/* 344 */         ac43.setAaa121("A21009");
/* 345 */         sess.save(ac43);
/*     */       } 
/*     */     } else {
/*     */       
/* 349 */       Query query = HBUtil.getHBSession().createQuery(
/* 350 */           " from Ac02 a where a.aac001=:aac001 and a.aae140='10'");
/* 351 */       query.setLong("aac001", dto.getAac001().longValue());
/* 352 */       List<Ac02> ac02lst = query.list();
/* 353 */       if (ac02lst != null && !ac02lst.isEmpty()) {
/* 354 */         sess.delete(ac02lst.get(0));
/*     */       }
/* 356 */       sess.flush();
/*     */       
/* 358 */       Query query_2 = HBUtil.getHBSession().createQuery(
/* 359 */           " from Ac20 a where a.aac001=:aac001 and a.aae140='10'");
/* 360 */       query_2.setLong("aac001", dto.getAac001().longValue());
/* 361 */       List<Ac20> ac20lst = query_2.list();
/* 362 */       if (ac20lst != null && !ac20lst.isEmpty()) {
/* 363 */         sess.delete(ac20lst.get(0));
/*     */       }
/* 365 */       sess.flush();
/*     */       
/* 367 */       Ac02 ac02 = new Ac02();
/* 368 */       Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 369 */       ac02.setAaz159(aaz159);
/* 370 */       ac02.setAaz308(Long.valueOf(0L));
/* 371 */       ac02.setEaz132("1");
/* 372 */       ac02.setAaa027("330400");
/* 373 */       ac02.setAac001(dto.getAac001());
/* 374 */       ac02.setAae140("10");
/* 375 */       ac02.setAae030(syscal.getOpym());
/* 376 */       ac02.setAic001(Long.valueOf(0L));
/* 377 */       ac02.setAac033(syscal.getOpym());
/* 378 */       ac02.setAae206(syscal.getOpym());
/* 379 */       ac02.setEac070("0");
/* 380 */       ac02.setAac008("1");
/* 381 */       ac02.setAab050(syscal.getOpym());
/* 382 */       ac02.setAae011(name);
/* 383 */       ac02.setAae036(HBUtil.getSysdate());
/* 384 */       ac02.setEac086("1");
/* 385 */       ac02.setAae002(syscal.getOpym());
/* 386 */       sess.save(ac02);
/*     */       
/* 388 */       Ac20 ac20 = new Ac20();
/* 389 */       ac20.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 390 */       ac20.setAaz159(aaz159);
/* 391 */       ac20.setAaz308(Long.valueOf(0L));
/* 392 */       ac20.setEaz132("1");
/* 393 */       ac20.setAaa027("330400");
/* 394 */       ac20.setAaz001(dto.getAaz001());
/* 395 */       ac20.setAac001(dto.getAac001());
/* 396 */       ac20.setAae140("10");
/* 397 */       ac20.setEac066("10");
/* 398 */       ac20.setAac013("2");
/* 399 */       ac20.setAaz289(Long.valueOf("1001"));
/* 400 */       ac20.setAab033("2");
/* 401 */       ac20.setAae030(syscal.getOpym());
/* 402 */       ac20.setAic020(Double.valueOf(1916.0D));
/* 403 */       ac20.setAac031("3");
/* 404 */       ac20.setAae011(name);
/* 405 */       ac20.setAae036(HBUtil.getSysdate());
/* 406 */       ac20.setEzd001("00");
/* 407 */       ac20.setAae002(syscal.getOpym());
/* 408 */       sess.save(ac20);
/* 409 */       sess.flush();
/* 410 */       for (int i = 0; i < 58; i++) {
/* 411 */         Ac43 ac43 = new Ac43();
/* 412 */         ac43.setAaz223(Long.valueOf(
/* 413 */               HBUtil.getSequence("SQ_AAZ223").toString()));
/* 414 */         ac43.setEaz058(Long.valueOf(0L));
/* 415 */         ac43.setEaz035(Long.valueOf(0L));
/* 416 */         ac43.setAaa027("330400");
/* 417 */         ac43.setAae002(syscal.getOpym());
/* 418 */         Long aae003 = Long.valueOf(DateUtil.addMonths(200611, i));
/* 419 */         ac43.setAae003(aae003);
/* 420 */         ac43.setAaa115("1");
/* 421 */         ac43.setEac066(null);
/* 422 */         ac43.setAac013(null);
/* 423 */         ac43.setAab033("0");
/* 424 */         ac43.setAac001(dto.getAac001());
/* 425 */         ac43.setAaz001(dto.getAaz001());
/* 426 */         ac43.setAae140("10");
/* 427 */         ac43.setEac003(Long.valueOf(1L));
/* 428 */         ac43.setEac002("0");
/* 429 */         ac43.setAaz289(Long.valueOf(1001L));
/* 430 */         ac43.setAic020(Double.valueOf(1916.0D));
/* 431 */         ac43.setAae020(Double.valueOf(0.0D));
/* 432 */         ac43.setAae021(Double.valueOf(0.0D));
/* 433 */         ac43.setAae022(Double.valueOf(0.0D));
/*     */         
/* 435 */         ac43.setAae024(Double.valueOf(0.0D));
/* 436 */         ac43.setAae025(Double.valueOf(0.0D));
/* 437 */         ac43.setAae026(Double.valueOf(0.0D));
/* 438 */         ac43.setAae027(Double.valueOf(0.0D));
/* 439 */         ac43.setAae028(Double.valueOf(0.0D));
/* 440 */         ac43.setAae029(Double.valueOf(0.0D));
/* 441 */         ac43.setAae023(Double.valueOf(ac43.getAic020().doubleValue() * 0.08D));
/*     */         
/* 443 */         ac43.setAae058(ac43.getAae023());
/* 444 */         ac43.setAae017("0");
/* 445 */         ac43.setAae078("1");
/* 446 */         ac43.setAaz159(aaz159);
/* 447 */         ac43.setAaz157(Long.valueOf(0L));
/* 448 */         ac43.setEzd001("00");
/* 449 */         ac43.setAaz308(Long.valueOf(0L));
/* 450 */         ac43.setAae079(HBUtil.getSysdate());
/* 451 */         ac43.setAaa121("A21009");
/* 452 */         sess.save(ac43);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void incomesave(LandPayMentDTO dto) throws AppException {
/* 460 */     HBSession session = HBUtil.getHBSession();
/* 461 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 462 */     SysCal syscal = new SysCal();
/* 463 */     Ac38 ac38 = new Ac38();
/* 464 */     ac38.setAaz308(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 465 */     ac38.setAaa121(dto.getAaa121());
/* 466 */     ac38.setAac001(dto.getAac001());
/* 467 */     ac38.setAae020(Double.valueOf(0.0D));
/* 468 */     ac38.setAae022(Double.valueOf(-dto.getAic020()));
/* 469 */     ac38.setAae002(syscal.getOpym());
/* 470 */     ac38.setAae078("0");
/* 471 */     ac38.setAae011(name);
/* 472 */     ac38.setAae036(HBUtil.getSysdate());
/* 473 */     session.save(ac38);
/*     */   }
/*     */   
/*     */   public void saveYb(MedicareBackDTO dto, Long aaz002) throws AppException {
/* 477 */     HBSession session = HBUtil.getHBSession();
/* 478 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 479 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 480 */     SysCal syscal = new SysCal();
/* 481 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 482 */     eventDto.setAaz002(aaz002);
/* 483 */     eventDto.setAaz309("AC39");
/* 484 */     Long ead001 = Long.valueOf(HBUtil.getSequence("SQ_EAD001"));
/* 485 */     Long aaz308 = null;
/*     */     
/*     */     try {
/* 488 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 489 */     } catch (Exception e) {
/* 490 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*     */     
/* 493 */     List<String> aab301 = session.createSQLQuery("select  aab301 from ac20 ac20,ae10 ae10 where ac20.aaz001=ae10.aaz001 and ac20.aae140='13'  and ac20.aac001= " + dto.getAac001()).list();
/* 494 */     Long aaz001 = Long.valueOf(251312L);
/* 495 */     if (aab301.size() > 0 && (
/* 496 */       (String)aab301.get(0)).equals("330411"))
/*     */     {
/* 498 */       aaz001 = Long.valueOf(251311L);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 503 */     Ac39 ac39 = new Ac39();
/* 504 */     ac39.setAaz308(aaz308);
/* 505 */     ac39.setAaa121("A20062");
/* 506 */     ac39.setAac001(dto.getAac001());
/* 507 */     ac39.setAae002(dto.getAae002());
/* 508 */     ac39.setAaz002(aaz002);
/* 509 */     ac39.setEac070(dto.getEac070());
/* 510 */     ac39.setAic162(dto.getAic162());
/* 511 */     ac39.setAic005(dto.getAic001());
/* 512 */     ac39.setAic002(dto.getAic002());
/* 513 */     ac39.setAic010(dto.getAic010());
/* 514 */     ac39.setAic003(dto.getAic003());
/* 515 */     ac39.setAaa122(Double.valueOf(0.038D));
/* 516 */     ac39.setAic011(dto.getAic011());
/* 517 */     ac39.setAic004(Long.valueOf(0L));
/* 518 */     ac39.setAaa123(Double.valueOf(0.0D));
/* 519 */     ac39.setAic012(Double.valueOf(0.0D));
/* 520 */     ac39.setAic020(Double.valueOf(2112.0D));
/* 521 */     ac39.setAae140("20");
/* 522 */     ac39.setEzd001("20");
/* 523 */     ac39.setAae011(name);
/* 524 */     ac39.setAae036(HBUtil.getSysdate());
/* 525 */     ac39.setAic013(Double.valueOf(0.0D));
/* 526 */     ac39.setAaz001(aaz001);
/* 527 */     ac39.setEad001(ead001);
/* 528 */     session.save(ac39);
/*     */     
/* 530 */     Ad10 ad10 = new Ad10();
/* 531 */     ad10.setEad001(ead001);
/* 532 */     ad10.setAae002(syscal.getOpym());
/* 533 */     ad10.setAaz001(aaz001);
/* 534 */     ad10.setAac001(dto.getAac001());
/* 535 */     ad10.setAae140("20");
/* 536 */     ad10.setAaa121("A20062");
/* 537 */     ad10.setAab033("3");
/* 538 */     ad10.setAae020(Double.valueOf(0.0D));
/* 539 */     ad10.setAae022(Double.valueOf(dto.getAic010().doubleValue() + dto.getAic011().doubleValue()));
/* 540 */     ad10.setAae024(Double.valueOf(0.0D));
/* 541 */     ad10.setAae026(Double.valueOf(0.0D));
/* 542 */     ad10.setAae028(Double.valueOf(0.0D));
/* 543 */     ad10.setEad168(Double.valueOf(dto.getAic010().doubleValue() + dto.getAic011().doubleValue()));
/* 544 */     ad10.setEad169(Double.valueOf(0.0D));
/* 545 */     ad10.setEad136("0");
/* 546 */     ad10.setAae011(name);
/* 547 */     ad10.setAae036(HBUtil.getSysdate());
/* 548 */     ad10.setAae017("0");
/* 549 */     ad10.setAab084(Double.valueOf(0.0D));
/* 550 */     ad10.setEab024(Double.valueOf(0.0D));
/* 551 */     ad10.setEae054(Double.valueOf(0.0D));
/* 552 */     ad10.setEae055(Double.valueOf(0.0D));
/* 553 */     ad10.setEzd001("20");
/* 554 */     ad10.setEzd401("1");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 559 */     session.save(ad10);
/* 560 */     Ad12 ad12 = new Ad12();
/* 561 */     ad12.setEad027(Long.valueOf(HBUtil.getSequence("SQ_EAD027")));
/* 562 */     ad12.setEad001(ead001);
/* 563 */     ad12.setAaa157("2F0001");
/* 564 */     ad12.setEad018(dto.getAic010());
/* 565 */     ad12.setEad130("0");
/* 566 */     ad12.setEad167("0");
/* 567 */     session.save(ad12);
/* 568 */     if (dto.getAic011().doubleValue() != 0.0D) {
/* 569 */       Ad12 ad12_1 = new Ad12();
/* 570 */       ad12_1.setEad027(Long.valueOf(HBUtil.getSequence("SQ_EAD027")));
/* 571 */       ad12_1.setEad001(ead001);
/* 572 */       ad12_1.setAaa157("2F0002");
/* 573 */       ad12_1.setEad018(dto.getAic011());
/* 574 */       ad12_1.setEad130("0");
/* 575 */       ad12_1.setEad167("0");
/* 576 */       session.save(ad12_1);
/*     */     } 
/*     */     
/* 579 */     Ad18 ad18 = new Ad18();
/* 580 */     ad18.setEad132(Long.valueOf(HBUtil.getSequence("SQ_EAD132")));
/* 581 */     ad18.setEad001(ead001);
/* 582 */     ad18.setAaz312("AAB019");
/* 583 */     Ab01 ab01 = bs.checkaaz001(aaz001);
/* 584 */     ad18.setAaz313(ab01.getAab019());
/* 585 */     session.save(ad18);
/* 586 */     session.flush();
/*     */     
/* 588 */     Ac38 ac38 = new Ac38();
/* 589 */     ac38.setAaz308(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 590 */     ac38.setAaa121("A20062");
/* 591 */     ac38.setAac001(dto.getAac001());
/* 592 */     ac38.setAae020(Double.valueOf(0.0D));
/* 593 */     ac38.setAae022(Double.valueOf(dto.getAic010().doubleValue() + dto.getAic011().doubleValue()));
/* 594 */     ac38.setEaz035(Long.valueOf(0L));
/* 595 */     ac38.setAaz001(Long.valueOf(206921L));
/* 596 */     ac38.setAae002(syscal.getOpym());
/* 597 */     ac38.setAae078("0");
/* 598 */     ac38.setAae011(name);
/* 599 */     ac38.setEad001(ead001);
/* 600 */     ac38.setAae036(HBUtil.getSysdate());
/* 601 */     session.save(ac38);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkAac001Ac45(Long aac001) throws AppException {
/* 609 */     HBSession sess = HBUtil.getHBSession();
/* 610 */     StringBuffer sql = new StringBuffer();
/* 611 */     sql
/* 612 */       .append("select decode(aac004,1,decode(sign((Sbp_Public.f_Monbetween(to_number(to_char(SYSDATE,'yyyymm')),substr(aac006,0,6))+1)/12-60),-1,0,1 ),decode(sign((Sbp_Public.f_Monbetween(to_number(to_char(SYSDATE,'yyyymm')),substr(aac006,0,6))+1)/12-50),-1,0,1 ) ) aac001 from ac01 where aac001=" + 
/* 613 */         aac001);
/* 614 */     CommonQueryBS query = new CommonQueryBS();
/* 615 */     query.setConnection(sess.connection());
/* 616 */     query.setQuerySQL(sql.toString());
/* 617 */     Vector<?> vector = query.query();
/* 618 */     Iterator<?> iterator = vector.iterator();
/* 619 */     if (iterator.hasNext()) {
/* 620 */       while (iterator.hasNext()) {
/* 621 */         HashMap tmp = (HashMap)iterator.next();
/* 622 */         Long flag = Long.valueOf(tmp.get("aac001").toString());
/* 623 */         if (flag.longValue() == 0L) {
/* 624 */           throw new AppException("璇ヤ汉鍛樺勾榫勬湭鍒伴緞");
/*     */         }
/*     */       } 
/*     */     } else {
/* 628 */       throw new AppException("鍒ゆ柇骞撮緞鍑洪敊");
/*     */     } 
/*     */     
/* 631 */     Query query_2 = 
/* 632 */       HBUtil.getHBSession()
/* 633 */       .createQuery(
/* 634 */         "from Ac02 a where   a.aac001=:aac001 and a.aae140='13' and a.aac008='1'");
/* 635 */     query_2.setLong("aac001", aac001.longValue());
/* 636 */     List<Ac02> ac02Lst = query_2.list();
/* 637 */     if (ac02Lst == null || ac02Lst.isEmpty()) {
/* 638 */       throw new AppException("璇ヤ汉鍛樻病鏈夊湡寰佺殑闄╃涓嶈兘鍙傚姞鍦熷緛12000");
/*     */     }
/*     */     
/* 641 */     Query query_4 = 
/* 642 */       HBUtil.getHBSession()
/* 643 */       .createQuery(
/* 644 */         "from Ac60 a where   a.id.aac001=:aac001 and a.id.eae003='13' ");
/* 645 */     query_4.setLong("aac001", aac001.longValue());
/* 646 */     List<Ac60> ac60Lst = query_4.list();
/* 647 */     if (ac60Lst == null || ac60Lst.isEmpty()) {
/* 648 */       throw new AppException("璇ヤ汉鍛樻病鏈夊湡寰侀€€浼戝緟閬囷紒");
/*     */     }
/*     */     
/* 651 */     Query query_3 = 
/* 652 */       HBUtil.getHBSession()
/* 653 */       .createQuery(
/* 654 */         "from Ac02 a where a.aac001=:aac001 and a.aae140='14' and a.aac008='1'");
/* 655 */     query_3.setLong("aac001", aac001.longValue());
/* 656 */     ac02Lst = query_3.list();
/* 657 */     if (ac02Lst.size() > 0) {
/* 658 */       throw new AppException("璇ヤ汉鍛樻湭缁堟鍐滄潙鍏昏€佷繚闄╋紒");
/*     */     }
/*     */     
/* 661 */     Query query_1 = HBUtil.getHBSession().createQuery(
/* 662 */         "from Ac45 a where   a.aac001=:aac001 and a.aaa121='A21006'");
/* 663 */     query_1.setLong("aac001", aac001.longValue());
/* 664 */     List<Ac45> ac45Lst = query_1.list();
/* 665 */     if (ac45Lst == null || ac45Lst.isEmpty()) {
/* 666 */       return true;
/*     */     }
/* 668 */     return false;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\landpayment\LandPayMentBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
