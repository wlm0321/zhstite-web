/*    */ package WEB.com.insigma.siis.local.webservice.sty.wsclient;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.sty.wsclient.RemottingService;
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
/*    */ @WebServiceClient(name = "RemottingServiceImplService", targetNamespace = "http://server.remotting.hundsun.com/", wsdlLocation = "http://59.202.58.33/nontax/services/remottingService?wsdl")
/*    */ public class RemottingServiceImplService
/*    */   extends Service
/*    */ {
/*    */   private static final URL REMOTTINGSERVICEIMPLSERVICE_WSDL_LOCATION;
/* 26 */   private static final Logger logger = Logger.getLogger(com.insigma.siis.local.webservice.sty.wsclient.RemottingServiceImplService.class.getName());
/*    */   
/*    */   static {
/* 29 */     URL url = null;
/*    */     
/*    */     try {
/* 32 */       URL baseUrl = com.insigma.siis.local.webservice.sty.wsclient.RemottingServiceImplService.class.getResource(".");
/* 33 */       url = new URL(baseUrl, "http://59.202.58.33/nontax/services/remottingService?wsdl");
/* 34 */     } catch (MalformedURLException e) {
/* 35 */       logger.warning("Failed to create URL for the wsdl Location: 'http://59.202.58.33/nontax/services/remottingService?wsdl', retrying as a local file");
/* 36 */       logger.warning(e.getMessage());
/*    */     } 
/* 38 */     REMOTTINGSERVICEIMPLSERVICE_WSDL_LOCATION = url;
/*    */   }
/*    */   
/*    */   public RemottingServiceImplService(URL wsdlLocation, QName serviceName) {
/* 42 */     super(wsdlLocation, serviceName);
/*    */   }
/*    */   
/*    */   public RemottingServiceImplService() {
/* 46 */     super(REMOTTINGSERVICEIMPLSERVICE_WSDL_LOCATION, new QName("http://server.remotting.hundsun.com/", "RemottingServiceImplService"));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @WebEndpoint(name = "RemottingServiceImplPort")
/*    */   public RemottingService getRemottingServiceImplPort() {
/* 56 */     return getPort(new QName("http://server.remotting.hundsun.com/", "RemottingServiceImplPort"), RemottingService.class);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @WebEndpoint(name = "RemottingServiceImplPort")
/*    */   public RemottingService getRemottingServiceImplPort(WebServiceFeature... features) {
/* 68 */     return getPort(new QName("http://server.remotting.hundsun.com/", "RemottingServiceImplPort"), RemottingService.class, features);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\sty\wsclient\RemottingServiceImplService.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
