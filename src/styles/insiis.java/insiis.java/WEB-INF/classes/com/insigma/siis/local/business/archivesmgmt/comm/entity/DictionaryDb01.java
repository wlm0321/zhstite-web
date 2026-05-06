/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.comm.entity;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import org.apache.commons.lang.builder.ToStringBuilder;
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
/*    */ public class DictionaryDb01
/*    */   implements Serializable
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   private Long dicid;
/*    */   private String aaa100;
/*    */   private String aaa102;
/*    */   private String aaa103;
/*    */   private String aae100;
/*    */   
/*    */   public DictionaryDb01(Long dicid, String aaa100, String aaa102, String aaa103, String aae100) {
/* 29 */     this.dicid = dicid;
/* 30 */     this.aaa100 = aaa100;
/* 31 */     this.aaa102 = aaa102;
/* 32 */     this.aaa103 = aaa103;
/* 33 */     this.aae100 = aae100;
/*    */   }
/*    */ 
/*    */   
/*    */   public DictionaryDb01() {}
/*    */ 
/*    */   
/*    */   public Long getDicid() {
/* 41 */     return this.dicid;
/*    */   }
/*    */   
/*    */   public void setDicid(Long dicid) {
/* 45 */     this.dicid = dicid;
/*    */   }
/*    */   
/*    */   public String getAaa100() {
/* 49 */     return this.aaa100;
/*    */   }
/*    */   
/*    */   public void setAaa100(String aaa100) {
/* 53 */     this.aaa100 = aaa100;
/*    */   }
/*    */   
/*    */   public String getAaa102() {
/* 57 */     return this.aaa102;
/*    */   }
/*    */   
/*    */   public void setAaa102(String aaa102) {
/* 61 */     this.aaa102 = aaa102;
/*    */   }
/*    */   
/*    */   public String getAaa103() {
/* 65 */     return this.aaa103;
/*    */   }
/*    */   
/*    */   public void setAaa103(String aaa103) {
/* 69 */     this.aaa103 = aaa103;
/*    */   }
/*    */   
/*    */   public String getAae100() {
/* 73 */     return this.aae100;
/*    */   }
/*    */   
/*    */   public void setAae100(String aae100) {
/* 77 */     this.aae100 = aae100;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 81 */     return (new ToStringBuilder(this))
/* 82 */       .toString();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\comm\entity\DictionaryDb01.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
