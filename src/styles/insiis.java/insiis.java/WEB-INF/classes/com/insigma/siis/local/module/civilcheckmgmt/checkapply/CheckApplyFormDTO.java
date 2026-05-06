/*      */ package WEB.com.insigma.siis.local.module.civilcheckmgmt.checkapply;
/*      */ 
/*      */ import com.insigma.siis.local.module.cooperativemedicalcare.civilmedreimbursed.MedExpensesDTO;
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
/*      */ public class CheckApplyFormDTO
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
/*      */   private String aaa121;
/*      */   private Long aaz002;
/*      */   private String aab301;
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
/*      */   private String hkc309;
/*      */   private String hkc2Data;
/*      */   private String hk11Data;
/*      */   private String hk12Data;
/*      */   private String flag;
/*      */   private String hkc301;
/*      */   private String hkc321;
/*      */   private String hkc322;
/*      */   private boolean checked;
/*      */   private String eac001;
/*      */   private String aab004;
/*      */   private String aae044;
/*      */   private Double ekb065;
/*      */   private Long aaz216;
/*      */   private Long aae283;
/*      */   private Long aaz217;
/*      */   private String expcla;
/*      */   private String akc194;
/*      */   private Long aaz308;
/*      */   private Long aaz001;
/*      */   private Long aae030;
/*      */   private Long aae031;
/*      */   private String hkc304;
/*      */   private String ake010S;
/*      */   private String ake010E;
/*      */   private String ake010ST;
/*      */   private String ake010ET;
/*      */   private String ake010SC;
/*      */   private String ake010EC;
/*      */   private Long aaz308_kc25;
/*      */   private Long aaz308_hk25;
/*      */   private String acn67Data;
/*      */   private String HK60Data;
/*      */   private Long opseno;
/*      */   private Long functionid;
/*      */   private Double expsum;
/*      */   private List<MedExpensesDTO> expData;
/*      */   private String gridexpData;
/*      */   private String bxyxqBZ;
/*      */   private String checktest;
/*      */   private Double ekb007;
/*      */   private Long aae030a;
/*      */   private Long aae031a;
/*      */   private String jtaac001;
/*      */   private String tsyylb;
/*      */   private Double gxzc;
/*      */   private Double tsyyfy;
/*      */   private Double jxxf;
/*      */   private String qtyl;
/*      */   private Double qtylje;
/*      */   private String imanaddress;
/*      */   private String acceptno;
/*      */   private String hdpc;
/*      */   private String hkc700;
/*      */   private String hkc701;
/*      */   private String hkc702;
/*      */   
/*      */   public String getHkc700() {
/*  222 */     return this.hkc700;
/*      */   }
/*      */   public void setHkc700(String hkc700) {
/*  225 */     this.hkc700 = hkc700;
/*      */   }
/*      */   public String getHkc701() {
/*  228 */     return this.hkc701;
/*      */   }
/*      */   public void setHkc701(String hkc701) {
/*  231 */     this.hkc701 = hkc701;
/*      */   }
/*      */   public String getHkc702() {
/*  234 */     return this.hkc702;
/*      */   }
/*      */   public void setHkc702(String hkc702) {
/*  237 */     this.hkc702 = hkc702;
/*      */   }
/*      */   public String getHdpc() {
/*  240 */     return this.hdpc;
/*      */   }
/*      */   public void setHdpc(String hdpc) {
/*  243 */     this.hdpc = hdpc;
/*      */   }
/*      */   public String getImanaddress() {
/*  246 */     return this.imanaddress;
/*      */   }
/*      */   public void setImanaddress(String imanaddress) {
/*  249 */     this.imanaddress = imanaddress;
/*      */   }
/*      */   public String getAcceptno() {
/*  252 */     return this.acceptno;
/*      */   }
/*      */   public void setAcceptno(String acceptno) {
/*  255 */     this.acceptno = acceptno;
/*      */   }
/*      */   public String getQtyl() {
/*  258 */     return this.qtyl;
/*      */   }
/*      */   public void setQtyl(String qtyl) {
/*  261 */     this.qtyl = qtyl;
/*      */   }
/*      */   public Double getQtylje() {
/*  264 */     return this.qtylje;
/*      */   }
/*      */   public void setQtylje(Double qtylje) {
/*  267 */     this.qtylje = qtylje;
/*      */   }
/*      */   public String getAke010SC() {
/*  270 */     return this.ake010SC;
/*      */   }
/*      */   public void setAke010SC(String ake010SC) {
/*  273 */     this.ake010SC = ake010SC;
/*      */   }
/*      */   public String getAke010EC() {
/*  276 */     return this.ake010EC;
/*      */   }
/*      */   public void setAke010EC(String ake010EC) {
/*  279 */     this.ake010EC = ake010EC;
/*      */   }
/*      */   public String getTsyylb() {
/*  282 */     return this.tsyylb;
/*      */   }
/*      */   public void setTsyylb(String tsyylb) {
/*  285 */     this.tsyylb = tsyylb;
/*      */   }
/*      */   public Double getGxzc() {
/*  288 */     return this.gxzc;
/*      */   }
/*      */   public void setGxzc(Double gxzc) {
/*  291 */     this.gxzc = gxzc;
/*      */   }
/*      */   public Double getTsyyfy() {
/*  294 */     return this.tsyyfy;
/*      */   }
/*      */   public void setTsyyfy(Double tsyyfy) {
/*  297 */     this.tsyyfy = tsyyfy;
/*      */   }
/*      */   public Double getJxxf() {
/*  300 */     return this.jxxf;
/*      */   }
/*      */   public void setJxxf(Double jxxf) {
/*  303 */     this.jxxf = jxxf;
/*      */   }
/*      */   public String getJtaac001() {
/*  306 */     return this.jtaac001;
/*      */   }
/*      */   public void setJtaac001(String jtaac001) {
/*  309 */     this.jtaac001 = jtaac001;
/*      */   }
/*      */   public String getHK60Data() {
/*  312 */     return this.HK60Data;
/*      */   }
/*      */   public void setHK60Data(String data) {
/*  315 */     this.HK60Data = data;
/*      */   }
/*      */   public Long getAae030a() {
/*  318 */     return this.aae030a;
/*      */   }
/*      */   public void setAae030a(Long aae030a) {
/*  321 */     this.aae030a = aae030a;
/*      */   }
/*      */   public Long getAae031a() {
/*  324 */     return this.aae031a;
/*      */   }
/*      */   public void setAae031a(Long aae031a) {
/*  327 */     this.aae031a = aae031a;
/*      */   }
/*      */   public String getChecktest() {
/*  330 */     return this.checktest;
/*      */   }
/*      */   public void setChecktest(String checktest) {
/*  333 */     this.checktest = checktest;
/*      */   }
/*      */   public Long getOpseno() {
/*  336 */     return this.opseno;
/*      */   }
/*      */   public void setOpseno(Long opseno) {
/*  339 */     this.opseno = opseno;
/*      */   }
/*      */   public Long getFunctionid() {
/*  342 */     return this.functionid;
/*      */   }
/*      */   public void setFunctionid(Long functionid) {
/*  345 */     this.functionid = functionid;
/*      */   }
/*      */   public Double getExpsum() {
/*  348 */     return this.expsum;
/*      */   }
/*      */   public void setExpsum(Double expsum) {
/*  351 */     this.expsum = expsum;
/*      */   }
/*      */   public List<MedExpensesDTO> getExpData() {
/*  354 */     return this.expData;
/*      */   }
/*      */   public void setExpData(List<MedExpensesDTO> expData) {
/*  357 */     this.expData = expData;
/*      */   }
/*      */   public String getGridexpData() {
/*  360 */     return this.gridexpData;
/*      */   }
/*      */   public void setGridexpData(String gridexpData) {
/*  363 */     this.gridexpData = gridexpData;
/*      */   }
/*      */   public String getBxyxqBZ() {
/*  366 */     return this.bxyxqBZ;
/*      */   }
/*      */   public void setBxyxqBZ(String bxyxqBZ) {
/*  369 */     this.bxyxqBZ = bxyxqBZ;
/*      */   }
/*      */   public String getAab301() {
/*  372 */     return this.aab301;
/*      */   }
/*      */   public void setAab301(String aab301) {
/*  375 */     this.aab301 = aab301;
/*      */   }
/*      */   public String getAaa121() {
/*  378 */     return this.aaa121;
/*      */   }
/*      */   public void setAaa121(String aaa121) {
/*  381 */     this.aaa121 = aaa121;
/*      */   }
/*      */   public Long getAaz002() {
/*  384 */     return this.aaz002;
/*      */   }
/*      */   public void setAaz002(Long aaz002) {
/*  387 */     this.aaz002 = aaz002;
/*      */   }
/*      */   public String getHkc053() {
/*  390 */     return this.hkc053;
/*      */   }
/*      */   public void setHkc053(String hkc053) {
/*  393 */     this.hkc053 = hkc053;
/*      */   }
/*      */   public Long getHkc001() {
/*  396 */     return this.hkc001;
/*      */   }
/*      */   public void setHkc001(Long hkc001) {
/*  399 */     this.hkc001 = hkc001;
/*      */   }
/*      */   public Long getAac001() {
/*  402 */     return this.aac001;
/*      */   }
/*      */   public void setAac001(Long aac001) {
/*  405 */     this.aac001 = aac001;
/*      */   }
/*      */   public String getAac003() {
/*  408 */     return this.aac003;
/*      */   }
/*      */   public void setAac003(String aac003) {
/*  411 */     this.aac003 = aac003;
/*      */   }
/*      */   public String getAae135() {
/*  414 */     return this.aae135;
/*      */   }
/*      */   public void setAae135(String aae135) {
/*  417 */     this.aae135 = aae135;
/*      */   }
/*      */   public String getEab009() {
/*  420 */     return this.eab009;
/*      */   }
/*      */   public void setEab009(String eab009) {
/*  423 */     this.eab009 = eab009;
/*      */   }
/*      */   public String getEab030() {
/*  426 */     return this.eab030;
/*      */   }
/*      */   public void setEab030(String eab030) {
/*  429 */     this.eab030 = eab030;
/*      */   }
/*      */   public String getHkc142() {
/*  432 */     return this.hkc142;
/*      */   }
/*      */   public void setHkc142(String hkc142) {
/*  435 */     this.hkc142 = hkc142;
/*      */   }
/*      */   public Date getAae217() {
/*  438 */     return this.aae217;
/*      */   }
/*      */   public void setAae217(Date aae217) {
/*  441 */     this.aae217 = aae217;
/*      */   }
/*      */   public String getAae011() {
/*  444 */     return this.aae011;
/*      */   }
/*      */   public void setAae011(String aae011) {
/*  447 */     this.aae011 = aae011;
/*      */   }
/*      */   public String getAae012() {
/*  450 */     return this.aae012;
/*      */   }
/*      */   public void setAae012(String aae012) {
/*  453 */     this.aae012 = aae012;
/*      */   }
/*      */   public String getHkc002() {
/*  456 */     return this.hkc002;
/*      */   }
/*      */   public void setHkc002(String hkc002) {
/*  459 */     this.hkc002 = hkc002;
/*      */   }
/*      */   public String getHkc003() {
/*  462 */     return this.hkc003;
/*      */   }
/*      */   public void setHkc003(String hkc003) {
/*  465 */     this.hkc003 = hkc003;
/*      */   }
/*      */   public String getHkc004() {
/*  468 */     return this.hkc004;
/*      */   }
/*      */   public void setHkc004(String hkc004) {
/*  471 */     this.hkc004 = hkc004;
/*      */   }
/*      */   public String getHkc005() {
/*  474 */     return this.hkc005;
/*      */   }
/*      */   public void setHkc005(String hkc005) {
/*  477 */     this.hkc005 = hkc005;
/*      */   }
/*      */   public String getHkc006() {
/*  480 */     return this.hkc006;
/*      */   }
/*      */   public void setHkc006(String hkc006) {
/*  483 */     this.hkc006 = hkc006;
/*      */   }
/*      */   public String getHkc007() {
/*  486 */     return this.hkc007;
/*      */   }
/*      */   public void setHkc007(String hkc007) {
/*  489 */     this.hkc007 = hkc007;
/*      */   }
/*      */   public String getHkc008() {
/*  492 */     return this.hkc008;
/*      */   }
/*      */   public void setHkc008(String hkc008) {
/*  495 */     this.hkc008 = hkc008;
/*      */   }
/*      */   public String getHkc009() {
/*  498 */     return this.hkc009;
/*      */   }
/*      */   public void setHkc009(String hkc009) {
/*  501 */     this.hkc009 = hkc009;
/*      */   }
/*      */   public String getHkc010() {
/*  504 */     return this.hkc010;
/*      */   }
/*      */   public void setHkc010(String hkc010) {
/*  507 */     this.hkc010 = hkc010;
/*      */   }
/*      */   public String getHkc011() {
/*  510 */     return this.hkc011;
/*      */   }
/*      */   public void setHkc011(String hkc011) {
/*  513 */     this.hkc011 = hkc011;
/*      */   }
/*      */   public String getHkc012() {
/*  516 */     return this.hkc012;
/*      */   }
/*      */   public void setHkc012(String hkc012) {
/*  519 */     this.hkc012 = hkc012;
/*      */   }
/*      */   public String getHkc013() {
/*  522 */     return this.hkc013;
/*      */   }
/*      */   public void setHkc013(String hkc013) {
/*  525 */     this.hkc013 = hkc013;
/*      */   }
/*      */   public String getHkc014() {
/*  528 */     return this.hkc014;
/*      */   }
/*      */   public void setHkc014(String hkc014) {
/*  531 */     this.hkc014 = hkc014;
/*      */   }
/*      */   public String getHkc015() {
/*  534 */     return this.hkc015;
/*      */   }
/*      */   public void setHkc015(String hkc015) {
/*  537 */     this.hkc015 = hkc015;
/*      */   }
/*      */   public String getHkc016() {
/*  540 */     return this.hkc016;
/*      */   }
/*      */   public void setHkc016(String hkc016) {
/*  543 */     this.hkc016 = hkc016;
/*      */   }
/*      */   public String getHkc017() {
/*  546 */     return this.hkc017;
/*      */   }
/*      */   public void setHkc017(String hkc017) {
/*  549 */     this.hkc017 = hkc017;
/*      */   }
/*      */   public String getHkc018() {
/*  552 */     return this.hkc018;
/*      */   }
/*      */   public void setHkc018(String hkc018) {
/*  555 */     this.hkc018 = hkc018;
/*      */   }
/*      */   public String getHkc019() {
/*  558 */     return this.hkc019;
/*      */   }
/*      */   public void setHkc019(String hkc019) {
/*  561 */     this.hkc019 = hkc019;
/*      */   }
/*      */   public String getHkc020() {
/*  564 */     return this.hkc020;
/*      */   }
/*      */   public void setHkc020(String hkc020) {
/*  567 */     this.hkc020 = hkc020;
/*      */   }
/*      */   public String getHkc021() {
/*  570 */     return this.hkc021;
/*      */   }
/*      */   public void setHkc021(String hkc021) {
/*  573 */     this.hkc021 = hkc021;
/*      */   }
/*      */   public String getHkc022() {
/*  576 */     return this.hkc022;
/*      */   }
/*      */   public void setHkc022(String hkc022) {
/*  579 */     this.hkc022 = hkc022;
/*      */   }
/*      */   public String getHkc035() {
/*  582 */     return this.hkc035;
/*      */   }
/*      */   public void setHkc035(String hkc035) {
/*  585 */     this.hkc035 = hkc035;
/*      */   }
/*      */   public String getHkc036() {
/*  588 */     return this.hkc036;
/*      */   }
/*      */   public void setHkc036(String hkc036) {
/*  591 */     this.hkc036 = hkc036;
/*      */   }
/*      */   public String getHkc037() {
/*  594 */     return this.hkc037;
/*      */   }
/*      */   public void setHkc037(String hkc037) {
/*  597 */     this.hkc037 = hkc037;
/*      */   }
/*      */   public String getAae100() {
/*  600 */     return this.aae100;
/*      */   }
/*      */   public void setAae100(String aae100) {
/*  603 */     this.aae100 = aae100;
/*      */   }
/*      */   public String getHkc055() {
/*  606 */     return this.hkc055;
/*      */   }
/*      */   public void setHkc055(String hkc055) {
/*  609 */     this.hkc055 = hkc055;
/*      */   }
/*      */   public String getHkc056() {
/*  612 */     return this.hkc056;
/*      */   }
/*      */   public void setHkc056(String hkc056) {
/*  615 */     this.hkc056 = hkc056;
/*      */   }
/*      */   public String getHkc057() {
/*  618 */     return this.hkc057;
/*      */   }
/*      */   public void setHkc057(String hkc057) {
/*  621 */     this.hkc057 = hkc057;
/*      */   }
/*      */   public String getHkc058() {
/*  624 */     return this.hkc058;
/*      */   }
/*      */   public void setHkc058(String hkc058) {
/*  627 */     this.hkc058 = hkc058;
/*      */   }
/*      */   public String getHkc059() {
/*  630 */     return this.hkc059;
/*      */   }
/*      */   public void setHkc059(String hkc059) {
/*  633 */     this.hkc059 = hkc059;
/*      */   }
/*      */   public String getHkc060() {
/*  636 */     return this.hkc060;
/*      */   }
/*      */   public void setHkc060(String hkc060) {
/*  639 */     this.hkc060 = hkc060;
/*      */   }
/*      */   public String getHkc061() {
/*  642 */     return this.hkc061;
/*      */   }
/*      */   public void setHkc061(String hkc061) {
/*  645 */     this.hkc061 = hkc061;
/*      */   }
/*      */   public String getHkc062() {
/*  648 */     return this.hkc062;
/*      */   }
/*      */   public void setHkc062(String hkc062) {
/*  651 */     this.hkc062 = hkc062;
/*      */   }
/*      */   public String getHkc063() {
/*  654 */     return this.hkc063;
/*      */   }
/*      */   public void setHkc063(String hkc063) {
/*  657 */     this.hkc063 = hkc063;
/*      */   }
/*      */   public String getHkc064() {
/*  660 */     return this.hkc064;
/*      */   }
/*      */   public void setHkc064(String hkc064) {
/*  663 */     this.hkc064 = hkc064;
/*      */   }
/*      */   public String getHkc065() {
/*  666 */     return this.hkc065;
/*      */   }
/*      */   public void setHkc065(String hkc065) {
/*  669 */     this.hkc065 = hkc065;
/*      */   }
/*      */   public String getHkc066() {
/*  672 */     return this.hkc066;
/*      */   }
/*      */   public void setHkc066(String hkc066) {
/*  675 */     this.hkc066 = hkc066;
/*      */   }
/*      */   public String getHkc067() {
/*  678 */     return this.hkc067;
/*      */   }
/*      */   public void setHkc067(String hkc067) {
/*  681 */     this.hkc067 = hkc067;
/*      */   }
/*      */   public String getHkc070() {
/*  684 */     return this.hkc070;
/*      */   }
/*      */   public void setHkc070(String hkc070) {
/*  687 */     this.hkc070 = hkc070;
/*      */   }
/*      */   public String getHkc071() {
/*  690 */     return this.hkc071;
/*      */   }
/*      */   public void setHkc071(String hkc071) {
/*  693 */     this.hkc071 = hkc071;
/*      */   }
/*      */   public String getHkc038() {
/*  696 */     return this.hkc038;
/*      */   }
/*      */   public void setHkc038(String hkc038) {
/*  699 */     this.hkc038 = hkc038;
/*      */   }
/*      */   public String getHkc039() {
/*  702 */     return this.hkc039;
/*      */   }
/*      */   public void setHkc039(String hkc039) {
/*  705 */     this.hkc039 = hkc039;
/*      */   }
/*      */   public String getHkc040() {
/*  708 */     return this.hkc040;
/*      */   }
/*      */   public void setHkc040(String hkc040) {
/*  711 */     this.hkc040 = hkc040;
/*      */   }
/*      */   public String getHkc041() {
/*  714 */     return this.hkc041;
/*      */   }
/*      */   public void setHkc041(String hkc041) {
/*  717 */     this.hkc041 = hkc041;
/*      */   }
/*      */   public String getHkc042() {
/*  720 */     return this.hkc042;
/*      */   }
/*      */   public void setHkc042(String hkc042) {
/*  723 */     this.hkc042 = hkc042;
/*      */   }
/*      */   public String getHkc043() {
/*  726 */     return this.hkc043;
/*      */   }
/*      */   public void setHkc043(String hkc043) {
/*  729 */     this.hkc043 = hkc043;
/*      */   }
/*      */   public String getHkc044() {
/*  732 */     return this.hkc044;
/*      */   }
/*      */   public void setHkc044(String hkc044) {
/*  735 */     this.hkc044 = hkc044;
/*      */   }
/*      */   public String getHkc045() {
/*  738 */     return this.hkc045;
/*      */   }
/*      */   public void setHkc045(String hkc045) {
/*  741 */     this.hkc045 = hkc045;
/*      */   }
/*      */   public String getHkc046() {
/*  744 */     return this.hkc046;
/*      */   }
/*      */   public void setHkc046(String hkc046) {
/*  747 */     this.hkc046 = hkc046;
/*      */   }
/*      */   public String getHkc047() {
/*  750 */     return this.hkc047;
/*      */   }
/*      */   public void setHkc047(String hkc047) {
/*  753 */     this.hkc047 = hkc047;
/*      */   }
/*      */   public String getHkc048() {
/*  756 */     return this.hkc048;
/*      */   }
/*      */   public void setHkc048(String hkc048) {
/*  759 */     this.hkc048 = hkc048;
/*      */   }
/*      */   public String getHkc049() {
/*  762 */     return this.hkc049;
/*      */   }
/*      */   public void setHkc049(String hkc049) {
/*  765 */     this.hkc049 = hkc049;
/*      */   }
/*      */   public String getHkc050() {
/*  768 */     return this.hkc050;
/*      */   }
/*      */   public void setHkc050(String hkc050) {
/*  771 */     this.hkc050 = hkc050;
/*      */   }
/*      */   public String getHkc051() {
/*  774 */     return this.hkc051;
/*      */   }
/*      */   public void setHkc051(String hkc051) {
/*  777 */     this.hkc051 = hkc051;
/*      */   }
/*      */   public String getHkc052() {
/*  780 */     return this.hkc052;
/*      */   }
/*      */   public void setHkc052(String hkc052) {
/*  783 */     this.hkc052 = hkc052;
/*      */   }
/*      */   public String getHkc075() {
/*  786 */     return this.hkc075;
/*      */   }
/*      */   public void setHkc075(String hkc075) {
/*  789 */     this.hkc075 = hkc075;
/*      */   }
/*      */   public String getHkc076() {
/*  792 */     return this.hkc076;
/*      */   }
/*      */   public void setHkc076(String hkc076) {
/*  795 */     this.hkc076 = hkc076;
/*      */   }
/*      */   public Double getHkc077() {
/*  798 */     return this.hkc077;
/*      */   }
/*      */   public void setHkc077(Double hkc077) {
/*  801 */     this.hkc077 = hkc077;
/*      */   }
/*      */   public String getHkc078() {
/*  804 */     return this.hkc078;
/*      */   }
/*      */   public void setHkc078(String hkc078) {
/*  807 */     this.hkc078 = hkc078;
/*      */   }
/*      */   public String getHkc079() {
/*  810 */     return this.hkc079;
/*      */   }
/*      */   public void setHkc079(String hkc079) {
/*  813 */     this.hkc079 = hkc079;
/*      */   }
/*      */   public String getHkc090() {
/*  816 */     return this.hkc090;
/*      */   }
/*      */   public void setHkc090(String hkc090) {
/*  819 */     this.hkc090 = hkc090;
/*      */   }
/*      */   public Double getHkc091() {
/*  822 */     return this.hkc091;
/*      */   }
/*      */   public void setHkc091(Double hkc091) {
/*  825 */     this.hkc091 = hkc091;
/*      */   }
/*      */   public Double getHkc092() {
/*  828 */     return this.hkc092;
/*      */   }
/*      */   public void setHkc092(Double hkc092) {
/*  831 */     this.hkc092 = hkc092;
/*      */   }
/*      */   public Double getHkc093() {
/*  834 */     return this.hkc093;
/*      */   }
/*      */   public void setHkc093(Double hkc093) {
/*  837 */     this.hkc093 = hkc093;
/*      */   }
/*      */   public Double getHkc094() {
/*  840 */     return this.hkc094;
/*      */   }
/*      */   public void setHkc094(Double hkc094) {
/*  843 */     this.hkc094 = hkc094;
/*      */   }
/*      */   public Double getHkc095() {
/*  846 */     return this.hkc095;
/*      */   }
/*      */   public void setHkc095(Double hkc095) {
/*  849 */     this.hkc095 = hkc095;
/*      */   }
/*      */   public Double getHkc096() {
/*  852 */     return this.hkc096;
/*      */   }
/*      */   public void setHkc096(Double hkc096) {
/*  855 */     this.hkc096 = hkc096;
/*      */   }
/*      */   public Long getHkc097() {
/*  858 */     return this.hkc097;
/*      */   }
/*      */   public void setHkc097(Long hkc097) {
/*  861 */     this.hkc097 = hkc097;
/*      */   }
/*      */   public Double getHkc098() {
/*  864 */     return this.hkc098;
/*      */   }
/*      */   public void setHkc098(Double hkc098) {
/*  867 */     this.hkc098 = hkc098;
/*      */   }
/*      */   public Long getHkc143() {
/*  870 */     return this.hkc143;
/*      */   }
/*      */   public void setHkc143(Long hkc143) {
/*  873 */     this.hkc143 = hkc143;
/*      */   }
/*      */   public Double getHkc144() {
/*  876 */     return this.hkc144;
/*      */   }
/*      */   public void setHkc144(Double hkc144) {
/*  879 */     this.hkc144 = hkc144;
/*      */   }
/*      */   public Double getHkc145() {
/*  882 */     return this.hkc145;
/*      */   }
/*      */   public void setHkc145(Double hkc145) {
/*  885 */     this.hkc145 = hkc145;
/*      */   }
/*      */   public Double getHkc146() {
/*  888 */     return this.hkc146;
/*      */   }
/*      */   public void setHkc146(Double hkc146) {
/*  891 */     this.hkc146 = hkc146;
/*      */   }
/*      */   public String getHkc147() {
/*  894 */     return this.hkc147;
/*      */   }
/*      */   public void setHkc147(String hkc147) {
/*  897 */     this.hkc147 = hkc147;
/*      */   }
/*      */   public String getHkc148() {
/*  900 */     return this.hkc148;
/*      */   }
/*      */   public void setHkc148(String hkc148) {
/*  903 */     this.hkc148 = hkc148;
/*      */   }
/*      */   public String getHkc149() {
/*  906 */     return this.hkc149;
/*      */   }
/*      */   public void setHkc149(String hkc149) {
/*  909 */     this.hkc149 = hkc149;
/*      */   }
/*      */   public String getHkc150() {
/*  912 */     return this.hkc150;
/*      */   }
/*      */   public void setHkc150(String hkc150) {
/*  915 */     this.hkc150 = hkc150;
/*      */   }
/*      */   public String getHkc151() {
/*  918 */     return this.hkc151;
/*      */   }
/*      */   public void setHkc151(String hkc151) {
/*  921 */     this.hkc151 = hkc151;
/*      */   }
/*      */   public String getHkc152() {
/*  924 */     return this.hkc152;
/*      */   }
/*      */   public void setHkc152(String hkc152) {
/*  927 */     this.hkc152 = hkc152;
/*      */   }
/*      */   public String getHkc153() {
/*  930 */     return this.hkc153;
/*      */   }
/*      */   public void setHkc153(String hkc153) {
/*  933 */     this.hkc153 = hkc153;
/*      */   }
/*      */   public Double getHkc154() {
/*  936 */     return this.hkc154;
/*      */   }
/*      */   public void setHkc154(Double hkc154) {
/*  939 */     this.hkc154 = hkc154;
/*      */   }
/*      */   public Double getHkc155() {
/*  942 */     return this.hkc155;
/*      */   }
/*      */   public void setHkc155(Double hkc155) {
/*  945 */     this.hkc155 = hkc155;
/*      */   }
/*      */   public String getHkc156() {
/*  948 */     return this.hkc156;
/*      */   }
/*      */   public void setHkc156(String hkc156) {
/*  951 */     this.hkc156 = hkc156;
/*      */   }
/*      */   public String getHkc157() {
/*  954 */     return this.hkc157;
/*      */   }
/*      */   public void setHkc157(String hkc157) {
/*  957 */     this.hkc157 = hkc157;
/*      */   }
/*      */   public String getHkc158() {
/*  960 */     return this.hkc158;
/*      */   }
/*      */   public void setHkc158(String hkc158) {
/*  963 */     this.hkc158 = hkc158;
/*      */   }
/*      */   public String getHkc159() {
/*  966 */     return this.hkc159;
/*      */   }
/*      */   public void setHkc159(String hkc159) {
/*  969 */     this.hkc159 = hkc159;
/*      */   }
/*      */   public String getHkc160() {
/*  972 */     return this.hkc160;
/*      */   }
/*      */   public void setHkc160(String hkc160) {
/*  975 */     this.hkc160 = hkc160;
/*      */   }
/*      */   public Double getHkc161() {
/*  978 */     return this.hkc161;
/*      */   }
/*      */   public void setHkc161(Double hkc161) {
/*  981 */     this.hkc161 = hkc161;
/*      */   }
/*      */   public Double getHkc162() {
/*  984 */     return this.hkc162;
/*      */   }
/*      */   public void setHkc162(Double hkc162) {
/*  987 */     this.hkc162 = hkc162;
/*      */   }
/*      */   public Double getHkc163() {
/*  990 */     return this.hkc163;
/*      */   }
/*      */   public void setHkc163(Double hkc163) {
/*  993 */     this.hkc163 = hkc163;
/*      */   }
/*      */   public Double getHkc164() {
/*  996 */     return this.hkc164;
/*      */   }
/*      */   public void setHkc164(Double hkc164) {
/*  999 */     this.hkc164 = hkc164;
/*      */   }
/*      */   public String getHkc165() {
/* 1002 */     return this.hkc165;
/*      */   }
/*      */   public void setHkc165(String hkc165) {
/* 1005 */     this.hkc165 = hkc165;
/*      */   }
/*      */   public String getHkc166() {
/* 1008 */     return this.hkc166;
/*      */   }
/*      */   public void setHkc166(String hkc166) {
/* 1011 */     this.hkc166 = hkc166;
/*      */   }
/*      */   public String getHkc052_z() {
/* 1014 */     return this.hkc052_z;
/*      */   }
/*      */   public void setHkc052_z(String hkc052_z) {
/* 1017 */     this.hkc052_z = hkc052_z;
/*      */   }
/*      */   public String getHkc078_z() {
/* 1020 */     return this.hkc078_z;
/*      */   }
/*      */   public void setHkc078_z(String hkc078_z) {
/* 1023 */     this.hkc078_z = hkc078_z;
/*      */   }
/*      */   public String getHkc079_z() {
/* 1026 */     return this.hkc079_z;
/*      */   }
/*      */   public void setHkc079_z(String hkc079_z) {
/* 1029 */     this.hkc079_z = hkc079_z;
/*      */   }
/*      */   public String getHkc052_q() {
/* 1032 */     return this.hkc052_q;
/*      */   }
/*      */   public void setHkc052_q(String hkc052_q) {
/* 1035 */     this.hkc052_q = hkc052_q;
/*      */   }
/*      */   public String getHkc078_q() {
/* 1038 */     return this.hkc078_q;
/*      */   }
/*      */   public void setHkc078_q(String hkc078_q) {
/* 1041 */     this.hkc078_q = hkc078_q;
/*      */   }
/*      */   public String getHkc079_q() {
/* 1044 */     return this.hkc079_q;
/*      */   }
/*      */   public void setHkc079_q(String hkc079_q) {
/* 1047 */     this.hkc079_q = hkc079_q;
/*      */   }
/*      */   public String getAae006() {
/* 1050 */     return this.aae006;
/*      */   }
/*      */   public void setAae006(String aae006) {
/* 1053 */     this.aae006 = aae006;
/*      */   }
/*      */   public String getAae008() {
/* 1056 */     return this.aae008;
/*      */   }
/*      */   public void setAae008(String aae008) {
/* 1059 */     this.aae008 = aae008;
/*      */   }
/*      */   public String getAae010() {
/* 1062 */     return this.aae010;
/*      */   }
/*      */   public void setAae010(String aae010) {
/* 1065 */     this.aae010 = aae010;
/*      */   }
/*      */   public Long getHkc176() {
/* 1068 */     return this.hkc176;
/*      */   }
/*      */   public void setHkc176(Long hkc176) {
/* 1071 */     this.hkc176 = hkc176;
/*      */   }
/*      */   public Double getHkc177() {
/* 1074 */     return this.hkc177;
/*      */   }
/*      */   public void setHkc177(Double hkc177) {
/* 1077 */     this.hkc177 = hkc177;
/*      */   }
/*      */   public String getHkc178() {
/* 1080 */     return this.hkc178;
/*      */   }
/*      */   public void setHkc178(String hkc178) {
/* 1083 */     this.hkc178 = hkc178;
/*      */   }
/*      */   public Long getHkc179() {
/* 1086 */     return this.hkc179;
/*      */   }
/*      */   public void setHkc179(Long hkc179) {
/* 1089 */     this.hkc179 = hkc179;
/*      */   }
/*      */   public Long getHkc180() {
/* 1092 */     return this.hkc180;
/*      */   }
/*      */   public void setHkc180(Long hkc180) {
/* 1095 */     this.hkc180 = hkc180;
/*      */   }
/*      */   public Long getHkc181() {
/* 1098 */     return this.hkc181;
/*      */   }
/*      */   public void setHkc181(Long hkc181) {
/* 1101 */     this.hkc181 = hkc181;
/*      */   }
/*      */   public Double getHkc182() {
/* 1104 */     return this.hkc182;
/*      */   }
/*      */   public void setHkc182(Double hkc182) {
/* 1107 */     this.hkc182 = hkc182;
/*      */   }
/*      */   public Double getHkc183() {
/* 1110 */     return this.hkc183;
/*      */   }
/*      */   public void setHkc183(Double hkc183) {
/* 1113 */     this.hkc183 = hkc183;
/*      */   }
/*      */   public String getHkc187() {
/* 1116 */     return this.hkc187;
/*      */   }
/*      */   public void setHkc187(String hkc187) {
/* 1119 */     this.hkc187 = hkc187;
/*      */   }
/*      */   public Double getHkc186() {
/* 1122 */     return this.hkc186;
/*      */   }
/*      */   public void setHkc186(Double hkc186) {
/* 1125 */     this.hkc186 = hkc186;
/*      */   }
/*      */   public String getHkc188() {
/* 1128 */     return this.hkc188;
/*      */   }
/*      */   public void setHkc188(String hkc188) {
/* 1131 */     this.hkc188 = hkc188;
/*      */   }
/*      */   public String getHkc185() {
/* 1134 */     return this.hkc185;
/*      */   }
/*      */   public void setHkc185(String hkc185) {
/* 1137 */     this.hkc185 = hkc185;
/*      */   }
/*      */   public String getHkc200() {
/* 1140 */     return this.hkc200;
/*      */   }
/*      */   public void setHkc200(String hkc200) {
/* 1143 */     this.hkc200 = hkc200;
/*      */   }
/*      */   public String getHkc2Data() {
/* 1146 */     return this.hkc2Data;
/*      */   }
/*      */   public void setHkc2Data(String hkc2Data) {
/* 1149 */     this.hkc2Data = hkc2Data;
/*      */   }
/*      */   public String getFlag() {
/* 1152 */     return this.flag;
/*      */   }
/*      */   public void setFlag(String flag) {
/* 1155 */     this.flag = flag;
/*      */   }
/*      */   public String getHk11Data() {
/* 1158 */     return this.hk11Data;
/*      */   }
/*      */   public void setHk11Data(String hk11Data) {
/* 1161 */     this.hk11Data = hk11Data;
/*      */   }
/*      */   public String getHk12Data() {
/* 1164 */     return this.hk12Data;
/*      */   }
/*      */   public void setHk12Data(String hk12Data) {
/* 1167 */     this.hk12Data = hk12Data;
/*      */   }
/*      */   public String getHkc309() {
/* 1170 */     return this.hkc309;
/*      */   }
/*      */   public void setHkc309(String hkc309) {
/* 1173 */     this.hkc309 = hkc309;
/*      */   }
/*      */   public String getHkc301() {
/* 1176 */     return this.hkc301;
/*      */   }
/*      */   public void setHkc301(String hkc301) {
/* 1179 */     this.hkc301 = hkc301;
/*      */   }
/*      */   public String getHkc321() {
/* 1182 */     return this.hkc321;
/*      */   }
/*      */   public void setHkc321(String hkc321) {
/* 1185 */     this.hkc321 = hkc321;
/*      */   }
/*      */   public String getHkc322() {
/* 1188 */     return this.hkc322;
/*      */   }
/*      */   public void setHkc322(String hkc322) {
/* 1191 */     this.hkc322 = hkc322;
/*      */   }
/*      */   public boolean isChecked() {
/* 1194 */     return this.checked;
/*      */   }
/*      */   public void setChecked(boolean checked) {
/* 1197 */     this.checked = checked;
/*      */   }
/*      */   public String getEac001() {
/* 1200 */     return this.eac001;
/*      */   }
/*      */   public void setEac001(String eac001) {
/* 1203 */     this.eac001 = eac001;
/*      */   }
/*      */   public String getAab004() {
/* 1206 */     return this.aab004;
/*      */   }
/*      */   public void setAab004(String aab004) {
/* 1209 */     this.aab004 = aab004;
/*      */   }
/*      */   public String getAae044() {
/* 1212 */     return this.aae044;
/*      */   }
/*      */   public void setAae044(String aae044) {
/* 1215 */     this.aae044 = aae044;
/*      */   }
/*      */   public Double getEkb065() {
/* 1218 */     return this.ekb065;
/*      */   }
/*      */   public void setEkb065(Double ekb065) {
/* 1221 */     this.ekb065 = ekb065;
/*      */   }
/*      */   public Long getAaz216() {
/* 1224 */     return this.aaz216;
/*      */   }
/*      */   public void setAaz216(Long aaz216) {
/* 1227 */     this.aaz216 = aaz216;
/*      */   }
/*      */   public Long getAae283() {
/* 1230 */     return this.aae283;
/*      */   }
/*      */   public void setAae283(Long aae283) {
/* 1233 */     this.aae283 = aae283;
/*      */   }
/*      */   public Long getAaz217() {
/* 1236 */     return this.aaz217;
/*      */   }
/*      */   public void setAaz217(Long aaz217) {
/* 1239 */     this.aaz217 = aaz217;
/*      */   }
/*      */   public String getExpcla() {
/* 1242 */     return this.expcla;
/*      */   }
/*      */   public void setExpcla(String expcla) {
/* 1245 */     this.expcla = expcla;
/*      */   }
/*      */   public String getAkc194() {
/* 1248 */     return this.akc194;
/*      */   }
/*      */   public void setAkc194(String akc194) {
/* 1251 */     this.akc194 = akc194;
/*      */   }
/*      */   public Long getAaz308() {
/* 1254 */     return this.aaz308;
/*      */   }
/*      */   public void setAaz308(Long aaz308) {
/* 1257 */     this.aaz308 = aaz308;
/*      */   }
/*      */   public Long getAaz001() {
/* 1260 */     return this.aaz001;
/*      */   }
/*      */   public void setAaz001(Long aaz001) {
/* 1263 */     this.aaz001 = aaz001;
/*      */   }
/*      */   public Long getAae030() {
/* 1266 */     return this.aae030;
/*      */   }
/*      */   public void setAae030(Long aae030) {
/* 1269 */     this.aae030 = aae030;
/*      */   }
/*      */   public Long getAae031() {
/* 1272 */     return this.aae031;
/*      */   }
/*      */   public void setAae031(Long aae031) {
/* 1275 */     this.aae031 = aae031;
/*      */   }
/*      */   public String getHkc304() {
/* 1278 */     return this.hkc304;
/*      */   }
/*      */   public void setHkc304(String hkc304) {
/* 1281 */     this.hkc304 = hkc304;
/*      */   }
/*      */   public String getAke010S() {
/* 1284 */     return this.ake010S;
/*      */   }
/*      */   public void setAke010S(String ake010S) {
/* 1287 */     this.ake010S = ake010S;
/*      */   }
/*      */   public String getAke010E() {
/* 1290 */     return this.ake010E;
/*      */   }
/*      */   public void setAke010E(String ake010E) {
/* 1293 */     this.ake010E = ake010E;
/*      */   }
/*      */   public Long getAaz308_kc25() {
/* 1296 */     return this.aaz308_kc25;
/*      */   }
/*      */   public void setAaz308_kc25(Long aaz308_kc25) {
/* 1299 */     this.aaz308_kc25 = aaz308_kc25;
/*      */   }
/*      */   public Long getAaz308_hk25() {
/* 1302 */     return this.aaz308_hk25;
/*      */   }
/*      */   public void setAaz308_hk25(Long aaz308_hk25) {
/* 1305 */     this.aaz308_hk25 = aaz308_hk25;
/*      */   }
/*      */   public String getAcn67Data() {
/* 1308 */     return this.acn67Data;
/*      */   }
/*      */   public void setAcn67Data(String acn67Data) {
/* 1311 */     this.acn67Data = acn67Data;
/*      */   }
/*      */   public String getAke010ST() {
/* 1314 */     return this.ake010ST;
/*      */   }
/*      */   public void setAke010ST(String ake010ST) {
/* 1317 */     this.ake010ST = ake010ST;
/*      */   }
/*      */   public String getAke010ET() {
/* 1320 */     return this.ake010ET;
/*      */   }
/*      */   public void setAke010ET(String ake010ET) {
/* 1323 */     this.ake010ET = ake010ET;
/*      */   }
/*      */   public Double getEkb007() {
/* 1326 */     return this.ekb007;
/*      */   }
/*      */   public void setEkb007(Double ekb007) {
/* 1329 */     this.ekb007 = ekb007;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilcheckmgmt\checkapply\CheckApplyFormDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
