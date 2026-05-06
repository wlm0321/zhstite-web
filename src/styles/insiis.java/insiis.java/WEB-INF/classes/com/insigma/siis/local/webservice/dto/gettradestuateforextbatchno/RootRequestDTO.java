/*    */ package WEB.com.insigma.siis.local.webservice.dto.gettradestuateforextbatchno;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.dto.gettradestuateforextbatchno.RequestDTO;
/*    */ import javax.xml.bind.annotation.XmlRootElement;
/*    */ 
/*    */ @XmlRootElement(name = "ROOT")
/*    */ public class RootRequestDTO {
/*    */   private RequestDTO REQUEST;
/*    */   private String RESPONSE;
/*    */   
/*    */   public RootRequestDTO() {
/* 12 */     RequestDTO dto = new RequestDTO();
/* 13 */     setREQUEST(dto);
/* 14 */     setRESPONSE("");
/*    */   }
/*    */ 
/*    */   
/*    */   public RequestDTO getREQUEST() {
/* 19 */     return this.REQUEST;
/*    */   }
/*    */   
/*    */   public void setREQUEST(RequestDTO rEQUEST) {
/* 23 */     this.REQUEST = rEQUEST;
/*    */   }
/*    */   public String getRESPONSE() {
/* 26 */     return this.RESPONSE;
/*    */   }
/*    */   public void setRESPONSE(String rESPONSE) {
/* 29 */     this.RESPONSE = rESPONSE;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\gettradestuateforextbatchno\RootRequestDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
