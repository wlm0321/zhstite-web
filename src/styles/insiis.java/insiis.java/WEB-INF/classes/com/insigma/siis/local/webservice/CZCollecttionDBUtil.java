/*     */ package WEB.com.insigma.siis.local.webservice;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.webservice.dto.getapppayinfo.DetailDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getapppayinfo.GetAppPayInfoDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getapppayinfo.GetAppPayInfosDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getapppayinfo.ProjectDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getapppayinfo.RootResponseDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getpayinfo.GetPayInfoDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getpayinfo.RootResponseDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getrefundinfo.GetReFundInfoDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getrefundinfo.RootResponseDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getsearchpayinfo.DetailDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getsearchpayinfo.RootResponseDTO;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CZCollecttionDBUtil
/*     */ {
/*     */   public RootResponseDTO execGetAppPayInfos(String tradeid, GetAppPayInfosDTO params) throws AppException {
/*  25 */     RootResponseDTO ret = null;
/*     */     
/*  27 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  29 */     String return_msg = "";
/*  30 */     int return_ret = 0;
/*  31 */     String returninfo = "";
/*     */     try {
/*  33 */       CallableStatement proc = session
/*  34 */         .connection()
/*  35 */         .prepareCall(
/*  36 */           "{ call Sbp_Czjf_Interface_Sty_jx.p_Exec_Getapppayinfos(?,?,?,?,?,?,?,?,?,?,?) }");
/*  37 */       proc.setLong(1, Long.parseLong(tradeid));
/*  38 */       proc.setString(2, params.getPAYERSFZ());
/*  39 */       proc.setString(3, params.getPAYERMOBILE());
/*  40 */       proc.setString(4, params.getPAYEREMAIL());
/*  41 */       proc.setString(5, params.getPAYERDEFINE1());
/*  42 */       proc.setString(6, params.getPAYERDEFINE2());
/*  43 */       proc.setString(7, params.getENTERCODE());
/*  44 */       proc.setString(8, params.getREGICODE());
/*  45 */       proc.registerOutParameter(9, 12);
/*  46 */       proc.registerOutParameter(10, 4);
/*  47 */       proc.registerOutParameter(11, 12);
/*  48 */       proc.execute();
/*     */       
/*  50 */       return_ret = proc.getInt(10);
/*  51 */       return_msg = proc.getString(11);
/*  52 */       returninfo = proc.getString(9);
/*  53 */       if (proc != null) {
/*  54 */         proc.close();
/*     */       }
/*     */       
/*  57 */       if (return_ret < 0) {
/*  58 */         throw new AppException("楠岃瘉澶辫触锛? + return_msg);
/*     */       }
/*  60 */       if (returninfo != null) {
/*  61 */         ret = execGetAppPayInfos_Result(returninfo);
/*     */       } else {
/*  63 */         ret = new RootResponseDTO();
/*     */       } 
/*     */       
/*  66 */       if (return_ret == 1) {
/*  67 */         ret.getIS_SUCCESS().setCODE("01");
/*  68 */         ret.getIS_SUCCESS().setVALUE(return_msg);
/*  69 */       } else if (return_ret == 6) {
/*  70 */         ret.getIS_SUCCESS().setCODE("06");
/*  71 */         ret.getIS_SUCCESS().setVALUE(return_msg);
/*  72 */       } else if (return_ret == 7) {
/*  73 */         ret.getIS_SUCCESS().setCODE("07");
/*  74 */         ret.getIS_SUCCESS().setVALUE(return_msg);
/*  75 */       } else if (return_ret == 93) {
/*  76 */         ret.getIS_SUCCESS().setCODE("93");
/*  77 */         ret.getIS_SUCCESS().setVALUE(return_msg);
/*  78 */       } else if (return_ret == 94) {
/*  79 */         ret.getIS_SUCCESS().setCODE("94");
/*  80 */         ret.getIS_SUCCESS().setVALUE(return_msg);
/*  81 */       } else if (return_ret == 95) {
/*  82 */         ret.getIS_SUCCESS().setCODE("95");
/*  83 */         ret.getIS_SUCCESS().setVALUE(return_msg);
/*  84 */       } else if (return_ret == 97) {
/*  85 */         ret.getIS_SUCCESS().setCODE("97");
/*  86 */         ret.getIS_SUCCESS().setVALUE(return_msg);
/*     */       }
/*     */     
/*     */     }
/*  90 */     catch (SQLException e) {
/*  91 */       e.printStackTrace();
/*  92 */       throw new AppException("妫€鏌ョ即璐逛俊鎭彂鐢熷紓甯革紒");
/*     */     } 
/*  94 */     return ret;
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
/*     */   public RootResponseDTO execGetAppPayInfos_Result(String returninfo) throws AppException {
/* 109 */     RootResponseDTO send = null;
/* 110 */     DetailDTO detail = null;
/*     */ 
/*     */     
/* 113 */     String[] details = returninfo.split("\\$");
/*     */     
/* 115 */     if (details.length <= 0) {
/* 116 */       throw new AppException("鐢熸垚缂磋垂鍗曚俊鎭け璐?");
/*     */     }
/*     */     
/* 119 */     send = new RootResponseDTO();
/* 120 */     for (int x = 0; x < details.length; x++) {
/*     */       
/* 122 */       String[] rets = details[x].split("\\|");
/* 123 */       detail = new DetailDTO();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 135 */       detail.setNOTICENO(String.valueOf(detail.getCHANNELNO()) + rets[1]);
/* 136 */       detail.setORIGINALNOTICENO(rets[1]);
/* 137 */       detail.setPAYER(rets[2]);
/* 138 */       detail.setPAYERSFZ(rets[3]);
/* 139 */       detail.setMAKEDATE(rets[4]);
/* 140 */       detail.setMAKETIME(rets[5]);
/* 141 */       detail.setTOTALMONEY(rets[6]);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 147 */       detail.setEXPIREDPAYDATE(rets[7]);
/* 148 */       detail.setEXPIREDPAYTIME(rets[8]);
/*     */ 
/*     */       
/* 151 */       detail.setFJ1(rets[9]);
/* 152 */       detail.setFJ2(rets[10]);
/* 153 */       detail.setFJ3(rets[11]);
/* 154 */       detail.setFJ4(rets[12]);
/* 155 */       detail.setFJ5((rets[13] == null) ? "" : rets[13]);
/* 156 */       detail.setFJCONTENT1(rets[14]);
/* 157 */       detail.setFJCONTENT2(rets[15]);
/* 158 */       detail.setFJCONTENT3((rets[16] == null) ? "" : rets[16]);
/* 159 */       detail.setFJCONTENT4((rets[17] == null) ? "" : rets[17]);
/* 160 */       detail.setFJCONTENT5((rets[18] == null) ? "" : rets[18]);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 166 */       ProjectDTO pro = detail
/* 167 */         .getPROJECT();
/* 168 */       pro.setCHARGESTANDARD(detail.getTOTALMONEY());
/* 169 */       pro.setCHMONEY(detail.getTOTALMONEY());
/* 170 */       pro.setCHITCODE(rets[19]);
/* 171 */       pro.setCHITNAME(rets[20]);
/* 172 */       pro.setBELONGCHITCODE(rets[19]);
/* 173 */       pro.setBELONGCHITNAME(rets[20]);
/*     */ 
/*     */       
/* 176 */       send.getRESPONSE().getRESULT().getDETAIL().add(detail);
/*     */     } 
/*     */ 
/*     */     
/* 180 */     return send;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public RootResponseDTO execGetAppPayInfo(String tradeid, GetAppPayInfoDTO params) throws AppException {
/* 186 */     RootResponseDTO ret = null;
/*     */     
/* 188 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 190 */     String return_msg = "";
/* 191 */     int return_ret = 0;
/* 192 */     String returninfo = "";
/*     */     try {
/* 194 */       CallableStatement proc = session
/* 195 */         .connection()
/* 196 */         .prepareCall(
/* 197 */           "{ call Sbp_Czjf_Interface_Sty_jx.p_Exec_Getapppayinfo(?,?,?,?,?,?,?,?) }");
/* 198 */       proc.setLong(1, Long.parseLong(tradeid));
/* 199 */       proc.setString(2, params.getNOTICENO());
/* 200 */       proc.setString(3, params.getCHANNELNO());
/* 201 */       proc.setString(4, params.getORIGINALNOTICENO());
/* 202 */       proc.setString(5, params.getYWCODE());
/* 203 */       proc.registerOutParameter(6, 12);
/* 204 */       proc.registerOutParameter(7, 4);
/* 205 */       proc.registerOutParameter(8, 12);
/* 206 */       proc.execute();
/* 207 */       return_ret = proc.getInt(7);
/* 208 */       return_msg = proc.getString(8);
/* 209 */       returninfo = proc.getString(6);
/* 210 */       if (proc != null) {
/* 211 */         proc.close();
/*     */       }
/*     */       
/* 214 */       if (return_ret < 0) {
/* 215 */         throw new AppException("楠岃瘉澶辫触锛? + return_msg);
/*     */       }
/* 217 */       if (returninfo != null) {
/* 218 */         ret = execGetAppPayInfos_Result(returninfo);
/*     */       } else {
/* 220 */         ret = new RootResponseDTO();
/*     */       } 
/*     */       
/* 223 */       if (return_ret == 1) {
/* 224 */         ret.getIS_SUCCESS().setCODE("01");
/* 225 */         ret.getIS_SUCCESS().setVALUE(return_msg);
/* 226 */       } else if (return_ret == 2) {
/* 227 */         ret.getIS_SUCCESS().setCODE("02");
/* 228 */         ret.getIS_SUCCESS().setVALUE(return_msg);
/* 229 */       } else if (return_ret == 3) {
/* 230 */         ret.getIS_SUCCESS().setCODE("03");
/* 231 */         ret.getIS_SUCCESS().setVALUE(return_msg);
/* 232 */       } else if (return_ret == 4) {
/* 233 */         ret.getIS_SUCCESS().setCODE("04");
/* 234 */         ret.getIS_SUCCESS().setVALUE(return_msg);
/* 235 */       } else if (return_ret == 5) {
/* 236 */         ret.getIS_SUCCESS().setCODE("05");
/* 237 */         ret.getIS_SUCCESS().setVALUE(return_msg);
/* 238 */       } else if (return_ret == 6) {
/* 239 */         ret.getIS_SUCCESS().setCODE("06");
/* 240 */         ret.getIS_SUCCESS().setVALUE(return_msg);
/* 241 */       } else if (return_ret == 7) {
/* 242 */         ret.getIS_SUCCESS().setCODE("07");
/* 243 */         ret.getIS_SUCCESS().setVALUE(return_msg);
/* 244 */       } else if (return_ret == 96) {
/* 245 */         ret.getIS_SUCCESS().setCODE("96");
/* 246 */         ret.getIS_SUCCESS().setVALUE(return_msg);
/* 247 */       } else if (return_ret == 97) {
/* 248 */         ret.getIS_SUCCESS().setCODE("97");
/* 249 */         ret.getIS_SUCCESS().setVALUE(return_msg);
/*     */       }
/*     */     
/* 252 */     } catch (SQLException e) {
/* 253 */       e.printStackTrace();
/* 254 */       throw new AppException("妫€鏌ョ即璐逛俊鎭彂鐢熷紓甯革紒");
/*     */     } 
/*     */     
/* 257 */     return ret;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RootResponseDTO execGetPayInfo(String tradeid, GetPayInfoDTO params) throws AppException {
/* 267 */     RootResponseDTO ret = null;
/* 268 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 270 */     String return_msg = "";
/* 271 */     int return_ret = 0;
/*     */     try {
/* 273 */       CallableStatement proc = session
/* 274 */         .connection()
/* 275 */         .prepareCall(
/* 276 */           "{ call Sbp_Czjf_Interface_Sty_jx.p_Exec_Getpay_Info(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) }");
/* 277 */       proc.setLong(1, Long.parseLong(tradeid));
/* 278 */       proc.setString(2, "00");
/* 279 */       proc.setString(3, "");
/* 280 */       proc.setString(4, params.getNOTICENO());
/* 281 */       proc.setString(5, params.getCHANNELNO());
/* 282 */       proc.setString(6, params.getORIGINALNOTICENO());
/* 283 */       proc.setString(7, params.getPAYLISTNO());
/* 284 */       proc.setString(8, params.getPAYNO());
/* 285 */       proc.setString(9, params.getCERTIFICATENO());
/* 286 */       proc.setString(10, params.getYWCODE());
/* 287 */       proc.setString(11, params.getTRADECODE());
/* 288 */       proc.setString(12, params.getTRADENAME());
/* 289 */       proc.setString(13, params.getWAYCODE());
/* 290 */       proc.setString(14, params.getWAYNAME());
/* 291 */       proc.setString(15, params.getTRADENO());
/* 292 */       proc.setString(16, params.getTRADEDATE());
/* 293 */       proc.setString(17, params.getCHECKCODE());
/* 294 */       proc.setString(18, params.getPAYMONEY());
/* 295 */       proc.setString(19, params.getPAYDATE());
/* 296 */       proc.setString(20, params.getPAYTIME());
/* 297 */       proc.registerOutParameter(21, 4);
/* 298 */       proc.registerOutParameter(22, 12);
/* 299 */       proc.execute();
/* 300 */       return_ret = proc.getInt(21);
/* 301 */       return_msg = proc.getString(22);
/* 302 */       if (proc != null) {
/* 303 */         proc.close();
/*     */       }
/* 305 */       if (return_ret != 0) {
/* 306 */         throw new AppException("楠岃瘉澶辫触锛? + return_msg);
/*     */       }
/* 308 */       ret = new RootResponseDTO();
/*     */     }
/* 310 */     catch (SQLException e) {
/* 311 */       e.printStackTrace();
/* 312 */       throw new AppException("妫€鏌ョ即璐逛俊鎭彂鐢熷紓甯革紒");
/*     */     } 
/* 314 */     return ret;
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
/*     */   public void doGetSearchPayInfo_After(RootResponseDTO recivedto, String tradeid) throws AppException {
/* 327 */     DetailDTO detail = recivedto
/* 328 */       .getRESPONSE().getRESULT().getDETAIL();
/* 329 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 331 */     String return_msg = "";
/* 332 */     int return_ret = 0;
/*     */     try {
/* 334 */       CallableStatement proc = session
/* 335 */         .connection()
/* 336 */         .prepareCall(
/* 337 */           "{ call Sbp_Czjf_Interface_Sty.p_Exec_Getpay_Info(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) }");
/* 338 */       proc.setLong(1, Long.parseLong(tradeid));
/* 339 */       proc.setString(2, "00");
/* 340 */       proc.setString(3, "");
/* 341 */       proc.setString(4, detail.getNOTICENO());
/* 342 */       proc.setString(5, detail.getCHANNELNO());
/* 343 */       proc.setString(6, detail.getORIGINALNOTICENO());
/* 344 */       proc.setString(7, detail.getPAYLISTNO());
/* 345 */       proc.setString(8, detail.getPAYNO());
/* 346 */       proc.setString(9, detail.getCERTIFICATENO());
/* 347 */       proc.setString(10, detail.getYWCODE());
/* 348 */       proc.setString(11, detail.getTRADECODE());
/* 349 */       proc.setString(12, detail.getTRADENAME());
/* 350 */       proc.setString(13, detail.getWAYCODE());
/* 351 */       proc.setString(14, detail.getWAYNAME());
/* 352 */       proc.setString(15, detail.getTRADENO());
/* 353 */       proc.setString(16, detail.getTRADEDATE());
/* 354 */       proc.setString(17, detail.getCHECKCODE());
/* 355 */       proc.setString(18, detail.getPAYMONEY());
/* 356 */       proc.setString(19, detail.getPAYDATE());
/* 357 */       proc.setString(20, detail.getPAYTIME());
/* 358 */       proc.registerOutParameter(21, 4);
/* 359 */       proc.registerOutParameter(22, 12);
/* 360 */       proc.execute();
/* 361 */       return_ret = proc.getInt(21);
/* 362 */       return_msg = proc.getString(22);
/* 363 */       if (proc != null) {
/* 364 */         proc.close();
/*     */       }
/* 366 */       if (return_ret != 0) {
/* 367 */         throw new AppException("楠岃瘉澶辫触锛? + return_msg);
/*     */       }
/* 369 */     } catch (SQLException e) {
/* 370 */       e.printStackTrace();
/* 371 */       throw new AppException("妫€鏌ョ即璐逛俊鎭彂鐢熷紓甯革紒");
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
/*     */   public void doSetReFundInfo_After(String aaz223, String tradeid) throws AppException {
/* 385 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 387 */     String return_msg = "";
/* 388 */     int return_ret = 0;
/*     */     try {
/* 390 */       CallableStatement proc = session
/* 391 */         .connection()
/* 392 */         .prepareCall(
/* 393 */           "{ call Sbp_Czjf_Interface_Sty.p_Exec_SetReFund_Info(?,?,?,?) }");
/* 394 */       proc.setLong(1, Long.parseLong(tradeid));
/* 395 */       proc.setString(2, aaz223);
/* 396 */       proc.registerOutParameter(3, 4);
/* 397 */       proc.registerOutParameter(4, 12);
/* 398 */       proc.execute();
/* 399 */       return_ret = proc.getInt(3);
/* 400 */       return_msg = proc.getString(4);
/* 401 */       if (proc != null) {
/* 402 */         proc.close();
/*     */       }
/* 404 */       if (return_ret != 0) {
/* 405 */         throw new AppException("楠岃瘉澶辫触锛? + return_msg);
/*     */       }
/* 407 */     } catch (SQLException e) {
/* 408 */       e.printStackTrace();
/* 409 */       throw new AppException("閫€娆撅紙鍐叉锛夊彂鐢熷紓甯革紒");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RootResponseDTO execGetReFundInfo(String tradeid, GetReFundInfoDTO params) throws AppException {
/* 418 */     RootResponseDTO ret = null;
/* 419 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 421 */     String return_msg = "";
/* 422 */     int return_ret = 0;
/*     */     try {
/* 424 */       CallableStatement proc = session
/* 425 */         .connection()
/* 426 */         .prepareCall(
/* 427 */           "{ call Sbp_Czjf_Interface_Sty_jx.p_Exec_GetReFund_Info(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) }");
/* 428 */       proc.setLong(1, Long.parseLong(tradeid));
/* 429 */       proc.setString(2, "00");
/* 430 */       proc.setString(3, "");
/* 431 */       proc.setString(4, params.getNOTICENO());
/* 432 */       proc.setString(5, params.getCHANNELNO());
/* 433 */       proc.setString(6, params.getORIGINALNOTICENO());
/* 434 */       proc.setString(7, params.getPAYLISTNO());
/* 435 */       proc.setString(8, params.getPAYNO());
/* 436 */       proc.setString(9, params.getCERTIFICATENO());
/* 437 */       proc.setString(10, params.getYWCODE());
/* 438 */       proc.setString(11, params.getTRADECODE());
/* 439 */       proc.setString(12, params.getTRADENAME());
/* 440 */       proc.setString(13, params.getWAYCODE());
/* 441 */       proc.setString(14, params.getWAYNAME());
/* 442 */       proc.setString(15, params.getTRADENO());
/* 443 */       proc.setString(16, params.getTRADEDATE());
/* 444 */       proc.setString(17, params.getCHECKCODE());
/* 445 */       proc.setString(18, params.getPAYMONEY());
/* 446 */       proc.setString(19, params.getPAYDATE());
/* 447 */       proc.setString(20, params.getPAYTIME());
/* 448 */       proc.registerOutParameter(21, 4);
/* 449 */       proc.registerOutParameter(22, 12);
/* 450 */       proc.execute();
/* 451 */       return_ret = proc.getInt(21);
/* 452 */       return_msg = proc.getString(22);
/* 453 */       if (proc != null) {
/* 454 */         proc.close();
/*     */       }
/* 456 */       if (return_ret != 0) {
/* 457 */         throw new AppException("楠岃瘉澶辫触锛? + return_msg);
/*     */       }
/* 459 */       ret = new RootResponseDTO();
/*     */     }
/* 461 */     catch (SQLException e) {
/* 462 */       e.printStackTrace();
/* 463 */       throw new AppException("鍏呮浜ゆ槗鍙戠敓寮傚父锛?);
/*     */     } 
/* 465 */     return ret;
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
/*     */   public void afterUploadPCFile(String batchno, String appdate) throws AppException {
/* 477 */     HBSession session = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 480 */     String return_msg = "";
/* 481 */     int return_ret = 0;
/*     */     try {
/* 483 */       CallableStatement proc = session
/* 484 */         .connection()
/* 485 */         .prepareCall(
/* 486 */           "{ call Sbp_Czjf_Interface_Pl.p_After_Sendpcdate(?,?,?,?) }");
/* 487 */       proc.setString(1, batchno);
/* 488 */       proc.setString(2, appdate);
/* 489 */       proc.registerOutParameter(3, 4);
/* 490 */       proc.registerOutParameter(4, 12);
/* 491 */       proc.execute();
/* 492 */       return_ret = proc.getInt(3);
/* 493 */       return_msg = proc.getString(4);
/* 494 */       if (proc != null) {
/* 495 */         proc.close();
/*     */       }
/* 497 */     } catch (SQLException e) {
/* 498 */       throw new AppException("鏇存柊鏁版嵁搴撶姸鎬佽繃绋嬪彂鐢熷紓甯革紒");
/*     */     } 
/* 500 */     if (return_ret != 0) {
/* 501 */       throw new AppException("鏇存柊鏁版嵁搴撶姸鎬佸け璐?" + return_msg);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void afterSendNotice(String tradeid, String batchno) throws AppException {
/* 510 */     HBSession session = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 513 */     String return_msg = "";
/* 514 */     int return_ret = 0;
/*     */     try {
/* 516 */       CallableStatement proc = session
/* 517 */         .connection()
/* 518 */         .prepareCall(
/* 519 */           "{ call Sbp_Czjf_Interface_Pl.p_After_Sendnotice(?,?,?,?) }");
/* 520 */       proc.setLong(1, Long.parseLong(tradeid));
/* 521 */       proc.setString(2, batchno);
/* 522 */       proc.registerOutParameter(3, 4);
/* 523 */       proc.registerOutParameter(4, 12);
/* 524 */       proc.execute();
/* 525 */       return_ret = proc.getInt(3);
/* 526 */       return_msg = proc.getString(4);
/* 527 */       if (proc != null) {
/* 528 */         proc.close();
/*     */       }
/* 530 */     } catch (SQLException e) {
/* 531 */       throw new AppException("鏇存柊鏁版嵁搴撶姸鎬佽繃绋嬪彂鐢熷紓甯革紒");
/*     */     } 
/* 533 */     if (return_ret != 0) {
/* 534 */       throw new AppException("鏇存柊鏁版嵁搴撶姸鎬佸け璐?" + return_msg);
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
/*     */   public void afterReceiveFile(String tradeid, String batchno, String funname) throws AppException {
/* 552 */     HBSession session = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 555 */     String return_msg = "";
/* 556 */     int return_ret = 0;
/*     */     try {
/* 558 */       CallableStatement proc = session
/* 559 */         .connection()
/* 560 */         .prepareCall(
/* 561 */           "{ call Sbp_Czjf_Interface_Pl.p_Exec_Receiveinfos(?,?,?,?,?) }");
/* 562 */       proc.setLong(1, Long.parseLong(tradeid));
/* 563 */       proc.setString(2, batchno);
/* 564 */       proc.setString(3, funname);
/* 565 */       proc.registerOutParameter(4, 4);
/* 566 */       proc.registerOutParameter(5, 12);
/* 567 */       proc.execute();
/* 568 */       return_ret = proc.getInt(4);
/* 569 */       return_msg = proc.getString(5);
/* 570 */       if (proc != null) {
/* 571 */         proc.close();
/*     */       }
/* 573 */     } catch (SQLException e) {
/* 574 */       throw new AppException("鏇存柊鏁版嵁搴撶姸鎬佽繃绋嬪彂鐢熷紓甯革紒");
/*     */     } 
/* 576 */     if (return_ret != 0)
/* 577 */       throw new AppException("鏇存柊鏁版嵁搴撶姸鎬佸け璐?" + return_msg); 
/*     */   }
/*     */   
/*     */   public void afterReceiveSingleAccountFile(String tradeid) {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\CZCollecttionDBUtil.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
