/*    */ package WEB.com.insigma.siis.local.business.dxinterface.wsclient;
/*    */ 
/*    */ import com.insigma.siis.local.business.dxinterface.wsclient.SMSWebService;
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
/*    */ @WebServiceClient(name = "SMSService", targetNamespace = "http://ws.sms.zjapl.com", wsdlLocation = "http://10.87.0.19:8080/APL-SMSService/SMSService?wsdl")
/*    */ public class SMSService
/*    */   extends Service
/*    */ {
/*    */   private static final URL SMSSERVICE_WSDL_LOCATION;
/* 26 */   private static final Logger logger = Logger.getLogger(com.insigma.siis.local.business.dxinterface.wsclient.SMSService.class.getName());
/*    */   
/*    */   static {
/* 29 */     URL url = null;
/*    */     
/*    */     try {
/* 32 */       URL baseUrl = com.insigma.siis.local.business.dxinterface.wsclient.SMSService.class.getResource(".");
/* 33 */       url = new URL(baseUrl, "http://10.87.0.19:8080/APL-SMSService/SMSService?wsdl");
/* 34 */     } catch (MalformedURLException e) {
/* 35 */       logger.warning("Failed to create URL for the wsdl Location: 'http://10.87.0.19:8080/APL-SMSService/SMSService?wsdl', retrying as a local file");
/* 36 */       logger.warning(e.getMessage());
/*    */     } 
/* 38 */     SMSSERVICE_WSDL_LOCATION = url;
/*    */   }
/*    */   
/*    */   public SMSService(URL wsdlLocation, QName serviceName) {
/* 42 */     super(wsdlLocation, serviceName);
/*    */   }
/*    */   
/*    */   public SMSService() {
/* 46 */     super(SMSSERVICE_WSDL_LOCATION, new QName("http://ws.sms.zjapl.com", "SMSService"));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @WebEndpoint(name = "SMSWebServicePort")
/*    */   public SMSWebService getSMSWebServicePort() {
/* 56 */     return getPort(new QName("http://ws.sms.zjapl.com", "SMSWebServicePort"), SMSWebService.class);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @WebEndpoint(name = "SMSWebServicePort")
/*    */   public SMSWebService getSMSWebServicePort(WebServiceFeature... features) {
/* 68 */     return getPort(new QName("http://ws.sms.zjapl.com", "SMSWebServicePort"), SMSWebService.class, features);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\dxinterface\wsclient\SMSService.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
