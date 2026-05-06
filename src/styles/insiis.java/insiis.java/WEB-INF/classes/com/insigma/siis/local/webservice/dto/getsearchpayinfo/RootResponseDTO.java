/*    */ package WEB.com.insigma.siis.local.webservice.dto.getsearchpayinfo;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.dto.alluse.SuccessDTO;
/*    */ import com.insigma.siis.local.webservice.dto.getsearchpayinfo.RequestDTO;
/*    */ import com.insigma.siis.local.webservice.dto.getsearchpayinfo.ResponseDTO;
/*    */ import javax.xml.bind.annotation.XmlRootElement;
/*    */ 
/*    */ 
/*    */ @XmlRootElement(name = "ROOT")
/*    */ public class RootResponseDTO
/*    */ {
/*    */   private RequestDTO REQUEST;
/*    */   private SuccessDTO IS_SUCCESS;
/*    */   private String ERRMSG;
/*    */   private ResponseDTO RESPONSE;
/*    */   
/*    */   public SuccessDTO getIS_SUCCESS() {
/* 18 */     return this.IS_SUCCESS;
/*    */   }
/*    */   public void setIS_SUCCESS(SuccessDTO iS_SUCCESS) {
/* 21 */     this.IS_SUCCESS = iS_SUCCESS;
/*    */   }
/*    */   public String getERRMSG() {
/* 24 */     return this.ERRMSG;
/*    */   }
/*    */   public void setERRMSG(String eRRMSG) {
/* 27 */     this.ERRMSG = eRRMSG;
/*    */   }
/*    */   
/*    */   public RequestDTO getREQUEST() {
/* 31 */     return this.REQUEST;
/*    */   }
/*    */   
/*    */   public void setREQUEST(RequestDTO rEQUEST) {
/* 35 */     this.REQUEST = rEQUEST;
/*    */   }
/*    */   
/*    */   public ResponseDTO getRESPONSE() {
/* 39 */     return this.RESPONSE;
/*    */   }
/*    */   
/*    */   public void setRESPONSE(ResponseDTO rESPONSE) {
/* 43 */     this.RESPONSE = rESPONSE;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\getsearchpayinfo\RootResponseDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
