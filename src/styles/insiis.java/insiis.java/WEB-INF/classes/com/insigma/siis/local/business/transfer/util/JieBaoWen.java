/*     */ package WEB.com.insigma.siis.local.business.transfer.util;
/*     */ 
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import java.lang.reflect.Field;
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
/*     */ public class JieBaoWen<T, E>
/*     */ {
/*     */   public List<T> JieOne(String baowen, Class cla) throws Exception {
/*  18 */     String[] str1 = baowen.split("]");
/*  19 */     if (str1.length == 1) {
/*  20 */       throw new Exception(str1[0]);
/*     */     }
/*  22 */     String[] str2 = str1[2].split("\\[");
/*  23 */     if (str2.length == 2 && str2[0].equals("\n")) throw new Exception("鏈煡璇㈠埌鏁版嵁"); 
/*  24 */     String[] str3 = str2[0].split("\n");
/*  25 */     List<T> li = new ArrayList<T>();
/*  26 */     for (int i = 1; i < str3.length; i++) {
/*  27 */       li.add(creatObject(str3[i], cla));
/*     */     }
/*  29 */     return li;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<T> JieTwo(String baowen, Class cla) throws Exception {
/*  34 */     JSONObject jsonData = JSONObject.fromObject(baowen);
/*  35 */     JSONObject data = (JSONObject)jsonData.get("DATA");
/*     */     
/*  37 */     JSONArray datasarray = data.getJSONArray(cla.getSimpleName().replace("DTO", ""));
/*  38 */     List<T> li = new ArrayList<T>();
/*  39 */     for (int i = 0; i < datasarray.size(); i++) {
/*  40 */       T tdto = (T)JSONObject.toBean(datasarray.getJSONObject(i), cla);
/*  41 */       li.add(tdto);
/*     */     } 
/*     */     
/*  44 */     return li;
/*     */   }
/*     */   
/*     */   public T JieOne(String baowen, Class cla, Long aaz002) throws Exception {
/*  48 */     Object object = cla.newInstance();
/*     */     
/*  50 */     Field[] f = object.getClass().getDeclaredFields();
/*     */     
/*  52 */     if (baowen.contains("||||||||||"))
/*  53 */       baowen = baowen.replaceAll("\\|\\|\\|\\|\\|\\|\\|\\|\\|\\|", "| | | | | | | | | |"); 
/*  54 */     if (baowen.contains("|||||||||"))
/*  55 */       baowen = baowen.replaceAll("\\|\\|\\|\\|\\|\\|\\|\\|\\|", "| | | | | | | | |"); 
/*  56 */     if (baowen.contains("||||||||"))
/*  57 */       baowen = baowen.replaceAll("\\|\\|\\|\\|\\|\\|\\|\\|", "| | | | | | | |"); 
/*  58 */     if (baowen.contains("|||||||"))
/*  59 */       baowen = baowen.replaceAll("\\|\\|\\|\\|\\|\\|\\|", "| | | | | | |"); 
/*  60 */     if (baowen.contains("||||||"))
/*  61 */       baowen = baowen.replaceAll("\\|\\|\\|\\|\\|\\|", "| | | | | |"); 
/*  62 */     if (baowen.contains("|||||"))
/*  63 */       baowen = baowen.replaceAll("\\|\\|\\|\\|\\|", "| | | | |"); 
/*  64 */     if (baowen.contains("||||"))
/*  65 */       baowen = baowen.replaceAll("\\|\\|\\|\\|", "| | | |"); 
/*  66 */     if (baowen.contains("|||"))
/*  67 */       baowen = baowen.replaceAll("\\|\\|\\|", "| | |"); 
/*  68 */     if (baowen.contains("||")) {
/*  69 */       baowen = baowen.replaceAll("\\|\\|", "| |");
/*     */     }
/*  71 */     String[] str4 = baowen.split("\\|");
/*  72 */     for (int i = 0; i < str4.length; i++) {
/*  73 */       if (!str4[0].equals("") && str4[0] != null) {
/*  74 */         f[i].setAccessible(true);
/*  75 */         if (str4[i] == null || str4[i].equals("") || str4[i].equals(" ")) {
/*  76 */           f[i].set(object, (Object)null);
/*     */         } else {
/*     */           
/*  79 */           if (f[i].getName().equals("aae140")) {
/*  80 */             str4[i] = DateFactory.getAae140He(str4[i]);
/*     */           }
/*  82 */           if (f[i].getType().getSimpleName().equals("String")) {
/*  83 */             f[i].set(object, str4[i]);
/*     */           }
/*  85 */           if (f[i].getType().getSimpleName().equals("Long")) {
/*  86 */             str4[i] = str4[i].replaceAll("-", "");
/*  87 */             if (str4[i] == null || str4[i].equals("") || str4[i].equals("鏃?) || str4[i].equals("null")) {
/*  88 */               f[i].set(object, Long.valueOf(0L));
/*     */             } else {
/*  90 */               f[i].set(object, Long.valueOf(Long.parseLong(str4[i])));
/*     */             } 
/*     */           } 
/*  93 */           if (f[i].getType().getSimpleName().equals("Double")) {
/*  94 */             if (str4[i] == null || str4[i].equals("") || str4[i].equals("鏃?) || str4[i].equals("null")) {
/*  95 */               f[i].set(object, Double.valueOf(0.0D));
/*     */             } else {
/*  97 */               f[i].set(object, Double.valueOf(Double.parseDouble(str4[i])));
/*     */             } 
/*     */           }
/* 100 */           if (i == str4.length - 1 && f.length > str4.length)
/* 101 */             for (int j = i + 1; j < f.length; j++) {
/* 102 */               if (f[j].getName().equals("baowen")) {
/* 103 */                 f[j].setAccessible(true);
/* 104 */                 f[j].set(object, baowen);
/*     */               } 
/*     */             }  
/*     */         } 
/*     */       } 
/* 109 */     }  return (T)object;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Object> Jietwo(String baowen, Class t, Class e) throws Exception {
/* 114 */     List<Object> li_ob = new ArrayList();
/* 115 */     List<T> li = new ArrayList<T>();
/* 116 */     List<E> li2 = new ArrayList<E>();
/* 117 */     String aa = "\n\\[IC90]\n";
/* 118 */     String bb = "\n\\[IC91]\n";
/* 119 */     String cc = "\n\\[SITRBEND]";
/* 120 */     String[] str1 = baowen.split(aa);
/* 121 */     String[] str2 = str1[1].split(bb);
/* 122 */     String[] str2f = str2[0].split("\n");
/* 123 */     for (int i = 0; i < str2f.length; i++) {
/* 124 */       li.add(creatObject(str2f[i], t));
/*     */     }
/* 126 */     String[] str3 = str2[1].split(cc);
/* 127 */     String[] str3f = str3[0].split("\n");
/* 128 */     for (int j = 0; j < str3f.length; j++) {
/* 129 */       li2.add(creatObject2(str3f[j], e));
/*     */     }
/* 131 */     li_ob.add(li);
/* 132 */     li_ob.add(li2);
/* 133 */     return li_ob;
/*     */   }
/*     */   
/*     */   public T creatObject(String baowen, Class cla) throws Exception {
/* 137 */     Object object = cla.newInstance();
/*     */     
/* 139 */     Field[] f = object.getClass().getDeclaredFields();
/*     */     
/* 141 */     if (baowen.contains("||||||||||"))
/* 142 */       baowen = baowen.replaceAll("\\|\\|\\|\\|\\|\\|\\|\\|\\|\\|", "| | | | | | | | | |"); 
/* 143 */     if (baowen.contains("|||||||||"))
/* 144 */       baowen = baowen.replaceAll("\\|\\|\\|\\|\\|\\|\\|\\|\\|", "| | | | | | | | |"); 
/* 145 */     if (baowen.contains("||||||||"))
/* 146 */       baowen = baowen.replaceAll("\\|\\|\\|\\|\\|\\|\\|\\|", "| | | | | | | |"); 
/* 147 */     if (baowen.contains("|||||||"))
/* 148 */       baowen = baowen.replaceAll("\\|\\|\\|\\|\\|\\|\\|", "| | | | | | |"); 
/* 149 */     if (baowen.contains("||||||"))
/* 150 */       baowen = baowen.replaceAll("\\|\\|\\|\\|\\|\\|", "| | | | | |"); 
/* 151 */     if (baowen.contains("|||||"))
/* 152 */       baowen = baowen.replaceAll("\\|\\|\\|\\|\\|", "| | | | |"); 
/* 153 */     if (baowen.contains("||||"))
/* 154 */       baowen = baowen.replaceAll("\\|\\|\\|\\|", "| | | |"); 
/* 155 */     if (baowen.contains("|||"))
/* 156 */       baowen = baowen.replaceAll("\\|\\|\\|", "| | |"); 
/* 157 */     if (baowen.contains("||")) {
/* 158 */       baowen = baowen.replaceAll("\\|\\|", "| |");
/*     */     }
/* 160 */     String[] str4 = baowen.split("\\|");
/* 161 */     for (int i = 0; i < str4.length; i++) {
/* 162 */       f[i].setAccessible(true);
/* 163 */       if (str4[i] == null || str4[i].equals("") || str4[i].equals(" ")) {
/* 164 */         f[i].set(object, (Object)null);
/* 165 */         if (i == str4.length - 1 && f.length > str4.length) {
/* 166 */           for (int j = i + 1; j < f.length; j++) {
/* 167 */             if (f[j].getName().equals("baowen")) {
/* 168 */               f[j].setAccessible(true);
/* 169 */               f[j].set(object, baowen);
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } else {
/*     */         
/* 175 */         if (f[i].getName().equals("aae140")) {
/* 176 */           str4[i] = DateFactory.getAae140He(str4[i]);
/*     */         }
/* 178 */         if (f[i].getType().getSimpleName().equals("String")) {
/* 179 */           f[i].set(object, str4[i]);
/*     */         }
/* 181 */         if (f[i].getType().getSimpleName().equals("Long")) {
/* 182 */           str4[i] = str4[i].replaceAll("-", "");
/* 183 */           if (str4[i] == null || str4[i].equals("") || str4[i].equals("鏃?) || str4[i].equals("null")) {
/* 184 */             f[i].set(object, Long.valueOf(0L));
/*     */           } else {
/* 186 */             f[i].set(object, Long.valueOf(Long.parseLong(str4[i])));
/*     */           } 
/*     */         } 
/* 189 */         if (f[i].getType().getSimpleName().equals("Double")) {
/* 190 */           if (str4[i] == null || str4[i].equals("") || str4[i].equals("鏃?) || str4[i].equals("null")) {
/* 191 */             f[i].set(object, Double.valueOf(0.0D));
/*     */           } else {
/* 193 */             f[i].set(object, Double.valueOf(Double.parseDouble(str4[i])));
/*     */           } 
/*     */         }
/* 196 */         if (i == str4.length - 1 && f.length > str4.length)
/* 197 */           for (int j = i + 1; j < f.length; j++) {
/* 198 */             if (f[j].getName().equals("baowen")) {
/* 199 */               f[j].setAccessible(true);
/* 200 */               f[j].set(object, baowen);
/*     */             } 
/*     */           }  
/*     */       } 
/*     */     } 
/* 205 */     return (T)object;
/*     */   }
/*     */   
/*     */   public E creatObject2(String baowen, Class cla) throws Exception {
/* 209 */     Object object = cla.newInstance();
/*     */     
/* 211 */     Field[] f = object.getClass().getDeclaredFields();
/*     */     
/* 213 */     if (baowen.contains("|||||||||||"))
/* 214 */       baowen = baowen.replaceAll("\\|\\|\\|\\|\\|\\|\\|\\|\\|\\|\\|", "| | | | | | | | | | |"); 
/* 215 */     if (baowen.contains("||||||||||"))
/* 216 */       baowen = baowen.replaceAll("\\|\\|\\|\\|\\|\\|\\|\\|\\|\\|", "| | | | | | | | | |"); 
/* 217 */     if (baowen.contains("|||||||||"))
/* 218 */       baowen = baowen.replaceAll("\\|\\|\\|\\|\\|\\|\\|\\|\\|", "| | | | | | | | |"); 
/* 219 */     if (baowen.contains("||||||||"))
/* 220 */       baowen = baowen.replaceAll("\\|\\|\\|\\|\\|\\|\\|\\|", "| | | | | | | |"); 
/* 221 */     if (baowen.contains("|||||||"))
/* 222 */       baowen = baowen.replaceAll("\\|\\|\\|\\|\\|\\|\\|", "| | | | | | |"); 
/* 223 */     if (baowen.contains("||||||"))
/* 224 */       baowen = baowen.replaceAll("\\|\\|\\|\\|\\|\\|", "| | | | | |"); 
/* 225 */     if (baowen.contains("|||||"))
/* 226 */       baowen = baowen.replaceAll("\\|\\|\\|\\|\\|", "| | | | |"); 
/* 227 */     if (baowen.contains("||||"))
/* 228 */       baowen = baowen.replaceAll("\\|\\|\\|\\|", "| | | |"); 
/* 229 */     if (baowen.contains("|||"))
/* 230 */       baowen = baowen.replaceAll("\\|\\|\\|", "| | |"); 
/* 231 */     if (baowen.contains("||")) {
/* 232 */       baowen = baowen.replaceAll("\\|\\|", "| |");
/*     */     }
/* 234 */     String[] str4 = baowen.split("\\|");
/* 235 */     for (int i = 0; i < str4.length; i++) {
/* 236 */       f[i].setAccessible(true);
/* 237 */       if (str4[i] == null || str4[i].equals("") || str4[i].equals(" ")) {
/* 238 */         f[i].set(object, (Object)null);
/* 239 */         if (i == str4.length - 1 && f.length > str4.length) {
/* 240 */           for (int j = i + 1; j < f.length; j++) {
/* 241 */             if (f[j].getName().equals("baowen")) {
/* 242 */               f[j].setAccessible(true);
/* 243 */               f[j].set(object, baowen);
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } else {
/*     */         
/* 249 */         if (f[i].getName().equals("aae140")) {
/* 250 */           str4[i] = DateFactory.getAae140He(str4[i]);
/*     */         }
/* 252 */         if (f[i].getType().getSimpleName().equals("String")) {
/* 253 */           f[i].set(object, str4[i]);
/*     */         }
/* 255 */         if (f[i].getType().getSimpleName().equals("Long")) {
/* 256 */           str4[i] = str4[i].replaceAll("-", "");
/* 257 */           if (str4[i] == null || str4[i].equals("") || str4[i].equals("鏃?) || str4[i].equals("null")) {
/* 258 */             f[i].set(object, Long.valueOf(0L));
/*     */           } else {
/* 260 */             f[i].set(object, Long.valueOf(Long.parseLong(str4[i])));
/*     */           } 
/*     */         } 
/* 263 */         if (f[i].getType().getSimpleName().equals("Double")) {
/* 264 */           if (str4[i] == null || str4[i].equals("") || str4[i].equals("鏃?) || str4[i].equals("null")) {
/* 265 */             f[i].set(object, Double.valueOf(0.0D));
/*     */           } else {
/* 267 */             f[i].set(object, Double.valueOf(Double.parseDouble(str4[i])));
/*     */           } 
/*     */         }
/* 270 */         if (i == str4.length - 1 && f.length > str4.length)
/* 271 */           for (int j = i + 1; j < f.length; j++) {
/* 272 */             if (f[j].getName().equals("baowen")) {
/* 273 */               f[j].setAccessible(true);
/* 274 */               f[j].set(object, baowen);
/*     */             } 
/*     */           }  
/*     */       } 
/*     */     } 
/* 279 */     return (E)object;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfe\\util\JieBaoWen.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
