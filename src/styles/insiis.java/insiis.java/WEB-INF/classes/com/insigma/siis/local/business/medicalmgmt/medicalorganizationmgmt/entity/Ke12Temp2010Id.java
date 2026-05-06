/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity;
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
/*    */ public class Ke12Temp2010Id
/*    */   implements Serializable
/*    */ {
/*    */   private String aaz107;
/*    */   private String ake005;
/*    */   
/*    */   public Ke12Temp2010Id() {}
/*    */   
/*    */   public Ke12Temp2010Id(String aaz107, String ake005) {
/* 22 */     this.aaz107 = aaz107;
/* 23 */     this.ake005 = ake005;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getAaz107() {
/* 29 */     return this.aaz107;
/*    */   }
/*    */   
/*    */   public void setAaz107(String aaz107) {
/* 33 */     this.aaz107 = aaz107;
/*    */   }
/*    */   
/*    */   public String getAke005() {
/* 37 */     return this.ake005;
/*    */   }
/*    */   
/*    */   public void setAke005(String ake005) {
/* 41 */     this.ake005 = ake005;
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
/*    */     //   14: instanceof com/insigma/siis/local/business/medicalmgmt/medicalorganizationmgmt/entity/Ke12Temp2010Id
/*    */     //   17: ifne -> 22
/*    */     //   20: iconst_0
/*    */     //   21: ireturn
/*    */     //   22: aload_1
/*    */     //   23: checkcast com/insigma/siis/local/business/medicalmgmt/medicalorganizationmgmt/entity/Ke12Temp2010Id
/*    */     //   26: astore_2
/*    */     //   27: aload_0
/*    */     //   28: invokevirtual getAaz107 : ()Ljava/lang/String;
/*    */     //   31: aload_2
/*    */     //   32: invokevirtual getAaz107 : ()Ljava/lang/String;
/*    */     //   35: if_acmpeq -> 66
/*    */     //   38: aload_0
/*    */     //   39: invokevirtual getAaz107 : ()Ljava/lang/String;
/*    */     //   42: ifnull -> 107
/*    */     //   45: aload_2
/*    */     //   46: invokevirtual getAaz107 : ()Ljava/lang/String;
/*    */     //   49: ifnull -> 107
/*    */     //   52: aload_0
/*    */     //   53: invokevirtual getAaz107 : ()Ljava/lang/String;
/*    */     //   56: aload_2
/*    */     //   57: invokevirtual getAaz107 : ()Ljava/lang/String;
/*    */     //   60: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   63: ifeq -> 107
/*    */     //   66: aload_0
/*    */     //   67: invokevirtual getAke005 : ()Ljava/lang/String;
/*    */     //   70: aload_2
/*    */     //   71: invokevirtual getAke005 : ()Ljava/lang/String;
/*    */     //   74: if_acmpeq -> 105
/*    */     //   77: aload_0
/*    */     //   78: invokevirtual getAke005 : ()Ljava/lang/String;
/*    */     //   81: ifnull -> 107
/*    */     //   84: aload_2
/*    */     //   85: invokevirtual getAke005 : ()Ljava/lang/String;
/*    */     //   88: ifnull -> 107
/*    */     //   91: aload_0
/*    */     //   92: invokevirtual getAke005 : ()Ljava/lang/String;
/*    */     //   95: aload_2
/*    */     //   96: invokevirtual getAke005 : ()Ljava/lang/String;
/*    */     //   99: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   102: ifeq -> 107
/*    */     //   105: iconst_1
/*    */     //   106: ireturn
/*    */     //   107: iconst_0
/*    */     //   108: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #45	-> 0
/*    */     //   #46	-> 5
/*    */     //   #47	-> 7
/*    */     //   #48	-> 11
/*    */     //   #49	-> 13
/*    */     //   #50	-> 20
/*    */     //   #51	-> 22
/*    */     //   #53	-> 27
/*    */     //   #54	-> 38
/*    */     //   #53	-> 42
/*    */     //   #55	-> 45
/*    */     //   #56	-> 56
/*    */     //   #57	-> 66
/*    */     //   #58	-> 77
/*    */     //   #57	-> 81
/*    */     //   #59	-> 84
/*    */     //   #60	-> 91
/*    */     //   #53	-> 108
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	109	0	this	Lcom/insigma/siis/local/business/medicalmgmt/medicalorganizationmgmt/entity/Ke12Temp2010Id;
/*    */     //   0	109	1	other	Ljava/lang/Object;
/*    */     //   27	82	2	castOther	Lcom/insigma/siis/local/business/medicalmgmt/medicalorganizationmgmt/entity/Ke12Temp2010Id;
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
/* 64 */     int result = 17;
/*    */     
/* 66 */     result = 37 * result + (
/* 67 */       (getAaz107() == null) ? 0 : getAaz107().hashCode());
/* 68 */     result = 37 * result + (
/* 69 */       (getAke005() == null) ? 0 : getAke005().hashCode());
/* 70 */     return result;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalorganizationmgmt\entity\Ke12Temp2010Id.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
