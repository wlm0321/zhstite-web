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
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka03;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Kz05;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Kz06;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Kz07;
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
/*     */ 
/*     */ public class TreatmentCatalogEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   public MedCatalogDTO findAcountInfo(String ake001) throws AppException {
/*  44 */     HBSession sess = HBUtil.getHBSession();
/*  45 */     MedCatalogDTO mcDTO = new MedCatalogDTO();
/*  46 */     List<Ka03> ka03List = sess.createQuery("from Ka03 where    aae016='1' and ake001=:ake001").setString("ake001", ake001).list();
/*  47 */     Ka03 ka03 = ka03List.get(0);
/*  48 */     if (ka03.getAae031() == null) {
/*  49 */       mcDTO.setAae031("");
/*     */     } else {
/*  51 */       mcDTO.setAae031(ka03.getAae031().toString());
/*     */     } 
/*  53 */     if (ka03.getAka068() == null) {
/*  54 */       mcDTO.setAka068("");
/*     */     } else {
/*  56 */       mcDTO.setAka068(ka03.getAka068().toString());
/*     */     } 
/*  58 */     mcDTO.setKa03List(ka03List);
/*  59 */     StringBuffer sql = new StringBuffer();
/*  60 */     sql.append("select a.eae020,a.eka018,a.aka065,a.aka057,a.aae030,a.aae031 ,a.aae100 ,a.aaz235 from Ka03 b,Ka21 a where a.ake001=b.ake001  and a.aae016='1' and a.aae100='1' and b.ake001='" + ake001 + "' order by a.eka018 ");
/*  61 */     Query query = sess.createQuery(sql.toString());
/*  62 */     List<?> ka21List = query.list();
/*     */     
/*  64 */     StringBuffer sql1 = new StringBuffer();
/*  65 */     sql1.append("select a.eae020,a.ekz018,a.eke007,a.eke008,a.aae100,a.aaz236,a.aae030,a.aae031  from Ka03 b,Ka22 a where a.ake001=b.ake001 and a.aae016='1' and a.aae100='1' and  b.ake001='" + ake001 + "' ");
/*     */     
/*  67 */     Query query1 = sess.createQuery(sql1.toString());
/*  68 */     List<?> ka22List = query1.list();
/*  69 */     mcDTO.setKa21List(ka21List);
/*  70 */     mcDTO.setKa22List(ka22List);
/*  71 */     return mcDTO;
/*     */   }
/*     */   public MedDTO getRepeat(MedDTO medDTO) throws AppException {
/*  74 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  76 */     StringBuffer sql1 = new StringBuffer();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  87 */     sql1.append(" select count(*) from Ka03 where aae016='1' and  ake001='" + medDTO.getAke001() + "' ");
/*  88 */     if (medDTO.getBiaoji().equals("1") || medDTO.getBiaoji().equals("-1")) {
/*  89 */       sql1.append(" and ake001<>'" + medDTO.getAke001_o() + "' ");
/*     */     }
/*  91 */     sql1.append(" and ((" + medDTO.getAae030() + "<=aae030 and nvl('" + medDTO.getAae031() + "',99999999)>=nvl(aae031,99999999)) or (aae030<=" + medDTO.getAae030() + " and nvl('" + medDTO.getAae031() + "',99999999)>=" + medDTO.getAae030() + " ) or(aae030<=nvl('" + medDTO.getAae031() + "',99999999) and nvl(aae031  ,99999999 )>=nvl('" + medDTO.getAae031() + "',99999999) ))  ");
/*     */     
/*  93 */     Query query = sess.createQuery(sql1.toString());
/*  94 */     long ka03code = ((Long)query.uniqueResult()).longValue();
/*  95 */     if (ka03code > 0L) {
/*  96 */       medDTO.setErrmsg("缂栫爜");
/*  97 */       medDTO.setFlag("-1");
/*  98 */       return medDTO;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 108 */     StringBuffer sql3 = new StringBuffer();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 113 */     sql3.append("select count(*) from Kz05 where  aae016='0' and ake001='" + medDTO.getAke001() + "' ");
/* 114 */     Query query1 = sess.createQuery(sql3.toString());
/* 115 */     long kz05code = ((Long)query1.uniqueResult()).longValue();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 121 */     if (kz05code > 0L) {
/* 122 */       medDTO.setErrmsg("缂栫爜鍦ㄦ湭瀹℃牳鑽搧涓?);
/* 123 */       medDTO.setFlag("-1");
/* 124 */       return medDTO;
/*     */     } 
/*     */     
/* 127 */     medDTO.setFlag("0");
/* 128 */     return medDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DiseaseCategoryDTO getIme(String ake002) throws AppException {
/* 138 */     DiseaseCategoryDTO dto = new DiseaseCategoryDTO();
/*     */     
/* 140 */     dto.setAka020(ImeMnemonicCode.getImeCOde(ake002, 1));
/* 141 */     dto.setAka021(ImeMnemonicCode.getImeCOde(ake002, 3));
/* 142 */     return dto;
/*     */   }
/*     */   
/*     */   public String getAke001(MedDTO medDTO) throws AppException {
/* 146 */     HBSession sess = HBUtil.getHBSession();
/* 147 */     String s = medDTO.getAke001().toLowerCase();
/*     */     
/* 149 */     Aa01 aa01 = ComParameter.getAa01("MEDICAL_MEDCATA_LONG");
/* 150 */     int lllll = (new Integer(aa01.getAaa005())).intValue() - 1;
/*     */     
/* 152 */     int c = medDTO.getAke001().substring(0, 1).compareTo("9");
/*     */     
/* 154 */     if (c > 0) {
/* 155 */       String str1 = " select nvl(max(t) ,0) from ( select nvl(max(ake001) , 0) t from ka03  where  ake001 like '" + 
/* 156 */         s + "%' " + 
/* 157 */         "   union all" + 
/* 158 */         " select nvl(max(ake001) , 0) t from kz05  where  ake001 like '" + s + "%'" + 
/* 159 */         "   )";
/* 160 */       SQLQuery sQLQuery1 = sess.createSQLQuery(str1);
/*     */ 
/*     */       
/* 163 */       String str2 = sQLQuery1.uniqueResult().toString();
/* 164 */       if (str2.equals("0")) {
/* 165 */         String s1 = "1";
/* 166 */         for (int n = s.length(); n < lllll; n++) {
/* 167 */           s1 = "0" + s1;
/*     */         }
/*     */         
/* 170 */         return String.valueOf(s) + s1;
/*     */       } 
/* 172 */       String subout = "";
/* 173 */       for (int j = 0; j < str2.length(); j++) {
/* 174 */         subout = String.valueOf(subout) + str2.substring(0, 1);
/* 175 */         str2 = str2.substring(1);
/*     */         
/* 177 */         int c11 = str2.compareTo("9");
/* 178 */         if (c11 < 0) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */       
/* 183 */       String str3 = str2.substring(str2.length() - 1, str2.length());
/* 184 */       int k = str3.compareTo("9");
/* 185 */       if (k >= 0) {
/* 186 */         str2 = str2.substring(0, str2.length() - 1);
/*     */       }
/*     */ 
/*     */       
/* 190 */       long l = (new Long(str2)).longValue() + 1L;
/* 191 */       for (int m = s.length() + (new StringBuilder(String.valueOf(l))).toString().length(); m < lllll; m++) {
/* 192 */         subout = String.valueOf(subout) + "0";
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 198 */       return String.valueOf(subout) + l;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 204 */     String d = " select nvl(max(t) ,0) from ( select  nvl(max(ake001) , 0) t from ka03  where   ake001<='9'  union all  select  nvl(max(ake001) , 0) t from kz05  where   ake001<='9' )";
/*     */ 
/*     */ 
/*     */     
/* 208 */     SQLQuery sQLQuery = sess.createSQLQuery(d);
/* 209 */     String ss = sQLQuery.uniqueResult().toString();
/* 210 */     String slast = ss.substring(ss.length() - 1, ss.length());
/* 211 */     int c1 = slast.compareTo("9");
/* 212 */     if (c1 >= 0) {
/* 213 */       ss = ss.substring(0, ss.length() - 1);
/*     */     }
/* 215 */     int leng1 = ss.length();
/* 216 */     long l1 = (new Long(ss)).longValue() + 1L;
/* 217 */     String ret = (new StringBuilder(String.valueOf(l1))).toString();
/*     */     
/* 219 */     for (int i = ret.length(); i < leng1; i++) {
/* 220 */       ret = "0" + ret;
/*     */     }
/* 222 */     return ret;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(MedCatalogDTO mcDTO) throws AppException {
/* 232 */     HBSession sess = HBUtil.getHBSession();
/* 233 */     if (mcDTO.getAaz231() != null) {
/* 234 */       if (mcDTO.getBiaoji().equals("1")) {
/* 235 */         if (!mcDTO.getGrid2Data().equals("")) {
/* 236 */           JSONArray jList = JSONArray.fromObject(mcDTO.getGrid2Data());
/* 237 */           for (int i = 0; i < jList.size(); i++) {
/* 238 */             JSONObject jObj = jList.getJSONObject(i);
/* 239 */             if (!jObj.getString("ekz018").equals("") && 
/* 240 */               !jObj.getString("eke007").equals("") && 
/* 241 */               !jObj.getString("eke008").equals("")) {
/*     */               
/* 243 */               Kz07 kz07 = new Kz07();
/* 244 */               kz07.setAaz233(Long.valueOf(Long.parseLong(
/* 245 */                       HBUtil.getSequence("SQ_AAZ233"))));
/* 246 */               kz07.setAaz236(Long.valueOf(Long.parseLong(
/* 247 */                       HBUtil.getSequence("SQ_AAZ236"))));
/*     */               
/* 249 */               kz07.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 250 */               if (!jObj.getString("aae031").equals("") && 
/* 251 */                 !jObj.getString("aae031").equals("null")) {
/* 252 */                 kz07.setAae031(new Long(jObj.getString("aae031")));
/*     */               }
/*     */ 
/*     */               
/* 256 */               kz07.setEae020("20");
/* 257 */               kz07.setEkz018(jObj.getString("ekz018"));
/* 258 */               kz07.setEke007(jObj.getString("eke007"));
/* 259 */               kz07.setEke008(Double.valueOf(jObj.getDouble("eke008")));
/* 260 */               kz07.setAae011(
/* 261 */                   SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 262 */               kz07.setAae036(HBUtil.getSysdate());
/* 263 */               kz07.setAae016("0");
/*     */               
/* 265 */               kz07.setAae100("1");
/* 266 */               kz07.setAke001(mcDTO.getAke001());
/* 267 */               kz07.setAaz308(mcDTO.getAaz308());
/* 268 */               sess.save(kz07);
/*     */             } 
/*     */           } 
/*     */         } 
/* 272 */         String aka065 = null;
/* 273 */         if (!mcDTO.getGrid1Data().equals("")) {
/* 274 */           JSONArray jList = JSONArray.fromObject(mcDTO.getGrid1Data());
/* 275 */           for (int i = 0; i < jList.size(); i++) {
/* 276 */             JSONObject jObj = jList.getJSONObject(i);
/*     */             
/* 278 */             if (!jObj.getString("eka018").equals("") && 
/* 279 */               !jObj.getString("aka065").equals("")) {
/*     */ 
/*     */ 
/*     */               
/* 283 */               if (jObj.getString("eka018").equals("10") && jObj.getString("aae031").equals("")) {
/* 284 */                 aka065 = jObj.getString("aka065");
/*     */               }
/* 286 */               if (jObj.getDouble("aka065") != jObj.getDouble("aka065_o")) {
/* 287 */                 Kz06 kz06 = new Kz06();
/* 288 */                 CopyIgnoreProperty.copy(mcDTO, kz06);
/* 289 */                 kz06.setAaz235(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ235"))));
/* 290 */                 kz06.setEae020("20");
/* 291 */                 kz06.setAae013("鐩綍淇敼");
/* 292 */                 kz06.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 293 */                 if (!jObj.getString("aae031").equals("") && 
/* 294 */                   !jObj.getString("aae031").equals("null")) {
/* 295 */                   kz06.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/*     */                 }
/*     */                 
/* 298 */                 kz06.setAka065(jObj.getString("aka065"));
/* 299 */                 kz06.setEka018(jObj.getString("eka018"));
/* 300 */                 kz06.setAka057(Double.valueOf(jObj.getDouble("aka057")));
/* 301 */                 kz06.setAae011(
/* 302 */                     SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 303 */                 kz06.setAae036(HBUtil.getSysdate());
/* 304 */                 kz06.setAae016("0");
/*     */                 
/* 306 */                 kz06.setAae100("1");
/* 307 */                 sess.save(kz06);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 314 */         Kz05 kz05 = new Kz05();
/* 315 */         CopyIgnoreProperty.copy(mcDTO, kz05);
/* 316 */         kz05.setAaz231(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ231"))));
/* 317 */         kz05.setAke003("2");
/* 318 */         kz05.setAaa027("330400");
/* 319 */         kz05.setAae011(
/* 320 */             SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 321 */         kz05.setAae036(HBUtil.getSysdate());
/* 322 */         kz05.setAae016("0");
/* 323 */         kz05.setAka022(mcDTO.getAka022Flag());
/* 324 */         kz05.setAla011(mcDTO.getAla011Flag());
/* 325 */         kz05.setAma011(mcDTO.getAma011Flag());
/* 326 */         kz05.setAka033(mcDTO.getAka033Flag());
/* 327 */         kz05.setAka035(mcDTO.getAka035Flag());
/* 328 */         kz05.setAka065(aka065);
/* 329 */         kz05.setAke001(kz05.getAke001());
/* 330 */         sess.save(kz05);
/*     */       } else {
/* 332 */         toStop(mcDTO);
/*     */       } 
/*     */     } else {
/*     */       
/* 336 */       mcDTO.setAaz231(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ231"))));
/* 337 */       if (!mcDTO.getGrid2Data().equals("")) {
/* 338 */         JSONArray jList = JSONArray.fromObject(mcDTO.getGrid2Data());
/* 339 */         for (int i = 0; i < jList.size(); i++) {
/* 340 */           JSONObject jObj = jList.getJSONObject(i);
/* 341 */           if (!jObj.getString("ekz018").equals("") && 
/* 342 */             !jObj.getString("eke007").equals("") && 
/* 343 */             !jObj.getString("eke008").equals("")) {
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 348 */             Kz07 kz07 = new Kz07();
/* 349 */             kz07.setAaz233(Long.valueOf(Long.parseLong(
/* 350 */                     HBUtil.getSequence("SQ_AAZ233"))));
/* 351 */             kz07.setAaz236(Long.valueOf(Long.parseLong(
/* 352 */                     HBUtil.getSequence("SQ_AAZ236"))));
/*     */             
/* 354 */             kz07.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 355 */             if (!jObj.getString("aae031").equals("")) {
/* 356 */               kz07.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/*     */             }
/* 358 */             kz07.setEae020("20");
/* 359 */             kz07.setEkz018(jObj.getString("ekz018"));
/* 360 */             kz07.setEke007(jObj.getString("eke007"));
/* 361 */             kz07.setEke008(Double.valueOf(jObj.getDouble("eke008")));
/* 362 */             kz07.setAae011(
/* 363 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 364 */             kz07.setAae036(HBUtil.getSysdate());
/* 365 */             kz07.setAae016("0");
/*     */             
/* 367 */             kz07.setAae100("1");
/* 368 */             kz07.setAke001(mcDTO.getAke001());
/* 369 */             kz07.setAaz308(mcDTO.getAaz308());
/* 370 */             sess.save(kz07);
/*     */           } 
/*     */         } 
/*     */       } 
/* 374 */       String aka065 = null;
/* 375 */       if (!mcDTO.getGrid1Data().equals("")) {
/* 376 */         JSONArray jList = JSONArray.fromObject(mcDTO.getGrid1Data());
/* 377 */         for (int i = 0; i < jList.size(); i++) {
/* 378 */           JSONObject jObj = jList.getJSONObject(i);
/*     */           
/* 380 */           if (!jObj.getString("eka018").equals("") && 
/* 381 */             !jObj.getString("aka065").equals("")) {
/*     */ 
/*     */ 
/*     */             
/* 385 */             if (jObj.getString("eka018").equals("10") && jObj.getString("aae031").equals("")) {
/* 386 */               aka065 = jObj.getString("aka065");
/*     */             }
/* 388 */             Kz06 kz06 = new Kz06();
/* 389 */             CopyIgnoreProperty.copy(mcDTO, kz06);
/* 390 */             kz06.setAaz235(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ235"))));
/* 391 */             kz06.setAae013("");
/* 392 */             kz06.setEae020("20");
/* 393 */             kz06.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 394 */             if (!jObj.getString("aae031").equals("") && 
/* 395 */               !jObj.getString("aae031").equals("null")) {
/* 396 */               kz06.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/*     */             }
/*     */             
/* 399 */             kz06.setAka065(jObj.getString("aka065"));
/* 400 */             kz06.setEka018(jObj.getString("eka018"));
/* 401 */             kz06.setAka057(Double.valueOf(jObj.getDouble("aka057")));
/* 402 */             kz06.setAae011(
/* 403 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 404 */             kz06.setAae036(HBUtil.getSysdate());
/* 405 */             kz06.setAae016("0");
/*     */             
/* 407 */             kz06.setAae100("1");
/* 408 */             sess.save(kz06);
/*     */           } 
/*     */         } 
/*     */       } 
/* 412 */       Kz05 kz05 = new Kz05();
/* 413 */       CopyIgnoreProperty.copy(mcDTO, kz05);
/* 414 */       kz05.setAaz231(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_Aaz231"))));
/* 415 */       kz05.setAke003("2");
/* 416 */       kz05.setAaa027("330400");
/* 417 */       kz05.setAae011(
/* 418 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 419 */       kz05.setAae036(HBUtil.getSysdate());
/* 420 */       kz05.setAae016("0");
/* 421 */       kz05.setAka022(mcDTO.getAka022Flag());
/* 422 */       kz05.setAla011(mcDTO.getAla011Flag());
/* 423 */       kz05.setAma011(mcDTO.getAma011Flag());
/* 424 */       kz05.setAka033(mcDTO.getAka033Flag());
/* 425 */       kz05.setAka035(mcDTO.getAka035Flag());
/* 426 */       kz05.setAka065(aka065);
/* 427 */       sess.save(kz05);
/*     */     } 
/*     */ 
/*     */     
/* 431 */     return null;
/*     */   }
/*     */   private void toStop(MedCatalogDTO mcDTO) throws AppException {
/* 434 */     HBSession sess = HBUtil.getHBSession();
/* 435 */     if (!mcDTO.getGrid2Data().equals("")) {
/* 436 */       JSONArray jList = JSONArray.fromObject(mcDTO.getGrid2Data());
/* 437 */       for (int i = 0; i < jList.size(); i++) {
/* 438 */         JSONObject jObj = jList.getJSONObject(i);
/* 439 */         if (!jObj.getString("ekz018").equals("") && 
/* 440 */           !jObj.getString("eke007").equals("") && 
/* 441 */           !jObj.getString("eke008").equals("")) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 447 */           Kz07 kz07 = new Kz07();
/* 448 */           kz07.setAaz233(Long.valueOf(Long.parseLong(
/* 449 */                   HBUtil.getSequence("SQ_AAZ233"))));
/* 450 */           kz07.setAaz236(Long.valueOf(Long.parseLong(
/* 451 */                   HBUtil.getSequence("SQ_AAZ236"))));
/*     */           
/* 453 */           kz07.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 454 */           if (!jObj.getString("aae031").equals("") && !jObj.getString("aae031").equals("null")) {
/*     */             
/* 456 */             kz07.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/* 457 */             if (kz07.getAae031().longValue() > (new Long(mcDTO.getAae031().replace("-", ""))).longValue()) {
/* 458 */               kz07.setAae031(new Long(mcDTO.getAae031().replace("-", "")));
/*     */             }
/*     */           }
/*     */           else {
/*     */             
/* 463 */             kz07.setAae031(new Long(mcDTO.getAae031().replace("-", "")));
/*     */           } 
/* 465 */           kz07.setEae020("20");
/* 466 */           kz07.setEkz018(jObj.getString("ekz018"));
/* 467 */           kz07.setEke007(jObj.getString("eke007"));
/* 468 */           kz07.setEke008(Double.valueOf(jObj.getDouble("eke008")));
/* 469 */           kz07.setAae011(
/* 470 */               SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 471 */           kz07.setAae036(HBUtil.getSysdate());
/* 472 */           kz07.setAae016("0");
/*     */           
/* 474 */           kz07.setAae100("1");
/* 475 */           kz07.setAke001(mcDTO.getAke001());
/* 476 */           kz07.setAaz308(mcDTO.getAaz308());
/* 477 */           sess.save(kz07);
/*     */         } 
/*     */       } 
/*     */     } 
/* 481 */     String aka065 = null;
/* 482 */     if (!mcDTO.getGrid1Data().equals("")) {
/* 483 */       JSONArray jList = JSONArray.fromObject(mcDTO.getGrid1Data());
/* 484 */       for (int i = 0; i < jList.size(); i++) {
/* 485 */         JSONObject jObj = jList.getJSONObject(i);
/*     */         
/* 487 */         if (!jObj.getString("eka018").equals("") && 
/* 488 */           !jObj.getString("aka065").equals("") && 
/* 489 */           !jObj.getString("aka057").equals("")) {
/*     */ 
/*     */ 
/*     */           
/* 493 */           if (jObj.getString("eka018").equals("10") && jObj.getString("aae031").equals("")) {
/* 494 */             aka065 = jObj.getString("aka065");
/*     */           }
/*     */           
/* 497 */           Kz06 kz06 = new Kz06();
/* 498 */           CopyIgnoreProperty.copy(mcDTO, kz06);
/* 499 */           kz06.setAaz235(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ235"))));
/* 500 */           kz06.setEae020("20");
/* 501 */           kz06.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 502 */           if (!jObj.getString("aae031").equals("") && 
/* 503 */             !jObj.getString("aae031").equals("null")) {
/* 504 */             kz06.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/*     */           }
/*     */           
/* 507 */           kz06.setAka065(jObj.getString("aka065"));
/* 508 */           kz06.setEka018(jObj.getString("eka018"));
/* 509 */           kz06.setAka057(Double.valueOf(jObj.getDouble("aka057")));
/* 510 */           kz06.setAae011(
/* 511 */               SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 512 */           kz06.setAae036(HBUtil.getSysdate());
/* 513 */           kz06.setAae016("0");
/*     */           
/* 515 */           kz06.setAae100("1");
/* 516 */           sess.save(kz06);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 522 */     Kz05 kz05 = new Kz05();
/* 523 */     CopyIgnoreProperty.copy(mcDTO, kz05);
/* 524 */     kz05.setAaz231(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_Aaz231"))));
/* 525 */     kz05.setAke003("2");
/* 526 */     kz05.setAaa027("330400");
/* 527 */     kz05.setAae011(
/* 528 */         SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 529 */     kz05.setAae036(HBUtil.getSysdate());
/* 530 */     kz05.setAae016("0");
/* 531 */     kz05.setAka022(mcDTO.getAka022Flag());
/* 532 */     kz05.setAla011(mcDTO.getAla011Flag());
/* 533 */     kz05.setAma011(mcDTO.getAma011Flag());
/* 534 */     kz05.setAka033(mcDTO.getAka033Flag());
/* 535 */     kz05.setAka065(aka065);
/* 536 */     sess.save(kz05);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalcatalogmgmt\bs\TreatmentCatalogEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
