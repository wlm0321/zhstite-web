package WEB.com.insigma.siis.local.business.dxinterface.wsclient;

import com.insigma.siis.local.business.dxinterface.wsclient.ObjectFactory;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.ws.RequestWrapper;
import javax.xml.ws.ResponseWrapper;

@WebService(name = "SMSWebService", targetNamespace = "http://ws.sms.zjapl.com")
@XmlSeeAlso({ObjectFactory.class})
public interface SMSWebService {
  @WebMethod
  @WebResult(targetNamespace = "")
  @RequestWrapper(localName = "sendSmsXzqh", targetNamespace = "http://ws.sms.zjapl.com", className = "com.insigma.siis.local.webservice.sty.wsclient.SendSmsXzqh")
  @ResponseWrapper(localName = "sendSmsXzqhResponse", targetNamespace = "http://ws.sms.zjapl.com", className = "com.insigma.siis.local.webservice.sty.wsclient.SendSmsXzqhResponse")
  Integer sendSmsXzqh(@WebParam(name = "id", targetNamespace = "") long paramLong, @WebParam(name = "appKey", targetNamespace = "") String paramString1, @WebParam(name = "phoneNums", targetNamespace = "") String paramString2, @WebParam(name = "content", targetNamespace = "") String paramString3, @WebParam(name = "time", targetNamespace = "") Long paramLong1, @WebParam(name = "xzqh", targetNamespace = "") String paramString4, @WebParam(name = "flag", targetNamespace = "") String paramString5);
  
  @WebMethod
  @WebResult(targetNamespace = "")
  @RequestWrapper(localName = "sendSms", targetNamespace = "http://ws.sms.zjapl.com", className = "com.insigma.siis.local.webservice.sty.wsclient.SendSms")
  @ResponseWrapper(localName = "sendSmsResponse", targetNamespace = "http://ws.sms.zjapl.com", className = "com.insigma.siis.local.webservice.sty.wsclient.SendSmsResponse")
  Integer sendSms(@WebParam(name = "id", targetNamespace = "") long paramLong, @WebParam(name = "appKey", targetNamespace = "") String paramString1, @WebParam(name = "phoneNums", targetNamespace = "") String paramString2, @WebParam(name = "content", targetNamespace = "") String paramString3, @WebParam(name = "time", targetNamespace = "") Long paramLong1, @WebParam(name = "flag", targetNamespace = "") String paramString4);
}


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\dxinterface\wsclient\SMSWebService.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
