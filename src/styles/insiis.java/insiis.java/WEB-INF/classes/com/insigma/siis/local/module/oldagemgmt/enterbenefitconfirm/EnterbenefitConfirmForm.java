/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.enterbenefitconfirm;
/*     */ 
/*     */ import com.insigma.odin.framework.ActionFormSupport;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EnterbenefitConfirmForm
/*     */   extends ActionFormSupport
/*     */ {
/*     */   private String params;
/*     */   private Long aaz308;
/*     */   private Long aaz002;
/*     */   private Long aae002;
/*     */   private Long aac001;
/*     */   private Long aaz159;
/*     */   private Long aae199;
/*     */   private String aae140;
/*     */   private String aic161;
/*     */   private String aic162;
/*     */   private String eie001;
/*     */   private String eie002;
/*     */   private String eae032;
/*     */   private String eae033;
/*     */   private Long eae007;
/*     */   private Long eae008;
/*     */   private String akc021;
/*     */   private Long aae200;
/*     */   private Long aae201;
/*     */   private Long eae027;
/*     */   private String aaa154;
/*     */   private String aac054;
/*     */   private String aaa152;
/*     */   private Long aac022;
/*     */   private Long aae203;
/*     */   private String aac019;
/*     */   private Long eac065;
/*     */   private Long aae204;
/*     */   private Long ekc002;
/*     */   private Double aic164;
/*     */   private Double aic165;
/*     */   private Double eic009;
/*     */   private Double aic166;
/*     */   private Double aic167;
/*     */   private String aac021;
/*     */   private String eac048;
/*     */   private String eae028;
/*     */   private String eic010;
/*     */   private Long eac062;
/*     */   private Double eac063;
/*     */   private String aae013;
/*     */   private String eae035;
/*     */   private String eac113;
/*     */   private String aac014;
/*     */   private String aac015;
/*     */   private String aac020;
/*     */   private String eac115;
/*     */   private Long eic016;
/*     */   private Double eic017;
/*     */   private String aac012;
/*     */   private Long aae030;
/*     */   private Long aae031;
/*     */   private String eic019;
/*     */   private Long eic020;
/*     */   private Long eic022;
/*     */   private String eic024;
/*     */   private String eic025;
/*     */   private String eic026;
/*     */   private Long eic027;
/*     */   private String aic334s;
/*     */   private Long aaz001;
/*     */   private String aae145;
/*     */   private String aae008;
/*     */   private String aae010;
/*     */   private String eaz049;
/*     */   private String aae009;
/*     */   private String eac014;
/*     */   private String eac015;
/*     */   private String eac016;
/*     */   private String aae005;
/*     */   private String aae006;
/*     */   private String aae007;
/*     */   private String eab009;
/*     */   private String eab030;
/*     */   private String eic035;
/*     */   private String eic036;
/*     */   private String iaa1data;
/*     */   private String gridresultData;
/*     */   private String eic071;
/*     */   private String eic072;
/*     */   private Long eac304;
/*     */   private Double eic112;
/*     */   
/*     */   public Double getEic112() {
/* 175 */     return this.eic112;
/*     */   }
/*     */   
/*     */   public void setEic112(Double eic112) {
/* 179 */     this.eic112 = eic112;
/*     */   }
/*     */   
/*     */   public Long getEac304() {
/* 183 */     return this.eac304;
/*     */   }
/*     */   
/*     */   public void setEac304(Long eac304) {
/* 187 */     this.eac304 = eac304;
/*     */   }
/*     */   
/*     */   public String getEic071() {
/* 191 */     return this.eic071;
/*     */   }
/*     */   
/*     */   public void setEic071(String eic071) {
/* 195 */     this.eic071 = eic071;
/*     */   }
/*     */   
/*     */   public String getEic072() {
/* 199 */     return this.eic072;
/*     */   }
/*     */   
/*     */   public void setEic072(String eic072) {
/* 203 */     this.eic072 = eic072;
/*     */   }
/*     */   
/*     */   public String getEac115() {
/* 207 */     return this.eac115;
/*     */   }
/*     */   
/*     */   public void setEac115(String eac115) {
/* 211 */     this.eac115 = eac115;
/*     */   }
/*     */   
/*     */   public String getEac113() {
/* 215 */     return this.eac113;
/*     */   }
/*     */   
/*     */   public void setEac113(String eac113) {
/* 219 */     this.eac113 = eac113;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEae035() {
/* 225 */     return this.eae035;
/*     */   }
/*     */   
/*     */   public void setEae035(String eae035) {
/* 229 */     this.eae035 = eae035;
/*     */   }
/*     */   
/*     */   public String getEae032() {
/* 233 */     return this.eae032;
/*     */   }
/*     */   
/*     */   public void setEae032(String eae032) {
/* 237 */     this.eae032 = eae032;
/*     */   }
/*     */   
/*     */   public String getEae033() {
/* 241 */     return this.eae033;
/*     */   }
/*     */   
/*     */   public void setEae033(String eae033) {
/* 245 */     this.eae033 = eae033;
/*     */   }
/*     */   
/*     */   public String getParams() {
/* 249 */     return this.params;
/*     */   }
/*     */   
/*     */   public void setParams(String params) {
/* 253 */     this.params = params;
/*     */   }
/*     */   
/*     */   public String getEae028() {
/* 257 */     return this.eae028;
/*     */   }
/*     */   
/*     */   public void setEae028(String eae028) {
/* 261 */     this.eae028 = eae028;
/*     */   }
/*     */   
/*     */   public Long getEae027() {
/* 265 */     return this.eae027;
/*     */   }
/*     */   
/*     */   public void setEae027(Long eae027) {
/* 269 */     this.eae027 = eae027;
/*     */   }
/*     */   
/*     */   public String getEie002() {
/* 273 */     return this.eie002;
/*     */   }
/*     */   
/*     */   public void setEie002(String eie002) {
/* 277 */     this.eie002 = eie002;
/*     */   }
/*     */   
/*     */   public String getEie001() {
/* 281 */     return this.eie001;
/*     */   }
/*     */   
/*     */   public void setEie001(String eie001) {
/* 285 */     this.eie001 = eie001;
/*     */   }
/*     */   
/*     */   public String getAae006() {
/* 289 */     return this.aae006;
/*     */   }
/*     */   
/*     */   public void setAae006(String aae006) {
/* 293 */     this.aae006 = aae006;
/*     */   }
/*     */   
/*     */   public String getEaz049() {
/* 297 */     return this.eaz049;
/*     */   }
/*     */   
/*     */   public void setEaz049(String eaz049) {
/* 301 */     this.eaz049 = eaz049;
/*     */   }
/*     */   
/*     */   public String getAae009() {
/* 305 */     return this.aae009;
/*     */   }
/*     */   
/*     */   public void setAae009(String aae009) {
/* 309 */     this.aae009 = aae009;
/*     */   }
/*     */   
/*     */   public String getAae005() {
/* 313 */     return this.aae005;
/*     */   }
/*     */   
/*     */   public void setAae005(String aae005) {
/* 317 */     this.aae005 = aae005;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEic024() {
/* 323 */     return this.eic024;
/*     */   }
/*     */   
/*     */   public void setEic024(String eic024) {
/* 327 */     this.eic024 = eic024;
/*     */   }
/*     */   
/*     */   public String getEic025() {
/* 331 */     return this.eic025;
/*     */   }
/*     */   
/*     */   public void setEic025(String eic025) {
/* 335 */     this.eic025 = eic025;
/*     */   }
/*     */   
/*     */   public String getEic026() {
/* 339 */     return this.eic026;
/*     */   }
/*     */   
/*     */   public void setEic026(String eic026) {
/* 343 */     this.eic026 = eic026;
/*     */   }
/*     */   
/*     */   public Long getEic027() {
/* 347 */     return this.eic027;
/*     */   }
/*     */   
/*     */   public void setEic027(Long eic027) {
/* 351 */     this.eic027 = eic027;
/*     */   }
/*     */   
/*     */   public String getAae007() {
/* 355 */     return this.aae007;
/*     */   }
/*     */   
/*     */   public void setAae007(String aae007) {
/* 359 */     this.aae007 = aae007;
/*     */   }
/*     */   
/*     */   public String getEab009() {
/* 363 */     return this.eab009;
/*     */   }
/*     */   
/*     */   public void setEab009(String eab009) {
/* 367 */     this.eab009 = eab009;
/*     */   }
/*     */   
/*     */   public String getEab030() {
/* 371 */     return this.eab030;
/*     */   }
/*     */   
/*     */   public void setEab030(String eab030) {
/* 375 */     this.eab030 = eab030;
/*     */   }
/*     */   
/*     */   public String getIaa1data() {
/* 379 */     return this.iaa1data;
/*     */   }
/*     */   
/*     */   public void setIaa1data(String iaa1data) {
/* 383 */     this.iaa1data = iaa1data;
/*     */   }
/*     */   
/*     */   public Long getAaz308() {
/* 387 */     return this.aaz308;
/*     */   }
/*     */   
/*     */   public void setAaz308(Long aaz308) {
/* 391 */     this.aaz308 = aaz308;
/*     */   }
/*     */   
/*     */   public Long getAaz002() {
/* 395 */     return this.aaz002;
/*     */   }
/*     */   
/*     */   public void setAaz002(Long aaz002) {
/* 399 */     this.aaz002 = aaz002;
/*     */   }
/*     */   
/*     */   public Long getAae002() {
/* 403 */     return this.aae002;
/*     */   }
/*     */   
/*     */   public void setAae002(Long aae002) {
/* 407 */     this.aae002 = aae002;
/*     */   }
/*     */   
/*     */   public Long getAac001() {
/* 411 */     return this.aac001;
/*     */   }
/*     */   
/*     */   public void setAac001(Long aac001) {
/* 415 */     this.aac001 = aac001;
/*     */   }
/*     */   
/*     */   public Long getAaz159() {
/* 419 */     return this.aaz159;
/*     */   }
/*     */   
/*     */   public void setAaz159(Long aaz159) {
/* 423 */     this.aaz159 = aaz159;
/*     */   }
/*     */   
/*     */   public Long getAae199() {
/* 427 */     return this.aae199;
/*     */   }
/*     */   
/*     */   public void setAae199(Long aae199) {
/* 431 */     this.aae199 = aae199;
/*     */   }
/*     */   
/*     */   public String getAae140() {
/* 435 */     return this.aae140;
/*     */   }
/*     */   
/*     */   public void setAae140(String aae140) {
/* 439 */     this.aae140 = aae140;
/*     */   }
/*     */   
/*     */   public String getAic161() {
/* 443 */     return this.aic161;
/*     */   }
/*     */   
/*     */   public void setAic161(String aic161) {
/* 447 */     this.aic161 = aic161;
/*     */   }
/*     */   
/*     */   public String getAic162() {
/* 451 */     return this.aic162;
/*     */   }
/*     */   
/*     */   public void setAic162(String aic162) {
/* 455 */     this.aic162 = aic162;
/*     */   }
/*     */   
/*     */   public Long getEae007() {
/* 459 */     return this.eae007;
/*     */   }
/*     */   
/*     */   public void setEae007(Long eae007) {
/* 463 */     this.eae007 = eae007;
/*     */   }
/*     */   
/*     */   public Long getEae008() {
/* 467 */     return this.eae008;
/*     */   }
/*     */   
/*     */   public void setEae008(Long eae008) {
/* 471 */     this.eae008 = eae008;
/*     */   }
/*     */   
/*     */   public String getAkc021() {
/* 475 */     return this.akc021;
/*     */   }
/*     */   
/*     */   public void setAkc021(String akc021) {
/* 479 */     this.akc021 = akc021;
/*     */   }
/*     */   
/*     */   public Long getAae200() {
/* 483 */     return this.aae200;
/*     */   }
/*     */   
/*     */   public void setAae200(Long aae200) {
/* 487 */     this.aae200 = aae200;
/*     */   }
/*     */   
/*     */   public Long getAae201() {
/* 491 */     return this.aae201;
/*     */   }
/*     */   
/*     */   public void setAae201(Long aae201) {
/* 495 */     this.aae201 = aae201;
/*     */   }
/*     */   
/*     */   public Long getAae203() {
/* 499 */     return this.aae203;
/*     */   }
/*     */   
/*     */   public void setAae203(Long aae203) {
/* 503 */     this.aae203 = aae203;
/*     */   }
/*     */   
/*     */   public Long getAae204() {
/* 507 */     return this.aae204;
/*     */   }
/*     */   
/*     */   public void setAae204(Long aae204) {
/* 511 */     this.aae204 = aae204;
/*     */   }
/*     */   
/*     */   public Long getEkc002() {
/* 515 */     return this.ekc002;
/*     */   }
/*     */   
/*     */   public void setEkc002(Long ekc002) {
/* 519 */     this.ekc002 = ekc002;
/*     */   }
/*     */   
/*     */   public Double getAic164() {
/* 523 */     return this.aic164;
/*     */   }
/*     */   
/*     */   public void setAic164(Double aic164) {
/* 527 */     this.aic164 = aic164;
/*     */   }
/*     */   
/*     */   public Double getAic165() {
/* 531 */     return this.aic165;
/*     */   }
/*     */   
/*     */   public void setAic165(Double aic165) {
/* 535 */     this.aic165 = aic165;
/*     */   }
/*     */   
/*     */   public Double getEic009() {
/* 539 */     return this.eic009;
/*     */   }
/*     */   
/*     */   public void setEic009(Double eic009) {
/* 543 */     this.eic009 = eic009;
/*     */   }
/*     */   
/*     */   public Double getAic166() {
/* 547 */     return this.aic166;
/*     */   }
/*     */   
/*     */   public void setAic166(Double aic166) {
/* 551 */     this.aic166 = aic166;
/*     */   }
/*     */   
/*     */   public Double getAic167() {
/* 555 */     return this.aic167;
/*     */   }
/*     */   
/*     */   public void setAic167(Double aic167) {
/* 559 */     this.aic167 = aic167;
/*     */   }
/*     */   
/*     */   public String getAac021() {
/* 563 */     return this.aac021;
/*     */   }
/*     */   
/*     */   public void setAac021(String aac021) {
/* 567 */     this.aac021 = aac021;
/*     */   }
/*     */   
/*     */   public String getEac048() {
/* 571 */     return this.eac048;
/*     */   }
/*     */   
/*     */   public void setEac048(String eac048) {
/* 575 */     this.eac048 = eac048;
/*     */   }
/*     */   
/*     */   public String getEic010() {
/* 579 */     return this.eic010;
/*     */   }
/*     */   
/*     */   public void setEic010(String eic010) {
/* 583 */     this.eic010 = eic010;
/*     */   }
/*     */   
/*     */   public Long getEac062() {
/* 587 */     return this.eac062;
/*     */   }
/*     */   
/*     */   public void setEac062(Long eac062) {
/* 591 */     this.eac062 = eac062;
/*     */   }
/*     */   
/*     */   public Double getEac063() {
/* 595 */     return this.eac063;
/*     */   }
/*     */   
/*     */   public void setEac063(Double eac063) {
/* 599 */     this.eac063 = eac063;
/*     */   }
/*     */   
/*     */   public String getAae145() {
/* 603 */     return this.aae145;
/*     */   }
/*     */   
/*     */   public void setAae145(String aae145) {
/* 607 */     this.aae145 = aae145;
/*     */   }
/*     */   
/*     */   public String getAae008() {
/* 611 */     return this.aae008;
/*     */   }
/*     */   
/*     */   public void setAae008(String aae008) {
/* 615 */     this.aae008 = aae008;
/*     */   }
/*     */   
/*     */   public String getAae010() {
/* 619 */     return this.aae010;
/*     */   }
/*     */   
/*     */   public void setAae010(String aae010) {
/* 623 */     this.aae010 = aae010;
/*     */   }
/*     */   
/*     */   public String getEac014() {
/* 627 */     return this.eac014;
/*     */   }
/*     */   
/*     */   public void setEac014(String eac014) {
/* 631 */     this.eac014 = eac014;
/*     */   }
/*     */   
/*     */   public String getEac015() {
/* 635 */     return this.eac015;
/*     */   }
/*     */   
/*     */   public void setEac015(String eac015) {
/* 639 */     this.eac015 = eac015;
/*     */   }
/*     */   
/*     */   public String getEac016() {
/* 643 */     return this.eac016;
/*     */   }
/*     */   
/*     */   public void setEac016(String eac016) {
/* 647 */     this.eac016 = eac016;
/*     */   }
/*     */   
/*     */   public String getAae013() {
/* 651 */     return this.aae013;
/*     */   }
/*     */   
/*     */   public void setAae013(String aae013) {
/* 655 */     this.aae013 = aae013;
/*     */   }
/*     */   
/*     */   public Long getAaz001() {
/* 659 */     return this.aaz001;
/*     */   }
/*     */   
/*     */   public void setAaz001(Long aaz001) {
/* 663 */     this.aaz001 = aaz001;
/*     */   }
/*     */   
/*     */   public String getGridresultData() {
/* 667 */     return this.gridresultData;
/*     */   }
/*     */   
/*     */   public void setGridresultData(String gridresultData) {
/* 671 */     this.gridresultData = gridresultData;
/*     */   }
/*     */   
/*     */   public String getAaa154() {
/* 675 */     return this.aaa154;
/*     */   }
/*     */   
/*     */   public void setAaa154(String aaa154) {
/* 679 */     this.aaa154 = aaa154;
/*     */   }
/*     */   
/*     */   public String getAaa152() {
/* 683 */     return this.aaa152;
/*     */   }
/*     */   
/*     */   public void setAaa152(String aaa152) {
/* 687 */     this.aaa152 = aaa152;
/*     */   }
/*     */   
/*     */   public String getAac019() {
/* 691 */     return this.aac019;
/*     */   }
/*     */   
/*     */   public void setAac019(String aac019) {
/* 695 */     this.aac019 = aac019;
/*     */   }
/*     */   
/*     */   public String getAac054() {
/* 699 */     return this.aac054;
/*     */   }
/*     */   
/*     */   public void setAac054(String aac054) {
/* 703 */     this.aac054 = aac054;
/*     */   }
/*     */   
/*     */   public Long getAac022() {
/* 707 */     return this.aac022;
/*     */   }
/*     */   
/*     */   public void setAac022(Long aac022) {
/* 711 */     this.aac022 = aac022;
/*     */   }
/*     */   
/*     */   public Long getEac065() {
/* 715 */     return this.eac065;
/*     */   }
/*     */   
/*     */   public void setEac065(Long eac065) {
/* 719 */     this.eac065 = eac065;
/*     */   }
/*     */   
/*     */   public String getAac014() {
/* 723 */     return this.aac014;
/*     */   }
/*     */   
/*     */   public void setAac014(String aac014) {
/* 727 */     this.aac014 = aac014;
/*     */   }
/*     */   
/*     */   public String getAac015() {
/* 731 */     return this.aac015;
/*     */   }
/*     */   
/*     */   public void setAac015(String aac015) {
/* 735 */     this.aac015 = aac015;
/*     */   }
/*     */   
/*     */   public String getAac020() {
/* 739 */     return this.aac020;
/*     */   }
/*     */   
/*     */   public void setAac020(String aac020) {
/* 743 */     this.aac020 = aac020;
/*     */   }
/*     */   
/*     */   public Long getEic016() {
/* 747 */     return this.eic016;
/*     */   }
/*     */   
/*     */   public void setEic016(Long eic016) {
/* 751 */     this.eic016 = eic016;
/*     */   }
/*     */   
/*     */   public Double getEic017() {
/* 755 */     return this.eic017;
/*     */   }
/*     */   
/*     */   public void setEic017(Double eic017) {
/* 759 */     this.eic017 = eic017;
/*     */   }
/*     */   
/*     */   public String getAac012() {
/* 763 */     return this.aac012;
/*     */   }
/*     */   
/*     */   public void setAac012(String aac012) {
/* 767 */     this.aac012 = aac012;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEic019() {
/* 773 */     return this.eic019;
/*     */   }
/*     */   
/*     */   public void setEic019(String eic019) {
/* 777 */     this.eic019 = eic019;
/*     */   }
/*     */   
/*     */   public Long getEic020() {
/* 781 */     return this.eic020;
/*     */   }
/*     */   
/*     */   public void setEic020(Long eic020) {
/* 785 */     this.eic020 = eic020;
/*     */   }
/*     */   
/*     */   public Long getEic022() {
/* 789 */     return this.eic022;
/*     */   }
/*     */   
/*     */   public void setEic022(Long eic022) {
/* 793 */     this.eic022 = eic022;
/*     */   }
/*     */   
/*     */   public Long getAae030() {
/* 797 */     return this.aae030;
/*     */   }
/*     */   
/*     */   public void setAae030(Long aae030) {
/* 801 */     this.aae030 = aae030;
/*     */   }
/*     */   
/*     */   public Long getAae031() {
/* 805 */     return this.aae031;
/*     */   }
/*     */   
/*     */   public void setAae031(Long aae031) {
/* 809 */     this.aae031 = aae031;
/*     */   }
/*     */   
/*     */   public String getAic334s() {
/* 813 */     return this.aic334s;
/*     */   }
/*     */   
/*     */   public void setAic334s(String aic334s) {
/* 817 */     this.aic334s = aic334s;
/*     */   }
/*     */   
/*     */   public String getEic035() {
/* 821 */     return this.eic035;
/*     */   }
/*     */   
/*     */   public void setEic035(String eic035) {
/* 825 */     this.eic035 = eic035;
/*     */   }
/*     */   
/*     */   public String getEic036() {
/* 829 */     return this.eic036;
/*     */   }
/*     */   
/*     */   public void setEic036(String eic036) {
/* 833 */     this.eic036 = eic036;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\enterbenefitconfirm\EnterbenefitConfirmForm.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
