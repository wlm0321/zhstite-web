/*     */ package WEB.com.insigma.siis.local.business.transfer.util;
/*     */ 
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import java.lang.reflect.Field;
/*     */ import java.lang.reflect.ParameterizedType;
/*     */ import java.lang.reflect.Type;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CreatOne<E>
/*     */ {
/*     */   public List<E> JSONCreate1(String json, Class eCla, String addlast) throws Exception {
/*  22 */     JSONArray jList = JSONArray.fromObject(json);
/*  23 */     return JSONCreate1(jList, eCla, addlast);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<E> JSONCreate1(JSONArray json, Class eCla, String addlast) throws Exception {
/*  34 */     List<E> li = new ArrayList<E>();
/*  35 */     String s = "";
/*  36 */     if (addlast != null) {
/*  37 */       s = String.valueOf(s) + addlast;
/*     */     }
/*  39 */     for (int i = 0; i < json.size(); i++) {
/*  40 */       JSONObject jObj = json.getJSONObject(i);
/*  41 */       Object object = eCla.newInstance();
/*  42 */       Field[] f = object.getClass().getDeclaredFields();
/*  43 */       for (int j = 0; j < f.length; j++) {
/*  44 */         f[j].setAccessible(true);
/*     */         
/*  46 */         if (jObj.containsKey(String.valueOf(f[j].getName()) + s) && 
/*  47 */           jObj.getString(String.valueOf(f[j].getName()) + s) != null && !"".equals(jObj.getString(String.valueOf(f[j].getName()) + s)) && !"null".equals(jObj.getString(String.valueOf(f[j].getName()) + s)))
/*     */         {
/*     */ 
/*     */           
/*  51 */           if (f[j].getType().getSimpleName().equalsIgnoreCase("string")) {
/*  52 */             f[j].set(object, jObj.getString(String.valueOf(f[j].getName()) + s));
/*     */           
/*     */           }
/*  55 */           else if (f[j].getType().getSimpleName().equalsIgnoreCase("long")) {
/*  56 */             if (jObj.getString(String.valueOf(f[j].getName()) + s) != null && !"".equals(jObj.getString(String.valueOf(f[j].getName()) + s)))
/*     */             {
/*     */ 
/*     */               
/*  60 */               f[j].set(object, Long.valueOf(jObj.getLong(String.valueOf(f[j].getName()) + s)));
/*     */             }
/*     */           }
/*  63 */           else if (f[j].getType().getSimpleName().equalsIgnoreCase("double")) {
/*  64 */             if (jObj.getString(String.valueOf(f[j].getName()) + s) != null && !"".equals(jObj.getString(String.valueOf(f[j].getName()) + s)))
/*     */             {
/*     */ 
/*     */               
/*  68 */               f[j].set(object, Double.valueOf(jObj.getDouble(String.valueOf(f[j].getName()) + s)));
/*     */             }
/*     */           }
/*  71 */           else if (f[j].getType().getSimpleName().equalsIgnoreCase("char")) {
/*  72 */             f[j].set(object, Character.valueOf(jObj.getString(String.valueOf(f[j].getName()) + s).toCharArray()[0]));
/*     */           
/*     */           }
/*  75 */           else if (f[j].getType().getSimpleName().equalsIgnoreCase("Float")) {
/*  76 */             if (jObj.getString(String.valueOf(f[j].getName()) + s) != null && !"".equals(jObj.getString(String.valueOf(f[j].getName()) + s)))
/*     */             {
/*     */ 
/*     */               
/*  80 */               f[j].set(object, Float.valueOf(Float.parseFloat(jObj.getString(String.valueOf(f[j].getName()) + s))));
/*     */             }
/*     */           }
/*  83 */           else if (f[j].getType().getSimpleName().equalsIgnoreCase("short")) {
/*  84 */             if (jObj.getString(String.valueOf(f[j].getName()) + s) != null && !"".equals(jObj.getString(String.valueOf(f[j].getName()) + s)))
/*     */             {
/*     */ 
/*     */               
/*  88 */               f[j].set(object, Short.valueOf(Short.parseShort(jObj.getString(String.valueOf(f[j].getName()) + s))));
/*     */             }
/*     */           }
/*  91 */           else if (f[j].getType().getSimpleName().equalsIgnoreCase("boolean")) {
/*  92 */             if (jObj.getString(String.valueOf(f[j].getName()) + s) != null && !"".equals(jObj.getString(String.valueOf(f[j].getName()) + s)))
/*     */             {
/*     */ 
/*     */               
/*  96 */               f[j].set(object, Boolean.valueOf(jObj.getBoolean(String.valueOf(f[j].getName()) + s)));
/*     */             }
/*     */           }
/*  99 */           else if (f[j].getType().getSimpleName().equalsIgnoreCase("int")) {
/* 100 */             if (jObj.getString(String.valueOf(f[j].getName()) + s) != null && !"".equals(jObj.getString(String.valueOf(f[j].getName()) + s)))
/*     */             {
/*     */ 
/*     */               
/* 104 */               f[j].set(object, Integer.valueOf(jObj.getInt(String.valueOf(f[j].getName()) + s)));
/*     */             }
/*     */           }
/* 107 */           else if (f[j].getType().getSimpleName().equalsIgnoreCase("integer")) {
/* 108 */             if (jObj.getString(String.valueOf(f[j].getName()) + s) != null && !"".equals(jObj.getString(String.valueOf(f[j].getName()) + s)))
/*     */             {
/*     */ 
/*     */               
/* 112 */               f[j].set(object, Integer.valueOf(jObj.getInt(String.valueOf(f[j].getName()) + s)));
/*     */             }
/*     */           }
/* 115 */           else if (f[j].getType().getSimpleName().equalsIgnoreCase("Date") && 
/* 116 */             jObj.getString(String.valueOf(f[j].getName()) + s) != null && !"".equals(jObj.getString(String.valueOf(f[j].getName()) + s))) {
/*     */ 
/*     */ 
/*     */             
/* 120 */             String str = jObj.getString(String.valueOf(f[j].getName()) + s);
/* 121 */             str = str.replaceAll("T", " ");
/* 122 */             if (str.length() == 4) {
/* 123 */               f[j].set(object, DateFactory.tranDate(str, "yyyy"));
/*     */             
/*     */             }
/* 126 */             else if (str.length() == 6) {
/* 127 */               f[j].set(object, DateFactory.tranDate(str, "yyyyMM"));
/*     */             
/*     */             }
/* 130 */             else if (str.length() == 7) {
/* 131 */               f[j].set(object, DateFactory.tranDate(str, "yyyy-MM"));
/*     */             
/*     */             }
/* 134 */             else if (str.length() == 8) {
/* 135 */               f[j].set(object, DateFactory.tranDate(str, "yyyyMMdd"));
/*     */             
/*     */             }
/* 138 */             else if (str.length() == 10) {
/* 139 */               f[j].set(object, DateFactory.tranDate(str, "yyyy-MM-dd"));
/*     */             
/*     */             }
/* 142 */             else if (str.length() == 17) {
/* 143 */               f[j].set(object, DateFactory.tranDate(str, "yyyyMMdd HH:mm:ss"));
/*     */             
/*     */             }
/* 146 */             else if (str.length() == 19) {
/* 147 */               f[j].set(object, DateFactory.tranDate(str, "yyyy-MM-dd HH:mm:ss"));
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 154 */       li.add((E)object);
/*     */     } 
/* 156 */     return li;
/*     */   }
/*     */   
/*     */   public List<E> JSONtoBean(String jsonstr, Class eCla, String addlast) throws Exception {
/* 160 */     JSONArray json = JSONArray.fromObject(jsonstr);
/* 161 */     List<E> li = new ArrayList<E>();
/* 162 */     String s = "";
/* 163 */     if (addlast != null) {
/* 164 */       s = String.valueOf(s) + addlast;
/*     */     }
/* 166 */     for (int i = 0; i < json.size(); i++) {
/* 167 */       JSONObject jObj = json.getJSONObject(i);
/* 168 */       Object object = eCla.newInstance();
/* 169 */       Field[] f = object.getClass().getDeclaredFields();
/* 170 */       for (int j = 0; j < f.length; j++) {
/* 171 */         f[j].setAccessible(true);
/*     */         
/* 173 */         if (jObj.containsKey(String.valueOf(f[j].getName()) + s) && 
/* 174 */           jObj.getString(String.valueOf(f[j].getName()) + s) != null && !"".equals(jObj.getString(String.valueOf(f[j].getName()) + s)) && !"null".equals(jObj.getString(String.valueOf(f[j].getName()) + s))) {
/*     */ 
/*     */           
/* 177 */           System.out.println(String.valueOf(f[j].getType().getSimpleName()) + "---" + f[j].getName() + "---" + jObj.getString(String.valueOf(f[j].getName()) + s));
/* 178 */           if (f[j].getType().getSimpleName().equalsIgnoreCase("string")) {
/* 179 */             f[j].set(object, jObj.getString(String.valueOf(f[j].getName()) + s));
/*     */           
/*     */           }
/* 182 */           else if (f[j].getType().getSimpleName().equalsIgnoreCase("long")) {
/* 183 */             if (jObj.getString(String.valueOf(f[j].getName()) + s) != null && !"".equals(jObj.getString(String.valueOf(f[j].getName()) + s)))
/*     */             {
/*     */ 
/*     */               
/* 187 */               f[j].set(object, Long.valueOf(jObj.getLong(String.valueOf(f[j].getName()) + s)));
/*     */             }
/*     */           }
/* 190 */           else if (f[j].getType().getSimpleName().equalsIgnoreCase("double")) {
/* 191 */             if (jObj.getString(String.valueOf(f[j].getName()) + s) != null && !"".equals(jObj.getString(String.valueOf(f[j].getName()) + s)))
/*     */             {
/*     */ 
/*     */               
/* 195 */               f[j].set(object, Double.valueOf(jObj.getDouble(String.valueOf(f[j].getName()) + s)));
/*     */             }
/*     */           }
/* 198 */           else if (f[j].getType().getSimpleName().equalsIgnoreCase("char")) {
/* 199 */             f[j].set(object, Character.valueOf(jObj.getString(String.valueOf(f[j].getName()) + s).toCharArray()[0]));
/*     */           
/*     */           }
/* 202 */           else if (f[j].getType().getSimpleName().equalsIgnoreCase("Float")) {
/* 203 */             if (jObj.getString(String.valueOf(f[j].getName()) + s) != null && !"".equals(jObj.getString(String.valueOf(f[j].getName()) + s)))
/*     */             {
/*     */ 
/*     */               
/* 207 */               f[j].set(object, Float.valueOf(Float.parseFloat(jObj.getString(String.valueOf(f[j].getName()) + s))));
/*     */             }
/*     */           }
/* 210 */           else if (f[j].getType().getSimpleName().equalsIgnoreCase("short")) {
/* 211 */             if (jObj.getString(String.valueOf(f[j].getName()) + s) != null && !"".equals(jObj.getString(String.valueOf(f[j].getName()) + s)))
/*     */             {
/*     */ 
/*     */               
/* 215 */               f[j].set(object, Short.valueOf(Short.parseShort(jObj.getString(String.valueOf(f[j].getName()) + s))));
/*     */             }
/*     */           }
/* 218 */           else if (f[j].getType().getSimpleName().equalsIgnoreCase("boolean")) {
/* 219 */             if (jObj.getString(String.valueOf(f[j].getName()) + s) != null && !"".equals(jObj.getString(String.valueOf(f[j].getName()) + s)))
/*     */             {
/*     */ 
/*     */               
/* 223 */               f[j].set(object, Boolean.valueOf(jObj.getBoolean(String.valueOf(f[j].getName()) + s)));
/*     */             }
/*     */           }
/* 226 */           else if (f[j].getType().getSimpleName().equalsIgnoreCase("int")) {
/* 227 */             if (jObj.getString(String.valueOf(f[j].getName()) + s) != null && !"".equals(jObj.getString(String.valueOf(f[j].getName()) + s)))
/*     */             {
/*     */ 
/*     */               
/* 231 */               f[j].set(object, Integer.valueOf(jObj.getInt(String.valueOf(f[j].getName()) + s)));
/*     */             }
/*     */           }
/* 234 */           else if (f[j].getType().getSimpleName().equalsIgnoreCase("integer")) {
/* 235 */             if (jObj.getString(String.valueOf(f[j].getName()) + s) != null && !"".equals(jObj.getString(String.valueOf(f[j].getName()) + s)))
/*     */             {
/*     */               
/* 238 */               f[j].set(object, Integer.valueOf(jObj.getInt(String.valueOf(f[j].getName()) + s)));
/*     */             }
/*     */           } else {
/*     */             
/* 242 */             System.out.println("11");
/* 243 */             System.out.println(jObj.getString(String.valueOf(f[j].getName()) + s));
/* 244 */             if (f[j].getType().getSimpleName().equalsIgnoreCase("list") && jObj.get(String.valueOf(f[j].getName()) + s) != null && !"".equals(jObj.getString(String.valueOf(f[j].getName()) + s))) {
/*     */ 
/*     */               
/* 247 */               System.out.println(jObj.getString(String.valueOf(f[j].getName()) + s));
/* 248 */               ParameterizedType listGenericType = (ParameterizedType)f[j].getGenericType();
/* 249 */               Type[] listActualTypeArguments = listGenericType.getActualTypeArguments();
/* 250 */               if (listActualTypeArguments.length == 1) {
/* 251 */                 String[] str = listActualTypeArguments[listActualTypeArguments.length - 1].split(" ");
/* 252 */                 if (str.length == 2) {
/* 253 */                   Class<?> cla = Class.forName(str[1]);
/* 254 */                   f[j].set(object, JSONtoBean(jObj.getString(String.valueOf(f[j].getName()) + s), cla, s));
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */             
/* 259 */             if (f[j].getType().getSimpleName().equalsIgnoreCase("Date") && 
/* 260 */               jObj.getString(String.valueOf(f[j].getName()) + s) != null && !"".equals(jObj.getString(String.valueOf(f[j].getName()) + s))) {
/*     */ 
/*     */ 
/*     */               
/* 264 */               String str = jObj.getString(String.valueOf(f[j].getName()) + s);
/* 265 */               if (str.length() == 4) {
/* 266 */                 f[j].set(object, DateFactory.tranDate(str, "yyyy"));
/*     */               
/*     */               }
/* 269 */               else if (str.length() == 6) {
/* 270 */                 f[j].set(object, DateFactory.tranDate(str, "yyyyMM"));
/*     */               
/*     */               }
/* 273 */               else if (str.length() == 7) {
/* 274 */                 f[j].set(object, DateFactory.tranDate(str, "yyyy-MM"));
/*     */               
/*     */               }
/* 277 */               else if (str.length() == 8) {
/* 278 */                 f[j].set(object, DateFactory.tranDate(str, "yyyyMMdd"));
/*     */               
/*     */               }
/* 281 */               else if (str.length() == 10) {
/* 282 */                 f[j].set(object, DateFactory.tranDate(str, "yyyy-MM-dd"));
/*     */               
/*     */               }
/* 285 */               else if (str.length() == 17) {
/* 286 */                 f[j].set(object, DateFactory.tranDate(str, "yyyyMMdd HH:mm:ss"));
/*     */               
/*     */               }
/* 289 */               else if (str.length() == 19) {
/* 290 */                 f[j].set(object, DateFactory.tranDate(str, "yyyy-MM-dd HH:mm:ss"));
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 297 */       li.add((E)object);
/*     */     } 
/* 299 */     return li;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfe\\util\CreatOne.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
