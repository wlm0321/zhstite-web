/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ac01DTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac34;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.insuredmgmt.specialpropertyalter.SpecialPropertyAlterDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBean;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyEventBeanInterfaceTwo;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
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
/*     */ public class SpecialPropertyAlterBS
/*     */   extends BSSupport
/*     */ {
/*     */   private SpecialPropertyAlterDTO SpecialPropertyAlterDTO;
/*     */   private List<Ac31> ac31Lst;
/*     */   private Ac30 ac30;
/*     */   
/*     */   public void audit() throws AppException {
/*  54 */     HBSession sess = HBUtil.getHBSession();
/*  55 */     Long aac001 = this.ac30.getAac001();
/*  56 */     Long aaz308 = this.ac30.getAaz308();
/*  57 */     Ac01DTO ac01dto = new Ac01DTO();
/*  58 */     Ac01 ac01 = (Ac01)sess.get(Ac01.class, aac001);
/*  59 */     if (ac01 == null)
/*  60 */       throw new AppException("鏈壘鍒拌浜哄憳锛?); 
/*  61 */     CopyEventBeanExtends.copy(ac01, ac01dto);
/*  62 */     ac01dto = (Ac01DTO)CopyEventBeanExtends.longitudinalsToSidelongTo(this.ac31Lst, ac01dto, "aae122", "aae124");
/*  63 */     CopyEventBeanExtends.copy(ac01dto, ac01);
/*  64 */     sess.update(ac01);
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
/*  93 */     ArchivesPublicBS apbs = new ArchivesPublicBS();
/*  94 */     List<KeyAndValueDTO<String, String>> list = apbs.personnelSpecialProperty(aaz308);
/*  95 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/*  96 */     query_ac10.setLong("aac001", aac001.longValue());
/*  97 */     List<Ac10> list_ac10 = query_ac10.list();
/*  98 */     if (list != null && list.size() > 0) {
/*  99 */       for (int i = 0; i < list.size(); i++) {
/* 100 */         if (list_ac10 != null && list_ac10.size() > 0) {
/* 101 */           String aac155 = (String)((KeyAndValueDTO)list.get(i)).getKey();
/* 102 */           String aac156 = (String)((KeyAndValueDTO)list.get(i)).getValue();
/* 103 */           Ac10 ac10_old = new Ac10();
/* 104 */           int flag = 1;
/* 105 */           for (int j = 0; j < list_ac10.size(); j++) {
/* 106 */             if (aac155.equalsIgnoreCase(((Ac10)list_ac10.get(j)).getAac155())) {
/*     */ 
/*     */               
/* 109 */               ac10_old = list_ac10.get(j);
/* 110 */               flag = 2;
/*     */               break;
/*     */             } 
/*     */           } 
/* 114 */           if (flag == 2) {
/* 115 */             if (aac155.equalsIgnoreCase("EAC151") && (aac156.equalsIgnoreCase("") || aac156 == null)) {
/* 116 */               sess.delete(ac10_old);
/*     */             } else {
/* 118 */               ac10_old.setAac156(aac156);
/* 119 */               sess.update(ac10_old);
/*     */             }
/*     */           
/* 122 */           } else if (flag == 1 && 
/* 123 */             !aac156.equalsIgnoreCase("") && aac156 != null) {
/* 124 */             Ac10 ac10 = new Ac10();
/* 125 */             ac10.setAac155(aac155);
/* 126 */             ac10.setAac156(aac156);
/* 127 */             ac10.setAac001(aac001);
/* 128 */             ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 129 */             sess.save(ac10);
/*     */           }
/*     */         
/*     */         } else {
/*     */           
/* 134 */           Ac10 ac10 = new Ac10();
/* 135 */           ac10.setAac001(aac001);
/* 136 */           ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 137 */           ac10.setAac155((String)((KeyAndValueDTO)list.get(i)).getKey());
/* 138 */           ac10.setAac156((String)((KeyAndValueDTO)list.get(i)).getValue());
/* 139 */           sess.save(ac10);
/*     */         } 
/*     */       } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit11() throws AppException {
/* 159 */     HBSession sess = HBUtil.getHBSession();
/* 160 */     Long aac001 = this.ac30.getAac001();
/* 161 */     Long aaz308 = this.ac30.getAaz308();
/* 162 */     Ac01DTO ac01dto = new Ac01DTO();
/* 163 */     Ac01 ac01 = (Ac01)sess.get(Ac01.class, aac001);
/* 164 */     if (ac01 == null)
/* 165 */       throw new AppException("鏈壘鍒拌浜哄憳锛?); 
/* 166 */     CopyEventBeanExtends.copy(ac01, ac01dto);
/* 167 */     ac01dto = (Ac01DTO)CopyEventBeanExtends.longitudinalsToSidelongTo(this.ac31Lst, ac01dto, "aae122", "aae124");
/* 168 */     CopyEventBeanExtends.copy(ac01dto, ac01);
/* 169 */     sess.update(ac01);
/*     */ 
/*     */     
/* 172 */     ArchivesPublicBS apbs = new ArchivesPublicBS();
/* 173 */     List<KeyAndValueDTO<String, String>> list = apbs.personnelSpecialProperty(aaz308);
/* 174 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/* 175 */     query_ac10.setLong("aac001", aac001.longValue());
/* 176 */     List<Ac10> list_ac10 = query_ac10.list();
/* 177 */     if (list != null && list.size() > 0) {
/* 178 */       for (int i = 0; i < list.size(); i++) {
/* 179 */         if (list_ac10 != null && list_ac10.size() > 0) {
/* 180 */           String aac155 = (String)((KeyAndValueDTO)list.get(i)).getKey();
/* 181 */           String aac156 = (String)((KeyAndValueDTO)list.get(i)).getValue();
/* 182 */           Ac10 ac10_old = new Ac10();
/* 183 */           int flag = 1;
/* 184 */           for (int j = 0; j < list_ac10.size(); j++) {
/* 185 */             if (aac155.equalsIgnoreCase(((Ac10)list_ac10.get(j)).getAac155())) {
/*     */               
/* 187 */               ac10_old = list_ac10.get(j);
/* 188 */               flag = 2;
/*     */               break;
/*     */             } 
/*     */           } 
/* 192 */           if (flag == 2) {
/* 193 */             ac10_old.setAac156(aac156);
/* 194 */             sess.update(ac10_old);
/* 195 */           } else if (flag == 1) {
/* 196 */             Ac10 ac10 = new Ac10();
/* 197 */             ac10.setAac155(aac155);
/* 198 */             ac10.setAac156(aac156);
/* 199 */             ac10.setAac001(aac001);
/* 200 */             ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 201 */             sess.save(ac10);
/*     */           } 
/*     */         } else {
/*     */           
/* 205 */           Ac10 ac10 = new Ac10();
/* 206 */           ac10.setAac001(aac001);
/* 207 */           ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 208 */           ac10.setAac155((String)((KeyAndValueDTO)list.get(i)).getKey());
/* 209 */           ac10.setAac156((String)((KeyAndValueDTO)list.get(i)).getValue());
/* 210 */           sess.save(ac10);
/*     */         } 
/*     */       } 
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
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 227 */     Query query_ac31 = HBUtil.getHBSession().createQuery(
/* 228 */         "from Ac31 a where a.aaz308=:aaz308");
/* 229 */     query_ac31.setLong("aaz308", aaz308.longValue());
/* 230 */     this.ac31Lst = query_ac31.list();
/* 231 */     Query query_ac30 = HBUtil.getHBSession().createQuery(
/* 232 */         "from Ac30 a where a.aaz308=:aaz308");
/* 233 */     query_ac30.setLong("aaz308", aaz308.longValue());
/* 234 */     this.ac30 = (Ac30)query_ac30.uniqueResult();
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
/*     */   public void audit1(String akc021) throws AppException {
/* 250 */     HBSession sess = HBUtil.getHBSession();
/* 251 */     Long aac001 = this.ac30.getAac001();
/* 252 */     Long aaz308 = this.ac30.getAaz308();
/* 253 */     Ac01DTO ac01dto = new Ac01DTO();
/* 254 */     Ac01 ac01 = (Ac01)sess.get(Ac01.class, aac001);
/* 255 */     if (ac01 == null)
/* 256 */       throw new AppException("鏈壘鍒拌浜哄憳锛?); 
/* 257 */     CopyEventBeanExtends.copy(ac01, ac01dto);
/* 258 */     ac01dto = (Ac01DTO)CopyEventBeanExtends.longitudinalsToSidelongTo(this.ac31Lst, ac01dto, "aae122", "aae124");
/* 259 */     CopyEventBeanExtends.copy(ac01dto, ac01);
/* 260 */     sess.update(ac01);
/*     */ 
/*     */     
/* 263 */     ArchivesPublicBS apbs = new ArchivesPublicBS();
/* 264 */     List<KeyAndValueDTO<String, String>> list = apbs.personnelSpecialProperty(aaz308);
/* 265 */     if (akc021 != null && !akc021.equals("")) {
/* 266 */       boolean flag2 = false;
/* 267 */       if (list != null && !list.isEmpty()) {
/* 268 */         for (int k = 0; k < list.size(); k++) {
/* 269 */           if (((String)((KeyAndValueDTO)list.get(k)).getKey()).equals("AKC021")) {
/* 270 */             ((KeyAndValueDTO)list.get(k)).setValue(akc021);
/* 271 */             flag2 = true;
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       } else {
/* 276 */         list = new ArrayList<KeyAndValueDTO<String, String>>();
/*     */       } 
/*     */       
/* 279 */       if (!flag2) {
/* 280 */         KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/* 281 */         dto.setKey("AKC021");
/* 282 */         dto.setValue(akc021);
/* 283 */         list.add(dto);
/*     */       } 
/*     */     } 
/*     */     
/* 287 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/* 288 */     query_ac10.setLong("aac001", aac001.longValue());
/* 289 */     List<Ac10> list_ac10 = query_ac10.list();
/* 290 */     if (list != null && list.size() > 0) {
/* 291 */       for (int i = 0; i < list.size(); i++) {
/* 292 */         if (list_ac10 != null && list_ac10.size() > 0) {
/* 293 */           String aac155 = (String)((KeyAndValueDTO)list.get(i)).getKey();
/* 294 */           String aac156 = (String)((KeyAndValueDTO)list.get(i)).getValue();
/* 295 */           Ac10 ac10_old = new Ac10();
/* 296 */           int flag = 1;
/* 297 */           for (int j = 0; j < list_ac10.size(); j++) {
/* 298 */             if (aac155.equalsIgnoreCase(((Ac10)list_ac10.get(j)).getAac155())) {
/*     */               
/* 300 */               ac10_old = list_ac10.get(j);
/* 301 */               flag = 2;
/*     */               break;
/*     */             } 
/*     */           } 
/* 305 */           if (flag == 2) {
/* 306 */             ac10_old.setAac156(aac156);
/* 307 */             sess.update(ac10_old);
/* 308 */           } else if (flag == 1) {
/* 309 */             Ac10 ac10 = new Ac10();
/* 310 */             ac10.setAac155(aac155);
/* 311 */             ac10.setAac156(aac156);
/* 312 */             ac10.setAac001(aac001);
/* 313 */             ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 314 */             sess.save(ac10);
/*     */           } 
/*     */         } else {
/*     */           
/* 318 */           Ac10 ac10 = new Ac10();
/* 319 */           ac10.setAac001(aac001);
/* 320 */           ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 321 */           ac10.setAac155((String)((KeyAndValueDTO)list.get(i)).getKey());
/* 322 */           ac10.setAac156((String)((KeyAndValueDTO)list.get(i)).getValue());
/* 323 */           sess.save(ac10);
/*     */         } 
/*     */       } 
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
/*     */   
/*     */   public void audit3(Long aac001, String akc021) throws AppException {
/* 339 */     HBSession sess = HBUtil.getHBSession();
/* 340 */     if (akc021 == null || akc021.equalsIgnoreCase("0")) {
/* 341 */       akc021 = " ";
/*     */     }
/* 343 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/* 344 */     query_ac10.setLong("aac001", aac001.longValue());
/* 345 */     List<Ac10> list_ac10 = query_ac10.list();
/* 346 */     if (list_ac10 == null || list_ac10.isEmpty()) {
/*     */       
/* 348 */       Ac10 ac10 = new Ac10();
/* 349 */       ac10.setAac001(aac001);
/* 350 */       ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 351 */       ac10.setAac155("AKC021");
/* 352 */       ac10.setAac156(akc021);
/* 353 */       sess.save(ac10);
/*     */     } else {
/* 355 */       int flag = 1;
/* 356 */       Ac10 ac10_old = new Ac10();
/* 357 */       for (int i = 0; i < list_ac10.size(); i++) {
/* 358 */         if (((Ac10)list_ac10.get(i)).getAac155().equals("AKC021") && !((Ac10)list_ac10.get(i)).getAac156().equals(akc021)) {
/*     */           
/* 360 */           ac10_old = list_ac10.get(i);
/* 361 */           flag = 2; break;
/*     */         } 
/* 363 */         if (((Ac10)list_ac10.get(i)).getAac155().equals("AKC021") && ((Ac10)list_ac10.get(i)).getAac156().equals(akc021)) {
/*     */           
/* 365 */           flag = 3;
/*     */           break;
/*     */         } 
/*     */       } 
/* 369 */       if (flag == 2) {
/* 370 */         ac10_old.setAac156(akc021);
/* 371 */         sess.update(ac10_old);
/* 372 */       } else if (flag == 1) {
/*     */         
/* 374 */         Ac10 ac10 = new Ac10();
/* 375 */         ac10.setAac001(aac001);
/* 376 */         ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 377 */         ac10.setAac155("AKC021");
/* 378 */         ac10.setAac156(akc021);
/* 379 */         sess.save(ac10);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit3(Long aac001, Long eaa082, Long eaa083) throws AppException {
/* 387 */     HBSession sess = HBUtil.getHBSession();
/* 388 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/* 389 */     query_ac10.setLong("aac001", aac001.longValue());
/* 390 */     List<Ac10> list_ac10 = query_ac10.list();
/* 391 */     if (list_ac10 == null || list_ac10.isEmpty()) {
/*     */       
/* 393 */       Ac10 ac10 = new Ac10();
/* 394 */       ac10.setAac001(aac001);
/* 395 */       ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 396 */       ac10.setAac155("EAA082");
/* 397 */       ac10.setAac156(eaa082.toString());
/* 398 */       sess.save(ac10);
/*     */       
/* 400 */       Ac10 ac10_1 = new Ac10();
/* 401 */       ac10_1.setAac001(aac001);
/* 402 */       ac10_1.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 403 */       ac10_1.setAac155("EAA083");
/* 404 */       ac10_1.setAac156(eaa083.toString());
/* 405 */       sess.save(ac10);
/*     */     } else {
/* 407 */       int flag = 1;
/* 408 */       int flag2 = 1;
/* 409 */       Ac10 ac10_old = new Ac10(); int i;
/* 410 */       for (i = 0; i < list_ac10.size(); i++) {
/* 411 */         if (((Ac10)list_ac10.get(i)).getAac155().equals("EAA082") && !((Ac10)list_ac10.get(i)).getAac156().equals(eaa082.toString())) {
/*     */           
/* 413 */           ac10_old = list_ac10.get(i);
/* 414 */           flag = 2; break;
/*     */         } 
/* 416 */         if (((Ac10)list_ac10.get(i)).getAac155().equals("EAA082") && ((Ac10)list_ac10.get(i)).getAac156().equals(eaa082.toString())) {
/*     */           
/* 418 */           flag = 3;
/*     */           break;
/*     */         } 
/*     */       } 
/* 422 */       if (flag == 2) {
/* 423 */         ac10_old.setAac156(eaa082.toString());
/* 424 */         sess.update(ac10_old);
/* 425 */       } else if (flag == 1) {
/*     */         
/* 427 */         Ac10 ac10 = new Ac10();
/* 428 */         ac10.setAac001(aac001);
/* 429 */         ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 430 */         ac10.setAac155("EAA082");
/* 431 */         ac10.setAac156(eaa082.toString());
/* 432 */         sess.save(ac10);
/*     */       } 
/*     */       
/* 435 */       for (i = 0; i < list_ac10.size(); i++) {
/* 436 */         if (((Ac10)list_ac10.get(i)).getAac155().equals("EAA083") && !((Ac10)list_ac10.get(i)).getAac156().equals(eaa083.toString())) {
/*     */           
/* 438 */           ac10_old = list_ac10.get(i);
/* 439 */           flag2 = 2; break;
/*     */         } 
/* 441 */         if (((Ac10)list_ac10.get(i)).getAac155().equals("EAA083") && ((Ac10)list_ac10.get(i)).getAac156().equals(eaa083.toString())) {
/*     */           
/* 443 */           flag2 = 3;
/*     */           break;
/*     */         } 
/*     */       } 
/* 447 */       if (flag2 == 2) {
/* 448 */         ac10_old.setAac156(eaa083.toString());
/* 449 */         sess.update(ac10_old);
/* 450 */       } else if (flag2 == 1) {
/*     */         
/* 452 */         Ac10 ac10 = new Ac10();
/* 453 */         ac10.setAac001(aac001);
/* 454 */         ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 455 */         ac10.setAac155("EAA083");
/* 456 */         ac10.setAac156(eaa083.toString());
/* 457 */         sess.save(ac10);
/*     */       } 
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
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit2() throws AppException {
/* 474 */     HBSession sess = HBUtil.getHBSession();
/* 475 */     Long aac001 = this.ac30.getAac001();
/* 476 */     Long aaz308 = this.ac30.getAaz308();
/* 477 */     Ac01DTO ac01dto = new Ac01DTO();
/* 478 */     Ac01 ac01 = (Ac01)sess.get(Ac01.class, aac001);
/* 479 */     if (ac01 == null)
/* 480 */       throw new AppException("鏈壘鍒拌浜哄憳锛?); 
/* 481 */     CopyEventBeanExtends.copy(ac01, ac01dto);
/* 482 */     ac01dto = (Ac01DTO)CopyEventBeanExtends.longitudinalsToSidelongTo(this.ac31Lst, ac01dto, "aae122", "aae124");
/* 483 */     CopyEventBeanExtends.copy(ac01dto, ac01);
/* 484 */     sess.update(ac01);
/*     */ 
/*     */     
/* 487 */     ArchivesPublicBS apbs = new ArchivesPublicBS();
/* 488 */     List<KeyAndValueDTO<String, String>> list = apbs.personnelSpecialProperty(aaz308);
/* 489 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/* 490 */     query_ac10.setLong("aac001", aac001.longValue());
/* 491 */     List<Ac10> list_ac10 = query_ac10.list();
/* 492 */     if (list != null && list.size() > 0) {
/* 493 */       for (int i = 0; i < list.size(); i++) {
/* 494 */         if (list_ac10 != null && list_ac10.size() > 0) {
/* 495 */           String aac155 = (String)((KeyAndValueDTO)list.get(i)).getKey();
/* 496 */           String aac156 = (String)((KeyAndValueDTO)list.get(i)).getValue();
/* 497 */           Ac10 ac10_old = new Ac10();
/* 498 */           int flag = 1;
/* 499 */           for (int j = 0; j < list_ac10.size(); j++) {
/* 500 */             if (aac155.equalsIgnoreCase(((Ac10)list_ac10.get(j)).getAac155())) {
/*     */               
/* 502 */               ac10_old = list_ac10.get(j);
/* 503 */               flag = 2;
/*     */               break;
/*     */             } 
/*     */           } 
/* 507 */           if (flag == 2) {
/* 508 */             ac10_old.setAac156(aac156);
/* 509 */             sess.update(ac10_old);
/* 510 */           } else if (flag == 1) {
/* 511 */             Ac10 ac10 = new Ac10();
/* 512 */             ac10.setAac155(aac155);
/* 513 */             ac10.setAac156(aac156);
/* 514 */             ac10.setAac001(aac001);
/* 515 */             ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 516 */             sess.save(ac10);
/*     */           } 
/*     */         } else {
/*     */           
/* 520 */           Ac10 ac10 = new Ac10();
/* 521 */           ac10.setAac001(aac001);
/* 522 */           ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 523 */           ac10.setAac155((String)((KeyAndValueDTO)list.get(i)).getKey());
/* 524 */           ac10.setAac156((String)((KeyAndValueDTO)list.get(i)).getValue());
/* 525 */           sess.save(ac10);
/*     */         } 
/*     */       } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(SpecialPropertyAlterDTO savedto) throws AppException {
/* 546 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 548 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 549 */     eventDto.setAaz002(savedto.getAaz002());
/* 550 */     eventDto.setAaz309("AC30");
/* 551 */     Long aaz308 = null;
/*     */     try {
/* 553 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 554 */     } catch (Exception e) {
/* 555 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 557 */     Long aaz308_final = aaz308;
/*     */ 
/*     */     
/* 560 */     SpecialPropertyAlterDTO dto = getPersonnelShuXing(
/* 561 */         Long.valueOf(this.SpecialPropertyAlterDTO.getAac001()));
/*     */     
/* 563 */     boolean checked = false;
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
/* 589 */     List<Ac31> ac31Lst = null;
/*     */     try {
/* 591 */       ac31Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, dto, 
/* 592 */           savedto, Ac31.class, 
/* 593 */           (CopyEventBeanInterfaceTwo)new Object(this, aaz308_final));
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
/*     */     }
/* 611 */     catch (Exception e) {
/* 612 */       throw new AppException("妯悜鍊兼斁鍏ヤ簨浠剁旱琛ㄥ嚭閿檣" + e.getMessage() + "}!");
/*     */     } 
/* 614 */     Ac30 ac30 = new Ac30();
/* 615 */     ac30.setAaz308(aaz308);
/* 616 */     ac30.setAac001(Long.valueOf(savedto.getAac001()));
/* 617 */     ac30.setAae035(Long.valueOf(savedto.getAae035()));
/* 618 */     ac30.setAae160(savedto.getAae160());
/* 619 */     ac30.setAae036(HBUtil.getSysdate());
/* 620 */     ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 621 */     sess.save(ac30);
/*     */     
/* 623 */     for (int i = 0; i < ac31Lst.size(); i++) {
/* 624 */       Ac31 ac31 = ac31Lst.get(i);
/* 625 */       if (ac31.getAaz205() != null)
/*     */       {
/*     */         
/* 628 */         sess.save(ac31); } 
/*     */     } 
/* 630 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SpecialPropertyAlterDTO getSpecialPropertyAlterDTO() {
/* 637 */     return this.SpecialPropertyAlterDTO;
/*     */   }
/*     */   
/*     */   public void setSpecialPropertyAlterDTO(SpecialPropertyAlterDTO specialPropertyAlterDTO) {
/* 641 */     this.SpecialPropertyAlterDTO = specialPropertyAlterDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 646 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public SpecialPropertyAlterDTO getPersonnelShuXing(Long aac001) throws AppException {
/* 651 */     HBSession sess = HBUtil.getHBSession();
/* 652 */     SpecialPropertyAlterDTO dto = new SpecialPropertyAlterDTO();
/*     */     
/* 654 */     Query query_ac01 = sess
/* 655 */       .createQuery("from Ac01 a where a.aac001=:aac001");
/* 656 */     query_ac01.setLong("aac001", aac001.longValue());
/* 657 */     List<Ac01> ac01Lst = query_ac01.list();
/* 658 */     Ac01 ac01 = new Ac01();
/* 659 */     if (ac01Lst.size() > 0) {
/* 660 */       ac01 = ac01Lst.get(0);
/*     */     }
/* 662 */     CopyIgnoreProperty.copy(ac01, dto);
/*     */     
/* 664 */     Query query_ac34 = sess
/* 665 */       .createQuery("from Ac34 a where a.aac001=:aac001 and a.aaz222=(select max(b.aaz222) from Ac34 b where b.aac001=:aac001)");
/* 666 */     query_ac34.setLong("aac001", aac001.longValue());
/* 667 */     List<Ac34> ac34Lst = query_ac34.list();
/* 668 */     Ac34 ac34 = new Ac34();
/* 669 */     if (ac34Lst.size() > 0) {
/* 670 */       ac34 = ac34Lst.get(0);
/*     */     }
/* 672 */     CopyIgnoreProperty.copy(ac34, dto);
/*     */     
/* 674 */     Query query_ac10 = sess
/* 675 */       .createQuery("from Ac10 a where a.aac001=:aac001");
/* 676 */     query_ac10.setLong("aac001", aac001.longValue());
/* 677 */     List<Ac10> ac10Lst = query_ac10.list();
/* 678 */     for (int i = 0; i < ac10Lst.size(); i++) {
/* 679 */       CopyEventBean.eventCopyToBasicFinally(dto, (
/* 680 */           (Ac10)ac10Lst.get(i)).getAac155(), ((Ac10)ac10Lst.get(i)).getAac156());
/*     */     }
/* 682 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\SpecialPropertyAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
