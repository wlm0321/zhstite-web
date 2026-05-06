package WEB.com.insigma.siis.local.webservice.sty.pkclient;

import com.insigma.siis.local.webservice.sty.pkclient.ObjectFactory;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.ws.RequestWrapper;
import javax.xml.ws.ResponseWrapper;

@WebService(name = "WithHoldingBatchServer", targetNamespace = "http://server.remotting.hundsun.com/")
@XmlSeeAlso({ObjectFactory.class})
public interface WithHoldingBatchServer {
  @WebMethod
  @WebResult(targetNamespace = "")
  @RequestWrapper(localName = "getAccpetStuateForExtbatchno", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.pkclient.GetAccpetStuateForExtbatchno")
  @ResponseWrapper(localName = "getAccpetStuateForExtbatchnoResponse", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.pkclient.GetAccpetStuateForExtbatchnoResponse")
  String getAccpetStuateForExtbatchno(@WebParam(name = "withHoldingBatchServer", targetNamespace = "http://server.remotting.hundsun.com/") String paramString);
  
  @WebMethod
  @WebResult(targetNamespace = "")
  @RequestWrapper(localName = "getTradeStuateForExtbatchno", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.pkclient.GetTradeStuateForExtbatchno")
  @ResponseWrapper(localName = "getTradeStuateForExtbatchnoResponse", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.pkclient.GetTradeStuateForExtbatchnoResponse")
  String getTradeStuateForExtbatchno(@WebParam(name = "withHoldingBatchServer", targetNamespace = "http://server.remotting.hundsun.com/") String paramString);
  
  @WebMethod
  @WebResult(targetNamespace = "")
  @RequestWrapper(localName = "getDownloadFileNotice", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.pkclient.GetDownloadFileNotice")
  @ResponseWrapper(localName = "getDownloadFileNoticeResponse", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.pkclient.GetDownloadFileNoticeResponse")
  String getDownloadFileNotice(@WebParam(name = "withHoldingBatchServer", targetNamespace = "http://server.remotting.hundsun.com/") String paramString);
  
  @WebMethod
  @WebResult(targetNamespace = "")
  @RequestWrapper(localName = "getDownloadStuateForExtbatchno", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.pkclient.GetDownloadStuateForExtbatchno")
  @ResponseWrapper(localName = "getDownloadStuateForExtbatchnoResponse", targetNamespace = "http://server.remotting.hundsun.com/", className = "com.insigma.siis.local.webservice.sty.pkclient.GetDownloadStuateForExtbatchnoResponse")
  String getDownloadStuateForExtbatchno(@WebParam(name = "withHoldingBatchServer", targetNamespace = "http://server.remotting.hundsun.com/") String paramString);
}


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\sty\pkclient\WithHoldingBatchServer.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
