/*    */ package WEB.com.insigma.siis.local.business.finance.entity;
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
/*    */ public class Ad81Id
/*    */   implements Serializable
/*    */ {
/*    */   private Long aae002;
/*    */   private String ca;
/*    */   
/*    */   public Ad81Id() {}
/*    */   
/*    */   public Ad81Id(Long aae002, String ca) {
/* 22 */     this.aae002 = aae002;
/* 23 */     this.ca = ca;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Long getAae002() {
/* 29 */     return this.aae002;
/*    */   }
/*    */   
/*    */   public void setAae002(Long aae002) {
/* 33 */     this.aae002 = aae002;
/*    */   }
/*    */   
/*    */   public String getCa() {
/* 37 */     return this.ca;
/*    */   }
/*    */   
/*    */   public void setCa(String ca) {
/* 41 */     this.ca = ca;
/*    */   }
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
/*    */     //   14: instanceof com/insigma/siis/local/business/finance/entity/Ad81Id
/*    */     //   17: ifne -> 22
/*    */     //   20: iconst_0
/*    */     //   21: ireturn
/*    */     //   22: aload_1
/*    */     //   23: checkcast com/insigma/siis/local/business/finance/entity/Ad81Id
/*    */     //   26: astore_2
/*    */     //   27: aload_0
/*    */     //   28: invokevirtual getAae002 : ()Ljava/lang/Long;
/*    */     //   31: aload_2
/*    */     //   32: invokevirtual getAae002 : ()Ljava/lang/Long;
/*    */     //   35: if_acmpeq -> 66
/*    */     //   38: aload_0
/*    */     //   39: invokevirtual getAae002 : ()Ljava/lang/Long;
/*    */     //   42: ifnull -> 107
/*    */     //   45: aload_2
/*    */     //   46: invokevirtual getAae002 : ()Ljava/lang/Long;
/*    */     //   49: ifnull -> 107
/*    */     //   52: aload_0
/*    */     //   53: invokevirtual getAae002 : ()Ljava/lang/Long;
/*    */     //   56: aload_2
/*    */     //   57: invokevirtual getAae002 : ()Ljava/lang/Long;
/*    */     //   60: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   63: ifeq -> 107
/*    */     //   66: aload_0
/*    */     //   67: invokevirtual getCa : ()Ljava/lang/String;
/*    */     //   70: aload_2
/*    */     //   71: invokevirtual getCa : ()Ljava/lang/String;
/*    */     //   74: if_acmpeq -> 105
/*    */     //   77: aload_0
/*    */     //   78: invokevirtual getCa : ()Ljava/lang/String;
/*    */     //   81: ifnull -> 107
/*    */     //   84: aload_2
/*    */     //   85: invokevirtual getCa : ()Ljava/lang/String;
/*    */     //   88: ifnull -> 107
/*    */     //   91: aload_0
/*    */     //   92: invokevirtual getCa : ()Ljava/lang/String;
/*    */     //   95: aload_2
/*    */     //   96: invokevirtual getCa : ()Ljava/lang/String;
/*    */     //   99: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   102: ifeq -> 107
/*    */     //   105: iconst_1
/*    */     //   106: ireturn
/*    */     //   107: iconst_0
/*    */     //   108: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #45	-> 0
/*    */     //   #46	-> 5
/*    */     //   #47	-> 7
/*    */     //   #48	-> 11
/*    */     //   #49	-> 13
/*    */     //   #50	-> 20
/*    */     //   #51	-> 22
/*    */     //   #53	-> 27
/*    */     //   #54	-> 38
/*    */     //   #53	-> 42
/*    */     //   #55	-> 45
/*    */     //   #56	-> 56
/*    */     //   #57	-> 66
/*    */     //   #58	-> 84
/*    */     //   #59	-> 95
/*    */     //   #53	-> 108
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	109	0	this	Lcom/insigma/siis/local/business/finance/entity/Ad81Id;
/*    */     //   0	109	1	other	Ljava/lang/Object;
/*    */     //   27	82	2	castOther	Lcom/insigma/siis/local/business/finance/entity/Ad81Id;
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
/* 63 */     int result = 17;
/*    */     
/* 65 */     result = 37 * result + (
/* 66 */       (getAae002() == null) ? 0 : getAae002().hashCode());
/* 67 */     result = 37 * result + ((getCa() == null) ? 0 : getCa().hashCode());
/* 68 */     return result;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\entity\Ad81Id.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
