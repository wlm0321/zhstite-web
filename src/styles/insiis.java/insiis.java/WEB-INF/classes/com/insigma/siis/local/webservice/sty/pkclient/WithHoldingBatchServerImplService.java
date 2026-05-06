/*    */ package WEB.com.insigma.siis.local.webservice.sty.pkclient;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.sty.pkclient.WithHoldingBatchServer;
/*    */ import java.net.MalformedURLException;
/*    */ import java.net.URL;
/*    */ import java.util.logging.Logger;
/*    */ import javax.xml.namespace.QName;
/*    */ import javax.xml.ws.Service;
/*    */ import javax.xml.ws.WebEndpoint;
/*    */ import javax.xml.ws.WebServiceClient;
/*    */ import javax.xml.ws.WebServiceFeature;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @WebServiceClient(name = "WithHoldingBatchServerImplService", targetNamespace = "http://server.remotting.hundsun.com/", wsdlLocation = "http://59.202.26.4/nontax/services/withHoldingBatchServer?wsdl")
/*    */ public class WithHoldingBatchServerImplService
/*    */   extends Service
/*    */ {
/*    */   private static final URL WITHHOLDINGBATCHSERVERIMPLSERVICE_WSDL_LOCATION;
/* 26 */   private static final Logger logger = Logger.getLogger(com.insigma.siis.local.webservice.sty.pkclient.WithHoldingBatchServerImplService.class.getName());
/*    */   
/*    */   static {
/* 29 */     URL url = null;
/*    */     
/*    */     try {
/* 32 */       URL baseUrl = com.insigma.siis.local.webservice.sty.pkclient.WithHoldingBatchServerImplService.class.getResource(".");
/*    */       
/* 34 */       url = new URL(baseUrl, "http://59.202.26.3/nontax/services/withHoldingBatchServer?wsdl");
/* 35 */     } catch (MalformedURLException e) {
/* 36 */       logger.warning("Failed to create URL for the wsdl Location: 'http://59.202.26.3/nontax/services/withHoldingBatchServer?wsdl', retrying as a local file");
/* 37 */       logger.warning(e.getMessage());
/*    */     } 
/* 39 */     WITHHOLDINGBATCHSERVERIMPLSERVICE_WSDL_LOCATION = url;
/*    */   }
/*    */   
/*    */   public WithHoldingBatchServerImplService(URL wsdlLocation, QName serviceName) {
/* 43 */     super(wsdlLocation, serviceName);
/*    */   }
/*    */   
/*    */   public WithHoldingBatchServerImplService() {
/* 47 */     super(WITHHOLDINGBATCHSERVERIMPLSERVICE_WSDL_LOCATION, new QName("http://server.remotting.hundsun.com/", "WithHoldingBatchServerImplService"));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @WebEndpoint(name = "WithHoldingBatchServerImplPort")
/*    */   public WithHoldingBatchServer getWithHoldingBatchServerImplPort() {
/* 57 */     return getPort(new QName("http://server.remotting.hundsun.com/", "WithHoldingBatchServerImplPort"), WithHoldingBatchServer.class);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @WebEndpoint(name = "WithHoldingBatchServerImplPort")
/*    */   public WithHoldingBatchServer getWithHoldingBatchServerImplPort(WebServiceFeature... features) {
/* 69 */     return getPort(new QName("http://server.remotting.hundsun.com/", "WithHoldingBatchServerImplPort"), WithHoldingBatchServer.class, features);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\sty\pkclient\WithHoldingBatchServerImplService.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
