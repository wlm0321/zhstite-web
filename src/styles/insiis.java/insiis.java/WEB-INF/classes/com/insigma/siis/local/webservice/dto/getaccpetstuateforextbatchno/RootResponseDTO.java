/*    */ package WEB.com.insigma.siis.local.webservice.dto.getaccpetstuateforextbatchno;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.dto.alluse.SuccessDTO;
/*    */ import com.insigma.siis.local.webservice.dto.getaccpetstuateforextbatchno.RequestDTO;
/*    */ import javax.xml.bind.annotation.XmlRootElement;
/*    */ 
/*    */ @XmlRootElement(name = "ROOT")
/*    */ public class RootResponseDTO {
/*    */   private RequestDTO REQUEST;
/*    */   private SuccessDTO IS_SUCCESS;
/*    */   private String ERRMSG;
/*    */   private String RESPONSE;
/*    */   
/*    */   public RequestDTO getREQUEST() {
/* 15 */     return this.REQUEST;
/*    */   }
/*    */   public void setREQUEST(RequestDTO rEQUEST) {
/* 18 */     this.REQUEST = rEQUEST;
/*    */   }
/*    */   public SuccessDTO getIS_SUCCESS() {
/* 21 */     return this.IS_SUCCESS;
/*    */   }
/*    */   public void setIS_SUCCESS(SuccessDTO iS_SUCCESS) {
/* 24 */     this.IS_SUCCESS = iS_SUCCESS;
/*    */   }
/*    */   public String getERRMSG() {
/* 27 */     return this.ERRMSG;
/*    */   }
/*    */   public void setERRMSG(String eRRMSG) {
/* 30 */     this.ERRMSG = eRRMSG;
/*    */   }
/*    */   public String getRESPONSE() {
/* 33 */     return this.RESPONSE;
/*    */   }
/*    */   public void setRESPONSE(String rESPONSE) {
/* 36 */     this.RESPONSE = rESPONSE;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\getaccpetstuateforextbatchno\RootResponseDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
