/*    */ package WEB.com.insigma.siis.local.webservice.dto.alluse;
/*    */ 
/*    */ import javax.xml.bind.annotation.XmlAccessType;
/*    */ import javax.xml.bind.annotation.XmlAccessorType;
/*    */ import javax.xml.bind.annotation.XmlAttribute;
/*    */ import javax.xml.bind.annotation.XmlRootElement;
/*    */ import javax.xml.bind.annotation.XmlValue;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @XmlAccessorType(XmlAccessType.FIELD)
/*    */ @XmlRootElement(name = "IS_SUCCESS")
/*    */ public class SuccessDTO
/*    */ {
/*    */   @XmlAttribute(name = "CODE")
/*    */   private String CODE;
/*    */   @XmlValue
/*    */   private String VALUE;
/*    */   
/*    */   public String getCODE() {
/* 24 */     return this.CODE;
/*    */   }
/*    */   
/*    */   public void setCODE(String cODE) {
/* 28 */     this.CODE = cODE;
/*    */   }
/*    */   
/*    */   public String getVALUE() {
/* 32 */     return this.VALUE;
/*    */   }
/*    */   
/*    */   public void setVALUE(String vALUE) {
/* 36 */     this.VALUE = vALUE;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\alluse\SuccessDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
