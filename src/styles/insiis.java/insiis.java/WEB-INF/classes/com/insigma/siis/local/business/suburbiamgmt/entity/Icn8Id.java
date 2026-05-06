/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.entity;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Icn8Id
/*     */   implements Serializable
/*     */ {
/*     */   private Long aac001;
/*     */   private Long aae007;
/*     */   private Long aae008;
/*     */   private String enc001;
/*     */   
/*     */   public Icn8Id() {}
/*     */   
/*     */   public Icn8Id(Long aac001, Long aae007, Long aae008, String enc001) {
/*  24 */     this.aac001 = aac001;
/*  25 */     this.aae007 = aae007;
/*  26 */     this.aae008 = aae008;
/*  27 */     this.enc001 = enc001;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getAac001() {
/*  33 */     return this.aac001;
/*     */   }
/*     */   
/*     */   public void setAac001(Long aac001) {
/*  37 */     this.aac001 = aac001;
/*     */   }
/*     */   
/*     */   public Long getAae007() {
/*  41 */     return this.aae007;
/*     */   }
/*     */   
/*     */   public void setAae007(Long aae007) {
/*  45 */     this.aae007 = aae007;
/*     */   }
/*     */   
/*     */   public Long getAae008() {
/*  49 */     return this.aae008;
/*     */   }
/*     */   
/*     */   public void setAae008(Long aae008) {
/*  53 */     this.aae008 = aae008;
/*     */   }
/*     */   
/*     */   public String getEnc001() {
/*  57 */     return this.enc001;
/*     */   }
/*     */   
/*     */   public void setEnc001(String enc001) {
/*  61 */     this.enc001 = enc001;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object other) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: if_acmpne -> 7
/*     */     //   5: iconst_1
/*     */     //   6: ireturn
/*     */     //   7: aload_1
/*     */     //   8: ifnonnull -> 13
/*     */     //   11: iconst_0
/*     */     //   12: ireturn
/*     */     //   13: aload_1
/*     */     //   14: instanceof com/insigma/siis/local/business/suburbiamgmt/entity/Icn8Id
/*     */     //   17: ifne -> 22
/*     */     //   20: iconst_0
/*     */     //   21: ireturn
/*     */     //   22: aload_1
/*     */     //   23: checkcast com/insigma/siis/local/business/suburbiamgmt/entity/Icn8Id
/*     */     //   26: astore_2
/*     */     //   27: aload_0
/*     */     //   28: invokevirtual getAac001 : ()Ljava/lang/Long;
/*     */     //   31: aload_2
/*     */     //   32: invokevirtual getAac001 : ()Ljava/lang/Long;
/*     */     //   35: if_acmpeq -> 66
/*     */     //   38: aload_0
/*     */     //   39: invokevirtual getAac001 : ()Ljava/lang/Long;
/*     */     //   42: ifnull -> 185
/*     */     //   45: aload_2
/*     */     //   46: invokevirtual getAac001 : ()Ljava/lang/Long;
/*     */     //   49: ifnull -> 185
/*     */     //   52: aload_0
/*     */     //   53: invokevirtual getAac001 : ()Ljava/lang/Long;
/*     */     //   56: aload_2
/*     */     //   57: invokevirtual getAac001 : ()Ljava/lang/Long;
/*     */     //   60: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   63: ifeq -> 185
/*     */     //   66: aload_0
/*     */     //   67: invokevirtual getAae007 : ()Ljava/lang/Long;
/*     */     //   70: aload_2
/*     */     //   71: invokevirtual getAae007 : ()Ljava/lang/Long;
/*     */     //   74: if_acmpeq -> 105
/*     */     //   77: aload_0
/*     */     //   78: invokevirtual getAae007 : ()Ljava/lang/Long;
/*     */     //   81: ifnull -> 185
/*     */     //   84: aload_2
/*     */     //   85: invokevirtual getAae007 : ()Ljava/lang/Long;
/*     */     //   88: ifnull -> 185
/*     */     //   91: aload_0
/*     */     //   92: invokevirtual getAae007 : ()Ljava/lang/Long;
/*     */     //   95: aload_2
/*     */     //   96: invokevirtual getAae007 : ()Ljava/lang/Long;
/*     */     //   99: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   102: ifeq -> 185
/*     */     //   105: aload_0
/*     */     //   106: invokevirtual getAae008 : ()Ljava/lang/Long;
/*     */     //   109: aload_2
/*     */     //   110: invokevirtual getAae008 : ()Ljava/lang/Long;
/*     */     //   113: if_acmpeq -> 144
/*     */     //   116: aload_0
/*     */     //   117: invokevirtual getAae008 : ()Ljava/lang/Long;
/*     */     //   120: ifnull -> 185
/*     */     //   123: aload_2
/*     */     //   124: invokevirtual getAae008 : ()Ljava/lang/Long;
/*     */     //   127: ifnull -> 185
/*     */     //   130: aload_0
/*     */     //   131: invokevirtual getAae008 : ()Ljava/lang/Long;
/*     */     //   134: aload_2
/*     */     //   135: invokevirtual getAae008 : ()Ljava/lang/Long;
/*     */     //   138: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   141: ifeq -> 185
/*     */     //   144: aload_0
/*     */     //   145: invokevirtual getEnc001 : ()Ljava/lang/String;
/*     */     //   148: aload_2
/*     */     //   149: invokevirtual getEnc001 : ()Ljava/lang/String;
/*     */     //   152: if_acmpeq -> 183
/*     */     //   155: aload_0
/*     */     //   156: invokevirtual getEnc001 : ()Ljava/lang/String;
/*     */     //   159: ifnull -> 185
/*     */     //   162: aload_2
/*     */     //   163: invokevirtual getEnc001 : ()Ljava/lang/String;
/*     */     //   166: ifnull -> 185
/*     */     //   169: aload_0
/*     */     //   170: invokevirtual getEnc001 : ()Ljava/lang/String;
/*     */     //   173: aload_2
/*     */     //   174: invokevirtual getEnc001 : ()Ljava/lang/String;
/*     */     //   177: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   180: ifeq -> 185
/*     */     //   183: iconst_1
/*     */     //   184: ireturn
/*     */     //   185: iconst_0
/*     */     //   186: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #65	-> 0
/*     */     //   #66	-> 5
/*     */     //   #67	-> 7
/*     */     //   #68	-> 11
/*     */     //   #69	-> 13
/*     */     //   #70	-> 20
/*     */     //   #71	-> 22
/*     */     //   #73	-> 27
/*     */     //   #74	-> 38
/*     */     //   #73	-> 42
/*     */     //   #75	-> 45
/*     */     //   #76	-> 56
/*     */     //   #77	-> 66
/*     */     //   #78	-> 77
/*     */     //   #77	-> 81
/*     */     //   #79	-> 84
/*     */     //   #80	-> 91
/*     */     //   #81	-> 105
/*     */     //   #82	-> 116
/*     */     //   #81	-> 120
/*     */     //   #83	-> 123
/*     */     //   #84	-> 130
/*     */     //   #85	-> 144
/*     */     //   #86	-> 155
/*     */     //   #85	-> 159
/*     */     //   #87	-> 162
/*     */     //   #88	-> 169
/*     */     //   #73	-> 186
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	187	0	this	Lcom/insigma/siis/local/business/suburbiamgmt/entity/Icn8Id;
/*     */     //   0	187	1	other	Ljava/lang/Object;
/*     */     //   27	160	2	castOther	Lcom/insigma/siis/local/business/suburbiamgmt/entity/Icn8Id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  92 */     int result = 17;
/*     */     
/*  94 */     result = 37 * result + (
/*  95 */       (getAac001() == null) ? 0 : getAac001().hashCode());
/*  96 */     result = 37 * result + (
/*  97 */       (getAae007() == null) ? 0 : getAae007().hashCode());
/*  98 */     result = 37 * result + (
/*  99 */       (getAae008() == null) ? 0 : getAae008().hashCode());
/* 100 */     result = 37 * result + (
/* 101 */       (getEnc001() == null) ? 0 : getEnc001().hashCode());
/* 102 */     return result;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\entity\Icn8Id.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
