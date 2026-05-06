/*    */ package WEB.com.insigma.siis.local.business.finance.entity;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Adf8Id
/*    */   implements Serializable
/*    */ {
/*    */   private Long ezd001;
/*    */   private Long ead001;
/*    */   
/*    */   public Adf8Id() {}
/*    */   
/*    */   public Adf8Id(Long ezd001, Long ead001) {
/* 19 */     this.ead001 = ead001;
/* 20 */     this.ezd001 = ezd001;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long getEzd001() {
/* 27 */     return this.ezd001;
/*    */   }
/*    */   
/*    */   public void setEzd001(Long ezd001) {
/* 31 */     this.ezd001 = ezd001;
/*    */   }
/*    */   
/*    */   public Long getEad001() {
/* 35 */     return this.ead001;
/*    */   }
/*    */   
/*    */   public void setEad001(Long ead001) {
/* 39 */     this.ead001 = ead001;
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
/*    */     //   14: instanceof com/insigma/siis/local/business/finance/entity/Adf8Id
/*    */     //   17: ifne -> 22
/*    */     //   20: iconst_0
/*    */     //   21: ireturn
/*    */     //   22: aload_1
/*    */     //   23: checkcast com/insigma/siis/local/business/finance/entity/Adf8Id
/*    */     //   26: astore_2
/*    */     //   27: aload_0
/*    */     //   28: invokevirtual getEzd001 : ()Ljava/lang/Long;
/*    */     //   31: aload_2
/*    */     //   32: invokevirtual getEzd001 : ()Ljava/lang/Long;
/*    */     //   35: if_acmpeq -> 66
/*    */     //   38: aload_0
/*    */     //   39: invokevirtual getEzd001 : ()Ljava/lang/Long;
/*    */     //   42: ifnull -> 107
/*    */     //   45: aload_2
/*    */     //   46: invokevirtual getEzd001 : ()Ljava/lang/Long;
/*    */     //   49: ifnull -> 107
/*    */     //   52: aload_0
/*    */     //   53: invokevirtual getEzd001 : ()Ljava/lang/Long;
/*    */     //   56: aload_2
/*    */     //   57: invokevirtual getEzd001 : ()Ljava/lang/Long;
/*    */     //   60: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   63: ifeq -> 107
/*    */     //   66: aload_0
/*    */     //   67: invokevirtual getEad001 : ()Ljava/lang/Long;
/*    */     //   70: aload_2
/*    */     //   71: invokevirtual getEad001 : ()Ljava/lang/Long;
/*    */     //   74: if_acmpeq -> 105
/*    */     //   77: aload_0
/*    */     //   78: invokevirtual getEad001 : ()Ljava/lang/Long;
/*    */     //   81: ifnull -> 107
/*    */     //   84: aload_2
/*    */     //   85: invokevirtual getEad001 : ()Ljava/lang/Long;
/*    */     //   88: ifnull -> 107
/*    */     //   91: aload_0
/*    */     //   92: invokevirtual getEad001 : ()Ljava/lang/Long;
/*    */     //   95: aload_2
/*    */     //   96: invokevirtual getEad001 : ()Ljava/lang/Long;
/*    */     //   99: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   102: ifeq -> 107
/*    */     //   105: iconst_1
/*    */     //   106: ireturn
/*    */     //   107: iconst_0
/*    */     //   108: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #43	-> 0
/*    */     //   #44	-> 5
/*    */     //   #45	-> 7
/*    */     //   #46	-> 11
/*    */     //   #47	-> 13
/*    */     //   #48	-> 20
/*    */     //   #49	-> 22
/*    */     //   #51	-> 27
/*    */     //   #52	-> 38
/*    */     //   #51	-> 42
/*    */     //   #53	-> 45
/*    */     //   #54	-> 56
/*    */     //   #55	-> 66
/*    */     //   #56	-> 77
/*    */     //   #55	-> 81
/*    */     //   #57	-> 84
/*    */     //   #58	-> 91
/*    */     //   #51	-> 108
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	109	0	this	Lcom/insigma/siis/local/business/finance/entity/Adf8Id;
/*    */     //   0	109	1	other	Ljava/lang/Object;
/*    */     //   27	82	2	castOther	Lcom/insigma/siis/local/business/finance/entity/Adf8Id;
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
/* 62 */     int result = 17;
/*    */     
/* 64 */     result = 37 * result + (
/* 65 */       (getEzd001() == null) ? 0 : getEzd001().hashCode());
/* 66 */     result = 37 * result + (
/* 67 */       (getEad001() == null) ? 0 : getEad001().hashCode());
/* 68 */     return result;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\entity\Adf8Id.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
