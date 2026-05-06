/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryCatalogDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryMedCatalogDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryMedDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka03;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Kz05;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Kz06;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Kz07;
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
/*     */ public class InjuryClinicDirectoryBS
/*     */   extends BSSupport
/*     */ {
/*     */   public InjuryMedCatalogDTO findAcountInfo(String ake001) throws AppException {
/*  31 */     HBSession sess = HBUtil.getHBSession();
/*  32 */     InjuryMedCatalogDTO mcDTO = new InjuryMedCatalogDTO();
/*  33 */     List<Ka03> ka03List = sess.createQuery("from Ka03 where aka063 not in(400) and ala011='1' and aae016='1' and ake001=:ake001").setString("ake001", ake001).list();
/*  34 */     Ka03 ka03 = ka03List.get(0);
/*  35 */     if (ka03.getAae031() == null) {
/*  36 */       mcDTO.setAae031("");
/*     */     } else {
/*  38 */       mcDTO.setAae031(ka03.getAae031().toString());
/*     */     } 
/*  40 */     if (ka03.getAka068() == null) {
/*  41 */       mcDTO.setAka068("");
/*     */     } else {
/*  43 */       mcDTO.setAka068(ka03.getAka068().toString());
/*     */     } 
/*  45 */     mcDTO.setKa03List(ka03List);
/*  46 */     StringBuffer sql = new StringBuffer();
/*  47 */     sql.append("select a.eae020,a.eka018,a.aka065,a.aka057,a.aae030,a.aae031 ,a.aae100 ,a.aaz235 from Ka03 b,Ka21 a where b.aka063 not in(400) and b.ala011='1' and  a.ake001=b.ake001  and a.aae016='1' and a.aae100='1' and b.ake001='" + ake001 + "' order by a.eka018 ");
/*  48 */     Query query = sess.createQuery(sql.toString());
/*  49 */     List<?> ka21List = query.list();
/*  50 */     StringBuffer sql1 = new StringBuffer();
/*  51 */     sql1.append("select a.eae020,a.ekz018,a.eke007,a.eke008,a.aae100,a.aaz236,a.aae030,a.aae031  from Ka03 b,Ka22 a where b.aka063 not in(400) and b.ala011='1' and  a.ake001=b.ake001 and a.aae016='1' and a.aae100='1' and  b.ake001='" + ake001 + "' ");
/*  52 */     Query query1 = sess.createQuery(sql1.toString());
/*  53 */     List<?> ka22List = query1.list();
/*  54 */     mcDTO.setKa21List(ka21List);
/*  55 */     mcDTO.setKa22List(ka22List);
/*  56 */     return mcDTO;
/*     */   }
/*     */   public InjuryMedDTO getRepeat(InjuryMedDTO medDTO) throws AppException {
/*  59 */     HBSession sess = HBUtil.getHBSession();
/*  60 */     StringBuffer sql = new StringBuffer();
/*  61 */     StringBuffer sql1 = new StringBuffer();
/*     */     
/*  63 */     sql.append("select count(*) from Ka03 where aka063 not in(400) and ala011='1' and aae016='1' and ake002='" + medDTO.getAke002() + "' ");
/*  64 */     if (medDTO.getBiaoji().equals("1") || medDTO.getBiaoji().equals("-1")) {
/*  65 */       sql.append(" and ake002<>'" + medDTO.getAke002_o() + "' ");
/*     */     }
/*  67 */     Query query = sess.createQuery(sql.toString());
/*  68 */     long ka03name = ((Long)query.uniqueResult()).longValue();
/*     */     
/*  70 */     sql1.append("select count(*) from Ka03 where aka063 not in(400) and ala011='1' and aae016='1' and  ake001='" + medDTO.getAke001() + "' ");
/*  71 */     if (medDTO.getBiaoji().equals("1") || medDTO.getBiaoji().equals("-1")) {
/*  72 */       sql1.append(" and ake001<>'" + medDTO.getAke001_o() + "' ");
/*     */     }
/*  74 */     query = sess.createQuery(sql1.toString());
/*  75 */     long ka03code = ((Long)query.uniqueResult()).longValue();
/*  76 */     if (ka03code > 0L) {
/*  77 */       medDTO.setErrmsg("缂栫爜");
/*  78 */       medDTO.setFlag("-1");
/*  79 */       return medDTO;
/*     */     } 
/*  81 */     if (ka03name > 0L) {
/*  82 */       medDTO.setErrmsg("鑽搧鍚嶇О");
/*  83 */       medDTO.setFlag("-1");
/*  84 */       return medDTO;
/*     */     } 
/*     */     
/*  87 */     StringBuffer sql2 = new StringBuffer();
/*  88 */     StringBuffer sql3 = new StringBuffer();
/*  89 */     sql2.append("select count(*) from Kz05 where aka063 not in(400) and aae016='0' and ala011='1' and ake002='" + medDTO.getAke002() + "' ");
/*     */ 
/*     */ 
/*     */     
/*  93 */     Query query1 = sess.createQuery(sql2.toString());
/*  94 */     long kz05name = ((Long)query1.uniqueResult()).longValue();
/*     */     
/*  96 */     sql3.append("select count(*) from Kz05 where aka063 not in(400) and aae016='0'  and ala011='1' and ake001='" + medDTO.getAke001() + "' ");
/*     */ 
/*     */ 
/*     */     
/* 100 */     query1 = sess.createQuery(sql3.toString());
/* 101 */     long kz05code = ((Long)query1.uniqueResult()).longValue();
/* 102 */     if (kz05name > 0L) {
/* 103 */       medDTO.setErrmsg("鑽搧鍚嶇О鍦ㄦ湭瀹℃牳鑽搧涓?);
/* 104 */       medDTO.setFlag("-1");
/* 105 */       return medDTO;
/*     */     } 
/* 107 */     if (kz05code > 0L) {
/* 108 */       medDTO.setErrmsg("缂栫爜鍦ㄦ湭瀹℃牳鑽搧涓?);
/* 109 */       medDTO.setFlag("-1");
/* 110 */       return medDTO;
/*     */     } 
/* 112 */     medDTO.setFlag("0");
/* 113 */     return medDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InjuryCatalogDTO getIme(String ake002) throws AppException {
/* 123 */     InjuryCatalogDTO dto = new InjuryCatalogDTO();
/* 124 */     dto.setAka020(ImeMnemonicCode.getImeCOde(ake002, 1));
/* 125 */     dto.setAka021(ImeMnemonicCode.getImeCOde(ake002, 3));
/* 126 */     return dto;
/*     */   }
/*     */   
/*     */   public String getAke001(InjuryMedDTO medDTO) throws AppException {
/* 130 */     HBSession sess = HBUtil.getHBSession();
/* 131 */     String s = medDTO.getAke001().toLowerCase();
/* 132 */     int c = medDTO.getAke001().substring(0, 1).compareTo("9");
/*     */     
/* 134 */     if (c > 0) {
/* 135 */       String str1 = " select nvl(max(t) ,0) from ( select nvl(max(ake001) , 0) t from ka03  where aka063 not in(400) and  ala011='1' and ake001 like '" + 
/* 136 */         s + "%' " + 
/* 137 */         "   union all" + 
/* 138 */         " select nvl(max(ake001) , 0) t from kz05  where aka063 not in(400) and  ala011='1' and ake001 like '" + s + "%'" + 
/* 139 */         "   )";
/* 140 */       SQLQuery sQLQuery1 = sess.createSQLQuery(str1);
/*     */ 
/*     */       
/* 143 */       String str2 = sQLQuery1.uniqueResult().toString();
/*     */       
/* 145 */       if (str2.length() == 1) {
/* 146 */         long l2 = Long.valueOf(str2).longValue() + 1L;
/* 147 */         return String.valueOf(s) + l2;
/*     */       } 
/* 149 */       String subout = "";
/* 150 */       for (int j = 0; j < str2.length(); j++) {
/* 151 */         subout = String.valueOf(subout) + str2.substring(0, 1);
/* 152 */         str2 = str2.substring(1);
/* 153 */         int c11 = str2.compareTo("a");
/* 154 */         if (c11 <= 0) {
/*     */           break;
/*     */         }
/*     */       } 
/* 158 */       String str3 = str2.substring(str2.length() - 1, str2.length());
/* 159 */       int i = str3.compareTo("9");
/* 160 */       if (i >= 0) {
/* 161 */         str2 = str2.substring(0, str2.length() - 1);
/*     */       }
/* 163 */       long l = (new Long(str2)).longValue() + 1L;
/* 164 */       return String.valueOf(subout) + l;
/*     */     } 
/*     */ 
/*     */     
/* 168 */     String d = " select nvl(max(t) ,0) from ( select  nvl(max(ake001) , 0) t from ka03  where aka063 not in(400) and  ala011='1' and  ake001<'a' union all  select  nvl(max(ake001) , 0) t from kz05  where aka063 not in(400) and  ala011='1' and  ake001<'a' )";
/*     */ 
/*     */ 
/*     */     
/* 172 */     SQLQuery sQLQuery = sess.createSQLQuery(d);
/* 173 */     String ss = sQLQuery.uniqueResult().toString();
/* 174 */     String slast = ss.substring(ss.length() - 1, ss.length());
/* 175 */     int c1 = slast.compareTo("9");
/* 176 */     if (c1 >= 0) {
/* 177 */       ss = ss.substring(0, ss.length() - 1);
/*     */     }
/* 179 */     long l1 = (new Long(ss)).longValue() + 1L;
/* 180 */     String ret = (new StringBuilder(String.valueOf(l1))).toString();
/* 181 */     return ret;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(InjuryMedCatalogDTO mcDTO) throws AppException {
/* 190 */     HBSession sess = HBUtil.getHBSession();
/* 191 */     if (mcDTO.getAaz231() != null) {
/* 192 */       if (mcDTO.getBiaoji().equals("1")) {
/* 193 */         if (!mcDTO.getGrid2Data().equals("")) {
/* 194 */           JSONArray jList = JSONArray.fromObject(mcDTO.getGrid2Data());
/* 195 */           for (int i = 0; i < jList.size(); i++) {
/* 196 */             JSONObject jObj = jList.getJSONObject(i);
/* 197 */             if (!jObj.getString("ekz018").equals("") && 
/* 198 */               !jObj.getString("eke007").equals("") && 
/* 199 */               !jObj.getString("eke008").equals("")) {
/*     */ 
/*     */               
/* 202 */               Kz07 kz07 = new Kz07();
/* 203 */               kz07.setAaz233(Long.valueOf(Long.parseLong(
/* 204 */                       HBUtil.getSequence("SQ_AAZ233"))));
/* 205 */               kz07.setAaz236(Long.valueOf(Long.parseLong(
/* 206 */                       HBUtil.getSequence("SQ_AAZ236"))));
/*     */               
/* 208 */               kz07.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 209 */               if (!jObj.getString("aae031").equals("") && 
/* 210 */                 !jObj.getString("aae031").equals("null")) {
/* 211 */                 kz07.setAae031(new Long(jObj.getString("aae031")));
/*     */               }
/*     */               
/* 214 */               kz07.setEae020("30");
/* 215 */               kz07.setEkz018(jObj.getString("ekz018"));
/* 216 */               kz07.setEke007(jObj.getString("eke007"));
/* 217 */               kz07.setEke008(Double.valueOf(jObj.getDouble("eke008")));
/* 218 */               kz07.setAae011(
/* 219 */                   SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 220 */               kz07.setAae036(HBUtil.getSysdate());
/* 221 */               kz07.setAae016("0");
/*     */               
/* 223 */               kz07.setAae100("1");
/* 224 */               kz07.setAke001(mcDTO.getAke001());
/* 225 */               sess.save(kz07);
/*     */             } 
/*     */           } 
/*     */         } 
/* 229 */         String aka065 = null;
/* 230 */         if (!mcDTO.getGrid1Data().equals("")) {
/* 231 */           JSONArray jList = JSONArray.fromObject(mcDTO.getGrid1Data());
/* 232 */           for (int i = 0; i < jList.size(); i++) {
/* 233 */             JSONObject jObj = jList.getJSONObject(i);
/*     */             
/* 235 */             if (!jObj.getString("eka018").equals("") && 
/* 236 */               !jObj.getString("aka065").equals("")) {
/*     */ 
/*     */ 
/*     */               
/* 240 */               if (jObj.getString("eka018").equals("10") && jObj.getString("aae031").equals("null")) {
/* 241 */                 aka065 = jObj.getString("aka065");
/*     */               }
/* 243 */               if (jObj.getDouble("aka057") != jObj.getDouble("aka057_o")) {
/* 244 */                 Kz06 kz06 = new Kz06();
/* 245 */                 CopyIgnoreProperty.copy(mcDTO, kz06);
/* 246 */                 kz06.setAaz235(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ235"))));
/* 247 */                 kz06.setEae020("30");
/* 248 */                 kz06.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 249 */                 if (!jObj.getString("aae031").equals("") && 
/* 250 */                   !jObj.getString("aae031").equals("null")) {
/* 251 */                   kz06.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/*     */                 }
/*     */                 
/* 254 */                 kz06.setAka065(jObj.getString("aka065"));
/* 255 */                 kz06.setEka018(jObj.getString("eka018"));
/* 256 */                 kz06.setAka057(Double.valueOf(jObj.getDouble("aka057")));
/* 257 */                 kz06.setAae011(
/* 258 */                     SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 259 */                 kz06.setAae036(HBUtil.getSysdate());
/* 260 */                 kz06.setAae016("0");
/*     */                 
/* 262 */                 kz06.setAae100("1");
/* 263 */                 sess.save(kz06);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/* 268 */         Kz05 kz05 = new Kz05();
/* 269 */         CopyIgnoreProperty.copy(mcDTO, kz05);
/* 270 */         kz05.setAaz231(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ231"))));
/* 271 */         kz05.setAke003("2");
/* 272 */         kz05.setAaa027("330400");
/* 273 */         kz05.setAae011(
/* 274 */             SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 275 */         kz05.setAae036(HBUtil.getSysdate());
/* 276 */         kz05.setAae016("0");
/* 277 */         kz05.setAka022(mcDTO.getAka022Flag());
/* 278 */         kz05.setAla011(mcDTO.getAla011Flag());
/* 279 */         kz05.setAma011(mcDTO.getAma011Flag());
/* 280 */         kz05.setAka033(mcDTO.getAka033Flag());
/* 281 */         kz05.setAka065(aka065);
/* 282 */         sess.save(kz05);
/*     */       } else {
/* 284 */         toStop(mcDTO);
/*     */       } 
/*     */     } else {
/*     */       
/* 288 */       mcDTO.setAaz231(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ231"))));
/* 289 */       if (!mcDTO.getGrid2Data().equals("")) {
/* 290 */         JSONArray jList = JSONArray.fromObject(mcDTO.getGrid2Data());
/* 291 */         for (int i = 0; i < jList.size(); i++) {
/* 292 */           JSONObject jObj = jList.getJSONObject(i);
/* 293 */           if (!jObj.getString("ekz018").equals("") && 
/* 294 */             !jObj.getString("eke007").equals("") && 
/* 295 */             !jObj.getString("eke008").equals("")) {
/*     */             
/* 297 */             Kz07 kz07 = new Kz07();
/* 298 */             kz07.setAaz233(Long.valueOf(Long.parseLong(
/* 299 */                     HBUtil.getSequence("SQ_AAZ233"))));
/* 300 */             kz07.setAaz236(Long.valueOf(Long.parseLong(
/* 301 */                     HBUtil.getSequence("SQ_AAZ236"))));
/*     */             
/* 303 */             kz07.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 304 */             if (!jObj.getString("aae031").equals("")) {
/* 305 */               kz07.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/*     */             }
/* 307 */             kz07.setEae020("30");
/* 308 */             kz07.setEkz018(jObj.getString("ekz018"));
/* 309 */             kz07.setEke007(jObj.getString("eke007"));
/* 310 */             kz07.setEke008(Double.valueOf(jObj.getDouble("eke008")));
/* 311 */             kz07.setAae011(
/* 312 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 313 */             kz07.setAae036(HBUtil.getSysdate());
/* 314 */             kz07.setAae016("0");
/*     */             
/* 316 */             kz07.setAae100("1");
/* 317 */             kz07.setAke001(mcDTO.getAke001());
/*     */             
/* 319 */             sess.save(kz07);
/*     */           } 
/*     */         } 
/*     */       } 
/* 323 */       String aka065 = null;
/* 324 */       if (!mcDTO.getGrid1Data().equals("")) {
/* 325 */         JSONArray jList = JSONArray.fromObject(mcDTO.getGrid1Data());
/* 326 */         for (int i = 0; i < jList.size(); i++) {
/* 327 */           JSONObject jObj = jList.getJSONObject(i);
/*     */           
/* 329 */           if (!jObj.getString("eka018").equals("") && 
/* 330 */             !jObj.getString("aka065").equals("")) {
/*     */ 
/*     */ 
/*     */             
/* 334 */             if (jObj.getString("eka018").equals("10") && jObj.getString("aae031").equals("null")) {
/* 335 */               aka065 = jObj.getString("aka065");
/*     */             }
/* 337 */             Kz06 kz06 = new Kz06();
/* 338 */             CopyIgnoreProperty.copy(mcDTO, kz06);
/* 339 */             kz06.setAaz235(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ235"))));
/* 340 */             kz06.setEae020("30");
/* 341 */             kz06.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 342 */             if (!jObj.getString("aae031").equals("") && 
/* 343 */               !jObj.getString("aae031").equals("null")) {
/* 344 */               kz06.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/*     */             }
/*     */             
/* 347 */             kz06.setAka065(jObj.getString("aka065"));
/* 348 */             kz06.setEka018(jObj.getString("eka018"));
/* 349 */             kz06.setAka057(Double.valueOf(jObj.getDouble("aka057")));
/* 350 */             kz06.setAae011(
/* 351 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 352 */             kz06.setAae036(HBUtil.getSysdate());
/* 353 */             kz06.setAae016("0");
/*     */             
/* 355 */             kz06.setAae100("1");
/* 356 */             sess.save(kz06);
/*     */           } 
/*     */         } 
/*     */       } 
/* 360 */       Kz05 kz05 = new Kz05();
/* 361 */       CopyIgnoreProperty.copy(mcDTO, kz05);
/* 362 */       kz05.setAaz231(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_Aaz231"))));
/* 363 */       kz05.setAke003("2");
/* 364 */       kz05.setAaa027("330400");
/* 365 */       kz05.setAae011(
/* 366 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 367 */       kz05.setAae036(HBUtil.getSysdate());
/* 368 */       kz05.setAae016("0");
/* 369 */       kz05.setAka022(mcDTO.getAka022Flag());
/* 370 */       kz05.setAla011(mcDTO.getAla011Flag());
/* 371 */       kz05.setAma011(mcDTO.getAma011Flag());
/* 372 */       kz05.setAka033(mcDTO.getAka033Flag());
/* 373 */       kz05.setAka065(aka065);
/* 374 */       sess.save(kz05);
/*     */     } 
/* 376 */     return null;
/*     */   }
/*     */   
/*     */   private void toStop(InjuryMedCatalogDTO mcDTO) throws AppException {
/* 380 */     HBSession sess = HBUtil.getHBSession();
/* 381 */     if (!mcDTO.getGrid2Data().equals("")) {
/* 382 */       JSONArray jList = JSONArray.fromObject(mcDTO.getGrid2Data());
/* 383 */       for (int i = 0; i < jList.size(); i++) {
/* 384 */         JSONObject jObj = jList.getJSONObject(i);
/* 385 */         if (!jObj.getString("ekz018").equals("") && 
/* 386 */           !jObj.getString("eke007").equals("") && 
/* 387 */           !jObj.getString("eke008").equals("")) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 393 */           Kz07 kz07 = new Kz07();
/* 394 */           kz07.setAaz233(Long.valueOf(Long.parseLong(
/* 395 */                   HBUtil.getSequence("SQ_AAZ233"))));
/* 396 */           kz07.setAaz236(Long.valueOf(Long.parseLong(
/* 397 */                   HBUtil.getSequence("SQ_AAZ236"))));
/*     */           
/* 399 */           kz07.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 400 */           if (!jObj.getString("aae031").equals("") && !jObj.getString("aae031").equals("null")) {
/*     */             
/* 402 */             kz07.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/* 403 */             if (kz07.getAae031().longValue() > (new Long(mcDTO.getAae031().replace("-", ""))).longValue()) {
/* 404 */               kz07.setAae031(new Long(mcDTO.getAae031().replace("-", "")));
/*     */             }
/*     */           }
/*     */           else {
/*     */             
/* 409 */             kz07.setAae031(new Long(mcDTO.getAae031().replace("-", "")));
/*     */           } 
/* 411 */           kz07.setEae020("30");
/* 412 */           kz07.setEkz018(jObj.getString("ekz018"));
/* 413 */           kz07.setEke007(jObj.getString("eke007"));
/* 414 */           kz07.setEke008(Double.valueOf(jObj.getDouble("eke008")));
/* 415 */           kz07.setAae011(
/* 416 */               SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 417 */           kz07.setAae036(HBUtil.getSysdate());
/* 418 */           kz07.setAae016("0");
/*     */           
/* 420 */           kz07.setAae100("1");
/* 421 */           kz07.setAke001(mcDTO.getAke001());
/*     */           
/* 423 */           sess.save(kz07);
/*     */         } 
/*     */       } 
/*     */     } 
/* 427 */     String aka065 = null;
/* 428 */     if (!mcDTO.getGrid1Data().equals("")) {
/* 429 */       JSONArray jList = JSONArray.fromObject(mcDTO.getGrid1Data());
/* 430 */       for (int i = 0; i < jList.size(); i++) {
/* 431 */         JSONObject jObj = jList.getJSONObject(i);
/*     */         
/* 433 */         if (!jObj.getString("eka018").equals("") && 
/* 434 */           !jObj.getString("aka065").equals("") && 
/* 435 */           !jObj.getString("aka057").equals("")) {
/*     */ 
/*     */ 
/*     */           
/* 439 */           if (jObj.getString("eka018").equals("10") && jObj.getString("aae031").equals("null")) {
/* 440 */             aka065 = jObj.getString("aka065");
/*     */           }
/*     */           
/* 443 */           Kz06 kz06 = new Kz06();
/* 444 */           CopyIgnoreProperty.copy(mcDTO, kz06);
/* 445 */           kz06.setAaz235(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ235"))));
/* 446 */           kz06.setEae020("30");
/* 447 */           kz06.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 448 */           if (!jObj.getString("aae031").equals("") && 
/* 449 */             !jObj.getString("aae031").equals("null")) {
/* 450 */             kz06.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/*     */           }
/*     */           
/* 453 */           kz06.setAka065(jObj.getString("aka065"));
/* 454 */           kz06.setEka018(jObj.getString("eka018"));
/* 455 */           kz06.setAka057(Double.valueOf(jObj.getDouble("aka057")));
/* 456 */           kz06.setAae011(
/* 457 */               SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 458 */           kz06.setAae036(HBUtil.getSysdate());
/* 459 */           kz06.setAae016("0");
/*     */           
/* 461 */           kz06.setAae100("1");
/* 462 */           sess.save(kz06);
/*     */         } 
/*     */       } 
/*     */     } 
/* 466 */     Kz05 kz05 = new Kz05();
/* 467 */     CopyIgnoreProperty.copy(mcDTO, kz05);
/* 468 */     kz05.setAaz231(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_Aaz231"))));
/* 469 */     kz05.setAke003("2");
/* 470 */     kz05.setAaa027("330400");
/* 471 */     kz05.setAae011(
/* 472 */         SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 473 */     kz05.setAae036(HBUtil.getSysdate());
/* 474 */     kz05.setAae016("0");
/* 475 */     kz05.setAka022(mcDTO.getAka022Flag());
/* 476 */     kz05.setAla011(mcDTO.getAla011Flag());
/* 477 */     kz05.setAma011(mcDTO.getAma011Flag());
/* 478 */     kz05.setAka033(mcDTO.getAka033Flag());
/* 479 */     kz05.setAka065(aka065);
/* 480 */     sess.save(kz05);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\InjuryClinicDirectoryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
