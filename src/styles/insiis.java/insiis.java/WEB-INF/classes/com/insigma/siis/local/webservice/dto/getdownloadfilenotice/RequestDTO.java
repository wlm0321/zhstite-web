/*    */ package WEB.com.insigma.siis.local.webservice.dto.getdownloadfilenotice;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.dto.alluse.ParamDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import javax.xml.bind.annotation.XmlRootElement;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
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
/* 28 */     List<ParamDTO> PARAM = new ArrayList<ParamDTO>();
/* 29 */     ParamDTO a = new ParamDTO();
/* 30 */     a.setNAME("REGICODE");
/* 31 */     a.setVALUE("330400");
/* 32 */     PARAM.add(a);
/* 33 */     ParamDTO b = new ParamDTO();
/* 34 */     b.setNAME("CHANNELNO");
/* 35 */     b.setVALUE("330401003");
/* 36 */     PARAM.add(b);
/* 37 */     ParamDTO c = new ParamDTO();
/* 38 */     c.setNAME("POSTACCOUNT");
/* 39 */     c.setVALUE("");
/* 40 */     PARAM.add(c);
/* 41 */     this.PARAM = PARAM;
/*    */   }
/*    */   
/*    */   public List<ParamDTO> getPARAM() {
/* 45 */     return this.PARAM;
/*    */   }
/*    */   
/*    */   public void setPARAM(List<ParamDTO> pARAM) {
/* 49 */     this.PARAM = pARAM;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\getdownloadfilenotice\RequestDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
