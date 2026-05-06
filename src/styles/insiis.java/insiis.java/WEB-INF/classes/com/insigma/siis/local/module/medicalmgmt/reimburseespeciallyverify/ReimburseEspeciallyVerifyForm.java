/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.reimburseespeciallyverify;
/*     */ 
/*     */ import com.insigma.odin.framework.ActionFormSupport;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ReimburseEspeciallyVerifyForm
/*     */   extends ActionFormSupport
/*     */ {
/*     */   private static final long serialVersionUID = -5744680719958974972L;
/*     */   private String aae030;
/*     */   private String aae031;
/*     */   private String eaz024;
/*     */   private String aae209;
/*     */   private String ake056;
/*     */   private String eaz015;
/*     */   private String eaz016;
/*     */   private String eaz017;
/*     */   private String eaz018;
/*     */   private String eaz019;
/*     */   private String eaz020;
/*     */   private String eaz021;
/*     */   private String eaz022;
/*     */   private String eaz023;
/*     */   private String aae194;
/*     */   private String akb081;
/*     */   private String akb082;
/*     */   private String akb090;
/*     */   private String akb094;
/*     */   private String aka018;
/*     */   private String aae011;
/*     */   private String aae036;
/*     */   private String aae016;
/*     */   private String aae014;
/*     */   private String aae015;
/*     */   private String aae013;
/*     */   private String grid1Data;
/*     */   private String flag;
/*     */   
/*     */   public String getAae031() {
/*  42 */     return this.aae031;
/*     */   }
/*     */   public void setAae031(String aae031) {
/*  45 */     this.aae031 = aae031;
/*     */   }
/*     */   public String getAae209() {
/*  48 */     return this.aae209;
/*     */   }
/*     */   public void setAae209(String aae209) {
/*  51 */     this.aae209 = aae209;
/*     */   }
/*     */   public String getAke056() {
/*  54 */     return this.ake056;
/*     */   }
/*     */   public void setAke056(String ake056) {
/*  57 */     this.ake056 = ake056;
/*     */   }
/*     */   public String getEaz015() {
/*  60 */     return this.eaz015;
/*     */   }
/*     */   public void setEaz015(String eaz015) {
/*  63 */     this.eaz015 = eaz015;
/*     */   }
/*     */   public String getEaz016() {
/*  66 */     return this.eaz016;
/*     */   }
/*     */   public void setEaz016(String eaz016) {
/*  69 */     this.eaz016 = eaz016;
/*     */   }
/*     */   public String getEaz017() {
/*  72 */     return this.eaz017;
/*     */   }
/*     */   public void setEaz017(String eaz017) {
/*  75 */     this.eaz017 = eaz017;
/*     */   }
/*     */   public String getEaz018() {
/*  78 */     return this.eaz018;
/*     */   }
/*     */   public void setEaz018(String eaz018) {
/*  81 */     this.eaz018 = eaz018;
/*     */   }
/*     */   public String getEaz019() {
/*  84 */     return this.eaz019;
/*     */   }
/*     */   public void setEaz019(String eaz019) {
/*  87 */     this.eaz019 = eaz019;
/*     */   }
/*     */   public String getEaz020() {
/*  90 */     return this.eaz020;
/*     */   }
/*     */   public void setEaz020(String eaz020) {
/*  93 */     this.eaz020 = eaz020;
/*     */   }
/*     */   public String getEaz021() {
/*  96 */     return this.eaz021;
/*     */   }
/*     */   public void setEaz021(String eaz021) {
/*  99 */     this.eaz021 = eaz021;
/*     */   }
/*     */   public String getEaz022() {
/* 102 */     return this.eaz022;
/*     */   }
/*     */   public void setEaz022(String eaz022) {
/* 105 */     this.eaz022 = eaz022;
/*     */   }
/*     */   public String getEaz023() {
/* 108 */     return this.eaz023;
/*     */   }
/*     */   public void setEaz023(String eaz023) {
/* 111 */     this.eaz023 = eaz023;
/*     */   }
/*     */   public String getAae194() {
/* 114 */     return this.aae194;
/*     */   }
/*     */   public void setAae194(String aae194) {
/* 117 */     this.aae194 = aae194;
/*     */   }
/*     */   public String getAkb081() {
/* 120 */     return this.akb081;
/*     */   }
/*     */   public void setAkb081(String akb081) {
/* 123 */     this.akb081 = akb081;
/*     */   }
/*     */   public String getAkb082() {
/* 126 */     return this.akb082;
/*     */   }
/*     */   public void setAkb082(String akb082) {
/* 129 */     this.akb082 = akb082;
/*     */   }
/*     */   public String getAkb090() {
/* 132 */     return this.akb090;
/*     */   }
/*     */   public void setAkb090(String akb090) {
/* 135 */     this.akb090 = akb090;
/*     */   }
/*     */   public String getAkb094() {
/* 138 */     return this.akb094;
/*     */   }
/*     */   public void setAkb094(String akb094) {
/* 141 */     this.akb094 = akb094;
/*     */   }
/*     */   public String getAka018() {
/* 144 */     return this.aka018;
/*     */   }
/*     */   public void setAka018(String aka018) {
/* 147 */     this.aka018 = aka018;
/*     */   }
/*     */   public String getAae011() {
/* 150 */     return this.aae011;
/*     */   }
/*     */   public void setAae011(String aae011) {
/* 153 */     this.aae011 = aae011;
/*     */   }
/*     */   public String getAae036() {
/* 156 */     return this.aae036;
/*     */   }
/*     */   public void setAae036(String aae036) {
/* 159 */     this.aae036 = aae036;
/*     */   }
/*     */   public String getAae016() {
/* 162 */     return this.aae016;
/*     */   }
/*     */   public void setAae016(String aae016) {
/* 165 */     this.aae016 = aae016;
/*     */   }
/*     */   public String getAae014() {
/* 168 */     return this.aae014;
/*     */   }
/*     */   public void setAae014(String aae014) {
/* 171 */     this.aae014 = aae014;
/*     */   }
/*     */   public String getAae015() {
/* 174 */     return this.aae015;
/*     */   }
/*     */   public void setAae015(String aae015) {
/* 177 */     this.aae015 = aae015;
/*     */   }
/*     */   public String getAae013() {
/* 180 */     return this.aae013;
/*     */   }
/*     */   public void setAae013(String aae013) {
/* 183 */     this.aae013 = aae013;
/*     */   }
/*     */   public String getGrid1Data() {
/* 186 */     return this.grid1Data;
/*     */   }
/*     */   public void setGrid1Data(String grid1Data) {
/* 189 */     this.grid1Data = grid1Data;
/*     */   }
/*     */   public String getFlag() {
/* 192 */     return this.flag;
/*     */   }
/*     */   public void setFlag(String flag) {
/* 195 */     this.flag = flag;
/*     */   }
/*     */   public String getEaz024() {
/* 198 */     return this.eaz024;
/*     */   }
/*     */   public void setEaz024(String eaz024) {
/* 201 */     this.eaz024 = eaz024;
/*     */   }
/*     */   public String getAae030() {
/* 204 */     return this.aae030;
/*     */   }
/*     */   public void setAae030(String aae030) {
/* 207 */     this.aae030 = aae030;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\reimburseespeciallyverify\ReimburseEspeciallyVerifyForm.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
