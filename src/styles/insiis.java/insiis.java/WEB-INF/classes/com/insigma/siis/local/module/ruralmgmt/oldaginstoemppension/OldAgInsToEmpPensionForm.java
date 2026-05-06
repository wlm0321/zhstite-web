/*     */ package WEB.com.insigma.siis.local.module.ruralmgmt.oldaginstoemppension;
/*     */ 
/*     */ import com.insigma.odin.framework.ActionFormSupport;
/*     */ import java.util.Date;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OldAgInsToEmpPensionForm
/*     */   extends ActionFormSupport
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private String enc110;
/*     */   private Long aac001;
/*     */   private Long eac061;
/*     */   private String eac060;
/*     */   private Long aaz001;
/*     */   private Long aaz159;
/*     */   private Double eac046;
/*     */   private Double eac046S;
/*     */   private String aae145;
/*     */   private Long aae002s;
/*     */   private String aae008;
/*     */   private String aae010;
/*     */   private String eaz049;
/*     */   private String aae009;
/*     */   private String eac014;
/*     */   private String eac015;
/*     */   private String eac016;
/*     */   private String eae021;
/*     */   private String aae133;
/*     */   private String aae136;
/*     */   private String aae013;
/*     */   private String saveData;
/*     */   private Long aaz308;
/*     */   private Long aaz002;
/*     */   private Long aae002;
/*     */   private Date aic162;
/*     */   private Long aae042;
/*     */   private String eac059;
/*     */   private String eae046;
/*     */   private Double aae058;
/*     */   private Double pay;
/*     */   private String eac157;
/*     */   private Long month;
/*     */   private String aac013;
/*     */   private Long aa;
/*     */   private Long ead001;
/*     */   private Long bb;
/*     */   private Double cc;
/*     */   private Long eae007;
/*     */   private Double aic165;
/*     */   private Double elc001;
/*     */   private Double elc002;
/*     */   private Double eic009;
/*     */   private Long eac062;
/*     */   private Double eac063;
/*     */   private Long aaz159s;
/*     */   private Double aic167;
/*     */   private String eab009;
/*     */   private String eab030;
/*     */   private String aab301;
/*     */   private String aac009;
/*     */   private String aab001;
/*     */   private String aab004;
/*     */   private Double eac046_1;
/*     */   private String enc010;
/*     */   private String enc001;
/*     */   private String eae003;
/*     */   private Long flag1;
/*     */   private Double eic005;
/*     */   private Double eic006;
/*     */   private String aae140;
/*     */   private Double eac046bak;
/*     */   private String gridData;
/*     */   private String eaa022;
/*     */   private Long flag_zdbj;
/*     */   
/*     */   public Long getFlag_zdbj() {
/* 171 */     return this.flag_zdbj;
/*     */   }
/*     */   public void setFlag_zdbj(Long flag_zdbj) {
/* 174 */     this.flag_zdbj = flag_zdbj;
/*     */   }
/*     */   public String getEaa022() {
/* 177 */     return this.eaa022;
/*     */   }
/*     */   public void setEaa022(String eaa022) {
/* 180 */     this.eaa022 = eaa022;
/*     */   }
/*     */   public String getEnc110() {
/* 183 */     return this.enc110;
/*     */   }
/*     */   public void setEnc110(String enc110) {
/* 186 */     this.enc110 = enc110;
/*     */   }
/*     */   public Long getAac001() {
/* 189 */     return this.aac001;
/*     */   }
/*     */   public void setAac001(Long aac001) {
/* 192 */     this.aac001 = aac001;
/*     */   }
/*     */   public Long getEac061() {
/* 195 */     return this.eac061;
/*     */   }
/*     */   public void setEac061(Long eac061) {
/* 198 */     this.eac061 = eac061;
/*     */   }
/*     */   public String getEac060() {
/* 201 */     return this.eac060;
/*     */   }
/*     */   public void setEac060(String eac060) {
/* 204 */     this.eac060 = eac060;
/*     */   }
/*     */   public Long getAaz001() {
/* 207 */     return this.aaz001;
/*     */   }
/*     */   public void setAaz001(Long aaz001) {
/* 210 */     this.aaz001 = aaz001;
/*     */   }
/*     */   public Long getAaz159() {
/* 213 */     return this.aaz159;
/*     */   }
/*     */   public void setAaz159(Long aaz159) {
/* 216 */     this.aaz159 = aaz159;
/*     */   }
/*     */   public Double getEac046() {
/* 219 */     return this.eac046;
/*     */   }
/*     */   public void setEac046(Double eac046) {
/* 222 */     this.eac046 = eac046;
/*     */   }
/*     */   public Double getEac046S() {
/* 225 */     return this.eac046S;
/*     */   }
/*     */   public void setEac046S(Double eac046S) {
/* 228 */     this.eac046S = eac046S;
/*     */   }
/*     */   public String getAae145() {
/* 231 */     return this.aae145;
/*     */   }
/*     */   public void setAae145(String aae145) {
/* 234 */     this.aae145 = aae145;
/*     */   }
/*     */   public Long getAae002s() {
/* 237 */     return this.aae002s;
/*     */   }
/*     */   public void setAae002s(Long aae002s) {
/* 240 */     this.aae002s = aae002s;
/*     */   }
/*     */   public String getAae008() {
/* 243 */     return this.aae008;
/*     */   }
/*     */   public void setAae008(String aae008) {
/* 246 */     this.aae008 = aae008;
/*     */   }
/*     */   public String getAae010() {
/* 249 */     return this.aae010;
/*     */   }
/*     */   public void setAae010(String aae010) {
/* 252 */     this.aae010 = aae010;
/*     */   }
/*     */   public String getEaz049() {
/* 255 */     return this.eaz049;
/*     */   }
/*     */   public void setEaz049(String eaz049) {
/* 258 */     this.eaz049 = eaz049;
/*     */   }
/*     */   public String getAae009() {
/* 261 */     return this.aae009;
/*     */   }
/*     */   public void setAae009(String aae009) {
/* 264 */     this.aae009 = aae009;
/*     */   }
/*     */   public String getEac014() {
/* 267 */     return this.eac014;
/*     */   }
/*     */   public void setEac014(String eac014) {
/* 270 */     this.eac014 = eac014;
/*     */   }
/*     */   public String getEac015() {
/* 273 */     return this.eac015;
/*     */   }
/*     */   public void setEac015(String eac015) {
/* 276 */     this.eac015 = eac015;
/*     */   }
/*     */   public String getEac016() {
/* 279 */     return this.eac016;
/*     */   }
/*     */   public void setEac016(String eac016) {
/* 282 */     this.eac016 = eac016;
/*     */   }
/*     */   public String getEae021() {
/* 285 */     return this.eae021;
/*     */   }
/*     */   public void setEae021(String eae021) {
/* 288 */     this.eae021 = eae021;
/*     */   }
/*     */   public String getAae133() {
/* 291 */     return this.aae133;
/*     */   }
/*     */   public void setAae133(String aae133) {
/* 294 */     this.aae133 = aae133;
/*     */   }
/*     */   public String getAae136() {
/* 297 */     return this.aae136;
/*     */   }
/*     */   public void setAae136(String aae136) {
/* 300 */     this.aae136 = aae136;
/*     */   }
/*     */   public String getAae013() {
/* 303 */     return this.aae013;
/*     */   }
/*     */   public void setAae013(String aae013) {
/* 306 */     this.aae013 = aae013;
/*     */   }
/*     */   public String getSaveData() {
/* 309 */     return this.saveData;
/*     */   }
/*     */   public void setSaveData(String saveData) {
/* 312 */     this.saveData = saveData;
/*     */   }
/*     */   public Long getAaz308() {
/* 315 */     return this.aaz308;
/*     */   }
/*     */   public void setAaz308(Long aaz308) {
/* 318 */     this.aaz308 = aaz308;
/*     */   }
/*     */   public Long getAaz002() {
/* 321 */     return this.aaz002;
/*     */   }
/*     */   public void setAaz002(Long aaz002) {
/* 324 */     this.aaz002 = aaz002;
/*     */   }
/*     */   public Long getAae002() {
/* 327 */     return this.aae002;
/*     */   }
/*     */   public void setAae002(Long aae002) {
/* 330 */     this.aae002 = aae002;
/*     */   }
/*     */   public Date getAic162() {
/* 333 */     return this.aic162;
/*     */   }
/*     */   public void setAic162(Date aic162) {
/* 336 */     this.aic162 = aic162;
/*     */   }
/*     */   public Long getAae042() {
/* 339 */     return this.aae042;
/*     */   }
/*     */   public void setAae042(Long aae042) {
/* 342 */     this.aae042 = aae042;
/*     */   }
/*     */   public String getEac059() {
/* 345 */     return this.eac059;
/*     */   }
/*     */   public void setEac059(String eac059) {
/* 348 */     this.eac059 = eac059;
/*     */   }
/*     */   public String getEae046() {
/* 351 */     return this.eae046;
/*     */   }
/*     */   public void setEae046(String eae046) {
/* 354 */     this.eae046 = eae046;
/*     */   }
/*     */   public Double getAae058() {
/* 357 */     return this.aae058;
/*     */   }
/*     */   public void setAae058(Double aae058) {
/* 360 */     this.aae058 = aae058;
/*     */   }
/*     */   public Double getPay() {
/* 363 */     return this.pay;
/*     */   }
/*     */   public void setPay(Double pay) {
/* 366 */     this.pay = pay;
/*     */   }
/*     */   public String getEac157() {
/* 369 */     return this.eac157;
/*     */   }
/*     */   public void setEac157(String eac157) {
/* 372 */     this.eac157 = eac157;
/*     */   }
/*     */   public Long getMonth() {
/* 375 */     return this.month;
/*     */   }
/*     */   public void setMonth(Long month) {
/* 378 */     this.month = month;
/*     */   }
/*     */   public String getAac013() {
/* 381 */     return this.aac013;
/*     */   }
/*     */   public void setAac013(String aac013) {
/* 384 */     this.aac013 = aac013;
/*     */   }
/*     */   public Long getAa() {
/* 387 */     return this.aa;
/*     */   }
/*     */   public void setAa(Long aa) {
/* 390 */     this.aa = aa;
/*     */   }
/*     */   public Long getEad001() {
/* 393 */     return this.ead001;
/*     */   }
/*     */   public void setEad001(Long ead001) {
/* 396 */     this.ead001 = ead001;
/*     */   }
/*     */   public Long getBb() {
/* 399 */     return this.bb;
/*     */   }
/*     */   public void setBb(Long bb) {
/* 402 */     this.bb = bb;
/*     */   }
/*     */   public Double getCc() {
/* 405 */     return this.cc;
/*     */   }
/*     */   public void setCc(Double cc) {
/* 408 */     this.cc = cc;
/*     */   }
/*     */   public Long getEae007() {
/* 411 */     return this.eae007;
/*     */   }
/*     */   public void setEae007(Long eae007) {
/* 414 */     this.eae007 = eae007;
/*     */   }
/*     */   public Double getAic165() {
/* 417 */     return this.aic165;
/*     */   }
/*     */   public void setAic165(Double aic165) {
/* 420 */     this.aic165 = aic165;
/*     */   }
/*     */   public Double getElc001() {
/* 423 */     return this.elc001;
/*     */   }
/*     */   public void setElc001(Double elc001) {
/* 426 */     this.elc001 = elc001;
/*     */   }
/*     */   public Double getElc002() {
/* 429 */     return this.elc002;
/*     */   }
/*     */   public void setElc002(Double elc002) {
/* 432 */     this.elc002 = elc002;
/*     */   }
/*     */   public Double getEic009() {
/* 435 */     return this.eic009;
/*     */   }
/*     */   public void setEic009(Double eic009) {
/* 438 */     this.eic009 = eic009;
/*     */   }
/*     */   public Long getEac062() {
/* 441 */     return this.eac062;
/*     */   }
/*     */   public void setEac062(Long eac062) {
/* 444 */     this.eac062 = eac062;
/*     */   }
/*     */   public Double getEac063() {
/* 447 */     return this.eac063;
/*     */   }
/*     */   public void setEac063(Double eac063) {
/* 450 */     this.eac063 = eac063;
/*     */   }
/*     */   public Long getAaz159s() {
/* 453 */     return this.aaz159s;
/*     */   }
/*     */   public void setAaz159s(Long aaz159s) {
/* 456 */     this.aaz159s = aaz159s;
/*     */   }
/*     */   public Double getAic167() {
/* 459 */     return this.aic167;
/*     */   }
/*     */   public void setAic167(Double aic167) {
/* 462 */     this.aic167 = aic167;
/*     */   }
/*     */   public String getEab009() {
/* 465 */     return this.eab009;
/*     */   }
/*     */   public void setEab009(String eab009) {
/* 468 */     this.eab009 = eab009;
/*     */   }
/*     */   public String getEab030() {
/* 471 */     return this.eab030;
/*     */   }
/*     */   public void setEab030(String eab030) {
/* 474 */     this.eab030 = eab030;
/*     */   }
/*     */   public String getAab301() {
/* 477 */     return this.aab301;
/*     */   }
/*     */   public void setAab301(String aab301) {
/* 480 */     this.aab301 = aab301;
/*     */   }
/*     */   public String getAac009() {
/* 483 */     return this.aac009;
/*     */   }
/*     */   public void setAac009(String aac009) {
/* 486 */     this.aac009 = aac009;
/*     */   }
/*     */   public String getAab001() {
/* 489 */     return this.aab001;
/*     */   }
/*     */   public void setAab001(String aab001) {
/* 492 */     this.aab001 = aab001;
/*     */   }
/*     */   public String getAab004() {
/* 495 */     return this.aab004;
/*     */   }
/*     */   public void setAab004(String aab004) {
/* 498 */     this.aab004 = aab004;
/*     */   }
/*     */   public Double getEac046_1() {
/* 501 */     return this.eac046_1;
/*     */   }
/*     */   public void setEac046_1(Double eac046_1) {
/* 504 */     this.eac046_1 = eac046_1;
/*     */   }
/*     */   public String getEnc010() {
/* 507 */     return this.enc010;
/*     */   }
/*     */   public void setEnc010(String enc010) {
/* 510 */     this.enc010 = enc010;
/*     */   }
/*     */   public String getEnc001() {
/* 513 */     return this.enc001;
/*     */   }
/*     */   public void setEnc001(String enc001) {
/* 516 */     this.enc001 = enc001;
/*     */   }
/*     */   public String getEae003() {
/* 519 */     return this.eae003;
/*     */   }
/*     */   public void setEae003(String eae003) {
/* 522 */     this.eae003 = eae003;
/*     */   }
/*     */   public Long getFlag1() {
/* 525 */     return this.flag1;
/*     */   }
/*     */   public void setFlag1(Long flag1) {
/* 528 */     this.flag1 = flag1;
/*     */   }
/*     */   public Double getEic005() {
/* 531 */     return this.eic005;
/*     */   }
/*     */   public void setEic005(Double eic005) {
/* 534 */     this.eic005 = eic005;
/*     */   }
/*     */   public Double getEic006() {
/* 537 */     return this.eic006;
/*     */   }
/*     */   public void setEic006(Double eic006) {
/* 540 */     this.eic006 = eic006;
/*     */   }
/*     */   public String getAae140() {
/* 543 */     return this.aae140;
/*     */   }
/*     */   public void setAae140(String aae140) {
/* 546 */     this.aae140 = aae140;
/*     */   }
/*     */   public Double getEac046bak() {
/* 549 */     return this.eac046bak;
/*     */   }
/*     */   public void setEac046bak(Double eac046bak) {
/* 552 */     this.eac046bak = eac046bak;
/*     */   }
/*     */   public String getGridData() {
/* 555 */     return this.gridData;
/*     */   }
/*     */   public void setGridData(String gridData) {
/* 558 */     this.gridData = gridData;
/*     */   }
/*     */   public static long getSerialVersionUID() {
/* 561 */     return 1L;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\oldaginstoemppension\OldAgInsToEmpPensionForm.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
