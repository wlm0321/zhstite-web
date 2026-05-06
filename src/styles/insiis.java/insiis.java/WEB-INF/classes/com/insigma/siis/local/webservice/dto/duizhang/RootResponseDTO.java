/*    */ package WEB.com.insigma.siis.local.webservice.dto.duizhang;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.dto.duizhang.DetailDTO;
/*    */ import java.util.List;
/*    */ import javax.xml.bind.annotation.XmlRootElement;
/*    */ 
/*    */ @XmlRootElement(name = "ROOT")
/*    */ public class RootResponseDTO {
/*    */   private String REGICODE;
/*    */   private String CHANNELNO;
/*    */   private String TRADEDATE;
/*    */   private String TOTALMONEY;
/*    */   private String TOTALCOUNT;
/*    */   private String TOTALPAGE;
/*    */   private String CURRENTPAGE;
/*    */   private List<DetailDTO> DETAIL;
/*    */   
/*    */   public String getREGICODE() {
/* 19 */     return this.REGICODE;
/*    */   }
/*    */   public void setREGICODE(String regicode) {
/* 22 */     this.REGICODE = regicode;
/*    */   }
/*    */   public String getCHANNELNO() {
/* 25 */     return this.CHANNELNO;
/*    */   }
/*    */   public void setCHANNELNO(String channelno) {
/* 28 */     this.CHANNELNO = channelno;
/*    */   }
/*    */   public String getTRADEDATE() {
/* 31 */     return this.TRADEDATE;
/*    */   }
/*    */   public void setTRADEDATE(String tradedate) {
/* 34 */     this.TRADEDATE = tradedate;
/*    */   }
/*    */   public String getTOTALMONEY() {
/* 37 */     return this.TOTALMONEY;
/*    */   }
/*    */   public void setTOTALMONEY(String totalmoney) {
/* 40 */     this.TOTALMONEY = totalmoney;
/*    */   }
/*    */   public String getTOTALCOUNT() {
/* 43 */     return this.TOTALCOUNT;
/*    */   }
/*    */   public void setTOTALCOUNT(String totalcount) {
/* 46 */     this.TOTALCOUNT = totalcount;
/*    */   }
/*    */   public String getTOTALPAGE() {
/* 49 */     return this.TOTALPAGE;
/*    */   }
/*    */   public void setTOTALPAGE(String totalpage) {
/* 52 */     this.TOTALPAGE = totalpage;
/*    */   }
/*    */   public String getCURRENTPAGE() {
/* 55 */     return this.CURRENTPAGE;
/*    */   }
/*    */   public void setCURRENTPAGE(String currentpage) {
/* 58 */     this.CURRENTPAGE = currentpage;
/*    */   }
/*    */   public List<DetailDTO> getDETAIL() {
/* 61 */     return this.DETAIL;
/*    */   }
/*    */   public void setDETAIL(List<DetailDTO> detail) {
/* 64 */     this.DETAIL = detail;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\duizhang\RootResponseDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
