/*    */ package WEB.com.insigma.siis.local.webservice.dto.getapppayinfo;
/*    */ 
/*    */ import javax.xml.rpc.ParameterMode;
/*    */ import org.apache.axis.client.Call;
/*    */ import org.apache.axis.client.Service;
/*    */ import org.apache.axis.encoding.XMLType;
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
/*    */ public class Testapply
/*    */ {
/*    */   private static final String SMS_NAMESPACE_PREFIX = "JXService";
/*    */   private static final String WEBSERVICE_INSECURE_URL = "http://127.0.0.1:8090/insiis/services/JXService?wsdl";
/*    */   
/*    */   public static void main(String[] args) throws Exception {
/* 32 */     String sendinfo = "";
/* 33 */     sendinfo = String.valueOf(sendinfo) + "<?xml version=\"1.0\" encoding=\"utf-8\"?>";
/* 34 */     sendinfo = String.valueOf(sendinfo) + "<ROOT>";
/* 35 */     sendinfo = String.valueOf(sendinfo) + "  <IS_SUCCESS CODE=\"00\">鎴愬姛</IS_SUCCESS>";
/* 36 */     sendinfo = String.valueOf(sendinfo) + "  <ERRMSG>閿欒璇存槑</ERRMSG>";
/* 37 */     sendinfo = String.valueOf(sendinfo) + "  <REQUEST>";
/* 38 */     sendinfo = String.valueOf(sendinfo) + "    <PARAM NAME=\"PAYERSFZ\">330702198903021241</PARAM>";
/* 39 */     sendinfo = String.valueOf(sendinfo) + "    <PARAM NAME=\"PAYERMOBILE\">13263437648</PARAM>";
/* 40 */     sendinfo = String.valueOf(sendinfo) + "    <PARAM NAME=\"PAYEREMAIL\">14567536@qq.com</PARAM>";
/* 41 */     sendinfo = String.valueOf(sendinfo) + "    <PARAM NAME=\"PAYERDEFINE1\">鍝堝搱</PARAM>";
/* 42 */     sendinfo = String.valueOf(sendinfo) + "    <PARAM NAME=\"PAYERDEFINE2\">鍛靛懙</PARAM>";
/* 43 */     sendinfo = String.valueOf(sendinfo) + "    <PARAM NAME=\"ENTERCODE\">330799002</PARAM>";
/* 44 */     sendinfo = String.valueOf(sendinfo) + "    <PARAM NAME=\"REGICODE\">330799</PARAM>";
/* 45 */     sendinfo = String.valueOf(sendinfo) + "  </REQUEST>";
/* 46 */     sendinfo = String.valueOf(sendinfo) + "</ROOT>";
/*    */ 
/*    */     
/*    */     try {
/* 50 */       String endpoint = "http://127.0.0.1:8090/insiis/services/JXService?wsdl";
/*    */ 
/*    */       
/* 53 */       Service service = new Service();
/* 54 */       Call call = (Call)service.createCall();
/* 55 */       call.setTargetEndpointAddress(endpoint);
/* 56 */       call.setOperationName("JXService");
/* 57 */       call.addParameter("JXService", XMLType.XSD_DATE, 
/* 58 */           ParameterMode.IN);
/* 59 */       call.setReturnType(XMLType.XSD_STRING);
/* 60 */       String temp = "娴嬭瘯浜哄憳";
/* 61 */       String result = (String)call.invoke(new Object[] { temp });
/*    */       
/* 63 */       System.out.println("result is " + result);
/*    */     }
/* 65 */     catch (Exception e) {
/* 66 */       System.err.println(e.toString());
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\getapppayinfo\Testapply.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
