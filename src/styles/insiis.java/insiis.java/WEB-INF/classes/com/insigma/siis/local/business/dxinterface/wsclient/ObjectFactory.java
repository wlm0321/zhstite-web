/*     */ package WEB.com.insigma.siis.local.business.dxinterface.wsclient;
/*     */ 
/*     */ import com.insigma.siis.local.business.dxinterface.wsclient.SendSms;
/*     */ import com.insigma.siis.local.business.dxinterface.wsclient.SendSmsResponse;
/*     */ import com.insigma.siis.local.business.dxinterface.wsclient.SendSmsXzqh;
/*     */ import com.insigma.siis.local.business.dxinterface.wsclient.SendSmsXzqhResponse;
/*     */ import javax.xml.bind.JAXBElement;
/*     */ import javax.xml.bind.annotation.XmlElementDecl;
/*     */ import javax.xml.bind.annotation.XmlRegistry;
/*     */ import javax.xml.namespace.QName;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @XmlRegistry
/*     */ public class ObjectFactory
/*     */ {
/*  27 */   private static final QName _SendSmsXzqhResponse_QNAME = new QName("http://ws.sms.zjapl.com", "sendSmsXzqhResponse");
/*  28 */   private static final QName _SendSms_QNAME = new QName("http://ws.sms.zjapl.com", "sendSms");
/*  29 */   private static final QName _SendSmsXzqh_QNAME = new QName("http://ws.sms.zjapl.com", "sendSmsXzqh");
/*  30 */   private static final QName _SendSmsResponse_QNAME = new QName("http://ws.sms.zjapl.com", "sendSmsResponse");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SendSmsXzqhResponse createSendSmsXzqhResponse() {
/*  44 */     return new SendSmsXzqhResponse();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SendSms createSendSms() {
/*  52 */     return new SendSms();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SendSmsResponse createSendSmsResponse() {
/*  60 */     return new SendSmsResponse();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SendSmsXzqh createSendSmsXzqh() {
/*  68 */     return new SendSmsXzqh();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://ws.sms.zjapl.com", name = "sendSmsXzqhResponse")
/*     */   public JAXBElement<SendSmsXzqhResponse> createSendSmsXzqhResponse(SendSmsXzqhResponse value) {
/*  77 */     return new JAXBElement<SendSmsXzqhResponse>(_SendSmsXzqhResponse_QNAME, SendSmsXzqhResponse.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://ws.sms.zjapl.com", name = "sendSms")
/*     */   public JAXBElement<SendSms> createSendSms(SendSms value) {
/*  86 */     return new JAXBElement<SendSms>(_SendSms_QNAME, SendSms.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://ws.sms.zjapl.com", name = "sendSmsXzqh")
/*     */   public JAXBElement<SendSmsXzqh> createSendSmsXzqh(SendSmsXzqh value) {
/*  95 */     return new JAXBElement<SendSmsXzqh>(_SendSmsXzqh_QNAME, SendSmsXzqh.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://ws.sms.zjapl.com", name = "sendSmsResponse")
/*     */   public JAXBElement<SendSmsResponse> createSendSmsResponse(SendSmsResponse value) {
/* 104 */     return new JAXBElement<SendSmsResponse>(_SendSmsResponse_QNAME, SendSmsResponse.class, null, value);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\dxinterface\wsclient\ObjectFactory.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
