/*    */ package WEB.com.insigma.siis.local.webservice.dto.getbasicinfo;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.dto.getbasicinfo.DetailDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import javax.xml.bind.annotation.XmlRootElement;
/*    */ 
/*    */ @XmlRootElement(name = "RESULT")
/*    */ public class ResultDTO
/*    */ {
/*    */   private List<DetailDTO> DETAIL;
/*    */   
/*    */   public ResultDTO() {
/* 14 */     List<DetailDTO> DETAIL = new ArrayList<DetailDTO>();
/* 15 */     this.DETAIL = DETAIL;
/*    */   }
/*    */   
/*    */   public List<DetailDTO> getDETAIL() {
/* 19 */     return this.DETAIL;
/*    */   }
/*    */   
/*    */   public void setDETAIL(List<DetailDTO> dETAIL) {
/* 23 */     this.DETAIL = dETAIL;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\getbasicinfo\ResultDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
