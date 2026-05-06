/*     */ package WEB.com.insigma.siis.local.module.task.ybdzjspzsc;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.task.tasktable.oracle_jdbc;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class YbdzjspzscVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<HashMap> query(String aac001) throws AppException {
/*  21 */     Bjzw4004(aac001);
/*  22 */     Bjzw4006(aac001);
/*  23 */     HBSession sess = HBUtil.getHBSession();
/*  24 */     String sql = " Select * from task.psnBasicInfo_cx a Where a.aac001 ='330499'|| '" + 
/*  25 */       aac001 + "'";
/*  26 */     List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/*     */     
/*  28 */     return hpLst;
/*     */   }
/*     */   
/*     */   public List<HashMap> queryac02(String aac001) throws AppException {
/*  32 */     Bjzw4004(aac001);
/*  33 */     Bjzw4006(aac001);
/*  34 */     String sql0 = " Select * from task.psnInsureInfo_cx a Where a.aac001 ='330499'|| '" + 
/*  35 */       aac001 + "'";
/*  36 */     List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql0);
/*  37 */     return hpLst;
/*     */   }
/*     */   
/*     */   public List<HashMap> querykc51(String aac001) throws AppException {
/*  41 */     Bjzw4004(aac001);
/*  42 */     Bjzw4006(aac001);
/*  43 */     HBSession sess = HBUtil.getHBSession();
/*  44 */     String sql1 = " Select * from task.PsnInsuTmt_CX a Where a.aac001 ='330499'|| '" + 
/*  45 */       aac001 + "'";
/*  46 */     List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql1);
/*  47 */     return hpLst;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<HashMap> queryac02bysfz(String aae135) throws AppException {
/*  52 */     String sql0 = " Select * from task.psnInsureInfo_cx a Where a.aac147 ='" + 
/*  53 */       aae135 + "'";
/*  54 */     List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql0);
/*  55 */     return hpLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void queryByzfz(String aae135) throws AppException {
/*  64 */     String sql1 = "delete from task.psnBasicInfo_cx a where aac147='" + aae135 + "'";
/*  65 */     HBUtil.executeUpdate(sql1);
/*  66 */     String sql = "delete from task.psnInsureInfo_cx a where aac147='" + aae135 + "'";
/*  67 */     HBUtil.executeUpdate(sql);
/*     */     
/*  69 */     oracle_jdbc jdbc = new oracle_jdbc();
/*  70 */     jdbc.getConnection();
/*  71 */     CallableStatement proc = null;
/*     */     try {
/*  73 */       proc = jdbc.getConn().prepareCall("{ call Pkg_Ybdzjspz.Pro_4004(?,?,?,?,?) }");
/*  74 */       proc.setString(1, "");
/*  75 */       proc.setString(2, "01");
/*  76 */       proc.setString(3, aae135);
/*  77 */       proc.registerOutParameter(4, 4);
/*  78 */       proc.registerOutParameter(5, 12);
/*  79 */       proc.execute();
/*  80 */       int ret = proc.getInt(4);
/*  81 */       String msg = proc.getString(5);
/*  82 */       if (ret < 0) {
/*  83 */         throw new AppException(msg);
/*     */       }
/*  85 */       if (jdbc.getConn() != null) {
/*  86 */         jdbc.getConn().close();
/*     */       }
/*  88 */       if (proc != null) {
/*  89 */         proc.close();
/*  90 */         proc = null;
/*     */       } 
/*  92 */     } catch (SQLException e) {
/*     */       
/*  94 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void doSave(String aac001) throws AppException {
/* 103 */     Bjzw3002(aac001, "003", "鍏跺畠鍘熷洜娉ㄩ攢");
/* 104 */     Bjzw3001(aac001);
/* 105 */     Bjzw4004(aac001);
/*     */     
/* 107 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 108 */     jdbc.getConnection();
/* 109 */     CallableStatement proc = null;
/*     */     try {
/* 111 */       proc = jdbc.getConn().prepareCall(
/* 112 */           "{ call Pkg_Ybdzjspz.Pro_Dosave(?,?,?) }");
/* 113 */       proc.setString(1, aac001);
/* 114 */       proc.registerOutParameter(2, 4);
/* 115 */       proc.registerOutParameter(3, 12);
/* 116 */       proc.execute();
/* 117 */       int ret = proc.getInt(2);
/* 118 */       String msg = proc.getString(3);
/* 119 */       if (jdbc.getConn() != null) {
/* 120 */         jdbc.getConn().close();
/*     */       }
/* 122 */       if (proc != null) {
/* 123 */         proc.close();
/* 124 */         proc = null;
/*     */       } 
/* 126 */       if (ret < 0) {
/* 127 */         throw new AppException(msg);
/*     */       }
/* 129 */     } catch (SQLException e) {
/* 130 */       e.printStackTrace();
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
/*     */   public void Bjzw3001(String aac001) throws AppException {
/* 142 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 143 */     jdbc.getConnection();
/* 144 */     CallableStatement proc = null;
/*     */     try {
/* 146 */       proc = jdbc.getConn().prepareCall(
/* 147 */           "{ call Pkg_Ybdzjspz.Pro_3001(?,?,?) }");
/* 148 */       proc.setString(1, aac001);
/* 149 */       proc.registerOutParameter(2, 4);
/* 150 */       proc.registerOutParameter(3, 12);
/* 151 */       proc.execute();
/* 152 */       int ret = proc.getInt(2);
/* 153 */       String msg = proc.getString(3);
/* 154 */       if (jdbc.getConn() != null) {
/* 155 */         jdbc.getConn().close();
/*     */       }
/* 157 */       if (proc != null) {
/* 158 */         proc.close();
/* 159 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 164 */     catch (SQLException e) {
/* 165 */       e.printStackTrace();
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
/*     */ 
/*     */   
/*     */   public void Bjzw3002(String aac001, String Baz500, String Aae160) throws AppException {
/* 184 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 185 */     jdbc.getConnection();
/* 186 */     CallableStatement proc = null;
/*     */     try {
/* 188 */       proc = jdbc.getConn().prepareCall(
/* 189 */           "{ call Pkg_Ybdzjspz.Pro_3002(?,?,?,?,?) }");
/* 190 */       proc.setString(1, aac001);
/* 191 */       proc.setString(2, Baz500);
/*     */       
/* 193 */       proc.setString(3, Aae160);
/* 194 */       proc.registerOutParameter(4, 4);
/* 195 */       proc.registerOutParameter(5, 12);
/* 196 */       proc.execute();
/* 197 */       int ret = proc.getInt(4);
/* 198 */       String msg = proc.getString(5);
/* 199 */       if (jdbc.getConn() != null) {
/* 200 */         jdbc.getConn().close();
/*     */       }
/* 202 */       if (proc != null) {
/* 203 */         proc.close();
/* 204 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 209 */     catch (SQLException e) {
/* 210 */       e.printStackTrace();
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
/*     */   public void Bjzw3003(String aac001) throws AppException {
/* 223 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 224 */     jdbc.getConnection();
/* 225 */     CallableStatement proc = null;
/*     */     try {
/* 227 */       proc = jdbc.getConn().prepareCall(
/* 228 */           "{ call Pkg_Ybdzjspz.Pro_3003(?,?,?) }");
/* 229 */       proc.setString(1, aac001);
/* 230 */       proc.registerOutParameter(2, 4);
/* 231 */       proc.registerOutParameter(3, 12);
/* 232 */       proc.execute();
/* 233 */       int ret = proc.getInt(2);
/* 234 */       String msg = proc.getString(3);
/* 235 */       if (jdbc.getConn() != null) {
/* 236 */         jdbc.getConn().close();
/*     */       }
/* 238 */       if (proc != null) {
/* 239 */         proc.close();
/* 240 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 245 */     catch (SQLException e) {
/* 246 */       e.printStackTrace();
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
/*     */   public void Bjzw3004(String aac001) throws AppException {
/* 259 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 260 */     jdbc.getConnection();
/* 261 */     CallableStatement proc = null;
/*     */     try {
/* 263 */       proc = jdbc.getConn().prepareCall(
/* 264 */           "{ call Pkg_Ybdzjspz.Pro_3004(?,?,?) }");
/* 265 */       proc.setString(1, aac001);
/* 266 */       proc.registerOutParameter(2, 4);
/* 267 */       proc.registerOutParameter(3, 12);
/* 268 */       proc.execute();
/* 269 */       int ret = proc.getInt(2);
/* 270 */       String msg = proc.getString(3);
/* 271 */       if (jdbc.getConn() != null) {
/* 272 */         jdbc.getConn().close();
/*     */       }
/* 274 */       if (proc != null) {
/* 275 */         proc.close();
/* 276 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 281 */     catch (SQLException e) {
/* 282 */       e.printStackTrace();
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
/*     */   
/*     */   public void Bjzw3005(String aac001, String Baz500, String Aae160) throws AppException {
/* 300 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 301 */     jdbc.getConnection();
/* 302 */     CallableStatement proc = null;
/*     */     try {
/* 304 */       proc = jdbc.getConn().prepareCall(
/* 305 */           "{ call Pkg_Ybdzjspz.Pro_3005(?,?,?,?,?) }");
/* 306 */       proc.setString(1, aac001);
/* 307 */       proc.setString(2, Baz500);
/* 308 */       proc.setString(3, Aae160);
/* 309 */       proc.registerOutParameter(4, 4);
/* 310 */       proc.registerOutParameter(5, 12);
/* 311 */       proc.execute();
/* 312 */       int ret = proc.getInt(4);
/* 313 */       String msg = proc.getString(5);
/* 314 */       if (jdbc.getConn() != null) {
/* 315 */         jdbc.getConn().close();
/*     */       }
/* 317 */       if (proc != null) {
/* 318 */         proc.close();
/* 319 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 324 */     catch (SQLException e) {
/* 325 */       e.printStackTrace();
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
/*     */   public void Bjzw3006(String aac001) throws AppException {
/* 338 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 339 */     jdbc.getConnection();
/* 340 */     CallableStatement proc = null;
/*     */     try {
/* 342 */       proc = jdbc.getConn().prepareCall(
/* 343 */           "{ call Pkg_Ybdzjspz.Pro_3006(?,?,?) }");
/* 344 */       proc.setString(1, aac001);
/* 345 */       proc.registerOutParameter(2, 4);
/* 346 */       proc.registerOutParameter(3, 12);
/* 347 */       proc.execute();
/* 348 */       int ret = proc.getInt(2);
/* 349 */       String msg = proc.getString(3);
/* 350 */       if (jdbc.getConn() != null) {
/* 351 */         jdbc.getConn().close();
/*     */       }
/* 353 */       if (proc != null) {
/* 354 */         proc.close();
/* 355 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 360 */     catch (SQLException e) {
/* 361 */       e.printStackTrace();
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
/*     */   
/*     */   public void Bjzw3007(String Aaz178, String Baz500, String Aae160) throws AppException {
/* 379 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 380 */     jdbc.getConnection();
/* 381 */     CallableStatement proc = null;
/*     */     try {
/* 383 */       proc = jdbc.getConn().prepareCall(
/* 384 */           "{ call Pkg_Ybdzjspz.Pro_3007(?,?,?,?,?) }");
/* 385 */       proc.setString(1, Aaz178);
/* 386 */       proc.setString(2, Baz500);
/* 387 */       proc.setString(3, Aae160);
/* 388 */       proc.registerOutParameter(4, 4);
/* 389 */       proc.registerOutParameter(5, 12);
/* 390 */       proc.execute();
/* 391 */       int ret = proc.getInt(4);
/* 392 */       String msg = proc.getString(5);
/* 393 */       if (jdbc.getConn() != null) {
/* 394 */         jdbc.getConn().close();
/*     */       }
/* 396 */       if (proc != null) {
/* 397 */         proc.close();
/* 398 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 403 */     catch (SQLException e) {
/* 404 */       e.printStackTrace();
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
/*     */   public void Bjzw3021(Long Aaz001) throws AppException {
/* 417 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 418 */     jdbc.getConnection();
/* 419 */     CallableStatement proc = null;
/*     */     try {
/* 421 */       proc = jdbc.getConn().prepareCall(
/* 422 */           "{ call Pkg_Ybdzjspz.Pro_3021(?,?,?) }");
/* 423 */       proc.setLong(1, Aaz001.longValue());
/* 424 */       proc.registerOutParameter(2, 4);
/* 425 */       proc.registerOutParameter(3, 12);
/* 426 */       proc.execute();
/* 427 */       int ret = proc.getInt(2);
/* 428 */       String msg = proc.getString(3);
/* 429 */       if (jdbc.getConn() != null) {
/* 430 */         jdbc.getConn().close();
/*     */       }
/* 432 */       if (proc != null) {
/* 433 */         proc.close();
/* 434 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 439 */     catch (SQLException e) {
/* 440 */       e.printStackTrace();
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
/*     */   public void Bjzw3022(Long aaz001, String Aae160) throws AppException {
/* 455 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 456 */     jdbc.getConnection();
/* 457 */     CallableStatement proc = null;
/*     */     try {
/* 459 */       proc = jdbc.getConn().prepareCall(
/* 460 */           "{ call Pkg_Ybdzjspz.Pro_3022(?,?,?,?) }");
/* 461 */       proc.setLong(1, aaz001.longValue());
/* 462 */       proc.setString(2, Aae160);
/* 463 */       proc.registerOutParameter(3, 4);
/* 464 */       proc.registerOutParameter(4, 12);
/* 465 */       proc.execute();
/* 466 */       int ret = proc.getInt(3);
/* 467 */       String msg = proc.getString(4);
/* 468 */       if (jdbc.getConn() != null) {
/* 469 */         jdbc.getConn().close();
/*     */       }
/* 471 */       if (proc != null) {
/* 472 */         proc.close();
/* 473 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 478 */     catch (SQLException e) {
/* 479 */       e.printStackTrace();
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
/*     */   public void Bjzw3023(Long Aaz001) throws AppException {
/* 492 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 493 */     jdbc.getConnection();
/* 494 */     CallableStatement proc = null;
/*     */     try {
/* 496 */       proc = jdbc.getConn().prepareCall(
/* 497 */           "{ call Pkg_Ybdzjspz.Pro_3023(?,?,?) }");
/* 498 */       proc.setLong(1, Aaz001.longValue());
/* 499 */       proc.registerOutParameter(2, 4);
/* 500 */       proc.registerOutParameter(3, 12);
/* 501 */       proc.execute();
/* 502 */       int ret = proc.getInt(2);
/* 503 */       String msg = proc.getString(3);
/* 504 */       if (jdbc.getConn() != null) {
/* 505 */         jdbc.getConn().close();
/*     */       }
/* 507 */       if (proc != null) {
/* 508 */         proc.close();
/* 509 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 514 */     catch (SQLException e) {
/* 515 */       e.printStackTrace();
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
/*     */   
/*     */   public void Bjzw3024(Long aaz001, String Aaz040, String Aae160) throws AppException {
/* 533 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 534 */     jdbc.getConnection();
/* 535 */     CallableStatement proc = null;
/*     */     try {
/* 537 */       proc = jdbc.getConn().prepareCall(
/* 538 */           "{ call Pkg_Ybdzjspz.Pro_3024(?,?,?,?,?) }");
/* 539 */       proc.setLong(1, aaz001.longValue());
/* 540 */       proc.setString(2, Aaz040);
/* 541 */       proc.setString(3, Aae160);
/* 542 */       proc.registerOutParameter(4, 4);
/* 543 */       proc.registerOutParameter(5, 12);
/* 544 */       proc.execute();
/* 545 */       int ret = proc.getInt(4);
/* 546 */       String msg = proc.getString(5);
/* 547 */       if (jdbc.getConn() != null) {
/* 548 */         jdbc.getConn().close();
/*     */       }
/* 550 */       if (proc != null) {
/* 551 */         proc.close();
/* 552 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 557 */     catch (SQLException e) {
/* 558 */       e.printStackTrace();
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
/*     */   public void Bjzw3101(String Acctdate, String Insutype) throws AppException {
/* 574 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 575 */     jdbc.getConnection();
/* 576 */     CallableStatement proc = null;
/*     */     try {
/* 578 */       proc = jdbc.getConn().prepareCall(
/* 579 */           "{ call Pkg_Ybdzjspz.Pro_3101(?,?,?,?) }");
/* 580 */       proc.setString(1, Acctdate);
/* 581 */       proc.setString(2, Insutype);
/* 582 */       proc.registerOutParameter(3, 4);
/* 583 */       proc.registerOutParameter(4, 12);
/* 584 */       proc.execute();
/* 585 */       int ret = proc.getInt(3);
/* 586 */       String msg = proc.getString(4);
/* 587 */       if (jdbc.getConn() != null) {
/* 588 */         jdbc.getConn().close();
/*     */       }
/* 590 */       if (proc != null) {
/* 591 */         proc.close();
/* 592 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 597 */     catch (SQLException e) {
/* 598 */       e.printStackTrace();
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
/*     */   public void Bjzw3102(String Accttype, String Acctdate) throws AppException {
/* 613 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 614 */     jdbc.getConnection();
/* 615 */     CallableStatement proc = null;
/*     */     try {
/* 617 */       proc = jdbc.getConn().prepareCall(
/* 618 */           "{ call Pkg_Ybdzjspz.Pro_3102(?,?,?,?) }");
/* 619 */       proc.setString(1, Accttype);
/* 620 */       proc.setString(2, Acctdate);
/* 621 */       proc.registerOutParameter(3, 4);
/* 622 */       proc.registerOutParameter(4, 12);
/* 623 */       proc.execute();
/* 624 */       int ret = proc.getInt(3);
/* 625 */       String msg = proc.getString(4);
/* 626 */       if (jdbc.getConn() != null) {
/* 627 */         jdbc.getConn().close();
/*     */       }
/* 629 */       if (proc != null) {
/* 630 */         proc.close();
/* 631 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 636 */     catch (SQLException e) {
/* 637 */       e.printStackTrace();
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
/*     */   public void Bjzw3103(String Accttype, String Acctdate) throws AppException {
/* 652 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 653 */     jdbc.getConnection();
/* 654 */     CallableStatement proc = null;
/*     */     try {
/* 656 */       proc = jdbc.getConn().prepareCall(
/* 657 */           "{ call Pkg_Ybdzjspz.Pro_3103(?,?,?,?) }");
/* 658 */       proc.setString(1, Accttype);
/* 659 */       proc.setString(2, Acctdate);
/* 660 */       proc.registerOutParameter(3, 4);
/* 661 */       proc.registerOutParameter(4, 12);
/* 662 */       proc.execute();
/* 663 */       int ret = proc.getInt(3);
/* 664 */       String msg = proc.getString(4);
/* 665 */       if (jdbc.getConn() != null) {
/* 666 */         jdbc.getConn().close();
/*     */       }
/* 668 */       if (proc != null) {
/* 669 */         proc.close();
/* 670 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 675 */     catch (SQLException e) {
/* 676 */       e.printStackTrace();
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
/*     */   public void Bjzw4004(String Aac001) throws AppException {
/* 689 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 690 */     jdbc.getConnection();
/* 691 */     CallableStatement proc = null;
/*     */     try {
/* 693 */       proc = jdbc.getConn().prepareCall(
/* 694 */           "{ call Pkg_Ybdzjspz.Pro_4004(?,?,?,?,?) }");
/* 695 */       proc.setString(1, Aac001);
/* 696 */       proc.setString(2, "");
/* 697 */       proc.setString(3, "");
/* 698 */       proc.registerOutParameter(4, 4);
/* 699 */       proc.registerOutParameter(5, 12);
/* 700 */       proc.execute();
/* 701 */       int ret = proc.getInt(4);
/* 702 */       String msg = proc.getString(5);
/* 703 */       if (jdbc.getConn() != null) {
/* 704 */         jdbc.getConn().close();
/*     */       }
/* 706 */       if (proc != null) {
/* 707 */         proc.close();
/* 708 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 713 */     catch (SQLException e) {
/* 714 */       e.printStackTrace();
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
/*     */   public void Bjzw4005(String Aac001) throws AppException {
/* 727 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 728 */     jdbc.getConnection();
/* 729 */     CallableStatement proc = null;
/*     */     try {
/* 731 */       proc = jdbc.getConn().prepareCall(
/* 732 */           "{ call Pkg_Ybdzjspz.Pro_4005(?,?,?,?,?,?,?,?) }");
/* 733 */       proc.setString(1, Aac001);
/* 734 */       proc.setString(2, "");
/* 735 */       proc.setString(3, "");
/* 736 */       proc.setString(4, "");
/* 737 */       proc.setString(5, "");
/* 738 */       proc.setString(6, "");
/* 739 */       proc.registerOutParameter(7, 4);
/* 740 */       proc.registerOutParameter(8, 12);
/* 741 */       proc.execute();
/* 742 */       int ret = proc.getInt(7);
/* 743 */       String msg = proc.getString(8);
/* 744 */       if (jdbc.getConn() != null) {
/* 745 */         jdbc.getConn().close();
/*     */       }
/* 747 */       if (proc != null) {
/* 748 */         proc.close();
/* 749 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 754 */     catch (SQLException e) {
/* 755 */       e.printStackTrace();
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
/*     */   public void Bjzw4006(String aac001) throws AppException {
/* 768 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 769 */     jdbc.getConnection();
/* 770 */     CallableStatement proc = null;
/*     */     try {
/* 772 */       proc = jdbc.getConn().prepareCall(
/* 773 */           "{ call Pkg_Ybdzjspz.Pro_4006(?,?,?,?) }");
/* 774 */       proc.setString(1, aac001);
/* 775 */       proc.setString(2, "");
/* 776 */       proc.registerOutParameter(3, 4);
/* 777 */       proc.registerOutParameter(4, 12);
/* 778 */       proc.execute();
/* 779 */       int ret = proc.getInt(3);
/* 780 */       String msg = proc.getString(4);
/* 781 */       if (jdbc.getConn() != null) {
/* 782 */         jdbc.getConn().close();
/*     */       }
/* 784 */       if (proc != null) {
/* 785 */         proc.close();
/* 786 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 791 */     catch (SQLException e) {
/* 792 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\task\ybdzjspzsc\YbdzjspzscVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
