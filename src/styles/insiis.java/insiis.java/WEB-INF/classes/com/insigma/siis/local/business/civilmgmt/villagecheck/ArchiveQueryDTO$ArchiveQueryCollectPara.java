/*      */ package WEB.com.insigma.siis.local.business.civilmgmt.villagecheck;
/*      */ 
/*      */ import com.insigma.siis.local.business.civilmgmt.villagecheck.ArchiveQueryDTO;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class ArchiveQueryCollectPara
/*      */ {
/*      */   private Long aaa027;
/*      */   private Long aaz157;
/*      */   private Long aaz223;
/*      */   private String aae002;
/*      */   private String aae003;
/*      */   private String aab033;
/*      */   private String aae140;
/*      */   private String eac002;
/*      */   private Double aae020;
/*      */   private Double aae021;
/*      */   private Long eac003;
/*      */   private Double aae022;
/*      */   private Double aae023;
/*      */   private Double aae024;
/*      */   private Double aae025;
/*      */   private Double aae026;
/*      */   private Double aae027;
/*      */   private Double aae028;
/*      */   private Double aae029;
/*      */   private Double aae058;
/*      */   private Double aic020;
/*      */   private String aaz308;
/*      */   private String aaz289;
/*      */   private String eab015;
/*      */   private String aaz001;
/*      */   private String eac066;
/*      */   private String aac013;
/*      */   private String eac067;
/*      */   private String eaz058;
/*      */   private String eaz035;
/*      */   private String aae078;
/*      */   private String aae079;
/*      */   private Long year;
/*      */   private Date aae036;
/*      */   private String aab001;
/*      */   private String aab004;
/*      */   private String aaa115;
/*      */   private String aac003;
/*      */   private String ezd001;
/*      */   private String aae017;
/*      */   private String aaa121;
/*      */   private Double sp;
/*      */   
/*      */   public Long getAaa027() {
/* 1042 */     return this.aaa027;
/*      */   }
/*      */   public void setAaa027(Long aaa027) {
/* 1045 */     this.aaa027 = aaa027;
/*      */   }
/*      */   public String getAae017() {
/* 1048 */     return this.aae017;
/*      */   }
/*      */   public void setAae017(String aae017) {
/* 1051 */     this.aae017 = aae017;
/*      */   }
/*      */   public String getAac003() {
/* 1054 */     return this.aac003;
/*      */   }
/*      */   public void setAac003(String aac003) {
/* 1057 */     this.aac003 = aac003;
/*      */   }
/*      */   public String getAaa115() {
/* 1060 */     return this.aaa115;
/*      */   }
/*      */   public void setAaa115(String aaa115) {
/* 1063 */     this.aaa115 = aaa115;
/*      */   }
/*      */   
/*      */   public Date getAae036() {
/* 1067 */     return this.aae036;
/*      */   }
/*      */   public void setAae036(Date aae036) {
/* 1070 */     this.aae036 = aae036;
/*      */   }
/*      */   public Long getYear() {
/* 1073 */     return this.year;
/*      */   }
/*      */   public void setYear(Long year) {
/* 1076 */     this.year = year;
/*      */   }
/*      */   public String getAae079() {
/* 1079 */     return this.aae079;
/*      */   }
/*      */   public void setAae079(String aae079) {
/* 1082 */     this.aae079 = aae079;
/*      */   }
/*      */   public String getAae003() {
/* 1085 */     return this.aae003;
/*      */   }
/*      */   public void setAae003(String aae003) {
/* 1088 */     this.aae003 = aae003;
/*      */   }
/*      */   public String getAae140() {
/* 1091 */     return this.aae140;
/*      */   }
/*      */   public void setAae140(String aae140) {
/* 1094 */     this.aae140 = aae140;
/*      */   }
/*      */   public String getEac002() {
/* 1097 */     return this.eac002;
/*      */   }
/*      */   public void setEac002(String eac002) {
/* 1100 */     this.eac002 = eac002;
/*      */   }
/*      */   public Double getAae020() {
/* 1103 */     return this.aae020;
/*      */   }
/*      */   public void setAae020(Double aae020) {
/* 1106 */     this.aae020 = aae020;
/*      */   }
/*      */   public Double getAae021() {
/* 1109 */     return this.aae021;
/*      */   }
/*      */   public void setAae021(Double aae021) {
/* 1112 */     this.aae021 = aae021;
/*      */   }
/*      */   public Long getEac003() {
/* 1115 */     return this.eac003;
/*      */   }
/*      */   public void setEac003(Long eac003) {
/* 1118 */     this.eac003 = eac003;
/*      */   }
/*      */   public Double getAae022() {
/* 1121 */     return this.aae022;
/*      */   }
/*      */   public void setAae022(Double aae022) {
/* 1124 */     this.aae022 = aae022;
/*      */   }
/*      */   public Double getAae023() {
/* 1127 */     return this.aae023;
/*      */   }
/*      */   public void setAae023(Double aae023) {
/* 1130 */     this.aae023 = aae023;
/*      */   }
/*      */   public Double getAae024() {
/* 1133 */     return this.aae024;
/*      */   }
/*      */   public void setAae024(Double aae024) {
/* 1136 */     this.aae024 = aae024;
/*      */   }
/*      */   public Double getAae025() {
/* 1139 */     return this.aae025;
/*      */   }
/*      */   public void setAae025(Double aae025) {
/* 1142 */     this.aae025 = aae025;
/*      */   }
/*      */   public Double getAae026() {
/* 1145 */     return this.aae026;
/*      */   }
/*      */   public void setAae026(Double aae026) {
/* 1148 */     this.aae026 = aae026;
/*      */   }
/*      */   public Double getAae027() {
/* 1151 */     return this.aae027;
/*      */   }
/*      */   public void setAae027(Double aae027) {
/* 1154 */     this.aae027 = aae027;
/*      */   }
/*      */   public Double getAae028() {
/* 1157 */     return this.aae028;
/*      */   }
/*      */   public void setAae028(Double aae028) {
/* 1160 */     this.aae028 = aae028;
/*      */   }
/*      */   public Double getAae029() {
/* 1163 */     return this.aae029;
/*      */   }
/*      */   public void setAae029(Double aae029) {
/* 1166 */     this.aae029 = aae029;
/*      */   }
/*      */   public Double getAae058() {
/* 1169 */     return this.aae058;
/*      */   }
/*      */   public void setAae058(Double aae058) {
/* 1172 */     this.aae058 = aae058;
/*      */   }
/*      */   
/*      */   public String getAaz308() {
/* 1176 */     return this.aaz308;
/*      */   }
/*      */   public void setAaz308(String aaz308) {
/* 1179 */     this.aaz308 = aaz308;
/*      */   }
/*      */   public String getAaz289() {
/* 1182 */     return this.aaz289;
/*      */   }
/*      */   public void setAaz289(String aaz289) {
/* 1185 */     this.aaz289 = aaz289;
/*      */   }
/*      */   public String getEab015() {
/* 1188 */     return this.eab015;
/*      */   }
/*      */   public void setEab015(String eab015) {
/* 1191 */     this.eab015 = eab015;
/*      */   }
/*      */   public String getAaz001() {
/* 1194 */     return this.aaz001;
/*      */   }
/*      */   public void setAaz001(String aaz001) {
/* 1197 */     this.aaz001 = aaz001;
/*      */   }
/*      */   public String getEac066() {
/* 1200 */     return this.eac066;
/*      */   }
/*      */   public void setEac066(String eac066) {
/* 1203 */     this.eac066 = eac066;
/*      */   }
/*      */   public String getAac013() {
/* 1206 */     return this.aac013;
/*      */   }
/*      */   public void setAac013(String aac013) {
/* 1209 */     this.aac013 = aac013;
/*      */   }
/*      */   public String getEac067() {
/* 1212 */     return this.eac067;
/*      */   }
/*      */   public void setEac067(String eac067) {
/* 1215 */     this.eac067 = eac067;
/*      */   }
/*      */   public String getEaz058() {
/* 1218 */     return this.eaz058;
/*      */   }
/*      */   public void setEaz058(String eaz058) {
/* 1221 */     this.eaz058 = eaz058;
/*      */   }
/*      */   public String getEaz035() {
/* 1224 */     return this.eaz035;
/*      */   }
/*      */   public void setEaz035(String eaz035) {
/* 1227 */     this.eaz035 = eaz035;
/*      */   }
/*      */   public String getAae078() {
/* 1230 */     return this.aae078;
/*      */   }
/*      */   public void setAae078(String aae078) {
/* 1233 */     this.aae078 = aae078;
/*      */   }
/*      */   public String getAab033() {
/* 1236 */     return this.aab033;
/*      */   }
/*      */   public void setAab033(String aab033) {
/* 1239 */     this.aab033 = aab033;
/*      */   }
/*      */   public String getAae002() {
/* 1242 */     return this.aae002;
/*      */   }
/*      */   public void setAae002(String aae002) {
/* 1245 */     this.aae002 = aae002;
/*      */   }
/*      */   public Long getAaz157() {
/* 1248 */     return this.aaz157;
/*      */   }
/*      */   public void setAaz157(Long aaz157) {
/* 1251 */     this.aaz157 = aaz157;
/*      */   }
/*      */   public Long getAaz223() {
/* 1254 */     return this.aaz223;
/*      */   }
/*      */   public void setAaz223(Long aaz223) {
/* 1257 */     this.aaz223 = aaz223;
/*      */   }
/*      */   public Double getAic020() {
/* 1260 */     return this.aic020;
/*      */   }
/*      */   public void setAic020(Double aic020) {
/* 1263 */     this.aic020 = aic020;
/*      */   }
/*      */   public String getAab001() {
/* 1266 */     return this.aab001;
/*      */   }
/*      */   public void setAab001(String aab001) {
/* 1269 */     this.aab001 = aab001;
/*      */   }
/*      */   public String getAab004() {
/* 1272 */     return this.aab004;
/*      */   }
/*      */   public void setAab004(String aab004) {
/* 1275 */     this.aab004 = aab004;
/*      */   }
/*      */   public String getEzd001() {
/* 1278 */     return this.ezd001;
/*      */   }
/*      */   public void setEzd001(String ezd001) {
/* 1281 */     this.ezd001 = ezd001;
/*      */   }
/*      */   public Double getSp() {
/* 1284 */     return this.sp;
/*      */   }
/*      */   public void setSp(Double sp) {
/* 1287 */     this.sp = sp;
/*      */   }
/*      */   public String getAaa121() {
/* 1290 */     return this.aaa121;
/*      */   }
/*      */   public void setAaa121(String aaa121) {
/* 1293 */     this.aaa121 = aaa121;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\villagecheck\ArchiveQueryDTO$ArchiveQueryCollectPara.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
