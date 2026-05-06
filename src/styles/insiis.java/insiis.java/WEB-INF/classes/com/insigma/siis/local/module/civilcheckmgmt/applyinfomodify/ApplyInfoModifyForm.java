/*      */ package WEB.com.insigma.siis.local.module.civilcheckmgmt.applyinfomodify;
/*      */ 
/*      */ import com.insigma.odin.framework.ActionFormSupport;
/*      */ import java.util.Date;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class ApplyInfoModifyForm
/*      */   extends ActionFormSupport
/*      */ {
/*      */   private Long hkc001;
/*      */   private Long aac001;
/*      */   private String aac003;
/*      */   private String aae135;
/*      */   private String eab009;
/*      */   private String eab030;
/*      */   private String hkc142;
/*      */   private Date aae217;
/*      */   private String aae011;
/*      */   private String aae012;
/*      */   private String hkc053;
/*      */   private String message;
/*      */   private String aac004;
/*      */   private String aab301;
/*      */   private String aaa121;
/*      */   private Long aaz002;
/*      */   private String hkc002;
/*      */   private String hkc003;
/*      */   private String hkc004;
/*      */   private String hkc005;
/*      */   private String hkc006;
/*      */   private String hkc007;
/*      */   private String hkc008;
/*      */   private String hkc009;
/*      */   private String hkc010;
/*      */   private String hkc011;
/*      */   private String hkc012;
/*      */   private String hkc013;
/*      */   private String hkc014;
/*      */   private String hkc015;
/*      */   private String hkc016;
/*      */   private String hkc017;
/*      */   private String hkc018;
/*      */   private String hkc019;
/*      */   private String hkc020;
/*      */   private String hkc021;
/*      */   private String hkc022;
/*      */   private String hkc035;
/*      */   private String hkc036;
/*      */   private String hkc037;
/*      */   private String aae100;
/*      */   private String hkc055;
/*      */   private String hkc056;
/*      */   private String hkc057;
/*      */   private String hkc058;
/*      */   private String hkc059;
/*      */   private String hkc060;
/*      */   private String hkc061;
/*      */   private String hkc062;
/*      */   private String hkc063;
/*      */   private String hkc064;
/*      */   private String hkc065;
/*      */   private String hkc066;
/*      */   private String hkc067;
/*      */   private String hkc070;
/*      */   private String hkc071;
/*      */   private String hkc038;
/*      */   private String hkc039;
/*      */   private String hkc040;
/*      */   private String hkc041;
/*      */   private String hkc042;
/*      */   private String hkc043;
/*      */   private String hkc044;
/*      */   private String hkc045;
/*      */   private String hkc046;
/*      */   private String hkc047;
/*      */   private String hkc048;
/*      */   private String hkc049;
/*      */   private String hkc050;
/*      */   private String hkc051;
/*      */   private String hkc052;
/*      */   private String hkc075;
/*      */   private String hkc076;
/*      */   private Double hkc077;
/*      */   private String hkc078;
/*      */   private String hkc079;
/*      */   private String hkc090;
/*      */   private Double hkc091;
/*      */   private Double hkc092;
/*      */   private Double hkc093;
/*      */   private Double hkc094;
/*      */   private Double hkc095;
/*      */   private Double hkc096;
/*      */   private Long hkc097;
/*      */   private Double hkc098;
/*      */   private Long hkc143;
/*      */   private Double hkc144;
/*      */   private Double hkc145;
/*      */   private Double hkc146;
/*      */   private String hkc147;
/*      */   private String hkc148;
/*      */   private String hkc149;
/*      */   private String hkc150;
/*      */   private String hkc151;
/*      */   private String hkc152;
/*      */   private String hkc153;
/*      */   private Double hkc154;
/*      */   private Double hkc155;
/*      */   private String hkc156;
/*      */   private String hkc157;
/*      */   private String hkc158;
/*      */   private String hkc159;
/*      */   private String hkc160;
/*      */   private Double hkc161;
/*      */   private Double hkc162;
/*      */   private Double hkc163;
/*      */   private Double hkc164;
/*      */   private String hkc165;
/*      */   private String hkc166;
/*      */   private String hkc052_z;
/*      */   private String hkc078_z;
/*      */   private String hkc079_z;
/*      */   private String hkc052_q;
/*      */   private String hkc078_q;
/*      */   private String hkc079_q;
/*      */   private String aae006;
/*      */   private String aae008;
/*      */   private String aae010;
/*      */   private Long hkc176;
/*      */   private Double hkc177;
/*      */   private String hkc178;
/*      */   private Long hkc179;
/*      */   private Long hkc180;
/*      */   private Long hkc181;
/*      */   private Double hkc182;
/*      */   private Double hkc183;
/*      */   private String hkc187;
/*      */   private Double hkc186;
/*      */   private String hkc188;
/*      */   private String hkc185;
/*      */   private String hkc200;
/*      */   private String hkc2Data;
/*      */   private String hk11Data;
/*      */   private String hk12Data;
/*      */   private String flag;
/*      */   private String hkc301;
/*      */   private String hkc321;
/*      */   private String hkc322;
/*      */   private Double hkc502;
/*      */   private Double hkc503;
/*      */   private Double hkc504;
/*      */   private Double hkc505;
/*      */   private Double hkc509;
/*      */   private String imanaddress;
/*      */   private String acceptno;
/*      */   private String hkc700;
/*      */   private String hkc701;
/*      */   private String hkc702;
/*      */   
/*      */   public String getImanaddress() {
/*  180 */     return this.imanaddress;
/*      */   }
/*      */   public void setImanaddress(String imanaddress) {
/*  183 */     this.imanaddress = imanaddress;
/*      */   }
/*      */   public String getAcceptno() {
/*  186 */     return this.acceptno;
/*      */   }
/*      */   public void setAcceptno(String acceptno) {
/*  189 */     this.acceptno = acceptno;
/*      */   }
/*      */   public String getHkc700() {
/*  192 */     return this.hkc700;
/*      */   }
/*      */   public void setHkc700(String hkc700) {
/*  195 */     this.hkc700 = hkc700;
/*      */   }
/*      */   public String getHkc701() {
/*  198 */     return this.hkc701;
/*      */   }
/*      */   public void setHkc701(String hkc701) {
/*  201 */     this.hkc701 = hkc701;
/*      */   }
/*      */   public String getHkc702() {
/*  204 */     return this.hkc702;
/*      */   }
/*      */   public void setHkc702(String hkc702) {
/*  207 */     this.hkc702 = hkc702;
/*      */   }
/*      */   public Double getHkc502() {
/*  210 */     return this.hkc502;
/*      */   }
/*      */   public void setHkc502(Double hkc502) {
/*  213 */     this.hkc502 = hkc502;
/*      */   }
/*      */   public Double getHkc503() {
/*  216 */     return this.hkc503;
/*      */   }
/*      */   public void setHkc503(Double hkc503) {
/*  219 */     this.hkc503 = hkc503;
/*      */   }
/*      */   public Double getHkc504() {
/*  222 */     return this.hkc504;
/*      */   }
/*      */   public void setHkc504(Double hkc504) {
/*  225 */     this.hkc504 = hkc504;
/*      */   }
/*      */   public Double getHkc505() {
/*  228 */     return this.hkc505;
/*      */   }
/*      */   public void setHkc505(Double hkc505) {
/*  231 */     this.hkc505 = hkc505;
/*      */   }
/*      */   public Double getHkc509() {
/*  234 */     return this.hkc509;
/*      */   }
/*      */   public void setHkc509(Double hkc509) {
/*  237 */     this.hkc509 = hkc509;
/*      */   }
/*      */   public String getAac004() {
/*  240 */     return this.aac004;
/*      */   }
/*      */   public void setAac004(String aac004) {
/*  243 */     this.aac004 = aac004;
/*      */   }
/*      */   public String getAaa121() {
/*  246 */     return this.aaa121;
/*      */   }
/*      */   public void setAaa121(String aaa121) {
/*  249 */     this.aaa121 = aaa121;
/*      */   }
/*      */   public Long getAaz002() {
/*  252 */     return this.aaz002;
/*      */   }
/*      */   public void setAaz002(Long aaz002) {
/*  255 */     this.aaz002 = aaz002;
/*      */   }
/*      */   public String getHkc002() {
/*  258 */     return this.hkc002;
/*      */   }
/*      */   public void setHkc002(String hkc002) {
/*  261 */     this.hkc002 = hkc002;
/*      */   }
/*      */   public String getHkc003() {
/*  264 */     return this.hkc003;
/*      */   }
/*      */   public void setHkc003(String hkc003) {
/*  267 */     this.hkc003 = hkc003;
/*      */   }
/*      */   public String getHkc004() {
/*  270 */     return this.hkc004;
/*      */   }
/*      */   public void setHkc004(String hkc004) {
/*  273 */     this.hkc004 = hkc004;
/*      */   }
/*      */   public String getHkc005() {
/*  276 */     return this.hkc005;
/*      */   }
/*      */   public void setHkc005(String hkc005) {
/*  279 */     this.hkc005 = hkc005;
/*      */   }
/*      */   public String getHkc006() {
/*  282 */     return this.hkc006;
/*      */   }
/*      */   public void setHkc006(String hkc006) {
/*  285 */     this.hkc006 = hkc006;
/*      */   }
/*      */   public String getHkc007() {
/*  288 */     return this.hkc007;
/*      */   }
/*      */   public void setHkc007(String hkc007) {
/*  291 */     this.hkc007 = hkc007;
/*      */   }
/*      */   public String getHkc008() {
/*  294 */     return this.hkc008;
/*      */   }
/*      */   public void setHkc008(String hkc008) {
/*  297 */     this.hkc008 = hkc008;
/*      */   }
/*      */   public String getHkc009() {
/*  300 */     return this.hkc009;
/*      */   }
/*      */   public void setHkc009(String hkc009) {
/*  303 */     this.hkc009 = hkc009;
/*      */   }
/*      */   public String getHkc010() {
/*  306 */     return this.hkc010;
/*      */   }
/*      */   public void setHkc010(String hkc010) {
/*  309 */     this.hkc010 = hkc010;
/*      */   }
/*      */   public String getHkc011() {
/*  312 */     return this.hkc011;
/*      */   }
/*      */   public void setHkc011(String hkc011) {
/*  315 */     this.hkc011 = hkc011;
/*      */   }
/*      */   public String getHkc012() {
/*  318 */     return this.hkc012;
/*      */   }
/*      */   public void setHkc012(String hkc012) {
/*  321 */     this.hkc012 = hkc012;
/*      */   }
/*      */   public String getHkc013() {
/*  324 */     return this.hkc013;
/*      */   }
/*      */   public void setHkc013(String hkc013) {
/*  327 */     this.hkc013 = hkc013;
/*      */   }
/*      */   public String getHkc014() {
/*  330 */     return this.hkc014;
/*      */   }
/*      */   public void setHkc014(String hkc014) {
/*  333 */     this.hkc014 = hkc014;
/*      */   }
/*      */   public String getHkc015() {
/*  336 */     return this.hkc015;
/*      */   }
/*      */   public void setHkc015(String hkc015) {
/*  339 */     this.hkc015 = hkc015;
/*      */   }
/*      */   public String getHkc016() {
/*  342 */     return this.hkc016;
/*      */   }
/*      */   public void setHkc016(String hkc016) {
/*  345 */     this.hkc016 = hkc016;
/*      */   }
/*      */   public String getHkc017() {
/*  348 */     return this.hkc017;
/*      */   }
/*      */   public void setHkc017(String hkc017) {
/*  351 */     this.hkc017 = hkc017;
/*      */   }
/*      */   public String getHkc018() {
/*  354 */     return this.hkc018;
/*      */   }
/*      */   public void setHkc018(String hkc018) {
/*  357 */     this.hkc018 = hkc018;
/*      */   }
/*      */   public String getHkc019() {
/*  360 */     return this.hkc019;
/*      */   }
/*      */   public void setHkc019(String hkc019) {
/*  363 */     this.hkc019 = hkc019;
/*      */   }
/*      */   public String getHkc020() {
/*  366 */     return this.hkc020;
/*      */   }
/*      */   public void setHkc020(String hkc020) {
/*  369 */     this.hkc020 = hkc020;
/*      */   }
/*      */   public String getHkc021() {
/*  372 */     return this.hkc021;
/*      */   }
/*      */   public void setHkc021(String hkc021) {
/*  375 */     this.hkc021 = hkc021;
/*      */   }
/*      */   public String getHkc022() {
/*  378 */     return this.hkc022;
/*      */   }
/*      */   public void setHkc022(String hkc022) {
/*  381 */     this.hkc022 = hkc022;
/*      */   }
/*      */   public String getHkc035() {
/*  384 */     return this.hkc035;
/*      */   }
/*      */   public void setHkc035(String hkc035) {
/*  387 */     this.hkc035 = hkc035;
/*      */   }
/*      */   public String getHkc036() {
/*  390 */     return this.hkc036;
/*      */   }
/*      */   public void setHkc036(String hkc036) {
/*  393 */     this.hkc036 = hkc036;
/*      */   }
/*      */   public String getHkc037() {
/*  396 */     return this.hkc037;
/*      */   }
/*      */   public void setHkc037(String hkc037) {
/*  399 */     this.hkc037 = hkc037;
/*      */   }
/*      */   public String getAae100() {
/*  402 */     return this.aae100;
/*      */   }
/*      */   public void setAae100(String aae100) {
/*  405 */     this.aae100 = aae100;
/*      */   }
/*      */   public String getHkc055() {
/*  408 */     return this.hkc055;
/*      */   }
/*      */   public void setHkc055(String hkc055) {
/*  411 */     this.hkc055 = hkc055;
/*      */   }
/*      */   public String getHkc056() {
/*  414 */     return this.hkc056;
/*      */   }
/*      */   public void setHkc056(String hkc056) {
/*  417 */     this.hkc056 = hkc056;
/*      */   }
/*      */   public String getHkc057() {
/*  420 */     return this.hkc057;
/*      */   }
/*      */   public void setHkc057(String hkc057) {
/*  423 */     this.hkc057 = hkc057;
/*      */   }
/*      */   public String getHkc058() {
/*  426 */     return this.hkc058;
/*      */   }
/*      */   public void setHkc058(String hkc058) {
/*  429 */     this.hkc058 = hkc058;
/*      */   }
/*      */   public String getHkc059() {
/*  432 */     return this.hkc059;
/*      */   }
/*      */   public void setHkc059(String hkc059) {
/*  435 */     this.hkc059 = hkc059;
/*      */   }
/*      */   public String getHkc060() {
/*  438 */     return this.hkc060;
/*      */   }
/*      */   public void setHkc060(String hkc060) {
/*  441 */     this.hkc060 = hkc060;
/*      */   }
/*      */   public String getHkc061() {
/*  444 */     return this.hkc061;
/*      */   }
/*      */   public void setHkc061(String hkc061) {
/*  447 */     this.hkc061 = hkc061;
/*      */   }
/*      */   public String getHkc062() {
/*  450 */     return this.hkc062;
/*      */   }
/*      */   public void setHkc062(String hkc062) {
/*  453 */     this.hkc062 = hkc062;
/*      */   }
/*      */   public String getHkc063() {
/*  456 */     return this.hkc063;
/*      */   }
/*      */   public void setHkc063(String hkc063) {
/*  459 */     this.hkc063 = hkc063;
/*      */   }
/*      */   public String getHkc064() {
/*  462 */     return this.hkc064;
/*      */   }
/*      */   public void setHkc064(String hkc064) {
/*  465 */     this.hkc064 = hkc064;
/*      */   }
/*      */   public String getHkc065() {
/*  468 */     return this.hkc065;
/*      */   }
/*      */   public void setHkc065(String hkc065) {
/*  471 */     this.hkc065 = hkc065;
/*      */   }
/*      */   public String getHkc066() {
/*  474 */     return this.hkc066;
/*      */   }
/*      */   public void setHkc066(String hkc066) {
/*  477 */     this.hkc066 = hkc066;
/*      */   }
/*      */   public String getHkc067() {
/*  480 */     return this.hkc067;
/*      */   }
/*      */   public void setHkc067(String hkc067) {
/*  483 */     this.hkc067 = hkc067;
/*      */   }
/*      */   public String getHkc070() {
/*  486 */     return this.hkc070;
/*      */   }
/*      */   public void setHkc070(String hkc070) {
/*  489 */     this.hkc070 = hkc070;
/*      */   }
/*      */   public String getHkc071() {
/*  492 */     return this.hkc071;
/*      */   }
/*      */   public void setHkc071(String hkc071) {
/*  495 */     this.hkc071 = hkc071;
/*      */   }
/*      */   public String getHkc038() {
/*  498 */     return this.hkc038;
/*      */   }
/*      */   public void setHkc038(String hkc038) {
/*  501 */     this.hkc038 = hkc038;
/*      */   }
/*      */   public String getHkc039() {
/*  504 */     return this.hkc039;
/*      */   }
/*      */   public void setHkc039(String hkc039) {
/*  507 */     this.hkc039 = hkc039;
/*      */   }
/*      */   public String getHkc040() {
/*  510 */     return this.hkc040;
/*      */   }
/*      */   public void setHkc040(String hkc040) {
/*  513 */     this.hkc040 = hkc040;
/*      */   }
/*      */   public String getHkc041() {
/*  516 */     return this.hkc041;
/*      */   }
/*      */   public void setHkc041(String hkc041) {
/*  519 */     this.hkc041 = hkc041;
/*      */   }
/*      */   public String getHkc042() {
/*  522 */     return this.hkc042;
/*      */   }
/*      */   public void setHkc042(String hkc042) {
/*  525 */     this.hkc042 = hkc042;
/*      */   }
/*      */   public String getHkc043() {
/*  528 */     return this.hkc043;
/*      */   }
/*      */   public void setHkc043(String hkc043) {
/*  531 */     this.hkc043 = hkc043;
/*      */   }
/*      */   public String getHkc044() {
/*  534 */     return this.hkc044;
/*      */   }
/*      */   public void setHkc044(String hkc044) {
/*  537 */     this.hkc044 = hkc044;
/*      */   }
/*      */   public String getHkc045() {
/*  540 */     return this.hkc045;
/*      */   }
/*      */   public void setHkc045(String hkc045) {
/*  543 */     this.hkc045 = hkc045;
/*      */   }
/*      */   public String getHkc046() {
/*  546 */     return this.hkc046;
/*      */   }
/*      */   public void setHkc046(String hkc046) {
/*  549 */     this.hkc046 = hkc046;
/*      */   }
/*      */   public String getHkc047() {
/*  552 */     return this.hkc047;
/*      */   }
/*      */   public void setHkc047(String hkc047) {
/*  555 */     this.hkc047 = hkc047;
/*      */   }
/*      */   public String getHkc048() {
/*  558 */     return this.hkc048;
/*      */   }
/*      */   public void setHkc048(String hkc048) {
/*  561 */     this.hkc048 = hkc048;
/*      */   }
/*      */   public String getHkc049() {
/*  564 */     return this.hkc049;
/*      */   }
/*      */   public void setHkc049(String hkc049) {
/*  567 */     this.hkc049 = hkc049;
/*      */   }
/*      */   public String getHkc050() {
/*  570 */     return this.hkc050;
/*      */   }
/*      */   public void setHkc050(String hkc050) {
/*  573 */     this.hkc050 = hkc050;
/*      */   }
/*      */   public String getHkc051() {
/*  576 */     return this.hkc051;
/*      */   }
/*      */   public void setHkc051(String hkc051) {
/*  579 */     this.hkc051 = hkc051;
/*      */   }
/*      */   public String getHkc052() {
/*  582 */     return this.hkc052;
/*      */   }
/*      */   public void setHkc052(String hkc052) {
/*  585 */     this.hkc052 = hkc052;
/*      */   }
/*      */   public String getHkc075() {
/*  588 */     return this.hkc075;
/*      */   }
/*      */   public void setHkc075(String hkc075) {
/*  591 */     this.hkc075 = hkc075;
/*      */   }
/*      */   public String getHkc076() {
/*  594 */     return this.hkc076;
/*      */   }
/*      */   public void setHkc076(String hkc076) {
/*  597 */     this.hkc076 = hkc076;
/*      */   }
/*      */   public Double getHkc077() {
/*  600 */     return this.hkc077;
/*      */   }
/*      */   public void setHkc077(Double hkc077) {
/*  603 */     this.hkc077 = hkc077;
/*      */   }
/*      */   public String getHkc078() {
/*  606 */     return this.hkc078;
/*      */   }
/*      */   public void setHkc078(String hkc078) {
/*  609 */     this.hkc078 = hkc078;
/*      */   }
/*      */   public String getHkc079() {
/*  612 */     return this.hkc079;
/*      */   }
/*      */   public void setHkc079(String hkc079) {
/*  615 */     this.hkc079 = hkc079;
/*      */   }
/*      */   public String getHkc090() {
/*  618 */     return this.hkc090;
/*      */   }
/*      */   public void setHkc090(String hkc090) {
/*  621 */     this.hkc090 = hkc090;
/*      */   }
/*      */   public Double getHkc091() {
/*  624 */     return this.hkc091;
/*      */   }
/*      */   public void setHkc091(Double hkc091) {
/*  627 */     this.hkc091 = hkc091;
/*      */   }
/*      */   public Double getHkc092() {
/*  630 */     return this.hkc092;
/*      */   }
/*      */   public void setHkc092(Double hkc092) {
/*  633 */     this.hkc092 = hkc092;
/*      */   }
/*      */   public Double getHkc093() {
/*  636 */     return this.hkc093;
/*      */   }
/*      */   public void setHkc093(Double hkc093) {
/*  639 */     this.hkc093 = hkc093;
/*      */   }
/*      */   public Double getHkc094() {
/*  642 */     return this.hkc094;
/*      */   }
/*      */   public void setHkc094(Double hkc094) {
/*  645 */     this.hkc094 = hkc094;
/*      */   }
/*      */   public Double getHkc095() {
/*  648 */     return this.hkc095;
/*      */   }
/*      */   public void setHkc095(Double hkc095) {
/*  651 */     this.hkc095 = hkc095;
/*      */   }
/*      */   public Double getHkc096() {
/*  654 */     return this.hkc096;
/*      */   }
/*      */   public void setHkc096(Double hkc096) {
/*  657 */     this.hkc096 = hkc096;
/*      */   }
/*      */   public Long getHkc097() {
/*  660 */     return this.hkc097;
/*      */   }
/*      */   public void setHkc097(Long hkc097) {
/*  663 */     this.hkc097 = hkc097;
/*      */   }
/*      */   public Double getHkc098() {
/*  666 */     return this.hkc098;
/*      */   }
/*      */   public void setHkc098(Double hkc098) {
/*  669 */     this.hkc098 = hkc098;
/*      */   }
/*      */   public Long getHkc143() {
/*  672 */     return this.hkc143;
/*      */   }
/*      */   public void setHkc143(Long hkc143) {
/*  675 */     this.hkc143 = hkc143;
/*      */   }
/*      */   public Double getHkc144() {
/*  678 */     return this.hkc144;
/*      */   }
/*      */   public void setHkc144(Double hkc144) {
/*  681 */     this.hkc144 = hkc144;
/*      */   }
/*      */   public Double getHkc145() {
/*  684 */     return this.hkc145;
/*      */   }
/*      */   public void setHkc145(Double hkc145) {
/*  687 */     this.hkc145 = hkc145;
/*      */   }
/*      */   public Double getHkc146() {
/*  690 */     return this.hkc146;
/*      */   }
/*      */   public void setHkc146(Double hkc146) {
/*  693 */     this.hkc146 = hkc146;
/*      */   }
/*      */   public String getHkc147() {
/*  696 */     return this.hkc147;
/*      */   }
/*      */   public void setHkc147(String hkc147) {
/*  699 */     this.hkc147 = hkc147;
/*      */   }
/*      */   public String getHkc148() {
/*  702 */     return this.hkc148;
/*      */   }
/*      */   public void setHkc148(String hkc148) {
/*  705 */     this.hkc148 = hkc148;
/*      */   }
/*      */   public String getHkc149() {
/*  708 */     return this.hkc149;
/*      */   }
/*      */   public void setHkc149(String hkc149) {
/*  711 */     this.hkc149 = hkc149;
/*      */   }
/*      */   public String getHkc150() {
/*  714 */     return this.hkc150;
/*      */   }
/*      */   public void setHkc150(String hkc150) {
/*  717 */     this.hkc150 = hkc150;
/*      */   }
/*      */   public String getHkc151() {
/*  720 */     return this.hkc151;
/*      */   }
/*      */   public void setHkc151(String hkc151) {
/*  723 */     this.hkc151 = hkc151;
/*      */   }
/*      */   public String getHkc152() {
/*  726 */     return this.hkc152;
/*      */   }
/*      */   public void setHkc152(String hkc152) {
/*  729 */     this.hkc152 = hkc152;
/*      */   }
/*      */   public String getHkc153() {
/*  732 */     return this.hkc153;
/*      */   }
/*      */   public void setHkc153(String hkc153) {
/*  735 */     this.hkc153 = hkc153;
/*      */   }
/*      */   public Double getHkc154() {
/*  738 */     return this.hkc154;
/*      */   }
/*      */   public void setHkc154(Double hkc154) {
/*  741 */     this.hkc154 = hkc154;
/*      */   }
/*      */   public Double getHkc155() {
/*  744 */     return this.hkc155;
/*      */   }
/*      */   public void setHkc155(Double hkc155) {
/*  747 */     this.hkc155 = hkc155;
/*      */   }
/*      */   public String getHkc156() {
/*  750 */     return this.hkc156;
/*      */   }
/*      */   public void setHkc156(String hkc156) {
/*  753 */     this.hkc156 = hkc156;
/*      */   }
/*      */   public String getHkc157() {
/*  756 */     return this.hkc157;
/*      */   }
/*      */   public void setHkc157(String hkc157) {
/*  759 */     this.hkc157 = hkc157;
/*      */   }
/*      */   public String getHkc158() {
/*  762 */     return this.hkc158;
/*      */   }
/*      */   public void setHkc158(String hkc158) {
/*  765 */     this.hkc158 = hkc158;
/*      */   }
/*      */   public String getHkc159() {
/*  768 */     return this.hkc159;
/*      */   }
/*      */   public void setHkc159(String hkc159) {
/*  771 */     this.hkc159 = hkc159;
/*      */   }
/*      */   public String getHkc160() {
/*  774 */     return this.hkc160;
/*      */   }
/*      */   public void setHkc160(String hkc160) {
/*  777 */     this.hkc160 = hkc160;
/*      */   }
/*      */   public Double getHkc161() {
/*  780 */     return this.hkc161;
/*      */   }
/*      */   public void setHkc161(Double hkc161) {
/*  783 */     this.hkc161 = hkc161;
/*      */   }
/*      */   public Double getHkc162() {
/*  786 */     return this.hkc162;
/*      */   }
/*      */   public void setHkc162(Double hkc162) {
/*  789 */     this.hkc162 = hkc162;
/*      */   }
/*      */   public Double getHkc163() {
/*  792 */     return this.hkc163;
/*      */   }
/*      */   public void setHkc163(Double hkc163) {
/*  795 */     this.hkc163 = hkc163;
/*      */   }
/*      */   public Double getHkc164() {
/*  798 */     return this.hkc164;
/*      */   }
/*      */   public void setHkc164(Double hkc164) {
/*  801 */     this.hkc164 = hkc164;
/*      */   }
/*      */   public String getHkc165() {
/*  804 */     return this.hkc165;
/*      */   }
/*      */   public void setHkc165(String hkc165) {
/*  807 */     this.hkc165 = hkc165;
/*      */   }
/*      */   public String getHkc166() {
/*  810 */     return this.hkc166;
/*      */   }
/*      */   public void setHkc166(String hkc166) {
/*  813 */     this.hkc166 = hkc166;
/*      */   }
/*      */   public String getHkc052_z() {
/*  816 */     return this.hkc052_z;
/*      */   }
/*      */   public void setHkc052_z(String hkc052_z) {
/*  819 */     this.hkc052_z = hkc052_z;
/*      */   }
/*      */   public String getHkc078_z() {
/*  822 */     return this.hkc078_z;
/*      */   }
/*      */   public void setHkc078_z(String hkc078_z) {
/*  825 */     this.hkc078_z = hkc078_z;
/*      */   }
/*      */   public String getHkc079_z() {
/*  828 */     return this.hkc079_z;
/*      */   }
/*      */   public void setHkc079_z(String hkc079_z) {
/*  831 */     this.hkc079_z = hkc079_z;
/*      */   }
/*      */   public String getHkc052_q() {
/*  834 */     return this.hkc052_q;
/*      */   }
/*      */   public void setHkc052_q(String hkc052_q) {
/*  837 */     this.hkc052_q = hkc052_q;
/*      */   }
/*      */   public String getHkc078_q() {
/*  840 */     return this.hkc078_q;
/*      */   }
/*      */   public void setHkc078_q(String hkc078_q) {
/*  843 */     this.hkc078_q = hkc078_q;
/*      */   }
/*      */   public String getHkc079_q() {
/*  846 */     return this.hkc079_q;
/*      */   }
/*      */   public void setHkc079_q(String hkc079_q) {
/*  849 */     this.hkc079_q = hkc079_q;
/*      */   }
/*      */   public String getAae006() {
/*  852 */     return this.aae006;
/*      */   }
/*      */   public void setAae006(String aae006) {
/*  855 */     this.aae006 = aae006;
/*      */   }
/*      */   public String getAae008() {
/*  858 */     return this.aae008;
/*      */   }
/*      */   public void setAae008(String aae008) {
/*  861 */     this.aae008 = aae008;
/*      */   }
/*      */   public String getAae010() {
/*  864 */     return this.aae010;
/*      */   }
/*      */   public void setAae010(String aae010) {
/*  867 */     this.aae010 = aae010;
/*      */   }
/*      */   public Long getHkc176() {
/*  870 */     return this.hkc176;
/*      */   }
/*      */   public void setHkc176(Long hkc176) {
/*  873 */     this.hkc176 = hkc176;
/*      */   }
/*      */   public Double getHkc177() {
/*  876 */     return this.hkc177;
/*      */   }
/*      */   public void setHkc177(Double hkc177) {
/*  879 */     this.hkc177 = hkc177;
/*      */   }
/*      */   public String getHkc178() {
/*  882 */     return this.hkc178;
/*      */   }
/*      */   public void setHkc178(String hkc178) {
/*  885 */     this.hkc178 = hkc178;
/*      */   }
/*      */   public Long getHkc179() {
/*  888 */     return this.hkc179;
/*      */   }
/*      */   public void setHkc179(Long hkc179) {
/*  891 */     this.hkc179 = hkc179;
/*      */   }
/*      */   public Long getHkc180() {
/*  894 */     return this.hkc180;
/*      */   }
/*      */   public void setHkc180(Long hkc180) {
/*  897 */     this.hkc180 = hkc180;
/*      */   }
/*      */   public Long getHkc181() {
/*  900 */     return this.hkc181;
/*      */   }
/*      */   public void setHkc181(Long hkc181) {
/*  903 */     this.hkc181 = hkc181;
/*      */   }
/*      */   public Double getHkc182() {
/*  906 */     return this.hkc182;
/*      */   }
/*      */   public void setHkc182(Double hkc182) {
/*  909 */     this.hkc182 = hkc182;
/*      */   }
/*      */   public Double getHkc183() {
/*  912 */     return this.hkc183;
/*      */   }
/*      */   public void setHkc183(Double hkc183) {
/*  915 */     this.hkc183 = hkc183;
/*      */   }
/*      */   public String getHkc187() {
/*  918 */     return this.hkc187;
/*      */   }
/*      */   public void setHkc187(String hkc187) {
/*  921 */     this.hkc187 = hkc187;
/*      */   }
/*      */   public Double getHkc186() {
/*  924 */     return this.hkc186;
/*      */   }
/*      */   public void setHkc186(Double hkc186) {
/*  927 */     this.hkc186 = hkc186;
/*      */   }
/*      */   public String getHkc188() {
/*  930 */     return this.hkc188;
/*      */   }
/*      */   public void setHkc188(String hkc188) {
/*  933 */     this.hkc188 = hkc188;
/*      */   }
/*      */   public String getHkc185() {
/*  936 */     return this.hkc185;
/*      */   }
/*      */   public void setHkc185(String hkc185) {
/*  939 */     this.hkc185 = hkc185;
/*      */   }
/*      */   public String getHkc200() {
/*  942 */     return this.hkc200;
/*      */   }
/*      */   public void setHkc200(String hkc200) {
/*  945 */     this.hkc200 = hkc200;
/*      */   }
/*      */   public String getHkc2Data() {
/*  948 */     return this.hkc2Data;
/*      */   }
/*      */   public void setHkc2Data(String hkc2Data) {
/*  951 */     this.hkc2Data = hkc2Data;
/*      */   }
/*      */   public String getFlag() {
/*  954 */     return this.flag;
/*      */   }
/*      */   public void setFlag(String flag) {
/*  957 */     this.flag = flag;
/*      */   }
/*      */   public String getMessage() {
/*  960 */     return this.message;
/*      */   }
/*      */   public void setMessage(String message) {
/*  963 */     this.message = message;
/*      */   }
/*      */   public Long getHkc001() {
/*  966 */     return this.hkc001;
/*      */   }
/*      */   public void setHkc001(Long hkc001) {
/*  969 */     this.hkc001 = hkc001;
/*      */   }
/*      */   public Long getAac001() {
/*  972 */     return this.aac001;
/*      */   }
/*      */   public void setAac001(Long aac001) {
/*  975 */     this.aac001 = aac001;
/*      */   }
/*      */   public String getAac003() {
/*  978 */     return this.aac003;
/*      */   }
/*      */   public void setAac003(String aac003) {
/*  981 */     this.aac003 = aac003;
/*      */   }
/*      */   public String getAae135() {
/*  984 */     return this.aae135;
/*      */   }
/*      */   public void setAae135(String aae135) {
/*  987 */     this.aae135 = aae135;
/*      */   }
/*      */   public String getEab009() {
/*  990 */     return this.eab009;
/*      */   }
/*      */   public void setEab009(String eab009) {
/*  993 */     this.eab009 = eab009;
/*      */   }
/*      */   public String getEab030() {
/*  996 */     return this.eab030;
/*      */   }
/*      */   public void setEab030(String eab030) {
/*  999 */     this.eab030 = eab030;
/*      */   }
/*      */   public String getHkc142() {
/* 1002 */     return this.hkc142;
/*      */   }
/*      */   public void setHkc142(String hkc142) {
/* 1005 */     this.hkc142 = hkc142;
/*      */   }
/*      */   public Date getAae217() {
/* 1008 */     return this.aae217;
/*      */   }
/*      */   public void setAae217(Date aae217) {
/* 1011 */     this.aae217 = aae217;
/*      */   }
/*      */   public String getAae011() {
/* 1014 */     return this.aae011;
/*      */   }
/*      */   public void setAae011(String aae011) {
/* 1017 */     this.aae011 = aae011;
/*      */   }
/*      */   public String getAae012() {
/* 1020 */     return this.aae012;
/*      */   }
/*      */   public void setAae012(String aae012) {
/* 1023 */     this.aae012 = aae012;
/*      */   }
/*      */   public String getHkc053() {
/* 1026 */     return this.hkc053;
/*      */   }
/*      */   public void setHkc053(String hkc053) {
/* 1029 */     this.hkc053 = hkc053;
/*      */   }
/*      */   public String getAab301() {
/* 1032 */     return this.aab301;
/*      */   }
/*      */   public void setAab301(String aab301) {
/* 1035 */     this.aab301 = aab301;
/*      */   }
/*      */   public String getHk11Data() {
/* 1038 */     return this.hk11Data;
/*      */   }
/*      */   public void setHk11Data(String hk11Data) {
/* 1041 */     this.hk11Data = hk11Data;
/*      */   }
/*      */   public String getHk12Data() {
/* 1044 */     return this.hk12Data;
/*      */   }
/*      */   public void setHk12Data(String hk12Data) {
/* 1047 */     this.hk12Data = hk12Data;
/*      */   }
/*      */   public String getHkc301() {
/* 1050 */     return this.hkc301;
/*      */   }
/*      */   public void setHkc301(String hkc301) {
/* 1053 */     this.hkc301 = hkc301;
/*      */   }
/*      */   public String getHkc321() {
/* 1056 */     return this.hkc321;
/*      */   }
/*      */   public void setHkc321(String hkc321) {
/* 1059 */     this.hkc321 = hkc321;
/*      */   }
/*      */   public String getHkc322() {
/* 1062 */     return this.hkc322;
/*      */   }
/*      */   public void setHkc322(String hkc322) {
/* 1065 */     this.hkc322 = hkc322;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilcheckmgmt\applyinfomodify\ApplyInfoModifyForm.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
