/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class IdCardManageBS
/*     */   extends BSSupport
/*     */ {
/*  15 */   final int[] Weight = new int[] { 7, 9, 10, 5, 8, 4, 2, 1, 6, 3, 7, 9, 10, 5, 8, 4, 2, 1 };
/*  16 */   final String[] Verifycode = new String[] { "1", "0", "X", "9", "8", "7", "6", "5", "4", "3", "2" };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkIdCard(String idCard) {
/*  24 */     String newIdCard = idCard;
/*  25 */     if (idCard.length() == 15) {
/*  26 */       newIdCard = proIdCard15to18(idCard);
/*     */     }
/*  28 */     if (idCard.length() == 17) {
/*  29 */       idCard = String.valueOf(idCard.substring(0, 6)) + idCard.substring(8, idCard.length());
/*  30 */       newIdCard = proIdCard15to18(idCard);
/*     */     } 
/*  32 */     if (newIdCard.length() != 18) {
/*  33 */       return "Error";
/*     */     }
/*  35 */     String verify = newIdCard.substring(17, 18);
/*  36 */     if (verify.equals(getVerify(newIdCard))) {
/*  37 */       return newIdCard;
/*     */     }
/*     */     
/*  40 */     return "Error";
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
/*     */   public char getSexFromIdCard(String idCard) {
/*  53 */     if (idCard.length() == 15) {
/*  54 */       idCard = proIdCard15to18(idCard);
/*     */     }
/*  56 */     int a = Integer.parseInt(idCard.substring(16, 17));
/*  57 */     if (a % 2 == 0) {
/*  58 */       return '2';
/*     */     }
/*     */     
/*  61 */     return '1';
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBirthdayFromIdCard(String idCard) {
/*  71 */     if (idCard.length() == 15) {
/*  72 */       idCard = proIdCard15to18(idCard);
/*     */     }
/*  74 */     String birthday = idCard.substring(6, 14);
/*  75 */     return String.valueOf(birthday.substring(0, 4)) + "-" + birthday.substring(4, 6) + "-" + birthday.substring(6, 8);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String proIdCard15to18(String idCard) {
/*  84 */     int s = 0;
/*     */     
/*  86 */     String newidCard = idCard;
/*  87 */     newidCard = String.valueOf(newidCard.substring(0, 6)) + "19" + newidCard.substring(6, idCard.length());
/*  88 */     for (int i = 0; i < newidCard.length(); i++) {
/*  89 */       int j = Integer.parseInt(newidCard.substring(i, i + 1)) * this.Weight[i];
/*  90 */       s += j;
/*     */     } 
/*  92 */     s %= 11;
/*  93 */     newidCard = String.valueOf(newidCard) + this.Verifycode[s];
/*  94 */     return newidCard;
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
/*     */   public boolean checkAge(String aac004, String aac006_str) throws AppException {
/* 106 */     String aac006 = null;
/* 107 */     if (aac006_str.length() == 8) {
/* 108 */       aac006 = aac006_str.substring(0, 6);
/*     */     } else {
/* 110 */       aac006 = String.valueOf(aac006_str.substring(0, 4)) + aac006_str.substring(5, 7);
/*     */     } 
/*     */     
/* 113 */     Long birthday = Long.valueOf(Long.parseLong(aac006.substring(0, 6)));
/* 114 */     Long nowdate = DateUtil.sysDateToNum();
/* 115 */     Long nowdate1 = Long.valueOf(Long.parseLong(nowdate.toString().substring(0, 6)));
/* 116 */     int months = DateUtil.monthsBetween_L(nowdate1, birthday);
/* 117 */     if ("1".equalsIgnoreCase(aac004) && months >= 600)
/* 118 */       return true; 
/* 119 */     if ("2".equalsIgnoreCase(aac004) && months >= 480) {
/* 120 */       return true;
/*     */     }
/* 122 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String getVerify(String idCard) {
/* 132 */     int[] ai = new int[18];
/* 133 */     int remaining = 0;
/* 134 */     if (idCard.length() == 18) {
/* 135 */       idCard = idCard.substring(0, 17);
/*     */     }
/* 137 */     if (idCard.length() == 17) {
/* 138 */       int sum = 0; int i;
/* 139 */       for (i = 0; i < 17; i++) {
/* 140 */         String k = idCard.substring(i, i + 1);
/* 141 */         ai[i] = Integer.parseInt(k);
/*     */       } 
/* 143 */       for (i = 0; i < 17; i++) {
/* 144 */         sum += this.Weight[i] * ai[i];
/*     */       }
/* 146 */       remaining = sum % 11;
/*     */     } 
/* 148 */     return (remaining == 2) ? "X" : String.valueOf(this.Verifycode[remaining]);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\IdCardManageBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
