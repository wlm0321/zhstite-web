/*    */ package WEB.com.insigma.siis.local.business.benefitpay.entity;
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
/*    */ public class Ac79Id
/*    */   implements Serializable
/*    */ {
/*    */   private Long aaz308;
/*    */   private String aaa036;
/*    */   
/*    */   public Ac79Id() {}
/*    */   
/*    */   public Ac79Id(Long aaz308, String aaa036) {
/* 23 */     this.aaz308 = aaz308;
/* 24 */     this.aaa036 = aaa036;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Long getAaz308() {
/* 30 */     return this.aaz308;
/*    */   }
/*    */   
/*    */   public void setAaz308(Long aaz308) {
/* 34 */     this.aaz308 = aaz308;
/*    */   }
/*    */   
/*    */   public String getAaa036() {
/* 38 */     return this.aaa036;
/*    */   }
/*    */   
/*    */   public void setAaa036(String aaa036) {
/* 42 */     this.aaa036 = aaa036;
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
/*    */     //   14: instanceof com/insigma/siis/local/business/benefitpay/entity/Ac79Id
/*    */     //   17: ifne -> 22
/*    */     //   20: iconst_0
/*    */     //   21: ireturn
/*    */     //   22: aload_1
/*    */     //   23: checkcast com/insigma/siis/local/business/benefitpay/entity/Ac79Id
/*    */     //   26: astore_2
/*    */     //   27: aload_0
/*    */     //   28: invokevirtual getAaz308 : ()Ljava/lang/Long;
/*    */     //   31: aload_2
/*    */     //   32: invokevirtual getAaz308 : ()Ljava/lang/Long;
/*    */     //   35: if_acmpeq -> 66
/*    */     //   38: aload_0
/*    */     //   39: invokevirtual getAaz308 : ()Ljava/lang/Long;
/*    */     //   42: ifnull -> 107
/*    */     //   45: aload_2
/*    */     //   46: invokevirtual getAaz308 : ()Ljava/lang/Long;
/*    */     //   49: ifnull -> 107
/*    */     //   52: aload_0
/*    */     //   53: invokevirtual getAaz308 : ()Ljava/lang/Long;
/*    */     //   56: aload_2
/*    */     //   57: invokevirtual getAaz308 : ()Ljava/lang/Long;
/*    */     //   60: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   63: ifeq -> 107
/*    */     //   66: aload_0
/*    */     //   67: invokevirtual getAaa036 : ()Ljava/lang/String;
/*    */     //   70: aload_2
/*    */     //   71: invokevirtual getAaa036 : ()Ljava/lang/String;
/*    */     //   74: if_acmpeq -> 105
/*    */     //   77: aload_0
/*    */     //   78: invokevirtual getAaa036 : ()Ljava/lang/String;
/*    */     //   81: ifnull -> 107
/*    */     //   84: aload_2
/*    */     //   85: invokevirtual getAaa036 : ()Ljava/lang/String;
/*    */     //   88: ifnull -> 107
/*    */     //   91: aload_0
/*    */     //   92: invokevirtual getAaa036 : ()Ljava/lang/String;
/*    */     //   95: aload_2
/*    */     //   96: invokevirtual getAaa036 : ()Ljava/lang/String;
/*    */     //   99: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   102: ifeq -> 107
/*    */     //   105: iconst_1
/*    */     //   106: ireturn
/*    */     //   107: iconst_0
/*    */     //   108: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #46	-> 0
/*    */     //   #47	-> 5
/*    */     //   #48	-> 7
/*    */     //   #49	-> 11
/*    */     //   #50	-> 13
/*    */     //   #51	-> 20
/*    */     //   #52	-> 22
/*    */     //   #54	-> 27
/*    */     //   #55	-> 38
/*    */     //   #54	-> 42
/*    */     //   #56	-> 45
/*    */     //   #57	-> 56
/*    */     //   #58	-> 66
/*    */     //   #59	-> 77
/*    */     //   #58	-> 81
/*    */     //   #60	-> 84
/*    */     //   #61	-> 91
/*    */     //   #54	-> 108
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	109	0	this	Lcom/insigma/siis/local/business/benefitpay/entity/Ac79Id;
/*    */     //   0	109	1	other	Ljava/lang/Object;
/*    */     //   27	82	2	castOther	Lcom/insigma/siis/local/business/benefitpay/entity/Ac79Id;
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
/* 65 */     int result = 17;
/*    */     
/* 67 */     result = 37 * result + (
/* 68 */       (getAaz308() == null) ? 0 : getAaz308().hashCode());
/* 69 */     result = 37 * result + (
/* 70 */       (getAaa036() == null) ? 0 : getAaa036().hashCode());
/* 71 */     return result;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\benefitpay\entity\Ac79Id.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
