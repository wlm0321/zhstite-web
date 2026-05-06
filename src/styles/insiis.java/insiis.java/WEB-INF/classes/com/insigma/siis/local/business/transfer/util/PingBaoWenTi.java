/*    */ package WEB.com.insigma.siis.local.business.transfer.util;
/*    */ 
/*    */ import java.lang.reflect.Field;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PingBaoWenTi<E>
/*    */ {
/*    */   public String ping(E e, String fengefu) {
/* 15 */     String str = "";
/* 16 */     Class<?> c = e.getClass();
/* 17 */     Field[] fs = c.getDeclaredFields();
/* 18 */     for (int i = 0; i < fs.length; i++) {
/* 19 */       Field field = fs[i];
/* 20 */       field.setAccessible(true);
/*    */       try {
/* 22 */         if (i == 0)
/* 23 */         { if (field.get(e) == null || field.get(e).equals("null"))
/* 24 */           { str = (new StringBuilder(String.valueOf(str))).toString(); }
/* 25 */           else { str = String.valueOf(str) + field.get(e); }  }
/* 26 */         else if (field.get(e) == null || field.get(e).equals("null"))
/* 27 */         { str = String.valueOf(str) + fengefu; }
/* 28 */         else { str = String.valueOf(str) + fengefu + field.get(e); } 
/* 29 */       } catch (IllegalArgumentException e1) {
/*    */         
/* 31 */         e1.printStackTrace();
/* 32 */       } catch (IllegalAccessException e1) {
/*    */         
/* 34 */         e1.printStackTrace();
/*    */       } 
/*    */     } 
/* 37 */     return str;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String ping(E e, String fengefu, String[] li) {
/* 49 */     String str = "";
/* 50 */     Class<?> c = e.getClass();
/* 51 */     Field[] fs = c.getDeclaredFields();
/* 52 */     for (int j = 0; j < fs.length; j++) {
/* 53 */       for (int i = 0; i < fs.length; i++) {
/* 54 */         if (li[j].equals(fs[i])) {
/* 55 */           Field field = fs[i];
/* 56 */           field.setAccessible(true);
/*    */           try {
/* 58 */             if (j == 0)
/* 59 */             { if (field.get(e) == null || field.get(e).equals("null"))
/* 60 */               { str = (new StringBuilder(String.valueOf(str))).toString(); }
/* 61 */               else { str = String.valueOf(str) + field.get(e); }
/*    */                }
/* 63 */             else if (field.get(e) == null || field.get(e).equals("null"))
/* 64 */             { str = String.valueOf(str) + fengefu; }
/* 65 */             else { str = String.valueOf(str) + fengefu + field.get(e); } 
/* 66 */           } catch (IllegalArgumentException e1) {
/*    */             
/* 68 */             e1.printStackTrace();
/* 69 */           } catch (IllegalAccessException e1) {
/*    */             
/* 71 */             e1.printStackTrace();
/*    */           } 
/*    */         } 
/*    */       } 
/* 75 */     }  return str;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfe\\util\PingBaoWenTi.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
