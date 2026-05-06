/*    */ package WEB.com.epsoft.jxwsmis.webservice.server;
/*    */ 
/*    */ import java.net.InetAddress;
/*    */ import java.net.NetworkInterface;
/*    */ import java.net.SocketException;
/*    */ import java.util.Enumeration;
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
/*    */   public static void main(String[] args) throws Exception {}
/*    */   
/*    */   public static String getServerIp() {
/* 57 */     String SERVER_IP = null;
/*    */     try {
/* 59 */       Enumeration<NetworkInterface> netInterfaces = NetworkInterface.getNetworkInterfaces();
/* 60 */       InetAddress ip = null;
/* 61 */       while (netInterfaces.hasMoreElements()) {
/* 62 */         NetworkInterface ni = netInterfaces.nextElement();
/* 63 */         ip = ni.getInetAddresses().nextElement();
/* 64 */         SERVER_IP = ip.getHostAddress();
/* 65 */         if (!ip.isSiteLocalAddress() && !ip.isLoopbackAddress() && 
/* 66 */           ip.getHostAddress().indexOf(":") == -1) {
/* 67 */           SERVER_IP = ip.getHostAddress();
/*    */           break;
/*    */         } 
/* 70 */         ip = null;
/*    */       }
/*    */     
/* 73 */     } catch (SocketException e) {
/*    */       
/* 75 */       e.printStackTrace();
/*    */     } 
/*    */     
/* 78 */     return SERVER_IP;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\epsoft\jxwsmis\webservice\server\Test.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
