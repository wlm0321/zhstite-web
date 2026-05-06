/*    */ package WEB.com.insigma.siis.local.business.oldage.entity;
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
/*    */ public class Ic13Id
/*    */   implements Serializable
/*    */ {
/*    */   private Long aac001;
/*    */   private Long aae001;
/*    */   
/*    */   public Ic13Id() {}
/*    */   
/*    */   public Ic13Id(Long aac001, Long aae001) {
/* 23 */     this.aac001 = aac001;
/* 24 */     this.aae001 = aae001;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Long getAac001() {
/* 30 */     return this.aac001;
/*    */   }
/*    */   
/*    */   public void setAac001(Long aac001) {
/* 34 */     this.aac001 = aac001;
/*    */   }
/*    */   
/*    */   public Long getAae001() {
/* 38 */     return this.aae001;
/*    */   }
/*    */   
/*    */   public void setAae001(Long aae001) {
/* 42 */     this.aae001 = aae001;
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
/*    */     //   14: instanceof com/insigma/siis/local/business/oldage/entity/Ic13Id
/*    */     //   17: ifne -> 22
/*    */     //   20: iconst_0
/*    */     //   21: ireturn
/*    */     //   22: aload_1
/*    */     //   23: checkcast com/insigma/siis/local/business/oldage/entity/Ic13Id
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
/*    */     //   67: invokevirtual getAae001 : ()Ljava/lang/Long;
/*    */     //   70: aload_2
/*    */     //   71: invokevirtual getAae001 : ()Ljava/lang/Long;
/*    */     //   74: if_acmpeq -> 105
/*    */     //   77: aload_0
/*    */     //   78: invokevirtual getAae001 : ()Ljava/lang/Long;
/*    */     //   81: ifnull -> 107
/*    */     //   84: aload_2
/*    */     //   85: invokevirtual getAae001 : ()Ljava/lang/Long;
/*    */     //   88: ifnull -> 107
/*    */     //   91: aload_0
/*    */     //   92: invokevirtual getAae001 : ()Ljava/lang/Long;
/*    */     //   95: aload_2
/*    */     //   96: invokevirtual getAae001 : ()Ljava/lang/Long;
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
/*    */     //   0	109	0	this	Lcom/insigma/siis/local/business/oldage/entity/Ic13Id;
/*    */     //   0	109	1	other	Ljava/lang/Object;
/*    */     //   27	82	2	castOther	Lcom/insigma/siis/local/business/oldage/entity/Ic13Id;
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
/* 68 */       (getAac001() == null) ? 0 : getAac001().hashCode());
/* 69 */     result = 37 * result + (
/* 70 */       (getAae001() == null) ? 0 : getAae001().hashCode());
/* 71 */     return result;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\entity\Ic13Id.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
