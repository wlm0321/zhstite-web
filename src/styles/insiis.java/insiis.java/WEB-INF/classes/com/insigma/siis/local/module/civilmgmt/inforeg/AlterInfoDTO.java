/*      */ package WEB.com.insigma.siis.local.module.civilmgmt.inforeg;
/*      */ 
/*      */ import com.insigma.siis.local.business.civilcheckmgmt.checkapply.HK02DTO;
/*      */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*      */ import java.util.Date;
/*      */ import java.util.List;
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
/*      */ public class AlterInfoDTO
/*      */ {
/*      */   private String aac003;
/*      */   private String aae135;
/*      */   private String aac004;
/*      */   private String aac006;
/*      */   private Long hkc001;
/*      */   private Long aac001;
/*      */   private Double hkc002;
/*      */   private Double hkc003;
/*      */   private String hkc004;
/*      */   private String hkc005;
/*      */   private Double hkc006;
/*      */   private String hkc007;
/*      */   private String hkc008;
/*      */   private String eab009;
/*      */   private String eab030;
/*      */   private String hkc009;
/*      */   private String hkc010;
/*      */   private Long hkc011;
/*      */   private String hkc012;
/*      */   private String hkc013;
/*      */   private Long hkc014;
/*      */   private String hkc015;
/*      */   private String hkc016;
/*      */   private String hkc017;
/*      */   private Double hkc018;
/*      */   private Double hkc019;
/*      */   private String hkc020;
/*      */   private String hkc021;
/*      */   private String hkc022;
/*      */   private Date hkc035;
/*      */   private String hkc036;
/*      */   private String hkc037;
/*      */   private Long aaz002;
/*      */   private String aae100;
/*      */   private Long hkc055;
/*      */   private Double hkc056;
/*      */   private Double hkc057;
/*      */   private String hkc058;
/*      */   private Long hkc059;
/*      */   private String hkc060;
/*      */   private String hkc061;
/*      */   private String hkc062;
/*      */   private Double hkc063;
/*      */   private Double hkc064;
/*      */   private Double hkc065;
/*      */   private Double hkc066;
/*      */   private Double hkc067;
/*      */   private String hkc070;
/*      */   private String hkc071;
/*      */   private Double hkc038;
/*      */   private Double hkc039;
/*      */   private Double hkc040;
/*      */   private Double hkc041;
/*      */   private Double hkc042;
/*      */   private Double hkc043;
/*      */   private Double hkc044;
/*      */   private Double hkc045;
/*      */   private Double hkc046;
/*      */   private Double hkc047;
/*      */   private Double hkc048;
/*      */   private Double hkc049;
/*      */   private String hkc050;
/*      */   private String hkc051;
/*      */   private String hkc052;
/*      */   private String hkc053;
/*      */   private String hkc075;
/*      */   private String hkc076;
/*      */   private Double hkc077;
/*      */   private String hkc078;
/*      */   private String hkc079;
/*      */   private String hkc078_z;
/*      */   private String hkc079_z;
/*      */   private String hkc037_z;
/*      */   private String hkc052_z;
/*      */   private String hkc078_q;
/*      */   private String hkc079_q;
/*      */   private String hkc054;
/*      */   private String aae145;
/*      */   private String aae010;
/*      */   private String aae008;
/*      */   private String eac061;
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
/*      */   private String aae006;
/*      */   private String aae013;
/*      */   private String eac060;
/*      */   private String aab301;
/*      */   private Long hkc176;
/*      */   private Double hkc177;
/*      */   private String aae012;
/*      */   private Date aae217;
/*      */   private Date hkc178;
/*      */   private Long hkc179;
/*      */   private Long hkc180;
/*      */   private Long hkc181;
/*      */   private Double hkc182;
/*      */   private Double hkc183;
/*      */   private String hkc169;
/*      */   private String hkc170;
/*      */   private String hkc171;
/*      */   private String hkc173;
/*      */   private String hkc174;
/*      */   private String hkc175;
/*      */   private String hkc185;
/*      */   private Double hkc186;
/*      */   private String hkc187;
/*      */   private String hkc188;
/*      */   private String hkc142;
/*      */   private Double hkc189;
/*      */   private String hkc200;
/*      */   private Long aaz308;
/*      */   private String Ake010S;
/*      */   private String Ake010E;
/*      */   private String hkc303;
/*      */   private String hkc304;
/*      */   private String hkc301;
/*      */   private List<HKC2DTO> hkc2Data;
/*      */   private List<HK02DTO> hk02Data;
/*      */   private String hkc321;
/*      */   private String hkc322;
/*      */   private Double hkc505;
/*      */   private Double hkc503;
/*      */   private Double hkc502;
/*      */   private Double hkc504;
/*      */   private Double hkc509;
/*      */   private String hkc700;
/*      */   private String hkc701;
/*      */   private String hkc702;
/*      */   
/*      */   public String getHkc700() {
/*  202 */     return this.hkc700;
/*      */   }
/*      */   
/*      */   public void setHkc700(String hkc700) {
/*  206 */     this.hkc700 = hkc700;
/*      */   }
/*      */   
/*      */   public String getHkc701() {
/*  210 */     return this.hkc701;
/*      */   }
/*      */   
/*      */   public void setHkc701(String hkc701) {
/*  214 */     this.hkc701 = hkc701;
/*      */   }
/*      */   
/*      */   public String getHkc702() {
/*  218 */     return this.hkc702;
/*      */   }
/*      */   
/*      */   public void setHkc702(String hkc702) {
/*  222 */     this.hkc702 = hkc702;
/*      */   }
/*      */   
/*      */   public String getAke010S() {
/*  226 */     return this.Ake010S;
/*      */   }
/*      */   
/*      */   public void setAke010S(String ake010S) {
/*  230 */     this.Ake010S = ake010S;
/*      */   }
/*      */   
/*      */   public String getAke010E() {
/*  234 */     return this.Ake010E;
/*      */   }
/*      */   
/*      */   public void setAke010E(String ake010E) {
/*  238 */     this.Ake010E = ake010E;
/*      */   }
/*      */   
/*      */   public Double getHkc502() {
/*  242 */     return this.hkc502;
/*      */   }
/*      */   
/*      */   public void setHkc502(Double hkc502) {
/*  246 */     this.hkc502 = hkc502;
/*      */   }
/*      */   
/*      */   public Double getHkc504() {
/*  250 */     return this.hkc504;
/*      */   }
/*      */   
/*      */   public void setHkc504(Double hkc504) {
/*  254 */     this.hkc504 = hkc504;
/*      */   }
/*      */   
/*      */   public Double getHkc509() {
/*  258 */     return this.hkc509;
/*      */   }
/*      */   
/*      */   public void setHkc509(Double hkc509) {
/*  262 */     this.hkc509 = hkc509;
/*      */   }
/*      */   
/*      */   public Double getHkc503() {
/*  266 */     return this.hkc503;
/*      */   }
/*      */   
/*      */   public void setHkc503(Double hkc503) {
/*  270 */     this.hkc503 = hkc503;
/*      */   }
/*      */   
/*      */   public Double getHkc505() {
/*  274 */     return this.hkc505;
/*      */   }
/*      */   
/*      */   public void setHkc505(Double hkc505) {
/*  278 */     this.hkc505 = hkc505;
/*      */   }
/*      */   
/*      */   public String getHkc322() {
/*  282 */     return this.hkc322;
/*      */   }
/*      */   
/*      */   public void setHkc322(String hkc322) {
/*  286 */     this.hkc322 = hkc322;
/*      */   }
/*      */   
/*      */   public String getHkc321() {
/*  290 */     return this.hkc321;
/*      */   }
/*      */   
/*      */   public void setHkc321(String hkc321) {
/*  294 */     this.hkc321 = hkc321;
/*      */   }
/*      */   
/*      */   public List<HK02DTO> getHk02Data() {
/*  298 */     return this.hk02Data;
/*      */   }
/*      */   
/*      */   public void setHk02Data(List<HK02DTO> hk02Data) {
/*  302 */     this.hk02Data = hk02Data;
/*      */   }
/*      */   
/*      */   public Long getHkc001() {
/*  306 */     return this.hkc001;
/*      */   }
/*      */   
/*      */   public void setHkc001(Long hkc001) {
/*  310 */     this.hkc001 = hkc001;
/*      */   }
/*      */   
/*      */   public Long getAac001() {
/*  314 */     return this.aac001;
/*      */   }
/*      */   
/*      */   public void setAac001(Long aac001) {
/*  318 */     this.aac001 = aac001;
/*      */   }
/*      */   
/*      */   public Double getHkc002() {
/*  322 */     return this.hkc002;
/*      */   }
/*      */   
/*      */   public void setHkc002(Double hkc002) {
/*  326 */     this.hkc002 = hkc002;
/*      */   }
/*      */   
/*      */   public Double getHkc003() {
/*  330 */     return this.hkc003;
/*      */   }
/*      */   
/*      */   public void setHkc003(Double hkc003) {
/*  334 */     this.hkc003 = hkc003;
/*      */   }
/*      */   
/*      */   public String getHkc004() {
/*  338 */     return this.hkc004;
/*      */   }
/*      */   
/*      */   public void setHkc004(String hkc004) {
/*  342 */     this.hkc004 = hkc004;
/*      */   }
/*      */   
/*      */   public String getHkc005() {
/*  346 */     return this.hkc005;
/*      */   }
/*      */   
/*      */   public void setHkc005(String hkc005) {
/*  350 */     this.hkc005 = hkc005;
/*      */   }
/*      */   
/*      */   public Double getHkc006() {
/*  354 */     return this.hkc006;
/*      */   }
/*      */   
/*      */   public void setHkc006(Double hkc006) {
/*  358 */     this.hkc006 = hkc006;
/*      */   }
/*      */   
/*      */   public String getHkc007() {
/*  362 */     return this.hkc007;
/*      */   }
/*      */   
/*      */   public void setHkc007(String hkc007) {
/*  366 */     this.hkc007 = hkc007;
/*      */   }
/*      */   
/*      */   public String getHkc008() {
/*  370 */     return this.hkc008;
/*      */   }
/*      */   
/*      */   public void setHkc008(String hkc008) {
/*  374 */     this.hkc008 = hkc008;
/*      */   }
/*      */   
/*      */   public String getEab009() {
/*  378 */     return this.eab009;
/*      */   }
/*      */   
/*      */   public void setEab009(String eab009) {
/*  382 */     this.eab009 = eab009;
/*      */   }
/*      */   
/*      */   public String getEab030() {
/*  386 */     return this.eab030;
/*      */   }
/*      */   
/*      */   public void setEab030(String eab030) {
/*  390 */     this.eab030 = eab030;
/*      */   }
/*      */   
/*      */   public String getHkc009() {
/*  394 */     return this.hkc009;
/*      */   }
/*      */   
/*      */   public void setHkc009(String hkc009) {
/*  398 */     this.hkc009 = hkc009;
/*      */   }
/*      */   
/*      */   public String getHkc010() {
/*  402 */     return this.hkc010;
/*      */   }
/*      */   
/*      */   public void setHkc010(String hkc010) {
/*  406 */     this.hkc010 = hkc010;
/*      */   }
/*      */   
/*      */   public Long getHkc011() {
/*  410 */     return this.hkc011;
/*      */   }
/*      */   
/*      */   public void setHkc011(Long hkc011) {
/*  414 */     this.hkc011 = hkc011;
/*      */   }
/*      */   
/*      */   public String getHkc012() {
/*  418 */     return this.hkc012;
/*      */   }
/*      */   
/*      */   public void setHkc012(String hkc012) {
/*  422 */     this.hkc012 = hkc012;
/*      */   }
/*      */   
/*      */   public String getHkc013() {
/*  426 */     return this.hkc013;
/*      */   }
/*      */   
/*      */   public void setHkc013(String hkc013) {
/*  430 */     this.hkc013 = hkc013;
/*      */   }
/*      */   
/*      */   public Long getHkc014() {
/*  434 */     return this.hkc014;
/*      */   }
/*      */   
/*      */   public void setHkc014(Long hkc014) {
/*  438 */     this.hkc014 = hkc014;
/*      */   }
/*      */   
/*      */   public String getHkc015() {
/*  442 */     return this.hkc015;
/*      */   }
/*      */   
/*      */   public void setHkc015(String hkc015) {
/*  446 */     this.hkc015 = hkc015;
/*      */   }
/*      */   
/*      */   public String getHkc016() {
/*  450 */     return this.hkc016;
/*      */   }
/*      */   
/*      */   public void setHkc016(String hkc016) {
/*  454 */     this.hkc016 = hkc016;
/*      */   }
/*      */   
/*      */   public String getHkc017() {
/*  458 */     return this.hkc017;
/*      */   }
/*      */   
/*      */   public void setHkc017(String hkc017) {
/*  462 */     this.hkc017 = hkc017;
/*      */   }
/*      */   
/*      */   public Double getHkc018() {
/*  466 */     return this.hkc018;
/*      */   }
/*      */   
/*      */   public void setHkc018(Double hkc018) {
/*  470 */     this.hkc018 = hkc018;
/*      */   }
/*      */   
/*      */   public Double getHkc019() {
/*  474 */     return this.hkc019;
/*      */   }
/*      */   
/*      */   public void setHkc019(Double hkc019) {
/*  478 */     this.hkc019 = hkc019;
/*      */   }
/*      */   
/*      */   public String getHkc020() {
/*  482 */     return this.hkc020;
/*      */   }
/*      */   
/*      */   public void setHkc020(String hkc020) {
/*  486 */     this.hkc020 = hkc020;
/*      */   }
/*      */   
/*      */   public String getHkc021() {
/*  490 */     return this.hkc021;
/*      */   }
/*      */   
/*      */   public void setHkc021(String hkc021) {
/*  494 */     this.hkc021 = hkc021;
/*      */   }
/*      */   
/*      */   public String getHkc022() {
/*  498 */     return this.hkc022;
/*      */   }
/*      */   
/*      */   public void setHkc022(String hkc022) {
/*  502 */     this.hkc022 = hkc022;
/*      */   }
/*      */   
/*      */   public Date getHkc035() {
/*  506 */     return this.hkc035;
/*      */   }
/*      */   
/*      */   public void setHkc035(Date hkc035) {
/*  510 */     this.hkc035 = hkc035;
/*      */   }
/*      */   
/*      */   public String getHkc036() {
/*  514 */     return this.hkc036;
/*      */   }
/*      */   
/*      */   public void setHkc036(String hkc036) {
/*  518 */     this.hkc036 = hkc036;
/*      */   }
/*      */   
/*      */   public String getHkc037() {
/*  522 */     return this.hkc037;
/*      */   }
/*      */   
/*      */   public void setHkc037(String hkc037) {
/*  526 */     this.hkc037 = hkc037;
/*      */   }
/*      */   
/*      */   public Long getAaz002() {
/*  530 */     return this.aaz002;
/*      */   }
/*      */   
/*      */   public void setAaz002(Long aaz002) {
/*  534 */     this.aaz002 = aaz002;
/*      */   }
/*      */   
/*      */   public String getAae100() {
/*  538 */     return this.aae100;
/*      */   }
/*      */   
/*      */   public void setAae100(String aae100) {
/*  542 */     this.aae100 = aae100;
/*      */   }
/*      */   
/*      */   public Long getHkc055() {
/*  546 */     return this.hkc055;
/*      */   }
/*      */   
/*      */   public void setHkc055(Long hkc055) {
/*  550 */     this.hkc055 = hkc055;
/*      */   }
/*      */   
/*      */   public Double getHkc056() {
/*  554 */     return this.hkc056;
/*      */   }
/*      */   
/*      */   public void setHkc056(Double hkc056) {
/*  558 */     this.hkc056 = hkc056;
/*      */   }
/*      */   
/*      */   public Double getHkc057() {
/*  562 */     return this.hkc057;
/*      */   }
/*      */   
/*      */   public void setHkc057(Double hkc057) {
/*  566 */     this.hkc057 = hkc057;
/*      */   }
/*      */   
/*      */   public String getHkc058() {
/*  570 */     return this.hkc058;
/*      */   }
/*      */   
/*      */   public void setHkc058(String hkc058) {
/*  574 */     this.hkc058 = hkc058;
/*      */   }
/*      */   
/*      */   public Long getHkc059() {
/*  578 */     return this.hkc059;
/*      */   }
/*      */   
/*      */   public void setHkc059(Long hkc059) {
/*  582 */     this.hkc059 = hkc059;
/*      */   }
/*      */   
/*      */   public String getHkc060() {
/*  586 */     return this.hkc060;
/*      */   }
/*      */   
/*      */   public void setHkc060(String hkc060) {
/*  590 */     this.hkc060 = hkc060;
/*      */   }
/*      */   
/*      */   public String getHkc061() {
/*  594 */     return this.hkc061;
/*      */   }
/*      */   
/*      */   public void setHkc061(String hkc061) {
/*  598 */     this.hkc061 = hkc061;
/*      */   }
/*      */   
/*      */   public String getHkc062() {
/*  602 */     return this.hkc062;
/*      */   }
/*      */   
/*      */   public void setHkc062(String hkc062) {
/*  606 */     this.hkc062 = hkc062;
/*      */   }
/*      */   
/*      */   public Double getHkc063() {
/*  610 */     return this.hkc063;
/*      */   }
/*      */   
/*      */   public void setHkc063(Double hkc063) {
/*  614 */     this.hkc063 = hkc063;
/*      */   }
/*      */   
/*      */   public Double getHkc064() {
/*  618 */     return this.hkc064;
/*      */   }
/*      */   
/*      */   public void setHkc064(Double hkc064) {
/*  622 */     this.hkc064 = hkc064;
/*      */   }
/*      */   
/*      */   public Double getHkc065() {
/*  626 */     return this.hkc065;
/*      */   }
/*      */   
/*      */   public void setHkc065(Double hkc065) {
/*  630 */     this.hkc065 = hkc065;
/*      */   }
/*      */   
/*      */   public Double getHkc066() {
/*  634 */     return this.hkc066;
/*      */   }
/*      */   
/*      */   public void setHkc066(Double hkc066) {
/*  638 */     this.hkc066 = hkc066;
/*      */   }
/*      */   
/*      */   public Double getHkc067() {
/*  642 */     return this.hkc067;
/*      */   }
/*      */   
/*      */   public void setHkc067(Double hkc067) {
/*  646 */     this.hkc067 = hkc067;
/*      */   }
/*      */   
/*      */   public String getHkc070() {
/*  650 */     return this.hkc070;
/*      */   }
/*      */   
/*      */   public void setHkc070(String hkc070) {
/*  654 */     this.hkc070 = hkc070;
/*      */   }
/*      */   
/*      */   public String getHkc071() {
/*  658 */     return this.hkc071;
/*      */   }
/*      */   
/*      */   public void setHkc071(String hkc071) {
/*  662 */     this.hkc071 = hkc071;
/*      */   }
/*      */   
/*      */   public Double getHkc038() {
/*  666 */     return this.hkc038;
/*      */   }
/*      */   
/*      */   public void setHkc038(Double hkc038) {
/*  670 */     this.hkc038 = hkc038;
/*      */   }
/*      */   
/*      */   public Double getHkc039() {
/*  674 */     return this.hkc039;
/*      */   }
/*      */   
/*      */   public void setHkc039(Double hkc039) {
/*  678 */     this.hkc039 = hkc039;
/*      */   }
/*      */   
/*      */   public Double getHkc040() {
/*  682 */     return this.hkc040;
/*      */   }
/*      */   
/*      */   public void setHkc040(Double hkc040) {
/*  686 */     this.hkc040 = hkc040;
/*      */   }
/*      */   
/*      */   public Double getHkc041() {
/*  690 */     return this.hkc041;
/*      */   }
/*      */   
/*      */   public void setHkc041(Double hkc041) {
/*  694 */     this.hkc041 = hkc041;
/*      */   }
/*      */   
/*      */   public Double getHkc042() {
/*  698 */     return this.hkc042;
/*      */   }
/*      */   
/*      */   public void setHkc042(Double hkc042) {
/*  702 */     this.hkc042 = hkc042;
/*      */   }
/*      */   
/*      */   public Double getHkc043() {
/*  706 */     return this.hkc043;
/*      */   }
/*      */   
/*      */   public void setHkc043(Double hkc043) {
/*  710 */     this.hkc043 = hkc043;
/*      */   }
/*      */   
/*      */   public Double getHkc044() {
/*  714 */     return this.hkc044;
/*      */   }
/*      */   
/*      */   public void setHkc044(Double hkc044) {
/*  718 */     this.hkc044 = hkc044;
/*      */   }
/*      */   
/*      */   public Double getHkc045() {
/*  722 */     return this.hkc045;
/*      */   }
/*      */   
/*      */   public void setHkc045(Double hkc045) {
/*  726 */     this.hkc045 = hkc045;
/*      */   }
/*      */   
/*      */   public Double getHkc046() {
/*  730 */     return this.hkc046;
/*      */   }
/*      */   
/*      */   public void setHkc046(Double hkc046) {
/*  734 */     this.hkc046 = hkc046;
/*      */   }
/*      */   
/*      */   public Double getHkc047() {
/*  738 */     return this.hkc047;
/*      */   }
/*      */   
/*      */   public void setHkc047(Double hkc047) {
/*  742 */     this.hkc047 = hkc047;
/*      */   }
/*      */   
/*      */   public Double getHkc048() {
/*  746 */     return this.hkc048;
/*      */   }
/*      */   
/*      */   public void setHkc048(Double hkc048) {
/*  750 */     this.hkc048 = hkc048;
/*      */   }
/*      */   
/*      */   public Double getHkc049() {
/*  754 */     return this.hkc049;
/*      */   }
/*      */   
/*      */   public void setHkc049(Double hkc049) {
/*  758 */     this.hkc049 = hkc049;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<HKC2DTO> getHkc2Data() {
/*  768 */     return this.hkc2Data;
/*      */   }
/*      */   
/*      */   public void setHkc2Data(List<HKC2DTO> hkc2Data) {
/*  772 */     this.hkc2Data = hkc2Data;
/*      */   }
/*      */   
/*      */   public String getHkc050() {
/*  776 */     return this.hkc050;
/*      */   }
/*      */   
/*      */   public void setHkc050(String hkc050) {
/*  780 */     this.hkc050 = hkc050;
/*      */   }
/*      */   
/*      */   public String getHkc051() {
/*  784 */     return this.hkc051;
/*      */   }
/*      */   
/*      */   public void setHkc051(String hkc051) {
/*  788 */     this.hkc051 = hkc051;
/*      */   }
/*      */   
/*      */   public String getHkc052() {
/*  792 */     return this.hkc052;
/*      */   }
/*      */   
/*      */   public void setHkc052(String hkc052) {
/*  796 */     this.hkc052 = hkc052;
/*      */   }
/*      */   
/*      */   public String getHkc053() {
/*  800 */     return this.hkc053;
/*      */   }
/*      */   
/*      */   public void setHkc053(String hkc053) {
/*  804 */     this.hkc053 = hkc053;
/*      */   }
/*      */   
/*      */   public String getHkc075() {
/*  808 */     return this.hkc075;
/*      */   }
/*      */   
/*      */   public void setHkc075(String hkc075) {
/*  812 */     this.hkc075 = hkc075;
/*      */   }
/*      */   
/*      */   public String getHkc076() {
/*  816 */     return this.hkc076;
/*      */   }
/*      */   
/*      */   public void setHkc076(String hkc076) {
/*  820 */     this.hkc076 = hkc076;
/*      */   }
/*      */   
/*      */   public Double getHkc077() {
/*  824 */     return this.hkc077;
/*      */   }
/*      */   
/*      */   public void setHkc077(Double hkc077) {
/*  828 */     this.hkc077 = hkc077;
/*      */   }
/*      */   
/*      */   public String getHkc078() {
/*  832 */     return this.hkc078;
/*      */   }
/*      */   
/*      */   public void setHkc078(String hkc078) {
/*  836 */     this.hkc078 = hkc078;
/*      */   }
/*      */   
/*      */   public String getHkc079() {
/*  840 */     return this.hkc079;
/*      */   }
/*      */   
/*      */   public void setHkc079(String hkc079) {
/*  844 */     this.hkc079 = hkc079;
/*      */   }
/*      */   
/*      */   public String getAac003() {
/*  848 */     return this.aac003;
/*      */   }
/*      */   
/*      */   public void setAac003(String aac003) {
/*  852 */     this.aac003 = aac003;
/*      */   }
/*      */   
/*      */   public String getAae135() {
/*  856 */     return this.aae135;
/*      */   }
/*      */   
/*      */   public void setAae135(String aae135) {
/*  860 */     this.aae135 = aae135;
/*      */   }
/*      */   
/*      */   public String getAac004() {
/*  864 */     return this.aac004;
/*      */   }
/*      */   
/*      */   public void setAac004(String aac004) {
/*  868 */     this.aac004 = aac004;
/*      */   }
/*      */   
/*      */   public String getAac006() {
/*  872 */     return this.aac006;
/*      */   }
/*      */   
/*      */   public void setAac006(String aac006) {
/*  876 */     this.aac006 = aac006;
/*      */   }
/*      */   
/*      */   public String getHkc078_z() {
/*  880 */     return this.hkc078_z;
/*      */   }
/*      */   
/*      */   public void setHkc078_z(String hkc078_z) {
/*  884 */     this.hkc078_z = hkc078_z;
/*      */   }
/*      */   
/*      */   public String getHkc079_z() {
/*  888 */     return this.hkc079_z;
/*      */   }
/*      */   
/*      */   public void setHkc079_z(String hkc079_z) {
/*  892 */     this.hkc079_z = hkc079_z;
/*      */   }
/*      */   
/*      */   public String getHkc037_z() {
/*  896 */     return this.hkc037_z;
/*      */   }
/*      */   
/*      */   public void setHkc037_z(String hkc037_z) {
/*  900 */     this.hkc037_z = hkc037_z;
/*      */   }
/*      */   
/*      */   public String getHkc052_z() {
/*  904 */     return this.hkc052_z;
/*      */   }
/*      */   
/*      */   public void setHkc052_z(String hkc052_z) {
/*  908 */     this.hkc052_z = hkc052_z;
/*      */   }
/*      */   
/*      */   public String getHkc078_q() {
/*  912 */     return this.hkc078_q;
/*      */   }
/*      */   
/*      */   public void setHkc078_q(String hkc078_q) {
/*  916 */     this.hkc078_q = hkc078_q;
/*      */   }
/*      */   
/*      */   public String getHkc079_q() {
/*  920 */     return this.hkc079_q;
/*      */   }
/*      */   
/*      */   public void setHkc079_q(String hkc079_q) {
/*  924 */     this.hkc079_q = hkc079_q;
/*      */   }
/*      */   
/*      */   public String getHkc054() {
/*  928 */     return this.hkc054;
/*      */   }
/*      */   
/*      */   public void setHkc054(String hkc054) {
/*  932 */     this.hkc054 = hkc054;
/*      */   }
/*      */   
/*      */   public String getAae145() {
/*  936 */     return this.aae145;
/*      */   }
/*      */   
/*      */   public void setAae145(String aae145) {
/*  940 */     this.aae145 = aae145;
/*      */   }
/*      */   
/*      */   public String getAae010() {
/*  944 */     return this.aae010;
/*      */   }
/*      */   
/*      */   public void setAae010(String aae010) {
/*  948 */     this.aae010 = aae010;
/*      */   }
/*      */   
/*      */   public String getAae008() {
/*  952 */     return this.aae008;
/*      */   }
/*      */   
/*      */   public void setAae008(String aae008) {
/*  956 */     this.aae008 = aae008;
/*      */   }
/*      */   
/*      */   public String getEac061() {
/*  960 */     return this.eac061;
/*      */   }
/*      */   
/*      */   public void setEac061(String eac061) {
/*  964 */     this.eac061 = eac061;
/*      */   }
/*      */   
/*      */   public String getHkc090() {
/*  968 */     return this.hkc090;
/*      */   }
/*      */   
/*      */   public void setHkc090(String hkc090) {
/*  972 */     this.hkc090 = hkc090;
/*      */   }
/*      */   
/*      */   public Double getHkc091() {
/*  976 */     return this.hkc091;
/*      */   }
/*      */   
/*      */   public void setHkc091(Double hkc091) {
/*  980 */     this.hkc091 = hkc091;
/*      */   }
/*      */   
/*      */   public Double getHkc092() {
/*  984 */     return this.hkc092;
/*      */   }
/*      */   
/*      */   public void setHkc092(Double hkc092) {
/*  988 */     this.hkc092 = hkc092;
/*      */   }
/*      */   
/*      */   public Double getHkc093() {
/*  992 */     return this.hkc093;
/*      */   }
/*      */   
/*      */   public void setHkc093(Double hkc093) {
/*  996 */     this.hkc093 = hkc093;
/*      */   }
/*      */   
/*      */   public Double getHkc094() {
/* 1000 */     return this.hkc094;
/*      */   }
/*      */   
/*      */   public void setHkc094(Double hkc094) {
/* 1004 */     this.hkc094 = hkc094;
/*      */   }
/*      */   
/*      */   public Double getHkc095() {
/* 1008 */     return this.hkc095;
/*      */   }
/*      */   
/*      */   public void setHkc095(Double hkc095) {
/* 1012 */     this.hkc095 = hkc095;
/*      */   }
/*      */   
/*      */   public Double getHkc096() {
/* 1016 */     return this.hkc096;
/*      */   }
/*      */   
/*      */   public void setHkc096(Double hkc096) {
/* 1020 */     this.hkc096 = hkc096;
/*      */   }
/*      */   
/*      */   public Long getHkc097() {
/* 1024 */     return this.hkc097;
/*      */   }
/*      */   
/*      */   public void setHkc097(Long hkc097) {
/* 1028 */     this.hkc097 = hkc097;
/*      */   }
/*      */   
/*      */   public Double getHkc098() {
/* 1032 */     return this.hkc098;
/*      */   }
/*      */   
/*      */   public void setHkc098(Double hkc098) {
/* 1036 */     this.hkc098 = hkc098;
/*      */   }
/*      */   
/*      */   public String getAae013() {
/* 1040 */     return this.aae013;
/*      */   }
/*      */   
/*      */   public void setAae013(String aae013) {
/* 1044 */     this.aae013 = aae013;
/*      */   }
/*      */   
/*      */   public String getEac060() {
/* 1048 */     return this.eac060;
/*      */   }
/*      */   
/*      */   public void setEac060(String eac060) {
/* 1052 */     this.eac060 = eac060;
/*      */   }
/*      */   
/*      */   public String getAae006() {
/* 1056 */     return this.aae006;
/*      */   }
/*      */   
/*      */   public void setAae006(String aae006) {
/* 1060 */     this.aae006 = aae006;
/*      */   }
/*      */   
/*      */   public String getAab301() {
/* 1064 */     return this.aab301;
/*      */   }
/*      */   
/*      */   public void setAab301(String aab301) {
/* 1068 */     this.aab301 = aab301;
/*      */   }
/*      */   
/*      */   public Long getHkc176() {
/* 1072 */     return this.hkc176;
/*      */   }
/*      */   
/*      */   public void setHkc176(Long hkc176) {
/* 1076 */     this.hkc176 = hkc176;
/*      */   }
/*      */   
/*      */   public Double getHkc177() {
/* 1080 */     return this.hkc177;
/*      */   }
/*      */   
/*      */   public void setHkc177(Double hkc177) {
/* 1084 */     this.hkc177 = hkc177;
/*      */   }
/*      */   
/*      */   public String getAae012() {
/* 1088 */     return this.aae012;
/*      */   }
/*      */   
/*      */   public void setAae012(String aae012) {
/* 1092 */     this.aae012 = aae012;
/*      */   }
/*      */   
/*      */   public Date getAae217() {
/* 1096 */     return this.aae217;
/*      */   }
/*      */   
/*      */   public void setAae217(Date aae217) {
/* 1100 */     this.aae217 = aae217;
/*      */   }
/*      */   
/*      */   public Date getHkc178() {
/* 1104 */     return this.hkc178;
/*      */   }
/*      */   
/*      */   public void setHkc178(Date hkc178) {
/* 1108 */     this.hkc178 = hkc178;
/*      */   }
/*      */   
/*      */   public Long getHkc179() {
/* 1112 */     return this.hkc179;
/*      */   }
/*      */   
/*      */   public void setHkc179(Long hkc179) {
/* 1116 */     this.hkc179 = hkc179;
/*      */   }
/*      */   
/*      */   public Long getHkc180() {
/* 1120 */     return this.hkc180;
/*      */   }
/*      */   
/*      */   public void setHkc180(Long hkc180) {
/* 1124 */     this.hkc180 = hkc180;
/*      */   }
/*      */   
/*      */   public Long getHkc181() {
/* 1128 */     return this.hkc181;
/*      */   }
/*      */   
/*      */   public void setHkc181(Long hkc181) {
/* 1132 */     this.hkc181 = hkc181;
/*      */   }
/*      */   
/*      */   public Double getHkc182() {
/* 1136 */     return this.hkc182;
/*      */   }
/*      */   
/*      */   public void setHkc182(Double hkc182) {
/* 1140 */     this.hkc182 = hkc182;
/*      */   }
/*      */   
/*      */   public Double getHkc183() {
/* 1144 */     return this.hkc183;
/*      */   }
/*      */   
/*      */   public void setHkc183(Double hkc183) {
/* 1148 */     this.hkc183 = hkc183;
/*      */   }
/*      */   
/*      */   public String getHkc169() {
/* 1152 */     return this.hkc169;
/*      */   }
/*      */   
/*      */   public void setHkc169(String hkc169) {
/* 1156 */     this.hkc169 = hkc169;
/*      */   }
/*      */   
/*      */   public String getHkc170() {
/* 1160 */     return this.hkc170;
/*      */   }
/*      */   
/*      */   public void setHkc170(String hkc170) {
/* 1164 */     this.hkc170 = hkc170;
/*      */   }
/*      */   
/*      */   public String getHkc171() {
/* 1168 */     return this.hkc171;
/*      */   }
/*      */   
/*      */   public void setHkc171(String hkc171) {
/* 1172 */     this.hkc171 = hkc171;
/*      */   }
/*      */   
/*      */   public String getHkc173() {
/* 1176 */     return this.hkc173;
/*      */   }
/*      */   
/*      */   public void setHkc173(String hkc173) {
/* 1180 */     this.hkc173 = hkc173;
/*      */   }
/*      */   
/*      */   public String getHkc174() {
/* 1184 */     return this.hkc174;
/*      */   }
/*      */   
/*      */   public void setHkc174(String hkc174) {
/* 1188 */     this.hkc174 = hkc174;
/*      */   }
/*      */   
/*      */   public String getHkc175() {
/* 1192 */     return this.hkc175;
/*      */   }
/*      */   
/*      */   public void setHkc175(String hkc175) {
/* 1196 */     this.hkc175 = hkc175;
/*      */   }
/*      */   
/*      */   public String getHkc185() {
/* 1200 */     return this.hkc185;
/*      */   }
/*      */   
/*      */   public void setHkc185(String hkc185) {
/* 1204 */     this.hkc185 = hkc185;
/*      */   }
/*      */   
/*      */   public Double getHkc186() {
/* 1208 */     return this.hkc186;
/*      */   }
/*      */   
/*      */   public void setHkc186(Double hkc186) {
/* 1212 */     this.hkc186 = hkc186;
/*      */   }
/*      */   
/*      */   public String getHkc187() {
/* 1216 */     return this.hkc187;
/*      */   }
/*      */   
/*      */   public void setHkc187(String hkc187) {
/* 1220 */     this.hkc187 = hkc187;
/*      */   }
/*      */   
/*      */   public String getHkc188() {
/* 1224 */     return this.hkc188;
/*      */   }
/*      */   
/*      */   public void setHkc188(String hkc188) {
/* 1228 */     this.hkc188 = hkc188;
/*      */   }
/*      */   
/*      */   public String getHkc142() {
/* 1232 */     return this.hkc142;
/*      */   }
/*      */   
/*      */   public void setHkc142(String hkc142) {
/* 1236 */     this.hkc142 = hkc142;
/*      */   }
/*      */   
/*      */   public Long getHkc143() {
/* 1240 */     return this.hkc143;
/*      */   }
/*      */   
/*      */   public void setHkc143(Long hkc143) {
/* 1244 */     this.hkc143 = hkc143;
/*      */   }
/*      */   
/*      */   public Double getHkc144() {
/* 1248 */     return this.hkc144;
/*      */   }
/*      */   
/*      */   public void setHkc144(Double hkc144) {
/* 1252 */     this.hkc144 = hkc144;
/*      */   }
/*      */   
/*      */   public Double getHkc145() {
/* 1256 */     return this.hkc145;
/*      */   }
/*      */   
/*      */   public void setHkc145(Double hkc145) {
/* 1260 */     this.hkc145 = hkc145;
/*      */   }
/*      */   
/*      */   public Double getHkc146() {
/* 1264 */     return this.hkc146;
/*      */   }
/*      */   
/*      */   public void setHkc146(Double hkc146) {
/* 1268 */     this.hkc146 = hkc146;
/*      */   }
/*      */   
/*      */   public String getHkc147() {
/* 1272 */     return this.hkc147;
/*      */   }
/*      */   
/*      */   public void setHkc147(String hkc147) {
/* 1276 */     this.hkc147 = hkc147;
/*      */   }
/*      */   
/*      */   public String getHkc148() {
/* 1280 */     return this.hkc148;
/*      */   }
/*      */   
/*      */   public void setHkc148(String hkc148) {
/* 1284 */     this.hkc148 = hkc148;
/*      */   }
/*      */   
/*      */   public String getHkc149() {
/* 1288 */     return this.hkc149;
/*      */   }
/*      */   
/*      */   public void setHkc149(String hkc149) {
/* 1292 */     this.hkc149 = hkc149;
/*      */   }
/*      */   
/*      */   public String getHkc150() {
/* 1296 */     return this.hkc150;
/*      */   }
/*      */   
/*      */   public void setHkc150(String hkc150) {
/* 1300 */     this.hkc150 = hkc150;
/*      */   }
/*      */   
/*      */   public String getHkc151() {
/* 1304 */     return this.hkc151;
/*      */   }
/*      */   
/*      */   public void setHkc151(String hkc151) {
/* 1308 */     this.hkc151 = hkc151;
/*      */   }
/*      */   
/*      */   public String getHkc152() {
/* 1312 */     return this.hkc152;
/*      */   }
/*      */   
/*      */   public void setHkc152(String hkc152) {
/* 1316 */     this.hkc152 = hkc152;
/*      */   }
/*      */   
/*      */   public String getHkc153() {
/* 1320 */     return this.hkc153;
/*      */   }
/*      */   
/*      */   public void setHkc153(String hkc153) {
/* 1324 */     this.hkc153 = hkc153;
/*      */   }
/*      */   
/*      */   public Double getHkc154() {
/* 1328 */     return this.hkc154;
/*      */   }
/*      */   
/*      */   public void setHkc154(Double hkc154) {
/* 1332 */     this.hkc154 = hkc154;
/*      */   }
/*      */   
/*      */   public Double getHkc155() {
/* 1336 */     return this.hkc155;
/*      */   }
/*      */   
/*      */   public void setHkc155(Double hkc155) {
/* 1340 */     this.hkc155 = hkc155;
/*      */   }
/*      */   
/*      */   public String getHkc156() {
/* 1344 */     return this.hkc156;
/*      */   }
/*      */   
/*      */   public void setHkc156(String hkc156) {
/* 1348 */     this.hkc156 = hkc156;
/*      */   }
/*      */   
/*      */   public String getHkc157() {
/* 1352 */     return this.hkc157;
/*      */   }
/*      */   
/*      */   public void setHkc157(String hkc157) {
/* 1356 */     this.hkc157 = hkc157;
/*      */   }
/*      */   
/*      */   public String getHkc158() {
/* 1360 */     return this.hkc158;
/*      */   }
/*      */   
/*      */   public void setHkc158(String hkc158) {
/* 1364 */     this.hkc158 = hkc158;
/*      */   }
/*      */   
/*      */   public String getHkc159() {
/* 1368 */     return this.hkc159;
/*      */   }
/*      */   
/*      */   public void setHkc159(String hkc159) {
/* 1372 */     this.hkc159 = hkc159;
/*      */   }
/*      */   
/*      */   public String getHkc160() {
/* 1376 */     return this.hkc160;
/*      */   }
/*      */   
/*      */   public void setHkc160(String hkc160) {
/* 1380 */     this.hkc160 = hkc160;
/*      */   }
/*      */   
/*      */   public Double getHkc161() {
/* 1384 */     return this.hkc161;
/*      */   }
/*      */   
/*      */   public void setHkc161(Double hkc161) {
/* 1388 */     this.hkc161 = hkc161;
/*      */   }
/*      */   
/*      */   public Double getHkc162() {
/* 1392 */     return this.hkc162;
/*      */   }
/*      */   
/*      */   public void setHkc162(Double hkc162) {
/* 1396 */     this.hkc162 = hkc162;
/*      */   }
/*      */   
/*      */   public Double getHkc163() {
/* 1400 */     return this.hkc163;
/*      */   }
/*      */   
/*      */   public void setHkc163(Double hkc163) {
/* 1404 */     this.hkc163 = hkc163;
/*      */   }
/*      */   
/*      */   public Double getHkc164() {
/* 1408 */     return this.hkc164;
/*      */   }
/*      */   
/*      */   public void setHkc164(Double hkc164) {
/* 1412 */     this.hkc164 = hkc164;
/*      */   }
/*      */   
/*      */   public String getHkc165() {
/* 1416 */     return this.hkc165;
/*      */   }
/*      */   
/*      */   public void setHkc165(String hkc165) {
/* 1420 */     this.hkc165 = hkc165;
/*      */   }
/*      */   
/*      */   public String getHkc166() {
/* 1424 */     return this.hkc166;
/*      */   }
/*      */   
/*      */   public void setHkc166(String hkc166) {
/* 1428 */     this.hkc166 = hkc166;
/*      */   }
/*      */   
/*      */   public Double getHkc189() {
/* 1432 */     return this.hkc189;
/*      */   }
/*      */   
/*      */   public void setHkc189(Double hkc189) {
/* 1436 */     this.hkc189 = hkc189;
/*      */   }
/*      */   
/*      */   public String getHkc200() {
/* 1440 */     return this.hkc200;
/*      */   }
/*      */   
/*      */   public void setHkc200(String hkc200) {
/* 1444 */     this.hkc200 = hkc200;
/*      */   }
/*      */   
/*      */   public Long getAaz308() {
/* 1448 */     return this.aaz308;
/*      */   }
/*      */   
/*      */   public void setAaz308(Long aaz308) {
/* 1452 */     this.aaz308 = aaz308;
/*      */   }
/*      */   
/*      */   public String getHkc303() {
/* 1456 */     return this.hkc303;
/*      */   }
/*      */   
/*      */   public void setHkc303(String hkc303) {
/* 1460 */     this.hkc303 = hkc303;
/*      */   }
/*      */   
/*      */   public String getHkc304() {
/* 1464 */     return this.hkc304;
/*      */   }
/*      */   
/*      */   public void setHkc304(String hkc304) {
/* 1468 */     this.hkc304 = hkc304;
/*      */   }
/*      */   
/*      */   public String getHkc301() {
/* 1472 */     return this.hkc301;
/*      */   }
/*      */   
/*      */   public void setHkc301(String hkc301) {
/* 1476 */     this.hkc301 = hkc301;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\inforeg\AlterInfoDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
