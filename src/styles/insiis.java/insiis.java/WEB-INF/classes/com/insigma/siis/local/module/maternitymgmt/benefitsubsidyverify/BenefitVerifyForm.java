/*     */ package WEB.com.insigma.siis.local.module.maternitymgmt.benefitsubsidyverify;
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
/*     */ public class BenefitVerifyForm
/*     */   extends ActionFormSupport
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private String eaz008;
/*     */   private String eaz012;
/*     */   private String eaz009;
/*     */   private Long aaz216;
/*     */   private String eaz011;
/*     */   private String eac001;
/*     */   private String aac003;
/*     */   private String aac004;
/*     */   private String akc021;
/*     */   private String aae044;
/*     */   private Long aae030;
/*     */   private Long aae031;
/*     */   private int eke052;
/*     */   private Double akc264;
/*     */   private Double eke060;
/*     */   private Double ake051;
/*     */   private Double ake039;
/*     */   private Long aaz107;
/*     */   private Long ake010;
/*     */   private String ake024;
/*     */   private Double ekf006;
/*     */   private String ekz003;
/*     */   private Double eke074;
/*     */   private String flag;
/*     */   private String gridData;
/*     */   private String grid1Data;
/*     */   private String grid2Data;
/*     */   private String grid3Data;
/*     */   private Long aaz213;
/*     */   private Long aaz210;
/*     */   private Long aaz217;
/*     */   private Long aaz218;
/*     */   private String akb020;
/*     */   private Long aaz159;
/*     */   private Long aac001;
/*     */   private Long aaz231;
/*     */   private String ake005;
/*     */   private String ake006;
/*     */   private String aka063;
/*     */   private String aka065;
/*     */   private String ekz007;
/*     */   private String ake003;
/*     */   private String aka070;
/*     */   private String aka067;
/*     */   private String aka074;
/*     */   private Double aka068;
/*     */   private Long akc226;
/*     */   private Double aae019;
/*     */   private Double zfbl;
/*     */   private Double zffy;
/*     */   private Double jkzfbl;
/*     */   private Double jkzffy;
/*     */   private Double aka069;
/*     */   private Double akc228;
/*     */   private Double eke006;
/*     */   private Double eke008;
/*     */   private Double akc268;
/*     */   private Double eke022;
/*     */   private Double eke024;
/*     */   private Double eke023;
/*     */   private Long eke010;
/*     */   private Long ake007;
/*     */   private String aae013;
/*     */   private Long aaz308;
/*     */   private Long aaz002;
/*     */   private Long aaz212;
/*     */   private String aae140;
/*     */   private String aka075;
/*     */   private Long aaz105;
/*     */   private Long aaz215;
/*     */   private Long aae227;
/*     */   private String akc269;
/*     */   private Double akc265;
/*     */   private String eke036;
/*     */   private String aae011;
/*     */   private Date aae036;
/*     */   private String aae016;
/*     */   private String aae014;
/*     */   private Date aae015;
/*     */   private Long eke057;
/*     */   
/*     */   public String getEac001() {
/* 155 */     return this.eac001;
/*     */   }
/*     */   public void setEac001(String eac001) {
/* 158 */     this.eac001 = eac001;
/*     */   }
/*     */   public String getAac003() {
/* 161 */     return this.aac003;
/*     */   }
/*     */   public void setAac003(String aac003) {
/* 164 */     this.aac003 = aac003;
/*     */   }
/*     */   public Double getEke074() {
/* 167 */     return this.eke074;
/*     */   }
/*     */   public void setEke074(Double eke074) {
/* 170 */     this.eke074 = eke074;
/*     */   }
/*     */   public String getGrid2Data() {
/* 173 */     return this.grid2Data;
/*     */   }
/*     */   public void setGrid2Data(String grid2Data) {
/* 176 */     this.grid2Data = grid2Data;
/*     */   }
/*     */   public String getGrid3Data() {
/* 179 */     return this.grid3Data;
/*     */   }
/*     */   public void setGrid3Data(String grid3Data) {
/* 182 */     this.grid3Data = grid3Data;
/*     */   }
/*     */   public Long getAaz213() {
/* 185 */     return this.aaz213;
/*     */   }
/*     */   public void setAaz213(Long aaz213) {
/* 188 */     this.aaz213 = aaz213;
/*     */   }
/*     */   public Long getAaz210() {
/* 191 */     return this.aaz210;
/*     */   }
/*     */   public void setAaz210(Long aaz210) {
/* 194 */     this.aaz210 = aaz210;
/*     */   }
/*     */   public Long getAaz217() {
/* 197 */     return this.aaz217;
/*     */   }
/*     */   public void setAaz217(Long aaz217) {
/* 200 */     this.aaz217 = aaz217;
/*     */   }
/*     */   public Long getAaz218() {
/* 203 */     return this.aaz218;
/*     */   }
/*     */   public void setAaz218(Long aaz218) {
/* 206 */     this.aaz218 = aaz218;
/*     */   }
/*     */   public String getAkb020() {
/* 209 */     return this.akb020;
/*     */   }
/*     */   public void setAkb020(String akb020) {
/* 212 */     this.akb020 = akb020;
/*     */   }
/*     */   public Long getAaz159() {
/* 215 */     return this.aaz159;
/*     */   }
/*     */   public void setAaz159(Long aaz159) {
/* 218 */     this.aaz159 = aaz159;
/*     */   }
/*     */   public Long getAac001() {
/* 221 */     return this.aac001;
/*     */   }
/*     */   public void setAac001(Long aac001) {
/* 224 */     this.aac001 = aac001;
/*     */   }
/*     */   public Long getAaz231() {
/* 227 */     return this.aaz231;
/*     */   }
/*     */   public void setAaz231(Long aaz231) {
/* 230 */     this.aaz231 = aaz231;
/*     */   }
/*     */   public String getAke005() {
/* 233 */     return this.ake005;
/*     */   }
/*     */   public void setAke005(String ake005) {
/* 236 */     this.ake005 = ake005;
/*     */   }
/*     */   public String getAke006() {
/* 239 */     return this.ake006;
/*     */   }
/*     */   public void setAke006(String ake006) {
/* 242 */     this.ake006 = ake006;
/*     */   }
/*     */   public String getAka063() {
/* 245 */     return this.aka063;
/*     */   }
/*     */   public void setAka063(String aka063) {
/* 248 */     this.aka063 = aka063;
/*     */   }
/*     */   public String getAka065() {
/* 251 */     return this.aka065;
/*     */   }
/*     */   public void setAka065(String aka065) {
/* 254 */     this.aka065 = aka065;
/*     */   }
/*     */   public String getEkz007() {
/* 257 */     return this.ekz007;
/*     */   }
/*     */   public void setEkz007(String ekz007) {
/* 260 */     this.ekz007 = ekz007;
/*     */   }
/*     */   public String getAke003() {
/* 263 */     return this.ake003;
/*     */   }
/*     */   public void setAke003(String ake003) {
/* 266 */     this.ake003 = ake003;
/*     */   }
/*     */   public String getAka070() {
/* 269 */     return this.aka070;
/*     */   }
/*     */   public void setAka070(String aka070) {
/* 272 */     this.aka070 = aka070;
/*     */   }
/*     */   public String getAka067() {
/* 275 */     return this.aka067;
/*     */   }
/*     */   public void setAka067(String aka067) {
/* 278 */     this.aka067 = aka067;
/*     */   }
/*     */   public String getAka074() {
/* 281 */     return this.aka074;
/*     */   }
/*     */   public void setAka074(String aka074) {
/* 284 */     this.aka074 = aka074;
/*     */   }
/*     */   public Double getAka068() {
/* 287 */     return this.aka068;
/*     */   }
/*     */   public void setAka068(Double aka068) {
/* 290 */     this.aka068 = aka068;
/*     */   }
/*     */   public Long getAkc226() {
/* 293 */     return this.akc226;
/*     */   }
/*     */   public void setAkc226(Long akc226) {
/* 296 */     this.akc226 = akc226;
/*     */   }
/*     */   public Double getAae019() {
/* 299 */     return this.aae019;
/*     */   }
/*     */   public void setAae019(Double aae019) {
/* 302 */     this.aae019 = aae019;
/*     */   }
/*     */   public Double getZfbl() {
/* 305 */     return this.zfbl;
/*     */   }
/*     */   public void setZfbl(Double zfbl) {
/* 308 */     this.zfbl = zfbl;
/*     */   }
/*     */   public Double getZffy() {
/* 311 */     return this.zffy;
/*     */   }
/*     */   public void setZffy(Double zffy) {
/* 314 */     this.zffy = zffy;
/*     */   }
/*     */   public Double getJkzfbl() {
/* 317 */     return this.jkzfbl;
/*     */   }
/*     */   public void setJkzfbl(Double jkzfbl) {
/* 320 */     this.jkzfbl = jkzfbl;
/*     */   }
/*     */   public Double getJkzffy() {
/* 323 */     return this.jkzffy;
/*     */   }
/*     */   public void setJkzffy(Double jkzffy) {
/* 326 */     this.jkzffy = jkzffy;
/*     */   }
/*     */   public Double getAka069() {
/* 329 */     return this.aka069;
/*     */   }
/*     */   public void setAka069(Double aka069) {
/* 332 */     this.aka069 = aka069;
/*     */   }
/*     */   public Double getAkc228() {
/* 335 */     return this.akc228;
/*     */   }
/*     */   public void setAkc228(Double akc228) {
/* 338 */     this.akc228 = akc228;
/*     */   }
/*     */   public Double getEke006() {
/* 341 */     return this.eke006;
/*     */   }
/*     */   public void setEke006(Double eke006) {
/* 344 */     this.eke006 = eke006;
/*     */   }
/*     */   public Double getEke008() {
/* 347 */     return this.eke008;
/*     */   }
/*     */   public void setEke008(Double eke008) {
/* 350 */     this.eke008 = eke008;
/*     */   }
/*     */   public Double getAkc268() {
/* 353 */     return this.akc268;
/*     */   }
/*     */   public void setAkc268(Double akc268) {
/* 356 */     this.akc268 = akc268;
/*     */   }
/*     */   public Double getEke022() {
/* 359 */     return this.eke022;
/*     */   }
/*     */   public void setEke022(Double eke022) {
/* 362 */     this.eke022 = eke022;
/*     */   }
/*     */   public Double getEke024() {
/* 365 */     return this.eke024;
/*     */   }
/*     */   public void setEke024(Double eke024) {
/* 368 */     this.eke024 = eke024;
/*     */   }
/*     */   public Double getEke023() {
/* 371 */     return this.eke023;
/*     */   }
/*     */   public void setEke023(Double eke023) {
/* 374 */     this.eke023 = eke023;
/*     */   }
/*     */   public Long getEke010() {
/* 377 */     return this.eke010;
/*     */   }
/*     */   public void setEke010(Long eke010) {
/* 380 */     this.eke010 = eke010;
/*     */   }
/*     */   public Long getAke007() {
/* 383 */     return this.ake007;
/*     */   }
/*     */   public void setAke007(Long ake007) {
/* 386 */     this.ake007 = ake007;
/*     */   }
/*     */   public String getAae013() {
/* 389 */     return this.aae013;
/*     */   }
/*     */   public void setAae013(String aae013) {
/* 392 */     this.aae013 = aae013;
/*     */   }
/*     */   public Long getAaz308() {
/* 395 */     return this.aaz308;
/*     */   }
/*     */   public void setAaz308(Long aaz308) {
/* 398 */     this.aaz308 = aaz308;
/*     */   }
/*     */   public Long getAaz002() {
/* 401 */     return this.aaz002;
/*     */   }
/*     */   public void setAaz002(Long aaz002) {
/* 404 */     this.aaz002 = aaz002;
/*     */   }
/*     */   public Long getAaz212() {
/* 407 */     return this.aaz212;
/*     */   }
/*     */   public void setAaz212(Long aaz212) {
/* 410 */     this.aaz212 = aaz212;
/*     */   }
/*     */   public String getAae140() {
/* 413 */     return this.aae140;
/*     */   }
/*     */   public void setAae140(String aae140) {
/* 416 */     this.aae140 = aae140;
/*     */   }
/*     */   public String getAka075() {
/* 419 */     return this.aka075;
/*     */   }
/*     */   public void setAka075(String aka075) {
/* 422 */     this.aka075 = aka075;
/*     */   }
/*     */   public Long getAaz105() {
/* 425 */     return this.aaz105;
/*     */   }
/*     */   public void setAaz105(Long aaz105) {
/* 428 */     this.aaz105 = aaz105;
/*     */   }
/*     */   public Long getAaz215() {
/* 431 */     return this.aaz215;
/*     */   }
/*     */   public void setAaz215(Long aaz215) {
/* 434 */     this.aaz215 = aaz215;
/*     */   }
/*     */   public Long getAae227() {
/* 437 */     return this.aae227;
/*     */   }
/*     */   public void setAae227(Long aae227) {
/* 440 */     this.aae227 = aae227;
/*     */   }
/*     */   public String getAkc269() {
/* 443 */     return this.akc269;
/*     */   }
/*     */   public void setAkc269(String akc269) {
/* 446 */     this.akc269 = akc269;
/*     */   }
/*     */   public Double getAkc265() {
/* 449 */     return this.akc265;
/*     */   }
/*     */   public void setAkc265(Double akc265) {
/* 452 */     this.akc265 = akc265;
/*     */   }
/*     */   public String getEke036() {
/* 455 */     return this.eke036;
/*     */   }
/*     */   public void setEke036(String eke036) {
/* 458 */     this.eke036 = eke036;
/*     */   }
/*     */   public String getAae011() {
/* 461 */     return this.aae011;
/*     */   }
/*     */   public void setAae011(String aae011) {
/* 464 */     this.aae011 = aae011;
/*     */   }
/*     */   public Date getAae036() {
/* 467 */     return this.aae036;
/*     */   }
/*     */   public void setAae036(Date aae036) {
/* 470 */     this.aae036 = aae036;
/*     */   }
/*     */   public String getAae016() {
/* 473 */     return this.aae016;
/*     */   }
/*     */   public void setAae016(String aae016) {
/* 476 */     this.aae016 = aae016;
/*     */   }
/*     */   public String getAae014() {
/* 479 */     return this.aae014;
/*     */   }
/*     */   public void setAae014(String aae014) {
/* 482 */     this.aae014 = aae014;
/*     */   }
/*     */   public Date getAae015() {
/* 485 */     return this.aae015;
/*     */   }
/*     */   public void setAae015(Date aae015) {
/* 488 */     this.aae015 = aae015;
/*     */   }
/*     */   public Long getEke057() {
/* 491 */     return this.eke057;
/*     */   }
/*     */   public void setEke057(Long eke057) {
/* 494 */     this.eke057 = eke057;
/*     */   }
/*     */   public String getEaz008() {
/* 497 */     return this.eaz008;
/*     */   }
/*     */   public void setEaz008(String eaz008) {
/* 500 */     this.eaz008 = eaz008;
/*     */   }
/*     */   public String getEaz012() {
/* 503 */     return this.eaz012;
/*     */   }
/*     */   public void setEaz012(String eaz012) {
/* 506 */     this.eaz012 = eaz012;
/*     */   }
/*     */   public String getEaz009() {
/* 509 */     return this.eaz009;
/*     */   }
/*     */   public void setEaz009(String eaz009) {
/* 512 */     this.eaz009 = eaz009;
/*     */   }
/*     */   public Long getAaz216() {
/* 515 */     return this.aaz216;
/*     */   }
/*     */   public void setAaz216(Long aaz216) {
/* 518 */     this.aaz216 = aaz216;
/*     */   }
/*     */   public String getEaz011() {
/* 521 */     return this.eaz011;
/*     */   }
/*     */   public void setEaz011(String eaz011) {
/* 524 */     this.eaz011 = eaz011;
/*     */   }
/*     */   public String getAac004() {
/* 527 */     return this.aac004;
/*     */   }
/*     */   public void setAac004(String aac004) {
/* 530 */     this.aac004 = aac004;
/*     */   }
/*     */   public String getAkc021() {
/* 533 */     return this.akc021;
/*     */   }
/*     */   public void setAkc021(String akc021) {
/* 536 */     this.akc021 = akc021;
/*     */   }
/*     */   public String getAae044() {
/* 539 */     return this.aae044;
/*     */   }
/*     */   public void setAae044(String aae044) {
/* 542 */     this.aae044 = aae044;
/*     */   }
/*     */   public Long getAae030() {
/* 545 */     return this.aae030;
/*     */   }
/*     */   public void setAae030(Long aae030) {
/* 548 */     this.aae030 = aae030;
/*     */   }
/*     */   public Long getAae031() {
/* 551 */     return this.aae031;
/*     */   }
/*     */   public void setAae031(Long aae031) {
/* 554 */     this.aae031 = aae031;
/*     */   }
/*     */   public int getEke052() {
/* 557 */     return this.eke052;
/*     */   }
/*     */   public void setEke052(int eke052) {
/* 560 */     this.eke052 = eke052;
/*     */   }
/*     */   public Double getAkc264() {
/* 563 */     return this.akc264;
/*     */   }
/*     */   public void setAkc264(Double akc264) {
/* 566 */     this.akc264 = akc264;
/*     */   }
/*     */   public Double getEke060() {
/* 569 */     return this.eke060;
/*     */   }
/*     */   public void setEke060(Double eke060) {
/* 572 */     this.eke060 = eke060;
/*     */   }
/*     */   public Double getAke051() {
/* 575 */     return this.ake051;
/*     */   }
/*     */   public void setAke051(Double ake051) {
/* 578 */     this.ake051 = ake051;
/*     */   }
/*     */   public Double getAke039() {
/* 581 */     return this.ake039;
/*     */   }
/*     */   public void setAke039(Double ake039) {
/* 584 */     this.ake039 = ake039;
/*     */   }
/*     */   public Long getAaz107() {
/* 587 */     return this.aaz107;
/*     */   }
/*     */   public void setAaz107(Long aaz107) {
/* 590 */     this.aaz107 = aaz107;
/*     */   }
/*     */   public String getAke024() {
/* 593 */     return this.ake024;
/*     */   }
/*     */   public void setAke024(String ake024) {
/* 596 */     this.ake024 = ake024;
/*     */   }
/*     */   public Double getEkf006() {
/* 599 */     return this.ekf006;
/*     */   }
/*     */   public void setEkf006(Double ekf006) {
/* 602 */     this.ekf006 = ekf006;
/*     */   }
/*     */   public String getGridData() {
/* 605 */     return this.gridData;
/*     */   }
/*     */   public void setGridData(String gridData) {
/* 608 */     this.gridData = gridData;
/*     */   }
/*     */   public String getEkz003() {
/* 611 */     return this.ekz003;
/*     */   }
/*     */   public void setEkz003(String ekz003) {
/* 614 */     this.ekz003 = ekz003;
/*     */   }
/*     */   public static long getSerialVersionUID() {
/* 617 */     return 1L;
/*     */   }
/*     */   public Long getAke010() {
/* 620 */     return this.ake010;
/*     */   }
/*     */   public void setAke010(Long ake010) {
/* 623 */     this.ake010 = ake010;
/*     */   }
/*     */   public String getFlag() {
/* 626 */     return this.flag;
/*     */   }
/*     */   public void setFlag(String flag) {
/* 629 */     this.flag = flag;
/*     */   }
/*     */   public String getGrid1Data() {
/* 632 */     return this.grid1Data;
/*     */   }
/*     */   public void setGrid1Data(String grid1Data) {
/* 635 */     this.grid1Data = grid1Data;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\maternitymgmt\benefitsubsidyverify\BenefitVerifyForm.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
