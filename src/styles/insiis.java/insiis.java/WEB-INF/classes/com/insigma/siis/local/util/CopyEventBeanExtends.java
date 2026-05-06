/*     */ package WEB.com.insigma.siis.local.util;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.util.ColComments;
/*     */ import com.insigma.siis.local.util.CopyEventBeanInterfaceTwo;
/*     */ import com.insigma.siis.local.util.CopyEventBeanInterfaces;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.TableComments;
/*     */ import java.beans.BeanInfo;
/*     */ import java.beans.Introspector;
/*     */ import java.beans.PropertyDescriptor;
/*     */ import java.lang.reflect.Method;
/*     */ import java.text.ParseException;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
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
/*     */ public class CopyEventBeanExtends
/*     */   extends CopyIgnoreProperty
/*     */ {
/*     */   public static final <typeName> List<typeName> sidelongToLongitudinal(boolean flag, Object obj1, Object obj2, Class<typeName> classes, CopyEventBeanInterfaces<typeName> copy) throws AppException {
/*  64 */     BeanInfo fromBean = null;
/*  65 */     Class<?> obj2class = null;
/*  66 */     if (flag)
/*  67 */       obj2class = obj2.getClass(); 
/*  68 */     LinkedList<typeName> list = new LinkedList<typeName>();
/*     */     try {
/*  70 */       fromBean = Introspector.getBeanInfo(obj1.getClass(), Object.class);
/*  71 */       PropertyDescriptor[] fromProperties = fromBean.getPropertyDescriptors(); byte b; int i; PropertyDescriptor[] arrayOfPropertyDescriptor1;
/*  72 */       for (i = (arrayOfPropertyDescriptor1 = fromProperties).length, b = 0; b < i; ) { PropertyDescriptor fromPropertie = arrayOfPropertyDescriptor1[b];
/*  73 */         Object value = fromPropertie.getReadMethod().invoke(obj1, new Object[0]);
/*  74 */         Object newValue = null;
/*  75 */         if (value != null && !value.equals("")) {
/*  76 */           if (flag) {
/*  77 */             Method m = obj2class.getMethod(fromPropertie.getReadMethod().getName(), new Class[0]);
/*  78 */             newValue = m.invoke(obj2, new Object[0]);
/*  79 */             if (newValue == null || newValue == value || newValue.equals(value))
/*     */               continue; 
/*     */           } 
/*  82 */           typeName toObj = classes.newInstance();
/*  83 */           String propertieName = fromPropertie.getDisplayName();
/*  84 */           typeName obj = (typeName)copy.copy(propertieName, value, newValue, toObj);
/*  85 */           list.add(obj);
/*     */         }  continue;
/*     */         b++; }
/*     */     
/*  89 */     } catch (Exception e) {
/*  90 */       throw new AppException("澶嶅埗鏁版嵁鍑洪敊", e);
/*     */     } 
/*  92 */     return list;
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
/*     */   public static final <objName, typeName> List<typeName> sidelongToLongitudinals(boolean flag, objName obj1, Object obj2, Class<typeName> classes, CopyEventBeanInterfaceTwo<typeName> copy) throws AppException {
/* 136 */     BeanInfo fromBean = null;
/* 137 */     Class<?> obj2class = null;
/* 138 */     String tableComments = null;
/* 139 */     String colComments = null;
/* 140 */     if (flag)
/* 141 */       obj2class = obj2.getClass(); 
/* 142 */     LinkedList<typeName> list = new LinkedList<typeName>();
/*     */     try {
/* 144 */       fromBean = Introspector.getBeanInfo(obj1.getClass(), Object.class);
/* 145 */       PropertyDescriptor[] fromProperties = fromBean.getPropertyDescriptors();
/* 146 */       String tableName = fromBean.getBeanDescriptor().getDisplayName().toUpperCase();
/* 147 */       int index = tableName.indexOf("$");
/* 148 */       if (index != -1)
/* 149 */         tableName = tableName.substring(0, index); 
/* 150 */       if (obj1.getClass().isAnnotationPresent((Class)TableComments.class)) {
/* 151 */         tableComments = ((TableComments)obj1.getClass().<TableComments>getAnnotation(TableComments.class)).value();
/*     */       } else {
/* 153 */         tableComments = HBUtil.getOracleTableComments(tableName);
/* 154 */       }  if (fromProperties.length == 0)
/* 155 */         throw new AppException("璇ョ被涓笉瀛樺湪灞炴€?);  byte b; int i; PropertyDescriptor[] arrayOfPropertyDescriptor1;
/* 156 */       for (i = (arrayOfPropertyDescriptor1 = fromProperties).length, b = 0; b < i; ) { PropertyDescriptor fromPropertie = arrayOfPropertyDescriptor1[b];
/* 157 */         Object value = fromPropertie.getReadMethod().invoke(obj1, new Object[0]);
/* 158 */         if (value == null)
/* 159 */           value = ""; 
/* 160 */         Object newValue = null;
/* 161 */         if (flag) {
/* 162 */           Method m = obj2class.getMethod(fromPropertie.getReadMethod().getName(), new Class[0]);
/* 163 */           newValue = m.invoke(obj2, new Object[0]);
/* 164 */           if (newValue == null)
/* 165 */             newValue = ""; 
/* 166 */           if (newValue != null && newValue != value && !newValue.equals(value))
/*     */           {
/*     */             
/* 169 */             typeName toObj = classes.newInstance();
/* 170 */             String propertieName = fromPropertie.getDisplayName();
/* 171 */             if (fromPropertie.getReadMethod().isAnnotationPresent((Class)ColComments.class)) {
/* 172 */               colComments = ((ColComments)fromPropertie.getReadMethod().<ColComments>getAnnotation(ColComments.class)).value();
/*     */             } else {
/* 174 */               colComments = HBUtil.getOracleTableColComments(tableName, propertieName);
/* 175 */             }  toObj = (typeName)copy.copy(tableName, tableComments, propertieName, colComments, value, newValue, toObj);
/* 176 */             list.add(toObj);
/*     */           }
/*     */         
/* 179 */         } else if (value != null && !value.equals("")) {
/* 180 */           typeName toObj = classes.newInstance();
/* 181 */           String propertieName = fromPropertie.getDisplayName();
/* 182 */           if (fromPropertie.getReadMethod().isAnnotationPresent((Class)ColComments.class)) {
/* 183 */             colComments = ((ColComments)fromPropertie.getReadMethod().<ColComments>getAnnotation(ColComments.class)).value();
/*     */           } else {
/* 185 */             colComments = HBUtil.getOracleTableColComments(tableName, propertieName);
/* 186 */           }  toObj = (typeName)copy.copy(tableName, tableComments, propertieName, colComments, value, newValue, toObj);
/* 187 */           list.add(toObj);
/*     */         } 
/*     */         b++; }
/*     */     
/* 191 */     } catch (Exception e) {
/* 192 */       throw new AppException("澶嶅埗鏁版嵁鍑洪敊", e);
/*     */     } 
/*     */ 
/*     */     
/* 196 */     return list;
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
/*     */   public static final <objName, typeName> objName longitudinalsToSidelongTo(List<typeName> list, objName obj, String colName, String colValue) throws AppException {
/* 229 */     if (list == null || list.size() <= 0)
/* 230 */       throw new AppException("娌℃湁闇€瑕佹嫹璐濈殑瀵硅薄锛?); 
/* 231 */     if (obj == null)
/* 232 */       throw new AppException("鎷疯礉鐩爣瀵硅薄涓嶈兘涓篘ULL锛? + obj.getClass()); 
/* 233 */     objName toObj = obj;
/* 234 */     Class<?> objClass = null;
/*     */     try {
/* 236 */       BeanInfo fromBean = Introspector.getBeanInfo(obj.getClass(), Object.class);
/* 237 */       PropertyDescriptor[] fromProperties = fromBean.getPropertyDescriptors();
/* 238 */       if (fromProperties.length == 0)
/* 239 */         throw new AppException("鐩爣绫讳腑涓嶅瓨鍦ㄥ睘鎬?); 
/* 240 */       Map<String, Class<?>> map = new HashMap<String, Class<?>>(); byte b; int j; PropertyDescriptor[] arrayOfPropertyDescriptor1;
/* 241 */       for (j = (arrayOfPropertyDescriptor1 = fromProperties).length, b = 0; b < j; ) { PropertyDescriptor fromPropertie = arrayOfPropertyDescriptor1[b];
/* 242 */         map.put(fromPropertie.getDisplayName().toLowerCase(), fromPropertie.getPropertyType()); b++; }
/*     */       
/* 244 */       PropertyDescriptor fromPropertyCol = null;
/* 245 */       PropertyDescriptor fromPropertyValue = null;
/* 246 */       PropertyDescriptor toPropertyCol = null;
/* 247 */       for (int i = 0; i < list.size(); i++) {
/* 248 */         typeName fromObj = list.get(i);
/* 249 */         objClass = fromObj.getClass();
/* 250 */         fromPropertyCol = new PropertyDescriptor(colName.toLowerCase(), objClass);
/* 251 */         fromPropertyValue = new PropertyDescriptor(colValue.toLowerCase(), objClass);
/* 252 */         Object col = fromPropertyCol.getReadMethod().invoke(fromObj, new Object[0]);
/* 253 */         Object value = fromPropertyValue.getReadMethod().invoke(fromObj, new Object[0]);
/* 254 */         if (map.containsKey(col.toString().toLowerCase())) {
/* 255 */           if (value == null) {
/* 256 */             value = "";
/*     */           }
/* 258 */           toObj = propertYassignment(toObj, toPropertyCol, col.toString(), value);
/*     */         } 
/*     */       } 
/* 261 */     } catch (Exception e) {
/* 262 */       throw new AppException("澶嶅埗鏁版嵁鍑洪敊", e);
/*     */     } 
/* 264 */     return toObj;
/*     */   }
/*     */   
/*     */   private static <objName> objName propertYassignment(objName toObj, PropertyDescriptor toPropertyCol, String col, Object value) throws AppException {
/*     */     try {
/* 269 */       toPropertyCol = new PropertyDescriptor(col.toString().toLowerCase(), toObj.getClass());
/* 270 */       Class<?> class_name = toPropertyCol.getPropertyType();
/* 271 */       if (!isBasicClass(class_name))
/* 272 */         throw new AppException("涓嶆敮鎸? + class_name + "绫诲瀷鐨勫睘鎬ц祴鍊硷紒"); 
/* 273 */       Object obj = typeConvert(class_name, value.toString());
/* 274 */       toPropertyCol.getWriteMethod().invoke(toObj, new Object[] { obj });
/* 275 */       return toObj;
/* 276 */     } catch (Exception e) {
/* 277 */       throw new AppException(e.getMessage());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static Object typeConvert(Class<?> cls, Object obj) throws AppException {
/*     */     try {
/* 285 */       if (cls == String.class)
/* 286 */         return String.valueOf(obj.toString()); 
/* 287 */       if (cls == Integer.class)
/* 288 */         return Integer.valueOf(obj.toString()); 
/* 289 */       if (cls == int.class)
/* 290 */         return Integer.valueOf(Integer.valueOf(obj.toString()).intValue()); 
/* 291 */       if (cls == Short.class)
/* 292 */         return Short.valueOf(obj.toString()); 
/* 293 */       if (cls == short.class)
/* 294 */         return Short.valueOf(Short.valueOf(obj.toString()).shortValue()); 
/* 295 */       if (cls == Float.class)
/* 296 */         return Float.valueOf(obj.toString()); 
/* 297 */       if (cls == float.class)
/* 298 */         return Float.valueOf(Float.valueOf(obj.toString()).floatValue()); 
/* 299 */       if (cls == Double.class)
/* 300 */         return Double.valueOf(obj.toString()); 
/* 301 */       if (cls == double.class)
/* 302 */         return Double.valueOf(Double.valueOf(obj.toString()).doubleValue()); 
/* 303 */       if (cls == Long.class)
/* 304 */         return Long.valueOf(obj.toString()); 
/* 305 */       if (cls == long.class)
/* 306 */         return Long.valueOf(Long.valueOf(obj.toString()).longValue()); 
/* 307 */       if (cls == Date.class)
/* 308 */       { if (obj.toString().trim().length() <= 10 && obj.toString().trim().length() >= 8)
/* 309 */           return (new SimpleDateFormat("yyyymmdd")).parse(obj.toString().replaceAll("/", "").replaceAll("-", "").trim()); 
/* 310 */         if (obj.toString().trim().length() < 8 && obj.toString().trim().length() >= 6)
/* 311 */           return (new SimpleDateFormat("yyyymm")).parse(obj.toString().replaceAll("/", "").replaceAll("-", "").trim()); 
/* 312 */         if (obj.toString().trim().length() > 10)
/* 313 */           return DateUtil.stringToDate(obj.toString(), "yyyy-MM-dd HH:mm:ss");  }
/*     */       else
/* 315 */       { if (cls == Boolean.class)
/* 316 */           return Boolean.valueOf(obj.toString()); 
/* 317 */         if (cls == boolean.class) {
/* 318 */           return Boolean.valueOf(Boolean.valueOf(obj.toString()).booleanValue());
/*     */         }
/* 320 */         throw new AppException("涓嶆敮鎸? + cls + "绫诲瀷鐨勫睘鎬ц祴鍊硷紒"); } 
/* 321 */     } catch (NumberFormatException e) {
/* 322 */       return null;
/* 323 */     } catch (ParseException e) {
/* 324 */       return null;
/* 325 */     } catch (IllegalArgumentException e) {
/* 326 */       return null;
/* 327 */     } catch (Exception e) {
/* 328 */       throw new AppException(e.getMessage());
/*     */     } 
/* 330 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final <objName> boolean isEventId(objName obj) throws AppException {
/* 341 */     BeanInfo fromBean = null;
/*     */     try {
/* 343 */       fromBean = Introspector.getBeanInfo(obj.getClass(), Object.class);
/* 344 */       PropertyDescriptor[] fromProperties = fromBean.getPropertyDescriptors();
/* 345 */       if (fromProperties.length == 0)
/* 346 */         throw new AppException("璇ョ被涓笉瀛樺湪灞炴€?);  byte b; int i; PropertyDescriptor[] arrayOfPropertyDescriptor1;
/* 347 */       for (i = (arrayOfPropertyDescriptor1 = fromProperties).length, b = 0; b < i; ) { PropertyDescriptor fromPropertie = arrayOfPropertyDescriptor1[b];
/* 348 */         if (fromPropertie.getDisplayName().equalsIgnoreCase("aaz308"))
/* 349 */           return true; 
/*     */         b++; }
/*     */       
/* 352 */       return false;
/* 353 */     } catch (Exception e) {
/* 354 */       throw new AppException(e.toString());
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
/*     */   private static final <typeName, objName> List<typeName> filter(List<typeName> list, objName obj) throws AppException {
/* 372 */     if (list == null)
/* 373 */       return null; 
/* 374 */     if (list.size() <= 0)
/* 375 */       return null; 
/* 376 */     if (list.size() == 1 && isEventId(obj)) {
/* 377 */       return null;
/*     */     }
/* 379 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\loca\\util\CopyEventBeanExtends.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
