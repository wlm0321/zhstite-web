/*    */ package WEB.com.insigma.siis.local.webservice.dto.getbasicinfo;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.dto.alluse.SuccessDTO;
/*    */ import com.insigma.siis.local.webservice.dto.getbasicinfo.RequestDTO;
/*    */ import javax.xml.bind.annotation.XmlRootElement;
/*    */ 
/*    */ @XmlRootElement(name = "ROOT")
/*    */ public class RootRequestDTO
/*    */ {
/*    */   private SuccessDTO IS_SUCCESS;
/*    */   private RequestDTO REQUEST;
/*    */   private String ERRMSG;
/*    */   
/*    */   public SuccessDTO getIS_SUCCESS() {
/* 15 */     return this.IS_SUCCESS;
/*    */   }
/*    */   public void setIS_SUCCESS(SuccessDTO is_success) {
/* 18 */     this.IS_SUCCESS = is_success;
/*    */   }
/*    */   public RequestDTO getREQUEST() {
/* 21 */     return this.REQUEST;
/*    */   }
/*    */   public void setREQUEST(RequestDTO request) {
/* 24 */     this.REQUEST = request;
/*    */   }
/*    */   public String getERRMSG() {
/* 27 */     return this.ERRMSG;
/*    */   }
/*    */   public void setERRMSG(String errmsg) {
/* 30 */     this.ERRMSG = errmsg;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\getbasicinfo\RootRequestDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
