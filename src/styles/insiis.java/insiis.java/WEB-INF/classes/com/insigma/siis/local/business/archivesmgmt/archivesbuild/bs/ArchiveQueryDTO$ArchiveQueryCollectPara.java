/*      */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*      */ 
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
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
/* 1014 */     return this.aaa027;
/*      */   }
/*      */   public void setAaa027(Long aaa027) {
/* 1017 */     this.aaa027 = aaa027;
/*      */   }
/*      */   public String getAae017() {
/* 1020 */     return this.aae017;
/*      */   }
/*      */   public void setAae017(String aae017) {
/* 1023 */     this.aae017 = aae017;
/*      */   }
/*      */   public String getAac003() {
/* 1026 */     return this.aac003;
/*      */   }
/*      */   public void setAac003(String aac003) {
/* 1029 */     this.aac003 = aac003;
/*      */   }
/*      */   public String getAaa115() {
/* 1032 */     return this.aaa115;
/*      */   }
/*      */   public void setAaa115(String aaa115) {
/* 1035 */     this.aaa115 = aaa115;
/*      */   }
/*      */   
/*      */   public Date getAae036() {
/* 1039 */     return this.aae036;
/*      */   }
/*      */   public void setAae036(Date aae036) {
/* 1042 */     this.aae036 = aae036;
/*      */   }
/*      */   public Long getYear() {
/* 1045 */     return this.year;
/*      */   }
/*      */   public void setYear(Long year) {
/* 1048 */     this.year = year;
/*      */   }
/*      */   public String getAae079() {
/* 1051 */     return this.aae079;
/*      */   }
/*      */   public void setAae079(String aae079) {
/* 1054 */     this.aae079 = aae079;
/*      */   }
/*      */   public String getAae003() {
/* 1057 */     return this.aae003;
/*      */   }
/*      */   public void setAae003(String aae003) {
/* 1060 */     this.aae003 = aae003;
/*      */   }
/*      */   public String getAae140() {
/* 1063 */     return this.aae140;
/*      */   }
/*      */   public void setAae140(String aae140) {
/* 1066 */     this.aae140 = aae140;
/*      */   }
/*      */   public String getEac002() {
/* 1069 */     return this.eac002;
/*      */   }
/*      */   public void setEac002(String eac002) {
/* 1072 */     this.eac002 = eac002;
/*      */   }
/*      */   public Double getAae020() {
/* 1075 */     return this.aae020;
/*      */   }
/*      */   public void setAae020(Double aae020) {
/* 1078 */     this.aae020 = aae020;
/*      */   }
/*      */   public Double getAae021() {
/* 1081 */     return this.aae021;
/*      */   }
/*      */   public void setAae021(Double aae021) {
/* 1084 */     this.aae021 = aae021;
/*      */   }
/*      */   public Long getEac003() {
/* 1087 */     return this.eac003;
/*      */   }
/*      */   public void setEac003(Long eac003) {
/* 1090 */     this.eac003 = eac003;
/*      */   }
/*      */   public Double getAae022() {
/* 1093 */     return this.aae022;
/*      */   }
/*      */   public void setAae022(Double aae022) {
/* 1096 */     this.aae022 = aae022;
/*      */   }
/*      */   public Double getAae023() {
/* 1099 */     return this.aae023;
/*      */   }
/*      */   public void setAae023(Double aae023) {
/* 1102 */     this.aae023 = aae023;
/*      */   }
/*      */   public Double getAae024() {
/* 1105 */     return this.aae024;
/*      */   }
/*      */   public void setAae024(Double aae024) {
/* 1108 */     this.aae024 = aae024;
/*      */   }
/*      */   public Double getAae025() {
/* 1111 */     return this.aae025;
/*      */   }
/*      */   public void setAae025(Double aae025) {
/* 1114 */     this.aae025 = aae025;
/*      */   }
/*      */   public Double getAae026() {
/* 1117 */     return this.aae026;
/*      */   }
/*      */   public void setAae026(Double aae026) {
/* 1120 */     this.aae026 = aae026;
/*      */   }
/*      */   public Double getAae027() {
/* 1123 */     return this.aae027;
/*      */   }
/*      */   public void setAae027(Double aae027) {
/* 1126 */     this.aae027 = aae027;
/*      */   }
/*      */   public Double getAae028() {
/* 1129 */     return this.aae028;
/*      */   }
/*      */   public void setAae028(Double aae028) {
/* 1132 */     this.aae028 = aae028;
/*      */   }
/*      */   public Double getAae029() {
/* 1135 */     return this.aae029;
/*      */   }
/*      */   public void setAae029(Double aae029) {
/* 1138 */     this.aae029 = aae029;
/*      */   }
/*      */   public Double getAae058() {
/* 1141 */     return this.aae058;
/*      */   }
/*      */   public void setAae058(Double aae058) {
/* 1144 */     this.aae058 = aae058;
/*      */   }
/*      */   
/*      */   public String getAaz308() {
/* 1148 */     return this.aaz308;
/*      */   }
/*      */   public void setAaz308(String aaz308) {
/* 1151 */     this.aaz308 = aaz308;
/*      */   }
/*      */   public String getAaz289() {
/* 1154 */     return this.aaz289;
/*      */   }
/*      */   public void setAaz289(String aaz289) {
/* 1157 */     this.aaz289 = aaz289;
/*      */   }
/*      */   public String getEab015() {
/* 1160 */     return this.eab015;
/*      */   }
/*      */   public void setEab015(String eab015) {
/* 1163 */     this.eab015 = eab015;
/*      */   }
/*      */   public String getAaz001() {
/* 1166 */     return this.aaz001;
/*      */   }
/*      */   public void setAaz001(String aaz001) {
/* 1169 */     this.aaz001 = aaz001;
/*      */   }
/*      */   public String getEac066() {
/* 1172 */     return this.eac066;
/*      */   }
/*      */   public void setEac066(String eac066) {
/* 1175 */     this.eac066 = eac066;
/*      */   }
/*      */   public String getAac013() {
/* 1178 */     return this.aac013;
/*      */   }
/*      */   public void setAac013(String aac013) {
/* 1181 */     this.aac013 = aac013;
/*      */   }
/*      */   public String getEac067() {
/* 1184 */     return this.eac067;
/*      */   }
/*      */   public void setEac067(String eac067) {
/* 1187 */     this.eac067 = eac067;
/*      */   }
/*      */   public String getEaz058() {
/* 1190 */     return this.eaz058;
/*      */   }
/*      */   public void setEaz058(String eaz058) {
/* 1193 */     this.eaz058 = eaz058;
/*      */   }
/*      */   public String getEaz035() {
/* 1196 */     return this.eaz035;
/*      */   }
/*      */   public void setEaz035(String eaz035) {
/* 1199 */     this.eaz035 = eaz035;
/*      */   }
/*      */   public String getAae078() {
/* 1202 */     return this.aae078;
/*      */   }
/*      */   public void setAae078(String aae078) {
/* 1205 */     this.aae078 = aae078;
/*      */   }
/*      */   public String getAab033() {
/* 1208 */     return this.aab033;
/*      */   }
/*      */   public void setAab033(String aab033) {
/* 1211 */     this.aab033 = aab033;
/*      */   }
/*      */   public String getAae002() {
/* 1214 */     return this.aae002;
/*      */   }
/*      */   public void setAae002(String aae002) {
/* 1217 */     this.aae002 = aae002;
/*      */   }
/*      */   public Long getAaz157() {
/* 1220 */     return this.aaz157;
/*      */   }
/*      */   public void setAaz157(Long aaz157) {
/* 1223 */     this.aaz157 = aaz157;
/*      */   }
/*      */   public Long getAaz223() {
/* 1226 */     return this.aaz223;
/*      */   }
/*      */   public void setAaz223(Long aaz223) {
/* 1229 */     this.aaz223 = aaz223;
/*      */   }
/*      */   public Double getAic020() {
/* 1232 */     return this.aic020;
/*      */   }
/*      */   public void setAic020(Double aic020) {
/* 1235 */     this.aic020 = aic020;
/*      */   }
/*      */   public String getAab001() {
/* 1238 */     return this.aab001;
/*      */   }
/*      */   public void setAab001(String aab001) {
/* 1241 */     this.aab001 = aab001;
/*      */   }
/*      */   public String getAab004() {
/* 1244 */     return this.aab004;
/*      */   }
/*      */   public void setAab004(String aab004) {
/* 1247 */     this.aab004 = aab004;
/*      */   }
/*      */   public String getEzd001() {
/* 1250 */     return this.ezd001;
/*      */   }
/*      */   public void setEzd001(String ezd001) {
/* 1253 */     this.ezd001 = ezd001;
/*      */   }
/*      */   public Double getSp() {
/* 1256 */     return this.sp;
/*      */   }
/*      */   public void setSp(Double sp) {
/* 1259 */     this.sp = sp;
/*      */   }
/*      */   public String getAaa121() {
/* 1262 */     return this.aaa121;
/*      */   }
/*      */   public void setAaa121(String aaa121) {
/* 1265 */     this.aaa121 = aaa121;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\ArchiveQueryDTO$ArchiveQueryCollectPara.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
