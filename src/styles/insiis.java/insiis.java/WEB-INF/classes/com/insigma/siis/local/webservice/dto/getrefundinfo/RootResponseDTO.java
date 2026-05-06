/*    */ package WEB.com.insigma.siis.local.webservice.dto.getrefundinfo;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.dto.alluse.SuccessDTO;
/*    */ import javax.xml.bind.annotation.XmlRootElement;
/*    */ 
/*    */ 
/*    */ @XmlRootElement(name = "ROOT")
/*    */ public class RootResponseDTO
/*    */ {
/*    */   private SuccessDTO IS_SUCCESS;
/*    */   private String ERRMSG;
/*    */   
/*    */   public RootResponseDTO() {
/* 14 */     SuccessDTO s = new SuccessDTO();
/* 15 */     s.setCODE("00");
/* 16 */     s.setVALUE("鎴愬姛");
/* 17 */     this.IS_SUCCESS = s;
/* 18 */     setERRMSG("");
/*    */   }
/*    */   
/*    */   public SuccessDTO getIS_SUCCESS() {
/* 22 */     return this.IS_SUCCESS;
/*    */   }
/*    */   public void setIS_SUCCESS(SuccessDTO iS_SUCCESS) {
/* 25 */     this.IS_SUCCESS = iS_SUCCESS;
/*    */   }
/*    */   public String getERRMSG() {
/* 28 */     return this.ERRMSG;
/*    */   }
/*    */   public void setERRMSG(String eRRMSG) {
/* 31 */     this.ERRMSG = eRRMSG;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\getrefundinfo\RootResponseDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
