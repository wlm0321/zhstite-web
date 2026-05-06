/*    */ package WEB.com.insigma.siis.local.util;
/*    */ 
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class IpUtil
/*    */ {
/*    */   public static String getClientIp(HttpServletRequest request) {
/* 10 */     String ip = request.getHeader("x-forwarded-for");
/* 11 */     if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
/* 12 */       ip = request.getHeader("Proxy-Client-IP");
/*    */     }
/*    */     
/* 15 */     if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
/* 16 */       ip = request.getHeader("WL-Proxy-Client-IP");
/*    */     }
/*    */     
/* 19 */     if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
/* 20 */       ip = request.getHeader("HTTP_CLIENT_IP");
/*    */     }
/*    */     
/* 23 */     if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
/* 24 */       ip = request.getHeader("HTTP_X_FORWARDED_FOR");
/*    */     }
/*    */     
/* 27 */     if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
/* 28 */       ip = request.getRemoteAddr();
/*    */     }
/*    */     
/* 31 */     return ip;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\loca\\util\IpUtil.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
