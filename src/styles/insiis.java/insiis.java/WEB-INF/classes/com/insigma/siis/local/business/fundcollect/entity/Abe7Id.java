/*    */ package WEB.com.insigma.siis.local.business.fundcollect.entity;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Abe7Id
/*    */   implements Serializable
/*    */ {
/*    */   private String eab014;
/*    */   private Long aae002;
/*    */   
/*    */   public String getEab014() {
/* 16 */     return this.eab014;
/*    */   }
/*    */   
/*    */   public void setEab014(String eab014) {
/* 20 */     this.eab014 = eab014;
/*    */   }
/*    */   
/*    */   public Long getAae002() {
/* 24 */     return this.aae002;
/*    */   }
/*    */   
/*    */   public void setAae002(Long aae002) {
/* 28 */     this.aae002 = aae002;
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
/*    */     //   14: instanceof com/insigma/siis/local/business/fundcollect/entity/Abe7Id
/*    */     //   17: ifne -> 22
/*    */     //   20: iconst_0
/*    */     //   21: ireturn
/*    */     //   22: aload_1
/*    */     //   23: checkcast com/insigma/siis/local/business/fundcollect/entity/Abe7Id
/*    */     //   26: astore_2
/*    */     //   27: aload_0
/*    */     //   28: invokevirtual getEab014 : ()Ljava/lang/String;
/*    */     //   31: aload_2
/*    */     //   32: invokevirtual getEab014 : ()Ljava/lang/String;
/*    */     //   35: if_acmpeq -> 66
/*    */     //   38: aload_0
/*    */     //   39: invokevirtual getEab014 : ()Ljava/lang/String;
/*    */     //   42: ifnull -> 107
/*    */     //   45: aload_2
/*    */     //   46: invokevirtual getEab014 : ()Ljava/lang/String;
/*    */     //   49: ifnull -> 107
/*    */     //   52: aload_0
/*    */     //   53: invokevirtual getEab014 : ()Ljava/lang/String;
/*    */     //   56: aload_2
/*    */     //   57: invokevirtual getEab014 : ()Ljava/lang/String;
/*    */     //   60: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   63: ifeq -> 107
/*    */     //   66: aload_0
/*    */     //   67: invokevirtual getAae002 : ()Ljava/lang/Long;
/*    */     //   70: aload_2
/*    */     //   71: invokevirtual getAae002 : ()Ljava/lang/Long;
/*    */     //   74: if_acmpeq -> 105
/*    */     //   77: aload_0
/*    */     //   78: invokevirtual getAae002 : ()Ljava/lang/Long;
/*    */     //   81: ifnull -> 107
/*    */     //   84: aload_2
/*    */     //   85: invokevirtual getAae002 : ()Ljava/lang/Long;
/*    */     //   88: ifnull -> 107
/*    */     //   91: aload_0
/*    */     //   92: invokevirtual getAae002 : ()Ljava/lang/Long;
/*    */     //   95: aload_2
/*    */     //   96: invokevirtual getAae002 : ()Ljava/lang/Long;
/*    */     //   99: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   102: ifeq -> 107
/*    */     //   105: iconst_1
/*    */     //   106: ireturn
/*    */     //   107: iconst_0
/*    */     //   108: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #32	-> 0
/*    */     //   #33	-> 5
/*    */     //   #34	-> 7
/*    */     //   #35	-> 11
/*    */     //   #36	-> 13
/*    */     //   #37	-> 20
/*    */     //   #38	-> 22
/*    */     //   #40	-> 27
/*    */     //   #41	-> 38
/*    */     //   #40	-> 42
/*    */     //   #42	-> 45
/*    */     //   #43	-> 56
/*    */     //   #44	-> 66
/*    */     //   #45	-> 77
/*    */     //   #44	-> 81
/*    */     //   #46	-> 84
/*    */     //   #47	-> 91
/*    */     //   #40	-> 108
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	109	0	this	Lcom/insigma/siis/local/business/fundcollect/entity/Abe7Id;
/*    */     //   0	109	1	other	Ljava/lang/Object;
/*    */     //   27	82	2	castOther	Lcom/insigma/siis/local/business/fundcollect/entity/Abe7Id;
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
/* 51 */     int result = 17;
/*    */     
/* 53 */     result = 37 * result + (
/* 54 */       (getEab014() == null) ? 0 : getEab014().hashCode());
/* 55 */     result = 37 * result + (
/* 56 */       (getAae002() == null) ? 0 : getAae002().hashCode());
/* 57 */     return result;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\entity\Abe7Id.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
