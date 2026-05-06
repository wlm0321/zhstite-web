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
/*    */ 
/*    */ public class Aan1Id
/*    */   implements Serializable
/*    */ {
/*    */   private String aae140;
/*    */   private String eae049;
/*    */   
/*    */   public Aan1Id() {}
/*    */   
/*    */   public Aan1Id(String aae140, String eae049) {
/* 24 */     this.aae140 = aae140;
/* 25 */     this.eae049 = eae049;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getAae140() {
/* 31 */     return this.aae140;
/*    */   }
/*    */   
/*    */   public void setAae140(String aae140) {
/* 35 */     this.aae140 = aae140;
/*    */   }
/*    */   
/*    */   public String getEae049() {
/* 39 */     return this.eae049;
/*    */   }
/*    */   
/*    */   public void setEae049(String eae049) {
/* 43 */     this.eae049 = eae049;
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
/*    */     //   14: instanceof com/insigma/siis/local/business/ruralmedmgmt/entity/Aan1Id
/*    */     //   17: ifne -> 22
/*    */     //   20: iconst_0
/*    */     //   21: ireturn
/*    */     //   22: aload_1
/*    */     //   23: checkcast com/insigma/siis/local/business/ruralmedmgmt/entity/Aan1Id
/*    */     //   26: astore_2
/*    */     //   27: aload_0
/*    */     //   28: invokevirtual getAae140 : ()Ljava/lang/String;
/*    */     //   31: aload_2
/*    */     //   32: invokevirtual getAae140 : ()Ljava/lang/String;
/*    */     //   35: if_acmpeq -> 66
/*    */     //   38: aload_0
/*    */     //   39: invokevirtual getAae140 : ()Ljava/lang/String;
/*    */     //   42: ifnull -> 107
/*    */     //   45: aload_2
/*    */     //   46: invokevirtual getAae140 : ()Ljava/lang/String;
/*    */     //   49: ifnull -> 107
/*    */     //   52: aload_0
/*    */     //   53: invokevirtual getAae140 : ()Ljava/lang/String;
/*    */     //   56: aload_2
/*    */     //   57: invokevirtual getAae140 : ()Ljava/lang/String;
/*    */     //   60: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   63: ifeq -> 107
/*    */     //   66: aload_0
/*    */     //   67: invokevirtual getEae049 : ()Ljava/lang/String;
/*    */     //   70: aload_2
/*    */     //   71: invokevirtual getEae049 : ()Ljava/lang/String;
/*    */     //   74: if_acmpeq -> 105
/*    */     //   77: aload_0
/*    */     //   78: invokevirtual getEae049 : ()Ljava/lang/String;
/*    */     //   81: ifnull -> 107
/*    */     //   84: aload_2
/*    */     //   85: invokevirtual getEae049 : ()Ljava/lang/String;
/*    */     //   88: ifnull -> 107
/*    */     //   91: aload_0
/*    */     //   92: invokevirtual getEae049 : ()Ljava/lang/String;
/*    */     //   95: aload_2
/*    */     //   96: invokevirtual getEae049 : ()Ljava/lang/String;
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
/*    */     //   0	109	0	this	Lcom/insigma/siis/local/business/ruralmedmgmt/entity/Aan1Id;
/*    */     //   0	109	1	other	Ljava/lang/Object;
/*    */     //   27	82	2	castOther	Lcom/insigma/siis/local/business/ruralmedmgmt/entity/Aan1Id;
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
/* 69 */       (getAae140() == null) ? 0 : getAae140().hashCode());
/* 70 */     result = 37 * result + (
/* 71 */       (getEae049() == null) ? 0 : getEae049().hashCode());
/* 72 */     return result;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\entity\Aan1Id.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
