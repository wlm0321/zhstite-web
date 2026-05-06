/*    */ package WEB.com.insigma.siis.local.webservice.dto.getbasicinfo;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.dto.alluse.SuccessDTO;
/*    */ import com.insigma.siis.local.webservice.dto.getbasicinfo.ResponseDTO;
/*    */ import javax.xml.bind.annotation.XmlRootElement;
/*    */ 
/*    */ @XmlRootElement(name = "ROOT")
/*    */ public class RootResponseDTO {
/*    */   private SuccessDTO IS_SUCCESS;
/*    */   private String ERRMSG;
/*    */   private String REQUEST;
/*    */   private ResponseDTO RESPONSE;
/*    */   
/*    */   public RootResponseDTO() {
/* 15 */     ResponseDTO RESPONSE = new ResponseDTO();
/* 16 */     this.RESPONSE = RESPONSE;
/* 17 */     SuccessDTO IS_SUCCESS = new SuccessDTO();
/* 18 */     IS_SUCCESS.setCODE("00");
/* 19 */     IS_SUCCESS.setVALUE("鎴愬姛");
/* 20 */     this.IS_SUCCESS = IS_SUCCESS;
/* 21 */     this.ERRMSG = "";
/*    */   }
/*    */   
/*    */   public SuccessDTO getIS_SUCCESS() {
/* 25 */     return this.IS_SUCCESS;
/*    */   }
/*    */   
/*    */   public void setIS_SUCCESS(SuccessDTO is_success) {
/* 29 */     this.IS_SUCCESS = is_success;
/*    */   }
/*    */   
/*    */   public String getERRMSG() {
/* 33 */     return this.ERRMSG;
/*    */   }
/*    */   
/*    */   public void setERRMSG(String errmsg) {
/* 37 */     this.ERRMSG = errmsg;
/*    */   }
/*    */   
/*    */   public String getREQUEST() {
/* 41 */     return this.REQUEST;
/*    */   }
/*    */   
/*    */   public void setREQUEST(String request) {
/* 45 */     this.REQUEST = request;
/*    */   }
/*    */   
/*    */   public ResponseDTO getRESPONSE() {
/* 49 */     return this.RESPONSE;
/*    */   }
/*    */   
/*    */   public void setRESPONSE(ResponseDTO response) {
/* 53 */     this.RESPONSE = response;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\getbasicinfo\RootResponseDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
