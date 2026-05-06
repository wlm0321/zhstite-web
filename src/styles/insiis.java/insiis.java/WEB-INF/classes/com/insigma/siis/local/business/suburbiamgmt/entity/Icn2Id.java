/*    */ package WEB.com.insigma.siis.local.business.suburbiamgmt.entity;
/*    */ 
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
/*    */ public class Icn2Id
/*    */   implements Serializable
/*    */ {
/*    */   private Long aac001;
/*    */   private String aae140;
/*    */   
/*    */   public Icn2Id() {}
/*    */   
/*    */   public Icn2Id(Long aac001, String aae140) {
/* 24 */     this.aac001 = aac001;
/* 25 */     this.aae140 = aae140;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Long getAac001() {
/* 31 */     return this.aac001;
/*    */   }
/*    */   
/*    */   public void setAac001(Long aac001) {
/* 35 */     this.aac001 = aac001;
/*    */   }
/*    */   
/*    */   public String getAae140() {
/* 39 */     return this.aae140;
/*    */   }
/*    */   
/*    */   public void setAae140(String aae140) {
/* 43 */     this.aae140 = aae140;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object other) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: if_acmpne -> 7
/*    */     //   5: iconst_1
/*    */     //   6: ireturn
/*    */     //   7: aload_1
/*    */     //   8: ifnonnull -> 13
/*    */     //   11: iconst_0
/*    */     //   12: ireturn
/*    */     //   13: aload_1
/*    */     //   14: instanceof com/insigma/siis/local/business/suburbiamgmt/entity/Icn2Id
/*    */     //   17: ifne -> 22
/*    */     //   20: iconst_0
/*    */     //   21: ireturn
/*    */     //   22: aload_1
/*    */     //   23: checkcast com/insigma/siis/local/business/suburbiamgmt/entity/Icn2Id
/*    */     //   26: astore_2
/*    */     //   27: aload_0
/*    */     //   28: invokevirtual getAac001 : ()Ljava/lang/Long;
/*    */     //   31: aload_2
/*    */     //   32: invokevirtual getAac001 : ()Ljava/lang/Long;
/*    */     //   35: if_acmpeq -> 66
/*    */     //   38: aload_0
/*    */     //   39: invokevirtual getAac001 : ()Ljava/lang/Long;
/*    */     //   42: ifnull -> 107
/*    */     //   45: aload_2
/*    */     //   46: invokevirtual getAac001 : ()Ljava/lang/Long;
/*    */     //   49: ifnull -> 107
/*    */     //   52: aload_0
/*    */     //   53: invokevirtual getAac001 : ()Ljava/lang/Long;
/*    */     //   56: aload_2
/*    */     //   57: invokevirtual getAac001 : ()Ljava/lang/Long;
/*    */     //   60: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   63: ifeq -> 107
/*    */     //   66: aload_0
/*    */     //   67: invokevirtual getAae140 : ()Ljava/lang/String;
/*    */     //   70: aload_2
/*    */     //   71: invokevirtual getAae140 : ()Ljava/lang/String;
/*    */     //   74: if_acmpeq -> 105
/*    */     //   77: aload_0
/*    */     //   78: invokevirtual getAae140 : ()Ljava/lang/String;
/*    */     //   81: ifnull -> 107
/*    */     //   84: aload_2
/*    */     //   85: invokevirtual getAae140 : ()Ljava/lang/String;
/*    */     //   88: ifnull -> 107
/*    */     //   91: aload_0
/*    */     //   92: invokevirtual getAae140 : ()Ljava/lang/String;
/*    */     //   95: aload_2
/*    */     //   96: invokevirtual getAae140 : ()Ljava/lang/String;
/*    */     //   99: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   102: ifeq -> 107
/*    */     //   105: iconst_1
/*    */     //   106: ireturn
/*    */     //   107: iconst_0
/*    */     //   108: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #47	-> 0
/*    */     //   #48	-> 5
/*    */     //   #49	-> 7
/*    */     //   #50	-> 11
/*    */     //   #51	-> 13
/*    */     //   #52	-> 20
/*    */     //   #53	-> 22
/*    */     //   #55	-> 27
/*    */     //   #56	-> 38
/*    */     //   #55	-> 42
/*    */     //   #57	-> 45
/*    */     //   #58	-> 56
/*    */     //   #59	-> 66
/*    */     //   #60	-> 77
/*    */     //   #59	-> 81
/*    */     //   #61	-> 84
/*    */     //   #62	-> 91
/*    */     //   #55	-> 108
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	109	0	this	Lcom/insigma/siis/local/business/suburbiamgmt/entity/Icn2Id;
/*    */     //   0	109	1	other	Ljava/lang/Object;
/*    */     //   27	82	2	castOther	Lcom/insigma/siis/local/business/suburbiamgmt/entity/Icn2Id;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 66 */     int result = 17;
/*    */     
/* 68 */     result = 37 * result + (
/* 69 */       (getAac001() == null) ? 0 : getAac001().hashCode());
/* 70 */     result = 37 * result + (
/* 71 */       (getAae140() == null) ? 0 : getAae140().hashCode());
/* 72 */     return result;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\entity\Icn2Id.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
