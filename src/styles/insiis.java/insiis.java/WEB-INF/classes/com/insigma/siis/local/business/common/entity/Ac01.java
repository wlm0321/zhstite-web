/*     */ package WEB.com.insigma.siis.local.business.common.entity;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Ac01
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = -8863426193442091144L;
/*     */   private Long aac001;
/*     */   private Long aaz308;
/*     */   private String eac001;
/*     */   private String aaa029;
/*     */   private String aae135;
/*     */   private String aab301;
/*     */   private String aac003;
/*     */   private String aac004;
/*     */   private String aac005;
/*     */   private Long aac006;
/*     */   private Long aac007;
/*     */   private String aac009;
/*     */   private String aac010;
/*     */   private String eab009;
/*     */   private String eab030;
/*     */   private String aac011;
/*     */   private String aac012;
/*     */   private String aac014;
/*     */   private String aac015;
/*     */   private String aac017;
/*     */   private String aac020;
/*     */   private String aae005;
/*     */   private String aae006;
/*     */   private String aae007;
/*     */   private String aae159;
/*     */   private String aab401;
/*     */   private String aae147;
/*     */   private String eac101;
/*     */   private String aac028;
/*     */   private String aae013;
/*     */   private String eac149;
/*  46 */   private Long eac164 = Long.valueOf(0L);
/*     */ 
/*     */   
/*     */   private String eac165;
/*     */   
/*     */   private String eac068;
/*     */   
/*     */   private String enc110;
/*     */   
/*     */   private String eac172;
/*     */   
/*     */   private String eac173;
/*     */   
/*     */   private Long eac174;
/*     */ 
/*     */   
/*     */   public Ac01() {}
/*     */ 
/*     */   
/*     */   public Ac01(Long aac001, String eac001, String aaa029, String aae135, String aac003, String aac004, String aac005, Long aac006, String aac009, String aae147, String aac028, String eac165, Long eac164) {
/*  66 */     this.aac001 = aac001;
/*  67 */     this.eac001 = eac001;
/*  68 */     this.aaa029 = aaa029;
/*  69 */     this.aae135 = aae135;
/*  70 */     this.aac003 = aac003;
/*  71 */     this.aac004 = aac004;
/*  72 */     this.aac005 = aac005;
/*  73 */     this.aac006 = aac006;
/*  74 */     this.aac009 = aac009;
/*  75 */     this.aae147 = aae147;
/*  76 */     this.aac028 = aac028;
/*  77 */     this.eac164 = eac164;
/*  78 */     this.eac165 = eac165;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ac01(Long aac001, Long aaz308, String eac001, String aaa029, String aae135, String aab301, String aac003, String aac004, String aac005, Long aac006, Long aac007, String aac009, String aac010, String eab009, String eab030, String aac011, String aac012, String aac014, String aac015, String aac017, String aac020, String aae005, String aae006, String aae007, String aae159, String aab401, String aae147, String eac101, String aac028, String aae013, String eac149, String eac165, Long eac164, String eac068, String enc110, String eac172, String eac173, Long eac174) {
/*  91 */     this.aac001 = aac001;
/*  92 */     this.aaz308 = aaz308;
/*  93 */     this.eac001 = eac001;
/*  94 */     this.aaa029 = aaa029;
/*  95 */     this.aae135 = aae135;
/*  96 */     this.aab301 = aab301;
/*  97 */     this.aac003 = aac003;
/*  98 */     this.aac004 = aac004;
/*  99 */     this.aac005 = aac005;
/* 100 */     this.aac006 = aac006;
/* 101 */     this.aac007 = aac007;
/* 102 */     this.aac009 = aac009;
/* 103 */     this.aac010 = aac010;
/* 104 */     this.eab009 = eab009;
/* 105 */     this.eab030 = eab030;
/* 106 */     this.aac011 = aac011;
/* 107 */     this.aac012 = aac012;
/* 108 */     this.aac014 = aac014;
/* 109 */     this.aac015 = aac015;
/* 110 */     this.aac017 = aac017;
/* 111 */     this.aac020 = aac020;
/* 112 */     this.aae005 = aae005;
/* 113 */     this.aae006 = aae006;
/* 114 */     this.aae007 = aae007;
/* 115 */     this.aae159 = aae159;
/* 116 */     this.aab401 = aab401;
/* 117 */     this.aae147 = aae147;
/* 118 */     this.eac101 = eac101;
/* 119 */     this.aac028 = aac028;
/* 120 */     this.aae013 = aae013;
/* 121 */     this.eac149 = eac149;
/* 122 */     this.eac164 = eac164;
/* 123 */     this.eac165 = eac165;
/* 124 */     this.eac068 = eac068;
/* 125 */     this.enc110 = enc110;
/* 126 */     this.eac172 = eac172;
/* 127 */     this.eac173 = eac173;
/* 128 */     this.eac174 = eac174;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getAac001() {
/* 134 */     return this.aac001;
/*     */   }
/*     */   
/*     */   public void setAac001(Long aac001) {
/* 138 */     this.aac001 = aac001;
/*     */   }
/*     */   
/*     */   public Long getAaz308() {
/* 142 */     return this.aaz308;
/*     */   }
/*     */   
/*     */   public void setAaz308(Long aaz308) {
/* 146 */     this.aaz308 = aaz308;
/*     */   }
/*     */   public String getEac068() {
/* 149 */     return this.eac068;
/*     */   }
/*     */   public void setEac068(String eac068) {
/* 152 */     this.eac068 = eac068;
/*     */   }
/*     */   public String getEac001() {
/* 155 */     return this.eac001;
/*     */   }
/*     */   
/*     */   public void setEac001(String eac001) {
/* 159 */     this.eac001 = eac001;
/*     */   }
/*     */   
/*     */   public String getAaa029() {
/* 163 */     return this.aaa029;
/*     */   }
/*     */   
/*     */   public void setAaa029(String aaa029) {
/* 167 */     this.aaa029 = aaa029;
/*     */   }
/*     */   
/*     */   public String getAae135() {
/* 171 */     return this.aae135;
/*     */   }
/*     */   
/*     */   public void setAae135(String aae135) {
/* 175 */     this.aae135 = aae135;
/*     */   }
/*     */   
/*     */   public String getAab301() {
/* 179 */     return this.aab301;
/*     */   }
/*     */   
/*     */   public void setAab301(String aab301) {
/* 183 */     this.aab301 = aab301;
/*     */   }
/*     */   
/*     */   public String getAac003() {
/* 187 */     return this.aac003;
/*     */   }
/*     */   
/*     */   public void setAac003(String aac003) {
/* 191 */     this.aac003 = aac003;
/*     */   }
/*     */   
/*     */   public String getAac004() {
/* 195 */     return this.aac004;
/*     */   }
/*     */   
/*     */   public void setAac004(String aac004) {
/* 199 */     this.aac004 = aac004;
/*     */   }
/*     */   
/*     */   public String getAac005() {
/* 203 */     return this.aac005;
/*     */   }
/*     */   
/*     */   public void setAac005(String aac005) {
/* 207 */     this.aac005 = aac005;
/*     */   }
/*     */   
/*     */   public Long getAac006() {
/* 211 */     return this.aac006;
/*     */   }
/*     */   
/*     */   public void setAac006(Long aac006) {
/* 215 */     this.aac006 = aac006;
/*     */   }
/*     */   
/*     */   public Long getAac007() {
/* 219 */     return this.aac007;
/*     */   }
/*     */   
/*     */   public void setAac007(Long aac007) {
/* 223 */     this.aac007 = aac007;
/*     */   }
/*     */   
/*     */   public String getAac009() {
/* 227 */     return this.aac009;
/*     */   }
/*     */   
/*     */   public void setAac009(String aac009) {
/* 231 */     this.aac009 = aac009;
/*     */   }
/*     */   
/*     */   public String getAac010() {
/* 235 */     return this.aac010;
/*     */   }
/*     */   
/*     */   public void setAac010(String aac010) {
/* 239 */     this.aac010 = aac010;
/*     */   }
/*     */   
/*     */   public String getEab009() {
/* 243 */     return this.eab009;
/*     */   }
/*     */   
/*     */   public void setEab009(String eab009) {
/* 247 */     this.eab009 = eab009;
/*     */   }
/*     */   
/*     */   public String getEab030() {
/* 251 */     return this.eab030;
/*     */   }
/*     */   
/*     */   public void setEab030(String eab030) {
/* 255 */     this.eab030 = eab030;
/*     */   }
/*     */   
/*     */   public String getAac011() {
/* 259 */     return this.aac011;
/*     */   }
/*     */   
/*     */   public void setAac011(String aac011) {
/* 263 */     this.aac011 = aac011;
/*     */   }
/*     */   
/*     */   public String getAac012() {
/* 267 */     return this.aac012;
/*     */   }
/*     */   
/*     */   public void setAac012(String aac012) {
/* 271 */     this.aac012 = aac012;
/*     */   }
/*     */   
/*     */   public String getAac014() {
/* 275 */     return this.aac014;
/*     */   }
/*     */   
/*     */   public void setAac014(String aac014) {
/* 279 */     this.aac014 = aac014;
/*     */   }
/*     */   
/*     */   public String getAac015() {
/* 283 */     return this.aac015;
/*     */   }
/*     */   
/*     */   public void setAac015(String aac015) {
/* 287 */     this.aac015 = aac015;
/*     */   }
/*     */   
/*     */   public String getAac017() {
/* 291 */     return this.aac017;
/*     */   }
/*     */   
/*     */   public void setAac017(String aac017) {
/* 295 */     this.aac017 = aac017;
/*     */   }
/*     */   
/*     */   public String getAac020() {
/* 299 */     return this.aac020;
/*     */   }
/*     */   
/*     */   public void setAac020(String aac020) {
/* 303 */     this.aac020 = aac020;
/*     */   }
/*     */   
/*     */   public String getAae005() {
/* 307 */     return this.aae005;
/*     */   }
/*     */   
/*     */   public void setAae005(String aae005) {
/* 311 */     this.aae005 = aae005;
/*     */   }
/*     */   
/*     */   public String getAae006() {
/* 315 */     return this.aae006;
/*     */   }
/*     */   
/*     */   public void setAae006(String aae006) {
/* 319 */     this.aae006 = aae006;
/*     */   }
/*     */   
/*     */   public String getAae007() {
/* 323 */     return this.aae007;
/*     */   }
/*     */   
/*     */   public void setAae007(String aae007) {
/* 327 */     this.aae007 = aae007;
/*     */   }
/*     */   
/*     */   public String getAae159() {
/* 331 */     return this.aae159;
/*     */   }
/*     */   
/*     */   public void setAae159(String aae159) {
/* 335 */     this.aae159 = aae159;
/*     */   }
/*     */   
/*     */   public String getAab401() {
/* 339 */     return this.aab401;
/*     */   }
/*     */   
/*     */   public void setAab401(String aab401) {
/* 343 */     this.aab401 = aab401;
/*     */   }
/*     */   
/*     */   public String getAae147() {
/* 347 */     return this.aae147;
/*     */   }
/*     */   
/*     */   public void setAae147(String aae147) {
/* 351 */     this.aae147 = aae147;
/*     */   }
/*     */   
/*     */   public String getEac101() {
/* 355 */     return this.eac101;
/*     */   }
/*     */   
/*     */   public void setEac101(String eac101) {
/* 359 */     this.eac101 = eac101;
/*     */   }
/*     */   
/*     */   public String getAac028() {
/* 363 */     return this.aac028;
/*     */   }
/*     */   
/*     */   public void setAac028(String aac028) {
/* 367 */     this.aac028 = aac028;
/*     */   }
/*     */   
/*     */   public String getAae013() {
/* 371 */     return this.aae013;
/*     */   }
/*     */   
/*     */   public void setAae013(String aae013) {
/* 375 */     this.aae013 = aae013;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getEac149() {
/* 380 */     return this.eac149;
/*     */   }
/*     */   
/*     */   public void setEac149(String eac149) {
/* 384 */     this.eac149 = eac149;
/*     */   }
/*     */   
/*     */   public Long getEac164() {
/* 388 */     return this.eac164;
/*     */   }
/*     */   
/*     */   public void setEac164(Long eac164) {
/* 392 */     this.eac164 = eac164;
/*     */   }
/*     */   
/*     */   public String getEac165() {
/* 396 */     return this.eac165;
/*     */   }
/*     */   
/*     */   public void setEac165(String eac165) {
/* 400 */     this.eac165 = eac165;
/*     */   }
/*     */   
/*     */   public String getEnc110() {
/* 404 */     return this.enc110;
/*     */   }
/*     */   
/*     */   public void setEnc110(String enc110) {
/* 408 */     this.enc110 = enc110;
/*     */   }
/*     */   public String getEac172() {
/* 411 */     return this.eac172;
/*     */   }
/*     */   
/*     */   public void setEac172(String eac172) {
/* 415 */     this.eac172 = eac172;
/*     */   }
/*     */   
/*     */   public String getEac173() {
/* 419 */     return this.eac173;
/*     */   }
/*     */   
/*     */   public void setEac173(String eac173) {
/* 423 */     this.eac173 = eac173;
/*     */   }
/*     */   
/*     */   public Long getEac174() {
/* 427 */     return this.eac174;
/*     */   }
/*     */   
/*     */   public void setEac174(Long eac174) {
/* 431 */     this.eac174 = eac174;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\entity\Ac01.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
