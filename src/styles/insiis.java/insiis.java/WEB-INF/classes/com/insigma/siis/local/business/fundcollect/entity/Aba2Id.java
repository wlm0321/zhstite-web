/*    */ package WEB.com.insigma.siis.local.business.fundcollect.entity;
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
/*    */ public class Aba2Id
/*    */   implements Serializable
/*    */ {
/*    */   private Long aaz308;
/*    */   private Long aaz001;
/*    */   private String aae140;
/*    */   
/*    */   public Aba2Id() {}
/*    */   
/*    */   public Aba2Id(Long aaz308, Long aaz001, String aae140) {
/* 25 */     this.aaz308 = aaz308;
/* 26 */     this.aaz001 = aaz001;
/* 27 */     this.aae140 = aae140;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Long getAaz308() {
/* 33 */     return this.aaz308;
/*    */   }
/*    */   
/*    */   public void setAaz308(Long aaz308) {
/* 37 */     this.aaz308 = aaz308;
/*    */   }
/*    */   
/*    */   public Long getAaz001() {
/* 41 */     return this.aaz001;
/*    */   }
/*    */   
/*    */   public void setAaz001(Long aaz001) {
/* 45 */     this.aaz001 = aaz001;
/*    */   }
/*    */   
/*    */   public String getAae140() {
/* 49 */     return this.aae140;
/*    */   }
/*    */   
/*    */   public void setAae140(String aae140) {
/* 53 */     this.aae140 = aae140;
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
/*    */     //   14: instanceof com/insigma/siis/local/business/fundcollect/entity/Aba2Id
/*    */     //   17: ifne -> 22
/*    */     //   20: iconst_0
/*    */     //   21: ireturn
/*    */     //   22: aload_1
/*    */     //   23: checkcast com/insigma/siis/local/business/fundcollect/entity/Aba2Id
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
/*    */     //   67: invokevirtual getAaz001 : ()Ljava/lang/Long;
/*    */     //   70: aload_2
/*    */     //   71: invokevirtual getAaz001 : ()Ljava/lang/Long;
/*    */     //   74: if_acmpeq -> 105
/*    */     //   77: aload_0
/*    */     //   78: invokevirtual getAaz001 : ()Ljava/lang/Long;
/*    */     //   81: ifnull -> 146
/*    */     //   84: aload_2
/*    */     //   85: invokevirtual getAaz001 : ()Ljava/lang/Long;
/*    */     //   88: ifnull -> 146
/*    */     //   91: aload_0
/*    */     //   92: invokevirtual getAaz001 : ()Ljava/lang/Long;
/*    */     //   95: aload_2
/*    */     //   96: invokevirtual getAaz001 : ()Ljava/lang/Long;
/*    */     //   99: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   102: ifeq -> 146
/*    */     //   105: aload_0
/*    */     //   106: invokevirtual getAae140 : ()Ljava/lang/String;
/*    */     //   109: aload_2
/*    */     //   110: invokevirtual getAae140 : ()Ljava/lang/String;
/*    */     //   113: if_acmpeq -> 144
/*    */     //   116: aload_0
/*    */     //   117: invokevirtual getAae140 : ()Ljava/lang/String;
/*    */     //   120: ifnull -> 146
/*    */     //   123: aload_2
/*    */     //   124: invokevirtual getAae140 : ()Ljava/lang/String;
/*    */     //   127: ifnull -> 146
/*    */     //   130: aload_0
/*    */     //   131: invokevirtual getAae140 : ()Ljava/lang/String;
/*    */     //   134: aload_2
/*    */     //   135: invokevirtual getAae140 : ()Ljava/lang/String;
/*    */     //   138: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   141: ifeq -> 146
/*    */     //   144: iconst_1
/*    */     //   145: ireturn
/*    */     //   146: iconst_0
/*    */     //   147: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #57	-> 0
/*    */     //   #58	-> 5
/*    */     //   #59	-> 7
/*    */     //   #60	-> 11
/*    */     //   #61	-> 13
/*    */     //   #62	-> 20
/*    */     //   #63	-> 22
/*    */     //   #65	-> 27
/*    */     //   #66	-> 38
/*    */     //   #65	-> 42
/*    */     //   #67	-> 45
/*    */     //   #68	-> 56
/*    */     //   #69	-> 66
/*    */     //   #70	-> 77
/*    */     //   #69	-> 81
/*    */     //   #71	-> 84
/*    */     //   #72	-> 91
/*    */     //   #73	-> 105
/*    */     //   #74	-> 116
/*    */     //   #73	-> 120
/*    */     //   #75	-> 123
/*    */     //   #76	-> 130
/*    */     //   #65	-> 147
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	148	0	this	Lcom/insigma/siis/local/business/fundcollect/entity/Aba2Id;
/*    */     //   0	148	1	other	Ljava/lang/Object;
/*    */     //   27	121	2	castOther	Lcom/insigma/siis/local/business/fundcollect/entity/Aba2Id;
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
/* 80 */     int result = 17;
/*    */     
/* 82 */     result = 37 * result + (
/* 83 */       (getAaz308() == null) ? 0 : getAaz308().hashCode());
/* 84 */     result = 37 * result + (
/* 85 */       (getAaz001() == null) ? 0 : getAaz001().hashCode());
/* 86 */     result = 37 * result + (
/* 87 */       (getAae140() == null) ? 0 : getAae140().hashCode());
/* 88 */     return result;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\entity\Aba2Id.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
