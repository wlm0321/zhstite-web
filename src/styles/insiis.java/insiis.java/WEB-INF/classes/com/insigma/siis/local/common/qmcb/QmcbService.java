/*     */ package WEB.com.insigma.siis.local.common.qmcb;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.QMCBLX.bs.QmcbInfoBackDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import java.util.List;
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
/*     */ public class QmcbService
/*     */   extends BSSupport
/*     */ {
/*     */   public void qmcb_send(Long opseno) throws AppException {
/*  34 */     HBSession sess = HBUtil.getHBSession();
/*  35 */     Connection connection = sess.connection();
/*  36 */     CallableStatement proc = null;
/*  37 */     String msg = "";
/*     */     try {
/*  39 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.qmcb(?,?,?) }");
/*  40 */       proc.setLong(1, opseno.longValue());
/*  41 */       proc.registerOutParameter(2, 12);
/*  42 */       proc.registerOutParameter(3, 12);
/*  43 */       proc.execute();
/*  44 */       Integer ret = Integer.valueOf(proc.getInt(2));
/*  45 */       msg = proc.getString(3);
/*  46 */       if (ret.intValue() < 0)
/*  47 */         throw new AppException(msg); 
/*  48 */       if (ret.intValue() < 0)
/*     */       {
/*     */         
/*  51 */         throw new AppException(msg);
/*     */       }
/*  53 */       if (proc != null) {
/*  54 */         proc.close();
/*     */       }
/*  56 */     } catch (Exception e) {
/*  57 */       throw new AppException(msg, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public QmcbInfoBackDTO qmcb_send1(Long opseno) throws AppException {
/*  64 */     HBSession sess = HBUtil.getHBSession();
/*  65 */     Connection connection = sess.connection();
/*  66 */     CallableStatement proc = null;
/*  67 */     QmcbInfoBackDTO dto = new QmcbInfoBackDTO();
/*     */     
/*     */     try {
/*  70 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.qmcb(?,?,?) }");
/*  71 */       proc.setLong(1, opseno.longValue());
/*  72 */       proc.registerOutParameter(2, 12);
/*  73 */       proc.registerOutParameter(3, 12);
/*  74 */       proc.execute();
/*  75 */       Integer ret = Integer.valueOf(proc.getInt(2));
/*  76 */       String msg = proc.getString(3);
/*  77 */       dto.setMsg(msg);
/*  78 */       dto.setRet((String)ret);
/*  79 */     } catch (SQLException e) {
/*     */       
/*  81 */       e.printStackTrace();
/*     */     } 
/*  83 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void qmcb_back(Long opseno) throws AppException {
/*  94 */     HBSession session = HBUtil.getHBSession();
/*  95 */     Connection connection = session.connection();
/*  96 */     CallableStatement proc = null;
/*  97 */     String msg = "";
/*     */     try {
/*  99 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.qmcb_back(?,?,?) }");
/* 100 */       proc.setLong(1, opseno.longValue());
/* 101 */       proc.registerOutParameter(2, 12);
/* 102 */       proc.registerOutParameter(3, 12);
/* 103 */       proc.execute();
/* 104 */       Integer ret = Integer.valueOf(proc.getInt(2));
/* 105 */       msg = proc.getString(3);
/* 106 */       if (ret.intValue() < 0)
/* 107 */         throw new AppException(msg); 
/* 108 */       if (ret.intValue() != 0)
/*     */       {
/*     */         
/* 111 */         throw new AppException(msg);
/*     */       }
/* 113 */       if (proc != null) {
/* 114 */         proc.close();
/*     */       }
/* 116 */     } catch (Exception e) {
/* 117 */       throw new AppException(msg, e);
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
/*     */   public void qmcb_6320(String aac001jz, String aac001yw, String aac001jzbu, String aac002, String aac003) throws AppException {
/* 130 */     HBSession session = HBUtil.getHBSession();
/* 131 */     Connection connection = session.connection();
/* 132 */     CallableStatement proc = null;
/* 133 */     String msg = "";
/*     */     try {
/* 135 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6320(?,?,?,?,?,?,?) }");
/* 136 */       proc.setString(1, aac001jz);
/* 137 */       proc.setString(2, aac001yw);
/* 138 */       proc.setString(3, aac001jzbu);
/* 139 */       proc.setString(4, aac002);
/* 140 */       proc.setString(5, aac003);
/* 141 */       proc.registerOutParameter(6, 12);
/* 142 */       proc.registerOutParameter(7, 12);
/* 143 */       proc.execute();
/* 144 */       Integer ret = Integer.valueOf(proc.getInt(6));
/* 145 */       msg = proc.getString(7);
/* 146 */       if (ret.intValue() >= 0)
/*     */       {
/* 148 */         if (ret.intValue() != 0)
/*     */         {
/*     */           
/* 151 */           throw new AppException(msg); } 
/*     */       }
/* 153 */       if (proc != null) {
/* 154 */         proc.close();
/*     */       }
/* 156 */     } catch (Exception e) {
/* 157 */       throw new AppException(msg, e);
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
/*     */   public String qmcb_6330(String aac001jz, String YWXTAAC001, String aae140, String aac002) throws AppException {
/* 169 */     HBSession session = HBUtil.getHBSession();
/* 170 */     Connection connection = session.connection();
/* 171 */     CallableStatement proc = null;
/* 172 */     String errmsg = "";
/*     */     try {
/* 174 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6330(?,?,?,?,?,?) }");
/* 175 */       proc.setString(1, aac001jz);
/* 176 */       proc.setString(2, YWXTAAC001);
/* 177 */       proc.setString(3, aae140);
/* 178 */       proc.setString(4, aac002);
/* 179 */       proc.registerOutParameter(5, 12);
/* 180 */       proc.registerOutParameter(6, 12);
/* 181 */       proc.execute();
/* 182 */       String errcode = proc.getString(5);
/* 183 */       errmsg = proc.getString(6);
/* 184 */       return errcode;
/* 185 */     } catch (Exception e) {
/* 186 */       throw new AppException(errmsg, e);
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
/*     */   public void qmcb_6331(String aac001jz, String aac001yw, String aae140, String aac002) throws AppException {
/* 199 */     HBSession session = HBUtil.getHBSession();
/* 200 */     Connection connection = session.connection();
/* 201 */     CallableStatement proc = null;
/* 202 */     String msg = "";
/*     */     try {
/* 204 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6331(?,?,?,?,?,?) }");
/* 205 */       proc.setString(1, aac001jz);
/* 206 */       proc.setString(2, aac001yw);
/* 207 */       proc.setString(3, aae140);
/* 208 */       proc.setString(4, aac002);
/* 209 */       proc.registerOutParameter(5, 12);
/* 210 */       proc.registerOutParameter(6, 12);
/* 211 */       proc.execute();
/* 212 */       Integer ret = Integer.valueOf(proc.getInt(5));
/* 213 */       msg = proc.getString(6);
/* 214 */       if (ret.intValue() < 0)
/* 215 */         throw new AppException(msg); 
/* 216 */       if (ret.intValue() != 0)
/*     */       {
/*     */         
/* 219 */         throw new AppException(msg);
/*     */       }
/* 221 */       if (proc != null) {
/* 222 */         proc.close();
/*     */       }
/* 224 */     } catch (Exception e) {
/* 225 */       throw new AppException(msg, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int qmcb_6331_code(String aac001jz, String aac001yw, String aae140, String aac002) throws AppException {
/* 232 */     HBSession session = HBUtil.getHBSession();
/* 233 */     Connection connection = session.connection();
/* 234 */     CallableStatement proc = null;
/* 235 */     String msg = "";
/* 236 */     Integer ret = Integer.valueOf(-1);
/*     */     try {
/* 238 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6331(?,?,?,?,?,?) }");
/* 239 */       proc.setString(1, aac001jz);
/* 240 */       proc.setString(2, aac001yw);
/* 241 */       proc.setString(3, aae140);
/* 242 */       proc.setString(4, aac002);
/* 243 */       proc.registerOutParameter(5, 12);
/* 244 */       proc.registerOutParameter(6, 12);
/* 245 */       proc.execute();
/* 246 */       ret = Integer.valueOf(proc.getInt(5));
/* 247 */       msg = proc.getString(6);
/*     */     }
/* 249 */     catch (Exception e) {
/* 250 */       throw new AppException(msg, e);
/*     */     } 
/* 252 */     return ret.intValue();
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
/*     */   public void qmcb_6131(Long aac001) throws AppException {
/* 264 */     HBSession session = HBUtil.getHBSession();
/* 265 */     Query query = session.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('10','11','12')").setLong("aac001", aac001.longValue());
/* 266 */     List<Ac60> list = query.list();
/* 267 */     if (list.size() <= 0) {
/*     */       return;
/*     */     }
/* 270 */     Connection connection = session.connection();
/* 271 */     CallableStatement proc = null;
/* 272 */     String msg = "";
/* 273 */     for (Ac60 i : list) {
/*     */       
/*     */       try {
/* 276 */         proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6131(?,?,?,?,?) }");
/* 277 */         proc.setLong(1, aac001.longValue());
/* 278 */         proc.setString(2, i.getId().getEae003());
/* 279 */         proc.setString(3, "0");
/* 280 */         proc.registerOutParameter(4, 12);
/* 281 */         proc.registerOutParameter(5, 12);
/* 282 */         proc.execute();
/* 283 */         Integer ret = Integer.valueOf(proc.getInt(4));
/* 284 */         msg = proc.getString(5);
/* 285 */         if (ret.intValue() < 0)
/* 286 */           throw new AppException(msg); 
/* 287 */         if (ret.intValue() < 0)
/*     */         {
/*     */           
/* 290 */           throw new AppException(msg);
/*     */         }
/* 292 */         if (proc != null) {
/* 293 */           proc.close();
/*     */         }
/* 295 */       } catch (Exception e) {
/* 296 */         throw new AppException(msg, e);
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
/*     */   public void qmcb_6130(Long aac001) throws AppException {
/* 311 */     HBSession session = HBUtil.getHBSession();
/* 312 */     Query query = session.createQuery("from Ac20 a where a.aac001=:aac001  ").setLong("aac001", aac001.longValue());
/* 313 */     List<Ac20> list = query.list();
/* 314 */     if (list.size() <= 0) {
/*     */       return;
/*     */     }
/* 317 */     Connection connection = session.connection();
/* 318 */     CallableStatement proc = null;
/* 319 */     String msg = "";
/*     */     
/*     */     try {
/* 322 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6130(?,?,?,?) }");
/* 323 */       proc.setLong(1, aac001.longValue());
/* 324 */       proc.setString(2, "0");
/* 325 */       proc.registerOutParameter(3, 12);
/* 326 */       proc.registerOutParameter(4, 12);
/* 327 */       proc.execute();
/* 328 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 329 */       msg = proc.getString(4);
/* 330 */       if (ret.intValue() < 0)
/* 331 */         throw new AppException(msg); 
/* 332 */       if (ret.intValue() < 0)
/*     */       {
/*     */         
/* 335 */         throw new AppException(msg);
/*     */       }
/* 337 */       if (proc != null) {
/* 338 */         proc.close();
/*     */       }
/* 340 */     } catch (Exception e) {
/* 341 */       throw new AppException(msg, e);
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
/*     */   public void qmcb_6120(Long aac001) throws AppException {
/* 354 */     HBSession session = HBUtil.getHBSession();
/* 355 */     Connection connection = session.connection();
/* 356 */     CallableStatement proc = null;
/* 357 */     String msg = "";
/*     */     
/*     */     try {
/* 360 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6120(?,?,?,?) }");
/* 361 */       proc.setLong(1, aac001.longValue());
/* 362 */       proc.setString(2, "0");
/* 363 */       proc.registerOutParameter(3, 12);
/* 364 */       proc.registerOutParameter(4, 12);
/* 365 */       proc.execute();
/* 366 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 367 */       msg = proc.getString(4);
/* 368 */       if (ret.intValue() < 0)
/* 369 */         throw new AppException(msg); 
/* 370 */       if (ret.intValue() < 0)
/*     */       {
/*     */         
/* 373 */         throw new AppException(msg);
/*     */       }
/* 375 */       if (proc != null) {
/* 376 */         proc.close();
/*     */       }
/* 378 */     } catch (Exception e) {
/* 379 */       throw new AppException(msg, e);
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
/*     */   public void qmcb_6030(Long aac001) throws AppException {
/* 392 */     HBSession session = HBUtil.getHBSession();
/* 393 */     Connection connection = session.connection();
/* 394 */     CallableStatement proc = null;
/* 395 */     String msg = "";
/*     */     
/*     */     try {
/* 398 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6030(?,?,?,?) }");
/* 399 */       proc.setLong(1, aac001.longValue());
/* 400 */       proc.setString(2, "0");
/* 401 */       proc.registerOutParameter(3, 12);
/* 402 */       proc.registerOutParameter(4, 12);
/* 403 */       proc.execute();
/* 404 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 405 */       msg = proc.getString(4);
/* 406 */       if (ret.intValue() < 0)
/* 407 */         throw new AppException(msg); 
/* 408 */       if (ret.intValue() < 0)
/*     */       {
/*     */         
/* 411 */         throw new AppException(msg);
/*     */       }
/* 413 */       if (proc != null) {
/* 414 */         proc.close();
/*     */       }
/* 416 */     } catch (Exception e) {
/* 417 */       throw new AppException(msg, e);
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
/*     */   public void qmcb_6031(Long aac001) throws AppException {
/* 430 */     HBSession session = HBUtil.getHBSession();
/* 431 */     Query query = session.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('10','11','12')").setLong("aac001", aac001.longValue());
/* 432 */     List<Ac60> list = query.list();
/* 433 */     if (list.size() <= 0) {
/*     */       return;
/*     */     }
/* 436 */     Connection connection = session.connection();
/* 437 */     CallableStatement proc = null;
/* 438 */     String msg = "";
/* 439 */     for (Ac60 i : list) {
/*     */       
/*     */       try {
/* 442 */         if (i.getId().getEae003().equalsIgnoreCase("10") || i.getId().getEae003().equalsIgnoreCase("11")) {
/* 443 */           proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6031_yl(?,?,?,?) }");
/* 444 */         } else if (i.getId().getEae003().equalsIgnoreCase("12")) {
/* 445 */           proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6031_jb(?,?,?,?) }");
/*     */         } 
/*     */         
/* 448 */         proc.setLong(1, aac001.longValue());
/* 449 */         proc.setString(2, "0");
/* 450 */         proc.registerOutParameter(3, 12);
/* 451 */         proc.registerOutParameter(4, 12);
/* 452 */         proc.execute();
/* 453 */         Integer ret = Integer.valueOf(proc.getInt(3));
/* 454 */         msg = proc.getString(4);
/* 455 */         if (ret.intValue() < 0)
/* 456 */           throw new AppException(msg); 
/* 457 */         if (ret.intValue() < 0)
/*     */         {
/*     */           
/* 460 */           throw new AppException(msg);
/*     */         }
/* 462 */         if (proc != null) {
/* 463 */           proc.close();
/*     */         }
/* 465 */       } catch (Exception e) {
/* 466 */         throw new AppException(msg, e);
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
/*     */   public void qmcb_6111(Long aaz001) throws AppException {
/* 478 */     String msg = "";
/* 479 */     String aae074 = "0";
/*     */ 
/*     */ 
/*     */     
/* 483 */     HBSession session = HBUtil.getHBSession();
/* 484 */     Connection connection = session.connection();
/* 485 */     CallableStatement proc = null;
/*     */     try {
/* 487 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6111(?,?,?,?) }");
/* 488 */       proc.setLong(1, aaz001.longValue());
/* 489 */       proc.setString(2, aae074);
/* 490 */       proc.registerOutParameter(3, 4);
/* 491 */       proc.registerOutParameter(4, 12);
/* 492 */       proc.execute();
/* 493 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 494 */       msg = proc.getString(4);
/* 495 */       if (ret.intValue() < 0)
/* 496 */         throw new AppException(msg); 
/* 497 */       if (ret.intValue() == 0) {
/* 498 */         msg = "";
/*     */       }
/* 500 */       if (proc != null) {
/* 501 */         proc.close();
/*     */       }
/* 503 */     } catch (Exception e) {
/* 504 */       throw new AppException(msg, e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public QmcbInfoBackDTO Qmcb_6220(String hskwlsh, String aac001, String aac001jzbu, String fkjg, String fksm) throws AppException {
/* 509 */     HBSession session = HBUtil.getHBSession();
/* 510 */     Connection connection = session.connection();
/* 511 */     CallableStatement proc = null;
/* 512 */     QmcbInfoBackDTO qbd = new QmcbInfoBackDTO();
/* 513 */     String msg = "";
/*     */     try {
/* 515 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6220(?,?,?,?,?,?,?) }");
/* 516 */       proc.setString(1, hskwlsh);
/* 517 */       proc.setString(2, aac001);
/* 518 */       proc.setString(3, aac001jzbu);
/* 519 */       proc.setString(4, fkjg);
/* 520 */       proc.setString(5, fksm);
/* 521 */       proc.registerOutParameter(6, 4);
/* 522 */       proc.registerOutParameter(7, 12);
/* 523 */       proc.execute();
/* 524 */       Integer ret = Integer.valueOf(proc.getInt(6));
/* 525 */       msg = proc.getString(7);
/* 526 */       qbd.setMsg(msg);
/* 527 */       qbd.setRet((String)ret);
/* 528 */     } catch (Exception e) {
/* 529 */       throw new AppException(msg, e);
/*     */     } 
/* 531 */     return qbd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public QmcbInfoBackDTO Qmcb_6020(String aac002, Long aae074) throws AppException {
/* 540 */     HBSession session = HBUtil.getHBSession();
/* 541 */     Connection connection = session.connection();
/* 542 */     CallableStatement proc = null;
/* 543 */     QmcbInfoBackDTO qbd = new QmcbInfoBackDTO();
/* 544 */     String msg = "";
/*     */     try {
/* 546 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6020(?,?,?,?) }");
/* 547 */       proc.setString(1, aac002);
/* 548 */       proc.setLong(2, aae074.longValue());
/* 549 */       proc.registerOutParameter(3, 4);
/* 550 */       proc.registerOutParameter(4, 12);
/* 551 */       proc.execute();
/* 552 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 553 */       msg = proc.getString(4);
/* 554 */       qbd.setMsg(msg);
/* 555 */       qbd.setRet((String)ret);
/* 556 */     } catch (Exception e) {
/* 557 */       throw new AppException(msg, e);
/*     */     } 
/* 559 */     return qbd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public QmcbInfoBackDTO Qmcb_6030(String aac002, Long aae074) throws AppException {
/* 569 */     HBSession session = HBUtil.getHBSession();
/* 570 */     Connection connection = session.connection();
/* 571 */     CallableStatement proc = null;
/* 572 */     QmcbInfoBackDTO qbd = new QmcbInfoBackDTO();
/* 573 */     String msg = "";
/*     */     try {
/* 575 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6030(?,?,?,?) }");
/* 576 */       proc.setString(1, aac002);
/* 577 */       proc.setLong(2, aae074.longValue());
/* 578 */       proc.registerOutParameter(3, 4);
/* 579 */       proc.registerOutParameter(4, 12);
/* 580 */       proc.execute();
/* 581 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 582 */       msg = proc.getString(4);
/* 583 */       qbd.setMsg(msg);
/* 584 */       qbd.setRet((String)ret);
/* 585 */     } catch (Exception e) {
/* 586 */       throw new AppException(msg, e);
/*     */     } 
/* 588 */     return qbd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public QmcbInfoBackDTO Qmcb_6021(String aac002, Long aae074) throws AppException {
/* 598 */     HBSession session = HBUtil.getHBSession();
/* 599 */     Connection connection = session.connection();
/* 600 */     CallableStatement proc = null;
/* 601 */     QmcbInfoBackDTO qbd = new QmcbInfoBackDTO();
/* 602 */     String msg = "";
/*     */     try {
/* 604 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6021(?,?,?,?) }");
/* 605 */       proc.setString(1, aac002);
/* 606 */       proc.setLong(2, aae074.longValue());
/* 607 */       proc.registerOutParameter(3, 4);
/* 608 */       proc.registerOutParameter(4, 12);
/* 609 */       proc.execute();
/* 610 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 611 */       msg = proc.getString(4);
/* 612 */       qbd.setMsg(msg);
/* 613 */       qbd.setRet((String)ret);
/* 614 */     } catch (Exception e) {
/* 615 */       throw new AppException(msg, e);
/*     */     } 
/* 617 */     return qbd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public QmcbInfoBackDTO Qmcb_6120(String aac002, Long aae074) throws AppException {
/* 627 */     HBSession session = HBUtil.getHBSession();
/* 628 */     Connection connection = session.connection();
/* 629 */     CallableStatement proc = null;
/* 630 */     QmcbInfoBackDTO qbd = new QmcbInfoBackDTO();
/* 631 */     String msg = "";
/*     */     try {
/* 633 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6120(?,?,?,?) }");
/* 634 */       proc.setString(1, aac002);
/* 635 */       proc.setLong(2, aae074.longValue());
/* 636 */       proc.registerOutParameter(3, 4);
/* 637 */       proc.registerOutParameter(4, 12);
/* 638 */       proc.execute();
/* 639 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 640 */       msg = proc.getString(4);
/* 641 */       qbd.setMsg(msg);
/* 642 */       qbd.setRet((String)ret);
/* 643 */     } catch (Exception e) {
/* 644 */       throw new AppException(msg, e);
/*     */     } 
/* 646 */     return qbd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public QmcbInfoBackDTO Qmcb_6130(String aac002, Long aae074) throws AppException {
/* 656 */     HBSession session = HBUtil.getHBSession();
/* 657 */     Connection connection = session.connection();
/* 658 */     CallableStatement proc = null;
/* 659 */     QmcbInfoBackDTO qbd = new QmcbInfoBackDTO();
/* 660 */     String msg = "";
/*     */     try {
/* 662 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6130(?,?,?,?) }");
/* 663 */       proc.setString(1, aac002);
/* 664 */       proc.setLong(2, aae074.longValue());
/* 665 */       proc.registerOutParameter(3, 4);
/* 666 */       proc.registerOutParameter(4, 12);
/* 667 */       proc.execute();
/* 668 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 669 */       msg = proc.getString(4);
/* 670 */       qbd.setMsg(msg);
/* 671 */       qbd.setRet((String)ret);
/* 672 */     } catch (Exception e) {
/* 673 */       throw new AppException(msg, e);
/*     */     } 
/* 675 */     return qbd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public QmcbInfoBackDTO Qmcb_6010(String aac002, Long aae074) throws AppException {
/* 685 */     HBSession session = HBUtil.getHBSession();
/* 686 */     Connection connection = session.connection();
/* 687 */     CallableStatement proc = null;
/* 688 */     QmcbInfoBackDTO qbd = new QmcbInfoBackDTO();
/* 689 */     String msg = "";
/*     */     try {
/* 691 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6010(?,?,?,?) }");
/* 692 */       proc.setString(1, aac002);
/* 693 */       proc.setLong(2, aae074.longValue());
/* 694 */       proc.registerOutParameter(3, 4);
/* 695 */       proc.registerOutParameter(4, 12);
/* 696 */       proc.execute();
/* 697 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 698 */       msg = proc.getString(4);
/* 699 */       qbd.setMsg(msg);
/* 700 */       qbd.setRet((String)ret);
/* 701 */     } catch (Exception e) {
/* 702 */       throw new AppException(msg, e);
/*     */     } 
/* 704 */     return qbd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public QmcbInfoBackDTO Qmcb_6011(String aac002, Long aae074) throws AppException {
/* 714 */     HBSession session = HBUtil.getHBSession();
/* 715 */     Connection connection = session.connection();
/* 716 */     CallableStatement proc = null;
/* 717 */     QmcbInfoBackDTO qbd = new QmcbInfoBackDTO();
/* 718 */     String msg = "";
/*     */     try {
/* 720 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6011(?,?,?,?) }");
/* 721 */       proc.setString(1, aac002);
/* 722 */       proc.setLong(2, aae074.longValue());
/* 723 */       proc.registerOutParameter(3, 4);
/* 724 */       proc.registerOutParameter(4, 12);
/* 725 */       proc.execute();
/* 726 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 727 */       msg = proc.getString(4);
/* 728 */       qbd.setMsg(msg);
/* 729 */       qbd.setRet((String)ret);
/* 730 */     } catch (Exception e) {
/* 731 */       throw new AppException(msg, e);
/*     */     } 
/* 733 */     return qbd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public QmcbInfoBackDTO Qmcb_6031_yl(String aac002, Long aae074) throws AppException {
/* 743 */     HBSession session = HBUtil.getHBSession();
/* 744 */     Connection connection = session.connection();
/* 745 */     CallableStatement proc = null;
/* 746 */     QmcbInfoBackDTO qbd = new QmcbInfoBackDTO();
/* 747 */     String msg = "";
/*     */     try {
/* 749 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6031_yl(?,?,?,?) }");
/* 750 */       proc.setString(1, aac002);
/* 751 */       proc.setLong(2, aae074.longValue());
/* 752 */       proc.registerOutParameter(3, 4);
/* 753 */       proc.registerOutParameter(4, 12);
/* 754 */       proc.execute();
/* 755 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 756 */       msg = proc.getString(4);
/* 757 */       qbd.setMsg(msg);
/* 758 */       qbd.setRet((String)ret);
/* 759 */     } catch (Exception e) {
/* 760 */       throw new AppException(msg, e);
/*     */     } 
/* 762 */     return qbd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public QmcbInfoBackDTO Qmcb_6031_jb(String aac002, Long aae074) throws AppException {
/* 772 */     HBSession session = HBUtil.getHBSession();
/* 773 */     Connection connection = session.connection();
/* 774 */     CallableStatement proc = null;
/* 775 */     QmcbInfoBackDTO qbd = new QmcbInfoBackDTO();
/* 776 */     String msg = "";
/*     */     try {
/* 778 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6031_jb(?,?,?,?) }");
/* 779 */       proc.setString(1, aac002);
/* 780 */       proc.setLong(2, aae074.longValue());
/* 781 */       proc.registerOutParameter(3, 4);
/* 782 */       proc.registerOutParameter(4, 12);
/* 783 */       proc.execute();
/* 784 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 785 */       msg = proc.getString(4);
/* 786 */       qbd.setMsg(msg);
/* 787 */       qbd.setRet((String)ret);
/* 788 */     } catch (Exception e) {
/* 789 */       throw new AppException(msg, e);
/*     */     } 
/* 791 */     return qbd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public QmcbInfoBackDTO Qmcb_6031_gs(String aac002, Long aae074) throws AppException {
/* 801 */     HBSession session = HBUtil.getHBSession();
/* 802 */     Connection connection = session.connection();
/* 803 */     CallableStatement proc = null;
/* 804 */     QmcbInfoBackDTO qbd = new QmcbInfoBackDTO();
/* 805 */     String msg = "";
/*     */     try {
/* 807 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6031_gs(?,?,?,?) }");
/* 808 */       proc.setString(1, aac002);
/* 809 */       proc.setLong(2, aae074.longValue());
/* 810 */       proc.registerOutParameter(3, 4);
/* 811 */       proc.registerOutParameter(4, 12);
/* 812 */       proc.execute();
/* 813 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 814 */       msg = proc.getString(4);
/* 815 */       qbd.setMsg(msg);
/* 816 */       qbd.setRet((String)ret);
/* 817 */     } catch (Exception e) {
/* 818 */       throw new AppException(msg, e);
/*     */     } 
/* 820 */     return qbd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public QmcbInfoBackDTO Qmcb_6031_yb(String aac002, Long aae074) throws AppException {
/* 830 */     HBSession session = HBUtil.getHBSession();
/* 831 */     Connection connection = session.connection();
/* 832 */     CallableStatement proc = null;
/* 833 */     QmcbInfoBackDTO qbd = new QmcbInfoBackDTO();
/* 834 */     String msg = "";
/*     */     try {
/* 836 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6031_yb(?,?,?,?) }");
/* 837 */       proc.setString(1, aac002);
/* 838 */       proc.setLong(2, aae074.longValue());
/* 839 */       proc.registerOutParameter(3, 4);
/* 840 */       proc.registerOutParameter(4, 12);
/* 841 */       proc.execute();
/* 842 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 843 */       msg = proc.getString(4);
/* 844 */       qbd.setMsg(msg);
/* 845 */       qbd.setRet((String)ret);
/* 846 */     } catch (Exception e) {
/* 847 */       throw new AppException(msg, e);
/*     */     } 
/* 849 */     return qbd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public QmcbInfoBackDTO Qmcb_6031_sy(String aac002, Long aae074) throws AppException {
/* 859 */     HBSession session = HBUtil.getHBSession();
/* 860 */     Connection connection = session.connection();
/* 861 */     CallableStatement proc = null;
/* 862 */     QmcbInfoBackDTO qbd = new QmcbInfoBackDTO();
/* 863 */     String msg = "";
/*     */     try {
/* 865 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6031_sy(?,?,?,?) }");
/* 866 */       proc.setString(1, aac002);
/* 867 */       proc.setLong(2, aae074.longValue());
/* 868 */       proc.registerOutParameter(3, 4);
/* 869 */       proc.registerOutParameter(4, 12);
/* 870 */       proc.execute();
/* 871 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 872 */       msg = proc.getString(4);
/* 873 */       qbd.setMsg(msg);
/* 874 */       qbd.setRet((String)ret);
/* 875 */     } catch (Exception e) {
/* 876 */       throw new AppException(msg, e);
/*     */     } 
/* 878 */     return qbd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public QmcbInfoBackDTO Qmcb_6040(String aac002, Long aae074) throws AppException {
/* 888 */     HBSession session = HBUtil.getHBSession();
/* 889 */     Connection connection = session.connection();
/* 890 */     CallableStatement proc = null;
/* 891 */     QmcbInfoBackDTO qbd = new QmcbInfoBackDTO();
/* 892 */     String msg = "";
/*     */     try {
/* 894 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6040(?,?,?,?) }");
/* 895 */       proc.setString(1, aac002);
/* 896 */       proc.setLong(2, aae074.longValue());
/* 897 */       proc.registerOutParameter(3, 4);
/* 898 */       proc.registerOutParameter(4, 12);
/* 899 */       proc.execute();
/* 900 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 901 */       msg = proc.getString(4);
/* 902 */       qbd.setMsg(msg);
/* 903 */       qbd.setRet((String)ret);
/* 904 */     } catch (Exception e) {
/* 905 */       throw new AppException(msg, e);
/*     */     } 
/* 907 */     return qbd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public QmcbInfoBackDTO Qmcb_6110(String aac002, Long aae074) throws AppException {
/* 917 */     HBSession session = HBUtil.getHBSession();
/* 918 */     Connection connection = session.connection();
/* 919 */     CallableStatement proc = null;
/* 920 */     QmcbInfoBackDTO qbd = new QmcbInfoBackDTO();
/* 921 */     String msg = "";
/*     */     try {
/* 923 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6110(?,?,?,?) }");
/* 924 */       proc.setString(1, aac002);
/* 925 */       proc.setLong(2, aae074.longValue());
/* 926 */       proc.registerOutParameter(3, 4);
/* 927 */       proc.registerOutParameter(4, 12);
/* 928 */       proc.execute();
/* 929 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 930 */       msg = proc.getString(4);
/* 931 */       qbd.setMsg(msg);
/* 932 */       qbd.setRet((String)ret);
/* 933 */     } catch (Exception e) {
/* 934 */       throw new AppException(msg, e);
/*     */     } 
/* 936 */     return qbd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public QmcbInfoBackDTO Qmcb_6111(String aac002, Long aae074) throws AppException {
/* 946 */     HBSession session = HBUtil.getHBSession();
/* 947 */     Connection connection = session.connection();
/* 948 */     CallableStatement proc = null;
/* 949 */     QmcbInfoBackDTO qbd = new QmcbInfoBackDTO();
/* 950 */     String msg = "";
/*     */     try {
/* 952 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6111(?,?,?,?) }");
/* 953 */       proc.setString(1, aac002);
/* 954 */       proc.setLong(2, aae074.longValue());
/* 955 */       proc.registerOutParameter(3, 4);
/* 956 */       proc.registerOutParameter(4, 12);
/* 957 */       proc.execute();
/* 958 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 959 */       msg = proc.getString(4);
/* 960 */       qbd.setMsg(msg);
/* 961 */       qbd.setRet((String)ret);
/* 962 */     } catch (Exception e) {
/* 963 */       throw new AppException(msg, e);
/*     */     } 
/* 965 */     return qbd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public QmcbInfoBackDTO Qmcb_6131(String aac002, String aae140, Long aae074) throws AppException {
/* 976 */     HBSession session = HBUtil.getHBSession();
/* 977 */     Connection connection = session.connection();
/* 978 */     CallableStatement proc = null;
/* 979 */     QmcbInfoBackDTO qbd = new QmcbInfoBackDTO();
/* 980 */     String msg = "";
/*     */     try {
/* 982 */       proc = connection.prepareCall("{ call SIP_QMCB_TRANS_JX.QMCB6131(?,?,?,?,?) }");
/* 983 */       proc.setString(1, aac002);
/* 984 */       proc.setLong(2, aae074.longValue());
/* 985 */       proc.setLong(3, aae074.longValue());
/* 986 */       proc.registerOutParameter(4, 4);
/* 987 */       proc.registerOutParameter(5, 12);
/* 988 */       proc.execute();
/* 989 */       Integer ret = Integer.valueOf(proc.getInt(4));
/* 990 */       msg = proc.getString(5);
/* 991 */       qbd.setMsg(msg);
/* 992 */       qbd.setRet((String)ret);
/* 993 */     } catch (Exception e) {
/* 994 */       throw new AppException(msg, e);
/*     */     } 
/* 996 */     return qbd;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\common\qmcb\QmcbService.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
