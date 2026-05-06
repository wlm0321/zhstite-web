/*     */ package WEB.com.insigma.siis.local.business.common.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa1a;
/*     */ import com.insigma.siis.local.business.common.entity.Aa1aDto;
/*     */ import java.lang.reflect.Field;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Aa1aBS
/*     */ {
/*     */   public static void save6Obj(Object obj, Long aaz002, Long aaz308, String biaoji) {
/*  25 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  27 */     String json = JSONObject.fromObject(obj).toString();
/*     */     
/*  29 */     for (int i = 0;; i++) {
/*  30 */       Aa1a aa = new Aa1a();
/*  31 */       aa.setAaz002(aaz002);
/*  32 */       aa.setAaz308(aaz308);
/*  33 */       aa.setFlag("6");
/*  34 */       aa.setProname(biaoji);
/*  35 */       aa.setName((new StringBuilder(String.valueOf(i))).toString());
/*  36 */       if (json.length() <= 1700) {
/*  37 */         aa.setValue(json);
/*     */ 
/*     */         
/*  40 */         sess.save(aa);
/*     */         break;
/*     */       } 
/*  43 */       aa.setValue(json.substring(0, 1700));
/*  44 */       json = json.substring(1700);
/*     */       
/*  46 */       sess.save(aa);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void save6Str(String json, Long aaz002, Long aaz308, String biaoji) {
/*  51 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */     
/*  55 */     for (int i = 0;; i++) {
/*  56 */       Aa1a aa = new Aa1a();
/*  57 */       aa.setAaz002(aaz002);
/*  58 */       aa.setAaz308(aaz308);
/*  59 */       aa.setFlag("6");
/*  60 */       aa.setProname(biaoji);
/*  61 */       aa.setName((new StringBuilder(String.valueOf(i))).toString());
/*  62 */       if (json.length() <= 1700) {
/*  63 */         aa.setValue(json);
/*     */ 
/*     */         
/*  66 */         sess.save(aa);
/*     */         break;
/*     */       } 
/*  69 */       aa.setValue(json.substring(0, 1700));
/*  70 */       json = json.substring(1700);
/*  71 */       sess.save(aa);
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
/*     */   public static Aa1aDto getForm(Long aaz002, Long aaz308) {
/*  84 */     HBSession sess = HBUtil.getHBSession();
/*  85 */     List<Aa1a> li_Aala = sess.createQuery("from Aa1a where flag='6' and aaz002=" + aaz002 + " and aaz308=" + aaz308 + " order by to_number(name) asc").list();
/*     */     
/*  87 */     Aa1aDto dto = new Aa1aDto();
/*  88 */     dto.setJson("");
/*  89 */     for (int i = 0; i < li_Aala.size(); i++) {
/*  90 */       dto.setJson(String.valueOf(dto.getJson()) + ((Aa1a)li_Aala.get(i)).getValue());
/*  91 */       dto.setBiaoji(((Aa1a)li_Aala.get(i)).getProname());
/*     */     } 
/*  93 */     return dto;
/*     */   }
/*     */   public static String getbiaoji(Long aaz002, Long aaz308) {
/*  96 */     HBSession sess = HBUtil.getHBSession();
/*  97 */     List<Aa1a> li_Aala = sess.createQuery("from Aa1a where flag='6' and aaz002=" + aaz002 + " and aaz308=" + aaz308 + " order by name").list();
/*  98 */     if (li_Aala.size() > 0) {
/*  99 */       return ((Aa1a)li_Aala.get(0)).getProname();
/*     */     }
/* 101 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public static List<Aa1aDto> getForm(Long aaz002) {
/* 106 */     HBSession sess = HBUtil.getHBSession();
/* 107 */     List<Aa1a> li_Aala = sess.createQuery("from Aa1a where flag='6' and aaz002=" + aaz002 + "  order by name").list();
/*     */     
/* 109 */     List<Aa1aDto> li = new ArrayList<Aa1aDto>();
/* 110 */     Long aaz308 = Long.valueOf(0L);
/* 111 */     Aa1aDto dto = null;
/* 112 */     for (int i = 0; i < li_Aala.size(); i++) {
/*     */       
/* 114 */       if (aaz308 != ((Aa1a)li_Aala.get(i)).getAaz308()) {
/* 115 */         dto = new Aa1aDto();
/*     */       }
/*     */       
/* 118 */       dto.setJson(String.valueOf(dto.getJson()) + ((Aa1a)li_Aala.get(i)).getValue());
/* 119 */       dto.setBiaoji(((Aa1a)li_Aala.get(i)).getProname());
/* 120 */       li.add(dto);
/*     */     } 
/* 122 */     return li;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save1(Aa1a aa1a) {
/* 128 */     HBSession sess = HBUtil.getHBSession();
/* 129 */     sess.save(aa1a);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit1(Long aaz002) throws Exception {
/* 137 */     HBSession sess = HBUtil.getHBSession();
/* 138 */     CommonQueryBS common = new CommonQueryBS();
/*     */ 
/*     */     
/* 141 */     List<Aa1a> li_Aala = sess.createQuery("from Aa1a where flag='1' and aaz002=" + aaz002 + " order by aaz308").list();
/* 142 */     Long aaz308 = Long.valueOf(0L);
/* 143 */     String tabName = "";
/* 144 */     String set = "";
/*     */     
/* 146 */     String where = "";
/*     */     
/* 148 */     for (int i = 0; i < li_Aala.size(); i++) {
/*     */       
/* 150 */       if (aaz308 != ((Aa1a)li_Aala.get(i)).getAaz308()) {
/* 151 */         if (i == 0) {
/*     */           continue;
/*     */         }
/* 154 */         common.getPreparedStatement(sess.connection(), "update " + tabName + " set " + set + " where " + where).executeBatch();
/* 155 */         common.isColse();
/* 156 */         tabName = "";
/* 157 */         set = "";
/* 158 */         where = "";
/*     */       } 
/* 160 */       aaz308 = ((Aa1a)li_Aala.get(i)).getAaz308();
/* 161 */       if (!set.contains(((Aa1a)li_Aala.get(i)).getName()) && ((Aa1a)li_Aala.get(i)).getName() != null) {
/* 162 */         if (set.equals("")) {
/* 163 */           set = String.valueOf(((Aa1a)li_Aala.get(i)).getName()) + ((Aa1a)li_Aala.get(i)).getValue();
/*     */         } else {
/* 165 */           set = String.valueOf(set) + "," + ((Aa1a)li_Aala.get(i)).getName() + ((Aa1a)li_Aala.get(i)).getValue();
/*     */         } 
/*     */       }
/* 168 */       if (!where.contains(((Aa1a)li_Aala.get(i)).getProname()) && ((Aa1a)li_Aala.get(i)).getProname() != null)
/*     */       {
/* 170 */         if (where.equals("")) {
/* 171 */           where = String.valueOf(((Aa1a)li_Aala.get(i)).getProname()) + ((Aa1a)li_Aala.get(i)).getProvalue();
/*     */         } else {
/* 173 */           where = String.valueOf(where) + " and " + ((Aa1a)li_Aala.get(i)).getProname() + ((Aa1a)li_Aala.get(i)).getProvalue();
/*     */         } 
/*     */       }
/* 176 */       if (tabName.equals("")) {
/* 177 */         tabName = ((Aa1a)li_Aala.get(i)).getTabname();
/*     */       }
/* 179 */       if (i == li_Aala.size() - 1) {
/* 180 */         common.getPreparedStatement(sess.connection(), "update " + tabName + " set " + set + " where " + where).executeBatch();
/* 181 */         common.isColse();
/*     */       } 
/*     */       continue;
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
/*     */   public void save5Obj(Object e, String tabName, Long aaz002, Long aaz308, boolean prseno) throws Exception {
/* 195 */     String sql = "insert into " + tabName + "(";
/* 196 */     String values = "";
/* 197 */     Class<?> c = e.getClass();
/* 198 */     Field[] fs = c.getDeclaredFields();
/* 199 */     for (int i = 0; i < fs.length; i++) {
/* 200 */       Field field = fs[i];
/* 201 */       field.setAccessible(true);
/* 202 */       if (i == 0)
/* 203 */       { sql = String.valueOf(sql) + field.getName();
/* 204 */         if (field.get(e) == null || field.get(e).equals("null"))
/* 205 */         { values = (new StringBuilder(String.valueOf(values))).toString(); }
/* 206 */         else { values = String.valueOf(values) + field.get(e); }
/*     */         
/*     */          }
/* 209 */       else if (field.get(e) == null || field.get(e).equals("null"))
/* 210 */       { values = String.valueOf(values) + ","; }
/* 211 */       else { values = String.valueOf(values) + "," + field.get(e); }
/*     */     
/*     */     } 
/* 214 */     if (prseno) {
/* 215 */       sql = String.valueOf(sql) + ", prseno";
/* 216 */       values = String.valueOf(values) + HBUtil.getSequence("sb_prseno").toString();
/*     */     } 
/* 218 */     Aa1a aa = new Aa1a();
/* 219 */     aa.setAaz002(aaz002);
/* 220 */     aa.setAaz308(aaz308);
/* 221 */     aa.setValue(String.valueOf(sql) + ") values(" + values + ")");
/* 222 */     aa.setFlag("2");
/* 223 */     aa.setTabname(tabName);
/* 224 */     HBSession sess = HBUtil.getHBSession();
/* 225 */     sess.save(aa);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit5(Long aaz002) throws Exception {
/* 233 */     HBSession sess = HBUtil.getHBSession();
/* 234 */     CommonQueryBS common = new CommonQueryBS();
/* 235 */     List<Aa1a> li_Aala = sess.createQuery("from Aa1a where flag='5' and aaz002=" + aaz002).list();
/* 236 */     for (int i = 0; i < li_Aala.size(); i++) {
/* 237 */       common.getPreparedStatement(sess.connection(), ((Aa1a)li_Aala.get(i)).getValue()).executeBatch();
/* 238 */       common.isColse();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit2(Long aaz002) throws Exception {
/* 247 */     HBSession sess = HBUtil.getHBSession();
/* 248 */     CommonQueryBS common = new CommonQueryBS();
/* 249 */     List<Aa1a> li_Aala = sess.createQuery("from Aa1a where flag='2' and aaz002=" + aaz002 + " order by aaz308").list();
/* 250 */     Long aaz308 = Long.valueOf(0L);
/* 251 */     String clo = "";
/* 252 */     String tabName = "";
/* 253 */     String values = "";
/* 254 */     for (int i = 0; i < li_Aala.size(); i++) {
/*     */       
/* 256 */       if (aaz308 != ((Aa1a)li_Aala.get(i)).getAaz308() && 
/* 257 */         i != 0) {
/* 258 */         common.getPreparedStatement(sess.connection(), "insert into " + tabName + " (" + clo + ") values(" + values + ")").executeBatch();
/* 259 */         common.isColse();
/* 260 */         clo = "";
/* 261 */         tabName = "";
/* 262 */         values = "";
/*     */       } 
/*     */       
/* 265 */       aaz308 = ((Aa1a)li_Aala.get(i)).getAaz308();
/* 266 */       if (clo.equals("")) {
/* 267 */         clo = ((Aa1a)li_Aala.get(i)).getName();
/* 268 */         values = ((Aa1a)li_Aala.get(i)).getValue();
/*     */       } else {
/* 270 */         clo = String.valueOf(clo) + "," + ((Aa1a)li_Aala.get(i)).getName();
/* 271 */         values = String.valueOf(values) + "," + ((Aa1a)li_Aala.get(i)).getValue();
/*     */       } 
/*     */ 
/*     */       
/* 275 */       if (i == li_Aala.size() - 1) {
/* 276 */         common.getPreparedStatement(sess.connection(), "insert into " + tabName + " (" + clo + ") values(" + values + ")").executeBatch();
/* 277 */         common.isColse();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit4(Long aaz002) throws Exception {
/* 287 */     HBSession sess = HBUtil.getHBSession();
/* 288 */     CommonQueryBS common = new CommonQueryBS();
/*     */     
/* 290 */     List<Aa1a> li_Aala = sess.createQuery("from Aa1a where flag='4' and aaz002=" + aaz002 + " order by aaz308").list();
/* 291 */     Long aaz308 = Long.valueOf(0L);
/* 292 */     String tabName = "";
/* 293 */     String set = "";
/* 294 */     String where = "";
/* 295 */     for (int i = 0; i < li_Aala.size(); i++) {
/* 296 */       if (aaz308 != ((Aa1a)li_Aala.get(i)).getAaz308() && 
/* 297 */         i == 0) {
/* 298 */         common.getPreparedStatement(sess.connection(), "update " + tabName + " set " + set + " where " + where).executeBatch();
/* 299 */         common.isColse();
/* 300 */         tabName = "";
/* 301 */         set = "";
/* 302 */         where = "";
/*     */       } 
/*     */       
/* 305 */       aaz308 = ((Aa1a)li_Aala.get(i)).getAaz308();
/* 306 */       if (!set.contains(((Aa1a)li_Aala.get(i)).getName()) && ((Aa1a)li_Aala.get(i)).getName() != null) {
/* 307 */         if (set.equals("")) {
/* 308 */           set = String.valueOf(((Aa1a)li_Aala.get(i)).getName()) + ((Aa1a)li_Aala.get(i)).getValue();
/*     */         } else {
/* 310 */           set = String.valueOf(set) + "," + ((Aa1a)li_Aala.get(i)).getName() + ((Aa1a)li_Aala.get(i)).getValue();
/*     */         } 
/*     */       }
/* 313 */       if (((Aa1a)li_Aala.get(i)).getProvalue() != null && ((Aa1a)li_Aala.get(i)).getProvalue().equals("") && 
/* 314 */         where.equals("")) {
/* 315 */         where = ((Aa1a)li_Aala.get(i)).getProvalue();
/*     */       }
/*     */       
/* 318 */       if (tabName.equals("")) {
/* 319 */         tabName = ((Aa1a)li_Aala.get(i)).getTabname();
/*     */       }
/* 321 */       if (i == li_Aala.size() - 1) {
/* 322 */         common.getPreparedStatement(sess.connection(), "update " + tabName + " set " + set + " where " + where).executeBatch();
/* 323 */         common.isColse();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\Aa1aBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
