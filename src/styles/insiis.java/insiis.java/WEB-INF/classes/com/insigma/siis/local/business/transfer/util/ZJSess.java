/*     */ package WEB.com.insigma.siis.local.business.transfer.util;
/*     */ 
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import java.lang.reflect.Field;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ZJSess<T>
/*     */ {
/*     */   public List<T> sel2(Class cla, List<T> aaa, String sql) throws Exception {
/*  20 */     HBSession sess = HBUtil.getHBSession();
/*  21 */     Field[] fileds = cla.getDeclaredFields();
/*  22 */     List<Object> it = sess.createSQLQuery(sql).list();
/*  23 */     for (int i = 0; i < it.size(); i++) {
/*  24 */       Object a = cla.newInstance();
/*  25 */       Field[] fil2 = it.getClass().getDeclaredFields();
/*  26 */       for (int j = 0; j < fileds.length; j++) {
/*  27 */         Field fu = cla.getDeclaredField(fileds[j].getName());
/*  28 */         Field fu2 = null;
/*     */         try {
/*  30 */           fu2 = cla.getDeclaredField(fileds[j].getName());
/*  31 */         } catch (Exception e) {
/*     */           continue;
/*     */         } 
/*     */         
/*  35 */         fu.setAccessible(true);
/*  36 */         fu2.setAccessible(true);
/*  37 */         if (it.get(i) == null) {
/*     */           continue;
/*     */         }
/*  40 */         String str = fu2.get(it.get(i)).toString();
/*  41 */         if (str == null) {
/*     */           continue;
/*     */         }
/*  44 */         if (("".equals(str) || "null".equals(str)) && !fu.getType().getSimpleName().equalsIgnoreCase("String")) {
/*     */           continue;
/*     */         }
/*     */         
/*  48 */         if (fu.getType().getSimpleName().equalsIgnoreCase("Long"))
/*  49 */         { fu.set(a, Long.valueOf(Long.parseLong(str))); }
/*  50 */         else if (fu.getType().getSimpleName().equalsIgnoreCase("double"))
/*  51 */         { fu.set(a, Double.valueOf(Double.parseDouble(str))); }
/*  52 */         else if (fu.getType().getSimpleName().equalsIgnoreCase("int") || fu.getType().getSimpleName().equalsIgnoreCase("integer"))
/*  53 */         { fu.set(a, Integer.valueOf(Integer.parseInt(str))); }
/*  54 */         else if (fu.getType().getSimpleName().equalsIgnoreCase("date"))
/*  55 */         { if (str.length() == 4) {
/*  56 */             fu.set(a, DateFactory.tranDate(str, "yyyy"));
/*     */             continue;
/*     */           } 
/*  59 */           if (str.length() == 6) {
/*  60 */             fu.set(a, DateFactory.tranDate(str, "yyyyMM"));
/*     */             continue;
/*     */           } 
/*  63 */           if (str.length() == 7) {
/*  64 */             fu.set(a, DateFactory.tranDate(str, "yyyy-MM"));
/*     */             continue;
/*     */           } 
/*  67 */           if (str.length() == 8) {
/*  68 */             fu.set(a, DateFactory.tranDate(str, "yyyyMMdd"));
/*     */             continue;
/*     */           } 
/*  71 */           if (str.length() == 10) {
/*  72 */             fu.set(a, DateFactory.tranDate(str, "yyyy-MM-dd"));
/*     */             continue;
/*     */           } 
/*  75 */           if (str.length() == 17) {
/*  76 */             fu.set(a, DateFactory.tranDate(str, "yyyyMMdd HH:mm:ss"));
/*     */             continue;
/*     */           } 
/*  79 */           if (str.length() == 19) {
/*  80 */             fu.set(a, DateFactory.tranDate(str, "yyyy-MM-dd HH:mm:ss"));
/*     */             continue;
/*     */           }  }
/*  83 */         else if (fu.getType().getSimpleName().equalsIgnoreCase("char"))
/*  84 */         { fu.set(a, Character.valueOf(str.toCharArray()[0])); }
/*  85 */         else if (fu.getType().getSimpleName().equalsIgnoreCase("Float"))
/*  86 */         { fu.set(a, Float.valueOf(Float.parseFloat(str))); }
/*  87 */         else if (fu.getType().getSimpleName().equalsIgnoreCase("short"))
/*  88 */         { fu.set(a, Short.valueOf(Short.parseShort(str))); }
/*  89 */         else if (fu.getType().getSimpleName().equalsIgnoreCase("boolean"))
/*  90 */         { fu.set(a, Boolean.valueOf(Boolean.parseBoolean(str))); }
/*  91 */         else if (fu.getType().getSimpleName().equalsIgnoreCase("String"))
/*  92 */         { fu.set(a, str); }
/*  93 */         else { fu.set(a, str); }
/*     */         
/*  95 */         aaa.add((T)a);
/*     */         continue;
/*     */       } 
/*     */     } 
/*  99 */     return aaa;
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
/*     */   public List<T> sel(Class cla, String sql) throws Exception {
/* 115 */     List<T> aaa = new ArrayList<T>();
/* 116 */     HBSession sess = HBUtil.getHBSession();
/* 117 */     Field[] fileds = cla.getDeclaredFields();
/* 118 */     String head = "select  ";
/* 119 */     for (int i = 0; i < fileds.length; i++) {
/* 120 */       Field field = fileds[i];
/* 121 */       if (i != fileds.length - 1)
/* 122 */       { head = String.valueOf(head) + field.getName() + ","; }
/* 123 */       else { head = String.valueOf(head) + field.getName() + " from("; }
/*     */     
/* 125 */     }  sql = String.valueOf(head) + sql + ")";
/* 126 */     System.out.println(sql);
/* 127 */     List<Object[]> it = sess.createSQLQuery(sql).list();
/*     */     
/* 129 */     for (int j = 0; j < it.size(); j++) {
/*     */       
/* 131 */       Object a = cla.newInstance();
/*     */       
/* 133 */       for (int k = 0; k < fileds.length; k++) {
/* 134 */         Field fu = cla.getDeclaredField(fileds[k].getName());
/* 135 */         fu.setAccessible(true);
/* 136 */         if (fu.getType().getSimpleName().equalsIgnoreCase("Long")) {
/*     */           
/* 138 */           if (((Object[])it.get(j))[k] != null && !"".equals(((Object[])it.get(j))[k].toString()))
/*     */           {
/*     */             
/* 141 */             fu.set(a, Long.valueOf(Long.parseLong(((Object[])it.get(j))[k].toString())));
/*     */           }
/* 143 */         } else if (fu.getType().getSimpleName().equalsIgnoreCase("double")) {
/*     */           
/* 145 */           if (((Object[])it.get(j))[k] != null && !"".equals(((Object[])it.get(j))[k].toString()))
/*     */           {
/*     */             
/* 148 */             fu.set(a, Double.valueOf(Double.parseDouble(((Object[])it.get(j))[k].toString())));
/*     */           }
/* 150 */         } else if (fu.getType().getSimpleName().equalsIgnoreCase("int") || fu.getType().getSimpleName().equalsIgnoreCase("integer")) {
/*     */           
/* 152 */           if (((Object[])it.get(j))[k] != null && !"".equals(((Object[])it.get(j))[k].toString()))
/*     */           {
/*     */             
/* 155 */             fu.set(a, Integer.valueOf(Integer.parseInt(((Object[])it.get(j))[k].toString())));
/*     */           }
/* 157 */         } else if (fu.getType().getSimpleName().equalsIgnoreCase("date")) {
/*     */           
/* 159 */           if (((Object[])it.get(j))[k] != null && !"".equals(((Object[])it.get(j))[k].toString())) {
/*     */ 
/*     */             
/* 162 */             String str = ((Object[])it.get(j))[k].toString();
/* 163 */             if (str.length() == 4) {
/* 164 */               fu.set(a, DateFactory.tranDate(str, "yyyy"));
/*     */             
/*     */             }
/* 167 */             else if (str.length() == 6) {
/* 168 */               fu.set(a, DateFactory.tranDate(str, "yyyyMM"));
/*     */             
/*     */             }
/* 171 */             else if (str.length() == 7) {
/* 172 */               fu.set(a, DateFactory.tranDate(str, "yyyy-MM"));
/*     */             
/*     */             }
/* 175 */             else if (str.length() == 8) {
/* 176 */               fu.set(a, DateFactory.tranDate(str, "yyyyMMdd"));
/*     */             
/*     */             }
/* 179 */             else if (str.length() == 10) {
/* 180 */               fu.set(a, DateFactory.tranDate(str, "yyyy-MM-dd"));
/*     */             
/*     */             }
/* 183 */             else if (str.length() == 17) {
/* 184 */               fu.set(a, DateFactory.tranDate(str, "yyyyMMdd HH:mm:ss"));
/*     */             
/*     */             }
/* 187 */             else if (str.length() == 19) {
/* 188 */               fu.set(a, DateFactory.tranDate(str, "yyyy-MM-dd HH:mm:ss"));
/*     */             }
/*     */           
/*     */           } 
/* 192 */         } else if (fu.getType().getSimpleName().equalsIgnoreCase("char")) {
/*     */           
/* 194 */           if (((Object[])it.get(j))[k] != null && !"".equals(((Object[])it.get(j))[k].toString()))
/*     */           {
/*     */             
/* 197 */             fu.set(a, Character.valueOf(((Object[])it.get(j))[k].toString().toCharArray()[0]));
/*     */           }
/* 199 */         } else if (fu.getType().getSimpleName().equalsIgnoreCase("Float")) {
/*     */           
/* 201 */           if (((Object[])it.get(j))[k] != null && !"".equals(((Object[])it.get(j))[k].toString()))
/*     */           {
/*     */             
/* 204 */             fu.set(a, Float.valueOf(Float.parseFloat(((Object[])it.get(j))[k].toString())));
/*     */           }
/* 206 */         } else if (fu.getType().getSimpleName().equalsIgnoreCase("short")) {
/*     */           
/* 208 */           if (((Object[])it.get(j))[k] != null && !"".equals(((Object[])it.get(j))[k].toString()))
/*     */           {
/*     */             
/* 211 */             fu.set(a, Short.valueOf(Short.parseShort(((Object[])it.get(j))[k].toString())));
/*     */           }
/* 213 */         } else if (fu.getType().getSimpleName().equalsIgnoreCase("boolean")) {
/*     */           
/* 215 */           if (((Object[])it.get(j))[k] != null && !"".equals(((Object[])it.get(j))[k].toString()))
/*     */           {
/*     */             
/* 218 */             fu.set(a, Boolean.valueOf(Boolean.parseBoolean(((Object[])it.get(j))[k].toString())));
/*     */           }
/* 220 */         } else if (fu.getType().getSimpleName().equalsIgnoreCase("String")) {
/*     */           
/* 222 */           if (((Object[])it.get(j))[k] != null && !"".equals(((Object[])it.get(j))[k].toString()))
/*     */           {
/*     */             
/* 225 */             fu.set(a, ((Object[])it.get(j))[k].toString()); } 
/*     */         } else {
/* 227 */           fu.set(a, ((Object[])it.get(j))[k]);
/*     */         } 
/* 229 */       }  aaa.add((T)a);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 236 */     return aaa;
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
/*     */   public static void save(Map<String, Object> map) throws Exception {
/* 248 */     HBSession sess = HBUtil.getHBSession();
/* 249 */     for (Map.Entry<String, Object> entry : map.entrySet()) {
/* 250 */       Object obj = entry.getValue();
/* 251 */       String str1 = "";
/* 252 */       String str2 = "";
/* 253 */       Class<?> cla = obj.getClass();
/* 254 */       Field[] fields = cla.getDeclaredFields();
/* 255 */       for (int j = 0; j < fields.length; j++) {
/* 256 */         Field field = fields[j];
/* 257 */         field.setAccessible(true);
/* 258 */         if (field.get(obj) != null)
/* 259 */           if (str1.equals("")) {
/* 260 */             str1 = field.getName();
/* 261 */             String str3 = field.getType().getSimpleName();
/* 262 */             if (str3.equalsIgnoreCase("long") || str3.equalsIgnoreCase("int") || str3.equalsIgnoreCase("double"))
/* 263 */             { Object object = field.get(obj); }
/*     */             
/* 265 */             else if (str3.equalsIgnoreCase("Date"))
/* 266 */             { SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
/* 267 */               str2 = "to_date ( '" + sdf.format((Date)field.get(obj)) + "' , 'YYYY-MM-DD HH24:MI:SS' )"; }
/* 268 */             else { str2 = "'" + field.get(obj) + "'"; }
/*     */           
/*     */           } else {
/* 271 */             str1 = String.valueOf(str1) + "," + field.getName();
/* 272 */             String str3 = field.getType().getSimpleName();
/* 273 */             if (str3.equalsIgnoreCase("long") || str3.equalsIgnoreCase("int") || str3.equalsIgnoreCase("double"))
/* 274 */             { str2 = String.valueOf(str2) + "," + field.get(obj); }
/*     */             
/* 276 */             else if (str3.equalsIgnoreCase("Date"))
/* 277 */             { SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
/* 278 */               str2 = String.valueOf(str2) + ",to_date ( '" + sdf.format((Date)field.get(obj)) + "' , 'YYYY-MM-DD HH24:MI:SS' )"; }
/* 279 */             else { str2 = String.valueOf(str2) + ",'" + field.get(obj) + "'"; }
/*     */           
/*     */           }  
/*     */       } 
/* 283 */       String sql = "insert into " + (String)entry.getKey() + "(" + str1 + ") values(" + str2 + ")";
/* 284 */       System.out.println(sql);
/* 285 */       sess.createSQLQuery(sql).executeUpdate();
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
/*     */   public static void save(Object obj) throws Exception {
/* 298 */     HBSession sess = HBUtil.getHBSession();
/* 299 */     String str1 = "";
/* 300 */     String str2 = "";
/* 301 */     Class<?> cla = obj.getClass();
/* 302 */     Field[] fields = cla.getDeclaredFields();
/* 303 */     for (int j = 0; j < fields.length; j++) {
/* 304 */       Field field = fields[j];
/* 305 */       field.setAccessible(true);
/* 306 */       if (field.get(obj) != null)
/* 307 */         if (str1.equals("")) {
/* 308 */           str1 = field.getName();
/* 309 */           String str3 = field.getType().getSimpleName();
/* 310 */           if (str3.equalsIgnoreCase("long") || str3.equalsIgnoreCase("int") || str3.equalsIgnoreCase("double"))
/* 311 */           { Object object = field.get(obj); }
/*     */           
/* 313 */           else if (str3.equalsIgnoreCase("Date"))
/* 314 */           { SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH24:MI:SS");
/* 315 */             str2 = "to_date ( '" + sdf.format((Date)field.get(obj)) + "' , 'YYYY-MM-DD HH24:MI:SS' )"; }
/* 316 */           else { str2 = "'" + field.get(obj) + "'"; }
/*     */         
/*     */         } else {
/* 319 */           str1 = String.valueOf(str1) + "," + field.getName();
/* 320 */           String str3 = field.getType().getSimpleName();
/* 321 */           if (str3.equalsIgnoreCase("long") || str3.equalsIgnoreCase("int") || str3.equalsIgnoreCase("double"))
/* 322 */           { str2 = String.valueOf(str2) + "," + field.get(obj); }
/*     */           
/* 324 */           else if (str3.equalsIgnoreCase("Date"))
/* 325 */           { SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
/* 326 */             str2 = String.valueOf(str2) + ",to_date ( '" + sdf.format((Date)field.get(obj)) + "' , 'YYYY-MM-DD HH24:MI:SS' )"; }
/* 327 */           else { str2 = String.valueOf(str2) + ",'" + field.get(obj) + "'"; }
/*     */         
/*     */         }  
/*     */     } 
/* 331 */     String sql = "insert into " + cla.getSimpleName() + "(" + str1 + ") values(" + str2 + ")";
/* 332 */     System.out.println(sql);
/* 333 */     sess.createSQLQuery(sql).executeUpdate();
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
/*     */   public static void save(String tableName, Object obj) throws Exception {
/* 346 */     HBSession sess = HBUtil.getHBSession();
/* 347 */     String str1 = "";
/* 348 */     String str2 = "";
/* 349 */     Class<?> cla = obj.getClass();
/* 350 */     Field[] fields = cla.getDeclaredFields();
/* 351 */     for (int j = 0; j < fields.length; j++) {
/* 352 */       Field field = fields[j];
/* 353 */       field.setAccessible(true);
/* 354 */       if (field.get(obj) != null)
/* 355 */         if (str1.equals("")) {
/* 356 */           str1 = field.getName();
/* 357 */           String str3 = field.getType().getSimpleName();
/* 358 */           if (str3.equalsIgnoreCase("long") || str3.equalsIgnoreCase("int") || str3.equalsIgnoreCase("double"))
/* 359 */           { Object object = field.get(obj); }
/*     */           
/* 361 */           else if (str3.equalsIgnoreCase("Date"))
/* 362 */           { SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH24:MI:SS");
/* 363 */             str2 = "to_date ( '" + sdf.format((Date)field.get(obj)) + "' , 'YYYY-MM-DD HH24:MI:SS' )"; }
/* 364 */           else { str2 = "'" + field.get(obj) + "'"; }
/*     */         
/*     */         } else {
/* 367 */           str1 = String.valueOf(str1) + "," + field.getName();
/* 368 */           String str3 = field.getType().getSimpleName();
/* 369 */           if (str3.equalsIgnoreCase("long") || str3.equalsIgnoreCase("int") || str3.equalsIgnoreCase("double"))
/* 370 */           { str2 = String.valueOf(str2) + "," + field.get(obj); }
/*     */           
/* 372 */           else if (str3.equalsIgnoreCase("Date"))
/* 373 */           { SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
/* 374 */             str2 = String.valueOf(str2) + ",to_date ( '" + sdf.format((Date)field.get(obj)) + "' , 'YYYY-MM-DD HH24:MI:SS' )"; }
/* 375 */           else { str2 = String.valueOf(str2) + ",'" + field.get(obj) + "'"; }
/*     */         
/*     */         }  
/*     */     } 
/* 379 */     String sql = "insert into " + tableName + "(" + str1 + ") values(" + str2 + ")";
/* 380 */     System.out.println(sql);
/* 381 */     sess.createSQLQuery(sql).executeUpdate();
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
/*     */   public static void save(List<Object> list) throws Exception {
/* 394 */     HBSession sess = HBUtil.getHBSession();
/* 395 */     for (Object entry : list) {
/* 396 */       Object obj = entry;
/* 397 */       String str1 = "";
/* 398 */       String str2 = "";
/* 399 */       Class<?> cla = obj.getClass();
/* 400 */       Field[] fields = cla.getDeclaredFields();
/* 401 */       for (int j = 0; j < fields.length; j++) {
/* 402 */         Field field = fields[j];
/* 403 */         field.setAccessible(true);
/* 404 */         if (field.get(obj) != null)
/* 405 */           if (str1.equals("")) {
/* 406 */             str1 = field.getName();
/* 407 */             String str3 = field.getType().getSimpleName();
/* 408 */             if (str3.equalsIgnoreCase("long") || str3.equalsIgnoreCase("int") || str3.equalsIgnoreCase("double"))
/* 409 */             { Object object = field.get(obj); }
/*     */             
/* 411 */             else if (str3.equalsIgnoreCase("Date"))
/* 412 */             { SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH24:MI:SS");
/* 413 */               str2 = "to_date ( '" + sdf.format((Date)field.get(obj)) + "' , 'YYYY-MM-DD HH24:MI:SS' )"; }
/* 414 */             else { str2 = "'" + field.get(obj) + "'"; }
/*     */           
/*     */           } else {
/* 417 */             str1 = String.valueOf(str1) + "," + field.getName();
/* 418 */             String str3 = field.getType().getSimpleName();
/* 419 */             if (str3.equalsIgnoreCase("long") || str3.equalsIgnoreCase("int") || str3.equalsIgnoreCase("double"))
/* 420 */             { str2 = String.valueOf(str2) + "," + field.get(obj); }
/*     */             
/* 422 */             else if (str3.equalsIgnoreCase("Date"))
/* 423 */             { SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
/* 424 */               str2 = String.valueOf(str2) + ",to_date ( '" + sdf.format((Date)field.get(obj)) + "' , 'YYYY-MM-DD HH24:MI:SS' )"; }
/* 425 */             else { str2 = String.valueOf(str2) + ",'" + field.get(obj) + "'"; }
/*     */           
/*     */           }  
/*     */       } 
/* 429 */       String sql = "insert into " + cla.getSimpleName() + "(" + str1 + ") values(" + str2 + ")";
/* 430 */       System.out.println(sql);
/* 431 */       sess.createSQLQuery(sql).executeUpdate();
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
/*     */   public static void update(Map<String, Object> map, Object obj) throws Exception {
/* 446 */     HBSession sess = HBUtil.getHBSession();
/* 447 */     String str1 = "";
/* 448 */     String str2 = "";
/* 449 */     Class<?> cla = obj.getClass();
/* 450 */     String sql = "update " + cla.getSimpleName() + " set ";
/* 451 */     Field[] fields = cla.getDeclaredFields();
/* 452 */     for (int j = 0; j < fields.length; j++) {
/* 453 */       Field field = fields[j];
/* 454 */       field.setAccessible(true);
/* 455 */       if (field.get(obj) != null)
/* 456 */         if (str1.equals("")) {
/* 457 */           str1 = String.valueOf(field.getName()) + " = ";
/* 458 */           String str3 = field.getType().getSimpleName();
/* 459 */           if (str3.equalsIgnoreCase("long") || str3.equalsIgnoreCase("int") || str3.equalsIgnoreCase("double"))
/* 460 */           { str1 = String.valueOf(str1) + field.get(obj); }
/*     */           
/* 462 */           else if (str3.equalsIgnoreCase("Date"))
/* 463 */           { SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH24:MI:SS");
/* 464 */             str1 = String.valueOf(str1) + "to_date ( '" + sdf.format((Date)field.get(obj)) + "' , 'YYYY-MM-DD HH24:MI:SS' )"; }
/* 465 */           else { str1 = String.valueOf(str1) + "'" + field.get(obj) + "'"; }
/*     */         
/*     */         } else {
/* 468 */           str1 = String.valueOf(str1) + "," + field.getName() + " = ";
/* 469 */           String str3 = field.getType().getSimpleName();
/* 470 */           if (str3.equalsIgnoreCase("long") || str3.equalsIgnoreCase("int") || str3.equalsIgnoreCase("double"))
/* 471 */           { str1 = String.valueOf(str1) + field.get(obj); }
/*     */           
/* 473 */           else if (str3.equalsIgnoreCase("Date"))
/* 474 */           { SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
/* 475 */             str1 = String.valueOf(str1) + "to_date ( '" + sdf.format((Date)field.get(obj)) + "' , 'YYYY-MM-DD HH24:MI:SS' )"; }
/* 476 */           else { str1 = String.valueOf(str1) + "'" + field.get(obj) + "'"; }
/*     */         
/*     */         }  
/*     */     } 
/* 480 */     for (Map.Entry<String, Object> entry : map.entrySet()) {
/* 481 */       String str3 = entry.getValue().getClass().getSimpleName();
/* 482 */       if (str2.equals("")) {
/* 483 */         str2 = " where " + (String)entry.getKey() + " = ";
/* 484 */         if (str3.equalsIgnoreCase("long") || str3.equalsIgnoreCase("int") || str3.equalsIgnoreCase("double")) {
/* 485 */           str2 = (String)entry.getValue(); continue;
/* 486 */         }  if (str3.equalsIgnoreCase("Date")) {
/* 487 */           SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH24:MI:SS");
/* 488 */           str2 = String.valueOf(str2) + "to_date ( '" + sdf.format((Date)entry.getValue()) + "' , 'YYYY-MM-DD HH24:MI:SS' )"; continue;
/* 489 */         }  str2 = String.valueOf(str2) + "'" + entry.getValue() + "'"; continue;
/*     */       } 
/* 491 */       str2 = String.valueOf(str2) + "," + (String)entry.getKey() + " = ";
/* 492 */       if (str3.equalsIgnoreCase("long") || str3.equalsIgnoreCase("int") || str3.equalsIgnoreCase("double")) {
/* 493 */         str2 = String.valueOf(str2) + entry.getValue(); continue;
/*     */       } 
/* 495 */       if (str3.equalsIgnoreCase("Date")) {
/* 496 */         SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
/* 497 */         str2 = String.valueOf(str2) + "to_date ( '" + sdf.format((Date)entry.getValue()) + "' , 'YYYY-MM-DD HH24:MI:SS' )"; continue;
/* 498 */       }  str2 = String.valueOf(str2) + "'" + entry.getValue() + "'";
/*     */     } 
/*     */     
/* 501 */     sql = String.valueOf(sql) + str1 + str2;
/* 502 */     System.out.println(sql);
/* 503 */     sess.createSQLQuery(sql).executeUpdate();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void update(String tiaojian, Object obj) throws Exception {
/* 512 */     HBSession sess = HBUtil.getHBSession();
/* 513 */     String str1 = "";
/* 514 */     String str2 = "";
/* 515 */     Class<?> cla = obj.getClass();
/* 516 */     String sql = "update " + cla.getSimpleName() + " set ";
/* 517 */     Field[] fields = cla.getDeclaredFields();
/* 518 */     for (int j = 0; j < fields.length; j++) {
/* 519 */       Field field = fields[j];
/* 520 */       field.setAccessible(true);
/* 521 */       if (field.get(obj) != null)
/* 522 */         if (str1.equals("")) {
/* 523 */           str1 = String.valueOf(field.getName()) + "=";
/* 524 */           String str3 = field.getType().getSimpleName();
/* 525 */           if (str3.equalsIgnoreCase("long") || str3.equalsIgnoreCase("int") || str3.equalsIgnoreCase("double"))
/* 526 */           { str1 = String.valueOf(str1) + field.get(obj); }
/*     */           
/* 528 */           else if (str3.equalsIgnoreCase("Date"))
/* 529 */           { SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH24:MI:SS");
/* 530 */             str1 = String.valueOf(str1) + "to_date ( '" + sdf.format((Date)field.get(obj)) + "' , 'YYYY-MM-DD HH24:MI:SS' )"; }
/* 531 */           else { str1 = String.valueOf(str1) + "'" + field.get(obj) + "'"; }
/*     */         
/*     */         } else {
/* 534 */           str1 = String.valueOf(str1) + "," + field.getName() + "=";
/* 535 */           String str3 = field.getType().getSimpleName();
/* 536 */           if (str3.equalsIgnoreCase("long") || str3.equalsIgnoreCase("int") || str3.equalsIgnoreCase("double"))
/* 537 */           { str1 = String.valueOf(str1) + field.get(obj); }
/*     */           
/* 539 */           else if (str3.equalsIgnoreCase("Date"))
/* 540 */           { SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
/* 541 */             str1 = String.valueOf(str1) + "to_date ( '" + sdf.format((Date)field.get(obj)) + "' , 'YYYY-MM-DD HH24:MI:SS' )"; }
/* 542 */           else { str1 = String.valueOf(str1) + "'" + field.get(obj) + "'"; }
/*     */         
/*     */         }  
/*     */     } 
/* 546 */     if (!tiaojian.equals("") || tiaojian != null) {
/* 547 */       sql = String.valueOf(sql) + str1 + " where " + tiaojian;
/*     */     } else {
/* 549 */       sql = String.valueOf(sql) + str1;
/* 550 */     }  System.out.println(sql);
/* 551 */     sess.createSQLQuery(sql).executeUpdate();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void update(String tiaojian, String tableName, Object obj) throws Exception {
/* 561 */     HBSession sess = HBUtil.getHBSession();
/* 562 */     String str1 = "";
/* 563 */     String str2 = "";
/* 564 */     Class<?> cla = obj.getClass();
/* 565 */     String sql = "update " + tableName + " set ";
/* 566 */     Field[] fields = cla.getDeclaredFields();
/* 567 */     for (int j = 0; j < fields.length; j++) {
/* 568 */       Field field = fields[j];
/* 569 */       field.setAccessible(true);
/* 570 */       if (field.get(obj) != null)
/* 571 */         if (str1.equals("")) {
/* 572 */           str1 = String.valueOf(field.getName()) + "=";
/* 573 */           String str3 = field.getType().getSimpleName();
/* 574 */           if (str3.equalsIgnoreCase("long") || str3.equalsIgnoreCase("int") || str3.equalsIgnoreCase("double"))
/* 575 */           { str1 = String.valueOf(str1) + field.get(obj); }
/*     */           
/* 577 */           else if (str3.equalsIgnoreCase("Date"))
/* 578 */           { SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH24:MI:SS");
/* 579 */             str1 = String.valueOf(str1) + "to_date ( '" + sdf.format((Date)field.get(obj)) + "' , 'YYYY-MM-DD HH24:MI:SS' )"; }
/* 580 */           else { str1 = String.valueOf(str1) + "'" + field.get(obj) + "'"; }
/*     */         
/*     */         } else {
/* 583 */           str1 = String.valueOf(str1) + "," + field.getName() + "=";
/* 584 */           String str3 = field.getType().getSimpleName();
/* 585 */           if (str3.equalsIgnoreCase("long") || str3.equalsIgnoreCase("int") || str3.equalsIgnoreCase("double"))
/* 586 */           { str1 = String.valueOf(str1) + field.get(obj); }
/*     */           
/* 588 */           else if (str3.equalsIgnoreCase("Date"))
/* 589 */           { SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
/* 590 */             str1 = String.valueOf(str1) + "to_date ( '" + sdf.format((Date)field.get(obj)) + "' , 'YYYY-MM-DD HH24:MI:SS' )"; }
/* 591 */           else { str1 = String.valueOf(str1) + "'" + field.get(obj) + "'"; }
/*     */         
/*     */         }  
/*     */     } 
/* 595 */     if (!tiaojian.equals("") || tiaojian != null) {
/* 596 */       sql = String.valueOf(sql) + str1 + " where " + tiaojian;
/*     */     } else {
/* 598 */       sql = String.valueOf(sql) + str1;
/* 599 */     }  System.out.println(sql);
/* 600 */     sess.createSQLQuery(sql).executeUpdate();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfe\\util\ZJSess.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
