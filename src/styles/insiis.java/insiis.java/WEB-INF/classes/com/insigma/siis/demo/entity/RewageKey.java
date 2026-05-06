/*     */ package WEB.com.insigma.siis.demo.entity;
/*     */ 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RewageKey
/*     */   implements Serializable
/*     */ {
/*  22 */   private volatile int hashValue = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String aac001;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String aae140;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAac001() {
/*  43 */     return this.aac001;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAac001(String aac001) {
/*  52 */     this.hashValue = 0;
/*  53 */     this.aac001 = aac001;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae140() {
/*  62 */     return this.aae140;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAae140(String aae140) {
/*  71 */     this.hashValue = 0;
/*  72 */     this.aae140 = aae140;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object rhs) {
/*  82 */     if (rhs == null)
/*  83 */       return false; 
/*  84 */     if (!(rhs instanceof com.insigma.siis.demo.entity.RewageKey))
/*  85 */       return false; 
/*  86 */     com.insigma.siis.demo.entity.RewageKey that = (com.insigma.siis.demo.entity.RewageKey)rhs;
/*  87 */     if (getAac001() == null || that.getAac001() == null)
/*     */     {
/*  89 */       return false;
/*     */     }
/*  91 */     if (!getAac001().equals(that.getAac001()))
/*     */     {
/*  93 */       return false;
/*     */     }
/*  95 */     if (getAae140() == null || that.getAae140() == null)
/*     */     {
/*  97 */       return false;
/*     */     }
/*  99 */     if (!getAae140().equals(that.getAae140()))
/*     */     {
/* 101 */       return false;
/*     */     }
/* 103 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 113 */     if (this.hashValue == 0) {
/*     */       
/* 115 */       int result = 17;
/* 116 */       int aac001Value = (getAac001() == null) ? 0 : getAac001().hashCode();
/* 117 */       result = result * 37 + aac001Value;
/* 118 */       int aae140Value = (getAae140() == null) ? 0 : getAae140().hashCode();
/* 119 */       result = result * 37 + aae140Value;
/* 120 */       this.hashValue = result;
/*     */     } 
/* 122 */     return this.hashValue;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\demo\entity\RewageKey.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
