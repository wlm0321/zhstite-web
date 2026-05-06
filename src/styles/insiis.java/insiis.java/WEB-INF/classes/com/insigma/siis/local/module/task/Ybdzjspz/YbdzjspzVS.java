/*     */ package WEB.com.insigma.siis.local.module.task.Ybdzjspz;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.task.tasktable.oracle_jdbc;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class YbdzjspzVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void Bjzw3001(String aac001) throws AppException {
/*  21 */     oracle_jdbc jdbc = new oracle_jdbc();
/*  22 */     jdbc.getConnection();
/*  23 */     CallableStatement proc = null;
/*     */     try {
/*  25 */       proc = jdbc.getConn().prepareCall(
/*  26 */           "{ call Pkg_Ybdzjspz_cx.Pro_3001(?,?,?) }");
/*  27 */       proc.setString(1, aac001);
/*  28 */       proc.registerOutParameter(2, 4);
/*  29 */       proc.registerOutParameter(3, 12);
/*  30 */       proc.execute();
/*  31 */       int ret = proc.getInt(2);
/*  32 */       String msg = proc.getString(3);
/*  33 */       if (jdbc.getConn() != null) {
/*  34 */         jdbc.getConn().close();
/*     */       }
/*  36 */       if (proc != null) {
/*  37 */         proc.close();
/*  38 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/*  43 */     catch (SQLException e) {
/*  44 */       e.printStackTrace();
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
/*     */   public void Bjzw3002(String aac001, String Baz500, String Aae160) throws AppException {
/*  60 */     oracle_jdbc jdbc = new oracle_jdbc();
/*  61 */     jdbc.getConnection();
/*  62 */     CallableStatement proc = null;
/*     */     try {
/*  64 */       proc = jdbc.getConn().prepareCall(
/*  65 */           "{ call Pkg_Ybdzjspz_cx.Pro_3002(?,?,?,?,?) }");
/*  66 */       proc.setString(1, aac001);
/*  67 */       proc.setString(2, Baz500);
/*     */       
/*  69 */       proc.setString(3, Aae160);
/*  70 */       proc.registerOutParameter(4, 4);
/*  71 */       proc.registerOutParameter(5, 12);
/*  72 */       proc.execute();
/*  73 */       int ret = proc.getInt(4);
/*  74 */       String msg = proc.getString(5);
/*  75 */       if (jdbc.getConn() != null) {
/*  76 */         jdbc.getConn().close();
/*     */       }
/*  78 */       if (proc != null) {
/*  79 */         proc.close();
/*  80 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/*  85 */     catch (SQLException e) {
/*  86 */       e.printStackTrace();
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
/*     */   public void Bjzw3003(String aac001) throws AppException {
/*  98 */     oracle_jdbc jdbc = new oracle_jdbc();
/*  99 */     jdbc.getConnection();
/* 100 */     CallableStatement proc = null;
/*     */     try {
/* 102 */       proc = jdbc.getConn().prepareCall(
/* 103 */           "{ call Pkg_Ybdzjspz_cx.Pro_3003(?,?,?) }");
/* 104 */       proc.setString(1, aac001);
/* 105 */       proc.registerOutParameter(2, 4);
/* 106 */       proc.registerOutParameter(3, 12);
/* 107 */       proc.execute();
/* 108 */       int ret = proc.getInt(2);
/* 109 */       String msg = proc.getString(3);
/* 110 */       if (jdbc.getConn() != null) {
/* 111 */         jdbc.getConn().close();
/*     */       }
/* 113 */       if (proc != null) {
/* 114 */         proc.close();
/* 115 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 120 */     catch (SQLException e) {
/* 121 */       e.printStackTrace();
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
/*     */   public void Bjzw3004(String aac001) throws AppException {
/* 133 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 134 */     jdbc.getConnection();
/* 135 */     CallableStatement proc = null;
/*     */     try {
/* 137 */       proc = jdbc.getConn().prepareCall(
/* 138 */           "{ call Pkg_Ybdzjspz_cx.Pro_3004(?,?,?) }");
/* 139 */       proc.setString(1, aac001);
/* 140 */       proc.registerOutParameter(2, 4);
/* 141 */       proc.registerOutParameter(3, 12);
/* 142 */       proc.execute();
/* 143 */       int ret = proc.getInt(2);
/* 144 */       String msg = proc.getString(3);
/* 145 */       if (jdbc.getConn() != null) {
/* 146 */         jdbc.getConn().close();
/*     */       }
/* 148 */       if (proc != null) {
/* 149 */         proc.close();
/* 150 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 155 */     catch (SQLException e) {
/* 156 */       e.printStackTrace();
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
/*     */   public void Bjzw3005(String aac001, String Baz500, String Aae160) throws AppException {
/* 171 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 172 */     jdbc.getConnection();
/* 173 */     CallableStatement proc = null;
/*     */     try {
/* 175 */       proc = jdbc.getConn().prepareCall(
/* 176 */           "{ call Pkg_Ybdzjspz_cx.Pro_3005(?,?,?,?,?) }");
/* 177 */       proc.setString(1, aac001);
/* 178 */       proc.setString(2, Baz500);
/* 179 */       proc.setString(3, Aae160);
/* 180 */       proc.registerOutParameter(4, 4);
/* 181 */       proc.registerOutParameter(5, 12);
/* 182 */       proc.execute();
/* 183 */       int ret = proc.getInt(4);
/* 184 */       String msg = proc.getString(5);
/* 185 */       if (jdbc.getConn() != null) {
/* 186 */         jdbc.getConn().close();
/*     */       }
/* 188 */       if (proc != null) {
/* 189 */         proc.close();
/* 190 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 195 */     catch (SQLException e) {
/* 196 */       e.printStackTrace();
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
/*     */   public void Bjzw3006(String aac001) throws AppException {
/* 208 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 209 */     jdbc.getConnection();
/* 210 */     CallableStatement proc = null;
/*     */     try {
/* 212 */       proc = jdbc.getConn().prepareCall(
/* 213 */           "{ call Pkg_Ybdzjspz_cx.Pro_3006(?,?,?) }");
/* 214 */       proc.setString(1, aac001);
/* 215 */       proc.registerOutParameter(2, 4);
/* 216 */       proc.registerOutParameter(3, 12);
/* 217 */       proc.execute();
/* 218 */       int ret = proc.getInt(2);
/* 219 */       String msg = proc.getString(3);
/* 220 */       if (jdbc.getConn() != null) {
/* 221 */         jdbc.getConn().close();
/*     */       }
/* 223 */       if (proc != null) {
/* 224 */         proc.close();
/* 225 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 230 */     catch (SQLException e) {
/* 231 */       e.printStackTrace();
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
/*     */   public void Bjzw3007(String Aaz178, String Baz500, String Aae160) throws AppException {
/* 246 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 247 */     jdbc.getConnection();
/* 248 */     CallableStatement proc = null;
/*     */     try {
/* 250 */       proc = jdbc.getConn().prepareCall(
/* 251 */           "{ call Pkg_Ybdzjspz_cx.Pro_3007(?,?,?,?,?) }");
/* 252 */       proc.setString(1, Aaz178);
/* 253 */       proc.setString(2, Baz500);
/* 254 */       proc.setString(3, Aae160);
/* 255 */       proc.registerOutParameter(4, 4);
/* 256 */       proc.registerOutParameter(5, 12);
/* 257 */       proc.execute();
/* 258 */       int ret = proc.getInt(4);
/* 259 */       String msg = proc.getString(5);
/* 260 */       if (jdbc.getConn() != null) {
/* 261 */         jdbc.getConn().close();
/*     */       }
/* 263 */       if (proc != null) {
/* 264 */         proc.close();
/* 265 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 270 */     catch (SQLException e) {
/* 271 */       e.printStackTrace();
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
/*     */   public void Bjzw3021(Long Aaz001) throws AppException {
/* 283 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 284 */     jdbc.getConnection();
/* 285 */     CallableStatement proc = null;
/*     */     try {
/* 287 */       proc = jdbc.getConn().prepareCall(
/* 288 */           "{ call Pkg_Ybdzjspz_cx.Pro_3021(?,?,?) }");
/* 289 */       proc.setLong(1, Aaz001.longValue());
/* 290 */       proc.registerOutParameter(2, 4);
/* 291 */       proc.registerOutParameter(3, 12);
/* 292 */       proc.execute();
/* 293 */       int ret = proc.getInt(2);
/* 294 */       String msg = proc.getString(3);
/* 295 */       if (jdbc.getConn() != null) {
/* 296 */         jdbc.getConn().close();
/*     */       }
/* 298 */       if (proc != null) {
/* 299 */         proc.close();
/* 300 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 305 */     catch (SQLException e) {
/* 306 */       e.printStackTrace();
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
/*     */   public void Bjzw3022(Long aaz001, String Aae160) throws AppException {
/* 319 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 320 */     jdbc.getConnection();
/* 321 */     CallableStatement proc = null;
/*     */     try {
/* 323 */       proc = jdbc.getConn().prepareCall(
/* 324 */           "{ call Pkg_Ybdzjspz_cx.Pro_3022(?,?,?,?) }");
/* 325 */       proc.setLong(1, aaz001.longValue());
/* 326 */       proc.setString(2, Aae160);
/* 327 */       proc.registerOutParameter(3, 4);
/* 328 */       proc.registerOutParameter(4, 12);
/* 329 */       proc.execute();
/* 330 */       int ret = proc.getInt(3);
/* 331 */       String msg = proc.getString(4);
/* 332 */       if (jdbc.getConn() != null) {
/* 333 */         jdbc.getConn().close();
/*     */       }
/* 335 */       if (proc != null) {
/* 336 */         proc.close();
/* 337 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 342 */     catch (SQLException e) {
/* 343 */       e.printStackTrace();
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
/*     */   public void Bjzw3023(Long Aaz001) throws AppException {
/* 355 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 356 */     jdbc.getConnection();
/* 357 */     CallableStatement proc = null;
/*     */     try {
/* 359 */       proc = jdbc.getConn().prepareCall(
/* 360 */           "{ call Pkg_Ybdzjspz_cx.Pro_3023(?,?,?) }");
/* 361 */       proc.setLong(1, Aaz001.longValue());
/* 362 */       proc.registerOutParameter(2, 4);
/* 363 */       proc.registerOutParameter(3, 12);
/* 364 */       proc.execute();
/* 365 */       int ret = proc.getInt(2);
/* 366 */       String msg = proc.getString(3);
/* 367 */       if (jdbc.getConn() != null) {
/* 368 */         jdbc.getConn().close();
/*     */       }
/* 370 */       if (proc != null) {
/* 371 */         proc.close();
/* 372 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 377 */     catch (SQLException e) {
/* 378 */       e.printStackTrace();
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
/*     */   public void Bjzw3024(Long aaz001, String Aaz040, String Aae160) throws AppException {
/* 393 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 394 */     jdbc.getConnection();
/* 395 */     CallableStatement proc = null;
/*     */     try {
/* 397 */       proc = jdbc.getConn().prepareCall(
/* 398 */           "{ call Pkg_Ybdzjspz_cx.Pro_3024(?,?,?,?,?) }");
/* 399 */       proc.setLong(1, aaz001.longValue());
/* 400 */       proc.setString(2, Aaz040);
/* 401 */       proc.setString(3, Aae160);
/* 402 */       proc.registerOutParameter(4, 4);
/* 403 */       proc.registerOutParameter(5, 12);
/* 404 */       proc.execute();
/* 405 */       int ret = proc.getInt(4);
/* 406 */       String msg = proc.getString(5);
/* 407 */       if (jdbc.getConn() != null) {
/* 408 */         jdbc.getConn().close();
/*     */       }
/* 410 */       if (proc != null) {
/* 411 */         proc.close();
/* 412 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 417 */     catch (SQLException e) {
/* 418 */       e.printStackTrace();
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
/*     */   public void Bjzw3101(String Acctdate, String Insutype) throws AppException {
/* 430 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 431 */     jdbc.getConnection();
/* 432 */     CallableStatement proc = null;
/*     */     try {
/* 434 */       proc = jdbc.getConn().prepareCall(
/* 435 */           "{ call Pkg_Ybdzjspz_cx.Pro_3101(?,?,?,?) }");
/* 436 */       proc.setString(1, Acctdate);
/* 437 */       proc.setString(2, Insutype);
/* 438 */       proc.registerOutParameter(3, 4);
/* 439 */       proc.registerOutParameter(4, 12);
/* 440 */       proc.execute();
/* 441 */       int ret = proc.getInt(3);
/* 442 */       String msg = proc.getString(4);
/* 443 */       if (jdbc.getConn() != null) {
/* 444 */         jdbc.getConn().close();
/*     */       }
/* 446 */       if (proc != null) {
/* 447 */         proc.close();
/* 448 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 453 */     catch (SQLException e) {
/* 454 */       e.printStackTrace();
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
/*     */   public void Bjzw3102(String Accttype, String Acctdate) throws AppException {
/* 466 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 467 */     jdbc.getConnection();
/* 468 */     CallableStatement proc = null;
/*     */     try {
/* 470 */       proc = jdbc.getConn().prepareCall(
/* 471 */           "{ call Pkg_Ybdzjspz_cx.Pro_3102(?,?,?,?) }");
/* 472 */       proc.setString(1, Accttype);
/* 473 */       proc.setString(2, Acctdate);
/* 474 */       proc.registerOutParameter(3, 4);
/* 475 */       proc.registerOutParameter(4, 12);
/* 476 */       proc.execute();
/* 477 */       int ret = proc.getInt(3);
/* 478 */       String msg = proc.getString(4);
/* 479 */       if (jdbc.getConn() != null) {
/* 480 */         jdbc.getConn().close();
/*     */       }
/* 482 */       if (proc != null) {
/* 483 */         proc.close();
/* 484 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 489 */     catch (SQLException e) {
/* 490 */       e.printStackTrace();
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
/*     */   public void Bjzw3103(String Accttype, String Acctdate) throws AppException {
/* 502 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 503 */     jdbc.getConnection();
/* 504 */     CallableStatement proc = null;
/*     */     try {
/* 506 */       proc = jdbc.getConn().prepareCall(
/* 507 */           "{ call Pkg_Ybdzjspz_cx.Pro_3103(?,?,?,?) }");
/* 508 */       proc.setString(1, Accttype);
/* 509 */       proc.setString(2, Acctdate);
/* 510 */       proc.registerOutParameter(3, 4);
/* 511 */       proc.registerOutParameter(4, 12);
/* 512 */       proc.execute();
/* 513 */       int ret = proc.getInt(3);
/* 514 */       String msg = proc.getString(4);
/* 515 */       if (jdbc.getConn() != null) {
/* 516 */         jdbc.getConn().close();
/*     */       }
/* 518 */       if (proc != null) {
/* 519 */         proc.close();
/* 520 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 525 */     catch (SQLException e) {
/* 526 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void Bjzw3104(String Acctdate, String Result) throws AppException {
/* 537 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 538 */     jdbc.getConnection();
/* 539 */     CallableStatement proc = null;
/*     */     try {
/* 541 */       proc = jdbc.getConn().prepareCall(
/* 542 */           "{ call Pkg_Ybdzjspz_cx.Pro_3104(?,?,?,?) }");
/* 543 */       proc.setString(1, Acctdate);
/* 544 */       proc.setString(2, Result);
/* 545 */       proc.registerOutParameter(3, 4);
/* 546 */       proc.registerOutParameter(4, 12);
/* 547 */       proc.execute();
/* 548 */       int ret = proc.getInt(3);
/* 549 */       String msg = proc.getString(4);
/* 550 */       if (jdbc.getConn() != null) {
/* 551 */         jdbc.getConn().close();
/*     */       }
/* 553 */       if (proc != null) {
/* 554 */         proc.close();
/* 555 */         proc = null;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 560 */     catch (SQLException e) {
/* 561 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\task\Ybdzjspz\YbdzjspzVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
