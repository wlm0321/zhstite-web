/*     */ package WEB.com.insigma.siis.local.webservice.sty.wsclient;
/*     */ import com.insigma.siis.local.webservice.sty.wsclient.F2FPay;
/*     */ import com.insigma.siis.local.webservice.sty.wsclient.F2FPayResponse;
/*     */ import com.insigma.siis.local.webservice.sty.wsclient.GetBasicInfo;
/*     */ import com.insigma.siis.local.webservice.sty.wsclient.GetBasicInfoResponse;
/*     */ import com.insigma.siis.local.webservice.sty.wsclient.GetBillInfo;
/*     */ import com.insigma.siis.local.webservice.sty.wsclient.GetBillInfoResponse;
/*     */ import com.insigma.siis.local.webservice.sty.wsclient.GetSearchPayFULLInfo;
/*     */ import com.insigma.siis.local.webservice.sty.wsclient.GetSearchPayFULLInfoResponse;
/*     */ import com.insigma.siis.local.webservice.sty.wsclient.GetSearchPayInfo;
/*     */ import com.insigma.siis.local.webservice.sty.wsclient.GetSearchPayInfoResponse;
/*     */ import com.insigma.siis.local.webservice.sty.wsclient.SayHello;
/*     */ import com.insigma.siis.local.webservice.sty.wsclient.SayHelloResponse;
/*     */ import com.insigma.siis.local.webservice.sty.wsclient.SetNontaxRefundInfo;
/*     */ import com.insigma.siis.local.webservice.sty.wsclient.SetNontaxRefundInfoResponse;
/*     */ import com.insigma.siis.local.webservice.sty.wsclient.SetReFundInfo;
/*     */ import com.insigma.siis.local.webservice.sty.wsclient.SetReFundInfoResponse;
/*     */ import com.insigma.siis.local.webservice.sty.wsclient.TradeBarCodePay;
/*     */ import com.insigma.siis.local.webservice.sty.wsclient.TradeBarCodePayResponse;
/*     */ import javax.xml.bind.JAXBElement;
/*     */ import javax.xml.bind.annotation.XmlElementDecl;
/*     */ import javax.xml.bind.annotation.XmlRegistry;
/*     */ import javax.xml.namespace.QName;
/*     */ 
/*     */ @XmlRegistry
/*     */ public class ObjectFactory {
/*  27 */   private static final QName _F2FPayResponse_QNAME = new QName("http://server.remotting.hundsun.com/", "F2F_PayResponse");
/*  28 */   private static final QName _SetNontaxRefundInfoResponse_QNAME = new QName("http://server.remotting.hundsun.com/", "SetNontax_Refund_InfoResponse");
/*  29 */   private static final QName _TradeBarCodePay_QNAME = new QName("http://server.remotting.hundsun.com/", "Trade_BarCode_Pay");
/*  30 */   private static final QName _GetBillInfoResponse_QNAME = new QName("http://server.remotting.hundsun.com/", "Get_Bill_InfoResponse");
/*  31 */   private static final QName _SetNontaxRefundInfo_QNAME = new QName("http://server.remotting.hundsun.com/", "SetNontax_Refund_Info");
/*  32 */   private static final QName _SetReFundInfo_QNAME = new QName("http://server.remotting.hundsun.com/", "SetReFund_Info");
/*  33 */   private static final QName _TradeBarCodePayResponse_QNAME = new QName("http://server.remotting.hundsun.com/", "Trade_BarCode_PayResponse");
/*  34 */   private static final QName _GetBasicInfo_QNAME = new QName("http://server.remotting.hundsun.com/", "Get_Basic_Info");
/*  35 */   private static final QName _GetSearchPayInfoResponse_QNAME = new QName("http://server.remotting.hundsun.com/", "GetSearchPay_InfoResponse");
/*  36 */   private static final QName _SayHelloResponse_QNAME = new QName("http://server.remotting.hundsun.com/", "sayHelloResponse");
/*  37 */   private static final QName _GetSearchPayFULLInfo_QNAME = new QName("http://server.remotting.hundsun.com/", "GetSearchPayFULL_Info");
/*  38 */   private static final QName _GetBillInfo_QNAME = new QName("http://server.remotting.hundsun.com/", "Get_Bill_Info");
/*  39 */   private static final QName _SetReFundInfoResponse_QNAME = new QName("http://server.remotting.hundsun.com/", "SetReFund_InfoResponse");
/*  40 */   private static final QName _SayHello_QNAME = new QName("http://server.remotting.hundsun.com/", "sayHello");
/*  41 */   private static final QName _F2FPay_QNAME = new QName("http://server.remotting.hundsun.com/", "F2F_Pay");
/*  42 */   private static final QName _GetSearchPayFULLInfoResponse_QNAME = new QName("http://server.remotting.hundsun.com/", "GetSearchPayFULL_InfoResponse");
/*  43 */   private static final QName _GetSearchPayInfo_QNAME = new QName("http://server.remotting.hundsun.com/", "GetSearchPay_Info");
/*  44 */   private static final QName _GetBasicInfoResponse_QNAME = new QName("http://server.remotting.hundsun.com/", "Get_Basic_InfoResponse");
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
/*     */   public TradeBarCodePay createTradeBarCodePay() {
/*  58 */     return new TradeBarCodePay();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GetSearchPayInfoResponse createGetSearchPayInfoResponse() {
/*  66 */     return new GetSearchPayInfoResponse();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SetNontaxRefundInfoResponse createSetNontaxRefundInfoResponse() {
/*  74 */     return new SetNontaxRefundInfoResponse();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public F2FPayResponse createF2FPayResponse() {
/*  82 */     return new F2FPayResponse();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SayHelloResponse createSayHelloResponse() {
/*  90 */     return new SayHelloResponse();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GetBasicInfo createGetBasicInfo() {
/*  98 */     return new GetBasicInfo();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GetSearchPayInfo createGetSearchPayInfo() {
/* 106 */     return new GetSearchPayInfo();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SetReFundInfo createSetReFundInfo() {
/* 114 */     return new SetReFundInfo();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SayHello createSayHello() {
/* 122 */     return new SayHello();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public F2FPay createF2FPay() {
/* 130 */     return new F2FPay();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SetNontaxRefundInfo createSetNontaxRefundInfo() {
/* 138 */     return new SetNontaxRefundInfo();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GetBillInfoResponse createGetBillInfoResponse() {
/* 146 */     return new GetBillInfoResponse();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TradeBarCodePayResponse createTradeBarCodePayResponse() {
/* 154 */     return new TradeBarCodePayResponse();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GetBasicInfoResponse createGetBasicInfoResponse() {
/* 162 */     return new GetBasicInfoResponse();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SetReFundInfoResponse createSetReFundInfoResponse() {
/* 170 */     return new SetReFundInfoResponse();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GetSearchPayFULLInfoResponse createGetSearchPayFULLInfoResponse() {
/* 178 */     return new GetSearchPayFULLInfoResponse();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GetBillInfo createGetBillInfo() {
/* 186 */     return new GetBillInfo();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GetSearchPayFULLInfo createGetSearchPayFULLInfo() {
/* 194 */     return new GetSearchPayFULLInfo();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "F2F_PayResponse")
/*     */   public JAXBElement<F2FPayResponse> createF2FPayResponse(F2FPayResponse value) {
/* 203 */     return new JAXBElement<F2FPayResponse>(_F2FPayResponse_QNAME, F2FPayResponse.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "SetNontax_Refund_InfoResponse")
/*     */   public JAXBElement<SetNontaxRefundInfoResponse> createSetNontaxRefundInfoResponse(SetNontaxRefundInfoResponse value) {
/* 212 */     return new JAXBElement<SetNontaxRefundInfoResponse>(_SetNontaxRefundInfoResponse_QNAME, SetNontaxRefundInfoResponse.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "Trade_BarCode_Pay")
/*     */   public JAXBElement<TradeBarCodePay> createTradeBarCodePay(TradeBarCodePay value) {
/* 221 */     return new JAXBElement<TradeBarCodePay>(_TradeBarCodePay_QNAME, TradeBarCodePay.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "Get_Bill_InfoResponse")
/*     */   public JAXBElement<GetBillInfoResponse> createGetBillInfoResponse(GetBillInfoResponse value) {
/* 230 */     return new JAXBElement<GetBillInfoResponse>(_GetBillInfoResponse_QNAME, GetBillInfoResponse.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "SetNontax_Refund_Info")
/*     */   public JAXBElement<SetNontaxRefundInfo> createSetNontaxRefundInfo(SetNontaxRefundInfo value) {
/* 239 */     return new JAXBElement<SetNontaxRefundInfo>(_SetNontaxRefundInfo_QNAME, SetNontaxRefundInfo.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "SetReFund_Info")
/*     */   public JAXBElement<SetReFundInfo> createSetReFundInfo(SetReFundInfo value) {
/* 248 */     return new JAXBElement<SetReFundInfo>(_SetReFundInfo_QNAME, SetReFundInfo.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "Trade_BarCode_PayResponse")
/*     */   public JAXBElement<TradeBarCodePayResponse> createTradeBarCodePayResponse(TradeBarCodePayResponse value) {
/* 257 */     return new JAXBElement<TradeBarCodePayResponse>(_TradeBarCodePayResponse_QNAME, TradeBarCodePayResponse.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "Get_Basic_Info")
/*     */   public JAXBElement<GetBasicInfo> createGetBasicInfo(GetBasicInfo value) {
/* 266 */     return new JAXBElement<GetBasicInfo>(_GetBasicInfo_QNAME, GetBasicInfo.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "GetSearchPay_InfoResponse")
/*     */   public JAXBElement<GetSearchPayInfoResponse> createGetSearchPayInfoResponse(GetSearchPayInfoResponse value) {
/* 275 */     return new JAXBElement<GetSearchPayInfoResponse>(_GetSearchPayInfoResponse_QNAME, GetSearchPayInfoResponse.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "sayHelloResponse")
/*     */   public JAXBElement<SayHelloResponse> createSayHelloResponse(SayHelloResponse value) {
/* 284 */     return new JAXBElement<SayHelloResponse>(_SayHelloResponse_QNAME, SayHelloResponse.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "GetSearchPayFULL_Info")
/*     */   public JAXBElement<GetSearchPayFULLInfo> createGetSearchPayFULLInfo(GetSearchPayFULLInfo value) {
/* 293 */     return new JAXBElement<GetSearchPayFULLInfo>(_GetSearchPayFULLInfo_QNAME, GetSearchPayFULLInfo.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "Get_Bill_Info")
/*     */   public JAXBElement<GetBillInfo> createGetBillInfo(GetBillInfo value) {
/* 302 */     return new JAXBElement<GetBillInfo>(_GetBillInfo_QNAME, GetBillInfo.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "SetReFund_InfoResponse")
/*     */   public JAXBElement<SetReFundInfoResponse> createSetReFundInfoResponse(SetReFundInfoResponse value) {
/* 311 */     return new JAXBElement<SetReFundInfoResponse>(_SetReFundInfoResponse_QNAME, SetReFundInfoResponse.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "sayHello")
/*     */   public JAXBElement<SayHello> createSayHello(SayHello value) {
/* 320 */     return new JAXBElement<SayHello>(_SayHello_QNAME, SayHello.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "F2F_Pay")
/*     */   public JAXBElement<F2FPay> createF2FPay(F2FPay value) {
/* 329 */     return new JAXBElement<F2FPay>(_F2FPay_QNAME, F2FPay.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "GetSearchPayFULL_InfoResponse")
/*     */   public JAXBElement<GetSearchPayFULLInfoResponse> createGetSearchPayFULLInfoResponse(GetSearchPayFULLInfoResponse value) {
/* 338 */     return new JAXBElement<GetSearchPayFULLInfoResponse>(_GetSearchPayFULLInfoResponse_QNAME, GetSearchPayFULLInfoResponse.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "GetSearchPay_Info")
/*     */   public JAXBElement<GetSearchPayInfo> createGetSearchPayInfo(GetSearchPayInfo value) {
/* 347 */     return new JAXBElement<GetSearchPayInfo>(_GetSearchPayInfo_QNAME, GetSearchPayInfo.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "Get_Basic_InfoResponse")
/*     */   public JAXBElement<GetBasicInfoResponse> createGetBasicInfoResponse(GetBasicInfoResponse value) {
/* 356 */     return new JAXBElement<GetBasicInfoResponse>(_GetBasicInfoResponse_QNAME, GetBasicInfoResponse.class, null, value);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\sty\wsclient\ObjectFactory.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
