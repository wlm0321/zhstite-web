/*     */ package WEB.com.insigma.siis.local.business.task.tasktable;
/*     */ 
/*     */ import java.math.BigDecimal;
/*     */ import java.math.RoundingMode;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class moneyToChineseDemo
/*     */ {
/*     */   public static void main(String[] args) {
/*  12 */     BigDecimal monney = new BigDecimal(2831.35D);
/*  13 */     System.out.println(moneyToChinese(monney));
/*     */   }
/*     */ 
/*     */   
/*  17 */   private static final char[] CN_UPPER_NUMBER = "闆跺９璐板弫鑲嗕紞闄嗘煉鎹岀帠".toCharArray();
/*     */   
/*  19 */   private static final char[] CN_UPPER_UNIT = "浠熶桨鎷?.toCharArray();
/*     */   
/*  21 */   private static final char[] CN_GROUP = "鍦嗕竾浜?.toCharArray();
/*     */ 
/*     */   
/*     */   public static String moneyToChinese(BigDecimal i_money) {
/*  25 */     if (i_money.equals(BigDecimal.ZERO))
/*     */     {
/*  27 */       return "闆跺渾鏁?;
/*     */     }
/*     */ 
/*     */     
/*  31 */     if (i_money.doubleValue() >= 1.0E8D || i_money.doubleValue() < 0.01D)
/*     */     {
/*  33 */       return "";
/*     */     }
/*     */ 
/*     */     
/*  37 */     i_money = i_money.setScale(2, RoundingMode.HALF_UP);
/*     */     
/*  39 */     String numStr = i_money.toString();
/*     */     
/*  41 */     int pointPos = numStr.indexOf('.');
/*     */     
/*  43 */     String s_int = null;
/*     */     
/*  45 */     String s_point = null;
/*     */     
/*  47 */     if (pointPos >= 0) {
/*     */       
/*  49 */       s_int = numStr.substring(0, pointPos);
/*     */       
/*  51 */       s_point = numStr.substring(pointPos + 1);
/*     */     }
/*     */     else {
/*     */       
/*  55 */       s_int = numStr;
/*     */     } 
/*     */ 
/*     */     
/*  59 */     StringBuilder sb = new StringBuilder();
/*     */     
/*  61 */     if (!"0".equals(s_int)) {
/*     */       
/*  63 */       int groupCount = (int)Math.ceil(s_int.length() / 4.0D);
/*     */       
/*  65 */       for (int group = 0; group < groupCount; group++) {
/*     */         
/*  67 */         boolean zeroFlag = true;
/*     */         
/*  69 */         boolean noZeroFlag = false;
/*     */         
/*  71 */         int start = ((s_int.length() % 4 == 0) ? 0 : (s_int.length() % 4 - 4)) + 4 * group;
/*     */         
/*  73 */         for (int i = 0; i < 4; i++) {
/*     */           
/*  75 */           if (i + start >= 0) {
/*     */             
/*  77 */             int value = s_int.charAt(i + start) - 48;
/*     */             
/*  79 */             if (value > 0) {
/*     */               
/*  81 */               sb.append(CN_UPPER_NUMBER[value]);
/*     */               
/*  83 */               if (i < 3)
/*     */               {
/*  85 */                 sb.append(CN_UPPER_UNIT[i]);
/*     */               }
/*     */ 
/*     */               
/*  89 */               zeroFlag = true;
/*     */               
/*  91 */               noZeroFlag = true;
/*     */             }
/*  93 */             else if (zeroFlag) {
/*     */               
/*  95 */               sb.append('闆?);
/*     */               
/*  97 */               zeroFlag = false;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 105 */         if (sb.charAt(sb.length() - 1) == '闆?)
/*     */         {
/* 107 */           sb.deleteCharAt(sb.length() - 1);
/*     */         }
/*     */ 
/*     */         
/* 111 */         if (noZeroFlag || groupCount - group == 1)
/*     */         {
/* 113 */           sb.append(CN_GROUP[groupCount - group - 1]);
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 121 */     if (s_point == null || "00".equals(s_point)) {
/*     */       
/* 123 */       sb.append('鏁?);
/*     */     }
/*     */     else {
/*     */       
/* 127 */       int j = s_point.charAt(0) - 48;
/*     */       
/* 129 */       int f = s_point.charAt(1) - 48;
/*     */       
/* 131 */       if (j > 0) {
/*     */         
/* 133 */         sb.append(CN_UPPER_NUMBER[j]).append('瑙?);
/*     */         
/* 135 */         if (f != 0)
/*     */         {
/* 137 */           sb.append(CN_UPPER_NUMBER[f]).append('鍒?);
/*     */         
/*     */         }
/*     */       }
/* 141 */       else if ("0".equals(s_int)) {
/*     */         
/* 143 */         sb.append(CN_UPPER_NUMBER[f]).append('鍒?);
/*     */       }
/*     */       else {
/*     */         
/* 147 */         sb.append('闆?).append(CN_UPPER_NUMBER[f]).append('鍒?);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 153 */     return sb.toString();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\task\tasktable\moneyToChineseDemo.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
