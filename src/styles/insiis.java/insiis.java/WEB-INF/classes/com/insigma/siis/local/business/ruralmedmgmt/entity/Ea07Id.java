/*    */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.entity;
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
/*    */ public class Ea07Id
/*    */   implements Serializable
/*    */ {
/*    */   private String eaz076;
/*    */   private String eaz077;
/*    */   
/*    */   public Ea07Id() {}
/*    */   
/*    */   public Ea07Id(String eaz076, String eaz077) {
/* 23 */     this.eaz076 = eaz076;
/* 24 */     this.eaz077 = eaz077;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getEaz076() {
/* 30 */     return this.eaz076;
/*    */   }
/*    */   
/*    */   public void setEaz076(String eaz076) {
/* 34 */     this.eaz076 = eaz076;
/*    */   }
/*    */   
/*    */   public String getEaz077() {
/* 38 */     return this.eaz077;
/*    */   }
/*    */   
/*    */   public void setEaz077(String eaz077) {
/* 42 */     this.eaz077 = eaz077;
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
/*    */     //   14: instanceof com/insigma/siis/local/business/ruralmedmgmt/entity/Ea07Id
/*    */     //   17: ifne -> 22
/*    */     //   20: iconst_0
/*    */     //   21: ireturn
/*    */     //   22: aload_1
/*    */     //   23: checkcast com/insigma/siis/local/business/ruralmedmgmt/entity/Ea07Id
/*    */     //   26: astore_2
/*    */     //   27: aload_0
/*    */     //   28: invokevirtual getEaz076 : ()Ljava/lang/String;
/*    */     //   31: aload_2
/*    */     //   32: invokevirtual getEaz076 : ()Ljava/lang/String;
/*    */     //   35: if_acmpeq -> 66
/*    */     //   38: aload_0
/*    */     //   39: invokevirtual getEaz076 : ()Ljava/lang/String;
/*    */     //   42: ifnull -> 107
/*    */     //   45: aload_2
/*    */     //   46: invokevirtual getEaz076 : ()Ljava/lang/String;
/*    */     //   49: ifnull -> 107
/*    */     //   52: aload_0
/*    */     //   53: invokevirtual getEaz076 : ()Ljava/lang/String;
/*    */     //   56: aload_2
/*    */     //   57: invokevirtual getEaz076 : ()Ljava/lang/String;
/*    */     //   60: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   63: ifeq -> 107
/*    */     //   66: aload_0
/*    */     //   67: invokevirtual getEaz077 : ()Ljava/lang/String;
/*    */     //   70: aload_2
/*    */     //   71: invokevirtual getEaz077 : ()Ljava/lang/String;
/*    */     //   74: if_acmpeq -> 105
/*    */     //   77: aload_0
/*    */     //   78: invokevirtual getEaz077 : ()Ljava/lang/String;
/*    */     //   81: ifnull -> 107
/*    */     //   84: aload_2
/*    */     //   85: invokevirtual getEaz077 : ()Ljava/lang/String;
/*    */     //   88: ifnull -> 107
/*    */     //   91: aload_0
/*    */     //   92: invokevirtual getEaz077 : ()Ljava/lang/String;
/*    */     //   95: aload_2
/*    */     //   96: invokevirtual getEaz077 : ()Ljava/lang/String;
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
/*    */     //   0	109	0	this	Lcom/insigma/siis/local/business/ruralmedmgmt/entity/Ea07Id;
/*    */     //   0	109	1	other	Ljava/lang/Object;
/*    */     //   27	82	2	castOther	Lcom/insigma/siis/local/business/ruralmedmgmt/entity/Ea07Id;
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
/* 68 */       (getEaz076() == null) ? 0 : getEaz076().hashCode());
/* 69 */     result = 37 * result + (
/* 70 */       (getEaz077() == null) ? 0 : getEaz077().hashCode());
/* 71 */     return result;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\entity\Ea07Id.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
