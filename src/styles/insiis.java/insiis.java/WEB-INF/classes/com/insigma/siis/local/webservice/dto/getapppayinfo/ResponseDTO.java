/*    */ package WEB.com.insigma.siis.local.webservice.dto.getapppayinfo;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.dto.getapppayinfo.ResultDTO;
/*    */ import javax.xml.bind.annotation.XmlRootElement;
/*    */ 
/*    */ @XmlRootElement(name = "RESPONSE")
/*    */ public class ResponseDTO
/*    */ {
/*    */   private ResultDTO RESULT;
/*    */   
/*    */   public ResponseDTO() {
/* 12 */     ResultDTO r = new ResultDTO();
/* 13 */     this.RESULT = r;
/*    */   }
/*    */   
/*    */   public ResultDTO getRESULT() {
/* 17 */     return this.RESULT;
/*    */   }
/*    */   
/*    */   public void setRESULT(ResultDTO rESULT) {
/* 21 */     this.RESULT = rESULT;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\getapppayinfo\ResponseDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
