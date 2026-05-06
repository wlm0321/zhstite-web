/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.injuryreg;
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
/*     */ public class InjuryRegActionForm
/*     */   extends ActionFormSupport
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private String aac001;
/*     */   private String aaz001;
/*     */   private String alc027;
/*     */   private String alc020;
/*     */   private String alc020s;
/*     */   private String alc020m;
/*     */   private String alc020y;
/*     */   private String alc026;
/*     */   private String alc019;
/*     */   private String alc019y;
/*     */   private String alc019m;
/*     */   private String alc019s;
/*     */   private String ala023;
/*     */   private String aca111;
/*     */   private String ala028;
/*     */   private String elc010;
/*     */   private String alc021;
/*     */   private String alc022;
/*     */   private String alc042;
/*     */   private String alc043;
/*     */   private String alc044;
/*     */   private String alc046;
/*     */   private String alc047;
/*     */   private String ala017;
/*     */   private String ala029;
/*     */   private Long alc048;
/*     */   private String elc011;
/*     */   private String elc022;
/*     */   private String ala015;
/*     */   private String alc011;
/*     */   private String alc030;
/*     */   private String alc031;
/*     */   private String ala016;
/*     */   private String alc052;
/*     */   private String ala019;
/*     */   private String ala040;
/*     */   private String alc035;
/*     */   private String elz001;
/*     */   private String alc034;
/*     */   private String alc060;
/*     */   private String elc012;
/*     */   private String elz002;
/*     */   private String elc013;
/*     */   private String aac113;
/*     */   private Long alc054;
/*     */   private String alc055;
/*     */   private String alc059;
/*     */   private String alc062;
/*     */   private String alc063;
/*     */   private String alc040;
/*     */   private String alc040y;
/*     */   private String alc040m;
/*     */   private String alc040s;
/*     */   private String aae013;
/*     */   private String elc054;
/*     */   private String alc180;
/*     */   private String alc181;
/*     */   private String alc182;
/*     */   private String alc183;
/*     */   private String elc080;
/*     */   private String elc401;
/*     */   private String elc402;
/*     */   private String elc403;
/*     */   private String elc404;
/*     */   private String elc201;
/*     */   private String elc202;
/*     */   private String elc203;
/*     */   private String aae008gr;
/*     */   private String aae009gr;
/*     */   private String aae010gr;
/*     */   private String aae008dw;
/*     */   private String aae009dw;
/*     */   private String aae010dw;
/*     */   private String elc204;
/*     */   private String aae007s;
/*     */   private String aae006s;
/*     */   private String eac101s;
/*     */   private String messagecontents;
/*     */   private String sendflag;
/*     */   private String addressee;
/*     */   
/*     */   public String getAae007s() {
/* 143 */     return this.aae007s;
/*     */   }
/*     */   
/*     */   public void setAae007s(String aae007s) {
/* 147 */     this.aae007s = aae007s;
/*     */   }
/*     */   
/*     */   public String getAae006s() {
/* 151 */     return this.aae006s;
/*     */   }
/*     */   
/*     */   public void setAae006s(String aae006s) {
/* 155 */     this.aae006s = aae006s;
/*     */   }
/*     */   
/*     */   public String getEac101s() {
/* 159 */     return this.eac101s;
/*     */   }
/*     */   
/*     */   public void setEac101s(String eac101s) {
/* 163 */     this.eac101s = eac101s;
/*     */   }
/*     */   
/*     */   public String getMessagecontents() {
/* 167 */     return this.messagecontents;
/*     */   }
/*     */   
/*     */   public void setMessagecontents(String messagecontents) {
/* 171 */     this.messagecontents = messagecontents;
/*     */   }
/*     */   
/*     */   public String getSendflag() {
/* 175 */     return this.sendflag;
/*     */   }
/*     */   
/*     */   public void setSendflag(String sendflag) {
/* 179 */     this.sendflag = sendflag;
/*     */   }
/*     */   
/*     */   public String getElc204() {
/* 183 */     return this.elc204;
/*     */   }
/*     */   
/*     */   public void setElc204(String elc204) {
/* 187 */     this.elc204 = elc204;
/*     */   }
/*     */   
/*     */   public String getAae008gr() {
/* 191 */     return this.aae008gr;
/*     */   }
/*     */   
/*     */   public void setAae008gr(String aae008gr) {
/* 195 */     this.aae008gr = aae008gr;
/*     */   }
/*     */   
/*     */   public String getAae009gr() {
/* 199 */     return this.aae009gr;
/*     */   }
/*     */   
/*     */   public void setAae009gr(String aae009gr) {
/* 203 */     this.aae009gr = aae009gr;
/*     */   }
/*     */   
/*     */   public String getAae010gr() {
/* 207 */     return this.aae010gr;
/*     */   }
/*     */   
/*     */   public void setAae010gr(String aae010gr) {
/* 211 */     this.aae010gr = aae010gr;
/*     */   }
/*     */   
/*     */   public String getAae008dw() {
/* 215 */     return this.aae008dw;
/*     */   }
/*     */   
/*     */   public void setAae008dw(String aae008dw) {
/* 219 */     this.aae008dw = aae008dw;
/*     */   }
/*     */   
/*     */   public String getAae009dw() {
/* 223 */     return this.aae009dw;
/*     */   }
/*     */   
/*     */   public void setAae009dw(String aae009dw) {
/* 227 */     this.aae009dw = aae009dw;
/*     */   }
/*     */   
/*     */   public String getAae010dw() {
/* 231 */     return this.aae010dw;
/*     */   }
/*     */   
/*     */   public void setAae010dw(String aae010dw) {
/* 235 */     this.aae010dw = aae010dw;
/*     */   }
/*     */   
/*     */   public String getElc080() {
/* 239 */     return this.elc080;
/*     */   }
/*     */   
/*     */   public void setElc080(String elc080) {
/* 243 */     this.elc080 = elc080;
/*     */   }
/*     */   
/*     */   public String getAlc180() {
/* 247 */     return this.alc180;
/*     */   }
/*     */   
/*     */   public void setAlc180(String alc180) {
/* 251 */     this.alc180 = alc180;
/*     */   }
/*     */   
/*     */   public String getAlc181() {
/* 255 */     return this.alc181;
/*     */   }
/*     */   
/*     */   public void setAlc181(String alc181) {
/* 259 */     this.alc181 = alc181;
/*     */   }
/*     */   
/*     */   public String getAlc182() {
/* 263 */     return this.alc182;
/*     */   }
/*     */   
/*     */   public void setAlc182(String alc182) {
/* 267 */     this.alc182 = alc182;
/*     */   }
/*     */   
/*     */   public String getAlc183() {
/* 271 */     return this.alc183;
/*     */   }
/*     */   
/*     */   public void setAlc183(String alc183) {
/* 275 */     this.alc183 = alc183;
/*     */   }
/*     */   
/*     */   public String getElc054() {
/* 279 */     return this.elc054;
/*     */   }
/*     */   
/*     */   public void setElc054(String elc054) {
/* 283 */     this.elc054 = elc054;
/*     */   }
/*     */   
/*     */   public String getAac001() {
/* 287 */     return this.aac001;
/*     */   }
/*     */   
/*     */   public void setAac001(String aac001) {
/* 291 */     this.aac001 = aac001;
/*     */   }
/*     */   
/*     */   public String getAaz001() {
/* 295 */     return this.aaz001;
/*     */   }
/*     */   
/*     */   public void setAaz001(String aaz001) {
/* 299 */     this.aaz001 = aaz001;
/*     */   }
/*     */   
/*     */   public String getAlc027() {
/* 303 */     return this.alc027;
/*     */   }
/*     */   
/*     */   public void setAlc027(String alc027) {
/* 307 */     this.alc027 = alc027;
/*     */   }
/*     */   
/*     */   public String getAlc020() {
/* 311 */     return this.alc020;
/*     */   }
/*     */   
/*     */   public void setAlc020(String alc020) {
/* 315 */     this.alc020 = alc020;
/*     */   }
/*     */   
/*     */   public String getAlc026() {
/* 319 */     return this.alc026;
/*     */   }
/*     */   
/*     */   public void setAlc026(String alc026) {
/* 323 */     this.alc026 = alc026;
/*     */   }
/*     */   
/*     */   public String getElc010() {
/* 327 */     return this.elc010;
/*     */   }
/*     */   
/*     */   public void setElc010(String elc010) {
/* 331 */     this.elc010 = elc010;
/*     */   }
/*     */   
/*     */   public String getAlc021() {
/* 335 */     return this.alc021;
/*     */   }
/*     */   
/*     */   public void setAlc021(String alc021) {
/* 339 */     this.alc021 = alc021;
/*     */   }
/*     */   
/*     */   public String getAlc022() {
/* 343 */     return this.alc022;
/*     */   }
/*     */   
/*     */   public void setAlc022(String alc022) {
/* 347 */     this.alc022 = alc022;
/*     */   }
/*     */   
/*     */   public String getElc011() {
/* 351 */     return this.elc011;
/*     */   }
/*     */   
/*     */   public void setElc011(String elc011) {
/* 355 */     this.elc011 = elc011;
/*     */   }
/*     */   
/*     */   public String getAla015() {
/* 359 */     return this.ala015;
/*     */   }
/*     */   
/*     */   public void setAla015(String ala015) {
/* 363 */     this.ala015 = ala015;
/*     */   }
/*     */   
/*     */   public String getAlc011() {
/* 367 */     return this.alc011;
/*     */   }
/*     */   
/*     */   public void setAlc011(String alc011) {
/* 371 */     this.alc011 = alc011;
/*     */   }
/*     */   
/*     */   public String getAlc030() {
/* 375 */     return this.alc030;
/*     */   }
/*     */   
/*     */   public void setAlc030(String alc030) {
/* 379 */     this.alc030 = alc030;
/*     */   }
/*     */   
/*     */   public String getAlc031() {
/* 383 */     return this.alc031;
/*     */   }
/*     */   
/*     */   public void setAlc031(String alc031) {
/* 387 */     this.alc031 = alc031;
/*     */   }
/*     */   
/*     */   public String getAla040() {
/* 391 */     return this.ala040;
/*     */   }
/*     */   
/*     */   public void setAla040(String ala040) {
/* 395 */     this.ala040 = ala040;
/*     */   }
/*     */   
/*     */   public String getAlc035() {
/* 399 */     return this.alc035;
/*     */   }
/*     */   
/*     */   public void setAlc035(String alc035) {
/* 403 */     this.alc035 = alc035;
/*     */   }
/*     */   
/*     */   public String getElz001() {
/* 407 */     return this.elz001;
/*     */   }
/*     */   
/*     */   public void setElz001(String elz001) {
/* 411 */     this.elz001 = elz001;
/*     */   }
/*     */   
/*     */   public String getAlc034() {
/* 415 */     return this.alc034;
/*     */   }
/*     */   
/*     */   public void setAlc034(String alc034) {
/* 419 */     this.alc034 = alc034;
/*     */   }
/*     */   
/*     */   public String getAlc060() {
/* 423 */     return this.alc060;
/*     */   }
/*     */   
/*     */   public void setAlc060(String alc060) {
/* 427 */     this.alc060 = alc060;
/*     */   }
/*     */   
/*     */   public String getElc012() {
/* 431 */     return this.elc012;
/*     */   }
/*     */   
/*     */   public void setElc012(String elc012) {
/* 435 */     this.elc012 = elc012;
/*     */   }
/*     */   
/*     */   public String getElz002() {
/* 439 */     return this.elz002;
/*     */   }
/*     */   
/*     */   public void setElz002(String elz002) {
/* 443 */     this.elz002 = elz002;
/*     */   }
/*     */   
/*     */   public String getElc013() {
/* 447 */     return this.elc013;
/*     */   }
/*     */   
/*     */   public void setElc013(String elc013) {
/* 451 */     this.elc013 = elc013;
/*     */   }
/*     */   
/*     */   public String getAlc040() {
/* 455 */     return this.alc040;
/*     */   }
/*     */   
/*     */   public void setAlc040(String alc040) {
/* 459 */     this.alc040 = alc040;
/*     */   }
/*     */   
/*     */   public String getAae013() {
/* 463 */     return this.aae013;
/*     */   }
/*     */   
/*     */   public void setAae013(String aae013) {
/* 467 */     this.aae013 = aae013;
/*     */   }
/*     */   
/*     */   public String getElc022() {
/* 471 */     return this.elc022;
/*     */   }
/*     */   
/*     */   public void setElc022(String elc022) {
/* 475 */     this.elc022 = elc022;
/*     */   }
/*     */   
/*     */   public String getAlc019() {
/* 479 */     return this.alc019;
/*     */   }
/*     */   
/*     */   public void setAlc019(String alc019) {
/* 483 */     this.alc019 = alc019;
/*     */   }
/*     */   
/*     */   public String getAla023() {
/* 487 */     return this.ala023;
/*     */   }
/*     */   
/*     */   public void setAla023(String ala023) {
/* 491 */     this.ala023 = ala023;
/*     */   }
/*     */   
/*     */   public String getAca111() {
/* 495 */     return this.aca111;
/*     */   }
/*     */   
/*     */   public void setAca111(String aca111) {
/* 499 */     this.aca111 = aca111;
/*     */   }
/*     */   
/*     */   public String getAla028() {
/* 503 */     return this.ala028;
/*     */   }
/*     */   
/*     */   public void setAla028(String ala028) {
/* 507 */     this.ala028 = ala028;
/*     */   }
/*     */   
/*     */   public String getAlc042() {
/* 511 */     return this.alc042;
/*     */   }
/*     */   
/*     */   public void setAlc042(String alc042) {
/* 515 */     this.alc042 = alc042;
/*     */   }
/*     */   
/*     */   public String getAlc043() {
/* 519 */     return this.alc043;
/*     */   }
/*     */   
/*     */   public void setAlc043(String alc043) {
/* 523 */     this.alc043 = alc043;
/*     */   }
/*     */   
/*     */   public String getAlc044() {
/* 527 */     return this.alc044;
/*     */   }
/*     */   
/*     */   public void setAlc044(String alc044) {
/* 531 */     this.alc044 = alc044;
/*     */   }
/*     */   
/*     */   public String getAlc046() {
/* 535 */     return this.alc046;
/*     */   }
/*     */   
/*     */   public void setAlc046(String alc046) {
/* 539 */     this.alc046 = alc046;
/*     */   }
/*     */   
/*     */   public String getAlc047() {
/* 543 */     return this.alc047;
/*     */   }
/*     */   
/*     */   public void setAlc047(String alc047) {
/* 547 */     this.alc047 = alc047;
/*     */   }
/*     */   
/*     */   public String getAla017() {
/* 551 */     return this.ala017;
/*     */   }
/*     */   
/*     */   public void setAla017(String ala017) {
/* 555 */     this.ala017 = ala017;
/*     */   }
/*     */   
/*     */   public String getAla029() {
/* 559 */     return this.ala029;
/*     */   }
/*     */   
/*     */   public void setAla029(String ala029) {
/* 563 */     this.ala029 = ala029;
/*     */   }
/*     */   
/*     */   public Long getAlc048() {
/* 567 */     return this.alc048;
/*     */   }
/*     */   
/*     */   public void setAlc048(Long alc048) {
/* 571 */     this.alc048 = alc048;
/*     */   }
/*     */   
/*     */   public String getAla016() {
/* 575 */     return this.ala016;
/*     */   }
/*     */   
/*     */   public void setAla016(String ala016) {
/* 579 */     this.ala016 = ala016;
/*     */   }
/*     */   
/*     */   public String getAlc052() {
/* 583 */     return this.alc052;
/*     */   }
/*     */   
/*     */   public void setAlc052(String alc052) {
/* 587 */     this.alc052 = alc052;
/*     */   }
/*     */   
/*     */   public String getAla019() {
/* 591 */     return this.ala019;
/*     */   }
/*     */   
/*     */   public void setAla019(String ala019) {
/* 595 */     this.ala019 = ala019;
/*     */   }
/*     */   
/*     */   public String getAac113() {
/* 599 */     return this.aac113;
/*     */   }
/*     */   
/*     */   public void setAac113(String aac113) {
/* 603 */     this.aac113 = aac113;
/*     */   }
/*     */   
/*     */   public Long getAlc054() {
/* 607 */     return this.alc054;
/*     */   }
/*     */   
/*     */   public void setAlc054(Long alc054) {
/* 611 */     this.alc054 = alc054;
/*     */   }
/*     */   
/*     */   public String getAlc055() {
/* 615 */     return this.alc055;
/*     */   }
/*     */   
/*     */   public void setAlc055(String alc055) {
/* 619 */     this.alc055 = alc055;
/*     */   }
/*     */   
/*     */   public String getAlc059() {
/* 623 */     return this.alc059;
/*     */   }
/*     */   
/*     */   public void setAlc059(String alc059) {
/* 627 */     this.alc059 = alc059;
/*     */   }
/*     */   
/*     */   public String getAlc062() {
/* 631 */     return this.alc062;
/*     */   }
/*     */   
/*     */   public void setAlc062(String alc062) {
/* 635 */     this.alc062 = alc062;
/*     */   }
/*     */   
/*     */   public String getAlc063() {
/* 639 */     return this.alc063;
/*     */   }
/*     */   
/*     */   public void setAlc063(String alc063) {
/* 643 */     this.alc063 = alc063;
/*     */   }
/*     */   
/*     */   public String getAlc020s() {
/* 647 */     return this.alc020s;
/*     */   }
/*     */   
/*     */   public void setAlc020s(String alc020s) {
/* 651 */     this.alc020s = alc020s;
/*     */   }
/*     */   
/*     */   public String getAlc020m() {
/* 655 */     return this.alc020m;
/*     */   }
/*     */   
/*     */   public void setAlc020m(String alc020m) {
/* 659 */     this.alc020m = alc020m;
/*     */   }
/*     */   
/*     */   public String getAlc020y() {
/* 663 */     return this.alc020y;
/*     */   }
/*     */   
/*     */   public void setAlc020y(String alc020y) {
/* 667 */     this.alc020y = alc020y;
/*     */   }
/*     */   
/*     */   public String getAlc019y() {
/* 671 */     return this.alc019y;
/*     */   }
/*     */   
/*     */   public void setAlc019y(String alc019y) {
/* 675 */     this.alc019y = alc019y;
/*     */   }
/*     */   
/*     */   public String getAlc019m() {
/* 679 */     return this.alc019m;
/*     */   }
/*     */   
/*     */   public void setAlc019m(String alc019m) {
/* 683 */     this.alc019m = alc019m;
/*     */   }
/*     */   
/*     */   public String getAlc019s() {
/* 687 */     return this.alc019s;
/*     */   }
/*     */   
/*     */   public void setAlc019s(String alc019s) {
/* 691 */     this.alc019s = alc019s;
/*     */   }
/*     */   
/*     */   public String getAlc040y() {
/* 695 */     return this.alc040y;
/*     */   }
/*     */   
/*     */   public void setAlc040y(String alc040y) {
/* 699 */     this.alc040y = alc040y;
/*     */   }
/*     */   
/*     */   public String getAlc040m() {
/* 703 */     return this.alc040m;
/*     */   }
/*     */   
/*     */   public void setAlc040m(String alc040m) {
/* 707 */     this.alc040m = alc040m;
/*     */   }
/*     */   
/*     */   public String getAlc040s() {
/* 711 */     return this.alc040s;
/*     */   }
/*     */   
/*     */   public void setAlc040s(String alc040s) {
/* 715 */     this.alc040s = alc040s;
/*     */   }
/*     */   
/*     */   public String getElc401() {
/* 719 */     return this.elc401;
/*     */   }
/*     */   
/*     */   public void setElc401(String elc401) {
/* 723 */     this.elc401 = elc401;
/*     */   }
/*     */   
/*     */   public String getElc402() {
/* 727 */     return this.elc402;
/*     */   }
/*     */   
/*     */   public void setElc402(String elc402) {
/* 731 */     this.elc402 = elc402;
/*     */   }
/*     */   
/*     */   public String getElc403() {
/* 735 */     return this.elc403;
/*     */   }
/*     */   
/*     */   public void setElc403(String elc403) {
/* 739 */     this.elc403 = elc403;
/*     */   }
/*     */   
/*     */   public String getElc404() {
/* 743 */     return this.elc404;
/*     */   }
/*     */   
/*     */   public void setElc404(String elc404) {
/* 747 */     this.elc404 = elc404;
/*     */   }
/*     */   
/*     */   public String getElc201() {
/* 751 */     return this.elc201;
/*     */   }
/*     */   
/*     */   public void setElc201(String elc201) {
/* 755 */     this.elc201 = elc201;
/*     */   }
/*     */   
/*     */   public String getElc202() {
/* 759 */     return this.elc202;
/*     */   }
/*     */   
/*     */   public void setElc202(String elc202) {
/* 763 */     this.elc202 = elc202;
/*     */   }
/*     */   
/*     */   public String getElc203() {
/* 767 */     return this.elc203;
/*     */   }
/*     */   
/*     */   public void setElc203(String elc203) {
/* 771 */     this.elc203 = elc203;
/*     */   }
/*     */   
/*     */   public String getAddressee() {
/* 775 */     return this.addressee;
/*     */   }
/*     */   
/*     */   public void setAddressee(String addressee) {
/* 779 */     this.addressee = addressee;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\injuryreg\InjuryRegActionForm.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
