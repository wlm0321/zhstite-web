/*     */ package WEB.com.insigma.siis.local.module.organizationmgmt.insurereg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveRegisterCardEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveregEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoUpdataBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsLandBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsLandDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab31;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae51;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.bs.InsureRulesDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.organizationmgmt.insurereg.JXYRBDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InsureRegVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Long produceAaz001() throws AppException {
/*  59 */     Long aaz001 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ001")));
/*  60 */     return aaz001;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String produceAab001() throws AppException {
/*  70 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  71 */     return bs.produceAab001();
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
/*     */   public String getAaa149value(String aaa100, String aaa102) throws AppException {
/*  92 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  93 */     return bs.getAaa149value(aaa100, aaa102);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String createAab001() throws AppException {
/* 102 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 103 */     return bs.createAab001();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String createAab002() throws AppException {
/* 111 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 112 */     return bs.createAab002();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getElb002(String elb001, String day) throws AppException {
/* 121 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 122 */     return bs.getelb002(elb001, day);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkAab001IsExistOrNot(String aab001) throws AppException {
/* 131 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 132 */     String s = bs.checkAab001(aab001);
/* 133 */     if (s != null) {
/* 134 */       return s;
/*     */     }
/* 136 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String chkproAab001(String aab001) throws AppException {
/* 145 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 146 */     String s = bs.checkProAab001(aab001);
/* 147 */     if (s != null) {
/* 148 */       return s;
/*     */     }
/* 150 */     return null;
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
/*     */   public List<InsureRulesDTO> getEa33Info(String eab014, String aab019, String eab031, String aab022) throws AppException {
/* 162 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 163 */     return bs.getEa33Info(eab014, aab019, eab031, aab022);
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
/*     */   public boolean checkTaxid(String aab030) throws AppException {
/* 186 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 187 */     return bs.checkTaxid(aab030);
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
/*     */   public String checkIdCard(String idCard) throws AppException {
/* 225 */     IdCardManageBS bs = new IdCardManageBS();
/* 226 */     return bs.checkIdCard(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAaa149ByAab022(String aab022) throws AppException {
/* 237 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 238 */     return bs.getAaa149ByAab022(aab022);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAab030ByAab001(String aab001) throws AppException {
/* 249 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 250 */     String aab030 = bs.getOrgInfo(aab001).getAab030();
/* 251 */     return aab030;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UnitsLandDTO getUnitsLandInfo(String aab030) throws AppException {
/* 262 */     UnitsLandBS bs = new UnitsLandBS();
/*     */     
/* 264 */     UnitsLandDTO dto = new UnitsLandDTO();
/* 265 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 267 */     StringBuffer sql = new StringBuffer();
/* 268 */     if (aab030.length() == 18) {
/* 269 */       sql.append("select nsrsbh aab002,zzjgdm aab003,dwmc aab004,dwdz aae006,lxdh aae005,dsbm aab030,jjxz aab020,lsgx aab021,zgbm aab023,frsfz aae046,frxm aae045,nsrzt  eab026,dwmc aae009,khyh aae008,yhzh aae010,hy hy from taxdb21 where NSRSBH='" + aab030 + "' and jsrq=(select max(jsrq) from taxdb21 where NSRSBH='" + aab030 + "')");
/*     */     } else {
/* 271 */       sql.append("select nsrsbh aab002,zzjgdm aab003,dwmc aab004,dwdz aae006,lxdh aae005,dsbm aab030,jjxz aab020,lsgx aab021,zgbm aab023,frsfz aae046,frxm aae045,nsrzt  eab026,dwmc aae009,khyh aae008,yhzh aae010,hy hy from taxdb21 where dsbm='" + aab030 + "' and jsrq=(select max(jsrq) from taxdb21 where dsbm='" + aab030 + "')");
/*     */     } 
/* 273 */     CommonQueryBS query = new CommonQueryBS();
/* 274 */     query.setConnection(sess.connection());
/* 275 */     CommonQueryBS query1 = new CommonQueryBS();
/* 276 */     query1.setConnection(sess.connection());
/* 277 */     query.setQuerySQL(sql.toString());
/* 278 */     Vector<?> vector = query.query();
/* 279 */     Iterator<?> iterator = vector.iterator();
/* 280 */     if (iterator.hasNext()) {
/* 281 */       while (iterator.hasNext()) {
/* 282 */         HashMap tmp = (HashMap)iterator.next();
/* 283 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 284 */         if (dto.getEab026().equalsIgnoreCase("4"))
/* 285 */           throw new AppException("璇ョ◣鍙峰湪鍦扮◣閮ㄩ棬宸叉敞閿€锛?); 
/* 286 */         if (dto.getEab026().equalsIgnoreCase("5")) {
/* 287 */           throw new AppException("璇ョ◣鍙峰湪鍦扮◣閮ㄩ棬涓洪潪姝ｅ父鎴凤紒");
/*     */         }
/*     */       } 
/* 290 */       String sql1 = "select * from aa10 where aaa100='AAB022_XL' and aaa103='" + dto.getHy() + "'";
/* 291 */       query1.setQuerySQL(sql1);
/* 292 */       Vector<?> vector1 = query1.query();
/* 293 */       Iterator<?> it = vector1.iterator();
/* 294 */       if (it.hasNext()) {
/* 295 */         while (it.hasNext()) {
/* 296 */           HashMap tmp = (HashMap)it.next();
/* 297 */           CopyIgnoreProperty.copyHashMap(tmp, dto);
/*     */         } 
/* 299 */         dto.setHy(dto.getAaa105().substring(0, 1));
/*     */       } 
/*     */       
/* 302 */       return (new UnitsLandBS()).getBankInfo(dto);
/*     */     } 
/*     */ 
/*     */     
/* 306 */     return (new UnitsLandBS()).getBankInfo(bs.getUnitsInfosnew(aab030));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public JXYRBDTO getJXYRBDTO(String aab030) throws AppException {
/* 312 */     JXYRBDTO dto = new JXYRBDTO();
/* 313 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 315 */     StringBuffer sql = new StringBuffer();
/* 316 */     sql.append("select aab004,aab021,aab030,aae047,bab029,bab028,bae005,aab301,bab105,bab027,aae006,aae007,aab013,aac147,aab015,bab104,(select substr(AAA105,0,1) eab025 from yrbzhb a where aaa102=a.aab022 and aaa100='AAB022') eab025, (select AAA105 from yrbzhb a where aaa102=a.aab022 and aaa100='AAB022') aab022,(select (select aaa105 from v_aa10 where aaa100='AAB022' and aaa102=t.AAA105)  from yrbzhb t where aaa102=a.aab022 and aaa100='AAB022') aaa149, bab011,bab044,bab020,aab008,bab021,bab022,bab024,bab025,bab026  from jxyrb a where bab010 = '" + 
/*     */         
/* 318 */         aab030 + "'");
/* 319 */     CommonQueryBS query = new CommonQueryBS();
/* 320 */     query.setConnection(sess.connection());
/* 321 */     query.setQuerySQL(sql.toString());
/* 322 */     Vector<?> vector = query.query();
/* 323 */     Iterator<?> iterator = vector.iterator();
/* 324 */     if (iterator.hasNext()) {
/* 325 */       while (iterator.hasNext()) {
/* 326 */         HashMap tmp = (HashMap)iterator.next();
/* 327 */         dto.setFlag("1");
/* 328 */         dto.setAab004((tmp.get("aab004") == null) ? "" : tmp.get("aab004").toString());
/* 329 */         dto.setAab021((tmp.get("aab021") == null) ? "" : tmp.get("aab021").toString());
/* 330 */         dto.setAab030((tmp.get("aab030") == null) ? "" : tmp.get("aab030").toString());
/* 331 */         dto.setAae047((tmp.get("aae047") == null) ? "" : tmp.get("aae047").toString());
/* 332 */         dto.setAae006((tmp.get("aae006") == null) ? "" : tmp.get("aae006").toString());
/* 333 */         dto.setBab029((tmp.get("bab029") == null) ? "" : tmp.get("bab029").toString());
/* 334 */         dto.setBab028((tmp.get("bab028") == null) ? "" : tmp.get("bab028").toString());
/* 335 */         dto.setBae005((tmp.get("bae005") == null) ? "" : tmp.get("bae005").toString());
/* 336 */         dto.setAab301((tmp.get("aab301") == null) ? "" : tmp.get("aab301").toString());
/* 337 */         dto.setBab105((tmp.get("bab105") == null) ? "" : tmp.get("bab105").toString());
/* 338 */         dto.setBab027((tmp.get("bab027") == null) ? "" : tmp.get("bab027").toString());
/* 339 */         dto.setAae007((tmp.get("aae007") == null) ? "" : tmp.get("aae007").toString());
/* 340 */         dto.setAab013((tmp.get("aab013") == null) ? "" : tmp.get("aab013").toString());
/* 341 */         dto.setAac147((tmp.get("aac147") == null) ? "" : tmp.get("aac147").toString());
/* 342 */         dto.setAab015((tmp.get("aab015") == null) ? "" : tmp.get("aab015").toString());
/* 343 */         dto.setBab104((tmp.get("bab104") == null) ? "" : tmp.get("bab104").toString());
/* 344 */         dto.setAab022((tmp.get("aab022") == null) ? "" : tmp.get("aab022").toString());
/* 345 */         dto.setBab011((tmp.get("bab011") == null) ? "" : tmp.get("bab011").toString());
/* 346 */         dto.setBab044((tmp.get("bab044") == null) ? "" : tmp.get("bab044").toString());
/* 347 */         dto.setBab020((tmp.get("bab020") == null) ? "" : tmp.get("bab020").toString());
/* 348 */         dto.setAab008((tmp.get("aab008") == null) ? "" : tmp.get("aab008").toString());
/* 349 */         dto.setBab021((tmp.get("bab021") == null) ? "" : tmp.get("bab021").toString());
/* 350 */         dto.setBab022((tmp.get("bab022") == null) ? "" : tmp.get("bab022").toString());
/* 351 */         dto.setBab024((tmp.get("bab024") == null) ? "" : tmp.get("bab024").toString());
/* 352 */         dto.setBab025((tmp.get("bab025") == null) ? "" : tmp.get("bab025").toString());
/* 353 */         dto.setBab026((tmp.get("bab026") == null) ? "" : tmp.get("bab026").toString());
/*     */         
/* 355 */         dto.setAaa149((tmp.get("aaa149") == null) ? "" : tmp.get("aaa149").toString());
/* 356 */         dto.setEab025((tmp.get("eab025") == null) ? "" : tmp.get("eab025").toString());
/*     */       } 
/*     */     } else {
/* 359 */       dto.setFlag("0");
/*     */     } 
/* 361 */     return dto;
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
/*     */   public SaveOrgInsDTO save(SaveOrgInsDTO soidto) throws Exception {
/* 374 */     if (soidto.getAaz001() == null || "".equalsIgnoreCase(soidto.getAaz001().toString())) {
/* 375 */       soidto.setAaz001(produceAaz001());
/* 376 */       System.out.println("AAZ001涓?" + soidto.getAaz001().toString() + ">鎿嶄綔鏃ュ織鏈敓鎴怉AZ001,灏嗗奖鍝嶅叏姘戝弬淇?");
/*     */     } 
/* 378 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 379 */     logDto.setAaa121("A10003");
/* 380 */     Long aaz002 = BusinessLogBS.initializeBusLog("A10003", "1");
/*     */     
/* 382 */     OrgArchiveregEventBS bs = new OrgArchiveregEventBS();
/*     */     
/* 384 */     soidto.setAaz002(aaz002);
/* 385 */     String aae005 = soidto.getAae005();
/* 386 */     String aae005_ = soidto.getAae005_();
/* 387 */     String eac153_ = soidto.getEac153_();
/* 388 */     String eac153 = soidto.getEac153();
/* 389 */     String aab003 = soidto.getAab003();
/* 390 */     String aab003_ = soidto.getAab003_();
/* 391 */     System.out.println("aab003:=" + aab003);
/* 392 */     System.out.println("aab003_:=" + aab003_);
/* 393 */     if (!"".equalsIgnoreCase(aae005_) && !"".equalsIgnoreCase(aae005) && aae005_ != null && aae005 != null) {
/* 394 */       soidto.setAae005(String.valueOf(aae005_) + "-" + aae005);
/*     */     }
/* 396 */     else if (aae005 != null || !"".equalsIgnoreCase(aae005)) {
/* 397 */       soidto.setAae005(aae005);
/* 398 */     }  if (!"".equalsIgnoreCase(eac153_) && !"".equalsIgnoreCase(eac153) && eac153_ != null && eac153 != null) {
/* 399 */       soidto.setEac153(String.valueOf(eac153_) + "-" + eac153);
/*     */     }
/* 401 */     else if (eac153 != null || !"".equalsIgnoreCase(eac153)) {
/* 402 */       soidto.setEac153(eac153);
/* 403 */     }  if (!"".equalsIgnoreCase(aab003_) && !"".equalsIgnoreCase(aab003) && aab003_ != null && aab003 != null) {
/* 404 */       soidto.setAab003(String.valueOf(aab003_) + aab003);
/*     */     }
/* 406 */     else if (aab003 != null || !"".equalsIgnoreCase(aab003)) {
/* 407 */       soidto.setAab003(aab003);
/* 408 */     }  bs.save(soidto);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 413 */     AuditManager.addAudit(aaz002);
/* 414 */     PrintManager.addBillPrint("JX02011003", "", " aab001 " + soidto.getAab001(), true, 1);
/* 415 */     return soidto;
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 431 */     HBSession session = HBUtil.getHBSession();
/* 432 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 433 */     query.setLong("aaz002", aaz002.longValue());
/* 434 */     List<Aa50> listAa50 = query.list();
/* 435 */     List<Ab02> list_ab02 = new ArrayList<Ab02>();
/* 436 */     List<Ae51> list_ae51 = new ArrayList<Ae51>();
/* 437 */     Long time = Long.valueOf(0L);
/* 438 */     Long aaz001 = null;
/* 439 */     if (listAa50.size() <= 0) {
/* 440 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 442 */     for (int i = 0; i < listAa50.size(); i++) {
/* 443 */       Aa50 aa50 = listAa50.get(i);
/*     */ 
/*     */ 
/*     */       
/* 447 */       if ("AE17".equalsIgnoreCase(aa50.getAaz309())) {
/* 448 */         OrgArchiveregEventBS bs = new OrgArchiveregEventBS();
/*     */         try {
/* 450 */           aaz001 = bs.audit(aa50.getAaz308());
/* 451 */         } catch (Exception e) {
/* 452 */           throw new AppException("淇濆瓨浜嬩欢鍑洪敊", e);
/*     */         
/*     */         }
/*     */ 
/*     */       
/*     */       }
/* 458 */       else if ("AB31".equalsIgnoreCase(aa50.getAaz309())) {
/* 459 */         Ab31 ab31 = (Ab31)session.load(Ab31.class, aa50.getAaz308());
/* 460 */         Ab02 ab02 = new Ab02();
/* 461 */         CopyEventBeanExtends.copy(ab31, ab02);
/* 462 */         ab02.setAae030(ab02.getAab050());
/* 463 */         ab02.setAab051("1");
/* 464 */         ab02.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 465 */         ab02.setAae036(HBUtil.getSysdate());
/* 466 */         ab02.setAaz040(Long.valueOf(HBUtil.getSequence("SQ_AAZ040")));
/* 467 */         list_ab02.add(ab02);
/* 468 */         time = ab02.getAab050();
/*     */ 
/*     */ 
/*     */       
/*     */       }
/* 473 */       else if ("AE51".equalsIgnoreCase(aa50.getAaz309())) {
/*     */         
/*     */         try {
/* 476 */           Ae51 ae51 = (Ae51)session.load(Ae51.class, aa50.getAaz308());
/* 477 */           list_ae51.add(ae51);
/* 478 */         } catch (Exception e) {
/* 479 */           throw new AppException("鑾峰彇浜嬩欢鏄庣粏鍑洪敊", e);
/*     */         
/*     */         }
/*     */ 
/*     */       
/*     */       }
/* 485 */       else if ("AB59".equalsIgnoreCase(aa50.getAaz309())) {
/* 486 */         OrgArchiveRegisterCardEventBS bs = new OrgArchiveRegisterCardEventBS();
/*     */         try {
/* 488 */           bs.load(aa50.getAaz308());
/* 489 */         } catch (Exception e) {
/* 490 */           throw new AppException("鑾峰彇浜嬩欢鏄庣粏鍑洪敊", e);
/*     */         } 
/*     */         try {
/* 493 */           bs.audit();
/* 494 */         } catch (Exception e) {
/* 495 */           throw new AppException("淇濆瓨浜嬩欢鍑洪敊", e);
/*     */         } 
/*     */       } 
/*     */     } 
/* 499 */     (new OrgInfoUpdataBS()).UpdateBankInfo(list_ae51);
/* 500 */     (new ArchivesPublicBS()).unitInsuredRelationMaintain(list_ab02, time.longValue());
/*     */     try {
/* 502 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 503 */     } catch (Exception e) {
/* 504 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */     
/* 507 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 624 */     PrintManager.addBillPrint("JX01010006", "", "AAZ001 " + aaz001, true, 1);
/* 625 */     PrintManager.addBillPrint("JX01010005", "", "AAZ001 " + aaz001, true, 1);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\insurereg\InsureRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
