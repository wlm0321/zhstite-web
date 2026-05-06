/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.MedCatalogDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.MedDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka02;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka03;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka21;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka22;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka28;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Kz04;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Kz05;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Kz06;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Kz07;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Kz12;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Ke12;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Calendar;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class ListVerifyBS
/*     */ {
/*     */   public MedCatalogDTO findAcountInfoYP(MedDTO medDTO) throws AppException {
/*  29 */     HBSession sess = HBUtil.getHBSession();
/*  30 */     MedCatalogDTO mcDTO = new MedCatalogDTO();
/*  31 */     List<Kz04> kz04List = sess
/*  32 */       .createQuery("from Kz04 where  aaz308=:aaz308").setString(
/*  33 */         "aaz308", medDTO.getAaz308()).list();
/*  34 */     Kz04 kz04 = kz04List.get(0);
/*  35 */     if (kz04.getAae031() == null) {
/*  36 */       mcDTO.setAae031("");
/*     */     } else {
/*  38 */       mcDTO.setAae031(kz04.getAae031().toString());
/*     */     } 
/*  40 */     if (kz04.getAka068() == null) {
/*  41 */       mcDTO.setAka068("");
/*     */     } else {
/*  43 */       mcDTO.setAka068(kz04.getAka068().toString());
/*     */     } 
/*  45 */     if (kz04.getEke004() == null) {
/*  46 */       mcDTO.setEke004("");
/*     */     } else {
/*  48 */       mcDTO.setEke004(kz04.getEke004().toString());
/*     */     } 
/*  50 */     mcDTO.setKz04List(kz04List);
/*  51 */     StringBuffer sql = new StringBuffer();
/*  52 */     sql
/*  53 */       .append("select a.eae020,a.eka018,a.aka065,a.aka057,a.aae030,a.aae031 ,a.aae100 ,a.aaz235 from Kz04 b,Kz06 a where  a.aaz308=b.aaz308   and b.aaz308= " + 
/*  54 */         medDTO.getAaz308() + "  order by a.eka018 ");
/*  55 */     Query query = sess.createQuery(sql.toString());
/*  56 */     List<?> ka21List = query.list();
/*     */     
/*  58 */     StringBuffer sql1 = new StringBuffer();
/*  59 */     sql1
/*  60 */       .append("select a.eae020,a.ekz018,a.eke007,a.eke008,a.aae100,a.aaz236,a.aae030,a.aae031   from Kz04 b,Kz07 a where  a.aaz308=b.aaz308   and b.aaz308=" + 
/*     */         
/*  62 */         medDTO.getAaz308() + "  ");
/*  63 */     Query query1 = sess.createQuery(sql1.toString());
/*  64 */     List<?> ka22List = query1.list();
/*  65 */     StringBuffer sql2 = new StringBuffer();
/*  66 */     sql2.append("select a.aaz238,a.aka068,a.aae030,a.aae031,a.aae100 from Ka02 b,Kz12 a where a.ake001=b.ake001 and a.aae016='0' and a.aae100='1' and a.aaz308='" + 
/*  67 */         medDTO.getAaz308() + "' ");
/*  68 */     Query query2 = sess.createQuery(sql2.toString());
/*  69 */     List<?> kz12List = query2.list();
/*  70 */     mcDTO.setKa21List(ka21List);
/*  71 */     mcDTO.setKa22List(ka22List);
/*  72 */     mcDTO.setKz12List(kz12List);
/*  73 */     return mcDTO;
/*     */   }
/*     */   
/*     */   public MedCatalogDTO findAcountInfoZL(MedDTO medDTO) throws AppException {
/*  77 */     HBSession sess = HBUtil.getHBSession();
/*  78 */     MedCatalogDTO mcDTO = new MedCatalogDTO();
/*  79 */     List<Kz05> kz05List = sess.createQuery("from Kz05 where   aaz308=:aaz308").setString(
/*  80 */         "aaz308", medDTO.getAaz308()).list();
/*  81 */     Kz05 kz05 = kz05List.get(0);
/*  82 */     if (kz05.getAae031() == null) {
/*  83 */       mcDTO.setAae031("");
/*     */     } else {
/*  85 */       mcDTO.setAae031(kz05.getAae031().toString());
/*     */     } 
/*  87 */     if (kz05.getAka068() == null) {
/*  88 */       mcDTO.setAka068("");
/*     */     } else {
/*  90 */       mcDTO.setAka068(kz05.getAka068().toString());
/*     */     } 
/*  92 */     mcDTO.setKz05List(kz05List);
/*  93 */     StringBuffer sql = new StringBuffer();
/*  94 */     sql.append("select a.eae020,a.eka018,a.aka065,a.aka057,a.aae030,a.aae031 ,a.aae100 ,a.aaz235 from Kz05 b,Kz06 a where a.aaz308=b.aaz308  and b.aaz308= " + medDTO.getAaz308() + "  ");
/*  95 */     Query query = sess.createQuery(sql.toString());
/*  96 */     List<?> ka21List = query.list();
/*     */     
/*  98 */     StringBuffer sql1 = new StringBuffer();
/*  99 */     sql1.append("select a.eae020,a.ekz018,a.eke007,a.eke008,a.aae100,a.aaz236,a.aae030,a.aae031  from Kz05 b,Kz07 a where a.aaz308=b.aaz308  and b.aaz308= " + medDTO.getAaz308() + "  ");
/*     */     
/* 101 */     Query query1 = sess.createQuery(sql1.toString());
/* 102 */     List<?> ka22List = query1.list();
/* 103 */     mcDTO.setKa21List(ka21List);
/* 104 */     mcDTO.setKa22List(ka22List);
/* 105 */     return mcDTO;
/*     */   }
/*     */   
/*     */   public Object saveMedicine(String ake001) throws AppException {
/* 109 */     HBSession sess = HBUtil.getHBSession();
/* 110 */     List<Kz04> kz04List = sess.createQuery("from Kz04 where aae016='0' and ake001='" + ake001 + "' ").list();
/* 111 */     if (kz04List.size() == 0) {
/* 112 */       throw new AppException("鑽搧鐩綍涓嶅瓨鍦?kz04 ");
/*     */     }
/* 114 */     Kz04 kz04 = kz04List.get(0);
/*     */     
/* 116 */     List<Ka02> ka02List = sess.createQuery("from Ka02 where aae016='1' and  ake001='" + ake001 + "' ").list();
/* 117 */     if (ka02List.size() > 0) {
/* 118 */       Ka02 ka02 = ka02List.get(0);
/* 119 */       ka02.setAae031(Long.valueOf(Long.parseLong(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMM"))));
/* 120 */       sess.delete(ka02);
/* 121 */       sess.flush();
/*     */     } 
/* 123 */     Ka02 ka02dto = new Ka02();
/*     */ 
/*     */     
/* 126 */     kz04.setAae016("1");
/* 127 */     kz04.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 128 */     kz04.setAae015(HBUtil.getSysdate());
/* 129 */     CopyIgnoreProperty.copy(kz04, ka02dto);
/* 130 */     sess.save(ka02dto);
/* 131 */     sess.update(kz04);
/* 132 */     if (kz04.getAae031() == null || kz04.getAae031().equals("")) {
/*     */       
/* 134 */       List<Kz06> kz06List = sess.createQuery("from Kz06 where aae016='0' and ake001='" + ake001 + "'").list();
/* 135 */       if (kz06List.size() > 0) {
/* 136 */         for (int m = 0; m < kz06List.size(); m++) {
/* 137 */           Kz06 kz06 = kz06List.get(m);
/* 138 */           Calendar cal = Calendar.getInstance();
/*     */           
/* 140 */           DateUtil.compactStringToDate(kz06.getAae030().toString());
/* 141 */           cal.setTime(DateUtil.stringToDate(kz06.getAae030().toString(), "yyyyMMdd"));
/* 142 */           cal.add(5, -1);
/* 143 */           cal.getTime();
/*     */           
/* 145 */           Long aae030toaae031 = new Long(DateUtil.dateToString(cal.getTime(), "yyyyMMdd"));
/* 146 */           List<Ka21> kz21List = sess.createQuery("from Ka21 where ake001='" + 
/* 147 */               ake001 + "'" + " and  eka018='" + kz06.getEka018() + "' and aae031 is null ").list();
/* 148 */           if (kz21List.size() > 0) {
/* 149 */             Ka21 ka21 = kz21List.get(0);
/* 150 */             ka21.setAae031(aae030toaae031);
/* 151 */             sess.update(ka21);
/*     */           } 
/* 153 */           kz06.setAae030(kz06.getAae030());
/* 154 */           kz06.setAae016("1");
/* 155 */           kz06.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 156 */           kz06.setAae015(HBUtil.getSysdate());
/* 157 */           Ka21 ka21_n = new Ka21();
/* 158 */           CopyIgnoreProperty.copy(kz06, ka21_n);
/* 159 */           sess.save(ka21_n);
/* 160 */           sess.update(kz06);
/*     */         } 
/*     */       }
/*     */       
/* 164 */       List<Ka22> ka22List = sess.createQuery("from Ka22 where aae016='1' and  ake001='" + ake001 + "' ").list();
/* 165 */       if (ka22List.size() > 0) {
/* 166 */         for (int m = 0; m < ka22List.size(); m++) {
/* 167 */           Ka22 ka22 = ka22List.get(m);
/* 168 */           sess.delete(ka22);
/* 169 */           sess.flush();
/*     */         } 
/*     */       }
/* 172 */       List<Kz07> kz07List = sess.createQuery("from Kz07 where  aae016='0' and ake001='" + ake001 + "'").list();
/* 173 */       if (kz07List.size() > 0) {
/* 174 */         for (int m = 0; m < kz07List.size(); m++) {
/* 175 */           Kz07 kz07 = kz07List.get(m);
/* 176 */           kz07.setAae016("1");
/* 177 */           kz07.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 178 */           kz07.setAae015(HBUtil.getSysdate());
/* 179 */           Ka22 ka22_n = new Ka22();
/* 180 */           CopyIgnoreProperty.copy(kz07, ka22_n);
/* 181 */           sess.save(ka22_n);
/* 182 */           sess.update(kz07);
/*     */         } 
/*     */       }
/*     */ 
/*     */       
/* 187 */       List<Ka28> ka28List = sess.createQuery("from Ka28 where aae016='1' and  ake001='" + ake001 + "' ").list();
/* 188 */       if (ka28List.size() > 0) {
/* 189 */         for (int m = 0; m < ka28List.size(); m++) {
/* 190 */           Ka28 ka28 = ka28List.get(m);
/* 191 */           sess.delete(ka28);
/* 192 */           sess.flush();
/*     */         } 
/*     */       }
/* 195 */       List<Kz12> kz12List = sess.createQuery("from Kz12 where  aae016='0' and ake001='" + ake001 + "'").list();
/* 196 */       if (kz12List.size() > 0) {
/* 197 */         for (int m = 0; m < kz12List.size(); m++) {
/* 198 */           Kz12 kz12 = kz12List.get(m);
/* 199 */           kz12.setAae016("1");
/* 200 */           kz12.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 201 */           kz12.setAae015(HBUtil.getSysdate());
/* 202 */           Ka28 ka28_n = new Ka28();
/* 203 */           CopyIgnoreProperty.copy(kz12, ka28_n);
/* 204 */           sess.save(ka28_n);
/* 205 */           sess.update(kz12);
/*     */         } 
/*     */       }
/*     */     } else {
/*     */       
/* 210 */       updateKe12(kz04.getAke001(), kz04.getAae031());
/* 211 */       List<Kz06> kz06List = sess.createQuery("from Kz06 where aae016='0' and ake001='" + ake001 + "'").list();
/* 212 */       if (kz06List.size() > 0) {
/* 213 */         for (int m = 0; m < kz06List.size(); m++) {
/* 214 */           Kz06 kz06 = kz06List.get(m);
/*     */ 
/*     */           
/* 217 */           List<Ka21> kz21List = sess.createQuery("from Ka21 where ake001='" + 
/* 218 */               ake001 + "'" + " and  eka018='" + kz06.getEka018() + "' and aae031 is null ").list();
/* 219 */           if (kz21List.size() > 0) {
/* 220 */             Ka21 ka21 = kz21List.get(0);
/* 221 */             ka21.setAae031(kz04.getAae031());
/* 222 */             sess.update(ka21);
/*     */           } 
/* 224 */           kz06.setAae031(kz04.getAae031());
/* 225 */           kz06.setAae016("1");
/* 226 */           kz06.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 227 */           kz06.setAae015(HBUtil.getSysdate());
/* 228 */           sess.update(kz06);
/*     */         } 
/*     */       }
/*     */       
/* 232 */       List<Ka22> ka22List = sess.createQuery("from Ka22 where aae016='1' and  ake001='" + ake001 + "' ").list();
/* 233 */       if (ka22List.size() > 0) {
/* 234 */         for (int m = 0; m < ka22List.size(); m++) {
/* 235 */           Ka22 ka22 = ka22List.get(m);
/* 236 */           sess.delete(ka22);
/* 237 */           sess.flush();
/*     */         } 
/*     */       }
/* 240 */       List<Kz07> kz07List = sess.createQuery("from Kz07 where aae016='0' and ake001='" + ake001 + "'").list();
/* 241 */       if (kz07List.size() > 0) {
/* 242 */         for (int m = 0; m < kz07List.size(); m++) {
/* 243 */           Kz07 kz07 = kz07List.get(m);
/* 244 */           kz07.setAae016("1");
/* 245 */           kz07.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 246 */           kz07.setAae015(HBUtil.getSysdate());
/* 247 */           Ka22 ka22_n = new Ka22();
/* 248 */           CopyIgnoreProperty.copy(kz07, ka22_n);
/*     */           
/* 250 */           sess.save(ka22_n);
/* 251 */           sess.update(kz07);
/*     */         } 
/*     */       }
/*     */     } 
/* 255 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object saveTreatment(String ake001) throws AppException {
/* 261 */     HBSession sess = HBUtil.getHBSession();
/* 262 */     List<Kz05> kz05List = sess.createQuery("from Kz05 where aae016='0' and ake001='" + ake001 + "' ").list();
/* 263 */     if (kz05List.size() == 0) {
/* 264 */       throw new AppException("鑽搧鐩綍涓嶅瓨鍦?kz05 ");
/*     */     }
/* 266 */     Kz05 kz05 = kz05List.get(0);
/*     */     
/* 268 */     List<Ka03> ka03List = sess.createQuery("from Ka03 where aae016='1' and  ake001='" + ake001 + "' ").list();
/* 269 */     if (ka03List.size() > 0) {
/* 270 */       Ka03 ka03 = ka03List.get(0);
/* 271 */       ka03.setAae031(Long.valueOf(Long.parseLong(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMM"))));
/* 272 */       sess.delete(ka03);
/* 273 */       sess.flush();
/*     */     } 
/* 275 */     Ka03 ka03dto = new Ka03();
/*     */ 
/*     */     
/* 278 */     kz05.setAae016("1");
/* 279 */     kz05.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 280 */     kz05.setAae015(HBUtil.getSysdate());
/* 281 */     CopyIgnoreProperty.copy(kz05, ka03dto);
/* 282 */     sess.save(ka03dto);
/* 283 */     sess.update(kz05);
/* 284 */     if (kz05.getAae031() == null) {
/*     */       
/* 286 */       List<Kz06> kz06List = sess.createQuery("from Kz06 where aae016='0' and ake001='" + ake001 + "'").list();
/* 287 */       if (kz06List.size() > 0) {
/* 288 */         for (int m = 0; m < kz06List.size(); m++) {
/* 289 */           Kz06 kz06 = kz06List.get(m);
/* 290 */           Calendar cal = Calendar.getInstance();
/*     */           
/* 292 */           DateUtil.compactStringToDate(kz06.getAae030().toString());
/* 293 */           cal.setTime(DateUtil.stringToDate(kz06.getAae030().toString(), "yyyyMMdd"));
/* 294 */           cal.add(5, -1);
/* 295 */           cal.getTime();
/*     */           
/* 297 */           Long aae030toaae031 = new Long(DateUtil.dateToString(cal.getTime(), "yyyyMMdd"));
/* 298 */           List<Ka21> kz21List = sess.createQuery("from Ka21 where ake001='" + 
/* 299 */               ake001 + "'" + " and  eka018='" + kz06.getEka018() + "' and aae031 is null ").list();
/* 300 */           if (kz21List.size() > 0) {
/* 301 */             Ka21 ka21 = kz21List.get(0);
/* 302 */             ka21.setAae031(aae030toaae031);
/* 303 */             sess.update(ka21);
/*     */           } 
/* 305 */           kz06.setAae030(kz06.getAae030());
/* 306 */           kz06.setAae016("1");
/* 307 */           kz06.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 308 */           kz06.setAae015(HBUtil.getSysdate());
/* 309 */           Ka21 ka21_n = new Ka21();
/* 310 */           CopyIgnoreProperty.copy(kz06, ka21_n);
/* 311 */           sess.save(ka21_n);
/* 312 */           sess.update(kz06);
/*     */         } 
/*     */       }
/*     */       
/* 316 */       List<Ka22> ka22List = sess.createQuery("from Ka22 where aae016='1' and  ake001='" + ake001 + "' ").list();
/* 317 */       if (ka22List.size() > 0) {
/* 318 */         for (int m = 0; m < ka22List.size(); m++) {
/* 319 */           Ka22 ka22 = ka22List.get(m);
/* 320 */           sess.delete(ka22);
/* 321 */           sess.flush();
/*     */         } 
/*     */       }
/* 324 */       List<Kz07> kz07List = sess.createQuery("from Kz07 where aae016='0' and ake001='" + ake001 + "'").list();
/* 325 */       if (kz07List.size() > 0) {
/* 326 */         for (int m = 0; m < kz07List.size(); m++) {
/* 327 */           Kz07 kz07 = kz07List.get(m);
/* 328 */           kz07.setAae016("1");
/* 329 */           kz07.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 330 */           kz07.setAae015(HBUtil.getSysdate());
/* 331 */           Ka22 ka22_n = new Ka22();
/* 332 */           CopyIgnoreProperty.copy(kz07, ka22_n);
/* 333 */           sess.save(ka22_n);
/* 334 */           sess.update(kz07);
/*     */         } 
/*     */       }
/*     */     } else {
/*     */       
/* 339 */       updateKe12(kz05.getAke001(), kz05.getAae031());
/* 340 */       List<Kz06> kz06List = sess.createQuery("from Kz06 where aae016='0' and ake001='" + ake001 + "'").list();
/* 341 */       if (kz06List.size() > 0) {
/* 342 */         for (int m = 0; m < kz06List.size(); m++) {
/* 343 */           Kz06 kz06 = kz06List.get(m);
/*     */ 
/*     */           
/* 346 */           List<Ka21> kz21List = sess.createQuery("from Ka21 where ake001='" + 
/* 347 */               ake001 + "'" + " and  eka018='" + kz06.getEka018() + "' and aae031 is null ").list();
/* 348 */           if (kz21List.size() > 0) {
/* 349 */             Ka21 ka21 = kz21List.get(0);
/* 350 */             ka21.setAae031(kz05.getAae031());
/* 351 */             sess.update(ka21);
/*     */           } 
/* 353 */           kz06.setAae031(kz05.getAae031());
/* 354 */           kz06.setAae016("1");
/* 355 */           kz06.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 356 */           kz06.setAae015(HBUtil.getSysdate());
/* 357 */           sess.update(kz06);
/*     */         } 
/*     */       }
/*     */       
/* 361 */       List<Ka22> ka22List = sess.createQuery("from Ka22 where aae016='1' and  ake001='" + ake001 + "' ").list();
/* 362 */       if (ka22List.size() > 0) {
/* 363 */         for (int m = 0; m < ka22List.size(); m++) {
/* 364 */           Ka22 ka22 = ka22List.get(m);
/* 365 */           sess.delete(ka22);
/* 366 */           sess.flush();
/*     */         } 
/*     */       }
/* 369 */       List<Kz07> kz07List = sess.createQuery("from Kz07 where aae016='0' and ake001='" + ake001 + "'").list();
/* 370 */       if (kz07List.size() > 0) {
/* 371 */         for (int m = 0; m < kz07List.size(); m++) {
/* 372 */           Kz07 kz07 = kz07List.get(m);
/* 373 */           kz07.setAae016("1");
/* 374 */           kz07.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 375 */           kz07.setAae015(HBUtil.getSysdate());
/* 376 */           Ka22 ka22_n = new Ka22();
/* 377 */           CopyIgnoreProperty.copy(kz07, ka22_n);
/*     */           
/* 379 */           sess.save(ka22_n);
/* 380 */           sess.update(kz07);
/*     */         } 
/*     */       }
/*     */     } 
/* 384 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object saveNo(String ake001, String ake003) throws AppException {
/* 390 */     HBSession sess = HBUtil.getHBSession();
/* 391 */     if ("1".equals(ake003)) {
/*     */ 
/*     */ 
/*     */       
/* 395 */       List<Kz04> kz04List = sess.createQuery("from Kz04 where aae016='0' and ake001='" + ake001 + "' ").list();
/* 396 */       if (kz04List.size() == 0) {
/* 397 */         throw new AppException("鑽搧鐩綍涓嶅瓨鍦?kz04 ");
/*     */       }
/* 399 */       Kz04 kz04 = kz04List.get(0);
/* 400 */       kz04.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 401 */       kz04.setAae015(HBUtil.getSysdate());
/* 402 */       kz04.setAae016("2");
/* 403 */       sess.update(kz04);
/*     */     } else {
/* 405 */       List<Kz05> kz05List = sess.createQuery("from Kz05 where aae016='0' and ake001='" + ake001 + "' ").list();
/* 406 */       if (kz05List.size() == 0) {
/* 407 */         throw new AppException("鑽搧鐩綍涓嶅瓨鍦?kz05 ");
/*     */       }
/* 409 */       Kz05 kz05 = kz05List.get(0);
/* 410 */       kz05.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 411 */       kz05.setAae015(HBUtil.getSysdate());
/* 412 */       kz05.setAae016("2");
/* 413 */       sess.update(kz05);
/*     */     } 
/* 415 */     List<Kz06> kz06List = sess.createQuery("from Kz06 where aae016='0' and ake001='" + ake001 + "'").list();
/* 416 */     if (kz06List.size() > 0) {
/* 417 */       for (int m = 0; m < kz06List.size(); m++) {
/* 418 */         Kz06 kz06 = kz06List.get(m);
/* 419 */         kz06.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 420 */         kz06.setAae015(HBUtil.getSysdate());
/* 421 */         kz06.setAae016("2");
/* 422 */         sess.update(kz06);
/*     */       } 
/*     */     }
/* 425 */     List<Kz07> kz07List = sess.createQuery("from Kz07 where  aae016='0' and ake001='" + ake001 + "'").list();
/* 426 */     if (kz07List.size() > 0) {
/* 427 */       for (int m = 0; m < kz07List.size(); m++) {
/* 428 */         Kz07 kz07 = kz07List.get(m);
/* 429 */         kz07.setAae016("2");
/* 430 */         kz07.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 431 */         kz07.setAae015(HBUtil.getSysdate());
/*     */         
/* 433 */         sess.update(kz07);
/*     */       } 
/*     */     }
/* 436 */     List<Kz12> kz12List = sess.createQuery("from Kz12 where  aae016='0' and ake001='" + ake001 + "'").list();
/* 437 */     if (kz12List.size() > 0) {
/* 438 */       for (int m = 0; m < kz12List.size(); m++) {
/* 439 */         Kz12 kz12 = kz12List.get(m);
/* 440 */         kz12.setAae016("2");
/* 441 */         kz12.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 442 */         kz12.setAae015(HBUtil.getSysdate());
/*     */         
/* 444 */         sess.update(kz12);
/*     */       } 
/*     */     }
/* 447 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateKe12(String ake001, Long aae031) throws AppException {
/* 457 */     HBSession sess = HBUtil.getHBSession();
/* 458 */     List<Ke12> ke12list = sess.createQuery("from Ke12 where ake001='" + ake001 + "'").list();
/* 459 */     if (ke12list.size() > 0)
/* 460 */       for (int i = 0; i < ke12list.size(); i++) {
/* 461 */         Ke12 ke12 = ke12list.get(i);
/* 462 */         ke12.setAae031(aae031);
/* 463 */         sess.update(ke12);
/*     */       }  
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalcatalogmgmt\bs\ListVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
