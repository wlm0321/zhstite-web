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
/*     */ public class Round
/*     */ {
/*     */   public static Double enterLocationRound(Double a, int scale) throws Exception {
/*  21 */     BigDecimal b = new BigDecimal(a.toString());
/*  22 */     BigDecimal one = new BigDecimal("1");
/*  23 */     return Double.valueOf(b.divide(one, scale, 4).doubleValue());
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
/*     */   public static Float enterLocationRound(Float a, int scale) throws Exception {
/*  36 */     BigDecimal b = new BigDecimal(a.toString());
/*  37 */     BigDecimal one = new BigDecimal("1");
/*  38 */     return Float.valueOf(b.divide(one, scale, 4).floatValue());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static BigDecimal enterLocationRound(BigDecimal a, int scale) throws Exception {
/*  49 */     BigDecimal b = new BigDecimal(a.toString());
/*  50 */     BigDecimal one = new BigDecimal("1");
/*  51 */     return b.divide(one, scale, 4);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Double noEnterLocationRound(Double a, int scale) throws Exception {
/*  62 */     BigDecimal b = new BigDecimal(a.doubleValue());
/*  63 */     return Double.valueOf(b.setScale(scale, 1).doubleValue());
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
/*     */   public static Float noEnterLocationRound(Float a, int scale) throws Exception {
/*  76 */     BigDecimal b = new BigDecimal(a.floatValue());
/*  77 */     return Float.valueOf(b.setScale(scale, 5).floatValue());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static BigDecimal noEnterLocationRound(BigDecimal a, int scale) throws Exception {
/*  88 */     return a.setScale(scale, 5);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isFive(Double obj, int scale) throws Exception {
/*  99 */     BigDecimal b = new BigDecimal(obj.doubleValue());
/* 100 */     obj = Double.valueOf(b.scaleByPowerOfTen(scale + 1).doubleValue());
/* 101 */     String s = obj.toString();
/* 102 */     String temp = s.substring(0, s.lastIndexOf("."));
/* 103 */     if (Integer.valueOf(temp.substring(temp.length() - 1)).intValue() == 5) {
/* 104 */       return true;
/*     */     }
/* 106 */     return false;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\loca\\util\Round.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
