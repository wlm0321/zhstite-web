/*     */ package WEB.com.insigma.siis.local.module.codingstandard.printstatement;
/*     */ 
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.module.codingstandard.printstatement.PrintForm;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.itextpdf.text.pdf.AcroFields;
/*     */ import com.itextpdf.text.pdf.BaseFont;
/*     */ import com.itextpdf.text.pdf.PdfReader;
/*     */ import com.itextpdf.text.pdf.PdfStamper;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileOutputStream;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Vector;
/*     */ import javax.servlet.ServletOutputStream;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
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
/*     */ public class PrintStatementVS
/*     */   extends VSSupport
/*     */ {
/*     */   public static void pdfExport(String templateFile, String targetFile, Map<String, String> fieldMap) throws Exception {
/*  72 */     PdfReader reader = null;
/*  73 */     PdfStamper stamp = null;
/*     */     
/*     */     try {
/*  76 */       reader = new PdfReader(templateFile);
/*     */ 
/*     */       
/*  79 */       stamp = new PdfStamper(reader, new FileOutputStream(targetFile));
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  84 */       BaseFont bf = BaseFont.createFont("STSong-Light", "UniGB-UCS2-H", false);
/*     */ 
/*     */ 
/*     */       
/*  88 */       AcroFields form = stamp.getAcroFields();
/*  89 */       form.addSubstitutionFont(bf);
/*     */ 
/*     */       
/*  92 */       for (String key : fieldMap.keySet()) {
/*  93 */         form.setField(key, fieldMap.get(key));
/*  94 */         form.setField(key, fieldMap.get(key));
/*     */       } 
/*     */       
/*  97 */       stamp.setFormFlattening(true);
/*     */     
/*     */     }
/* 100 */     catch (Exception e) {
/* 101 */       e.printStackTrace();
/* 102 */       throw new Exception("杞寲PDF澶辫触", e);
/*     */     } finally {
/* 104 */       if (stamp != null) {
/*     */         try {
/* 106 */           stamp.close();
/* 107 */         } catch (Exception exception) {}
/*     */       }
/* 109 */       if (reader != null) {
/*     */         try {
/* 111 */           reader.close();
/* 112 */         } catch (Exception exception) {}
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void printa(String eac001, HttpServletResponse response1) throws Exception {
/*     */     String xian, xx, xian2, xx2;
/* 121 */     HBSession sess = HBUtil.getHBSession();
/* 122 */     String gai001 = eac001;
/*     */     
/* 124 */     StringBuffer sql = new StringBuffer();
/* 125 */     sql.append("select a.gai001,a.gai002,a.gai003,a.gai004,a.gai005,a.gai006,a.gai007,a.gai008,a.gai009,a.gai010,a.gai011,a.gai012,a.gai013,a.gai014,a.gai015,a.gai016,a.gai017,a.gai018,a.gai019,a.gai020,a.gai021,a.gai022,a.gai023,a.gai024,a.gai025,a.gai026,a.gai027,a.gai028,a.gai029,a.gai030,a.gai031,a.gai032, b.gaj001,b.gaj002,b.gaj003,b.gaj004,b.gaj005,b.gaj006,c.gak001,c.gak002,c.gak003,c.gak004,c.gak005,c.gak006,c.gak007,c.gak008,c.gak009,c.gak010,c.gak011,c.gak012,c.gak013,c.gak014,c.gak015,c.gak016,c.gak017,c.gak018,c.gak019,c.gak020,c.gak021,c.gak022,c.gak023,c.gak024,c.gak025,c.gak026,c.gak027,c.gak028,c.gak029,c.gak030,c.gak031,c.gak032,c.gak033,c.gak034,c.gak035,c.gak036,c.gak037,c.gak038,c.gak039,c.gak040,c.gak041,c.gak042,c.gak043,c.gak044,c.gak045,c.gak046,c.gak047,d.gal001,d.gal002,d.gal003,d.gal004,d.gal005,d.gal006,d.gal007,d.gal008,d.gal009,d.gal010,d.gal011,d.gal012,d.gal013,d.gal014,d.gal015,d.gal016,d.gal017,d.gal018,d.gal019,d.gal020,d.gal021,d.gal022,d.gal023,d.gal024,d.gal025,d.gal026,d.gal027,d.gal028,d.gal029,d.gal030,d.gal031,d.gal032,d.gal033,d.gal034,d.gal035,d.gal036,d.gal037,d.gal038,d.gal039,d.gal040,d.gal041,d.gal042,d.gal043,d.gal044,d.gal045,d.gal046,d.gal047,d.gal048,d.gal049,d.gal050,d.gal051,d.gal052,d.gal053,d.gal054,d.gal055,d.gal056,d.gal057,d.gal058,d.gal059,d.gal060,d.gal061,d.gal062,d.gal063,d.gal064,d.gal065,d.gal066,d.gal067,d.gal068,d.gal069,d.gal070,d.gal071,d.gal072,d.gal073,d.gal074,d.gal075,d.gal076,d.gal077,d.gal078,d.gal079,d.gal080,d.gal081,d.gal082,d.gal083,d.gal084,d.gal085,d.gal086,d.gal087,d.gal088,d.gal089,d.gal090,d.gal091,d.gal092,d.gal093,d.gal094,d.gal095,d.gal096,d.gal097  from gb09 a,gb10 b,gb11 c,gb12 d where a.aaz216=b.aaz216 and b.aaz216=c.aaz216 and c.aaz216=d.aaz216 and a.gai005=" + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 133 */         gai001);
/*     */ 
/*     */     
/* 136 */     CommonQueryBS query = new CommonQueryBS();
/* 137 */     query.setConnection(sess.connection());
/* 138 */     query.setQuerySQL(sql.toString());
/* 139 */     Vector<?> vector = query.query();
/* 140 */     Iterator<?> iterator = vector.iterator();
/* 141 */     List<PrintForm> list = new ArrayList<PrintForm>();
/* 142 */     if (iterator.hasNext()) {
/* 143 */       while (iterator.hasNext()) {
/* 144 */         HashMap tmp = (HashMap)iterator.next();
/* 145 */         PrintForm dto = new PrintForm();
/* 146 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 147 */         list.add(dto);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 152 */     Map<String, String> map = new HashMap<String, String>();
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
/* 164 */     SimpleDateFormat ft = new SimpleDateFormat("yyyy-MM-dd");
/* 165 */     SimpleDateFormat ft1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
/* 166 */     map.put("fill_2", ((PrintForm)list.get(0)).getGai001().toString());
/* 167 */     map.put("fill_3", ((PrintForm)list.get(0)).getGai002());
/* 168 */     map.put("fill_4", ((PrintForm)list.get(0)).getGai003());
/* 169 */     map.put("fill_5", ((PrintForm)list.get(0)).getGai004());
/* 170 */     map.put("fill_6", ((PrintForm)list.get(0)).getGai005());
/* 171 */     map.put("fill_7", ((PrintForm)list.get(0)).getGai006());
/*     */     
/* 173 */     String Fill8 = ft.format(((PrintForm)list.get(0)).getGai007());
/* 174 */     String y1 = Fill8.split("-")[0];
/* 175 */     String m1 = Fill8.split("-")[1];
/*     */     
/* 177 */     String d1 = Fill8.substring(8);
/* 178 */     map.put("fill_8", y1);
/* 179 */     map.put("fill_8_1", m1);
/* 180 */     map.put("fill_8_2", d1);
/*     */     
/* 182 */     map.put("fill_9", ((PrintForm)list.get(0)).getGai008());
/* 183 */     map.put("toggle_1", ((PrintForm)list.get(0)).getGai009());
/*     */ 
/*     */     
/* 186 */     String Fill10 = ft.format(((PrintForm)list.get(0)).getGai010());
/* 187 */     String y2 = Fill10.split("-")[0];
/* 188 */     String m2 = Fill10.split("-")[1];
/* 189 */     String d2 = Fill10.split("-")[2];
/* 190 */     map.put("fill_10", y1);
/* 191 */     map.put("fill_10_1", m1);
/* 192 */     map.put("fill_10_2", d1);
/*     */     
/* 194 */     map.put("fill_11", ((PrintForm)list.get(0)).getGai011());
/* 195 */     map.put("fill_12", ((PrintForm)list.get(0)).getGai012());
/* 196 */     map.put("fill_13", ((PrintForm)list.get(0)).getGai013());
/* 197 */     map.put("fill_14", ((PrintForm)list.get(0)).getGai014());
/* 198 */     map.put("fill_15", ((PrintForm)list.get(0)).getGai015());
/* 199 */     map.put("fill_16", ((PrintForm)list.get(0)).getGai016());
/* 200 */     map.put("fill_17", ((PrintForm)list.get(0)).getGai017());
/*     */     
/* 202 */     String dz = ((PrintForm)list.get(0)).getGai018();
/* 203 */     String sheng = dz.split("鐪?)[0];
/* 204 */     String shi = dz.substring(dz.indexOf("鐪?) + 1, dz.indexOf("甯?));
/*     */ 
/*     */     
/*     */     try {
/* 208 */       xian = dz.substring(dz.indexOf("甯?) + 1, dz.indexOf("鍘?));
/* 209 */       xx = dz.substring(dz.indexOf("鍘?));
/*     */     }
/* 211 */     catch (StringIndexOutOfBoundsException ex) {
/*     */       
/* 213 */       xian = dz.substring(dz.indexOf("甯?) + 1, dz.indexOf("鍖?));
/* 214 */       xx = dz.substring(dz.indexOf("鍖?));
/*     */     } 
/*     */     
/* 217 */     map.put("fill_18", sheng);
/* 218 */     map.put("fill_19", shi);
/* 219 */     map.put("fill_20", xian);
/* 220 */     map.put("fill_21", xx);
/*     */     
/* 222 */     map.put("fill_22", ((PrintForm)list.get(0)).getGai019());
/* 223 */     map.put("fill_23", ((PrintForm)list.get(0)).getGai020());
/* 224 */     map.put("fill_24", ((PrintForm)list.get(0)).getGai021());
/* 225 */     map.put("fill_25", ((PrintForm)list.get(0)).getGai022());
/* 226 */     map.put("fill_26", ((PrintForm)list.get(0)).getGai023());
/* 227 */     map.put("fill_27", ((PrintForm)list.get(0)).getGai024());
/*     */     
/* 229 */     String dz2 = ((PrintForm)list.get(0)).getGai025();
/* 230 */     String sheng2 = dz2.split("鐪?)[0];
/* 231 */     String shi2 = dz2.substring(dz2.indexOf("鐪?) + 1, dz2.indexOf("甯?));
/*     */ 
/*     */     
/*     */     try {
/* 235 */       xian2 = dz2.substring(dz2.indexOf("甯?) + 1, dz2.indexOf("鍘?));
/* 236 */       xx2 = dz2.substring(dz2.indexOf("鍘?));
/*     */     }
/* 238 */     catch (StringIndexOutOfBoundsException ex) {
/*     */       
/* 240 */       xian2 = dz2.substring(dz2.indexOf("甯?) + 1, dz2.indexOf("鍖?));
/* 241 */       xx2 = dz2.substring(dz2.indexOf("鍖?));
/*     */     } 
/*     */ 
/*     */     
/* 245 */     map.put("fill_28", sheng2);
/* 246 */     map.put("fill_29", shi2);
/* 247 */     map.put("fill_30", xian2);
/* 248 */     map.put("fill_31", xx2);
/*     */     
/* 250 */     map.put("fill_32", ((PrintForm)list.get(0)).getGai026());
/* 251 */     map.put("fill_33", ((PrintForm)list.get(0)).getGai027());
/* 252 */     map.put("fill_34", ((PrintForm)list.get(0)).getGai028());
/* 253 */     map.put("fill_35", ((PrintForm)list.get(0)).getGai029());
/* 254 */     map.put("fill_36", ((PrintForm)list.get(0)).getGai030());
/* 255 */     map.put("fill_37", ((PrintForm)list.get(0)).getGai031());
/* 256 */     map.put("fill_38", ((PrintForm)list.get(0)).getGai032());
/*     */ 
/*     */     
/* 259 */     map.put("fill_39", ((PrintForm)list.get(0)).getGaj001());
/* 260 */     map.put("fill_40", ft.format(((PrintForm)list.get(0)).getGaj002()));
/*     */     
/* 262 */     map.put("fill_57", ((PrintForm)list.get(0)).getGaj003());
/* 263 */     map.put("fill_58", ((PrintForm)list.get(0)).getGaj004());
/* 264 */     map.put("fill_59", ((PrintForm)list.get(0)).getGaj005());
/* 265 */     map.put("fill_60", ((PrintForm)list.get(0)).getGaj006());
/*     */     
/* 267 */     map.put("", ((PrintForm)list.get(0)).getGak001());
/* 268 */     map.put("", ((PrintForm)list.get(0)).getGak002());
/* 269 */     map.put("", ((PrintForm)list.get(0)).getGak003());
/* 270 */     map.put("fill_41", ((PrintForm)list.get(0)).getGak004());
/*     */     
/* 272 */     map.put("fill_45", ((PrintForm)list.get(0)).getGak005());
/* 273 */     map.put("fill_46", ((PrintForm)list.get(0)).getGak006());
/*     */     
/* 275 */     String Fill47 = ft1.format(((PrintForm)list.get(0)).getGak007());
/* 276 */     String y3 = Fill47.split("-")[0];
/* 277 */     String m3 = Fill47.split("-")[1];
/* 278 */     String d3 = Fill47.split("-")[2];
/* 279 */     String h3 = Fill47.substring(11, 13);
/*     */     
/* 281 */     map.put("fill_47", y3);
/* 282 */     map.put("fill_47_1_1", m3);
/* 283 */     map.put("fill_47_1_2", d3);
/* 284 */     map.put("fill_47_1_3", h3);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 292 */     map.put("fill_51", ((PrintForm)list.get(0)).getGak008());
/* 293 */     map.put("fill_52", ft.format(((PrintForm)list.get(0)).getGak009()));
/* 294 */     map.put("1", ((PrintForm)list.get(0)).getGak010());
/* 295 */     map.put("fill_54", ((PrintForm)list.get(0)).getGak011());
/* 296 */     map.put("2", ((PrintForm)list.get(0)).getGak012());
/* 297 */     map.put("fill_56", ((PrintForm)list.get(0)).getGak013());
/*     */     
/* 299 */     map.put("", ((PrintForm)list.get(0)).getGak014());
/* 300 */     map.put("fill_81", ((PrintForm)list.get(0)).getGak015());
/* 301 */     map.put("fill_82", ((PrintForm)list.get(0)).getGak016());
/* 302 */     map.put("", ((PrintForm)list.get(0)).getGak017());
/* 303 */     map.put("fill_83", ((PrintForm)list.get(0)).getGak018());
/* 304 */     map.put("fill_84", ((PrintForm)list.get(0)).getGak019());
/* 305 */     map.put("fill_160", ((PrintForm)list.get(0)).getGak020().toString());
/* 306 */     map.put("", ((PrintForm)list.get(0)).getGak021());
/* 307 */     map.put("fill_35_2", ((PrintForm)list.get(0)).getGak022());
/* 308 */     map.put("fill_36_2", ft.format(((PrintForm)list.get(0)).getGak023()));
/* 309 */     map.put("fill_37_2", ((PrintForm)list.get(0)).getGak024());
/* 310 */     map.put("fill_38_2", ((PrintForm)list.get(0)).getGak025());
/*     */     
/* 312 */     map.put("fill_39_2", ((PrintForm)list.get(0)).getGak026());
/* 313 */     map.put("fill_40_2", ((PrintForm)list.get(0)).getGak027());
/* 314 */     map.put("fill_41_2", ((PrintForm)list.get(0)).getGak028());
/* 315 */     map.put("fill_161", ((PrintForm)list.get(0)).getGak029().toString());
/* 316 */     map.put("fill_162", ft.format(((PrintForm)list.get(0)).getGak030()));
/* 317 */     map.put("1_2", ((PrintForm)list.get(0)).getGak031());
/* 318 */     map.put("2_2", ((PrintForm)list.get(0)).getGak032());
/* 319 */     map.put("fill_113_2", ((PrintForm)list.get(0)).getGak033());
/* 320 */     map.put("fill_114_2", ft.format(((PrintForm)list.get(0)).getGak034()));
/* 321 */     map.put("fill_115_2", ft.format(((PrintForm)list.get(0)).getGak035()));
/* 322 */     map.put("fill_116_2", ((PrintForm)list.get(0)).getGak036());
/* 323 */     map.put("fill_12_2", ((PrintForm)list.get(0)).getGak037());
/* 324 */     map.put("fill_13_2", ((PrintForm)list.get(0)).getGak038());
/* 325 */     map.put("fill_14_2", ((PrintForm)list.get(0)).getGak039());
/* 326 */     map.put("fill_15_2", ((PrintForm)list.get(0)).getGak040().toString());
/* 327 */     map.put("fill_16_2", ((PrintForm)list.get(0)).getGak041().toString());
/* 328 */     map.put("fill_17_2", ((PrintForm)list.get(0)).getGak042().toString());
/* 329 */     map.put("fill_18_2", ((PrintForm)list.get(0)).getGak043().toString());
/* 330 */     map.put("toggle_1_2", ((PrintForm)list.get(0)).getGak044());
/*     */     
/* 332 */     map.put("fill_19_2", ((PrintForm)list.get(0)).getGak044());
/* 333 */     map.put("fill_20_2", ((PrintForm)list.get(0)).getGak044());
/* 334 */     map.put("fill_21_2", ((PrintForm)list.get(0)).getGak044());
/* 335 */     map.put("fill_22_2", ((PrintForm)list.get(0)).getGak044());
/*     */ 
/*     */     
/* 338 */     map.put("fill_23_2", ((PrintForm)list.get(0)).getGak045());
/* 339 */     map.put("fill_165", ((PrintForm)list.get(0)).getGak046());
/* 340 */     map.put("fill_166", ((PrintForm)list.get(0)).getGak047());
/*     */ 
/*     */     
/* 343 */     map.put("fill_26_2", ((PrintForm)list.get(0)).getGal001());
/* 344 */     map.put("fill_27_2", ((PrintForm)list.get(0)).getGal002());
/* 345 */     map.put("fill_34_2", ((PrintForm)list.get(0)).getGal003());
/* 346 */     String Fill28 = ft.format(((PrintForm)list.get(0)).getGal004());
/* 347 */     String y4 = Fill28.split("-")[0];
/* 348 */     String m4 = Fill28.split("-")[1];
/* 349 */     String d4 = Fill28.split("-")[2];
/* 350 */     map.put("fill_28_2", y4);
/* 351 */     map.put("fill_28_2_1", m4);
/* 352 */     map.put("fill_28_2_2", d4);
/* 353 */     String Fill31 = ft.format(((PrintForm)list.get(0)).getGal005());
/* 354 */     String y5 = Fill31.split("-")[0];
/* 355 */     String m5 = Fill31.split("-")[1];
/* 356 */     String d5 = Fill31.split("-")[2];
/* 357 */     map.put("fill_31_2", y5);
/* 358 */     map.put("fill_31_2_1", m5);
/* 359 */     map.put("fill_31_2_2", d5);
/*     */     
/* 361 */     map.put("fill_34_2", ((PrintForm)list.get(0)).getGal003());
/* 362 */     map.put("fill_34_2", ((PrintForm)list.get(0)).getGal003());
/* 363 */     map.put("fill_34_2", ((PrintForm)list.get(0)).getGal003());
/*     */     
/* 365 */     map.put("fill_24_2", ((PrintForm)list.get(0)).getGal006().toString());
/* 366 */     map.put("fill_8_2", ((PrintForm)list.get(0)).getGal007().toString());
/* 367 */     map.put("fill_9_2", ((PrintForm)list.get(0)).getGal008().toString());
/* 368 */     map.put("fill_10_2", ((PrintForm)list.get(0)).getGal009().toString());
/* 369 */     map.put("fill_11_2", ((PrintForm)list.get(0)).getGal010().toString());
/* 370 */     map.put("fill_12_3", ((PrintForm)list.get(0)).getGal011().toString());
/* 371 */     map.put("fill_13_3", ((PrintForm)list.get(0)).getGal012().toString());
/* 372 */     map.put("fill_14_3", ((PrintForm)list.get(0)).getGal013().toString());
/*     */     
/* 374 */     map.put("fill_25_2", ((PrintForm)list.get(0)).getGal014().toString());
/* 375 */     map.put("fill_26_3", ((PrintForm)list.get(0)).getGal015().toString());
/* 376 */     map.put("fill_27_3", ((PrintForm)list.get(0)).getGal016().toString());
/* 377 */     map.put("fill_28_3", ((PrintForm)list.get(0)).getGal017().toString());
/* 378 */     map.put("fill_3_2", ((PrintForm)list.get(0)).getGal018());
/* 379 */     map.put("fill_125_2", ((PrintForm)list.get(0)).getGal019().toString());
/* 380 */     map.put("fill_126_2", ((PrintForm)list.get(0)).getGal020().toString());
/* 381 */     map.put("fill_127_2", ((PrintForm)list.get(0)).getGal021().toString());
/* 382 */     map.put("fill_128_2", ((PrintForm)list.get(0)).getGal022().toString());
/* 383 */     map.put("fill_129_2", ((PrintForm)list.get(0)).getGal023().toString());
/* 384 */     map.put("fill_130", ((PrintForm)list.get(0)).getGal024().toString());
/* 385 */     map.put("fill_131", ((PrintForm)list.get(0)).getGal025().toString());
/* 386 */     map.put("fill_132", ((PrintForm)list.get(0)).getGal026().toString());
/* 387 */     map.put("fill_133", ((PrintForm)list.get(0)).getGal027().toString());
/* 388 */     map.put("fill_134", ((PrintForm)list.get(0)).getGal028().toString());
/* 389 */     map.put("fill_135", ((PrintForm)list.get(0)).getGal029().toString());
/* 390 */     map.put("fill_136", ((PrintForm)list.get(0)).getGal030().toString());
/* 391 */     map.put("fill_137", ((PrintForm)list.get(0)).getGal031().toString());
/* 392 */     map.put("fill_138", ((PrintForm)list.get(0)).getGal032().toString());
/* 393 */     map.put("fill_139", ((PrintForm)list.get(0)).getGal033().toString());
/* 394 */     map.put("fill_140", ((PrintForm)list.get(0)).getGal034().toString());
/* 395 */     map.put("fill_141", ((PrintForm)list.get(0)).getGal035().toString());
/* 396 */     map.put("fill_142", ((PrintForm)list.get(0)).getGal036().toString());
/* 397 */     map.put("fill_143", ((PrintForm)list.get(0)).getGal037().toString());
/* 398 */     map.put("fill_144", ((PrintForm)list.get(0)).getGal038().toString());
/* 399 */     map.put("fill_145", ((PrintForm)list.get(0)).getGal039().toString());
/* 400 */     map.put("fill_146", ((PrintForm)list.get(0)).getGal040().toString());
/* 401 */     map.put("fill_147", ((PrintForm)list.get(0)).getGal041().toString());
/* 402 */     map.put("fill_148", ((PrintForm)list.get(0)).getGal042().toString());
/* 403 */     map.put("fill_149", ((PrintForm)list.get(0)).getGal043().toString());
/* 404 */     map.put("fill_150", ((PrintForm)list.get(0)).getGal044().toString());
/* 405 */     map.put("fill_151", ((PrintForm)list.get(0)).getGal045().toString());
/* 406 */     map.put("fill_152", ((PrintForm)list.get(0)).getGal046().toString());
/* 407 */     map.put("fill_153", ((PrintForm)list.get(0)).getGal047().toString());
/* 408 */     map.put("fill_154", ((PrintForm)list.get(0)).getGal048().toString());
/* 409 */     map.put("fill_155", ((PrintForm)list.get(0)).getGal049().toString());
/* 410 */     map.put("fill_156", ((PrintForm)list.get(0)).getGal050().toString());
/* 411 */     map.put("fill_157", ((PrintForm)list.get(0)).getGal051().toString());
/* 412 */     map.put("fill_158", ((PrintForm)list.get(0)).getGal052().toString());
/* 413 */     map.put("fill_159", ((PrintForm)list.get(0)).getGal053().toString());
/* 414 */     map.put("fill_17_3", ((PrintForm)list.get(0)).getGal054().toString());
/* 415 */     map.put("fill_17_4", ((PrintForm)list.get(0)).getGal055().toString());
/* 416 */     map.put("fill_17_5", ((PrintForm)list.get(0)).getGal056().toString());
/* 417 */     map.put("fill_17_6", ((PrintForm)list.get(0)).getGal057().toString());
/* 418 */     map.put("fill_17_7", ((PrintForm)list.get(0)).getGal058().toString());
/*     */     
/* 420 */     map.put("fill_18_3", ((PrintForm)list.get(0)).getGal059().toString());
/* 421 */     map.put("fill_18_4", ((PrintForm)list.get(0)).getGal060().toString());
/* 422 */     map.put("fill_18_5", ((PrintForm)list.get(0)).getGal061().toString());
/* 423 */     map.put("fill_18_6", ((PrintForm)list.get(0)).getGal062().toString());
/* 424 */     map.put("fill_18_7", ((PrintForm)list.get(0)).getGal063().toString());
/* 425 */     map.put("fill_19_3", ((PrintForm)list.get(0)).getGal064().toString());
/* 426 */     map.put("fill_19_4", ((PrintForm)list.get(0)).getGal065().toString());
/* 427 */     map.put("fill_19_5", ((PrintForm)list.get(0)).getGal066().toString());
/* 428 */     map.put("fill_19_6", ((PrintForm)list.get(0)).getGal067().toString());
/* 429 */     map.put("fill_19_7", ((PrintForm)list.get(0)).getGal068().toString());
/* 430 */     map.put("fill_20_3", ((PrintForm)list.get(0)).getGal069().toString());
/* 431 */     map.put("fill_20_4", ((PrintForm)list.get(0)).getGal070().toString());
/* 432 */     map.put("fill_20_5", ((PrintForm)list.get(0)).getGal071().toString());
/* 433 */     map.put("fill_20_6", ((PrintForm)list.get(0)).getGal072().toString());
/* 434 */     map.put("fill_20_7", ((PrintForm)list.get(0)).getGal073().toString());
/* 435 */     map.put("fill_21_3", ((PrintForm)list.get(0)).getGal074().toString());
/* 436 */     map.put("fill_21_4", ((PrintForm)list.get(0)).getGal075().toString());
/* 437 */     map.put("fill_21_5", ((PrintForm)list.get(0)).getGal076().toString());
/* 438 */     map.put("fill_21_6", ((PrintForm)list.get(0)).getGal077().toString());
/* 439 */     map.put("fill_21_7", ((PrintForm)list.get(0)).getGal078().toString());
/* 440 */     map.put("fill_22_3", ((PrintForm)list.get(0)).getGal079().toString());
/* 441 */     map.put("fill_22_4", ((PrintForm)list.get(0)).getGal080().toString());
/* 442 */     map.put("fill_22_5", ((PrintForm)list.get(0)).getGal081().toString());
/* 443 */     map.put("fill_22_6", ((PrintForm)list.get(0)).getGal082().toString());
/* 444 */     map.put("fill_22_7", ((PrintForm)list.get(0)).getGal083().toString());
/* 445 */     map.put("fill_23_3", ((PrintForm)list.get(0)).getGal084().toString());
/* 446 */     map.put("fill_23_4", ((PrintForm)list.get(0)).getGal085().toString());
/* 447 */     map.put("fill_23_5", ((PrintForm)list.get(0)).getGal086().toString());
/* 448 */     map.put("fill_23_6", ((PrintForm)list.get(0)).getGal087().toString());
/* 449 */     map.put("fill_23_7", ((PrintForm)list.get(0)).getGal088().toString());
/* 450 */     map.put("fill_24_2", ((PrintForm)list.get(0)).getGal089().toString());
/* 451 */     map.put("fill_24_3", ((PrintForm)list.get(0)).getGal090().toString());
/* 452 */     map.put("fill_24_4", ((PrintForm)list.get(0)).getGal091().toString());
/* 453 */     map.put("fill_24_5", ((PrintForm)list.get(0)).getGal092().toString());
/* 454 */     map.put("fill_24_6", ((PrintForm)list.get(0)).getGal093().toString());
/*     */     
/* 456 */     map.put("fill_4_2", ((PrintForm)list.get(0)).getGal094());
/* 457 */     map.put("fill_6_2", ((PrintForm)list.get(0)).getGal095());
/* 458 */     map.put("fill_5_2", ((PrintForm)list.get(0)).getGal096());
/* 459 */     map.put("fill_7_2", ((PrintForm)list.get(0)).getGal097());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 466 */     String templatePath = "F:/YBJSQD_template.pdf";
/* 467 */     String pdfOutPath = "F:/111.pdf";
/*     */ 
/*     */     
/* 470 */     pdfExport(templatePath, pdfOutPath, map);
/*     */ 
/*     */     
/* 473 */     response1.setContentType("application/pdf");
/* 474 */     FileInputStream in = new FileInputStream(new File("F:/111.pdf"));
/* 475 */     ServletOutputStream servletOutputStream = response1.getOutputStream();
/* 476 */     byte[] b = new byte[512];
/* 477 */     while (in.read(b) != -1) {
/* 478 */       servletOutputStream.write(b);
/*     */     }
/* 480 */     servletOutputStream.flush();
/* 481 */     in.close();
/* 482 */     servletOutputStream.close();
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
/*     */   public void er(HttpServletResponse response) {
/* 506 */     File file = new File("F:/111.pdf");
/* 507 */     if (file.exists()) {
/* 508 */       byte[] data = (byte[])null;
/*     */       try {
/* 510 */         FileInputStream input = new FileInputStream(file);
/* 511 */         data = new byte[input.available()];
/* 512 */         input.read(data);
/* 513 */         response.getOutputStream().write(data);
/* 514 */         input.close();
/* 515 */       } catch (Exception e) {
/* 516 */         System.out.println(e);
/*     */       } 
/*     */     } else {
/*     */       return;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void reviewPriceData(String priceId, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 528 */     String tempPrintPdfFile = "F:/111.pdf";
/*     */     
/* 530 */     FileInputStream inStream = new FileInputStream(tempPrintPdfFile);
/*     */ 
/*     */     
/* 533 */     response.setContentType("application/pdf");
/*     */     
/* 535 */     ServletOutputStream servletOutputStream = response.getOutputStream();
/* 536 */     int count = 0;
/* 537 */     byte[] buffer = new byte[1048576];
/* 538 */     while ((count = inStream.read(buffer)) != -1) {
/* 539 */       servletOutputStream.write(buffer, 0, count);
/*     */     }
/* 541 */     servletOutputStream.flush();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\codingstandard\printstatement\PrintStatementVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
