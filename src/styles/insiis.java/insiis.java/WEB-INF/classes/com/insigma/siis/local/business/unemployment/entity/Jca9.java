/*    */ package WEB.com.insigma.siis.local.business.unemployment.entity;
/*    */ 
/*    */ import com.insigma.siis.local.business.unemployment.entity.Jca9Id;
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
/*    */ public class Jca9
/*    */   implements Serializable
/*    */ {
/*    */   private Jca9Id id;
/*    */   private String aae100;
/*    */   
/*    */   public Jca9() {}
/*    */   
/*    */   public Jca9(Jca9Id id, Long prseno) {
/* 24 */     this.id = id;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Jca9(Jca9Id id, String aae100, Long prseno) {
/* 30 */     this.id = id;
/* 31 */     this.aae100 = aae100;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Jca9Id getId() {
/* 38 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(Jca9Id id) {
/* 42 */     this.id = id;
/*    */   }
/*    */   
/*    */   public String getAae100() {
/* 46 */     return this.aae100;
/*    */   }
/*    */   
/*    */   public void setAae100(String aae100) {
/* 50 */     this.aae100 = aae100;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\entity\Jca9.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
