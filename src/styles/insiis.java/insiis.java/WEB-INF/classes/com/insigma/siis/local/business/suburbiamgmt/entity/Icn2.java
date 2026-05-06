/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.entity;
/*     */ 
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2Id;
/*     */ import java.io.Serializable;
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
/*     */ public class Icn2
/*     */   implements Serializable
/*     */ {
/*     */   private Icn2Id id;
/*     */   private Long aaz159;
/*     */   private Long aae199;
/*     */   private Long aae201;
/*     */   private Date aic162;
/*     */   private String enc001;
/*     */   private Long aac022;
/*     */   private Double aic165;
/*     */   private Double enc002;
/*     */   private Double enc003;
/*     */   private Double enc004;
/*     */   private Double enc005;
/*     */   private Double enc006;
/*     */   private Double eic009;
/*     */   private Double aic167;
/*     */   private Long eac062;
/*     */   private Double eac063;
/*     */   private String aae013;
/*     */   private String enc010;
/*     */   private String enc111;
/*     */   
/*     */   public Icn2() {}
/*     */   
/*     */   public Icn2(Icn2Id id, Long aaz159, Long aae199, Long aae201, Date aic162, String enc001, Long aac022, Double aic165, Double enc002, Double enc003, Double enc004, Double enc005, Double enc006, Double eic009, Double aic167, Long eac062, Double eac063, String enc010) {
/*  49 */     this.id = id;
/*  50 */     this.aaz159 = aaz159;
/*  51 */     this.aae199 = aae199;
/*  52 */     this.aae201 = aae201;
/*  53 */     this.aic162 = aic162;
/*  54 */     this.enc001 = enc001;
/*  55 */     this.aac022 = aac022;
/*  56 */     this.aic165 = aic165;
/*  57 */     this.enc002 = enc002;
/*  58 */     this.enc003 = enc003;
/*  59 */     this.enc004 = enc004;
/*  60 */     this.enc005 = enc005;
/*  61 */     this.enc006 = enc006;
/*  62 */     this.eic009 = eic009;
/*  63 */     this.aic167 = aic167;
/*  64 */     this.eac062 = eac062;
/*  65 */     this.eac063 = eac063;
/*     */     
/*  67 */     this.enc010 = enc010;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Icn2(Icn2Id id, Long aaz159, Long aae199, Long aae201, Date aic162, String enc001, Long aac022, Double aic165, Double enc002, Double enc003, Double enc004, Double enc005, Double enc006, Double eic009, Double aic167, Long eac062, Double eac063, String aae013, String enc010, String enc111) {
/*  76 */     this.id = id;
/*  77 */     this.aaz159 = aaz159;
/*  78 */     this.aae199 = aae199;
/*  79 */     this.aae201 = aae201;
/*  80 */     this.aic162 = aic162;
/*  81 */     this.enc001 = enc001;
/*  82 */     this.aac022 = aac022;
/*  83 */     this.aic165 = aic165;
/*  84 */     this.enc002 = enc002;
/*  85 */     this.enc003 = enc003;
/*  86 */     this.enc004 = enc004;
/*  87 */     this.enc005 = enc005;
/*  88 */     this.enc006 = enc006;
/*  89 */     this.eic009 = eic009;
/*  90 */     this.aic167 = aic167;
/*  91 */     this.eac062 = eac062;
/*  92 */     this.eac063 = eac063;
/*  93 */     this.aae013 = aae013;
/*     */     
/*  95 */     this.enc010 = enc010;
/*  96 */     this.enc111 = enc111;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Icn2Id getId() {
/* 102 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Icn2Id id) {
/* 106 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Long getAaz159() {
/* 110 */     return this.aaz159;
/*     */   }
/*     */   
/*     */   public void setAaz159(Long aaz159) {
/* 114 */     this.aaz159 = aaz159;
/*     */   }
/*     */   
/*     */   public Long getAae199() {
/* 118 */     return this.aae199;
/*     */   }
/*     */   
/*     */   public void setAae199(Long aae199) {
/* 122 */     this.aae199 = aae199;
/*     */   }
/*     */   
/*     */   public Long getAae201() {
/* 126 */     return this.aae201;
/*     */   }
/*     */   
/*     */   public void setAae201(Long aae201) {
/* 130 */     this.aae201 = aae201;
/*     */   }
/*     */   
/*     */   public Date getAic162() {
/* 134 */     return this.aic162;
/*     */   }
/*     */   
/*     */   public void setAic162(Date aic162) {
/* 138 */     this.aic162 = aic162;
/*     */   }
/*     */   
/*     */   public String getEnc001() {
/* 142 */     return this.enc001;
/*     */   }
/*     */   
/*     */   public void setEnc001(String enc001) {
/* 146 */     this.enc001 = enc001;
/*     */   }
/*     */   
/*     */   public Long getAac022() {
/* 150 */     return this.aac022;
/*     */   }
/*     */   
/*     */   public void setAac022(Long aac022) {
/* 154 */     this.aac022 = aac022;
/*     */   }
/*     */   
/*     */   public Double getAic165() {
/* 158 */     return this.aic165;
/*     */   }
/*     */   
/*     */   public void setAic165(Double aic165) {
/* 162 */     this.aic165 = aic165;
/*     */   }
/*     */   
/*     */   public Double getEnc002() {
/* 166 */     return this.enc002;
/*     */   }
/*     */   
/*     */   public void setEnc002(Double enc002) {
/* 170 */     this.enc002 = enc002;
/*     */   }
/*     */   
/*     */   public Double getEnc003() {
/* 174 */     return this.enc003;
/*     */   }
/*     */   
/*     */   public void setEnc003(Double enc003) {
/* 178 */     this.enc003 = enc003;
/*     */   }
/*     */   
/*     */   public Double getEnc004() {
/* 182 */     return this.enc004;
/*     */   }
/*     */   
/*     */   public void setEnc004(Double enc004) {
/* 186 */     this.enc004 = enc004;
/*     */   }
/*     */   
/*     */   public Double getEnc005() {
/* 190 */     return this.enc005;
/*     */   }
/*     */   
/*     */   public void setEnc005(Double enc005) {
/* 194 */     this.enc005 = enc005;
/*     */   }
/*     */   
/*     */   public Double getEnc006() {
/* 198 */     return this.enc006;
/*     */   }
/*     */   
/*     */   public void setEnc006(Double enc006) {
/* 202 */     this.enc006 = enc006;
/*     */   }
/*     */   
/*     */   public Double getEic009() {
/* 206 */     return this.eic009;
/*     */   }
/*     */   
/*     */   public void setEic009(Double eic009) {
/* 210 */     this.eic009 = eic009;
/*     */   }
/*     */   
/*     */   public Double getAic167() {
/* 214 */     return this.aic167;
/*     */   }
/*     */   
/*     */   public void setAic167(Double aic167) {
/* 218 */     this.aic167 = aic167;
/*     */   }
/*     */   
/*     */   public Long getEac062() {
/* 222 */     return this.eac062;
/*     */   }
/*     */   
/*     */   public void setEac062(Long eac062) {
/* 226 */     this.eac062 = eac062;
/*     */   }
/*     */   
/*     */   public Double getEac063() {
/* 230 */     return this.eac063;
/*     */   }
/*     */   
/*     */   public void setEac063(Double eac063) {
/* 234 */     this.eac063 = eac063;
/*     */   }
/*     */   
/*     */   public String getAae013() {
/* 238 */     return this.aae013;
/*     */   }
/*     */   
/*     */   public void setAae013(String aae013) {
/* 242 */     this.aae013 = aae013;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEnc010() {
/* 248 */     return this.enc010;
/*     */   }
/*     */   
/*     */   public void setEnc010(String enc010) {
/* 252 */     this.enc010 = enc010;
/*     */   }
/*     */   
/*     */   public String getEnc111() {
/* 256 */     return this.enc111;
/*     */   }
/*     */   
/*     */   public void setEnc111(String enc111) {
/* 260 */     this.enc111 = enc111;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\entity\Icn2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
