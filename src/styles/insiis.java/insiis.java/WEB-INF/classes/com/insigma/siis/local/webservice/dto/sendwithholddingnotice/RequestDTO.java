/*    */ package WEB.com.insigma.siis.local.webservice.dto.sendwithholddingnotice;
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
/*    */   private String RESPONSE;
/*    */   
/*    */   public RequestDTO() {
/* 18 */     List<ParamDTO> PARAM = new ArrayList<ParamDTO>();
/* 19 */     ParamDTO a = new ParamDTO();
/* 20 */     a.setNAME("REGICODE");
/* 21 */     a.setVALUE("330400");
/* 22 */     PARAM.add(a);
/*    */     
/* 24 */     ParamDTO b = new ParamDTO();
/* 25 */     b.setNAME("CHANNELNO");
/* 26 */     b.setVALUE("330401003");
/* 27 */     PARAM.add(b);
/*    */     
/* 29 */     this.PARAM = PARAM;
/* 30 */     this.RESPONSE = "";
/*    */   }
/*    */   
/*    */   public List<ParamDTO> getPARAM() {
/* 34 */     return this.PARAM;
/*    */   }
/*    */   
/*    */   public void setPARAM(List<ParamDTO> pARAM) {
/* 38 */     this.PARAM = pARAM;
/*    */   }
/*    */   
/*    */   public String getRESPONSE() {
/* 42 */     return this.RESPONSE;
/*    */   }
/*    */   
/*    */   public void setRESPONSE(String rESPONSE) {
/* 46 */     this.RESPONSE = rESPONSE;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\sendwithholddingnotice\RequestDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
