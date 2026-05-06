/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.DiseaseCategoryDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.MedCatalogDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.MedDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka02;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Kz04;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Kz06;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Kz07;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.ImeMnemonicCode;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedicinecatalogmgmtBS
/*     */   extends BSSupport
/*     */ {
/*     */   public MedCatalogDTO findAcountInfo(String ake001) throws AppException {
/*  33 */     HBSession sess = HBUtil.getHBSession();
/*  34 */     MedCatalogDTO mcDTO = new MedCatalogDTO();
/*  35 */     List<Ka02> ka02List = sess.createQuery("from Ka02 where aae016='1' and ala011='1' and ake001=:ake001").setString("ake001", ake001).list();
/*  36 */     Ka02 ka02 = ka02List.get(0);
/*  37 */     if (ka02.getAae031() == null) {
/*  38 */       mcDTO.setAae031("");
/*     */     } else {
/*  40 */       mcDTO.setAae031(ka02.getAae031().toString());
/*     */     } 
/*  42 */     if (ka02.getAka068() == null) {
/*  43 */       mcDTO.setAka068("");
/*     */     } else {
/*  45 */       mcDTO.setAka068(ka02.getAka068().toString());
/*     */     } 
/*  47 */     if (ka02.getEke004() == null) {
/*  48 */       mcDTO.setEke004("");
/*     */     } else {
/*  50 */       mcDTO.setEke004(ka02.getEke004().toString());
/*     */     } 
/*  52 */     mcDTO.setKa02List(ka02List);
/*  53 */     StringBuffer sql = new StringBuffer();
/*  54 */     sql.append("select a.eae020,a.eka018,a.aka065,a.aka057,a.aae030,a.aae031 ,a.aae100 ,a.aaz235 from Ka02 b,Ka21 a where a.ake001=b.ake001 and a.aae016='1' and a.aae100='1' and b.ake001='" + 
/*  55 */         ake001 + "' order by a.eka018 ");
/*  56 */     Query query = sess.createQuery(sql.toString());
/*  57 */     List<?> ka21List = query.list();
/*     */     
/*  59 */     StringBuffer sql1 = new StringBuffer();
/*  60 */     sql1.append("select a.eae020,a.ekz018,a.eke007,a.eke008,a.aae100,a.aaz236,a.aae030,a.aae031 from Ka02 b,Ka22 a where a.ake001=b.ake001 and a.aae016='1' and a.aae100='1' and b.ake001='" + 
/*     */         
/*  62 */         ake001 + "'");
/*  63 */     Query query1 = sess.createQuery(sql1.toString());
/*  64 */     List<?> ka22List = query1.list();
/*  65 */     mcDTO.setKa21List(ka21List);
/*  66 */     mcDTO.setKa22List(ka22List);
/*  67 */     return mcDTO;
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
/*     */   public DiseaseCategoryDTO getIme(String ake002) throws AppException {
/*  79 */     DiseaseCategoryDTO dto = new DiseaseCategoryDTO();
/*     */     
/*  81 */     dto.setAka020(ImeMnemonicCode.getImeCOde(ake002, 1));
/*  82 */     dto.setAka021(ImeMnemonicCode.getImeCOde(ake002, 3));
/*  83 */     return dto;
/*     */   }
/*     */   
/*     */   public MedDTO getRepeat(MedDTO medDTO) throws AppException {
/*  87 */     HBSession sess = HBUtil.getHBSession();
/*  88 */     StringBuffer sql = new StringBuffer();
/*  89 */     StringBuffer sql1 = new StringBuffer();
/*     */     
/*  91 */     sql.append("select count(*) from Ka02 where ala011='1' and aae016='1' and ake002='" + medDTO.getAke002() + "' ");
/*  92 */     if (medDTO.getBiaoji().equals("1") || medDTO.getBiaoji().equals("-1")) {
/*  93 */       sql.append(" and ake002<>'" + medDTO.getAke002_o() + "' ");
/*     */     }
/*  95 */     Query query = sess.createQuery(sql.toString());
/*  96 */     long ka02name = ((Long)query.uniqueResult()).longValue();
/*     */     
/*  98 */     sql1.append("select count(*) from Ka02 where aae016='1' and ala011='1' and  ake001='" + medDTO.getAke001() + "' ");
/*  99 */     if (medDTO.getBiaoji().equals("1") || medDTO.getBiaoji().equals("-1")) {
/* 100 */       sql1.append(" and ake001<>'" + medDTO.getAke001_o() + "' ");
/*     */     }
/* 102 */     query = sess.createQuery(sql1.toString());
/* 103 */     long ka02code = ((Long)query.uniqueResult()).longValue();
/* 104 */     if (ka02code > 0L) {
/* 105 */       medDTO.setErrmsg("缂栫爜");
/* 106 */       medDTO.setFlag("-1");
/* 107 */       return medDTO;
/*     */     } 
/* 109 */     if (ka02name > 0L) {
/* 110 */       medDTO.setErrmsg("鑽搧鍚嶇О");
/* 111 */       medDTO.setFlag("-1");
/* 112 */       return medDTO;
/*     */     } 
/*     */     
/* 115 */     StringBuffer sql2 = new StringBuffer();
/* 116 */     StringBuffer sql3 = new StringBuffer();
/* 117 */     sql2.append("select count(*) from Kz04 where aae016='0' and ake002='" + medDTO.getAke002() + "' ");
/*     */ 
/*     */ 
/*     */     
/* 121 */     Query query1 = sess.createQuery(sql2.toString());
/* 122 */     long kz04name = ((Long)query1.uniqueResult()).longValue();
/*     */     
/* 124 */     sql3.append("select count(*) from Kz04 where  aae016='0' and ake001='" + medDTO.getAke001() + "' ");
/*     */ 
/*     */ 
/*     */     
/* 128 */     query1 = sess.createQuery(sql3.toString());
/* 129 */     long kz04code = ((Long)query1.uniqueResult()).longValue();
/* 130 */     if (kz04name > 0L) {
/* 131 */       medDTO.setErrmsg("鑽搧鍚嶇О鍦ㄦ湭瀹℃牳鑽搧涓?);
/* 132 */       medDTO.setFlag("-1");
/* 133 */       return medDTO;
/*     */     } 
/* 135 */     if (kz04code > 0L) {
/* 136 */       medDTO.setErrmsg("缂栫爜鍦ㄦ湭瀹℃牳鑽搧涓?);
/* 137 */       medDTO.setFlag("-1");
/* 138 */       return medDTO;
/*     */     } 
/*     */     
/* 141 */     medDTO.setFlag("0");
/* 142 */     return medDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DiseaseCategoryDTO getTyIme(String aka061) throws AppException {
/* 153 */     DiseaseCategoryDTO dto = new DiseaseCategoryDTO();
/* 154 */     dto.setAka020(ImeMnemonicCode.getImeCOde(aka061, 1));
/* 155 */     dto.setAka021(ImeMnemonicCode.getImeCOde(aka061, 3));
/* 156 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(MedCatalogDTO mcDTO) throws AppException {
/* 166 */     HBSession sess = HBUtil.getHBSession();
/* 167 */     if (mcDTO.getAaz231() != null) {
/* 168 */       if (mcDTO.getBiaoji().equals("1")) {
/* 169 */         if (!mcDTO.getGrid2Data().equals("")) {
/* 170 */           JSONArray jList = JSONArray.fromObject(mcDTO.getGrid2Data());
/* 171 */           for (int i = 0; i < jList.size(); i++) {
/* 172 */             JSONObject jObj = jList.getJSONObject(i);
/* 173 */             if (!jObj.getString("ekz018").equals("") && 
/* 174 */               !jObj.getString("eke007").equals("") && 
/* 175 */               !jObj.getString("eke008").equals("")) {
/*     */ 
/*     */ 
/*     */               
/* 179 */               Kz07 kz07 = new Kz07();
/* 180 */               kz07.setAaz233(Long.valueOf(Long.parseLong(
/* 181 */                       HBUtil.getSequence("SQ_AAZ233"))));
/* 182 */               kz07.setAaz236(Long.valueOf(Long.parseLong(
/* 183 */                       HBUtil.getSequence("SQ_AAZ236"))));
/* 184 */               kz07.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 185 */               if (!jObj.getString("aae031").equals("") && 
/* 186 */                 !jObj.getString("aae031").equals("null")) {
/* 187 */                 kz07.setAae031(new Long(jObj.getString("aae031")));
/*     */               }
/*     */               
/* 190 */               kz07.setEae020("20");
/* 191 */               kz07.setEkz018(jObj.getString("ekz018"));
/* 192 */               kz07.setEke007(jObj.getString("eke007"));
/* 193 */               kz07.setEke008(Double.valueOf(jObj.getDouble("eke008")));
/* 194 */               kz07.setAae011(
/* 195 */                   SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 196 */               kz07.setAae036(HBUtil.getSysdate());
/* 197 */               kz07.setAae016("0");
/*     */               
/* 199 */               kz07.setAae100("1");
/* 200 */               kz07.setAke001(mcDTO.getAke001());
/*     */               
/* 202 */               sess.save(kz07);
/*     */             } 
/*     */           } 
/*     */         } 
/* 206 */         String aka065 = null;
/* 207 */         if (!mcDTO.getGrid1Data().equals("")) {
/* 208 */           JSONArray jList = JSONArray.fromObject(mcDTO.getGrid1Data());
/* 209 */           for (int i = 0; i < jList.size(); i++) {
/* 210 */             JSONObject jObj = jList.getJSONObject(i);
/*     */             
/* 212 */             if (!jObj.getString("eka018").equals("") && 
/* 213 */               !jObj.getString("aka065").equals("")) {
/*     */ 
/*     */ 
/*     */               
/* 217 */               if (jObj.getString("eka018").equals("10") && jObj.getString("aae031").equals("null")) {
/* 218 */                 aka065 = jObj.getString("aka065");
/*     */               }
/* 220 */               if (jObj.getDouble("aka057") != jObj.getDouble("aka057_o")) {
/* 221 */                 Kz06 kz06 = new Kz06();
/* 222 */                 CopyIgnoreProperty.copy(mcDTO, kz06);
/* 223 */                 kz06.setAaz235(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ235"))));
/* 224 */                 kz06.setEae020("20");
/* 225 */                 kz06.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 226 */                 if (!jObj.getString("aae031").equals("") && 
/* 227 */                   !jObj.getString("aae031").equals("null")) {
/* 228 */                   kz06.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/*     */                 }
/*     */                 
/* 231 */                 kz06.setAka065(jObj.getString("aka065"));
/* 232 */                 kz06.setEka018(jObj.getString("eka018"));
/* 233 */                 kz06.setAka057(Double.valueOf(jObj.getDouble("aka057")));
/* 234 */                 kz06.setAae011(
/* 235 */                     SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 236 */                 kz06.setAae036(HBUtil.getSysdate());
/* 237 */                 kz06.setAae016("0");
/*     */                 
/* 239 */                 kz06.setAae100("1");
/* 240 */                 sess.save(kz06);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/* 245 */         Kz04 kz04 = new Kz04();
/* 246 */         CopyIgnoreProperty.copy(mcDTO, kz04);
/* 247 */         kz04.setAaz231(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ231"))));
/* 248 */         kz04.setAke003("1");
/* 249 */         kz04.setAaa027("330400");
/* 250 */         kz04.setAae011(
/* 251 */             SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 252 */         kz04.setAae036(HBUtil.getSysdate());
/* 253 */         kz04.setAae016("0");
/* 254 */         kz04.setAka022(mcDTO.getAka022Flag());
/* 255 */         kz04.setAla011(mcDTO.getAla011Flag());
/* 256 */         kz04.setAma011(mcDTO.getAma011Flag());
/* 257 */         kz04.setAka033(mcDTO.getAka033Flag());
/* 258 */         kz04.setAka065(aka065);
/* 259 */         sess.save(kz04);
/*     */       } else {
/* 261 */         toStop(mcDTO);
/*     */       } 
/*     */     } else {
/* 264 */       mcDTO.setAaz231(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ231"))));
/* 265 */       if (!mcDTO.getGrid2Data().equals("")) {
/* 266 */         JSONArray jList = JSONArray.fromObject(mcDTO.getGrid2Data());
/* 267 */         for (int i = 0; i < jList.size(); i++) {
/* 268 */           JSONObject jObj = jList.getJSONObject(i);
/* 269 */           if (!jObj.getString("ekz018").equals("") && 
/* 270 */             !jObj.getString("eke007").equals("") && 
/* 271 */             !jObj.getString("eke008").equals("")) {
/*     */ 
/*     */             
/* 274 */             Kz07 kz07 = new Kz07();
/* 275 */             kz07.setAaz233(Long.valueOf(Long.parseLong(
/* 276 */                     HBUtil.getSequence("SQ_AAZ233"))));
/* 277 */             kz07.setAaz236(Long.valueOf(Long.parseLong(
/* 278 */                     HBUtil.getSequence("SQ_AAZ236"))));
/*     */             
/* 280 */             kz07.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 281 */             if (!jObj.getString("aae031").equals("")) {
/* 282 */               kz07.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/*     */             }
/* 284 */             kz07.setEae020("20");
/* 285 */             kz07.setEkz018(jObj.getString("ekz018"));
/* 286 */             kz07.setEke007(jObj.getString("eke007"));
/* 287 */             kz07.setEke008(Double.valueOf(jObj.getDouble("eke008")));
/* 288 */             kz07.setAae011(
/* 289 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 290 */             kz07.setAae036(HBUtil.getSysdate());
/* 291 */             kz07.setAae016("0");
/*     */             
/* 293 */             kz07.setAae100("1");
/* 294 */             kz07.setAke001(mcDTO.getAke001());
/* 295 */             sess.save(kz07);
/*     */           } 
/*     */         } 
/*     */       } 
/* 299 */       String aka065 = null;
/* 300 */       if (!mcDTO.getGrid1Data().equals("")) {
/* 301 */         JSONArray jList = JSONArray.fromObject(mcDTO.getGrid1Data());
/* 302 */         for (int i = 0; i < jList.size(); i++) {
/* 303 */           JSONObject jObj = jList.getJSONObject(i);
/*     */           
/* 305 */           if (!jObj.getString("eka018").equals("") && 
/* 306 */             !jObj.getString("aka065").equals("")) {
/*     */ 
/*     */ 
/*     */             
/* 310 */             if (jObj.getString("eka018").equals("10") && jObj.getString("aae031").equals("null")) {
/* 311 */               aka065 = jObj.getString("aka065");
/*     */             }
/* 313 */             Kz06 kz06 = new Kz06();
/* 314 */             CopyIgnoreProperty.copy(mcDTO, kz06);
/* 315 */             kz06.setAaz235(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ235"))));
/* 316 */             kz06.setEae020("20");
/* 317 */             kz06.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 318 */             if (!jObj.getString("aae031").equals("") && 
/* 319 */               !jObj.getString("aae031").equals("null")) {
/* 320 */               kz06.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/*     */             }
/*     */             
/* 323 */             kz06.setAka065(jObj.getString("aka065"));
/* 324 */             kz06.setEka018(jObj.getString("eka018"));
/* 325 */             kz06.setAka057(Double.valueOf(jObj.getDouble("aka057")));
/* 326 */             kz06.setAae011(
/* 327 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 328 */             kz06.setAae036(HBUtil.getSysdate());
/* 329 */             kz06.setAae016("0");
/*     */             
/* 331 */             kz06.setAae100("1");
/* 332 */             sess.save(kz06);
/*     */           } 
/*     */         } 
/*     */       } 
/* 336 */       Kz04 kz04 = new Kz04();
/* 337 */       CopyIgnoreProperty.copy(mcDTO, kz04);
/* 338 */       kz04.setAaz231(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_Aaz231"))));
/* 339 */       kz04.setAke003("1");
/* 340 */       kz04.setAaa027("330400");
/* 341 */       kz04.setAae011(
/* 342 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 343 */       kz04.setAae036(HBUtil.getSysdate());
/* 344 */       kz04.setAae016("0");
/* 345 */       kz04.setAka022(mcDTO.getAka022Flag());
/* 346 */       kz04.setAla011(mcDTO.getAla011Flag());
/* 347 */       kz04.setAma011(mcDTO.getAma011Flag());
/* 348 */       kz04.setAka033(mcDTO.getAka033Flag());
/* 349 */       kz04.setAka065(aka065);
/* 350 */       sess.save(kz04);
/*     */     } 
/*     */     
/* 353 */     return null;
/*     */   }
/*     */   public String getAke001() throws AppException {
/* 356 */     String s = HBUtil.getSequence("SQ_AKE001");
/* 357 */     return s;
/*     */   }
/*     */   private void toStop(MedCatalogDTO mcDTO) throws AppException {
/* 360 */     HBSession sess = HBUtil.getHBSession();
/* 361 */     if (!mcDTO.getGrid2Data().equals("")) {
/* 362 */       JSONArray jList = JSONArray.fromObject(mcDTO.getGrid2Data());
/* 363 */       for (int i = 0; i < jList.size(); i++) {
/* 364 */         JSONObject jObj = jList.getJSONObject(i);
/* 365 */         if (!jObj.getString("ekz018").equals("") && 
/* 366 */           !jObj.getString("eke007").equals("") && 
/* 367 */           !jObj.getString("eke008").equals("")) {
/*     */ 
/*     */           
/* 370 */           Kz07 kz07 = new Kz07();
/* 371 */           kz07.setAaz233(Long.valueOf(Long.parseLong(
/* 372 */                   HBUtil.getSequence("SQ_AAZ233"))));
/* 373 */           kz07.setAaz236(Long.valueOf(Long.parseLong(
/* 374 */                   HBUtil.getSequence("SQ_AAZ236"))));
/*     */           
/* 376 */           kz07.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 377 */           if (!jObj.getString("aae031").equals("") && !jObj.getString("aae031").equals("null")) {
/*     */             
/* 379 */             kz07.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/* 380 */             if (kz07.getAae031().longValue() > (new Long(mcDTO.getAae031().replace("-", ""))).longValue()) {
/* 381 */               kz07.setAae031(new Long(mcDTO.getAae031().replace("-", "")));
/*     */             }
/*     */           } else {
/*     */             
/* 385 */             kz07.setAae031(new Long(mcDTO.getAae031().replace("-", "")));
/*     */           } 
/* 387 */           kz07.setEae020("20");
/* 388 */           kz07.setEkz018(jObj.getString("ekz018"));
/* 389 */           kz07.setEke007(jObj.getString("eke007"));
/* 390 */           kz07.setEke008(Double.valueOf(jObj.getDouble("eke008")));
/* 391 */           kz07.setAae011(
/* 392 */               SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 393 */           kz07.setAae036(HBUtil.getSysdate());
/* 394 */           kz07.setAae016("0");
/* 395 */           kz07.setAae100("1");
/* 396 */           kz07.setAke001(mcDTO.getAke001());
/* 397 */           sess.save(kz07);
/*     */         } 
/*     */       } 
/*     */     } 
/* 401 */     String aka065 = null;
/* 402 */     if (!mcDTO.getGrid1Data().equals("")) {
/* 403 */       JSONArray jList = JSONArray.fromObject(mcDTO.getGrid1Data());
/* 404 */       for (int i = 0; i < jList.size(); i++) {
/* 405 */         JSONObject jObj = jList.getJSONObject(i);
/*     */         
/* 407 */         if (!jObj.getString("eka018").equals("") && 
/* 408 */           !jObj.getString("aka065").equals("") && 
/* 409 */           !jObj.getString("aka057").equals("")) {
/*     */ 
/*     */ 
/*     */           
/* 413 */           if (jObj.getString("eka018").equals("10") && jObj.getString("aae031").equals("null")) {
/* 414 */             aka065 = jObj.getString("aka065");
/*     */           }
/*     */           
/* 417 */           Kz06 kz06 = new Kz06();
/* 418 */           CopyIgnoreProperty.copy(mcDTO, kz06);
/* 419 */           kz06.setAaz235(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ235"))));
/* 420 */           kz06.setEae020("20");
/* 421 */           kz06.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 422 */           if (!jObj.getString("aae031").equals("") && 
/* 423 */             !jObj.getString("aae031").equals("null")) {
/* 424 */             kz06.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/*     */           }
/*     */           
/* 427 */           kz06.setAka065(jObj.getString("aka065"));
/* 428 */           kz06.setEka018(jObj.getString("eka018"));
/* 429 */           kz06.setAka057(Double.valueOf(jObj.getDouble("aka057")));
/* 430 */           kz06.setAae011(
/* 431 */               SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 432 */           kz06.setAae036(HBUtil.getSysdate());
/* 433 */           kz06.setAae016("0");
/*     */           
/* 435 */           kz06.setAae100("1");
/* 436 */           kz06.setAae013("");
/* 437 */           sess.save(kz06);
/*     */         } 
/*     */       } 
/*     */     } 
/* 441 */     Kz04 kz04 = new Kz04();
/* 442 */     CopyIgnoreProperty.copy(mcDTO, kz04);
/* 443 */     kz04.setAaz231(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ231"))));
/* 444 */     kz04.setAke003("1");
/* 445 */     kz04.setAaa027("330400");
/* 446 */     kz04.setAae011(
/* 447 */         SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 448 */     kz04.setAae036(HBUtil.getSysdate());
/* 449 */     kz04.setAae016("0");
/* 450 */     kz04.setAka022(mcDTO.getAka022Flag());
/* 451 */     kz04.setAla011(mcDTO.getAla011Flag());
/* 452 */     kz04.setAma011(mcDTO.getAma011Flag());
/* 453 */     kz04.setAka033(mcDTO.getAka033Flag());
/* 454 */     kz04.setAka065(aka065);
/* 455 */     sess.save(kz04);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\MedicinecatalogmgmtBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
