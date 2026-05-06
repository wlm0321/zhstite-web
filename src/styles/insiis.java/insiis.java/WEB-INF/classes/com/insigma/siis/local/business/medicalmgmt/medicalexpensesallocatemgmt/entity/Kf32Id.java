/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Kf32Id
/*     */   implements Serializable
/*     */ {
/*     */   private Long aaz271;
/*     */   private Long aaz272;
/*     */   private Double aae282;
/*     */   private String aaa157;
/*     */   
/*     */   public Kf32Id() {}
/*     */   
/*     */   public Kf32Id(Long aaz271, Long aaz272, Double aae282, String aaa157) {
/*  27 */     this.aaz271 = aaz271;
/*  28 */     this.aaz272 = aaz272;
/*  29 */     this.aae282 = aae282;
/*  30 */     this.aaa157 = aaa157;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getAaz271() {
/*  36 */     return this.aaz271;
/*     */   }
/*     */   
/*     */   public void setAaz271(Long aaz271) {
/*  40 */     this.aaz271 = aaz271;
/*     */   }
/*     */   
/*     */   public Long getAaz272() {
/*  44 */     return this.aaz272;
/*     */   }
/*     */   
/*     */   public void setAaz272(Long aaz272) {
/*  48 */     this.aaz272 = aaz272;
/*     */   }
/*     */   
/*     */   public Double getAae282() {
/*  52 */     return this.aae282;
/*     */   }
/*     */   
/*     */   public void setAae282(Double aae282) {
/*  56 */     this.aae282 = aae282;
/*     */   }
/*     */   
/*     */   public String getAaa157() {
/*  60 */     return this.aaa157;
/*     */   }
/*     */   
/*     */   public void setAaa157(String aaa157) {
/*  64 */     this.aaa157 = aaa157;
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
/*     */     //   14: instanceof com/insigma/siis/local/business/medicalmgmt/medicalexpensesallocatemgmt/entity/Kf32Id
/*     */     //   17: ifne -> 22
/*     */     //   20: iconst_0
/*     */     //   21: ireturn
/*     */     //   22: aload_1
/*     */     //   23: checkcast com/insigma/siis/local/business/medicalmgmt/medicalexpensesallocatemgmt/entity/Kf32Id
/*     */     //   26: astore_2
/*     */     //   27: aload_0
/*     */     //   28: invokevirtual getAaz271 : ()Ljava/lang/Long;
/*     */     //   31: aload_2
/*     */     //   32: invokevirtual getAaz271 : ()Ljava/lang/Long;
/*     */     //   35: if_acmpeq -> 66
/*     */     //   38: aload_0
/*     */     //   39: invokevirtual getAaz271 : ()Ljava/lang/Long;
/*     */     //   42: ifnull -> 185
/*     */     //   45: aload_2
/*     */     //   46: invokevirtual getAaz271 : ()Ljava/lang/Long;
/*     */     //   49: ifnull -> 185
/*     */     //   52: aload_0
/*     */     //   53: invokevirtual getAaz271 : ()Ljava/lang/Long;
/*     */     //   56: aload_2
/*     */     //   57: invokevirtual getAaz271 : ()Ljava/lang/Long;
/*     */     //   60: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   63: ifeq -> 185
/*     */     //   66: aload_0
/*     */     //   67: invokevirtual getAaz272 : ()Ljava/lang/Long;
/*     */     //   70: aload_2
/*     */     //   71: invokevirtual getAaz272 : ()Ljava/lang/Long;
/*     */     //   74: if_acmpeq -> 105
/*     */     //   77: aload_0
/*     */     //   78: invokevirtual getAaz272 : ()Ljava/lang/Long;
/*     */     //   81: ifnull -> 185
/*     */     //   84: aload_2
/*     */     //   85: invokevirtual getAaz272 : ()Ljava/lang/Long;
/*     */     //   88: ifnull -> 185
/*     */     //   91: aload_0
/*     */     //   92: invokevirtual getAaz272 : ()Ljava/lang/Long;
/*     */     //   95: aload_2
/*     */     //   96: invokevirtual getAaz272 : ()Ljava/lang/Long;
/*     */     //   99: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   102: ifeq -> 185
/*     */     //   105: aload_0
/*     */     //   106: invokevirtual getAae282 : ()Ljava/lang/Double;
/*     */     //   109: aload_2
/*     */     //   110: invokevirtual getAae282 : ()Ljava/lang/Double;
/*     */     //   113: if_acmpeq -> 144
/*     */     //   116: aload_0
/*     */     //   117: invokevirtual getAae282 : ()Ljava/lang/Double;
/*     */     //   120: ifnull -> 185
/*     */     //   123: aload_2
/*     */     //   124: invokevirtual getAae282 : ()Ljava/lang/Double;
/*     */     //   127: ifnull -> 185
/*     */     //   130: aload_0
/*     */     //   131: invokevirtual getAae282 : ()Ljava/lang/Double;
/*     */     //   134: aload_2
/*     */     //   135: invokevirtual getAae282 : ()Ljava/lang/Double;
/*     */     //   138: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   141: ifeq -> 185
/*     */     //   144: aload_0
/*     */     //   145: invokevirtual getAaa157 : ()Ljava/lang/String;
/*     */     //   148: aload_2
/*     */     //   149: invokevirtual getAaa157 : ()Ljava/lang/String;
/*     */     //   152: if_acmpeq -> 183
/*     */     //   155: aload_0
/*     */     //   156: invokevirtual getAaa157 : ()Ljava/lang/String;
/*     */     //   159: ifnull -> 185
/*     */     //   162: aload_2
/*     */     //   163: invokevirtual getAaa157 : ()Ljava/lang/String;
/*     */     //   166: ifnull -> 185
/*     */     //   169: aload_0
/*     */     //   170: invokevirtual getAaa157 : ()Ljava/lang/String;
/*     */     //   173: aload_2
/*     */     //   174: invokevirtual getAaa157 : ()Ljava/lang/String;
/*     */     //   177: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   180: ifeq -> 185
/*     */     //   183: iconst_1
/*     */     //   184: ireturn
/*     */     //   185: iconst_0
/*     */     //   186: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #68	-> 0
/*     */     //   #69	-> 5
/*     */     //   #70	-> 7
/*     */     //   #71	-> 11
/*     */     //   #72	-> 13
/*     */     //   #73	-> 20
/*     */     //   #74	-> 22
/*     */     //   #76	-> 27
/*     */     //   #77	-> 38
/*     */     //   #76	-> 42
/*     */     //   #78	-> 45
/*     */     //   #79	-> 56
/*     */     //   #80	-> 66
/*     */     //   #81	-> 77
/*     */     //   #80	-> 81
/*     */     //   #82	-> 84
/*     */     //   #83	-> 91
/*     */     //   #84	-> 105
/*     */     //   #85	-> 116
/*     */     //   #84	-> 120
/*     */     //   #86	-> 123
/*     */     //   #87	-> 130
/*     */     //   #88	-> 144
/*     */     //   #89	-> 155
/*     */     //   #88	-> 159
/*     */     //   #90	-> 162
/*     */     //   #91	-> 169
/*     */     //   #76	-> 186
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	187	0	this	Lcom/insigma/siis/local/business/medicalmgmt/medicalexpensesallocatemgmt/entity/Kf32Id;
/*     */     //   0	187	1	other	Ljava/lang/Object;
/*     */     //   27	160	2	castOther	Lcom/insigma/siis/local/business/medicalmgmt/medicalexpensesallocatemgmt/entity/Kf32Id;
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
/*  95 */     int result = 17;
/*     */     
/*  97 */     result = 37 * result + (
/*  98 */       (getAaz271() == null) ? 0 : getAaz271().hashCode());
/*  99 */     result = 37 * result + (
/* 100 */       (getAaz272() == null) ? 0 : getAaz272().hashCode());
/* 101 */     result = 37 * result + (
/* 102 */       (getAae282() == null) ? 0 : getAae282().hashCode());
/* 103 */     result = 37 * result + (
/* 104 */       (getAaa157() == null) ? 0 : getAaa157().hashCode());
/* 105 */     return result;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpensesallocatemgmt\entity\Kf32Id.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
