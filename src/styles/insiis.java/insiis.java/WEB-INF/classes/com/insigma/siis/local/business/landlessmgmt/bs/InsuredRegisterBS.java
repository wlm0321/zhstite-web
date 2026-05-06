/*     */ package WEB.com.insigma.siis.local.business.landlessmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa02;
/*     */ import com.insigma.siis.local.business.common.entity.Aa05;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ae28;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ae29;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.ICN10;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.ICN20;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.InsuredRegisterDTO;
/*     */ import com.insigma.siis.local.module.landlessmgmt.highgrade.InsureItemDto;
/*     */ import com.insigma.siis.local.module.landlessmgmt.highgrade.ReportPrintDto;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Hibernate;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ import org.hibernate.type.Type;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InsuredRegisterBS
/*     */   extends BSSupport
/*     */ {
/*  44 */   HBSession session = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InsuredRegisterDTO findUnitsHighGrade(Long aaz001) throws AppException {
/*  55 */     String hql = "from Ab02 where aaz001 = :aaz001 and aae140 in ('12','17') and aab051 = '1' and aaz289 in (1206 ,1209, 1706,1709) ";
/*  56 */     Query query = this.session.createQuery(hql);
/*  57 */     query.setLong("aaz001", aaz001.longValue());
/*  58 */     List<Ab02> ab02s = query.list();
/*  59 */     List<UnitsInsureDTO> unitsInsureDTOs = new ArrayList<UnitsInsureDTO>();
/*  60 */     UnitsInsureDTO unitsInsureDTO = null;
/*  61 */     for (Ab02 ab02 : ab02s) {
/*  62 */       unitsInsureDTO = new UnitsInsureDTO();
/*  63 */       CopyIgnoreProperty.copy(ab02, unitsInsureDTO);
/*  64 */       unitsInsureDTO.setAic020(getAic020ByAaz289(ab02.getAaz289()));
/*     */       
/*  66 */       unitsInsureDTOs.add(unitsInsureDTO);
/*     */     } 
/*  68 */     InsuredRegisterDTO dto = new InsuredRegisterDTO();
/*  69 */     dto.setInsureItems(unitsInsureDTOs);
/*  70 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Long getAic020ByAaz289(Long aaz289) throws AppException {
/*  81 */     Long opym = (new SysCal()).getOpym();
/*  82 */     String hql = "from Aa02 where eaa022 = :aaz289 and eaa021  between 202012 and " + opym;
/*  83 */     Query query = this.session.createQuery(hql);
/*  84 */     query.setLong("aaz289", aaz289.longValue());
/*  85 */     Aa02 aa02 = (Aa02)query.uniqueResult();
/*  86 */     return Long.valueOf(aa02.getEaa023().longValue());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Aa05 getAa05ByAaz289(Long aaz289) throws AppException {
/*  97 */     Long opym = (new SysCal()).getOpym();
/*  98 */     String hql = "from Aa05 where aaz289 = :aaz289 and aae100='1' and " + opym + " between aae041 and nvl(aae042,'999999')";
/*  99 */     Query query = this.session.createQuery(hql);
/* 100 */     query.setLong("aaz289", aaz289.longValue());
/* 101 */     return (Aa05)query.uniqueResult();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InsuredRegisterDTO getOffsetMoney(Long aac001, Long aaz001, Long aic020) throws AppException {
/* 112 */     InsuredRegisterDTO dto = new InsuredRegisterDTO();
/* 113 */     dto.setAic020(aic020);
/*     */     
/* 115 */     String hql = "from Ac02 where aac001 = :aac001 and aae140 in ('12','17') ";
/* 116 */     Query query = this.session.createQuery(hql);
/* 117 */     query.setLong("aac001", aac001.longValue());
/* 118 */     List<Ac02> ac02s = query.list();
/* 119 */     if (ac02s.size() == 0) {
/* 120 */       dto.setTotalMoney(Double.valueOf(0.0D));
/* 121 */       return dto;
/*     */     } 
/*     */     
/* 124 */     for (Ac02 ac02 : ac02s) {
/* 125 */       accountBalanceacCrual(ac02.getAaz159(), "1");
/*     */     }
/*     */     
/* 128 */     Long opym = (new SysCal()).getOpym();
/* 129 */     Double totalMoney = getPersonAccountMoney(aac001, Long.valueOf(opym.toString().substring(0, 4)));
/* 130 */     dto.setTotalMoney(totalMoney);
/* 131 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Double getPersonAccountMoney(Long aac001, Long aae001) throws AppException {
/* 142 */     String sql = "select sum(eac027 + eac029 + eac028 + eac030) as totalMoney from ic02 where aac001 = :aac001 and aaa119 in ('12','17') and aae001 = :aae001";
/* 143 */     SQLQuery sQLQuery = this.session.createSQLQuery(sql).addScalar("totalMoney", (Type)Hibernate.DOUBLE);
/* 144 */     sQLQuery.setLong("aac001", aac001.longValue());
/* 145 */     sQLQuery.setLong("aae001", aae001.longValue());
/* 146 */     return (Double)sQLQuery.uniqueResult();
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
/*     */   private String getPersonType(String aae135) throws AppException {
/* 158 */     String sql = "select bac150 from bc15 where aac147 = :aac147";
/* 159 */     SQLQuery sQLQuery = this.session.createSQLQuery(sql).addScalar("bac150", (Type)Hibernate.STRING);
/* 160 */     sQLQuery.setString("aac147", aae135);
/* 161 */     return (String)sQLQuery.uniqueResult();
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
/*     */   private void accountBalanceacCrual(Long aaz159, String eac040) throws AppException {
/* 178 */     Connection conn = null;
/* 179 */     CallableStatement proc = null;
/*     */     try {
/* 181 */       Long opym = (new SysCal()).getOpym();
/*     */       
/* 183 */       conn = HBUtil.getHBSession().connection();
/* 184 */       proc = conn.prepareCall("{ call SBP_ACCOUNT.p_Calculatepsaccountpri(?,?,?,?,?) }");
/* 185 */       proc.setLong(1, aaz159.longValue());
/* 186 */       proc.setLong(2, opym.longValue());
/* 187 */       proc.setString(3, eac040);
/* 188 */       proc.registerOutParameter(4, 4);
/* 189 */       proc.registerOutParameter(5, 12);
/* 190 */       proc.execute();
/* 191 */       Integer retcode = Integer.valueOf(proc.getInt(4));
/* 192 */       if (retcode.intValue() < 0) {
/* 193 */         throw new AppException(proc.getString(5));
/*     */       }
/* 195 */       conn.commit();
/* 196 */       if (proc != null) {
/* 197 */         proc.close();
/*     */       }
/* 199 */     } catch (Exception e) {
/* 200 */       if (e instanceof AppException) {
/* 201 */         throw (AppException)e;
/*     */       }
/* 203 */       throw new AppException("鍏昏€佸勾搴﹁处鎴风粨鎭け璐?", e);
/*     */     } finally {
/*     */       try {
/* 206 */         if (conn != null) {
/* 207 */           conn.close();
/*     */         }
/* 209 */         if (proc != null) {
/* 210 */           proc.close();
/*     */         }
/* 212 */       } catch (Exception exception) {}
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ReportPrintDto save(InsuredRegisterDTO dto) throws AppException {
/* 229 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 230 */     SysCal syscal = new SysCal();
/* 231 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 232 */     eventDto.setAaz002(dto.getAaz002());
/* 233 */     eventDto.setAaz309("HG00");
/* 234 */     Long aaz308 = null;
/*     */     try {
/* 236 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 237 */     } catch (Exception e) {
/* 238 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*     */     
/* 241 */     String hql = "from ICN10 where aac001 = ?  ";
/* 242 */     Query query = this.session.createQuery(hql);
/* 243 */     query.setLong(0, dto.getAac001().longValue());
/* 244 */     List<ICN10> ICN10List = query.list();
/* 245 */     if (ICN10List.size() > 0) {
/* 246 */       throw new AppException("璇ヤ汉鍛樺凡缁忕櫥璁拌繃楂樻。娆′笉鍏佽鍐嶆鐧昏");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 252 */     boolean xndc = false;
/* 253 */     JSONArray jsonArray = JSONArray.fromObject(dto.getInsureItemsJson());
/* 254 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 255 */       JSONObject obj = jsonArray.getJSONObject(i);
/* 256 */       if (obj.getLong("aaz289") == 1209L) {
/* 257 */         xndc = true;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 262 */     if (xndc) {
/* 263 */       hql = "from Ac43 where aac001 = ? and aae140 in ('12','17') and aae017 = '1' ";
/* 264 */       query = this.session.createQuery(hql);
/* 265 */       query.setLong(0, dto.getAac001().longValue());
/* 266 */       List<Ac43> ac43List = query.list();
/* 267 */       if (ac43List.size() > 0) {
/*     */         
/* 269 */         String sql = "select sum(eac003) eac003 from Ac43 where aac001 = ? and aae140 in ('12','17') and aae017 = '0' ";
/* 270 */         SQLQuery sQLQuery = this.session.createSQLQuery(sql).addScalar("eac003", (Type)Hibernate.LONG);
/* 271 */         sQLQuery.setLong(0, dto.getAac001().longValue());
/* 272 */         Long eac003 = (Long)sQLQuery.uniqueResult();
/* 273 */         if (eac003 != null && eac003.longValue() > 0L) {
/* 274 */           throw new AppException("鍙備繚铏氭嫙妗ｆ浜哄憳瀛樺湪鍩庝埂灞呬繚缂磋垂璁板綍锛岃鍏堝仛閫€璐瑰鐞嗗苟涓旀牳閿€缂磋垂璁板綍锛?);
/*     */         }
/* 276 */         dto.setTotalMoney(Double.valueOf(0.0D));
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 281 */     hql = "from Ac01 where aac001 = ?";
/* 282 */     query = this.session.createQuery(hql);
/* 283 */     query.setLong(0, dto.getAac001().longValue());
/* 284 */     Ac01 ac01 = (Ac01)query.uniqueResult();
/* 285 */     ac01.setAab301(dto.getAab301());
/* 286 */     ac01.setEab009(dto.getEab009());
/* 287 */     ac01.setEab030(dto.getEab030());
/* 288 */     ac01.setEac068(dto.getEac068());
/* 289 */     if (dto.getEac101() != null && !"".equals(dto.getEac101())) {
/* 290 */       ac01.setEac101(dto.getEac101());
/*     */     } else {
/* 292 */       ac01.setEac101("0");
/*     */     } 
/* 294 */     if (dto.getAae006() != null && !"".equals(dto.getAae006())) {
/* 295 */       ac01.setAae006(dto.getAae006());
/*     */     } else {
/* 297 */       ac01.setAae006("--");
/*     */     } 
/* 299 */     ac01.setAac009(dto.getAac013());
/* 300 */     this.session.update(ac01);
/*     */ 
/*     */     
/* 303 */     String type = getPersonType(ac01.getAae135());
/*     */     
/* 305 */     List<InsureItemDto> items = updateInsureStatus(dto, aaz308, type, ac01);
/*     */     
/* 307 */     deleteHistroyAc43(dto, aaz308);
/* 308 */     generateCurrentYearAc43(dto, aaz308, items, type);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 315 */     Ae28 ae28 = new Ae28();
/* 316 */     ae28.setAaz028(Long.valueOf(HBUtil.getSequence("SQ_AAZ028")));
/* 317 */     ae28.setAaa027("330400");
/* 318 */     ae28.setAae140("12");
/* 319 */     ae28.setAaz010(ac01.getAac001());
/* 320 */     ae28.setAaa028("2");
/* 321 */     ae28.setAae020(Double.valueOf(0.0D));
/* 322 */     if (xndc) {
/* 323 */       ae28.setAae022(Double.valueOf(0.0D));
/*     */     } else {
/* 325 */       ae28.setAae022(dto.getTotalMoney());
/*     */     } 
/*     */     
/* 328 */     ae28.setAae024(Double.valueOf(0.0D));
/* 329 */     ae28.setAae026(Double.valueOf(0.0D));
/* 330 */     ae28.setAae028(Double.valueOf(0.0D));
/* 331 */     ae28.setAae279(Double.valueOf(0.0D));
/* 332 */     ae28.setAae021(Double.valueOf(0.0D));
/* 333 */     ae28.setAae023(Double.valueOf(0.0D));
/* 334 */     ae28.setAae025(Double.valueOf(0.0D));
/* 335 */     ae28.setAae027(Double.valueOf(0.0D));
/* 336 */     ae28.setAae029(Double.valueOf(0.0D));
/* 337 */     ae28.setAae278(Double.valueOf(0.0D));
/* 338 */     ae28.setCreateTime(new Date());
/* 339 */     ae28.setModifyTime(new Date());
/* 340 */     this.session.save(ae28);
/*     */     
/* 342 */     Ae29 ae29 = new Ae29();
/* 343 */     ae29.setAaz029(Long.valueOf(HBUtil.getSequence("SQ_AAZ029")));
/* 344 */     ae29.setAaa027("330400");
/* 345 */     ae29.setAae140("12");
/* 346 */     ae29.setAaz010(ac01.getAac001());
/* 347 */     ae29.setAaa028("2");
/* 348 */     ae29.setAae207(syscal.getOpym());
/* 349 */     ae29.setAaa117("20");
/*     */ 
/*     */     
/* 352 */     if (xndc) {
/* 353 */       ae29.setAae022(Double.valueOf(0.0D));
/*     */     } else {
/* 355 */       ae29.setAae022(dto.getTotalMoney());
/*     */     } 
/*     */     
/* 358 */     ae29.setCreateTime(new Date());
/* 359 */     ae29.setModifyTime(new Date());
/* 360 */     ae29.setAaz223(null);
/* 361 */     this.session.save(ae29);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 366 */     ReportPrintDto printDto = new ReportPrintDto();
/* 367 */     String aaz289name = "";
/* 368 */     String payyear = "";
/* 369 */     if (xndc) {
/* 370 */       printDto.setXndc("1");
/* 371 */       aaz289name = "鍩庝埂灞呬繚缂磋垂铏氭嫙楂樻。娆?;
/* 372 */       payyear = "0";
/*     */     } else {
/* 374 */       printDto.setXndc("0");
/* 375 */       aaz289name = "鍩庝埂灞呬繚缂磋垂楂樻。娆?;
/* 376 */       payyear = "6000";
/*     */     } 
/* 378 */     String aac004 = ac01.getAac004();
/* 379 */     if ("1".equals(aac004)) {
/* 380 */       aac004 = "鐢?;
/*     */     } else {
/* 382 */       aac004 = "濂?;
/*     */     } 
/*     */ 
/*     */     
/* 386 */     printDto.setWaterMarkName(ac01.getAac003());
/* 387 */     printDto.setReportName("report6");
/* 388 */     printDto.setAac147(ac01.getAae135());
/* 389 */     printDto.setReport_no(generateReportNo(ac01.getAab301(), type, ac01.getAae135(), ac01.getAac001()));
/* 390 */     printDto.setAac003(ac01.getAac003());
/* 391 */     printDto.setAac004(aac004);
/* 392 */     printDto.setAae006(ac01.getAae006());
/* 393 */     printDto.setAaf013(getCodeValue("EAB009", ac01.getEab009()));
/* 394 */     printDto.setAaf030(getCodeValue("EAB030", ac01.getEab030()));
/* 395 */     printDto.setAac067(ac01.getEac101());
/* 396 */     printDto.setBab110(getBab110(ac01.getAae135()));
/* 397 */     printDto.setBac032(getCodeValue("AAB301", ac01.getAab301()));
/* 398 */     printDto.setAaz289(aaz289name);
/* 399 */     printDto.setPayyear(payyear);
/* 400 */     printDto.setYearnum("0");
/* 401 */     printDto.setPaylow(payyear);
/* 402 */     printDto.setPayup(getUpCode(payyear));
/*     */ 
/*     */ 
/*     */     
/* 406 */     ICN20 icn20 = new ICN20();
/* 407 */     icn20.setIcn200(Long.valueOf(HBUtil.getSequence("SQ_ICN200")));
/* 408 */     icn20.setAac001(ac01.getAac001());
/* 409 */     icn20.setIcn210("report6");
/* 410 */     icn20.setIcn211(JSONObject.fromObject(printDto).toString());
/* 411 */     icn20.setAae036(new Date());
/* 412 */     icn20.setAaa121("HG00");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 419 */     this.session.save(icn20);
/*     */ 
/*     */     
/* 422 */     return printDto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String generateReportNo(String aab301, String type, String aae135, Long aac001) throws AppException {
/* 429 */     Long bc15Aac001 = getAac001ByBc15(aae135);
/*     */     
/* 431 */     if (bc15Aac001 != null) {
/* 432 */       aac001 = bc15Aac001;
/*     */     }
/* 434 */     return String.valueOf(aab301) + type + "VI" + aac001.toString();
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
/*     */   private List<InsureItemDto> updateInsureStatus(InsuredRegisterDTO dto, Long aaz308, String type, Ac01 ac01) throws AppException {
/* 448 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 449 */     SysCal syscal = new SysCal();
/*     */     
/* 451 */     String hql = "";
/* 452 */     Query query = null;
/* 453 */     List<InsureItemDto> items = new ArrayList<InsureItemDto>();
/* 454 */     InsureItemDto item = null;
/* 455 */     JSONArray jsonArray = JSONArray.fromObject(dto.getInsureItemsJson());
/* 456 */     for (int i = 0; i < jsonArray.size(); i++) {
/*     */ 
/*     */       
/* 459 */       ICN10 icn10 = new ICN10();
/* 460 */       icn10.setBaz218(Long.valueOf(HBUtil.getSequence("SQ_BAZ218")));
/* 461 */       icn10.setAac001(ac01.getAac001());
/* 462 */       icn10.setAac147(ac01.getAae135());
/* 463 */       icn10.setAac003(ac01.getAac003());
/* 464 */       icn10.setEac050(dto.getTotalMoney());
/* 465 */       icn10.setBac150(type);
/* 466 */       icn10.setAae011(name);
/* 467 */       icn10.setAae036(HBUtil.getSysdate());
/* 468 */       icn10.setAae002(syscal.getOpym());
/* 469 */       icn10.setDcbj("1");
/*     */ 
/*     */       
/* 472 */       JSONObject obj = jsonArray.getJSONObject(i);
/* 473 */       hql = "from Ac02 where aac001 = ? and aae140 = ?";
/* 474 */       query = this.session.createQuery(hql);
/* 475 */       query.setLong(0, dto.getAac001().longValue());
/* 476 */       query.setString(1, obj.getString("aae140"));
/* 477 */       Ac02 ac02 = (Ac02)query.uniqueResult();
/* 478 */       if (ac02 != null) {
/*     */         
/* 480 */         icn10.setAaz159old(ac02.getAaz159());
/*     */         
/* 482 */         hql = "from Ac20 where aac001 = ? and aae140 = ? and aaz159 = ? ";
/* 483 */         query = this.session.createQuery(hql);
/* 484 */         query.setLong(0, dto.getAac001().longValue());
/* 485 */         query.setString(1, obj.getString("aae140"));
/* 486 */         query.setLong(2, ac02.getAaz159().longValue());
/* 487 */         Ac20 ac201 = (Ac20)query.uniqueResult();
/*     */ 
/*     */         
/* 490 */         icn10.setAaz289old(ac201.getAaz289());
/*     */         
/* 492 */         icn10.setBlbj("1");
/* 493 */         icn10.setAae036s(new Date());
/*     */         
/* 495 */         this.session.delete(ac201);
/* 496 */         this.session.delete(ac02);
/* 497 */         this.session.flush();
/*     */       } 
/* 499 */       ac02 = new Ac02();
/* 500 */       ac02.setAaz159(Long.valueOf(HBUtil.getSequence("SQ_AAZ159")));
/* 501 */       ac02.setAaz308(aaz308);
/* 502 */       ac02.setEaz132("1");
/* 503 */       ac02.setAaa027("330400");
/* 504 */       ac02.setAac001(dto.getAac001());
/* 505 */       ac02.setAae140(obj.getString("aae140"));
/* 506 */       ac02.setAae030(Long.valueOf(dto.getAae035().longValue()));
/* 507 */       ac02.setAic001(Long.valueOf(0L));
/* 508 */       ac02.setAac033(Long.valueOf(Long.valueOf(dto.getAae035().longValue()).longValue() * 100L + 1L));
/* 509 */       ac02.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/* 510 */       ac02.setEac070("0");
/* 511 */       ac02.setAac008("1");
/* 512 */       ac02.setAab050(Long.valueOf(dto.getAae035().longValue()));
/* 513 */       ac02.setEac115(null);
/* 514 */       ac02.setAae011(name);
/* 515 */       ac02.setAae036(HBUtil.getSysdate());
/* 516 */       ac02.setEac086("1");
/* 517 */       ac02.setAae002(syscal.getOpym());
/* 518 */       this.session.save(ac02);
/*     */ 
/*     */       
/* 521 */       icn10.setAaz159new(ac02.getAaz159());
/*     */ 
/*     */       
/* 524 */       Ac20 ac20 = new Ac20();
/* 525 */       ac20.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 526 */       ac20.setAaz159(ac02.getAaz159());
/* 527 */       ac20.setAaz308(aaz308);
/* 528 */       ac20.setEaz132("1");
/* 529 */       ac20.setAaa027("330400");
/* 530 */       ac20.setAaz001(dto.getAaz001num());
/* 531 */       ac20.setAac001(dto.getAac001());
/* 532 */       ac20.setAae140(obj.getString("aae140"));
/* 533 */       ac20.setEac066(dto.getEac066());
/* 534 */       ac20.setAac013(dto.getAac013());
/* 535 */       ac20.setAaz289(Long.valueOf(obj.getString("aaz289")));
/* 536 */       ac20.setAab033("1");
/* 537 */       ac20.setAae030(Long.valueOf(dto.getAae035().longValue()));
/* 538 */       ac20.setAic020(Double.valueOf(obj.getDouble("aic020")));
/* 539 */       ac20.setAae300(null);
/*     */ 
/*     */       
/* 542 */       if (type.equals("C") || type.equals("G")) {
/* 543 */         ac20.setAac031("1");
/*     */       } else {
/* 545 */         ac20.setAac031("2");
/*     */       } 
/*     */       
/* 548 */       ac20.setAae011(name);
/* 549 */       ac20.setAae036(HBUtil.getSysdate());
/* 550 */       ac20.setEzd001("00");
/* 551 */       ac20.setAae002(syscal.getOpym());
/* 552 */       this.session.save(ac20);
/*     */ 
/*     */       
/* 555 */       icn10.setAaz289new(ac20.getAaz289());
/*     */       
/* 557 */       if (ac20.getAae140().equals("12")) {
/* 558 */         this.session.save(icn10);
/*     */       }
/*     */       
/* 561 */       item = new InsureItemDto();
/*     */       
/* 563 */       item.setAaz157(ac20.getAaz157());
/* 564 */       item.setAaz159(ac20.getAaz159());
/* 565 */       item.setAic020(Double.valueOf(obj.getDouble("aic020")));
/* 566 */       item.setAaz289(ac20.getAaz289());
/* 567 */       item.setAae140(ac20.getAae140());
/*     */       
/* 569 */       items.add(item);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 574 */     return items;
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
/*     */   private void deleteHistroyAc43(InsuredRegisterDTO dto, Long aaz308) throws AppException {
/* 590 */     String hql = "from Ac43 where aac001 = :aac001 and aae140 in ('12','17') and aae017 = '0' ";
/* 591 */     Query query = this.session.createQuery(hql);
/* 592 */     query.setLong("aac001", dto.getAac001().longValue());
/* 593 */     List<Ac43> ac43s = query.list();
/* 594 */     if (ac43s.size() > 0) {
/* 595 */       for (Ac43 ac43 : ac43s) {
/* 596 */         ac43.setAae017("1");
/* 597 */         ac43.setAaa121(dto.getAaa121());
/* 598 */         ac43.setAaz308(aaz308);
/* 599 */         this.session.update(ac43);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void generateCurrentYearAc43(InsuredRegisterDTO dto, Long aaz308, List<InsureItemDto> items, String type) throws AppException {
/* 617 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/* 620 */     for (InsureItemDto item : items) {
/* 621 */       Ac43 ac43 = new Ac43();
/* 622 */       ac43.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223")));
/* 623 */       ac43.setEaz058(Long.valueOf(0L));
/* 624 */       ac43.setEaz035(Long.valueOf(0L));
/* 625 */       ac43.setAaa027("330400");
/* 626 */       ac43.setAae002(syscal.getOpym());
/* 627 */       ac43.setAae003(syscal.getOpym());
/* 628 */       ac43.setAaa115("1");
/* 629 */       ac43.setAab033("1");
/* 630 */       ac43.setAac001(dto.getAac001());
/* 631 */       ac43.setAaz001(dto.getAaz001num());
/* 632 */       ac43.setAae140(item.getAae140());
/* 633 */       ac43.setEac002("0");
/* 634 */       ac43.setEac003(Long.valueOf(12L));
/* 635 */       ac43.setAic020(Double.valueOf(item.getAic020().doubleValue()));
/*     */ 
/*     */       
/* 638 */       ac43.setAae020(Double.valueOf(0.0D));
/* 639 */       ac43.setAae021(Double.valueOf(0.0D));
/*     */       
/* 641 */       ac43.setAae022(Double.valueOf(0.0D));
/* 642 */       ac43.setAae023(Double.valueOf(0.0D));
/*     */       
/* 644 */       ac43.setAae024(Double.valueOf(0.0D));
/* 645 */       ac43.setAae025(Double.valueOf(0.0D));
/*     */ 
/*     */       
/* 648 */       ac43.setAae026(Double.valueOf(0.0D));
/* 649 */       ac43.setAae027(Double.valueOf(0.0D));
/* 650 */       ac43.setAae028(Double.valueOf(0.0D));
/* 651 */       ac43.setAae029(Double.valueOf(0.0D));
/*     */       
/* 653 */       ac43.setAae058(Double.valueOf(0.0D));
/*     */       
/* 655 */       ac43.setEac066(dto.getEac066());
/* 656 */       ac43.setAac013(dto.getAac013());
/* 657 */       ac43.setAaz157(item.getAaz157());
/* 658 */       ac43.setAaz159(item.getAaz159());
/* 659 */       ac43.setAaz289(item.getAaz289());
/* 660 */       ac43.setAae017("0");
/* 661 */       ac43.setEzd001("00");
/* 662 */       ac43.setAaz308(aaz308);
/*     */ 
/*     */       
/* 665 */       ac43.setAae300(null);
/* 666 */       ac43.setAaa121(dto.getAaa121());
/* 667 */       ac43.setEaz137(null);
/*     */ 
/*     */       
/* 670 */       if (ac43.getAaz289().longValue() == 1209L || ac43.getAaz289().longValue() == 1709L) {
/*     */         
/* 672 */         ac43.setAae078("1");
/* 673 */         ac43.setAae079(new Date());
/* 674 */         this.session.save(ac43); continue;
/*     */       } 
/* 676 */       if ("C".equals(type) || "G".equals(type)) {
/*     */         
/* 678 */         Aa05 aa05 = getAa05ByAaz289(ac43.getAaz289());
/*     */ 
/*     */         
/* 681 */         if (aa05.getEaa010().doubleValue() > 0.0D) {
/* 682 */           ac43.setAae020(aa05.getEaa010());
/* 683 */           ac43.setAae021(aa05.getEaa010());
/*     */         } else {
/* 685 */           ac43.setAae020(Double.valueOf(aa05.getAaa042().doubleValue() * ac43.getAic020().doubleValue()));
/* 686 */           ac43.setAae021(Double.valueOf(aa05.getAaa043().doubleValue() * ac43.getAic020().doubleValue()));
/*     */         } 
/*     */         
/* 689 */         if (aa05.getEaa007().doubleValue() > 0.0D) {
/* 690 */           ac43.setAae022(aa05.getEaa007());
/* 691 */           ac43.setAae023(aa05.getEaa007());
/*     */         } else {
/* 693 */           ac43.setAae022(Double.valueOf(aa05.getAaa041().doubleValue() * ac43.getAic020().doubleValue()));
/* 694 */           ac43.setAae023(Double.valueOf(aa05.getAaa045().doubleValue() * ac43.getAic020().doubleValue()));
/*     */         } 
/*     */         
/* 697 */         if (aa05.getEaa013().doubleValue() > 0.0D) {
/* 698 */           ac43.setAae024(aa05.getEaa013());
/* 699 */           ac43.setAae025(aa05.getEaa044());
/*     */         } else {
/* 701 */           ac43.setAae024(Double.valueOf(aa05.getAaa046().doubleValue() * ac43.getAic020().doubleValue()));
/* 702 */           ac43.setAae025(Double.valueOf(aa05.getAaa046().doubleValue() * ac43.getAic020().doubleValue()));
/*     */         } 
/*     */         
/* 705 */         ac43.setAae058(Double.valueOf(ac43.getAae020().doubleValue() + ac43.getAae022().doubleValue() + ac43.getAae024().doubleValue()));
/*     */         
/* 707 */         ac43.setAae078("0");
/* 708 */         this.session.save(ac43);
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
/*     */ 
/*     */   
/*     */   public ReportPrintDto getReportData(Long aac001) throws AppException {
/* 724 */     ReportPrintDto dto = new ReportPrintDto();
/* 725 */     String hql = "from Ac01 where aac001 = ?";
/* 726 */     Query query = this.session.createQuery(hql);
/* 727 */     query.setLong(0, aac001.longValue());
/* 728 */     Ac01 ac01 = (Ac01)query.uniqueResult();
/* 729 */     String aac004 = ac01.getAac004();
/* 730 */     if ("1".equals(aac004)) {
/* 731 */       aac004 = "鐢?;
/*     */     } else {
/* 733 */       aac004 = "濂?;
/*     */     } 
/*     */ 
/*     */     
/* 737 */     dto.setWaterMarkName(ac01.getAac003());
/* 738 */     dto.setReportName("report6");
/* 739 */     dto.setAac147(ac01.getAae135());
/* 740 */     dto.setReport_no("330400202012170001");
/* 741 */     dto.setAac003(ac01.getAac003());
/* 742 */     dto.setAac004(aac004);
/* 743 */     dto.setAae006(ac01.getAae006());
/* 744 */     dto.setAaf013(getCodeValue("EAB009", ac01.getEab009()));
/* 745 */     dto.setAaf030(getCodeValue("EAB030", ac01.getEab030()));
/* 746 */     dto.setAac067(ac01.getEac101());
/* 747 */     dto.setBab110(getBab110(ac01.getAae135()));
/* 748 */     dto.setBac032(getCodeValue("AAB301", ac01.getAab301()));
/* 749 */     dto.setAaz289("C");
/* 750 */     dto.setPayyear("7200");
/* 751 */     dto.setYearnum("0");
/* 752 */     dto.setPaylow("200000");
/* 753 */     dto.setPayup("璐版嬀涓?);
/*     */ 
/*     */     
/* 756 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   private String getCodeValue(String aaa100, String aaa102) throws AppException {
/* 761 */     String sql = " select aaa103 from aa10 where aaa100 = :aaa100 and aaa102 = :aaa102 ";
/* 762 */     SQLQuery sQLQuery = this.session.createSQLQuery(sql).addScalar("aaa103", (Type)Hibernate.STRING);
/* 763 */     sQLQuery.setString("aaa100", aaa100);
/* 764 */     sQLQuery.setString("aaa102", aaa102);
/* 765 */     Object obj = sQLQuery.uniqueResult();
/* 766 */     if (obj != null) {
/* 767 */       return obj.toString();
/*     */     }
/* 769 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   private String getBab110(String aac147) throws AppException {
/* 774 */     String sql = " select bab110  from bc15 where aac147 = :aac147  ";
/* 775 */     SQLQuery sQLQuery = this.session.createSQLQuery(sql).addScalar("bab110", (Type)Hibernate.LONG);
/* 776 */     sQLQuery.setString("aac147", aac147);
/* 777 */     Long bab110 = (Long)sQLQuery.uniqueResult();
/* 778 */     if (bab110.longValue() < 20200101L) {
/* 779 */       return "2019骞村簳鍓?;
/*     */     }
/* 781 */     return String.valueOf(bab110.toString().substring(0, 4)) + "骞? + bab110.toString().substring(4, 6) + "鏈? + bab110.toString().substring(6, 8) + "鏃?;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private Long getAac001ByBc15(String aac147) throws AppException {
/* 787 */     String sql = " select aac001  from bc15 where aac147 = :aac147  ";
/* 788 */     SQLQuery sQLQuery = this.session.createSQLQuery(sql).addScalar("aac001", (Type)Hibernate.LONG);
/* 789 */     sQLQuery.setString("aac147", aac147);
/* 790 */     Long aac001 = (Long)sQLQuery.uniqueResult();
/* 791 */     return aac001;
/*     */   }
/*     */   
/*     */   private String getUpCode(String money) throws AppException {
/* 795 */     String sql = " select TO_UPPER_NUM(?,2,1) dx from dual ";
/* 796 */     SQLQuery sQLQuery = this.session.createSQLQuery(sql).addScalar("dx", (Type)Hibernate.STRING);
/* 797 */     sQLQuery.setDouble(0, Double.parseDouble(money));
/* 798 */     Object obj = sQLQuery.uniqueResult();
/* 799 */     if (obj != null) {
/* 800 */       return obj.toString();
/*     */     }
/* 802 */     return "";
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landlessmgmt\bs\InsuredRegisterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
