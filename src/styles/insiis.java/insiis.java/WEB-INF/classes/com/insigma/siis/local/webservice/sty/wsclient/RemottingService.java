package WEB.com.insigma.siis.local.webservice.sty.wsclient;

import com.insigma.siis.local.webservice.sty.wsclient.ObjectFactory;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.ws.RequestWrapper;
import javax.xml.ws.ResponseWrapper;

@WebService(name = "RemottingService", targetNamespace = "http://server.remotting.hundsun.com/")
@XmlSeeAlso({ObjectFactory.class})
public interface RemottingService {
  @WebMethod(operationName = "Trade_BarCode_Pay")
  @WebResult(targetNamespace = "")
  @RequestWrapper(localName = "Trade_BarCode_Pay", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.wsclient.TradeBarCodePay")
  @ResponseWrapper(localName = "Trade_BarCode_PayResponse", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.wsclient.TradeBarCodePayResponse")
  String tradeBarCodePay(@WebParam(name = "paymentRemottingService", targetNamespace = "http://server.remotting.hundsun.com/") String paramString);
  
  @WebMethod(operationName = "Get_Basic_Info")
  @WebResult(targetNamespace = "")
  @RequestWrapper(localName = "Get_Basic_Info", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.wsclient.GetBasicInfo")
  @ResponseWrapper(localName = "Get_Basic_InfoResponse", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.wsclient.GetBasicInfoResponse")
  String getBasicInfo(@WebParam(name = "RemottingService", targetNamespace = "http://server.remotting.hundsun.com/") String paramString);
  
  @WebMethod(operationName = "SetReFund_Info")
  @WebResult(targetNamespace = "")
  @RequestWrapper(localName = "SetReFund_Info", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.wsclient.SetReFundInfo")
  @ResponseWrapper(localName = "SetReFund_InfoResponse", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.wsclient.SetReFundInfoResponse")
  String setReFundInfo(@WebParam(name = "RemottingService", targetNamespace = "http://server.remotting.hundsun.com/") String paramString);
  
  @WebMethod
  @WebResult(targetNamespace = "")
  @RequestWrapper(localName = "sayHello", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.wsclient.SayHello")
  @ResponseWrapper(localName = "sayHelloResponse", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.wsclient.SayHelloResponse")
  String sayHello(@WebParam(name = "RemottingService", targetNamespace = "http://server.remotting.hundsun.com/") String paramString);
  
  @WebMethod(operationName = "Get_Bill_Info")
  @WebResult(targetNamespace = "")
  @RequestWrapper(localName = "Get_Bill_Info", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.wsclient.GetBillInfo")
  @ResponseWrapper(localName = "Get_Bill_InfoResponse", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.wsclient.GetBillInfoResponse")
  String getBillInfo(@WebParam(name = "RemottingService", targetNamespace = "http://server.remotting.hundsun.com/") String paramString);
  
  @WebMethod(operationName = "F2F_Pay")
  @WebResult(targetNamespace = "")
  @RequestWrapper(localName = "F2F_Pay", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.wsclient.F2FPay")
  @ResponseWrapper(localName = "F2F_PayResponse", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.wsclient.F2FPayResponse")
  String f2FPay(@WebParam(name = "RemottingService", targetNamespace = "http://server.remotting.hundsun.com/") String paramString);
  
  @WebMethod(operationName = "GetSearchPay_Info")
  @WebResult(targetNamespace = "")
  @RequestWrapper(localName = "GetSearchPay_Info", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.wsclient.GetSearchPayInfo")
  @ResponseWrapper(localName = "GetSearchPay_InfoResponse", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.wsclient.GetSearchPayInfoResponse")
  String getSearchPayInfo(@WebParam(name = "RemottingService", targetNamespace = "http://server.remotting.hundsun.com/") String paramString);
  
  @WebMethod(operationName = "GetSearchPayFULL_Info")
  @WebResult(targetNamespace = "")
  @RequestWrapper(localName = "GetSearchPayFULL_Info", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.wsclient.GetSearchPayFULLInfo")
  @ResponseWrapper(localName = "GetSearchPayFULL_InfoResponse", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.wsclient.GetSearchPayFULLInfoResponse")
  String getSearchPayFULLInfo(@WebParam(name = "RemottingService", targetNamespace = "http://server.remotting.hundsun.com/") String paramString);
  
  @WebMethod(operationName = "SetNontax_Refund_Info")
  @WebResult(targetNamespace = "")
  @RequestWrapper(localName = "SetNontax_Refund_Info", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.wsclient.SetNontaxRefundInfo")
  @ResponseWrapper(localName = "SetNontax_Refund_InfoResponse", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.wsclient.SetNontaxRefundInfoResponse")
  String setNontaxRefundInfo(@WebParam(name = "RemottingService", targetNamespace = "http://server.remotting.hundsun.com/") String paramString);
}


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\sty\wsclient\RemottingService.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
