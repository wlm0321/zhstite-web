/*    */ package WEB.com.insigma.siis.local.business.injury.entity;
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
/*    */ public class Lc13Id
/*    */   implements Serializable
/*    */ {
/*    */   private Long aaz308;
/*    */   private Long aac001;
/*    */   private String aaa036;
/*    */   
/*    */   public Lc13Id() {}
/*    */   
/*    */   public Lc13Id(Long aaz308, Long aac001, String aaa036) {
/* 23 */     this.aaz308 = aaz308;
/* 24 */     this.aac001 = aac001;
/* 25 */     this.aaa036 = aaa036;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Long getAaz308() {
/* 31 */     return this.aaz308;
/*    */   }
/*    */   
/*    */   public void setAaz308(Long aaz308) {
/* 35 */     this.aaz308 = aaz308;
/*    */   }
/*    */   
/*    */   public Long getAac001() {
/* 39 */     return this.aac001;
/*    */   }
/*    */   
/*    */   public void setAac001(Long aac001) {
/* 43 */     this.aac001 = aac001;
/*    */   }
/*    */   
/*    */   public String getAaa036() {
/* 47 */     return this.aaa036;
/*    */   }
/*    */   
/*    */   public void setAaa036(String aaa036) {
/* 51 */     this.aaa036 = aaa036;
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
/*    */     //   14: instanceof com/insigma/siis/local/business/injury/entity/Lc13Id
/*    */     //   17: ifne -> 22
/*    */     //   20: iconst_0
/*    */     //   21: ireturn
/*    */     //   22: aload_1
/*    */     //   23: checkcast com/insigma/siis/local/business/injury/entity/Lc13Id
/*    */     //   26: astore_2
/*    */     //   27: aload_0
/*    */     //   28: invokevirtual getAaz308 : ()Ljava/lang/Long;
/*    */     //   31: aload_2
/*    */     //   32: invokevirtual getAaz308 : ()Ljava/lang/Long;
/*    */     //   35: if_acmpeq -> 66
/*    */     //   38: aload_0
/*    */     //   39: invokevirtual getAaz308 : ()Ljava/lang/Long;
/*    */     //   42: ifnull -> 146
/*    */     //   45: aload_2
/*    */     //   46: invokevirtual getAaz308 : ()Ljava/lang/Long;
/*    */     //   49: ifnull -> 146
/*    */     //   52: aload_0
/*    */     //   53: invokevirtual getAaz308 : ()Ljava/lang/Long;
/*    */     //   56: aload_2
/*    */     //   57: invokevirtual getAaz308 : ()Ljava/lang/Long;
/*    */     //   60: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   63: ifeq -> 146
/*    */     //   66: aload_0
/*    */     //   67: invokevirtual getAac001 : ()Ljava/lang/Long;
/*    */     //   70: aload_2
/*    */     //   71: invokevirtual getAac001 : ()Ljava/lang/Long;
/*    */     //   74: if_acmpeq -> 105
/*    */     //   77: aload_0
/*    */     //   78: invokevirtual getAac001 : ()Ljava/lang/Long;
/*    */     //   81: ifnull -> 146
/*    */     //   84: aload_2
/*    */     //   85: invokevirtual getAac001 : ()Ljava/lang/Long;
/*    */     //   88: ifnull -> 146
/*    */     //   91: aload_0
/*    */     //   92: invokevirtual getAac001 : ()Ljava/lang/Long;
/*    */     //   95: aload_2
/*    */     //   96: invokevirtual getAac001 : ()Ljava/lang/Long;
/*    */     //   99: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   102: ifeq -> 146
/*    */     //   105: aload_0
/*    */     //   106: invokevirtual getAaa036 : ()Ljava/lang/String;
/*    */     //   109: aload_2
/*    */     //   110: invokevirtual getAaa036 : ()Ljava/lang/String;
/*    */     //   113: if_acmpeq -> 144
/*    */     //   116: aload_0
/*    */     //   117: invokevirtual getAaa036 : ()Ljava/lang/String;
/*    */     //   120: ifnull -> 146
/*    */     //   123: aload_2
/*    */     //   124: invokevirtual getAaa036 : ()Ljava/lang/String;
/*    */     //   127: ifnull -> 146
/*    */     //   130: aload_0
/*    */     //   131: invokevirtual getAaa036 : ()Ljava/lang/String;
/*    */     //   134: aload_2
/*    */     //   135: invokevirtual getAaa036 : ()Ljava/lang/String;
/*    */     //   138: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   141: ifeq -> 146
/*    */     //   144: iconst_1
/*    */     //   145: ireturn
/*    */     //   146: iconst_0
/*    */     //   147: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #55	-> 0
/*    */     //   #56	-> 5
/*    */     //   #57	-> 7
/*    */     //   #58	-> 11
/*    */     //   #59	-> 13
/*    */     //   #60	-> 20
/*    */     //   #61	-> 22
/*    */     //   #63	-> 27
/*    */     //   #64	-> 38
/*    */     //   #63	-> 42
/*    */     //   #65	-> 45
/*    */     //   #66	-> 56
/*    */     //   #67	-> 66
/*    */     //   #68	-> 77
/*    */     //   #67	-> 81
/*    */     //   #69	-> 84
/*    */     //   #70	-> 91
/*    */     //   #71	-> 105
/*    */     //   #72	-> 116
/*    */     //   #71	-> 120
/*    */     //   #73	-> 123
/*    */     //   #74	-> 130
/*    */     //   #63	-> 147
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	148	0	this	Lcom/insigma/siis/local/business/injury/entity/Lc13Id;
/*    */     //   0	148	1	other	Ljava/lang/Object;
/*    */     //   27	121	2	castOther	Lcom/insigma/siis/local/business/injury/entity/Lc13Id;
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
/*    */   
/*    */   public int hashCode() {
/* 78 */     int result = 17;
/*    */     
/* 80 */     result = 37 * result + (
/* 81 */       (getAaz308() == null) ? 0 : getAaz308().hashCode());
/* 82 */     result = 37 * result + (
/* 83 */       (getAac001() == null) ? 0 : getAac001().hashCode());
/* 84 */     result = 37 * result + (
/* 85 */       (getAaa036() == null) ? 0 : getAaa036().hashCode());
/* 86 */     return result;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\entity\Lc13Id.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
