/*     */ package WEB.com.insigma.siis.local.util;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.siis.local.util.CopyEventBean;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.beans.BeanInfo;
/*     */ import java.beans.Introspector;
/*     */ import java.beans.PropertyDescriptor;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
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
/*     */ public class CopyIgnoreProperty
/*     */   extends CopyEventBean
/*     */ {
/*     */   public static void copyHashMap(HashMap fromHashMap, Object toObj) throws AppException {
/*  49 */     BeanInfo toBeanInfo = null;
/*  50 */     Integer hashMapSize = Integer.valueOf(fromHashMap.keySet().size());
/*     */     try {
/*  52 */       toBeanInfo = Introspector.getBeanInfo(toObj.getClass(), Object.class);
/*  53 */       PropertyDescriptor[] toProperties = toBeanInfo.getPropertyDescriptors(); byte b; int i; PropertyDescriptor[] arrayOfPropertyDescriptor1;
/*  54 */       for (i = (arrayOfPropertyDescriptor1 = toProperties).length, b = 0; b < i; ) { PropertyDescriptor toPropertie = arrayOfPropertyDescriptor1[b];
/*     */         
/*  56 */         Integer toPropertieSize = Integer.valueOf(0);
/*  57 */         String Property = toPropertie.getName();
/*  58 */         Object fromValue = fromHashMap.get(Property);
/*  59 */         if (fromValue != null && !fromValue.toString().equalsIgnoreCase("")) {
/*  60 */           if (hashMapSize.toString().equals(toPropertieSize.toString())) {
/*     */             return;
/*     */           }
/*  63 */           toPropertieSize = Integer.valueOf(toPropertieSize.intValue() + 1);
/*  64 */           if (toPropertie.getPropertyType() == Long.class || toPropertie.getPropertyType() == long.class) {
/*     */ 
/*     */             
/*  67 */             if (fromValue.toString().indexOf("-") > 0) {
/*     */               
/*  69 */               toPropertie.getWriteMethod().invoke(toObj, new Object[] { DateUtil.strDateToNum(fromValue.toString().substring(0, 10)) });
/*     */             
/*     */             }
/*  72 */             else if (fromValue.getClass() == Date.class) {
/*     */               
/*  74 */               toPropertie.getWriteMethod().invoke(toObj, new Object[] { DateUtil.strDateToNum(DateUtil.formatDate((Date)fromValue)) });
/*     */             } else {
/*     */               
/*  77 */               toPropertie.getWriteMethod().invoke(toObj, new Object[] { Long.valueOf(fromValue.toString()) });
/*     */             }
/*     */           
/*  80 */           } else if (toPropertie.getPropertyType() == Integer.class || toPropertie.getPropertyType() == int.class) {
/*     */             
/*  82 */             toPropertie.getWriteMethod().invoke(toObj, new Object[] { Integer.valueOf(fromValue.toString()) });
/*     */           
/*     */           }
/*  85 */           else if (toPropertie.getPropertyType() == Float.class || toPropertie.getPropertyType() == float.class) {
/*     */             
/*  87 */             toPropertie.getWriteMethod().invoke(toObj, new Object[] { Float.valueOf(fromValue.toString()) });
/*     */           } else {
/*     */             
/*  90 */             if (toPropertie.getPropertyType() == Date.class)
/*  91 */               if (fromValue.toString().length() <= 10 && fromValue.toString().length() >= 8) {
/*  92 */                 toPropertie.getWriteMethod().invoke(toObj, new Object[] { DateUtil.stringToDate(fromValue.toString().replaceAll("/", "").replaceAll("-", ""), "yyyyMMdd") });
/*  93 */               } else if (fromValue.toString().length() < 8 && fromValue.toString().length() >= 6) {
/*  94 */                 toPropertie.getWriteMethod().invoke(toObj, new Object[] { DateUtil.stringToDate(fromValue.toString().replaceAll("/", "").replaceAll("-", ""), "yyyyMM") });
/*  95 */               } else if (fromValue.toString().length() > 10) {
/*  96 */                 toPropertie.getWriteMethod().invoke(toObj, new Object[] { DateUtil.stringToDate(fromValue.toString(), "yyyy-MM-dd HH:mm:ss") });
/*     */               }  
/*  98 */             if (toPropertie.getPropertyType() == Short.class || toPropertie.getPropertyType() == short.class) {
/*     */               
/* 100 */               toPropertie.getWriteMethod().invoke(toObj, new Object[] { Short.valueOf(fromValue.toString()) });
/*     */             
/*     */             }
/* 103 */             else if (toPropertie.getPropertyType() == Double.class || toPropertie.getPropertyType() == double.class) {
/*     */               
/* 105 */               toPropertie.getWriteMethod().invoke(toObj, new Object[] { Double.valueOf(fromValue.toString()) });
/*     */             
/*     */             }
/* 108 */             else if (toPropertie.getPropertyType() == String.class) {
/*     */               
/* 110 */               toPropertie.getWriteMethod().invoke(toObj, new Object[] { fromValue.toString() });
/*     */             
/*     */             }
/* 113 */             else if (toPropertie.getPropertyType() == Boolean.class || toPropertie.getPropertyType() == boolean.class) {
/*     */               
/* 115 */               toPropertie.getWriteMethod().invoke(toObj, new Object[] { Boolean.valueOf(Boolean.parseBoolean(fromValue.toString())) });
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         b++; }
/*     */     
/* 121 */     } catch (Exception e) {
/* 122 */       throw new AppException("灞炴€у鍒跺け璐?" + e.getMessage() + ")");
/*     */     } 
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
/*     */   public static <typeName> List<typeName> copyObjectArray(Object[] fromObj, Class<typeName> toObj) throws AppException {
/* 165 */     LinkedList<typeName> list = new LinkedList<typeName>();
/*     */     try {
/* 167 */       for (int i = 0; i < fromObj.length; i++) {
/* 168 */         typeName obj = toObj.newInstance();
/* 169 */         copy(fromObj[i], obj);
/* 170 */         list.add(obj);
/*     */       }
/*     */     
/* 173 */     } catch (Exception e) {
/* 174 */       throw new AppException("灞炴€у鍒跺け璐?" + e.getMessage() + ")");
/*     */     } 
/* 176 */     return list;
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
/*     */ 
/*     */ 
/*     */   
/*     */   public static void copyObjectArrayForHQL(Object[] fromObjs, Object toObj) throws AppException {
/* 224 */     BeanInfo toBeanInfo = null;
/* 225 */     Integer i = Integer.valueOf(0);
/*     */     try {
/* 227 */       toBeanInfo = Introspector.getBeanInfo(toObj.getClass(), 
/* 228 */           Object.class);
/* 229 */       PropertyDescriptor[] toProperties = toBeanInfo
/* 230 */         .getPropertyDescriptors(); byte b; int j; Object[] arrayOfObject;
/* 231 */       for (j = (arrayOfObject = fromObjs).length, b = 0; b < j; ) { Object fromObj = arrayOfObject[b];
/*     */         
/* 233 */         while (i.intValue() < toProperties.length) {
/*     */           
/* 235 */           Object fromValue = fromObj;
/* 236 */           if (fromValue != null && !fromValue.toString().equalsIgnoreCase("")) {
/* 237 */             if (isBasicClass(fromValue.getClass()) && isBasicClass(toProperties[i.intValue()].getPropertyType()) && fromValue.getClass() == toProperties[i.intValue()].getPropertyType()) {
/* 238 */               toProperties[i.intValue()].getWriteMethod().invoke(toObj, new Object[] { fromValue });
/*     */               break;
/*     */             } 
/* 241 */             if (isBasicClass(fromValue.getClass()) && isBasicClass(toProperties[i.intValue()].getPropertyType()) && fromValue.getClass() != toProperties[i.intValue()].getPropertyType()) {
/* 242 */               if (toProperties[i.intValue()].getPropertyType() == Long.class || toProperties[i.intValue()].getPropertyType() == long.class) {
/*     */ 
/*     */                 
/* 245 */                 if (fromValue.toString().indexOf("-") > 0) {
/*     */                   
/* 247 */                   toProperties[i.intValue()].getWriteMethod().invoke(toObj, new Object[] { DateUtil.strDateToNum(fromValue.toString().substring(0, 10)) });
/*     */                   break;
/*     */                 } 
/* 250 */                 if (fromValue.getClass() == Date.class) {
/*     */                   
/* 252 */                   toProperties[i.intValue()].getWriteMethod().invoke(toObj, new Object[] { DateUtil.strDateToNum(DateUtil.formatDate((Date)fromValue)) });
/*     */                   break;
/*     */                 } 
/* 255 */                 toProperties[i.intValue()].getWriteMethod().invoke(toObj, new Object[] { Long.valueOf(fromValue.toString()) });
/*     */                 break;
/*     */               } 
/* 258 */               if (toProperties[i.intValue()].getPropertyType() == Integer.class || toProperties[i.intValue()].getPropertyType() == int.class) {
/*     */                 
/* 260 */                 toProperties[i.intValue()].getWriteMethod().invoke(toObj, new Object[] { Integer.valueOf(fromValue.toString()) });
/*     */                 break;
/*     */               } 
/* 263 */               if (toProperties[i.intValue()].getPropertyType() == Float.class || toProperties[i.intValue()].getPropertyType() == float.class) {
/*     */                 
/* 265 */                 toProperties[i.intValue()].getWriteMethod().invoke(toObj, new Object[] { Float.valueOf(fromValue.toString()) });
/*     */                 break;
/*     */               } 
/* 268 */               if (toProperties[i.intValue()].getPropertyType() == Date.class) {
/*     */                 
/* 270 */                 toProperties[i.intValue()].getWriteMethod().invoke(toObj, new Object[] { DateUtil.stringToDate(fromValue.toString(), "yyyy-MM-dd") });
/*     */                 break;
/*     */               } 
/* 273 */               if (toProperties[i.intValue()].getPropertyType() == Short.class || toProperties[i.intValue()].getPropertyType() == short.class) {
/*     */                 
/* 275 */                 toProperties[i.intValue()].getWriteMethod().invoke(toObj, new Object[] { Short.valueOf(fromValue.toString()) });
/*     */                 break;
/*     */               } 
/* 278 */               if (toProperties[i.intValue()].getPropertyType() == Double.class || toProperties[i.intValue()].getPropertyType() == double.class) {
/*     */                 
/* 280 */                 toProperties[i.intValue()].getWriteMethod().invoke(toObj, new Object[] { Double.valueOf(fromValue.toString()) });
/*     */                 break;
/*     */               } 
/* 283 */               if (toProperties[i.intValue()].getPropertyType() == String.class) {
/*     */                 
/* 285 */                 toProperties[i.intValue()].getWriteMethod().invoke(toObj, new Object[] { fromValue.toString() });
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */             continue;
/*     */           } 
/*     */           break;
/*     */         } 
/* 294 */         i = Integer.valueOf(i.intValue() + 1); b++; }
/*     */     
/* 296 */     } catch (Exception e) {
/* 297 */       throw new AppException("灞炴€у鍒跺け璐?" + e.getMessage() + ")");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\loca\\util\CopyIgnoreProperty.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
