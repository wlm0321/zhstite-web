/*    */ package WEB.com.insigma.siis.local.webservice.dto.getapppayinfo;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.dto.alluse.SuccessDTO;
/*    */ import com.insigma.siis.local.webservice.dto.getapppayinfo.RequestDTO;
/*    */ import com.insigma.siis.local.webservice.dto.getapppayinfo.ResponseDTO;
/*    */ import javax.xml.bind.annotation.XmlRootElement;
/*    */ 
/*    */ @XmlRootElement(name = "ROOT")
/*    */ public class RootResponseDTO
/*    */ {
/*    */   private SuccessDTO IS_SUCCESS;
/*    */   private RequestDTO REQUEST;
/*    */   private String ERRMSG;
/*    */   private ResponseDTO RESPONSE;
/*    */   
/*    */   public RootResponseDTO() {
/* 17 */     ResponseDTO RESPONSE = new ResponseDTO();
/* 18 */     this.RESPONSE = RESPONSE;
/* 19 */     SuccessDTO IS_SUCCESS = new SuccessDTO();
/* 20 */     IS_SUCCESS.setCODE("00");
/* 21 */     IS_SUCCESS.setVALUE("鎴愬姛");
/* 22 */     this.IS_SUCCESS = IS_SUCCESS;
/* 23 */     this.ERRMSG = "";
/*    */   }
/*    */   
/*    */   public SuccessDTO getIS_SUCCESS() {
/* 27 */     return this.IS_SUCCESS;
/*    */   }
/*    */   public void setIS_SUCCESS(SuccessDTO iS_SUCCESS) {
/* 30 */     this.IS_SUCCESS = iS_SUCCESS;
/*    */   }
/*    */   public RequestDTO getREQUEST() {
/* 33 */     return this.REQUEST;
/*    */   }
/*    */   public void setREQUEST(RequestDTO rEQUEST) {
/* 36 */     this.REQUEST = rEQUEST;
/*    */   }
/*    */   public String getERRMSG() {
/* 39 */     return this.ERRMSG;
/*    */   }
/*    */   public void setERRMSG(String eRRMSG) {
/* 42 */     this.ERRMSG = eRRMSG;
/*    */   }
/*    */   public ResponseDTO getRESPONSE() {
/* 45 */     return this.RESPONSE;
/*    */   }
/*    */   public void setRESPONSE(ResponseDTO rESPONSE) {
/* 48 */     this.RESPONSE = rESPONSE;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\getapppayinfo\RootResponseDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
