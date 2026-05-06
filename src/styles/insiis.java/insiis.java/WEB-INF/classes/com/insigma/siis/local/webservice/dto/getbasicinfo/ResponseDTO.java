/*    */ package WEB.com.insigma.siis.local.webservice.dto.getbasicinfo;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.dto.getbasicinfo.ResultDTO;
/*    */ import javax.xml.bind.annotation.XmlRootElement;
/*    */ 
/*    */ 
/*    */ @XmlRootElement(name = "RESPONSE")
/*    */ public class ResponseDTO
/*    */ {
/*    */   private ResultDTO RESULT;
/*    */   
/*    */   public ResponseDTO() {
/* 13 */     ResultDTO r = new ResultDTO();
/* 14 */     this.RESULT = r;
/*    */   }
/*    */   
/*    */   public ResultDTO getRESULT() {
/* 18 */     return this.RESULT;
/*    */   }
/*    */   
/*    */   public void setRESULT(ResultDTO rESULT) {
/* 22 */     this.RESULT = rESULT;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\getbasicinfo\ResponseDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
