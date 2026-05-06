/*     */ package WEB.com.insigma.siis.local.util;
/*     */ 
/*     */ import java.util.Date;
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
/*     */ public class CompareUtil
/*     */ {
/*     */   public static boolean compareString(String str1, String str2) {
/*  17 */     boolean r = true;
/*  18 */     if ((str1 == null || str1.equals("")) && str2 != null && !str2.equals("")) {
/*  19 */       r = false;
/*  20 */     } else if (str1 != null && !str1.equals("") && (str2 == null || str2.equals(""))) {
/*  21 */       r = false;
/*  22 */     } else if (str1 != null && str2 != null && 
/*  23 */       !str1.equals(str2)) {
/*  24 */       r = false;
/*     */     } 
/*     */     
/*  27 */     return r;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean compareLong(Long a, Long b) {
/*  37 */     boolean r = true;
/*  38 */     if (a == null && b != null) {
/*  39 */       r = false;
/*  40 */     } else if (a != null && b == null) {
/*  41 */       r = false;
/*  42 */     } else if (a != null && b != null && 
/*  43 */       a.longValue() != b.longValue()) {
/*  44 */       r = false;
/*     */     } 
/*     */     
/*  47 */     return r;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean compareInteger(Integer a, Integer b) {
/*  57 */     boolean r = true;
/*  58 */     if (a == null && b != null) {
/*  59 */       r = false;
/*  60 */     } else if (a != null && b == null) {
/*  61 */       r = false;
/*  62 */     } else if (a != null && b != null && 
/*  63 */       a.intValue() != b.intValue()) {
/*  64 */       r = false;
/*     */     } 
/*     */     
/*  67 */     return r;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean compareShort(Short a, Short b) {
/*  77 */     boolean r = true;
/*  78 */     if (a == null && b != null) {
/*  79 */       r = false;
/*  80 */     } else if (a != null && b == null) {
/*  81 */       r = false;
/*  82 */     } else if (a != null && b != null && 
/*  83 */       a.intValue() != b.intValue()) {
/*  84 */       r = false;
/*     */     } 
/*     */     
/*  87 */     return r;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean compareFloat(Float a, Float b) {
/*  97 */     boolean r = true;
/*  98 */     if (a == null && b != null) {
/*  99 */       r = false;
/* 100 */     } else if (a != null && b == null) {
/* 101 */       r = false;
/* 102 */     } else if (a != null && b != null && 
/* 103 */       a.floatValue() != b.floatValue()) {
/* 104 */       r = false;
/*     */     } 
/*     */     
/* 107 */     return r;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean compareDouble(Double a, Double b) {
/* 117 */     boolean r = true;
/* 118 */     if (a == null && b != null) {
/* 119 */       r = false;
/* 120 */     } else if (a != null && b == null) {
/* 121 */       r = false;
/* 122 */     } else if (a != null && b != null && 
/* 123 */       a.doubleValue() != b.doubleValue()) {
/* 124 */       r = false;
/*     */     } 
/*     */     
/* 127 */     return r;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean compareDate(Date a, Date b) {
/* 137 */     boolean r = true;
/* 138 */     if (a == null && b != null) {
/* 139 */       r = false;
/* 140 */     } else if (a != null && b == null) {
/* 141 */       r = false;
/* 142 */     } else if (a != null && b != null && 
/* 143 */       a.getTime() != b.getTime()) {
/* 144 */       r = false;
/*     */     } 
/*     */     
/* 147 */     return r;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isBasicClass(Class<String> cls) {
/* 158 */     if (cls == String.class)
/* 159 */       return true; 
/* 160 */     if (cls == Integer.class || cls == int.class)
/* 161 */       return true; 
/* 162 */     if (cls == Short.class || cls == short.class)
/* 163 */       return true; 
/* 164 */     if (cls == Float.class || cls == float.class)
/* 165 */       return true; 
/* 166 */     if (cls == Double.class || cls == double.class)
/* 167 */       return true; 
/* 168 */     if (cls == Long.class || cls == long.class)
/* 169 */       return true; 
/* 170 */     if (cls == Date.class) {
/* 171 */       return true;
/*     */     }
/*     */     
/* 174 */     return false;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\loca\\util\CompareUtil.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
