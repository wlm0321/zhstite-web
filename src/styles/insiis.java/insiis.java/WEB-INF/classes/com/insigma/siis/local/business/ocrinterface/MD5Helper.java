/*    */ package WEB.com.insigma.siis.local.business.ocrinterface;
/*    */ 
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import java.security.MessageDigest;
/*    */ import java.security.NoSuchAlgorithmException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MD5Helper
/*    */ {
/*    */   public static String getMD5(InputStream is) throws NoSuchAlgorithmException, IOException {
/* 19 */     StringBuffer md5 = new StringBuffer();
/* 20 */     MessageDigest md = MessageDigest.getInstance("MD5");
/* 21 */     byte[] dataBytes = new byte[1024];
/*    */     
/* 23 */     int nread = 0;
/* 24 */     while ((nread = is.read(dataBytes)) != -1) {
/* 25 */       md.update(dataBytes, 0, nread);
/*    */     }
/* 27 */     byte[] mdbytes = md.digest();
/*    */ 
/*    */     
/* 30 */     for (int i = 0; i < mdbytes.length; i++) {
/* 31 */       md5.append(Integer.toString((mdbytes[i] & 0xFF) + 256, 16).substring(1));
/*    */     }
/* 33 */     return md5.toString();
/*    */   }
/*    */   
/*    */   public static String getMD5(String source) {
/*    */     try {
/* 38 */       MessageDigest md = MessageDigest.getInstance("MD5");
/* 39 */       byte[] bytes = md.digest(source.getBytes("UTF-8"));
/* 40 */       return toHex(bytes);
/* 41 */     } catch (Exception e) {
/* 42 */       throw new RuntimeException(e);
/*    */     } 
/*    */   }
/*    */   
/*    */   private static String toHex(byte[] bytes) {
/* 47 */     char[] HEX_DIGITS = "0123456789ABCDEF".toCharArray();
/* 48 */     StringBuilder ret = new StringBuilder(bytes.length * 2);
/* 49 */     for (int i = 0; i < bytes.length; i++) {
/* 50 */       ret.append(HEX_DIGITS[bytes[i] >> 4 & 0xF]);
/* 51 */       ret.append(HEX_DIGITS[bytes[i] & 0xF]);
/*    */     } 
/* 53 */     return ret.toString();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ocrinterface\MD5Helper.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
