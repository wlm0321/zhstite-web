/*     */ package WEB.com.insigma.siis.local.business.benefitpay.entity;
/*     */ 
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import java.io.Serializable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Ac60
/*     */   implements Serializable
/*     */ {
/*     */   private Ac60Id id;
/*     */   private Long aaz159;
/*     */   private Long aaz001;
/*     */   private Long eae007;
/*     */   private Long eae008;
/*     */   private String aae116;
/*     */   private String aae145;
/*     */   private String aae008;
/*     */   private String aae010;
/*     */   private String eaz049;
/*     */   private String aae009;
/*     */   private String eac014;
/*     */   private String eac015;
/*     */   private String eac016;
/*     */   private String eab009;
/*     */   private String eab030;
/*     */   private String aae005;
/*     */   private String aae006;
/*     */   private String aae007;
/*     */   
/*     */   public Ac60() {}
/*     */   
/*     */   public Ac60(Ac60Id id, Long aaz159, Long aaz001, Long eae007, String aae116, String aae145, Long prseno) {
/*  40 */     this.id = id;
/*  41 */     this.aaz159 = aaz159;
/*  42 */     this.aaz001 = aaz001;
/*  43 */     this.eae007 = eae007;
/*  44 */     this.aae116 = aae116;
/*  45 */     this.aae145 = aae145;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ac60(Ac60Id id, Long aaz159, Long aaz001, Long eae007, Long eae008, String aae116, String aae145, String aae008, String aae010, String eaz049, String aae009, String eac014, String eac015, String eac016, Long prseno, String eab009, String eab030, String aae005, String aae006, String aae007) {
/*  55 */     this.id = id;
/*  56 */     this.aaz159 = aaz159;
/*  57 */     this.aaz001 = aaz001;
/*  58 */     this.eae007 = eae007;
/*  59 */     this.eae008 = eae008;
/*  60 */     this.aae116 = aae116;
/*  61 */     this.aae145 = aae145;
/*  62 */     this.aae008 = aae008;
/*  63 */     this.aae010 = aae010;
/*  64 */     this.eaz049 = eaz049;
/*  65 */     this.aae009 = aae009;
/*  66 */     this.eac014 = eac014;
/*  67 */     this.eac015 = eac015;
/*  68 */     this.eac016 = eac016;
/*     */     
/*  70 */     this.eab009 = eab009;
/*  71 */     this.eab030 = eab030;
/*  72 */     this.aae005 = aae005;
/*  73 */     this.aae006 = aae006;
/*  74 */     this.aae007 = aae007;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Ac60Id getId() {
/*  80 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Ac60Id id) {
/*  84 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Long getAaz159() {
/*  88 */     return this.aaz159;
/*     */   }
/*     */   
/*     */   public void setAaz159(Long aaz159) {
/*  92 */     this.aaz159 = aaz159;
/*     */   }
/*     */   
/*     */   public Long getAaz001() {
/*  96 */     return this.aaz001;
/*     */   }
/*     */   
/*     */   public void setAaz001(Long aaz001) {
/* 100 */     this.aaz001 = aaz001;
/*     */   }
/*     */   
/*     */   public Long getEae007() {
/* 104 */     return this.eae007;
/*     */   }
/*     */   
/*     */   public void setEae007(Long eae007) {
/* 108 */     this.eae007 = eae007;
/*     */   }
/*     */   
/*     */   public Long getEae008() {
/* 112 */     return this.eae008;
/*     */   }
/*     */   
/*     */   public void setEae008(Long eae008) {
/* 116 */     this.eae008 = eae008;
/*     */   }
/*     */   
/*     */   public String getAae116() {
/* 120 */     return this.aae116;
/*     */   }
/*     */   
/*     */   public void setAae116(String aae116) {
/* 124 */     this.aae116 = aae116;
/*     */   }
/*     */   
/*     */   public String getAae145() {
/* 128 */     return this.aae145;
/*     */   }
/*     */   
/*     */   public void setAae145(String aae145) {
/* 132 */     this.aae145 = aae145;
/*     */   }
/*     */   
/*     */   public String getAae008() {
/* 136 */     return this.aae008;
/*     */   }
/*     */   
/*     */   public void setAae008(String aae008) {
/* 140 */     this.aae008 = aae008;
/*     */   }
/*     */   
/*     */   public String getAae010() {
/* 144 */     return this.aae010;
/*     */   }
/*     */   
/*     */   public void setAae010(String aae010) {
/* 148 */     this.aae010 = aae010;
/*     */   }
/*     */   
/*     */   public String getEaz049() {
/* 152 */     return this.eaz049;
/*     */   }
/*     */   
/*     */   public void setEaz049(String eaz049) {
/* 156 */     this.eaz049 = eaz049;
/*     */   }
/*     */   
/*     */   public String getAae009() {
/* 160 */     return this.aae009;
/*     */   }
/*     */   
/*     */   public void setAae009(String aae009) {
/* 164 */     this.aae009 = aae009;
/*     */   }
/*     */   
/*     */   public String getEac014() {
/* 168 */     return this.eac014;
/*     */   }
/*     */   
/*     */   public void setEac014(String eac014) {
/* 172 */     this.eac014 = eac014;
/*     */   }
/*     */   
/*     */   public String getEac015() {
/* 176 */     return this.eac015;
/*     */   }
/*     */   
/*     */   public void setEac015(String eac015) {
/* 180 */     this.eac015 = eac015;
/*     */   }
/*     */   
/*     */   public String getEac016() {
/* 184 */     return this.eac016;
/*     */   }
/*     */   
/*     */   public void setEac016(String eac016) {
/* 188 */     this.eac016 = eac016;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getEab009() {
/* 193 */     return this.eab009;
/*     */   }
/*     */   
/*     */   public void setEab009(String eab009) {
/* 197 */     this.eab009 = eab009;
/*     */   }
/*     */   
/*     */   public String getEab030() {
/* 201 */     return this.eab030;
/*     */   }
/*     */   
/*     */   public void setEab030(String eab030) {
/* 205 */     this.eab030 = eab030;
/*     */   }
/*     */   
/*     */   public String getAae005() {
/* 209 */     return this.aae005;
/*     */   }
/*     */   
/*     */   public void setAae005(String aae005) {
/* 213 */     this.aae005 = aae005;
/*     */   }
/*     */   
/*     */   public String getAae006() {
/* 217 */     return this.aae006;
/*     */   }
/*     */   
/*     */   public void setAae006(String aae006) {
/* 221 */     this.aae006 = aae006;
/*     */   }
/*     */   
/*     */   public String getAae007() {
/* 225 */     return this.aae007;
/*     */   }
/*     */   
/*     */   public void setAae007(String aae007) {
/* 229 */     this.aae007 = aae007;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\benefitpay\entity\Ac60.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
