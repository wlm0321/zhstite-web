/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Ac90Id
/*    */   implements Serializable
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   private Long aac001;
/*    */   private String eac051;
/*    */   
/*    */   public Ac90Id() {}
/*    */   
/*    */   public Ac90Id(Long aac001, String eac051) {
/* 20 */     this.aac001 = aac001;
/* 21 */     this.eac051 = eac051;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long getAac001() {
/* 28 */     return this.aac001;
/*    */   }
/*    */   
/*    */   public void setAac001(Long aac001) {
/* 32 */     this.aac001 = aac001;
/*    */   }
/*    */   
/*    */   public String getEac051() {
/* 36 */     return this.eac051;
/*    */   }
/*    */   
/*    */   public void setEac051(String eac051) {
/* 40 */     this.eac051 = eac051;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object other) {
/* 47 */     if (this == other) return true; 
/* 48 */     if (other == null) return false; 
/* 49 */     if (!(other instanceof com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac90Id)) return false; 
/* 50 */     com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac90Id castOther = (com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac90Id)other;
/*    */     
/* 52 */     if ((getAac001() == castOther.getAac001() || (getAac001() != null && castOther.getAac001() != null && getAac001().equals(castOther.getAac001()))) && (
/* 53 */       getEac051() == castOther.getEac051() || (getEac051() != null && castOther.getEac051() != null && getEac051().equals(castOther.getEac051())))) return true; 
/*    */     return false;
/*    */   }
/*    */   public int hashCode() {
/* 57 */     int result = 17;
/*    */     
/* 59 */     result = 37 * result + ((getAac001() == null) ? 0 : getAac001().hashCode());
/* 60 */     result = 37 * result + ((getEac051() == null) ? 0 : getEac051().hashCode());
/* 61 */     return result;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\cardmgmt\entity\Ac90Id.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
