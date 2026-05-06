/*     */ package WEB.com.insigma.siis.local.util;
/*     */ 
/*     */ import java.math.BigDecimal;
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
/*     */ 
/*     */ public class Arith
/*     */ {
/*     */   private static final int DEF_DIV_SCALE = 10;
/*     */   
/*     */   public static double add(double v1, double v2) {
/*  26 */     BigDecimal b1 = new BigDecimal(Double.toString(v1));
/*  27 */     BigDecimal b2 = new BigDecimal(Double.toString(v2));
/*  28 */     return b1.add(b2).doubleValue();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static double sub(double v1, double v2) {
/*  38 */     BigDecimal b1 = new BigDecimal(Double.toString(v1));
/*  39 */     BigDecimal b2 = new BigDecimal(Double.toString(v2));
/*  40 */     return b1.subtract(b2).doubleValue();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static double mul(double v1, double v2) {
/*  51 */     BigDecimal b1 = new BigDecimal(Double.toString(v1));
/*  52 */     BigDecimal b2 = new BigDecimal(Double.toString(v2));
/*  53 */     return b1.multiply(b2).doubleValue();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static double div(double v1, double v2) {
/*  64 */     return div(v1, v2, 10);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static double div(double v1, double v2, int scale) {
/*  75 */     if (scale < 0) {
/*  76 */       throw new IllegalArgumentException(
/*  77 */           "The   scale   must   be   a   positive   integer   or   zero");
/*     */     }
/*  79 */     BigDecimal b1 = new BigDecimal(Double.toString(v1));
/*  80 */     BigDecimal b2 = new BigDecimal(Double.toString(v2));
/*  81 */     return b1.divide(b2, scale, 4).doubleValue();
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
/*     */   public static double round(double v, int scale) {
/*  94 */     if (scale < 0) {
/*  95 */       throw new IllegalArgumentException(
/*  96 */           "The   scale   must   be   a   positive   integer   or   zero");
/*     */     }
/*  98 */     BigDecimal b = new BigDecimal(Double.toString(v));
/*  99 */     BigDecimal one = new BigDecimal("1");
/* 100 */     return b.divide(one, scale, 4).doubleValue();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\loca\\util\Arith.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
