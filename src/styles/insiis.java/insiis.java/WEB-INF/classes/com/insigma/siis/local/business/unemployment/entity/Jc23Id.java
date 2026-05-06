/*    */ package WEB.com.insigma.siis.local.business.unemployment.entity;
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
/*    */ public class Jc23Id
/*    */   implements Serializable
/*    */ {
/*    */   private String aaa103;
/*    */   private String aaa102;
/*    */   private String aaa105;
/*    */   
/*    */   public Jc23Id() {}
/*    */   
/*    */   public Jc23Id(String aaa103, String aaa102, String aaa105) {
/* 25 */     this.aaa103 = aaa103;
/* 26 */     this.aaa102 = aaa102;
/* 27 */     this.aaa105 = aaa105;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getAaa103() {
/* 33 */     return this.aaa103;
/*    */   }
/*    */   
/*    */   public void setAaa103(String aaa103) {
/* 37 */     this.aaa103 = aaa103;
/*    */   }
/*    */   
/*    */   public String getAaa102() {
/* 41 */     return this.aaa102;
/*    */   }
/*    */   
/*    */   public void setAaa102(String aaa102) {
/* 45 */     this.aaa102 = aaa102;
/*    */   }
/*    */   
/*    */   public String getAaa105() {
/* 49 */     return this.aaa105;
/*    */   }
/*    */   
/*    */   public void setAaa105(String aaa105) {
/* 53 */     this.aaa105 = aaa105;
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
/*    */     //   14: instanceof com/insigma/siis/local/business/unemployment/entity/Jc23Id
/*    */     //   17: ifne -> 22
/*    */     //   20: iconst_0
/*    */     //   21: ireturn
/*    */     //   22: aload_1
/*    */     //   23: checkcast com/insigma/siis/local/business/unemployment/entity/Jc23Id
/*    */     //   26: astore_2
/*    */     //   27: aload_0
/*    */     //   28: invokevirtual getAaa103 : ()Ljava/lang/String;
/*    */     //   31: aload_2
/*    */     //   32: invokevirtual getAaa103 : ()Ljava/lang/String;
/*    */     //   35: if_acmpeq -> 66
/*    */     //   38: aload_0
/*    */     //   39: invokevirtual getAaa103 : ()Ljava/lang/String;
/*    */     //   42: ifnull -> 146
/*    */     //   45: aload_2
/*    */     //   46: invokevirtual getAaa103 : ()Ljava/lang/String;
/*    */     //   49: ifnull -> 146
/*    */     //   52: aload_0
/*    */     //   53: invokevirtual getAaa103 : ()Ljava/lang/String;
/*    */     //   56: aload_2
/*    */     //   57: invokevirtual getAaa103 : ()Ljava/lang/String;
/*    */     //   60: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   63: ifeq -> 146
/*    */     //   66: aload_0
/*    */     //   67: invokevirtual getAaa102 : ()Ljava/lang/String;
/*    */     //   70: aload_2
/*    */     //   71: invokevirtual getAaa102 : ()Ljava/lang/String;
/*    */     //   74: if_acmpeq -> 105
/*    */     //   77: aload_0
/*    */     //   78: invokevirtual getAaa102 : ()Ljava/lang/String;
/*    */     //   81: ifnull -> 146
/*    */     //   84: aload_2
/*    */     //   85: invokevirtual getAaa102 : ()Ljava/lang/String;
/*    */     //   88: ifnull -> 146
/*    */     //   91: aload_0
/*    */     //   92: invokevirtual getAaa102 : ()Ljava/lang/String;
/*    */     //   95: aload_2
/*    */     //   96: invokevirtual getAaa102 : ()Ljava/lang/String;
/*    */     //   99: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   102: ifeq -> 146
/*    */     //   105: aload_0
/*    */     //   106: invokevirtual getAaa105 : ()Ljava/lang/String;
/*    */     //   109: aload_2
/*    */     //   110: invokevirtual getAaa105 : ()Ljava/lang/String;
/*    */     //   113: if_acmpeq -> 144
/*    */     //   116: aload_0
/*    */     //   117: invokevirtual getAaa105 : ()Ljava/lang/String;
/*    */     //   120: ifnull -> 146
/*    */     //   123: aload_2
/*    */     //   124: invokevirtual getAaa105 : ()Ljava/lang/String;
/*    */     //   127: ifnull -> 146
/*    */     //   130: aload_0
/*    */     //   131: invokevirtual getAaa105 : ()Ljava/lang/String;
/*    */     //   134: aload_2
/*    */     //   135: invokevirtual getAaa105 : ()Ljava/lang/String;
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
/*    */     //   0	148	0	this	Lcom/insigma/siis/local/business/unemployment/entity/Jc23Id;
/*    */     //   0	148	1	other	Ljava/lang/Object;
/*    */     //   27	121	2	castOther	Lcom/insigma/siis/local/business/unemployment/entity/Jc23Id;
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
/* 83 */       (getAaa103() == null) ? 0 : getAaa103().hashCode());
/* 84 */     result = 37 * result + (
/* 85 */       (getAaa102() == null) ? 0 : getAaa102().hashCode());
/* 86 */     result = 37 * result + (
/* 87 */       (getAaa105() == null) ? 0 : getAaa105().hashCode());
/* 88 */     return result;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\entity\Jc23Id.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
