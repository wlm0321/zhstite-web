/*    */ package WEB.com.insigma.siis.local.webservice.dto.getsearchpayinfo;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.dto.alluse.SuccessDTO;
/*    */ import com.insigma.siis.local.webservice.dto.getsearchpayinfo.RequestDTO;
/*    */ import javax.xml.bind.annotation.XmlRootElement;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @XmlRootElement(name = "ROOT")
/*    */ public class RootRequestDTO
/*    */ {
/*    */   private SuccessDTO IS_SUCCESS;
/*    */   private RequestDTO REQUEST;
/*    */   private String ERRMSG;
/*    */   
/*    */   public RootRequestDTO() {
/* 19 */     SuccessDTO s = new SuccessDTO();
/* 20 */     s.setCODE("00");
/* 21 */     s.setVALUE("鎴愬姛");
/* 22 */     this.IS_SUCCESS = s;
/* 23 */     setERRMSG("");
/* 24 */     RequestDTO REQUEST = new RequestDTO();
/* 25 */     this.REQUEST = REQUEST;
/*    */   }
/*    */   
/*    */   public RequestDTO getREQUEST() {
/* 29 */     return this.REQUEST;
/*    */   }
/*    */   
/*    */   public void setREQUEST(RequestDTO rEQUEST) {
/* 33 */     this.REQUEST = rEQUEST;
/*    */   }
/*    */   
/*    */   public String getERRMSG() {
/* 37 */     return this.ERRMSG;
/*    */   }
/*    */   
/*    */   public void setERRMSG(String eRRMSG) {
/* 41 */     this.ERRMSG = eRRMSG;
/*    */   }
/*    */   
/*    */   public SuccessDTO getIS_SUCCESS() {
/* 45 */     return this.IS_SUCCESS;
/*    */   }
/*    */   
/*    */   public void setIS_SUCCESS(SuccessDTO iS_SUCCESS) {
/* 49 */     this.IS_SUCCESS = iS_SUCCESS;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\getsearchpayinfo\RootRequestDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
