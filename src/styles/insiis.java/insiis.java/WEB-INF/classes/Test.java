/*    */ package WEB-INF.classes;
/*    */ 
/*    */ import java.math.BigDecimal;
/*    */ import java.text.DecimalFormat;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Test
/*    */ {
/*    */   public static void main(String[] args) {
/*    */     try {
/* 27 */       Double double1 = Double.valueOf(1.445507448E7D);
/* 28 */       DecimalFormat decimalFormat = new DecimalFormat("###0.00");
/* 29 */       System.out.println(decimalFormat.format(double1));
/* 30 */       System.out.println(double1);
/*    */       
/* 32 */       BigDecimal bigDecimal = new BigDecimal(1.445507448E7D);
/* 33 */       String result = bigDecimal.toString();
/* 34 */       System.out.println(result);
/*    */     
/*    */     }
/* 37 */     catch (Exception e) {
/*    */ 
/*    */       
/* 40 */       e.getStackTrace();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\Test.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
