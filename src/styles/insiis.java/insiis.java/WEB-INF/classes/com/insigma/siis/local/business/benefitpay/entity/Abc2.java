/*    */ package WEB.com.insigma.siis.local.business.benefitpay.entity;
/*    */ 
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Abc2Id;
/*    */ import java.io.Serializable;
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
/*    */ public class Abc2
/*    */   implements Serializable
/*    */ {
/*    */   private Abc2Id id;
/*    */   private Long ead001;
/*    */   private String aab019;
/*    */   private Double eac046;
/*    */   
/*    */   public Abc2() {}
/*    */   
/*    */   public Abc2(Abc2Id id, Long ead001, Double eac046) {
/* 27 */     this.id = id;
/* 28 */     this.ead001 = ead001;
/* 29 */     this.eac046 = eac046;
/*    */   }
/*    */ 
/*    */   
/*    */   public Abc2(Abc2Id id, Long ead001, String aab019, Double eac046) {
/* 34 */     this.id = id;
/* 35 */     this.ead001 = ead001;
/* 36 */     this.aab019 = aab019;
/* 37 */     this.eac046 = eac046;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Abc2Id getId() {
/* 43 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(Abc2Id id) {
/* 47 */     this.id = id;
/*    */   }
/*    */   
/*    */   public Long getEad001() {
/* 51 */     return this.ead001;
/*    */   }
/*    */   
/*    */   public void setEad001(Long ead001) {
/* 55 */     this.ead001 = ead001;
/*    */   }
/*    */   
/*    */   public String getAab019() {
/* 59 */     return this.aab019;
/*    */   }
/*    */   
/*    */   public void setAab019(String aab019) {
/* 63 */     this.aab019 = aab019;
/*    */   }
/*    */   
/*    */   public Double getEac046() {
/* 67 */     return this.eac046;
/*    */   }
/*    */   
/*    */   public void setEac046(Double eac046) {
/* 71 */     this.eac046 = eac046;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\benefitpay\entity\Abc2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
