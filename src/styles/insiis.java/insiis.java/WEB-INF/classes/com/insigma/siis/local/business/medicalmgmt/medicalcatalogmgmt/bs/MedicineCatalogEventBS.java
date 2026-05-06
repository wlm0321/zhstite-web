/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Aa01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.DiseaseCategoryDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.MedCatalogDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.MedDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka02;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Kz04;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Kz06;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Kz07;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Kz12;
/*     */ import com.insigma.siis.local.util.ComParameter;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.ImeMnemonicCode;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedicineCatalogEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   public MedCatalogDTO findAcountInfo(String ake001) throws AppException {
/*  44 */     HBSession sess = HBUtil.getHBSession();
/*  45 */     MedCatalogDTO mcDTO = new MedCatalogDTO();
/*  46 */     List<Ka02> ka02List = sess
/*  47 */       .createQuery("from Ka02 where aae016='1' and ake001=:ake001").setString(
/*  48 */         "ake001", ake001).list();
/*  49 */     Ka02 ka02 = ka02List.get(0);
/*  50 */     if (ka02.getAae031() == null) {
/*  51 */       mcDTO.setAae031("");
/*     */     } else {
/*  53 */       mcDTO.setAae031(ka02.getAae031().toString());
/*     */     } 
/*  55 */     if (ka02.getAka068() == null) {
/*  56 */       mcDTO.setAka068("");
/*     */     } else {
/*  58 */       mcDTO.setAka068(ka02.getAka068().toString());
/*     */     } 
/*  60 */     if (ka02.getEke004() == null) {
/*  61 */       mcDTO.setEke004("");
/*     */     } else {
/*  63 */       mcDTO.setEke004(ka02.getEke004().toString());
/*     */     } 
/*  65 */     mcDTO.setKa02List(ka02List);
/*  66 */     StringBuffer sql = new StringBuffer();
/*  67 */     sql.append("select a.eae020,a.eka018,a.aka065,a.aka057,a.aae030,a.aae031,a.aae100,a.aaz235 from Ka02 b,Ka21 a where a.ake001=b.ake001 and a.aae016='1' and a.aae100='1' and b.ake001='" + 
/*  68 */         ake001 + "' order by a.eka018 ");
/*  69 */     Query query = sess.createQuery(sql.toString());
/*  70 */     List<?> ka21List = query.list();
/*     */     
/*  72 */     StringBuffer sql1 = new StringBuffer();
/*  73 */     sql1.append("select a.eae020,a.ekz018,a.eke007,a.eke008,a.aae100,a.aaz236,a.aae030,a.aae031 from Ka02 b,Ka22 a where a.ake001=b.ake001 and a.aae016='1' and a.aae100='1' and b.ake001='" + 
/*     */         
/*  75 */         ake001 + "' ");
/*  76 */     Query query1 = sess.createQuery(sql1.toString());
/*  77 */     List<?> ka22List = query1.list();
/*  78 */     StringBuffer sql2 = new StringBuffer();
/*  79 */     sql2.append("select a.aaz238,a.aka068,a.aae030,a.aae031,a.aae100 from Ka02 b,Ka28 a where a.ake001=b.ake001 and a.aae016='1' and a.aae100='1' and b.ake001='" + 
/*  80 */         ake001 + "' ");
/*  81 */     Query query2 = sess.createQuery(sql2.toString());
/*  82 */     List<?> kz12List = query2.list();
/*  83 */     mcDTO.setKa21List(ka21List);
/*  84 */     mcDTO.setKa22List(ka22List);
/*  85 */     mcDTO.setKz12List(kz12List);
/*  86 */     return mcDTO;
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
/*  98 */     DiseaseCategoryDTO dto = new DiseaseCategoryDTO();
/*     */     
/* 100 */     dto.setAka020(ImeMnemonicCode.getImeCOde(ake002, 1));
/* 101 */     dto.setAka021(ImeMnemonicCode.getImeCOde(ake002, 3));
/* 102 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public MedDTO getRepeat(MedDTO medDTO) throws AppException {
/* 107 */     HBSession sess = HBUtil.getHBSession();
/* 108 */     StringBuffer sql = new StringBuffer();
/* 109 */     StringBuffer sql1 = new StringBuffer();
/*     */     
/* 111 */     sql.append("select count(*) from Ka02 where aae016='1' and ake002='" + medDTO.getAke002() + "' ");
/* 112 */     if (medDTO.getBiaoji().equals("1") || medDTO.getBiaoji().equals("-1")) {
/* 113 */       sql.append(" and ake002<>'" + medDTO.getAke002_o() + "' ");
/*     */     }
/* 115 */     sql.append(" and  ((" + medDTO.getAae030() + "<=aae030 and nvl('" + medDTO.getAae031() + "',99999999)>=nvl(aae031  ,99999999 ) ) or (aae030<=" + medDTO.getAae030() + " and nvl('" + medDTO.getAae031() + "',99999999)>=" + medDTO.getAae030() + " ) or(aae030<=nvl('" + medDTO.getAae031() + "',99999999) and nvl(aae031  ,99999999 )>=nvl('" + medDTO.getAae031() + "',99999999) ))  ");
/* 116 */     Query query = sess.createQuery(sql.toString());
/*     */ 
/*     */     
/* 119 */     sql1.append("select count(*) from Ka02 where aae016='1' and  ake001='" + medDTO.getAke001() + "' ");
/* 120 */     if (medDTO.getBiaoji().equals("1") || medDTO.getBiaoji().equals("-1")) {
/* 121 */       sql1.append(" and ake001<>'" + medDTO.getAke001_o() + "' ");
/*     */     }
/* 123 */     sql1.append(" and ((" + medDTO.getAae030() + "<=aae030 and nvl('" + medDTO.getAae031() + "',99999999)>=nvl(aae031  ,99999999 ) ) or (aae030<=" + medDTO.getAae030() + " and nvl('" + medDTO.getAae031() + "',99999999)>=" + medDTO.getAae030() + " ) or(aae030<=nvl('" + medDTO.getAae031() + "',99999999) and nvl(aae031  ,99999999 )>=nvl('" + medDTO.getAae031() + "',99999999) ))  ");
/*     */     
/* 125 */     query = sess.createQuery(sql1.toString());
/* 126 */     long ka02code = ((Long)query.uniqueResult()).longValue();
/* 127 */     if (ka02code > 0L) {
/* 128 */       medDTO.setErrmsg("缂栫爜");
/* 129 */       medDTO.setFlag("-1");
/* 130 */       return medDTO;
/*     */     } 
/*     */     
/* 133 */     StringBuffer sql2 = new StringBuffer();
/* 134 */     StringBuffer sql3 = new StringBuffer();
/* 135 */     sql2.append("select count(*) from Kz04 where aae016='0' and ake002='" + medDTO.getAke002() + "' ");
/* 136 */     Query query1 = sess.createQuery(sql2.toString());
/*     */ 
/*     */     
/* 139 */     sql3.append("select count(*) from Kz04 where  aae016='0' and ake001='" + medDTO.getAke001() + "' ");
/* 140 */     query1 = sess.createQuery(sql3.toString());
/* 141 */     long kz04code = ((Long)query1.uniqueResult()).longValue();
/* 142 */     if (kz04code > 0L) {
/* 143 */       medDTO.setErrmsg("缂栫爜鍦ㄦ湭瀹℃牳鑽搧涓?);
/* 144 */       medDTO.setFlag("-1");
/* 145 */       return medDTO;
/*     */     } 
/*     */     
/* 148 */     medDTO.setFlag("0");
/* 149 */     return medDTO;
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
/*     */   public DiseaseCategoryDTO getTyIme(String aka061) throws AppException {
/* 163 */     DiseaseCategoryDTO dto = new DiseaseCategoryDTO();
/* 164 */     dto.setAka020(ImeMnemonicCode.getImeCOde(aka061, 1));
/* 165 */     dto.setAka021(ImeMnemonicCode.getImeCOde(aka061, 3));
/* 166 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(MedCatalogDTO mcDTO) throws AppException {
/* 176 */     HBSession sess = HBUtil.getHBSession();
/* 177 */     if (mcDTO.getAaz231() != null) {
/* 178 */       if (mcDTO.getBiaoji().equals("1")) {
/* 179 */         if (!mcDTO.getGrid2Data().equals("")) {
/* 180 */           JSONArray jList = JSONArray.fromObject(mcDTO.getGrid2Data());
/* 181 */           for (int i = 0; i < jList.size(); i++) {
/* 182 */             JSONObject jObj = jList.getJSONObject(i);
/* 183 */             if (!jObj.getString("ekz018").equals("") && 
/* 184 */               !jObj.getString("eke007").equals("") && 
/* 185 */               !jObj.getString("eke008").equals("")) {
/*     */ 
/*     */ 
/*     */               
/* 189 */               Kz07 kz07 = new Kz07();
/* 190 */               kz07.setAaz233(Long.valueOf(Long.parseLong(
/* 191 */                       HBUtil.getSequence("SQ_AAZ233"))));
/* 192 */               kz07.setAaz236(Long.valueOf(Long.parseLong(
/* 193 */                       HBUtil.getSequence("SQ_AAZ236"))));
/*     */               
/* 195 */               kz07.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 196 */               if (!jObj.getString("aae031").equals("") && 
/* 197 */                 !jObj.getString("aae031").equals("null")) {
/* 198 */                 kz07.setAae031(new Long(jObj.getString("aae031")));
/*     */               }
/*     */ 
/*     */               
/* 202 */               kz07.setEae020("20");
/* 203 */               kz07.setEkz018(jObj.getString("ekz018"));
/* 204 */               kz07.setEke007(jObj.getString("eke007"));
/* 205 */               kz07.setEke008(Double.valueOf(jObj.getDouble("eke008")));
/* 206 */               kz07.setAae011(
/* 207 */                   SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 208 */               kz07.setAae036(HBUtil.getSysdate());
/* 209 */               kz07.setAae016("0");
/*     */               
/* 211 */               kz07.setAae100("1");
/* 212 */               kz07.setAke001(mcDTO.getAke001());
/* 213 */               kz07.setAaz308(mcDTO.getAaz308());
/* 214 */               sess.save(kz07);
/*     */             } 
/*     */           } 
/*     */         } 
/* 218 */         if (!mcDTO.getGrid3Data().equals("")) {
/* 219 */           JSONArray jList = JSONArray.fromObject(mcDTO.getGrid3Data());
/* 220 */           for (int i = 0; i < jList.size(); i++) {
/* 221 */             JSONObject jObj = jList.getJSONObject(i);
/* 222 */             if (((jObj.getString("aka068").equals("") ? 0 : 1) & (jObj.getString("aka068").equals("0") ? 0 : 1)) != 0 && !jObj.getString("aae030").equals("")) {
/* 223 */               Kz12 kz12 = new Kz12();
/* 224 */               kz12.setAaz238(Long.valueOf(Long.parseLong(
/* 225 */                       HBUtil.getSequence("SQ_AAZ238"))));
/* 226 */               kz12.setAaz308(mcDTO.getAaz308());
/* 227 */               kz12.setAaz002(mcDTO.getAaz002());
/* 228 */               kz12.setAke001(mcDTO.getAke001());
/* 229 */               kz12.setAke003("1");
/* 230 */               kz12.setAae030(new Long(jObj.getString("aae030")));
/* 231 */               if (!jObj.getString("aae031").equals("") && 
/* 232 */                 !jObj.getString("aae031").equals("null")) {
/* 233 */                 kz12.setAae031(new Long(jObj.getString("aae031")));
/*     */               }
/*     */               
/* 236 */               kz12.setAka068(Double.valueOf(jObj.getDouble("aka068")));
/* 237 */               kz12.setAae100("1");
/* 238 */               kz12.setAae011(
/* 239 */                   SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 240 */               kz12.setAae036(HBUtil.getSysdate());
/* 241 */               kz12.setAae016("0");
/* 242 */               sess.save(kz12);
/*     */             } 
/*     */           } 
/*     */         } 
/* 246 */         String aka065 = null;
/* 247 */         if (!mcDTO.getGrid1Data().equals("")) {
/* 248 */           JSONArray jList = JSONArray.fromObject(mcDTO.getGrid1Data());
/* 249 */           for (int i = 0; i < jList.size(); i++) {
/* 250 */             JSONObject jObj = jList.getJSONObject(i);
/*     */             
/* 252 */             if (!jObj.getString("eka018").equals("") && 
/* 253 */               !jObj.getString("aka065").equals("")) {
/*     */ 
/*     */ 
/*     */               
/* 257 */               if (jObj.getString("eka018").equals("10") && (jObj.getString("aae031").equals("") || jObj.getString("aae031").equals("null"))) {
/* 258 */                 aka065 = jObj.getString("aka065");
/*     */               }
/* 260 */               if (jObj.getDouble("aka065") != jObj.getDouble("aka065_o")) {
/* 261 */                 Kz06 kz06 = new Kz06();
/* 262 */                 CopyIgnoreProperty.copy(mcDTO, kz06);
/* 263 */                 kz06.setAae013("鐩綍淇敼");
/* 264 */                 kz06.setAaz235(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ235"))));
/* 265 */                 kz06.setEae020("20");
/* 266 */                 kz06.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 267 */                 if (!jObj.getString("aae031").equals("") && 
/* 268 */                   !jObj.getString("aae031").equals("null")) {
/* 269 */                   kz06.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/*     */                 }
/*     */                 
/* 272 */                 kz06.setAka065(jObj.getString("aka065"));
/* 273 */                 kz06.setEka018(jObj.getString("eka018"));
/* 274 */                 kz06.setAka057(Double.valueOf(jObj.getDouble("aka057")));
/* 275 */                 kz06.setAae011(
/* 276 */                     SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 277 */                 kz06.setAae036(HBUtil.getSysdate());
/* 278 */                 kz06.setAae016("0");
/*     */                 
/* 280 */                 kz06.setAae100("1");
/* 281 */                 sess.save(kz06);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 288 */         Kz04 kz04 = new Kz04();
/* 289 */         CopyIgnoreProperty.copy(mcDTO, kz04);
/* 290 */         kz04.setAaz231(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ231"))));
/* 291 */         kz04.setAke003("1");
/* 292 */         kz04.setAaa027("330400");
/* 293 */         kz04.setAae011(
/* 294 */             SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 295 */         kz04.setAae036(HBUtil.getSysdate());
/* 296 */         kz04.setAae016("0");
/* 297 */         kz04.setAka022(mcDTO.getAka022Flag());
/* 298 */         kz04.setAla011(mcDTO.getAla011Flag());
/* 299 */         kz04.setAma011(mcDTO.getAma011Flag());
/* 300 */         kz04.setAka033(mcDTO.getAka033Flag());
/* 301 */         kz04.setAka035(mcDTO.getAka035Flag());
/* 302 */         kz04.setAka065(aka065);
/* 303 */         kz04.setAka059(mcDTO.getAka059());
/* 304 */         sess.save(kz04);
/*     */       } else {
/* 306 */         toStop(mcDTO);
/*     */       } 
/*     */     } else {
/*     */       
/* 310 */       mcDTO.setAaz231(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ231"))));
/* 311 */       if (!mcDTO.getGrid2Data().equals("")) {
/* 312 */         JSONArray jList = JSONArray.fromObject(mcDTO.getGrid2Data());
/* 313 */         for (int i = 0; i < jList.size(); i++) {
/* 314 */           JSONObject jObj = jList.getJSONObject(i);
/* 315 */           if (!jObj.getString("ekz018").equals("") && 
/* 316 */             !jObj.getString("eke007").equals("") && 
/* 317 */             !jObj.getString("eke008").equals("")) {
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 322 */             Kz07 kz07 = new Kz07();
/* 323 */             kz07.setAaz233(Long.valueOf(Long.parseLong(
/* 324 */                     HBUtil.getSequence("SQ_AAZ233"))));
/* 325 */             kz07.setAaz236(Long.valueOf(Long.parseLong(
/* 326 */                     HBUtil.getSequence("SQ_AAZ236"))));
/*     */             
/* 328 */             kz07.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 329 */             if (!jObj.getString("aae031").equals("")) {
/* 330 */               kz07.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/*     */             }
/* 332 */             kz07.setEae020("20");
/* 333 */             kz07.setEkz018(jObj.getString("ekz018"));
/* 334 */             kz07.setEke007(jObj.getString("eke007"));
/* 335 */             kz07.setEke008(Double.valueOf(jObj.getDouble("eke008")));
/* 336 */             kz07.setAae011(
/* 337 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 338 */             kz07.setAae036(HBUtil.getSysdate());
/* 339 */             kz07.setAae016("0");
/*     */             
/* 341 */             kz07.setAae100("1");
/* 342 */             kz07.setAaz308(mcDTO.getAaz308());
/* 343 */             kz07.setAke001(mcDTO.getAke001());
/*     */             
/* 345 */             sess.save(kz07);
/*     */           } 
/*     */         } 
/*     */       } 
/* 349 */       String aka065 = null;
/* 350 */       if (!mcDTO.getGrid1Data().equals("")) {
/* 351 */         JSONArray jList = JSONArray.fromObject(mcDTO.getGrid1Data());
/* 352 */         for (int i = 0; i < jList.size(); i++) {
/* 353 */           JSONObject jObj = jList.getJSONObject(i);
/*     */           
/* 355 */           if (!jObj.getString("eka018").equals("") && 
/* 356 */             !jObj.getString("aka065").equals("")) {
/*     */ 
/*     */ 
/*     */             
/* 360 */             if (jObj.getString("eka018").equals("10") && (jObj.getString("aae031").equals("") || jObj.getString("aae031").equals("null"))) {
/* 361 */               aka065 = jObj.getString("aka065");
/*     */             }
/* 363 */             Kz06 kz06 = new Kz06();
/* 364 */             CopyIgnoreProperty.copy(mcDTO, kz06);
/* 365 */             kz06.setAaz235(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ235"))));
/* 366 */             kz06.setEae020("20");
/* 367 */             kz06.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 368 */             if (!jObj.getString("aae031").equals("") && 
/* 369 */               !jObj.getString("aae031").equals("null")) {
/* 370 */               kz06.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/*     */             }
/*     */             
/* 373 */             kz06.setAka065(jObj.getString("aka065"));
/* 374 */             kz06.setEka018(jObj.getString("eka018"));
/* 375 */             kz06.setAka057(Double.valueOf(jObj.getDouble("aka057")));
/* 376 */             kz06.setAae011(
/* 377 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 378 */             kz06.setAae036(HBUtil.getSysdate());
/* 379 */             kz06.setAae016("0");
/*     */             
/* 381 */             kz06.setAae100("1");
/* 382 */             sess.save(kz06);
/*     */           } 
/*     */         } 
/*     */       } 
/* 386 */       Kz04 kz04 = new Kz04();
/* 387 */       CopyIgnoreProperty.copy(mcDTO, kz04);
/* 388 */       kz04.setAaz231(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_Aaz231"))));
/* 389 */       kz04.setAke003("1");
/* 390 */       kz04.setAaa027("330400");
/* 391 */       kz04.setAae011(
/* 392 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 393 */       kz04.setAae036(HBUtil.getSysdate());
/* 394 */       kz04.setAae016("0");
/* 395 */       kz04.setAka022(mcDTO.getAka022Flag());
/* 396 */       kz04.setAla011(mcDTO.getAla011Flag());
/* 397 */       kz04.setAma011(mcDTO.getAma011Flag());
/* 398 */       kz04.setAka033(mcDTO.getAka033Flag());
/* 399 */       kz04.setAka035(mcDTO.getAka035Flag());
/* 400 */       kz04.setAka065(aka065);
/* 401 */       kz04.setAka059(mcDTO.getAka059());
/* 402 */       sess.save(kz04);
/*     */     } 
/*     */     
/* 405 */     return null;
/*     */   }
/*     */   public String getAke001(MedDTO medDTO) throws AppException {
/* 408 */     HBSession sess = HBUtil.getHBSession();
/* 409 */     String s = medDTO.getAke001().toLowerCase();
/* 410 */     Aa01 aa01 = ComParameter.getAa01("MEDICAL_REVERIFY_FLAG");
/* 411 */     int lllll = (new Integer(aa01.getAaa005())).intValue() - 1;
/*     */     
/* 413 */     int c = medDTO.getAke001().substring(0, 1).compareTo("9");
/*     */     
/* 415 */     if (c > 0) {
/*     */       
/* 417 */       String str1 = " select nvl(max(t) ,0) from ( select nvl(max(ake001) , 0) t from ka02  where  ake001 like '" + 
/* 418 */         s + "%' " + 
/* 419 */         "   union all" + 
/* 420 */         " select nvl(max(ake001) , 0) t from kz04  where  ake001 like '" + s + "%'" + 
/* 421 */         "   )";
/* 422 */       SQLQuery sQLQuery1 = sess.createSQLQuery(str1);
/*     */ 
/*     */       
/* 425 */       String str2 = sQLQuery1.uniqueResult().toString();
/*     */       
/* 427 */       if (str2.equals("0")) {
/* 428 */         String s1 = "1";
/* 429 */         for (int n = s.length(); n < lllll; n++) {
/* 430 */           s1 = "0" + s1;
/*     */         }
/*     */         
/* 433 */         return String.valueOf(s) + s1;
/*     */       } 
/* 435 */       String subout = "";
/* 436 */       for (int j = 0; j < str2.length(); j++) {
/* 437 */         subout = String.valueOf(subout) + str2.substring(0, 1);
/* 438 */         str2 = str2.substring(1);
/*     */         
/* 440 */         int c11 = str2.compareTo("9");
/* 441 */         if (c11 < 0) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */       
/* 446 */       String str3 = str2.substring(str2.length() - 1, str2.length());
/* 447 */       int k = str3.compareTo("9");
/* 448 */       if (k >= 0) {
/* 449 */         str2 = str2.substring(0, str2.length() - 1);
/*     */       }
/*     */ 
/*     */       
/* 453 */       long l = (new Long(str2)).longValue() + 1L;
/* 454 */       for (int m = s.length() + (new StringBuilder(String.valueOf(l))).toString().length(); m < lllll; m++) {
/* 455 */         subout = String.valueOf(subout) + "0";
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 461 */       return String.valueOf(subout) + l;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 466 */     String d = " select nvl(max(t) ,0) from ( select  nvl(max(ake001) , 0) t from ka02  where   ake001<='9' union all  select  nvl(max(ake001) , 0) t from kz04  where   ake001<='9' )";
/*     */ 
/*     */ 
/*     */     
/* 470 */     SQLQuery sQLQuery = sess.createSQLQuery(d);
/* 471 */     String ss = sQLQuery.uniqueResult().toString();
/* 472 */     String slast = ss.substring(ss.length() - 1, ss.length());
/* 473 */     int c1 = slast.compareTo("9");
/* 474 */     if (c1 >= 0) {
/* 475 */       ss = ss.substring(0, ss.length() - 1);
/*     */     }
/* 477 */     int leng1 = ss.length();
/* 478 */     long l1 = (new Long(ss)).longValue() + 1L;
/* 479 */     String ret = (new StringBuilder(String.valueOf(l1))).toString();
/*     */     
/* 481 */     for (int i = ret.length(); i < leng1; i++) {
/* 482 */       ret = "0" + ret;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 487 */     return ret;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void toStop(MedCatalogDTO mcDTO) throws AppException {
/* 496 */     HBSession sess = HBUtil.getHBSession();
/* 497 */     if (!mcDTO.getGrid2Data().equals("")) {
/* 498 */       JSONArray jList = JSONArray.fromObject(mcDTO.getGrid2Data());
/* 499 */       for (int i = 0; i < jList.size(); i++) {
/* 500 */         JSONObject jObj = jList.getJSONObject(i);
/* 501 */         if (!jObj.getString("ekz018").equals("") && 
/* 502 */           !jObj.getString("eke007").equals("") && 
/* 503 */           !jObj.getString("eke008").equals("")) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 509 */           Kz07 kz07 = new Kz07();
/* 510 */           kz07.setAaz233(Long.valueOf(Long.parseLong(
/* 511 */                   HBUtil.getSequence("SQ_AAZ233"))));
/* 512 */           kz07.setAaz236(Long.valueOf(Long.parseLong(
/* 513 */                   HBUtil.getSequence("SQ_AAZ236"))));
/*     */           
/* 515 */           kz07.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 516 */           if (!jObj.getString("aae031").equals("") && !jObj.getString("aae031").equals("null")) {
/*     */             
/* 518 */             kz07.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/* 519 */             if (kz07.getAae031().longValue() > (new Long(mcDTO.getAae031().replace("-", ""))).longValue()) {
/* 520 */               kz07.setAae031(new Long(mcDTO.getAae031().replace("-", "")));
/*     */             }
/*     */           }
/*     */           else {
/*     */             
/* 525 */             kz07.setAae031(new Long(mcDTO.getAae031().replace("-", "")));
/*     */           } 
/* 527 */           kz07.setEae020("20");
/* 528 */           kz07.setEkz018(jObj.getString("ekz018"));
/* 529 */           kz07.setEke007(jObj.getString("eke007"));
/* 530 */           kz07.setEke008(Double.valueOf(jObj.getDouble("eke008")));
/* 531 */           kz07.setAae011(
/* 532 */               SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 533 */           kz07.setAae036(HBUtil.getSysdate());
/* 534 */           kz07.setAae016("0");
/*     */           
/* 536 */           kz07.setAae100("1");
/* 537 */           kz07.setAke001(mcDTO.getAke001());
/* 538 */           kz07.setAaz308(mcDTO.getAaz308());
/* 539 */           sess.save(kz07);
/*     */         } 
/*     */       } 
/*     */     } 
/* 543 */     String aka065 = null;
/* 544 */     if (!mcDTO.getGrid1Data().equals("")) {
/* 545 */       JSONArray jList = JSONArray.fromObject(mcDTO.getGrid1Data());
/* 546 */       for (int i = 0; i < jList.size(); i++) {
/* 547 */         JSONObject jObj = jList.getJSONObject(i);
/*     */         
/* 549 */         if (!jObj.getString("eka018").equals("") && 
/* 550 */           !jObj.getString("aka065").equals("") && 
/* 551 */           !jObj.getString("aka057").equals("")) {
/*     */ 
/*     */ 
/*     */           
/* 555 */           if (jObj.getString("eka018").equals("10") && (jObj.getString("aae031").equals("") || jObj.getString("aae031").equals("null"))) {
/* 556 */             aka065 = jObj.getString("aka065");
/*     */           }
/*     */           
/* 559 */           Kz06 kz06 = new Kz06();
/* 560 */           CopyIgnoreProperty.copy(mcDTO, kz06);
/* 561 */           kz06.setAaz235(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ235"))));
/* 562 */           kz06.setEae020("20");
/* 563 */           kz06.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 564 */           if (!jObj.getString("aae031").equals("") && 
/* 565 */             !jObj.getString("aae031").equals("null")) {
/* 566 */             kz06.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/*     */           }
/*     */           
/* 569 */           kz06.setAka065(jObj.getString("aka065"));
/* 570 */           kz06.setEka018(jObj.getString("eka018"));
/* 571 */           kz06.setAka057(Double.valueOf(jObj.getDouble("aka057")));
/* 572 */           kz06.setAae011(
/* 573 */               SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 574 */           kz06.setAae036(HBUtil.getSysdate());
/* 575 */           kz06.setAae016("0");
/*     */           
/* 577 */           kz06.setAae100("1");
/* 578 */           kz06.setAae013("");
/* 579 */           sess.save(kz06);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 585 */     Kz04 kz04 = new Kz04();
/* 586 */     CopyIgnoreProperty.copy(mcDTO, kz04);
/* 587 */     kz04.setAaz231(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ231"))));
/* 588 */     kz04.setAke003("1");
/* 589 */     kz04.setAaa027("330400");
/* 590 */     kz04.setAae011(
/* 591 */         SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 592 */     kz04.setAae036(HBUtil.getSysdate());
/* 593 */     kz04.setAae016("0");
/* 594 */     kz04.setAka022(mcDTO.getAka022Flag());
/* 595 */     kz04.setAla011(mcDTO.getAla011Flag());
/* 596 */     kz04.setAma011(mcDTO.getAma011Flag());
/* 597 */     kz04.setAka033(mcDTO.getAka033Flag());
/* 598 */     kz04.setAka065(aka065);
/* 599 */     sess.save(kz04);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalcatalogmgmt\bs\MedicineCatalogEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
