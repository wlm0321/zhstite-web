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
/*     */ 
/*     */ public class InjuryCatalogBS
/*     */   extends BSSupport
/*     */ {
/*     */   public InjuryMedCatalogDTO findAcountInfo(String ake001) throws AppException {
/*  32 */     HBSession sess = HBUtil.getHBSession();
/*  33 */     InjuryMedCatalogDTO mcDTO = new InjuryMedCatalogDTO();
/*  34 */     List<Ka03> ka03List = sess.createQuery("from Ka03 where  aka063='400' and ala011='1' and aae016='1' and ake001=:ake001").setString("ake001", ake001).list();
/*  35 */     Ka03 ka03 = ka03List.get(0);
/*  36 */     if (ka03.getAae031() == null) {
/*  37 */       mcDTO.setAae031("");
/*     */     } else {
/*  39 */       mcDTO.setAae031(ka03.getAae031().toString());
/*     */     } 
/*  41 */     if (ka03.getAka068() == null) {
/*  42 */       mcDTO.setAka068("");
/*     */     } else {
/*  44 */       mcDTO.setAka068(ka03.getAka068().toString());
/*     */     } 
/*  46 */     mcDTO.setKa03List(ka03List);
/*  47 */     StringBuffer sql = new StringBuffer();
/*  48 */     sql.append("select a.eae020,a.eka018,a.aka065,a.aka057,a.aae030,a.aae031 ,a.aae100 ,a.aaz235 from Ka03 b,Ka21 a where b.aka063='400' and  b.ala011='1' and  a.ake001=b.ake001  and a.aae016='1' and a.aae100='1' and b.ake001='" + ake001 + "' order by a.eka018 ");
/*  49 */     Query query = sess.createQuery(sql.toString());
/*  50 */     List<?> ka21List = query.list();
/*  51 */     StringBuffer sql1 = new StringBuffer();
/*  52 */     sql1.append("select a.eae020,a.ekz018,a.eke007,a.eke008,a.aae100,a.aaz236,a.aae030,a.aae031  from Ka03 b,Ka22 a where b.aka063='400' and  b.ala011='1' and  a.ake001=b.ake001 and a.aae016='1' and a.aae100='1' and  b.ake001='" + ake001 + "' ");
/*  53 */     Query query1 = sess.createQuery(sql1.toString());
/*  54 */     List<?> ka22List = query1.list();
/*  55 */     mcDTO.setKa21List(ka21List);
/*  56 */     mcDTO.setKa22List(ka22List);
/*  57 */     return mcDTO;
/*     */   }
/*     */   public InjuryMedDTO getRepeat(InjuryMedDTO medDTO) throws AppException {
/*  60 */     HBSession sess = HBUtil.getHBSession();
/*  61 */     StringBuffer sql = new StringBuffer();
/*  62 */     StringBuffer sql1 = new StringBuffer();
/*     */     
/*  64 */     sql.append("select count(*) from Ka03 where aka063='400' and ala011='1' and aae016='1' and ake002='" + medDTO.getAke002() + "' ");
/*  65 */     if (medDTO.getBiaoji().equals("1") || medDTO.getBiaoji().equals("-1")) {
/*  66 */       sql.append(" and ake002<>'" + medDTO.getAke002_o() + "' ");
/*     */     }
/*  68 */     Query query = sess.createQuery(sql.toString());
/*  69 */     long ka03name = ((Long)query.uniqueResult()).longValue();
/*     */     
/*  71 */     sql1.append("select count(*) from Ka03 where aka063='400' and  ala011='1' and aae016='1' and  ake001='" + medDTO.getAke001() + "' ");
/*  72 */     if (medDTO.getBiaoji().equals("1") || medDTO.getBiaoji().equals("-1")) {
/*  73 */       sql1.append(" and ake001<>'" + medDTO.getAke001_o() + "' ");
/*     */     }
/*  75 */     query = sess.createQuery(sql1.toString());
/*  76 */     long ka03code = ((Long)query.uniqueResult()).longValue();
/*  77 */     if (ka03code > 0L) {
/*  78 */       medDTO.setErrmsg("缂栫爜");
/*  79 */       medDTO.setFlag("-1");
/*  80 */       return medDTO;
/*     */     } 
/*  82 */     if (ka03name > 0L) {
/*  83 */       medDTO.setErrmsg("鑽搧鍚嶇О");
/*  84 */       medDTO.setFlag("-1");
/*  85 */       return medDTO;
/*     */     } 
/*     */     
/*  88 */     StringBuffer sql2 = new StringBuffer();
/*  89 */     StringBuffer sql3 = new StringBuffer();
/*  90 */     sql2.append("select count(*) from Kz05 where aka063='400' and aae016='0' and ala011='1' and ake002='" + medDTO.getAke002() + "' ");
/*     */ 
/*     */ 
/*     */     
/*  94 */     Query query1 = sess.createQuery(sql2.toString());
/*  95 */     long kz05name = ((Long)query1.uniqueResult()).longValue();
/*     */     
/*  97 */     sql3.append("select count(*) from Kz05 where  aka063='400' and aae016='0'  and ala011='1' and ake001='" + medDTO.getAke001() + "' ");
/*     */ 
/*     */ 
/*     */     
/* 101 */     query1 = sess.createQuery(sql3.toString());
/* 102 */     long kz05code = ((Long)query1.uniqueResult()).longValue();
/* 103 */     if (kz05name > 0L) {
/* 104 */       medDTO.setErrmsg("鑽搧鍚嶇О鍦ㄦ湭瀹℃牳鑽搧涓?);
/* 105 */       medDTO.setFlag("-1");
/* 106 */       return medDTO;
/*     */     } 
/* 108 */     if (kz05code > 0L) {
/* 109 */       medDTO.setErrmsg("缂栫爜鍦ㄦ湭瀹℃牳鑽搧涓?);
/* 110 */       medDTO.setFlag("-1");
/* 111 */       return medDTO;
/*     */     } 
/* 113 */     medDTO.setFlag("0");
/* 114 */     return medDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InjuryCatalogDTO getIme(String ake002) throws AppException {
/* 124 */     InjuryCatalogDTO dto = new InjuryCatalogDTO();
/* 125 */     dto.setAka020(ImeMnemonicCode.getImeCOde(ake002, 1));
/* 126 */     dto.setAka021(ImeMnemonicCode.getImeCOde(ake002, 3));
/* 127 */     return dto;
/*     */   }
/*     */   
/*     */   public String getAke001(InjuryMedDTO medDTO) throws AppException {
/* 131 */     HBSession sess = HBUtil.getHBSession();
/* 132 */     String s = medDTO.getAke001().toLowerCase();
/* 133 */     int c = medDTO.getAke001().substring(0, 1).compareTo("9");
/*     */     
/* 135 */     if (c > 0) {
/* 136 */       String str1 = " select nvl(max(t) ,0) from ( select nvl(max(ake001) , 0) t from ka03  where aka063='400' and ala011='1' and ake001 like '" + 
/* 137 */         s + "%' " + 
/* 138 */         "   union all" + 
/* 139 */         " select nvl(max(ake001) , 0) t from kz05  where aka063='400' and ala011='1' and ake001 like '" + s + "%'" + 
/* 140 */         "   )";
/* 141 */       SQLQuery sQLQuery1 = sess.createSQLQuery(str1);
/*     */ 
/*     */       
/* 144 */       String str2 = sQLQuery1.uniqueResult().toString();
/*     */       
/* 146 */       if (str2.length() == 1) {
/* 147 */         long l2 = Long.valueOf(str2).longValue() + 1L;
/* 148 */         return String.valueOf(s) + l2;
/*     */       } 
/* 150 */       String subout = "";
/* 151 */       for (int j = 0; j < str2.length(); j++) {
/* 152 */         subout = String.valueOf(subout) + str2.substring(0, 1);
/* 153 */         str2 = str2.substring(1);
/* 154 */         int c11 = str2.compareTo("a");
/* 155 */         if (c11 <= 0) {
/*     */           break;
/*     */         }
/*     */       } 
/* 159 */       String str3 = str2.substring(str2.length() - 1, str2.length());
/* 160 */       int i = str3.compareTo("9");
/* 161 */       if (i >= 0) {
/* 162 */         str2 = str2.substring(0, str2.length() - 1);
/*     */       }
/* 164 */       long l = (new Long(str2)).longValue() + 1L;
/* 165 */       return String.valueOf(subout) + l;
/*     */     } 
/*     */ 
/*     */     
/* 169 */     String d = " select nvl(max(t) ,0) from ( select  nvl(max(ake001) , 0) t from ka03  where aka063='400' and  ala011='1' and  ake001<'a' union all  select  nvl(max(ake001) , 0) t from kz05  where aka063='400' and  ala011='1' and  ake001<'a' )";
/*     */ 
/*     */ 
/*     */     
/* 173 */     SQLQuery sQLQuery = sess.createSQLQuery(d);
/* 174 */     String ss = sQLQuery.uniqueResult().toString();
/* 175 */     String slast = ss.substring(ss.length() - 1, ss.length());
/* 176 */     int c1 = slast.compareTo("9");
/* 177 */     if (c1 >= 0) {
/* 178 */       ss = ss.substring(0, ss.length() - 1);
/*     */     }
/* 180 */     long l1 = (new Long(ss)).longValue() + 1L;
/* 181 */     String ret = (new StringBuilder(String.valueOf(l1))).toString();
/* 182 */     return ret;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(InjuryMedCatalogDTO mcDTO) throws AppException {
/* 191 */     HBSession sess = HBUtil.getHBSession();
/* 192 */     if (mcDTO.getAaz231() != null) {
/* 193 */       if (mcDTO.getBiaoji().equals("1")) {
/* 194 */         if (!mcDTO.getGrid2Data().equals("")) {
/* 195 */           JSONArray jList = JSONArray.fromObject(mcDTO.getGrid2Data());
/* 196 */           for (int i = 0; i < jList.size(); i++) {
/* 197 */             JSONObject jObj = jList.getJSONObject(i);
/* 198 */             if (!jObj.getString("ekz018").equals("") && 
/* 199 */               !jObj.getString("eke007").equals("") && 
/* 200 */               !jObj.getString("eke008").equals("")) {
/*     */ 
/*     */               
/* 203 */               Kz07 kz07 = new Kz07();
/* 204 */               kz07.setAaz233(Long.valueOf(Long.parseLong(
/* 205 */                       HBUtil.getSequence("SQ_AAZ233"))));
/* 206 */               kz07.setAaz236(Long.valueOf(Long.parseLong(
/* 207 */                       HBUtil.getSequence("SQ_AAZ236"))));
/*     */               
/* 209 */               kz07.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 210 */               if (!jObj.getString("aae031").equals("") && 
/* 211 */                 !jObj.getString("aae031").equals("null")) {
/* 212 */                 kz07.setAae031(new Long(jObj.getString("aae031")));
/*     */               }
/*     */               
/* 215 */               kz07.setEae020("30");
/* 216 */               kz07.setEkz018(jObj.getString("ekz018"));
/* 217 */               kz07.setEke007(jObj.getString("eke007"));
/* 218 */               kz07.setEke008(Double.valueOf(jObj.getDouble("eke008")));
/* 219 */               kz07.setAae011(
/* 220 */                   SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 221 */               kz07.setAae036(HBUtil.getSysdate());
/* 222 */               kz07.setAae016("0");
/*     */               
/* 224 */               kz07.setAae100("1");
/* 225 */               kz07.setAke001(mcDTO.getAke001());
/* 226 */               sess.save(kz07);
/*     */             } 
/*     */           } 
/*     */         } 
/* 230 */         String aka065 = null;
/* 231 */         if (!mcDTO.getGrid1Data().equals("")) {
/* 232 */           JSONArray jList = JSONArray.fromObject(mcDTO.getGrid1Data());
/* 233 */           for (int i = 0; i < jList.size(); i++) {
/* 234 */             JSONObject jObj = jList.getJSONObject(i);
/*     */             
/* 236 */             if (!jObj.getString("eka018").equals("") && 
/* 237 */               !jObj.getString("aka065").equals("")) {
/*     */ 
/*     */ 
/*     */               
/* 241 */               if (jObj.getString("eka018").equals("10") && jObj.getString("aae031").equals("")) {
/* 242 */                 aka065 = jObj.getString("aka065");
/*     */               }
/* 244 */               if (jObj.getDouble("aka057") != jObj.getDouble("aka057_o")) {
/* 245 */                 Kz06 kz06 = new Kz06();
/* 246 */                 CopyIgnoreProperty.copy(mcDTO, kz06);
/* 247 */                 kz06.setAaz235(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ235"))));
/* 248 */                 kz06.setEae020("30");
/* 249 */                 kz06.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 250 */                 if (!jObj.getString("aae031").equals("") && 
/* 251 */                   !jObj.getString("aae031").equals("null")) {
/* 252 */                   kz06.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/*     */                 }
/*     */                 
/* 255 */                 kz06.setAka065(jObj.getString("aka065"));
/* 256 */                 kz06.setEka018(jObj.getString("eka018"));
/* 257 */                 kz06.setAka057(Double.valueOf(jObj.getDouble("aka057")));
/* 258 */                 kz06.setAae011(
/* 259 */                     SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 260 */                 kz06.setAae036(HBUtil.getSysdate());
/* 261 */                 kz06.setAae016("0");
/*     */                 
/* 263 */                 kz06.setAae100("1");
/* 264 */                 sess.save(kz06);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/* 269 */         Kz05 kz05 = new Kz05();
/* 270 */         CopyIgnoreProperty.copy(mcDTO, kz05);
/* 271 */         kz05.setAaz231(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ231"))));
/* 272 */         kz05.setAke003("2");
/* 273 */         kz05.setAaa027("330400");
/* 274 */         kz05.setAae011(
/* 275 */             SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 276 */         kz05.setAae036(HBUtil.getSysdate());
/* 277 */         kz05.setAae016("0");
/* 278 */         kz05.setAka022(mcDTO.getAka022Flag());
/* 279 */         kz05.setAla011(mcDTO.getAla011Flag());
/* 280 */         kz05.setAma011(mcDTO.getAma011Flag());
/* 281 */         kz05.setAka033(mcDTO.getAka033Flag());
/* 282 */         kz05.setAka065(aka065);
/* 283 */         kz05.setAka038("1");
/* 284 */         kz05.setAka039("0");
/* 285 */         sess.save(kz05);
/*     */       } else {
/* 287 */         toStop(mcDTO);
/*     */       } 
/*     */     } else {
/*     */       
/* 291 */       mcDTO.setAaz231(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ231"))));
/* 292 */       if (!mcDTO.getGrid2Data().equals("")) {
/* 293 */         JSONArray jList = JSONArray.fromObject(mcDTO.getGrid2Data());
/* 294 */         for (int i = 0; i < jList.size(); i++) {
/* 295 */           JSONObject jObj = jList.getJSONObject(i);
/* 296 */           if (!jObj.getString("ekz018").equals("") && 
/* 297 */             !jObj.getString("eke007").equals("") && 
/* 298 */             !jObj.getString("eke008").equals("")) {
/*     */             
/* 300 */             Kz07 kz07 = new Kz07();
/* 301 */             kz07.setAaz233(Long.valueOf(Long.parseLong(
/* 302 */                     HBUtil.getSequence("SQ_AAZ233"))));
/* 303 */             kz07.setAaz236(Long.valueOf(Long.parseLong(
/* 304 */                     HBUtil.getSequence("SQ_AAZ236"))));
/*     */             
/* 306 */             kz07.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 307 */             if (!jObj.getString("aae031").equals("")) {
/* 308 */               kz07.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/*     */             }
/* 310 */             kz07.setEae020("30");
/* 311 */             kz07.setEkz018(jObj.getString("ekz018"));
/* 312 */             kz07.setEke007(jObj.getString("eke007"));
/* 313 */             kz07.setEke008(Double.valueOf(jObj.getDouble("eke008")));
/* 314 */             kz07.setAae011(
/* 315 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 316 */             kz07.setAae036(HBUtil.getSysdate());
/* 317 */             kz07.setAae016("0");
/*     */             
/* 319 */             kz07.setAae100("1");
/* 320 */             kz07.setAke001(mcDTO.getAke001());
/*     */             
/* 322 */             sess.save(kz07);
/*     */           } 
/*     */         } 
/*     */       } 
/* 326 */       String aka065 = null;
/* 327 */       if (!mcDTO.getGrid1Data().equals("")) {
/* 328 */         JSONArray jList = JSONArray.fromObject(mcDTO.getGrid1Data());
/* 329 */         for (int i = 0; i < jList.size(); i++) {
/* 330 */           JSONObject jObj = jList.getJSONObject(i);
/*     */           
/* 332 */           if (!jObj.getString("eka018").equals("") && 
/* 333 */             !jObj.getString("aka065").equals("")) {
/*     */ 
/*     */ 
/*     */             
/* 337 */             if (jObj.getString("eka018").equals("10") && jObj.getString("aae031").equals("null")) {
/* 338 */               aka065 = jObj.getString("aka065");
/*     */             }
/* 340 */             Kz06 kz06 = new Kz06();
/* 341 */             CopyIgnoreProperty.copy(mcDTO, kz06);
/* 342 */             kz06.setAaz235(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ235"))));
/* 343 */             kz06.setEae020("30");
/* 344 */             kz06.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 345 */             if (!jObj.getString("aae031").equals("") && 
/* 346 */               !jObj.getString("aae031").equals("null")) {
/* 347 */               kz06.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/*     */             }
/*     */             
/* 350 */             kz06.setAka065(jObj.getString("aka065"));
/* 351 */             kz06.setEka018(jObj.getString("eka018"));
/* 352 */             kz06.setAka057(Double.valueOf(jObj.getDouble("aka057")));
/* 353 */             kz06.setAae011(
/* 354 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 355 */             kz06.setAae036(HBUtil.getSysdate());
/* 356 */             kz06.setAae016("0");
/*     */             
/* 358 */             kz06.setAae100("1");
/* 359 */             sess.save(kz06);
/*     */           } 
/*     */         } 
/*     */       } 
/* 363 */       Kz05 kz05 = new Kz05();
/* 364 */       CopyIgnoreProperty.copy(mcDTO, kz05);
/* 365 */       kz05.setAaz231(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_Aaz231"))));
/* 366 */       kz05.setAke003("2");
/* 367 */       kz05.setAaa027("330400");
/* 368 */       kz05.setAae011(
/* 369 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 370 */       kz05.setAae036(HBUtil.getSysdate());
/* 371 */       kz05.setAae016("0");
/* 372 */       kz05.setAka022(mcDTO.getAka022Flag());
/* 373 */       kz05.setAla011(mcDTO.getAla011Flag());
/* 374 */       kz05.setAma011(mcDTO.getAma011Flag());
/* 375 */       kz05.setAka033(mcDTO.getAka033Flag());
/* 376 */       kz05.setAka065(aka065);
/* 377 */       kz05.setAka038("1");
/* 378 */       kz05.setAka039("0");
/* 379 */       sess.save(kz05);
/*     */     } 
/* 381 */     return null;
/*     */   }
/*     */   
/*     */   private void toStop(InjuryMedCatalogDTO mcDTO) throws AppException {
/* 385 */     HBSession sess = HBUtil.getHBSession();
/* 386 */     if (!mcDTO.getGrid2Data().equals("")) {
/* 387 */       JSONArray jList = JSONArray.fromObject(mcDTO.getGrid2Data());
/* 388 */       for (int i = 0; i < jList.size(); i++) {
/* 389 */         JSONObject jObj = jList.getJSONObject(i);
/* 390 */         if (!jObj.getString("ekz018").equals("") && 
/* 391 */           !jObj.getString("eke007").equals("") && 
/* 392 */           !jObj.getString("eke008").equals("")) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 398 */           Kz07 kz07 = new Kz07();
/* 399 */           kz07.setAaz233(Long.valueOf(Long.parseLong(
/* 400 */                   HBUtil.getSequence("SQ_AAZ233"))));
/* 401 */           kz07.setAaz236(Long.valueOf(Long.parseLong(
/* 402 */                   HBUtil.getSequence("SQ_AAZ236"))));
/*     */           
/* 404 */           kz07.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 405 */           if (!jObj.getString("aae031").equals("") && !jObj.getString("aae031").equals("null")) {
/*     */             
/* 407 */             kz07.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/* 408 */             if (kz07.getAae031().longValue() > (new Long(mcDTO.getAae031().replace("-", ""))).longValue()) {
/* 409 */               kz07.setAae031(new Long(mcDTO.getAae031().replace("-", "")));
/*     */             }
/*     */           }
/*     */           else {
/*     */             
/* 414 */             kz07.setAae031(new Long(mcDTO.getAae031().replace("-", "")));
/*     */           } 
/* 416 */           kz07.setEae020("30");
/* 417 */           kz07.setEkz018(jObj.getString("ekz018"));
/* 418 */           kz07.setEke007(jObj.getString("eke007"));
/* 419 */           kz07.setEke008(Double.valueOf(jObj.getDouble("eke008")));
/* 420 */           kz07.setAae011(
/* 421 */               SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 422 */           kz07.setAae036(HBUtil.getSysdate());
/* 423 */           kz07.setAae016("0");
/*     */           
/* 425 */           kz07.setAae100("1");
/* 426 */           kz07.setAke001(mcDTO.getAke001());
/*     */           
/* 428 */           sess.save(kz07);
/*     */         } 
/*     */       } 
/*     */     } 
/* 432 */     String aka065 = null;
/* 433 */     if (!mcDTO.getGrid1Data().equals("")) {
/* 434 */       JSONArray jList = JSONArray.fromObject(mcDTO.getGrid1Data());
/* 435 */       for (int i = 0; i < jList.size(); i++) {
/* 436 */         JSONObject jObj = jList.getJSONObject(i);
/*     */         
/* 438 */         if (!jObj.getString("eka018").equals("") && 
/* 439 */           !jObj.getString("aka065").equals("") && 
/* 440 */           !jObj.getString("aka057").equals("")) {
/*     */ 
/*     */ 
/*     */           
/* 444 */           if (jObj.getString("eka018").equals("10") && jObj.getString("aae031").equals("null")) {
/* 445 */             aka065 = jObj.getString("aka065");
/*     */           }
/*     */           
/* 448 */           Kz06 kz06 = new Kz06();
/* 449 */           CopyIgnoreProperty.copy(mcDTO, kz06);
/* 450 */           kz06.setAaz235(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ235"))));
/* 451 */           kz06.setEae020("30");
/* 452 */           kz06.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 453 */           if (!jObj.getString("aae031").equals("") && 
/* 454 */             !jObj.getString("aae031").equals("null")) {
/* 455 */             kz06.setAae031(new Long(jObj.getString("aae031").replace("-", "")));
/*     */           }
/*     */           
/* 458 */           kz06.setAka065(jObj.getString("aka065"));
/* 459 */           kz06.setEka018(jObj.getString("eka018"));
/* 460 */           kz06.setAka057(Double.valueOf(jObj.getDouble("aka057")));
/* 461 */           kz06.setAae011(
/* 462 */               SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 463 */           kz06.setAae036(HBUtil.getSysdate());
/* 464 */           kz06.setAae016("0");
/*     */           
/* 466 */           kz06.setAae100("1");
/* 467 */           sess.save(kz06);
/*     */         } 
/*     */       } 
/*     */     } 
/* 471 */     Kz05 kz05 = new Kz05();
/* 472 */     CopyIgnoreProperty.copy(mcDTO, kz05);
/* 473 */     kz05.setAaz231(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_Aaz231"))));
/* 474 */     kz05.setAke003("2");
/* 475 */     kz05.setAaa027("330400");
/* 476 */     kz05.setAae011(
/* 477 */         SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 478 */     kz05.setAae036(HBUtil.getSysdate());
/* 479 */     kz05.setAae016("0");
/* 480 */     kz05.setAka022(mcDTO.getAka022Flag());
/* 481 */     kz05.setAla011(mcDTO.getAla011Flag());
/* 482 */     kz05.setAma011(mcDTO.getAma011Flag());
/* 483 */     kz05.setAka033(mcDTO.getAka033Flag());
/* 484 */     kz05.setAka065(aka065);
/* 485 */     kz05.setAka038("1");
/* 486 */     kz05.setAka039("0");
/* 487 */     sess.save(kz05);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\InjuryCatalogBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
