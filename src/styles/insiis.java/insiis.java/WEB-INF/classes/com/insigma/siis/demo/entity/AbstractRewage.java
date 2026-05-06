/*     */ package WEB.com.insigma.siis.demo.entity;
/*     */ 
/*     */ import com.insigma.siis.demo.entity.Rewage;
/*     */ import com.insigma.siis.demo.entity.RewageKey;
/*     */ import java.io.Serializable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class AbstractRewage
/*     */   implements Serializable
/*     */ {
/*  21 */   private int hashValue = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private RewageKey id;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Double eac018;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AbstractRewage() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AbstractRewage(RewageKey id) {
/*  42 */     setId(id);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RewageKey getId() {
/*  51 */     return this.id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setId(RewageKey id) {
/*  60 */     this.hashValue = 0;
/*  61 */     this.id = id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getEac018() {
/*  70 */     return this.eac018;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEac018(Double eac018) {
/*  79 */     this.eac018 = eac018;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object rhs) {
/*  89 */     if (rhs == null)
/*  90 */       return false; 
/*  91 */     if (!(rhs instanceof Rewage))
/*  92 */       return false; 
/*  93 */     Rewage that = (Rewage)rhs;
/*  94 */     if (getId() == null || that.getId() == null)
/*  95 */       return false; 
/*  96 */     return getId().equals(that.getId());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 106 */     if (this.hashValue == 0) {
/*     */       
/* 108 */       int result = 17;
/* 109 */       if (getId() == null) {
/*     */         
/* 111 */         result = super.hashCode();
/*     */       }
/*     */       else {
/*     */         
/* 115 */         result = getId().hashCode();
/*     */       } 
/* 117 */       this.hashValue = result;
/*     */     } 
/* 119 */     return this.hashValue;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\demo\entity\AbstractRewage.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
