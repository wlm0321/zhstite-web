/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class VCataloglistId
/*     */   implements Serializable
/*     */ {
/*     */   private String ake001;
/*     */   private String ake002;
/*     */   private String ake003;
/*     */   private String aka063;
/*     */   private String aka020;
/*     */   private String aka021;
/*     */   private String aka065;
/*     */   private String aka022;
/*     */   private String aja006;
/*     */   private String ala011;
/*     */   private String ama011;
/*     */   private String aka070;
/*     */   
/*     */   public VCataloglistId() {}
/*     */   
/*     */   public VCataloglistId(String ake001, String ake002, String ake003, String aka063, String aka020, String aka021, String aka065, String aka070) {
/*  28 */     this.ake001 = ake001;
/*  29 */     this.ake002 = ake002;
/*  30 */     this.ake003 = ake003;
/*  31 */     this.aka063 = aka063;
/*  32 */     this.aka020 = aka020;
/*  33 */     this.aka021 = aka021;
/*  34 */     this.aka065 = aka065;
/*  35 */     this.aka070 = aka070;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAke001() {
/*  41 */     return this.ake001;
/*     */   }
/*     */   
/*     */   public void setAke001(String ake001) {
/*  45 */     this.ake001 = ake001;
/*     */   }
/*     */   
/*     */   public String getAke002() {
/*  49 */     return this.ake002;
/*     */   }
/*     */   
/*     */   public void setAke002(String ake002) {
/*  53 */     this.ake002 = ake002;
/*     */   }
/*     */   
/*     */   public String getAke003() {
/*  57 */     return this.ake003;
/*     */   }
/*     */   
/*     */   public void setAke003(String ake003) {
/*  61 */     this.ake003 = ake003;
/*     */   }
/*     */   
/*     */   public String getAka063() {
/*  65 */     return this.aka063;
/*     */   }
/*     */   
/*     */   public void setAka063(String aka063) {
/*  69 */     this.aka063 = aka063;
/*     */   }
/*     */   
/*     */   public String getAka020() {
/*  73 */     return this.aka020;
/*     */   }
/*     */   
/*     */   public void setAka020(String aka020) {
/*  77 */     this.aka020 = aka020;
/*     */   }
/*     */   
/*     */   public String getAka021() {
/*  81 */     return this.aka021;
/*     */   }
/*     */   
/*     */   public void setAka021(String aka021) {
/*  85 */     this.aka021 = aka021;
/*     */   }
/*     */   
/*     */   public String getAka065() {
/*  89 */     return this.aka065;
/*     */   }
/*     */   
/*     */   public void setAka065(String aka065) {
/*  93 */     this.aka065 = aka065;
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
/*     */     //   14: instanceof com/insigma/siis/local/business/medicalmgmt/medicalcatalogmgmt/entity/VCataloglistId
/*     */     //   17: ifne -> 22
/*     */     //   20: iconst_0
/*     */     //   21: ireturn
/*     */     //   22: aload_1
/*     */     //   23: checkcast com/insigma/siis/local/business/medicalmgmt/medicalcatalogmgmt/entity/VCataloglistId
/*     */     //   26: astore_2
/*     */     //   27: aload_0
/*     */     //   28: invokevirtual getAke001 : ()Ljava/lang/String;
/*     */     //   31: aload_2
/*     */     //   32: invokevirtual getAke001 : ()Ljava/lang/String;
/*     */     //   35: if_acmpeq -> 66
/*     */     //   38: aload_0
/*     */     //   39: invokevirtual getAke001 : ()Ljava/lang/String;
/*     */     //   42: ifnull -> 341
/*     */     //   45: aload_2
/*     */     //   46: invokevirtual getAke001 : ()Ljava/lang/String;
/*     */     //   49: ifnull -> 341
/*     */     //   52: aload_0
/*     */     //   53: invokevirtual getAke001 : ()Ljava/lang/String;
/*     */     //   56: aload_2
/*     */     //   57: invokevirtual getAke001 : ()Ljava/lang/String;
/*     */     //   60: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   63: ifeq -> 341
/*     */     //   66: aload_0
/*     */     //   67: invokevirtual getAke002 : ()Ljava/lang/String;
/*     */     //   70: aload_2
/*     */     //   71: invokevirtual getAke002 : ()Ljava/lang/String;
/*     */     //   74: if_acmpeq -> 105
/*     */     //   77: aload_0
/*     */     //   78: invokevirtual getAke002 : ()Ljava/lang/String;
/*     */     //   81: ifnull -> 341
/*     */     //   84: aload_2
/*     */     //   85: invokevirtual getAke002 : ()Ljava/lang/String;
/*     */     //   88: ifnull -> 341
/*     */     //   91: aload_0
/*     */     //   92: invokevirtual getAke002 : ()Ljava/lang/String;
/*     */     //   95: aload_2
/*     */     //   96: invokevirtual getAke002 : ()Ljava/lang/String;
/*     */     //   99: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   102: ifeq -> 341
/*     */     //   105: aload_0
/*     */     //   106: invokevirtual getAke003 : ()Ljava/lang/String;
/*     */     //   109: aload_2
/*     */     //   110: invokevirtual getAke003 : ()Ljava/lang/String;
/*     */     //   113: if_acmpeq -> 144
/*     */     //   116: aload_0
/*     */     //   117: invokevirtual getAke003 : ()Ljava/lang/String;
/*     */     //   120: ifnull -> 341
/*     */     //   123: aload_2
/*     */     //   124: invokevirtual getAke003 : ()Ljava/lang/String;
/*     */     //   127: ifnull -> 341
/*     */     //   130: aload_0
/*     */     //   131: invokevirtual getAke003 : ()Ljava/lang/String;
/*     */     //   134: aload_2
/*     */     //   135: invokevirtual getAke003 : ()Ljava/lang/String;
/*     */     //   138: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   141: ifeq -> 341
/*     */     //   144: aload_0
/*     */     //   145: invokevirtual getAka063 : ()Ljava/lang/String;
/*     */     //   148: aload_2
/*     */     //   149: invokevirtual getAka063 : ()Ljava/lang/String;
/*     */     //   152: if_acmpeq -> 183
/*     */     //   155: aload_0
/*     */     //   156: invokevirtual getAka063 : ()Ljava/lang/String;
/*     */     //   159: ifnull -> 341
/*     */     //   162: aload_2
/*     */     //   163: invokevirtual getAka063 : ()Ljava/lang/String;
/*     */     //   166: ifnull -> 341
/*     */     //   169: aload_0
/*     */     //   170: invokevirtual getAka063 : ()Ljava/lang/String;
/*     */     //   173: aload_2
/*     */     //   174: invokevirtual getAka063 : ()Ljava/lang/String;
/*     */     //   177: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   180: ifeq -> 341
/*     */     //   183: aload_0
/*     */     //   184: invokevirtual getAka020 : ()Ljava/lang/String;
/*     */     //   187: aload_2
/*     */     //   188: invokevirtual getAka020 : ()Ljava/lang/String;
/*     */     //   191: if_acmpeq -> 222
/*     */     //   194: aload_0
/*     */     //   195: invokevirtual getAka020 : ()Ljava/lang/String;
/*     */     //   198: ifnull -> 341
/*     */     //   201: aload_2
/*     */     //   202: invokevirtual getAka020 : ()Ljava/lang/String;
/*     */     //   205: ifnull -> 341
/*     */     //   208: aload_0
/*     */     //   209: invokevirtual getAka020 : ()Ljava/lang/String;
/*     */     //   212: aload_2
/*     */     //   213: invokevirtual getAka020 : ()Ljava/lang/String;
/*     */     //   216: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   219: ifeq -> 341
/*     */     //   222: aload_0
/*     */     //   223: invokevirtual getAka021 : ()Ljava/lang/String;
/*     */     //   226: aload_2
/*     */     //   227: invokevirtual getAka021 : ()Ljava/lang/String;
/*     */     //   230: if_acmpeq -> 261
/*     */     //   233: aload_0
/*     */     //   234: invokevirtual getAka021 : ()Ljava/lang/String;
/*     */     //   237: ifnull -> 341
/*     */     //   240: aload_2
/*     */     //   241: invokevirtual getAka021 : ()Ljava/lang/String;
/*     */     //   244: ifnull -> 341
/*     */     //   247: aload_0
/*     */     //   248: invokevirtual getAka021 : ()Ljava/lang/String;
/*     */     //   251: aload_2
/*     */     //   252: invokevirtual getAka021 : ()Ljava/lang/String;
/*     */     //   255: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   258: ifeq -> 341
/*     */     //   261: aload_0
/*     */     //   262: invokevirtual getAka065 : ()Ljava/lang/String;
/*     */     //   265: aload_2
/*     */     //   266: invokevirtual getAka065 : ()Ljava/lang/String;
/*     */     //   269: if_acmpeq -> 300
/*     */     //   272: aload_0
/*     */     //   273: invokevirtual getAka065 : ()Ljava/lang/String;
/*     */     //   276: ifnull -> 341
/*     */     //   279: aload_2
/*     */     //   280: invokevirtual getAka065 : ()Ljava/lang/String;
/*     */     //   283: ifnull -> 341
/*     */     //   286: aload_0
/*     */     //   287: invokevirtual getAka065 : ()Ljava/lang/String;
/*     */     //   290: aload_2
/*     */     //   291: invokevirtual getAka065 : ()Ljava/lang/String;
/*     */     //   294: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   297: ifeq -> 341
/*     */     //   300: aload_0
/*     */     //   301: invokevirtual getAka070 : ()Ljava/lang/String;
/*     */     //   304: aload_2
/*     */     //   305: invokevirtual getAka070 : ()Ljava/lang/String;
/*     */     //   308: if_acmpeq -> 339
/*     */     //   311: aload_0
/*     */     //   312: invokevirtual getAka070 : ()Ljava/lang/String;
/*     */     //   315: ifnull -> 341
/*     */     //   318: aload_2
/*     */     //   319: invokevirtual getAka070 : ()Ljava/lang/String;
/*     */     //   322: ifnull -> 341
/*     */     //   325: aload_0
/*     */     //   326: invokevirtual getAka070 : ()Ljava/lang/String;
/*     */     //   329: aload_2
/*     */     //   330: invokevirtual getAka070 : ()Ljava/lang/String;
/*     */     //   333: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   336: ifeq -> 341
/*     */     //   339: iconst_1
/*     */     //   340: ireturn
/*     */     //   341: iconst_0
/*     */     //   342: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #97	-> 0
/*     */     //   #98	-> 5
/*     */     //   #99	-> 7
/*     */     //   #100	-> 11
/*     */     //   #101	-> 13
/*     */     //   #102	-> 20
/*     */     //   #103	-> 22
/*     */     //   #105	-> 27
/*     */     //   #106	-> 38
/*     */     //   #105	-> 42
/*     */     //   #107	-> 45
/*     */     //   #108	-> 56
/*     */     //   #109	-> 66
/*     */     //   #110	-> 77
/*     */     //   #109	-> 81
/*     */     //   #111	-> 84
/*     */     //   #112	-> 91
/*     */     //   #113	-> 105
/*     */     //   #114	-> 116
/*     */     //   #113	-> 120
/*     */     //   #115	-> 123
/*     */     //   #116	-> 130
/*     */     //   #117	-> 144
/*     */     //   #118	-> 155
/*     */     //   #117	-> 159
/*     */     //   #119	-> 162
/*     */     //   #120	-> 169
/*     */     //   #121	-> 183
/*     */     //   #122	-> 194
/*     */     //   #121	-> 198
/*     */     //   #123	-> 201
/*     */     //   #124	-> 208
/*     */     //   #125	-> 222
/*     */     //   #126	-> 233
/*     */     //   #125	-> 237
/*     */     //   #127	-> 240
/*     */     //   #128	-> 247
/*     */     //   #129	-> 261
/*     */     //   #130	-> 272
/*     */     //   #129	-> 276
/*     */     //   #131	-> 279
/*     */     //   #132	-> 286
/*     */     //   #133	-> 300
/*     */     //   #134	-> 311
/*     */     //   #133	-> 315
/*     */     //   #135	-> 318
/*     */     //   #136	-> 325
/*     */     //   #105	-> 342
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	343	0	this	Lcom/insigma/siis/local/business/medicalmgmt/medicalcatalogmgmt/entity/VCataloglistId;
/*     */     //   0	343	1	other	Ljava/lang/Object;
/*     */     //   27	316	2	castOther	Lcom/insigma/siis/local/business/medicalmgmt/medicalcatalogmgmt/entity/VCataloglistId;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 140 */     int result = 17;
/*     */     
/* 142 */     result = 37 * result + (
/* 143 */       (getAke001() == null) ? 0 : getAke001().hashCode());
/* 144 */     result = 37 * result + (
/* 145 */       (getAke002() == null) ? 0 : getAke002().hashCode());
/* 146 */     result = 37 * result + (
/* 147 */       (getAke003() == null) ? 0 : getAke003().hashCode());
/* 148 */     result = 37 * result + (
/* 149 */       (getAka063() == null) ? 0 : getAka063().hashCode());
/* 150 */     result = 37 * result + (
/* 151 */       (getAka020() == null) ? 0 : getAka020().hashCode());
/* 152 */     result = 37 * result + (
/* 153 */       (getAka021() == null) ? 0 : getAka021().hashCode());
/* 154 */     result = 37 * result + (
/* 155 */       (getAka065() == null) ? 0 : getAka065().hashCode());
/* 156 */     result = 37 * result + (
/* 157 */       (getAka070() == null) ? 0 : getAka070().hashCode());
/* 158 */     return result;
/*     */   }
/*     */   
/*     */   public String getAka022() {
/* 162 */     return this.aka022;
/*     */   }
/*     */   
/*     */   public void setAka022(String aka022) {
/* 166 */     this.aka022 = aka022;
/*     */   }
/*     */   
/*     */   public String getAja006() {
/* 170 */     return this.aja006;
/*     */   }
/*     */   
/*     */   public void setAja006(String aja006) {
/* 174 */     this.aja006 = aja006;
/*     */   }
/*     */   
/*     */   public String getAla011() {
/* 178 */     return this.ala011;
/*     */   }
/*     */   
/*     */   public void setAla011(String ala011) {
/* 182 */     this.ala011 = ala011;
/*     */   }
/*     */   
/*     */   public String getAma011() {
/* 186 */     return this.ama011;
/*     */   }
/*     */   
/*     */   public void setAma011(String ama011) {
/* 190 */     this.ama011 = ama011;
/*     */   }
/*     */   
/*     */   public String getAka070() {
/* 194 */     return this.aka070;
/*     */   }
/*     */   
/*     */   public void setAka070(String aka070) {
/* 198 */     this.aka070 = aka070;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalcatalogmgmt\entity\VCataloglistId.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
