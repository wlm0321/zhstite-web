/*     */ package WEB.com.insigma.siis.local.module.fundcollection.landpayment;
/*     */ 
/*     */ import com.insigma.odin.framework.ActionFormSupport;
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
/*     */ public class LandPayMentForm
/*     */   extends ActionFormSupport
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private String ybbj;
/*     */   private Long eaz036;
/*     */   private Long eaz037;
/*  24 */   private Long eac003 = Long.valueOf(0L);
/*     */ 
/*     */ 
/*     */   
/*     */   private double aic020;
/*     */ 
/*     */ 
/*     */   
/*     */   private double eaa048;
/*     */ 
/*     */ 
/*     */   
/*     */   private Long aaz159;
/*     */ 
/*     */ 
/*     */   
/*     */   private Long aaz157;
/*     */ 
/*     */ 
/*     */   
/*     */   private Long aaz001;
/*     */ 
/*     */ 
/*     */   
/*     */   private Long aac001;
/*     */ 
/*     */ 
/*     */   
/*     */   private String aae140;
/*     */ 
/*     */   
/*     */   private String ezd001;
/*     */ 
/*     */   
/*     */   private String aab033;
/*     */ 
/*     */   
/*     */   private String aac003;
/*     */ 
/*     */   
/*     */   private Long aaz002;
/*     */ 
/*     */   
/*     */   private Long sno;
/*     */ 
/*     */   
/*     */   private String aaa121;
/*     */ 
/*     */   
/*     */   private String ezd017;
/*     */ 
/*     */   
/*     */   private Double aaa116;
/*     */ 
/*     */   
/*     */   private String gridData;
/*     */ 
/*     */   
/*     */   private String aaa115;
/*     */ 
/*     */   
/*     */   private String eaa035;
/*     */ 
/*     */   
/*     */   private String eaz133;
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getSno() {
/*  93 */     return this.sno;
/*     */   }
/*     */   public void setSno(Long sno) {
/*  96 */     this.sno = sno;
/*     */   }
/*     */   public String getAaa121() {
/*  99 */     return this.aaa121;
/*     */   }
/*     */   public void setAaa121(String aaa121) {
/* 102 */     this.aaa121 = aaa121;
/*     */   }
/*     */   public String getEzd017() {
/* 105 */     return this.ezd017;
/*     */   }
/*     */   public void setEzd017(String ezd017) {
/* 108 */     this.ezd017 = ezd017;
/*     */   }
/*     */   public Double getAaa116() {
/* 111 */     return this.aaa116;
/*     */   }
/*     */   public void setAaa116(Double aaa116) {
/* 114 */     this.aaa116 = aaa116;
/*     */   }
/*     */   public String getAaa115() {
/* 117 */     return this.aaa115;
/*     */   }
/*     */   public void setAaa115(String aaa115) {
/* 120 */     this.aaa115 = aaa115;
/*     */   }
/*     */   public String getEaa035() {
/* 123 */     return this.eaa035;
/*     */   }
/*     */   public void setEaa035(String eaa035) {
/* 126 */     this.eaa035 = eaa035;
/*     */   }
/*     */   public String getEaz133() {
/* 129 */     return this.eaz133;
/*     */   }
/*     */   public void setEaz133(String eaz133) {
/* 132 */     this.eaz133 = eaz133;
/*     */   }
/*     */   public Long getEaz036() {
/* 135 */     return this.eaz036;
/*     */   }
/*     */   public void setEaz036(Long eaz036) {
/* 138 */     this.eaz036 = eaz036;
/*     */   }
/*     */   public Long getEaz037() {
/* 141 */     return this.eaz037;
/*     */   }
/*     */   public void setEaz037(Long eaz037) {
/* 144 */     this.eaz037 = eaz037;
/*     */   }
/*     */   public Long getEac003() {
/* 147 */     return this.eac003;
/*     */   }
/*     */   public void setEac003(Long eac003) {
/* 150 */     this.eac003 = eac003;
/*     */   }
/*     */   public double getAic020() {
/* 153 */     return this.aic020;
/*     */   }
/*     */   public void setAic020(double aic020) {
/* 156 */     this.aic020 = aic020;
/*     */   }
/*     */   public double getEaa048() {
/* 159 */     return this.eaa048;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getGridData() {
/* 164 */     return this.gridData;
/*     */   }
/*     */   public void setGridData(String gridData) {
/* 167 */     this.gridData = gridData;
/*     */   }
/*     */   public void setEaa048(double eaa048) {
/* 170 */     this.eaa048 = eaa048;
/*     */   }
/*     */   public Long getAaz159() {
/* 173 */     return this.aaz159;
/*     */   }
/*     */   public void setAaz159(Long aaz159) {
/* 176 */     this.aaz159 = aaz159;
/*     */   }
/*     */   public Long getAaz157() {
/* 179 */     return this.aaz157;
/*     */   }
/*     */   public void setAaz157(Long aaz157) {
/* 182 */     this.aaz157 = aaz157;
/*     */   }
/*     */   public Long getAaz001() {
/* 185 */     return this.aaz001;
/*     */   }
/*     */   public void setAaz001(Long aaz001) {
/* 188 */     this.aaz001 = aaz001;
/*     */   }
/*     */   public Long getAac001() {
/* 191 */     return this.aac001;
/*     */   }
/*     */   public void setAac001(Long aac001) {
/* 194 */     this.aac001 = aac001;
/*     */   }
/*     */   public String getAae140() {
/* 197 */     return this.aae140;
/*     */   }
/*     */   public void setAae140(String aae140) {
/* 200 */     this.aae140 = aae140;
/*     */   }
/*     */   public String getEzd001() {
/* 203 */     return this.ezd001;
/*     */   }
/*     */   public void setEzd001(String ezd001) {
/* 206 */     this.ezd001 = ezd001;
/*     */   }
/*     */   public String getAab033() {
/* 209 */     return this.aab033;
/*     */   }
/*     */   public void setAab033(String aab033) {
/* 212 */     this.aab033 = aab033;
/*     */   }
/*     */   public String getAac003() {
/* 215 */     return this.aac003;
/*     */   }
/*     */   public void setAac003(String aac003) {
/* 218 */     this.aac003 = aac003;
/*     */   }
/*     */   public Long getAaz002() {
/* 221 */     return this.aaz002;
/*     */   }
/*     */   public void setAaz002(Long aaz002) {
/* 224 */     this.aaz002 = aaz002;
/*     */   }
/*     */   public String getYbbj() {
/* 227 */     return this.ybbj;
/*     */   }
/*     */   public void setYbbj(String ybbj) {
/* 230 */     this.ybbj = ybbj;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\landpayment\LandPayMentForm.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
