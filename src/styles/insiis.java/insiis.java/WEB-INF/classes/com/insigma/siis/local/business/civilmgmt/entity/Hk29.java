/*    */ package WEB.com.insigma.siis.local.business.civilmgmt.entity;
/*    */ 
/*    */ import com.insigma.siis.local.business.civilmgmt.entity.Hk29Id;
/*    */ import java.io.Serializable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Hk29
/*    */   implements Serializable
/*    */ {
/*    */   private Hk29Id id;
/*    */   private Long hkc198;
/*    */   private Long hkc197;
/*    */   
/*    */   public Hk29() {}
/*    */   
/*    */   public Hk29(Hk29Id id) {
/* 23 */     this.id = id;
/*    */   }
/*    */ 
/*    */   
/*    */   public Hk29(Hk29Id id, String aac003, Long hkc198, Long hkc197) {
/* 28 */     this.id = id;
/* 29 */     this.hkc198 = hkc198;
/* 30 */     this.hkc197 = hkc197;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Hk29Id getId() {
/* 36 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(Hk29Id id) {
/* 40 */     this.id = id;
/*    */   }
/*    */   
/*    */   public Long getHkc198() {
/* 44 */     return this.hkc198;
/*    */   }
/*    */   
/*    */   public void setHkc198(Long hkc198) {
/* 48 */     this.hkc198 = hkc198;
/*    */   }
/*    */   
/*    */   public Long getHkc197() {
/* 52 */     return this.hkc197;
/*    */   }
/*    */   
/*    */   public void setHkc197(Long hkc197) {
/* 56 */     this.hkc197 = hkc197;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\entity\Hk29.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
