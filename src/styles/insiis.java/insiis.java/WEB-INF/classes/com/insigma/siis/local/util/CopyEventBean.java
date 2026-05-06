/*     */ package WEB.com.insigma.siis.local.util;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac54;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae53;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ab34;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ae19;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.beans.BeanInfo;
/*     */ import java.beans.Introspector;
/*     */ import java.beans.PropertyDescriptor;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Vector;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CopyEventBean
/*     */ {
/*     */   public static boolean isBasicClass(Class<String> cls) {
/*  32 */     if (cls == String.class)
/*  33 */       return true; 
/*  34 */     if (cls == Integer.class || cls == int.class)
/*  35 */       return true; 
/*  36 */     if (cls == Short.class || cls == short.class)
/*  37 */       return true; 
/*  38 */     if (cls == Float.class || cls == float.class)
/*  39 */       return true; 
/*  40 */     if (cls == Double.class || cls == double.class)
/*  41 */       return true; 
/*  42 */     if (cls == Long.class || cls == long.class)
/*  43 */       return true; 
/*  44 */     if (cls == Date.class)
/*  45 */       return true; 
/*  46 */     if (cls == Boolean.class || cls == boolean.class)
/*  47 */       return true; 
/*  48 */     return false;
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
/*     */   public static void eventCopyToBasicFinally(Object basicTable, String property, String value) throws AppException {
/*  71 */     BeanInfo toBeanInfo = null;
/*     */     try {
/*  73 */       toBeanInfo = Introspector.getBeanInfo(basicTable.getClass(), Object.class);
/*  74 */       PropertyDescriptor[] toProperties = toBeanInfo.getPropertyDescriptors(); byte b; int i;
/*     */       PropertyDescriptor[] arrayOfPropertyDescriptor1;
/*  76 */       for (i = (arrayOfPropertyDescriptor1 = toProperties).length, b = 0; b < i; ) { PropertyDescriptor toPropertie = arrayOfPropertyDescriptor1[b];
/*     */         
/*  78 */         String newProperty = toPropertie.getName();
/*  79 */         String oldProperty = property;
/*     */         
/*  81 */         if (oldProperty.equalsIgnoreCase(newProperty))
/*     */         {
/*  83 */           if (value != null) {
/*  84 */             if (value.equals("")) {
/*  85 */               value = "331023413400";
/*     */             }
/*  87 */             if (isBasicClass(toPropertie.getPropertyType()) && toPropertie.getPropertyType() == value.getClass()) {
/*     */               
/*  89 */               toPropertie.getWriteMethod().invoke(basicTable, new Object[] { value });
/*     */               
/*     */               return;
/*     */             } 
/*  93 */             if (toPropertie.getPropertyType() == Long.class || toPropertie.getPropertyType() == long.class) {
/*     */ 
/*     */               
/*  96 */               if (value.indexOf("-") > 0) {
/*     */                 
/*  98 */                 toPropertie.getWriteMethod().invoke(basicTable, new Object[] { DateUtil.strDateToNum(value) });
/*     */                 return;
/*     */               } 
/* 101 */               toPropertie.getWriteMethod().invoke(basicTable, new Object[] { Long.valueOf(value) });
/*     */             } 
/* 103 */             if (toPropertie.getPropertyType() == Integer.class || toPropertie.getPropertyType() == int.class) {
/*     */               
/* 105 */               toPropertie.getWriteMethod().invoke(basicTable, new Object[] { Integer.valueOf(value) });
/*     */               return;
/*     */             } 
/* 108 */             if (toPropertie.getPropertyType() == Float.class || toPropertie.getPropertyType() == float.class) {
/*     */               
/* 110 */               toPropertie.getWriteMethod().invoke(basicTable, new Object[] { Float.valueOf(value) });
/*     */               return;
/*     */             } 
/* 113 */             if (toPropertie.getPropertyType() == Date.class) {
/*     */               
/* 115 */               toPropertie.getWriteMethod().invoke(basicTable, new Object[] { DateUtil.strDateToNum(value) });
/*     */               return;
/*     */             } 
/* 118 */             if (toPropertie.getPropertyType() == Short.class || toPropertie.getPropertyType() == short.class) {
/*     */               
/* 120 */               toPropertie.getWriteMethod().invoke(basicTable, new Object[] { Short.valueOf(value) });
/*     */               return;
/*     */             } 
/* 123 */             if (toPropertie.getPropertyType() == Double.class || toPropertie.getPropertyType() == double.class) {
/*     */               
/* 125 */               toPropertie.getWriteMethod().invoke(basicTable, new Object[] { Double.valueOf(value) });
/*     */               
/*     */               return;
/*     */             } 
/*     */           } 
/*     */         }
/*     */         
/*     */         b++; }
/*     */     
/* 134 */     } catch (Exception e) {
/*     */       
/* 136 */       throw new AppException("澶嶅埗鏁版嵁鍑洪敊(" + e.getMessage() + ")");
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
/*     */   public static void eventCopyToBasic(Object eventTable, Object basicTable, String property) throws AppException {
/* 150 */     BeanInfo fromBeanInfo = null;
/* 151 */     BeanInfo toBeanInfo = null;
/*     */     try {
/* 153 */       fromBeanInfo = Introspector.getBeanInfo(eventTable.getClass(), Object.class);
/* 154 */       toBeanInfo = Introspector.getBeanInfo(basicTable.getClass(), Object.class);
/*     */       
/* 156 */       PropertyDescriptor[] fromProperties = fromBeanInfo.getPropertyDescriptors();
/* 157 */       PropertyDescriptor[] toProperties = toBeanInfo.getPropertyDescriptors();
/* 158 */       for (int i = 0; i < fromProperties.length; i++) {
/*     */         
/* 160 */         if (i == fromProperties.length - 2) {
/* 161 */           for (int j = 0; j < toProperties.length; j++) {
/*     */             
/* 163 */             String newProperty = toProperties[j].getName();
/* 164 */             String oldProperty = property;
/*     */             
/* 166 */             if (oldProperty.equalsIgnoreCase(newProperty)) {
/*     */               
/* 168 */               if (isBasicClass(fromProperties[i].getPropertyType()) && isBasicClass(toProperties[j].getPropertyType()) && fromProperties[i].getPropertyType() == toProperties[j].getPropertyType()) {
/*     */                 
/* 170 */                 toProperties[j].getWriteMethod().invoke(basicTable, new Object[] { fromProperties[i].getReadMethod().invoke(eventTable, new Object[0]) });
/*     */                 
/*     */                 return;
/*     */               } 
/* 174 */               if (toProperties[j].getPropertyType() == Long.class) {
/*     */ 
/*     */                 
/* 177 */                 if (fromProperties[i].getReadMethod().invoke(eventTable, new Object[0]).toString().indexOf("-") > 0) {
/*     */                   
/* 179 */                   toProperties[j].getWriteMethod().invoke(basicTable, new Object[] { DateUtil.strDateToNum(fromProperties[i].getReadMethod().invoke(eventTable, new Object[0]).toString()) });
/*     */                   return;
/*     */                 } 
/* 182 */                 toProperties[j].getWriteMethod().invoke(basicTable, new Object[] { Long.valueOf(fromProperties[i].getReadMethod().invoke(eventTable, new Object[0]).toString()) });
/*     */               } 
/* 184 */               if (toProperties[j].getPropertyType() == Integer.class) {
/*     */                 
/* 186 */                 toProperties[j].getWriteMethod().invoke(basicTable, new Object[] { Integer.valueOf(fromProperties[i].getReadMethod().invoke(eventTable, new Object[0]).toString()) });
/*     */                 return;
/*     */               } 
/* 189 */               if (toProperties[j].getPropertyType() == Float.class) {
/*     */                 
/* 191 */                 toProperties[j].getWriteMethod().invoke(basicTable, new Object[] { Float.valueOf(fromProperties[i].getReadMethod().invoke(eventTable, new Object[0]).toString()) });
/*     */                 return;
/*     */               } 
/* 194 */               if (toProperties[j].getPropertyType() == Date.class) {
/*     */                 
/* 196 */                 toProperties[j].getWriteMethod().invoke(basicTable, new Object[] { DateUtil.strDateToNum(fromProperties[i].getReadMethod().invoke(eventTable, new Object[0]).toString()) });
/*     */                 return;
/*     */               } 
/* 199 */               if (toProperties[j].getPropertyType() == Short.class) {
/*     */                 
/* 201 */                 toProperties[j].getWriteMethod().invoke(basicTable, new Object[] { Short.valueOf(fromProperties[i].getReadMethod().invoke(eventTable, new Object[0]).toString()) });
/*     */                 return;
/*     */               } 
/* 204 */               if (toProperties[j].getPropertyType() == Double.class) {
/*     */                 
/* 206 */                 toProperties[j].getWriteMethod().invoke(basicTable, new Object[] { Double.valueOf(fromProperties[i].getReadMethod().invoke(eventTable, new Object[0]).toString()) });
/*     */ 
/*     */                 
/*     */                 return;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/* 215 */     } catch (Exception ex) {
/*     */       
/* 217 */       throw new AppException("澶嶅埗鏁版嵁鍑洪敊", ex);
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
/*     */   public static List<Ae53> basicCopyToEvent(Object basicTable, Long eventId, String keyId, String orgId) throws AppException {
/* 234 */     Ae53 eventTable = new Ae53();
/* 235 */     BeanInfo fromBeanInfo = null;
/* 236 */     BeanInfo toBeanInfo = null;
/*     */     try {
/* 238 */       fromBeanInfo = Introspector.getBeanInfo(basicTable.getClass(), Object.class);
/* 239 */       toBeanInfo = Introspector.getBeanInfo(eventTable.getClass(), Object.class);
/* 240 */       List<Ae53> eventLst = new ArrayList<Ae53>();
/* 241 */       PropertyDescriptor[] fromProperties = fromBeanInfo.getPropertyDescriptors();
/* 242 */       PropertyDescriptor[] toProperties = toBeanInfo.getPropertyDescriptors();
/* 243 */       Object newProValue = null;
/* 244 */       for (int i = 0; i < fromProperties.length; i++) {
/*     */         
/* 246 */         if (fromProperties[i].getName().equalsIgnoreCase("aaz001")) { newProValue = orgId; }
/* 247 */         else { newProValue = fromProperties[i].getReadMethod().invoke(basicTable, new Object[0]); }
/* 248 */          if (newProValue != null && !newProValue.equals("") && !newProValue.equals("null")) {
/* 249 */           Ae53 ae53 = new Ae53();
/* 250 */           for (int j = 0; j < toProperties.length; j++) {
/*     */             
/* 252 */             if (!fromProperties[i].getName().equalsIgnoreCase("ab02Data") && !fromProperties[i].getName().equalsIgnoreCase("ab31Set") && !fromProperties[i].getName().equalsIgnoreCase("ae52Data")) {
/*     */               
/* 254 */               String oldProperty = fromProperties[i].getName();
/* 255 */               String fromProperty = toProperties[j].getName();
/* 256 */               if (fromProperty.equalsIgnoreCase("eaz069")) {
/* 257 */                 String seqcode = HBUtil.getSequence(keyId);
/* 258 */                 ae53.setEaz069(Long.valueOf(Long.parseLong(seqcode)));
/*     */               } 
/* 260 */               if (fromProperty.equalsIgnoreCase("aaz308")) {
/* 261 */                 ae53.setAaz308(eventId);
/*     */               }
/* 263 */               if (fromProperty.equalsIgnoreCase("aaz312")) {
/* 264 */                 ae53.setAaz312(oldProperty.toUpperCase());
/*     */               }
/* 266 */               if (fromProperty.equalsIgnoreCase("aaz313")) {
/* 267 */                 ae53.setAaz313(newProValue.toString());
/*     */               }
/* 269 */               if (j == toProperties.length - 1)
/* 270 */                 eventLst.add(ae53); 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/* 275 */       return eventLst;
/*     */     }
/* 277 */     catch (Exception e) {
/*     */       
/* 279 */       throw new AppException("澶嶅埗鏁版嵁鍑洪敊(" + e.getMessage() + ")");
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
/*     */   public static List<Ae19> basicCopyToEventForUpdate(Object basicTable_Old, Object basicTable_New, Long eventId, String tableName) throws AppException {
/* 297 */     Ae19 eventTable = new Ae19();
/* 298 */     BeanInfo oldBeanInfo = null;
/* 299 */     BeanInfo newBeanInfo = null;
/* 300 */     BeanInfo toBeanInfo = null;
/*     */     
/*     */     try {
/* 303 */       oldBeanInfo = Introspector.getBeanInfo(basicTable_Old.getClass(), 
/* 304 */           Object.class);
/* 305 */       newBeanInfo = Introspector.getBeanInfo(basicTable_New.getClass(), 
/* 306 */           Object.class);
/* 307 */       toBeanInfo = Introspector.getBeanInfo(eventTable.getClass(), 
/* 308 */           Object.class);
/* 309 */       List<Ae19> eventLst = new ArrayList<Ae19>();
/* 310 */       PropertyDescriptor[] oleProperties = oldBeanInfo
/* 311 */         .getPropertyDescriptors();
/* 312 */       PropertyDescriptor[] newProperties = newBeanInfo
/* 313 */         .getPropertyDescriptors();
/* 314 */       PropertyDescriptor[] toProperties = toBeanInfo
/* 315 */         .getPropertyDescriptors();
/*     */       
/* 317 */       for (int i = 0; i < oleProperties.length; i++) {
/* 318 */         for (int j = 0; j < newProperties.length; j++) {
/* 319 */           if (oleProperties[i].getName().equals(newProperties[j].getName())) {
/*     */             
/* 321 */             if (oleProperties[i].getName().equalsIgnoreCase("aaz308")) {
/*     */               break;
/*     */             }
/*     */             
/* 325 */             if (isBasicClass(oleProperties[i].getPropertyType()) && isBasicClass(newProperties[j].getPropertyType())) {
/*     */               
/* 327 */               Object oldValue = oleProperties[i].getReadMethod().invoke(basicTable_Old, new Object[0]);
/* 328 */               Object newValue = newProperties[j].getReadMethod().invoke(basicTable_New, new Object[0]);
/* 329 */               if (oldValue == null) {
/* 330 */                 oldValue = "";
/*     */               }
/* 332 */               if (newValue != null && newValue.toString().equalsIgnoreCase("1000057863456")) {
/* 333 */                 newValue = "";
/*     */               }
/* 335 */               if (newValue != null && !newValue.toString().equalsIgnoreCase("null") && !newValue.toString().equalsIgnoreCase(oldValue.toString())) {
/* 336 */                 CommonQueryBS query = new CommonQueryBS();
/* 337 */                 query.setConnection(HBUtil.getHBSession().connection());
/* 338 */                 String column_name = newProperties[j].getName().toUpperCase();
/* 339 */                 query.setQuerySQL("select s.comments from user_col_comments s where s.table_name ='" + tableName + "' and s.column_name ='" + column_name + "'");
/* 340 */                 Vector<?> vector = query.query();
/* 341 */                 String comments = null;
/* 342 */                 Iterator<?> iterator = vector.iterator();
/* 343 */                 if (iterator.hasNext()) {
/*     */                   
/* 345 */                   HashMap tmp = (HashMap)iterator.next();
/* 346 */                   comments = (String)tmp.get("comments");
/*     */                 } 
/* 348 */                 Ae19 ae19 = new Ae19();
/* 349 */                 String aaz019 = HBUtil.getSequence("SQ_AAZ019");
/* 350 */                 for (int k = 0; k < toProperties.length; k++) {
/*     */                   
/* 352 */                   String fromProperty = toProperties[k].getName();
/* 353 */                   if (fromProperty.equalsIgnoreCase("aaz019")) {
/* 354 */                     ae19.setAaz019(Long.valueOf(Long.parseLong(aaz019)));
/*     */                   }
/* 356 */                   if (fromProperty.equalsIgnoreCase("eae001")) {
/* 357 */                     ae19.setEae001(tableName);
/*     */                   }
/* 359 */                   if (fromProperty.equalsIgnoreCase("aae122")) {
/* 360 */                     ae19.setAae122(oleProperties[i].getName().toUpperCase());
/*     */                   }
/* 362 */                   if (fromProperty.equalsIgnoreCase("aae123")) {
/* 363 */                     ae19.setAae123(oldValue.toString());
/*     */                   }
/* 365 */                   if (fromProperty.equalsIgnoreCase("aae124")) {
/* 366 */                     ae19.setAae124(newValue.toString());
/*     */                   }
/* 368 */                   if (fromProperty.equalsIgnoreCase("aaz308")) {
/* 369 */                     ae19.setAaz308(eventId);
/*     */                   }
/* 371 */                   if (fromProperty.equalsIgnoreCase("aae121")) {
/* 372 */                     ae19.setAae121(comments);
/*     */                   }
/* 374 */                   if (k == toProperties.length - 1) {
/* 375 */                     eventLst.add(ae19);
/*     */                   }
/*     */                 } 
/*     */               } 
/*     */               break;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/* 384 */       return eventLst;
/* 385 */     } catch (Exception e) {
/* 386 */       throw new AppException("灞炴€у鍒跺け璐?" + e.getMessage() + ")");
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
/*     */   public static void eventCopyToBasicForUpdate(Object eventTable, Object basicTable, String property) throws AppException {
/* 402 */     BeanInfo fromBeanInfo = null;
/* 403 */     BeanInfo toBeanInfo = null;
/*     */     try {
/* 405 */       fromBeanInfo = Introspector.getBeanInfo(eventTable.getClass(), Object.class);
/* 406 */       toBeanInfo = Introspector.getBeanInfo(basicTable.getClass(), Object.class);
/*     */       
/* 408 */       PropertyDescriptor[] fromProperties = fromBeanInfo.getPropertyDescriptors();
/* 409 */       PropertyDescriptor[] toProperties = toBeanInfo.getPropertyDescriptors();
/* 410 */       for (int i = 0; i < fromProperties.length; i++) {
/*     */         
/* 412 */         if (i == fromProperties.length - 4) {
/* 413 */           for (int j = 0; j < toProperties.length; j++) {
/*     */             
/* 415 */             String newProperty = toProperties[j].getName();
/* 416 */             String oldProperty = property;
/*     */             
/* 418 */             if (oldProperty.equalsIgnoreCase(newProperty)) {
/*     */               
/* 420 */               if (isBasicClass(fromProperties[i].getPropertyType()) && isBasicClass(toProperties[j].getPropertyType()) && fromProperties[i].getPropertyType() == toProperties[j].getPropertyType()) {
/*     */                 
/* 422 */                 toProperties[j].getWriteMethod().invoke(basicTable, new Object[] { fromProperties[i].getReadMethod().invoke(eventTable, new Object[0]) });
/*     */                 
/*     */                 return;
/*     */               } 
/* 426 */               if (toProperties[j].getPropertyType() == Long.class) {
/*     */ 
/*     */                 
/* 429 */                 if (fromProperties[i].getReadMethod().invoke(eventTable, new Object[0]).toString().indexOf("-") > 0) {
/*     */                   
/* 431 */                   toProperties[j].getWriteMethod().invoke(basicTable, new Object[] { DateUtil.strDateToNum(fromProperties[i].getReadMethod().invoke(eventTable, new Object[0]).toString()) });
/*     */                   return;
/*     */                 } 
/* 434 */                 toProperties[j].getWriteMethod().invoke(basicTable, new Object[] { Long.valueOf(fromProperties[i].getReadMethod().invoke(eventTable, new Object[0]).toString()) });
/*     */               } 
/* 436 */               if (toProperties[j].getPropertyType() == Integer.class) {
/*     */                 
/* 438 */                 toProperties[j].getWriteMethod().invoke(basicTable, new Object[] { Integer.valueOf(fromProperties[i].getReadMethod().invoke(eventTable, new Object[0]).toString()) });
/*     */                 return;
/*     */               } 
/* 441 */               if (toProperties[j].getPropertyType() == Float.class) {
/*     */                 
/* 443 */                 toProperties[j].getWriteMethod().invoke(basicTable, new Object[] { Float.valueOf(fromProperties[i].getReadMethod().invoke(eventTable, new Object[0]).toString()) });
/*     */                 return;
/*     */               } 
/* 446 */               if (toProperties[j].getPropertyType() == Date.class) {
/*     */                 
/* 448 */                 toProperties[j].getWriteMethod().invoke(basicTable, new Object[] { DateUtil.strDateToNum(fromProperties[i].getReadMethod().invoke(eventTable, new Object[0]).toString()) });
/*     */                 return;
/*     */               } 
/* 451 */               if (toProperties[j].getPropertyType() == Short.class) {
/*     */                 
/* 453 */                 toProperties[j].getWriteMethod().invoke(basicTable, new Object[] { Short.valueOf(fromProperties[i].getReadMethod().invoke(eventTable, new Object[0]).toString()) });
/*     */                 return;
/*     */               } 
/* 456 */               if (toProperties[j].getPropertyType() == Double.class) {
/*     */                 
/* 458 */                 toProperties[j].getWriteMethod().invoke(basicTable, new Object[] { Double.valueOf(fromProperties[i].getReadMethod().invoke(eventTable, new Object[0]).toString()) });
/*     */ 
/*     */                 
/*     */                 return;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/* 467 */     } catch (Exception ex) {
/*     */       
/* 469 */       throw new AppException("澶嶅埗鏁版嵁鍑洪敊(" + ex.getMessage() + ")");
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
/*     */   public static List<Ac54> basicCopyToEvent_Ac54(Object basicTable, Long eventId, String keyId, String personId) throws AppException {
/* 487 */     Ac54 eventTable = new Ac54();
/* 488 */     BeanInfo fromBeanInfo = null;
/* 489 */     BeanInfo toBeanInfo = null;
/*     */     try {
/* 491 */       fromBeanInfo = Introspector.getBeanInfo(basicTable.getClass(), Object.class);
/* 492 */       toBeanInfo = Introspector.getBeanInfo(eventTable.getClass(), Object.class);
/* 493 */       List<Ac54> eventLst = new ArrayList<Ac54>();
/* 494 */       PropertyDescriptor[] fromProperties = fromBeanInfo.getPropertyDescriptors();
/* 495 */       PropertyDescriptor[] toProperties = toBeanInfo.getPropertyDescriptors();
/* 496 */       Object newProValue = null;
/* 497 */       for (int i = 0; i < fromProperties.length; i++) {
/*     */         
/* 499 */         if (!fromProperties[i].getName().equalsIgnoreCase("ab02Data") && !fromProperties[i].getName().equalsIgnoreCase("ab31Set")) {
/*     */           
/* 501 */           if (fromProperties[i].getName().equalsIgnoreCase("aac001")) { newProValue = personId; }
/* 502 */           else { newProValue = fromProperties[i].getReadMethod().invoke(basicTable, new Object[0]); }
/* 503 */            if (newProValue != null && !newProValue.equals("")) {
/* 504 */             Ac54 ac54 = new Ac54();
/* 505 */             for (int j = 0; j < toProperties.length; j++) {
/*     */               
/* 507 */               String oldProperty = fromProperties[i].getName();
/* 508 */               String newProperty = toProperties[j].getName();
/* 509 */               if (newProperty.equalsIgnoreCase("aaz308")) {
/* 510 */                 ac54.setAaz308(eventId);
/*     */               }
/* 512 */               if (newProperty.equalsIgnoreCase("eaz075")) {
/* 513 */                 String seqcode = HBUtil.getSequence(keyId);
/* 514 */                 ac54.setEaz075(Long.valueOf(Long.parseLong(seqcode)));
/*     */               } 
/* 516 */               if (newProperty.equalsIgnoreCase("aaz312")) {
/* 517 */                 ac54.setAaz312(oldProperty.toUpperCase());
/*     */               }
/* 519 */               if (newProperty.equalsIgnoreCase("aaz313")) {
/* 520 */                 ac54.setAaz313(newProValue.toString());
/*     */               }
/* 522 */               if (j == toProperties.length - 1)
/* 523 */                 eventLst.add(ac54); 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/* 528 */       return eventLst;
/*     */     }
/* 530 */     catch (Exception ex) {
/*     */       
/* 532 */       throw new AppException("澶嶅埗鏁版嵁鍑洪敊(" + ex.getMessage() + ")");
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
/*     */   public static List<Ab34> basicCopyToEventForUpdate_Ab34(Object basicTable_Old, Object basicTable_New, Long eventId, String tableName) throws AppException {
/* 549 */     Ab34 eventTable = new Ab34();
/* 550 */     BeanInfo oldBeanInfo = null;
/* 551 */     BeanInfo newBeanInfo = null;
/* 552 */     BeanInfo toBeanInfo = null;
/*     */     
/*     */     try {
/* 555 */       oldBeanInfo = Introspector.getBeanInfo(basicTable_Old.getClass(), 
/* 556 */           Object.class);
/* 557 */       newBeanInfo = Introspector.getBeanInfo(basicTable_New.getClass(), 
/* 558 */           Object.class);
/* 559 */       toBeanInfo = Introspector.getBeanInfo(eventTable.getClass(), 
/* 560 */           Object.class);
/* 561 */       List<Ab34> eventLst = new ArrayList<Ab34>();
/* 562 */       PropertyDescriptor[] oleProperties = oldBeanInfo
/* 563 */         .getPropertyDescriptors();
/* 564 */       PropertyDescriptor[] newProperties = newBeanInfo
/* 565 */         .getPropertyDescriptors();
/* 566 */       PropertyDescriptor[] toProperties = toBeanInfo
/* 567 */         .getPropertyDescriptors();
/*     */       
/* 569 */       for (int i = 0; i < oleProperties.length; i++) {
/* 570 */         for (int j = 0; j < newProperties.length; j++) {
/* 571 */           if (oleProperties[i].getName().equals(newProperties[j].getName())) {
/*     */             
/* 573 */             if (oleProperties[i].getName().equalsIgnoreCase("aaz308")) {
/*     */               break;
/*     */             }
/*     */             
/* 577 */             if (isBasicClass(oleProperties[i].getPropertyType()) && isBasicClass(newProperties[j].getPropertyType())) {
/*     */               
/* 579 */               Object oldValue = oleProperties[i].getReadMethod().invoke(basicTable_Old, new Object[0]);
/* 580 */               Object newValue = newProperties[j].getReadMethod().invoke(basicTable_New, new Object[0]);
/* 581 */               if (oldValue == null) {
/* 582 */                 oldValue = "";
/*     */               }
/* 584 */               if (newValue != null && !newValue.toString().equalsIgnoreCase("null") && !newValue.toString().equalsIgnoreCase("") && !newValue.toString().equalsIgnoreCase(oldValue.toString())) {
/* 585 */                 CommonQueryBS query = new CommonQueryBS();
/* 586 */                 query.setConnection(HBUtil.getHBSession().connection());
/* 587 */                 String column_name = newProperties[j].getName().toUpperCase();
/* 588 */                 query.setQuerySQL("select s.comments from user_col_comments s where s.table_name ='" + tableName + "' and s.column_name ='" + column_name + "'");
/* 589 */                 Vector<?> vector = query.query();
/* 590 */                 String comments = null;
/* 591 */                 Iterator<?> iterator = vector.iterator();
/* 592 */                 if (iterator.hasNext()) {
/*     */                   
/* 594 */                   HashMap tmp = (HashMap)iterator.next();
/* 595 */                   comments = (String)tmp.get("comments");
/*     */                 } 
/* 597 */                 Ab34 ab34 = new Ab34();
/* 598 */                 String aaz045 = HBUtil.getSequence("SQ_AAZ045");
/*     */                 
/* 600 */                 for (int k = 0; k < toProperties.length; k++) {
/*     */                   
/* 602 */                   String toProperty = toProperties[k].getName();
/* 603 */                   if (toProperty.equalsIgnoreCase("aaz045")) {
/* 604 */                     ab34.setAaz045(Long.valueOf(Long.parseLong(aaz045)));
/*     */                   }
/* 606 */                   if (toProperty.equalsIgnoreCase("eae001")) {
/* 607 */                     ab34.setEae001(tableName);
/*     */                   }
/* 609 */                   if (toProperty.equalsIgnoreCase("aae122")) {
/* 610 */                     ab34.setAae122(oleProperties[i].getName().toUpperCase());
/*     */                   }
/* 612 */                   if (toProperty.equalsIgnoreCase("aae123")) {
/* 613 */                     ab34.setAae123(oldValue.toString());
/*     */                   }
/* 615 */                   if (toProperty.equalsIgnoreCase("aae124")) {
/* 616 */                     ab34.setAae124(newValue.toString());
/*     */                   }
/* 618 */                   if (toProperty.equalsIgnoreCase("aaz308")) {
/* 619 */                     ab34.setAaz308(eventId);
/*     */                   }
/* 621 */                   if (toProperty.equalsIgnoreCase("aae121")) {
/* 622 */                     ab34.setAae121(comments);
/*     */                   }
/* 624 */                   if (k == toProperties.length - 1)
/* 625 */                     eventLst.add(ab34); 
/*     */                 } 
/*     */               } 
/*     */               break;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/* 633 */       return eventLst;
/* 634 */     } catch (Exception e) {
/* 635 */       throw new AppException("灞炴€у鍒跺け璐?" + e.getMessage() + ")");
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
/*     */   public static List<Ac24> basicCopyToEventForUpdate_Ac24(Object basicTable_Old, Object basicTable_New, Long eventId, String tableName) throws AppException {
/* 652 */     Ac24 eventTable = new Ac24();
/* 653 */     BeanInfo oldBeanInfo = null;
/* 654 */     BeanInfo newBeanInfo = null;
/* 655 */     BeanInfo toBeanInfo = null;
/*     */     
/*     */     try {
/* 658 */       oldBeanInfo = Introspector.getBeanInfo(basicTable_Old.getClass(), 
/* 659 */           Object.class);
/* 660 */       newBeanInfo = Introspector.getBeanInfo(basicTable_New.getClass(), 
/* 661 */           Object.class);
/* 662 */       toBeanInfo = Introspector.getBeanInfo(eventTable.getClass(), 
/* 663 */           Object.class);
/* 664 */       List<Ac24> eventLst = new ArrayList<Ac24>();
/* 665 */       PropertyDescriptor[] oleProperties = oldBeanInfo
/* 666 */         .getPropertyDescriptors();
/* 667 */       PropertyDescriptor[] newProperties = newBeanInfo
/* 668 */         .getPropertyDescriptors();
/* 669 */       PropertyDescriptor[] toProperties = toBeanInfo
/* 670 */         .getPropertyDescriptors();
/*     */       
/* 672 */       for (int i = 0; i < oleProperties.length; i++) {
/* 673 */         for (int j = 0; j < newProperties.length; j++) {
/* 674 */           if (oleProperties[i].getName().equals(newProperties[j].getName())) {
/*     */             
/* 676 */             if (oleProperties[i].getName().equalsIgnoreCase("aaz308")) {
/*     */               break;
/*     */             }
/*     */             
/* 680 */             if (isBasicClass(oleProperties[i].getPropertyType()) && isBasicClass(newProperties[j].getPropertyType())) {
/*     */               
/* 682 */               Object oldValue = oleProperties[i].getReadMethod().invoke(basicTable_Old, new Object[0]);
/* 683 */               Object newValue = newProperties[j].getReadMethod().invoke(basicTable_New, new Object[0]);
/* 684 */               if (oldValue == null) {
/* 685 */                 oldValue = "";
/*     */               }
/* 687 */               if (newValue != null && !newValue.toString().equalsIgnoreCase("null") && !newValue.toString().equalsIgnoreCase("") && !newValue.toString().equalsIgnoreCase(oldValue.toString())) {
/* 688 */                 CommonQueryBS query = new CommonQueryBS();
/* 689 */                 query.setConnection(HBUtil.getHBSession().connection());
/* 690 */                 String column_name = newProperties[j].getName().toUpperCase();
/* 691 */                 query.setQuerySQL("select s.comments from user_col_comments s where s.table_name ='" + tableName + "' and s.column_name ='" + column_name + "'");
/* 692 */                 Vector<?> vector = query.query();
/* 693 */                 String comments = null;
/* 694 */                 Iterator<?> iterator = vector.iterator();
/* 695 */                 if (iterator.hasNext()) {
/*     */                   
/* 697 */                   HashMap tmp = (HashMap)iterator.next();
/* 698 */                   comments = (String)tmp.get("comments");
/*     */                 } 
/* 700 */                 Ac24 ac24 = new Ac24();
/* 701 */                 String aaz062 = HBUtil.getSequence("SQ_AAZ162");
/* 702 */                 for (int k = 0; k < toProperties.length; k++) {
/*     */                   
/* 704 */                   String toProperty = toProperties[k].getName();
/* 705 */                   if (toProperty.equalsIgnoreCase("aaz162")) {
/* 706 */                     ac24.setAaz162(Long.valueOf(Long.parseLong(aaz062)));
/*     */                   }
/* 708 */                   if (toProperty.equalsIgnoreCase("eae001")) {
/* 709 */                     ac24.setEae001(tableName);
/*     */                   }
/* 711 */                   if (toProperty.equalsIgnoreCase("aae122")) {
/* 712 */                     ac24.setAae122(oleProperties[i].getName().toUpperCase());
/*     */                   }
/* 714 */                   if (toProperty.equalsIgnoreCase("aae123")) {
/* 715 */                     ac24.setAae123(oldValue.toString());
/*     */                   }
/* 717 */                   if (toProperty.equalsIgnoreCase("aae124")) {
/* 718 */                     ac24.setAae124(newValue.toString());
/*     */                   }
/* 720 */                   if (toProperty.equalsIgnoreCase("aaz308")) {
/* 721 */                     ac24.setAaz308(eventId);
/*     */                   }
/* 723 */                   if (toProperty.equalsIgnoreCase("aae121")) {
/* 724 */                     ac24.setAae121(comments);
/*     */                   }
/* 726 */                   if (k == toProperties.length - 1) {
/* 727 */                     eventLst.add(ac24);
/*     */                   }
/*     */                 } 
/*     */               } 
/*     */               break;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/* 736 */       return eventLst;
/* 737 */     } catch (Exception e) {
/* 738 */       throw new AppException("灞炴€у鍒跺け璐?" + e.getMessage() + ")");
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
/*     */   
/*     */   public static void copy(Object fromObj, Object toObj) throws AppException {
/* 782 */     BeanInfo fromBeanInfo = null;
/* 783 */     BeanInfo toBeanInfo = null;
/*     */     
/*     */     try {
/* 786 */       fromBeanInfo = Introspector.getBeanInfo(fromObj.getClass(), 
/* 787 */           Object.class);
/* 788 */       toBeanInfo = Introspector.getBeanInfo(toObj.getClass(), 
/* 789 */           Object.class);
/*     */       
/* 791 */       PropertyDescriptor[] fromProperties = fromBeanInfo
/* 792 */         .getPropertyDescriptors();
/* 793 */       PropertyDescriptor[] toProperties = toBeanInfo
/* 794 */         .getPropertyDescriptors();
/* 795 */       Map<String, PropertyDescriptor> map = new HashMap<String, PropertyDescriptor>(fromProperties.length); int i;
/* 796 */       for (i = 0; i < fromProperties.length; i++) {
/* 797 */         map.put(fromProperties[i].getDisplayName().toLowerCase(), fromProperties[i]);
/*     */       }
/* 799 */       for (i = 0; i < toProperties.length; i++) {
/* 800 */         PropertyDescriptor toPropertie = toProperties[i];
/* 801 */         if (map.containsKey(toPropertie.getDisplayName().toLowerCase())) {
/*     */           
/* 803 */           PropertyDescriptor fromPropertie = map.get(toPropertie.getDisplayName().toLowerCase());
/* 804 */           Object fromValue = fromPropertie.getReadMethod().invoke(fromObj, new Object[0]);
/* 805 */           if (fromValue != null && !fromValue.toString().equalsIgnoreCase(""))
/*     */           {
/* 807 */             if (isBasicClass(fromPropertie.getPropertyType()) && isBasicClass(toPropertie.getPropertyType()) && fromPropertie.getPropertyType() == toPropertie.getPropertyType())
/* 808 */             { toPropertie.getWriteMethod().invoke(toObj, new Object[] { fromValue }); }
/* 809 */             else if (isBasicClass(fromPropertie.getPropertyType()) && 
/* 810 */               isBasicClass(toPropertie.getPropertyType()) && 
/* 811 */               fromPropertie.getPropertyType() != toPropertie.getPropertyType())
/* 812 */             { if (toPropertie.getPropertyType() == Long.class || toPropertie.getPropertyType() == long.class)
/*     */               {
/* 814 */                 if (fromValue.toString().indexOf("-") > 0) {
/*     */                   
/* 816 */                   if (fromValue.toString().length() > 7) {
/* 817 */                     toPropertie.getWriteMethod().invoke(toObj, new Object[] { DateUtil.strDateToNum(fromValue.toString().substring(0, 10)) });
/*     */                   } else {
/* 819 */                     toPropertie.getWriteMethod().invoke(toObj, new Object[] { DateUtil.strDateToNum(fromValue.toString().substring(0, 7)) });
/*     */                   } 
/* 821 */                 } else if (fromValue.getClass() == Date.class) {
/* 822 */                   toPropertie.getWriteMethod().invoke(toObj, new Object[] { DateUtil.strDateToNum(DateUtil.formatDate((Date)fromValue)) });
/*     */                 } else {
/* 824 */                   toPropertie.getWriteMethod().invoke(toObj, new Object[] { Long.valueOf(fromValue.toString()) });
/*     */                 }  } 
/* 826 */               if (toPropertie.getPropertyType() == Integer.class || toPropertie.getPropertyType() == int.class)
/* 827 */                 toPropertie.getWriteMethod().invoke(toObj, new Object[] { Integer.valueOf(fromValue.toString()) }); 
/* 828 */               if (toPropertie.getPropertyType() == Float.class || toPropertie.getPropertyType() == float.class)
/* 829 */                 toPropertie.getWriteMethod().invoke(toObj, new Object[] { Float.valueOf(fromValue.toString()) }); 
/* 830 */               if (toPropertie.getPropertyType() == Date.class)
/* 831 */                 if (fromValue.toString().length() <= 10 && fromValue.toString().length() >= 8) {
/* 832 */                   toPropertie.getWriteMethod().invoke(toObj, new Object[] { DateUtil.stringToDate(fromValue.toString().replaceAll("/", "").replaceAll("-", ""), "yyyyMMdd") });
/* 833 */                 } else if (fromValue.toString().length() < 8 && fromValue.toString().length() >= 6) {
/* 834 */                   toPropertie.getWriteMethod().invoke(toObj, new Object[] { DateUtil.stringToDate(fromValue.toString().replaceAll("/", "").replaceAll("-", ""), "yyyyMM") });
/* 835 */                 } else if (fromValue.toString().length() > 10) {
/* 836 */                   toPropertie.getWriteMethod().invoke(toObj, new Object[] { DateUtil.stringToDate(fromValue.toString(), "yyyy-MM-dd HH:mm:ss") });
/*     */                 }  
/* 838 */               if (toPropertie.getPropertyType() == Short.class || toPropertie.getPropertyType() == short.class)
/* 839 */                 toPropertie.getWriteMethod().invoke(toObj, new Object[] { Short.valueOf(fromValue.toString()) }); 
/* 840 */               if (toPropertie.getPropertyType() == Double.class || toPropertie.getPropertyType() == double.class)
/* 841 */                 toPropertie.getWriteMethod().invoke(toObj, new Object[] { Double.valueOf(fromValue.toString()) }); 
/* 842 */               if (toPropertie.getPropertyType() == String.class)
/* 843 */                 toPropertie.getWriteMethod().invoke(toObj, new Object[] { fromValue.toString() });  }  } 
/*     */         } 
/*     */       } 
/* 846 */     } catch (Exception e) {
/* 847 */       throw new AppException("灞炴€у鍒跺け璐?" + e.getMessage() + ")");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\loca\\util\CopyEventBean.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
