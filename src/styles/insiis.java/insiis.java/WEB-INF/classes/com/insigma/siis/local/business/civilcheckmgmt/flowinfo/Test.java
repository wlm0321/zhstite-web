/*    */ package WEB.com.insigma.siis.local.business.civilcheckmgmt.flowinfo;
/*    */ 
/*    */ import java.io.FileInputStream;
/*    */ import java.io.FileOutputStream;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import java.io.OutputStream;
/*    */ import sun.misc.BASE64Decoder;
/*    */ import sun.misc.BASE64Encoder;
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
/* 29 */     String strImg = GetImageStr();
/* 30 */     System.out.println(strImg);
/* 31 */     GenerateImage(strImg);
/*    */   }
/*    */ 
/*    */   
/*    */   public static String GetImageStr() {
/* 36 */     String imgFile = "D:/iman/2017/06/19/1264/1706190613222183.jpg";
/* 37 */     InputStream in = null;
/* 38 */     byte[] data = (byte[])null;
/*    */ 
/*    */     
/*    */     try {
/* 42 */       in = new FileInputStream(imgFile);
/* 43 */       data = new byte[in.available()];
/* 44 */       in.read(data);
/* 45 */       in.close();
/*    */     }
/* 47 */     catch (IOException e) {
/*    */       
/* 49 */       e.printStackTrace();
/*    */     } 
/*    */     
/* 52 */     BASE64Encoder encoder = new BASE64Encoder();
/* 53 */     return encoder.encode(data);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static boolean GenerateImage(String imgStr) {
/* 59 */     if (imgStr == null) {
/* 60 */       return false;
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 68 */     BASE64Decoder decoder = new BASE64Decoder();
/*    */ 
/*    */     
/*    */     try {
/* 72 */       byte[] b = decoder.decodeBuffer(imgStr);
/* 73 */       for (int i = 0; i < b.length; i++) {
/*    */         
/* 75 */         if (b[i] < 0)
/*    */         {
/* 77 */           b[i] = (byte)(b[i] + 256);
/*    */         }
/*    */       } 
/*    */       
/* 81 */       String imgFilePath = "D:/test3.jpg";
/* 82 */       OutputStream out = new FileOutputStream(imgFilePath);
/* 83 */       out.write(b);
/* 84 */       out.flush();
/* 85 */       out.close();
/* 86 */       return true;
/*    */     }
/* 88 */     catch (Exception e) {
/*    */       
/* 90 */       return false;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilcheckmgmt\flowinfo\Test.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
