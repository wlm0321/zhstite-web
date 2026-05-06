/*    */ package WEB.com.insigma.siis.local.webservice.dto.getsearchpayinfo;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.dto.alluse.ParamDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import javax.xml.bind.annotation.XmlRootElement;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @XmlRootElement(name = "REQUEST")
/*    */ public class RequestDTO
/*    */ {
/*    */   private List<ParamDTO> PARAM;
/*    */   
/*    */   public RequestDTO() {
/* 17 */     List<ParamDTO> PARAM = new ArrayList<ParamDTO>();
/* 18 */     ParamDTO a = new ParamDTO();
/* 19 */     a.setNAME("YWCODE");
/* 20 */     a.setVALUE("");
/* 21 */     PARAM.add(a);
/* 22 */     ParamDTO b = new ParamDTO();
/* 23 */     b.setNAME("CHANNELNO");
/* 24 */     b.setVALUE("330401003");
/* 25 */     PARAM.add(b);
/* 26 */     this.PARAM = PARAM;
/*    */   }
/*    */   
/*    */   public List<ParamDTO> getPARAM() {
/* 30 */     return this.PARAM;
/*    */   }
/*    */   
/*    */   public void setPARAM(List<ParamDTO> pARAM) {
/* 34 */     this.PARAM = pARAM;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\getsearchpayinfo\RequestDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
