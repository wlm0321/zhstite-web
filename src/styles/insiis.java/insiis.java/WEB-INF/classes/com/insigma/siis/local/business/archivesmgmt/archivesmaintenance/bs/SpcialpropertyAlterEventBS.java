/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ac01DTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelShuXingDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyEventBeanInterfaceTwo;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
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
/*     */ public class SpcialpropertyAlterEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   private PersonnelShuXingDTO personnelShuXingDTO;
/*     */   private List<Ac31> ac31Lst;
/*     */   private Ac30 ac30;
/*     */   
/*     */   public void audit() throws AppException {
/*  51 */     HBSession sess = HBUtil.getHBSession();
/*  52 */     Long aac001 = this.ac30.getAac001();
/*  53 */     Long aaz308 = this.ac30.getAaz308();
/*  54 */     Ac01DTO ac01dto = new Ac01DTO();
/*  55 */     Ac01 ac01 = (Ac01)sess.get(Ac01.class, aac001);
/*  56 */     if (ac01 == null)
/*  57 */       throw new AppException("鏈壘鍒拌浜哄憳锛?); 
/*  58 */     CopyEventBeanExtends.copy(ac01, ac01dto);
/*  59 */     ac01dto = (Ac01DTO)CopyEventBeanExtends.longitudinalsToSidelongTo(this.ac31Lst, ac01dto, "aae122", "aae124");
/*  60 */     CopyEventBeanExtends.copy(ac01dto, ac01);
/*  61 */     sess.update(ac01);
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
/*  90 */     ArchivesPublicBS apbs = new ArchivesPublicBS();
/*  91 */     List<KeyAndValueDTO<String, String>> list = apbs.personnelSpecialProperty(aaz308);
/*  92 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/*  93 */     query_ac10.setLong("aac001", aac001.longValue());
/*  94 */     List<Ac10> list_ac10 = query_ac10.list();
/*  95 */     if (list != null && list.size() > 0) {
/*  96 */       for (int i = 0; i < list.size(); i++) {
/*  97 */         if (list_ac10 != null && list_ac10.size() > 0) {
/*  98 */           String aac155 = (String)((KeyAndValueDTO)list.get(i)).getKey();
/*  99 */           String aac156 = (String)((KeyAndValueDTO)list.get(i)).getValue();
/* 100 */           Ac10 ac10_old = new Ac10();
/* 101 */           int flag = 1;
/* 102 */           for (int j = 0; j < list_ac10.size(); j++) {
/* 103 */             if (aac155.equalsIgnoreCase(((Ac10)list_ac10.get(j)).getAac155())) {
/*     */ 
/*     */               
/* 106 */               ac10_old = list_ac10.get(j);
/* 107 */               flag = 2;
/*     */               break;
/*     */             } 
/*     */           } 
/* 111 */           if (flag == 2) {
/* 112 */             if (aac155.equalsIgnoreCase("EAC151") && (aac156.equalsIgnoreCase("") || aac156 == null)) {
/* 113 */               sess.delete(ac10_old);
/*     */             } else {
/* 115 */               ac10_old.setAac156(aac156);
/* 116 */               sess.update(ac10_old);
/*     */             }
/*     */           
/* 119 */           } else if (flag == 1 && 
/* 120 */             !aac156.equalsIgnoreCase("") && aac156 != null) {
/* 121 */             Ac10 ac10 = new Ac10();
/* 122 */             ac10.setAac155(aac155);
/* 123 */             ac10.setAac156(aac156);
/* 124 */             ac10.setAac001(aac001);
/* 125 */             ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 126 */             sess.save(ac10);
/*     */           }
/*     */         
/*     */         } else {
/*     */           
/* 131 */           Ac10 ac10 = new Ac10();
/* 132 */           ac10.setAac001(aac001);
/* 133 */           ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 134 */           ac10.setAac155((String)((KeyAndValueDTO)list.get(i)).getKey());
/* 135 */           ac10.setAac156((String)((KeyAndValueDTO)list.get(i)).getValue());
/* 136 */           sess.save(ac10);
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
/* 156 */     HBSession sess = HBUtil.getHBSession();
/* 157 */     Long aac001 = this.ac30.getAac001();
/* 158 */     Long aaz308 = this.ac30.getAaz308();
/* 159 */     Ac01DTO ac01dto = new Ac01DTO();
/* 160 */     Ac01 ac01 = (Ac01)sess.get(Ac01.class, aac001);
/* 161 */     if (ac01 == null)
/* 162 */       throw new AppException("鏈壘鍒拌浜哄憳锛?); 
/* 163 */     CopyEventBeanExtends.copy(ac01, ac01dto);
/* 164 */     ac01dto = (Ac01DTO)CopyEventBeanExtends.longitudinalsToSidelongTo(this.ac31Lst, ac01dto, "aae122", "aae124");
/* 165 */     CopyEventBeanExtends.copy(ac01dto, ac01);
/* 166 */     sess.update(ac01);
/*     */ 
/*     */     
/* 169 */     ArchivesPublicBS apbs = new ArchivesPublicBS();
/* 170 */     List<KeyAndValueDTO<String, String>> list = apbs.personnelSpecialProperty(aaz308);
/* 171 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/* 172 */     query_ac10.setLong("aac001", aac001.longValue());
/* 173 */     List<Ac10> list_ac10 = query_ac10.list();
/* 174 */     if (list != null && list.size() > 0) {
/* 175 */       for (int i = 0; i < list.size(); i++) {
/* 176 */         if (list_ac10 != null && list_ac10.size() > 0) {
/* 177 */           String aac155 = (String)((KeyAndValueDTO)list.get(i)).getKey();
/* 178 */           String aac156 = (String)((KeyAndValueDTO)list.get(i)).getValue();
/* 179 */           Ac10 ac10_old = new Ac10();
/* 180 */           int flag = 1;
/* 181 */           for (int j = 0; j < list_ac10.size(); j++) {
/* 182 */             if (aac155.equalsIgnoreCase(((Ac10)list_ac10.get(j)).getAac155())) {
/*     */               
/* 184 */               ac10_old = list_ac10.get(j);
/* 185 */               flag = 2;
/*     */               break;
/*     */             } 
/*     */           } 
/* 189 */           if (flag == 2) {
/* 190 */             ac10_old.setAac156(aac156);
/* 191 */             sess.update(ac10_old);
/* 192 */           } else if (flag == 1) {
/* 193 */             Ac10 ac10 = new Ac10();
/* 194 */             ac10.setAac155(aac155);
/* 195 */             ac10.setAac156(aac156);
/* 196 */             ac10.setAac001(aac001);
/* 197 */             ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 198 */             sess.save(ac10);
/*     */           } 
/*     */         } else {
/*     */           
/* 202 */           Ac10 ac10 = new Ac10();
/* 203 */           ac10.setAac001(aac001);
/* 204 */           ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 205 */           ac10.setAac155((String)((KeyAndValueDTO)list.get(i)).getKey());
/* 206 */           ac10.setAac156((String)((KeyAndValueDTO)list.get(i)).getValue());
/* 207 */           sess.save(ac10);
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
/* 224 */     Query query_ac31 = HBUtil.getHBSession().createQuery(
/* 225 */         "from Ac31 a where a.aaz308=:aaz308");
/* 226 */     query_ac31.setLong("aaz308", aaz308.longValue());
/* 227 */     this.ac31Lst = query_ac31.list();
/* 228 */     Query query_ac30 = HBUtil.getHBSession().createQuery(
/* 229 */         "from Ac30 a where a.aaz308=:aaz308");
/* 230 */     query_ac30.setLong("aaz308", aaz308.longValue());
/* 231 */     this.ac30 = (Ac30)query_ac30.uniqueResult();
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
/* 247 */     HBSession sess = HBUtil.getHBSession();
/* 248 */     Long aac001 = this.ac30.getAac001();
/* 249 */     Long aaz308 = this.ac30.getAaz308();
/* 250 */     Ac01DTO ac01dto = new Ac01DTO();
/* 251 */     Ac01 ac01 = (Ac01)sess.get(Ac01.class, aac001);
/* 252 */     if (ac01 == null)
/* 253 */       throw new AppException("鏈壘鍒拌浜哄憳锛?); 
/* 254 */     CopyEventBeanExtends.copy(ac01, ac01dto);
/* 255 */     ac01dto = (Ac01DTO)CopyEventBeanExtends.longitudinalsToSidelongTo(this.ac31Lst, ac01dto, "aae122", "aae124");
/* 256 */     CopyEventBeanExtends.copy(ac01dto, ac01);
/* 257 */     sess.update(ac01);
/*     */ 
/*     */     
/* 260 */     ArchivesPublicBS apbs = new ArchivesPublicBS();
/* 261 */     List<KeyAndValueDTO<String, String>> list = apbs.personnelSpecialProperty(aaz308);
/* 262 */     if (akc021 != null && !akc021.equals("")) {
/* 263 */       boolean flag2 = false;
/* 264 */       if (list != null && !list.isEmpty()) {
/* 265 */         for (int k = 0; k < list.size(); k++) {
/* 266 */           if (((String)((KeyAndValueDTO)list.get(k)).getKey()).equals("AKC021")) {
/* 267 */             ((KeyAndValueDTO)list.get(k)).setValue(akc021);
/* 268 */             flag2 = true;
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       } else {
/* 273 */         list = new ArrayList<KeyAndValueDTO<String, String>>();
/*     */       } 
/*     */       
/* 276 */       if (!flag2) {
/* 277 */         KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/* 278 */         dto.setKey("AKC021");
/* 279 */         dto.setValue(akc021);
/* 280 */         list.add(dto);
/*     */       } 
/*     */     } 
/*     */     
/* 284 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/* 285 */     query_ac10.setLong("aac001", aac001.longValue());
/* 286 */     List<Ac10> list_ac10 = query_ac10.list();
/* 287 */     if (list != null && list.size() > 0) {
/* 288 */       for (int i = 0; i < list.size(); i++) {
/* 289 */         if (list_ac10 != null && list_ac10.size() > 0) {
/* 290 */           String aac155 = (String)((KeyAndValueDTO)list.get(i)).getKey();
/* 291 */           String aac156 = (String)((KeyAndValueDTO)list.get(i)).getValue();
/* 292 */           Ac10 ac10_old = new Ac10();
/* 293 */           int flag = 1;
/* 294 */           for (int j = 0; j < list_ac10.size(); j++) {
/* 295 */             if (aac155.equalsIgnoreCase(((Ac10)list_ac10.get(j)).getAac155())) {
/*     */               
/* 297 */               ac10_old = list_ac10.get(j);
/* 298 */               flag = 2;
/*     */               break;
/*     */             } 
/*     */           } 
/* 302 */           if (flag == 2) {
/* 303 */             ac10_old.setAac156(aac156);
/* 304 */             sess.update(ac10_old);
/* 305 */           } else if (flag == 1) {
/* 306 */             Ac10 ac10 = new Ac10();
/* 307 */             ac10.setAac155(aac155);
/* 308 */             ac10.setAac156(aac156);
/* 309 */             ac10.setAac001(aac001);
/* 310 */             ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 311 */             sess.save(ac10);
/*     */           } 
/*     */         } else {
/*     */           
/* 315 */           Ac10 ac10 = new Ac10();
/* 316 */           ac10.setAac001(aac001);
/* 317 */           ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 318 */           ac10.setAac155((String)((KeyAndValueDTO)list.get(i)).getKey());
/* 319 */           ac10.setAac156((String)((KeyAndValueDTO)list.get(i)).getValue());
/* 320 */           sess.save(ac10);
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
/* 336 */     HBSession sess = HBUtil.getHBSession();
/* 337 */     if (akc021 == null || akc021.equalsIgnoreCase("0")) {
/* 338 */       akc021 = " ";
/*     */     }
/* 340 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/* 341 */     query_ac10.setLong("aac001", aac001.longValue());
/* 342 */     List<Ac10> list_ac10 = query_ac10.list();
/* 343 */     if (list_ac10 == null || list_ac10.isEmpty()) {
/*     */       
/* 345 */       Ac10 ac10 = new Ac10();
/* 346 */       ac10.setAac001(aac001);
/* 347 */       ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 348 */       ac10.setAac155("AKC021");
/* 349 */       ac10.setAac156(akc021);
/* 350 */       sess.save(ac10);
/*     */     } else {
/* 352 */       int flag = 1;
/* 353 */       Ac10 ac10_old = new Ac10();
/* 354 */       for (int i = 0; i < list_ac10.size(); i++) {
/* 355 */         if (((Ac10)list_ac10.get(i)).getAac155().equals("AKC021") && !((Ac10)list_ac10.get(i)).getAac156().equals(akc021)) {
/*     */           
/* 357 */           ac10_old = list_ac10.get(i);
/* 358 */           flag = 2; break;
/*     */         } 
/* 360 */         if (((Ac10)list_ac10.get(i)).getAac155().equals("AKC021") && ((Ac10)list_ac10.get(i)).getAac156().equals(akc021)) {
/*     */           
/* 362 */           flag = 3;
/*     */           break;
/*     */         } 
/*     */       } 
/* 366 */       if (flag == 2) {
/* 367 */         ac10_old.setAac156(akc021);
/* 368 */         sess.update(ac10_old);
/* 369 */       } else if (flag == 1) {
/*     */         
/* 371 */         Ac10 ac10 = new Ac10();
/* 372 */         ac10.setAac001(aac001);
/* 373 */         ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 374 */         ac10.setAac155("AKC021");
/* 375 */         ac10.setAac156(akc021);
/* 376 */         sess.save(ac10);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit3(Long aac001, Long eaa082, Long eaa083) throws AppException {
/* 384 */     HBSession sess = HBUtil.getHBSession();
/* 385 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/* 386 */     query_ac10.setLong("aac001", aac001.longValue());
/* 387 */     List<Ac10> list_ac10 = query_ac10.list();
/* 388 */     if (list_ac10 == null || list_ac10.isEmpty()) {
/*     */       
/* 390 */       Ac10 ac10 = new Ac10();
/* 391 */       ac10.setAac001(aac001);
/* 392 */       ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 393 */       ac10.setAac155("EAA082");
/* 394 */       ac10.setAac156(eaa082.toString());
/* 395 */       sess.save(ac10);
/*     */       
/* 397 */       Ac10 ac10_1 = new Ac10();
/* 398 */       ac10_1.setAac001(aac001);
/* 399 */       ac10_1.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 400 */       ac10_1.setAac155("EAA083");
/* 401 */       ac10_1.setAac156(eaa083.toString());
/* 402 */       sess.save(ac10);
/*     */     } else {
/* 404 */       int flag = 1;
/* 405 */       int flag2 = 1;
/* 406 */       Ac10 ac10_old = new Ac10(); int i;
/* 407 */       for (i = 0; i < list_ac10.size(); i++) {
/* 408 */         if (((Ac10)list_ac10.get(i)).getAac155().equals("EAA082") && !((Ac10)list_ac10.get(i)).getAac156().equals(eaa082.toString())) {
/*     */           
/* 410 */           ac10_old = list_ac10.get(i);
/* 411 */           flag = 2; break;
/*     */         } 
/* 413 */         if (((Ac10)list_ac10.get(i)).getAac155().equals("EAA082") && ((Ac10)list_ac10.get(i)).getAac156().equals(eaa082.toString())) {
/*     */           
/* 415 */           flag = 3;
/*     */           break;
/*     */         } 
/*     */       } 
/* 419 */       if (flag == 2) {
/* 420 */         ac10_old.setAac156(eaa082.toString());
/* 421 */         sess.update(ac10_old);
/* 422 */       } else if (flag == 1) {
/*     */         
/* 424 */         Ac10 ac10 = new Ac10();
/* 425 */         ac10.setAac001(aac001);
/* 426 */         ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 427 */         ac10.setAac155("EAA082");
/* 428 */         ac10.setAac156(eaa082.toString());
/* 429 */         sess.save(ac10);
/*     */       } 
/*     */       
/* 432 */       for (i = 0; i < list_ac10.size(); i++) {
/* 433 */         if (((Ac10)list_ac10.get(i)).getAac155().equals("EAA083") && !((Ac10)list_ac10.get(i)).getAac156().equals(eaa083.toString())) {
/*     */           
/* 435 */           ac10_old = list_ac10.get(i);
/* 436 */           flag2 = 2; break;
/*     */         } 
/* 438 */         if (((Ac10)list_ac10.get(i)).getAac155().equals("EAA083") && ((Ac10)list_ac10.get(i)).getAac156().equals(eaa083.toString())) {
/*     */           
/* 440 */           flag2 = 3;
/*     */           break;
/*     */         } 
/*     */       } 
/* 444 */       if (flag2 == 2) {
/* 445 */         ac10_old.setAac156(eaa083.toString());
/* 446 */         sess.update(ac10_old);
/* 447 */       } else if (flag2 == 1) {
/*     */         
/* 449 */         Ac10 ac10 = new Ac10();
/* 450 */         ac10.setAac001(aac001);
/* 451 */         ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 452 */         ac10.setAac155("EAA083");
/* 453 */         ac10.setAac156(eaa083.toString());
/* 454 */         sess.save(ac10);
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
/* 471 */     HBSession sess = HBUtil.getHBSession();
/* 472 */     Long aac001 = this.ac30.getAac001();
/* 473 */     Long aaz308 = this.ac30.getAaz308();
/* 474 */     Ac01DTO ac01dto = new Ac01DTO();
/* 475 */     Ac01 ac01 = (Ac01)sess.get(Ac01.class, aac001);
/* 476 */     if (ac01 == null)
/* 477 */       throw new AppException("鏈壘鍒拌浜哄憳锛?); 
/* 478 */     CopyEventBeanExtends.copy(ac01, ac01dto);
/* 479 */     ac01dto = (Ac01DTO)CopyEventBeanExtends.longitudinalsToSidelongTo(this.ac31Lst, ac01dto, "aae122", "aae124");
/* 480 */     CopyEventBeanExtends.copy(ac01dto, ac01);
/* 481 */     sess.update(ac01);
/*     */ 
/*     */     
/* 484 */     ArchivesPublicBS apbs = new ArchivesPublicBS();
/* 485 */     List<KeyAndValueDTO<String, String>> list = apbs.personnelSpecialProperty(aaz308);
/* 486 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/* 487 */     query_ac10.setLong("aac001", aac001.longValue());
/* 488 */     List<Ac10> list_ac10 = query_ac10.list();
/* 489 */     if (list != null && list.size() > 0) {
/* 490 */       for (int i = 0; i < list.size(); i++) {
/* 491 */         if (list_ac10 != null && list_ac10.size() > 0) {
/* 492 */           String aac155 = (String)((KeyAndValueDTO)list.get(i)).getKey();
/* 493 */           String aac156 = (String)((KeyAndValueDTO)list.get(i)).getValue();
/* 494 */           Ac10 ac10_old = new Ac10();
/* 495 */           int flag = 1;
/* 496 */           for (int j = 0; j < list_ac10.size(); j++) {
/* 497 */             if (aac155.equalsIgnoreCase(((Ac10)list_ac10.get(j)).getAac155())) {
/*     */               
/* 499 */               ac10_old = list_ac10.get(j);
/* 500 */               flag = 2;
/*     */               break;
/*     */             } 
/*     */           } 
/* 504 */           if (flag == 2) {
/* 505 */             ac10_old.setAac156(aac156);
/* 506 */             sess.update(ac10_old);
/* 507 */           } else if (flag == 1) {
/* 508 */             Ac10 ac10 = new Ac10();
/* 509 */             ac10.setAac155(aac155);
/* 510 */             ac10.setAac156(aac156);
/* 511 */             ac10.setAac001(aac001);
/* 512 */             ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 513 */             sess.save(ac10);
/*     */           } 
/*     */         } else {
/*     */           
/* 517 */           Ac10 ac10 = new Ac10();
/* 518 */           ac10.setAac001(aac001);
/* 519 */           ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 520 */           ac10.setAac155((String)((KeyAndValueDTO)list.get(i)).getKey());
/* 521 */           ac10.setAac156((String)((KeyAndValueDTO)list.get(i)).getValue());
/* 522 */           sess.save(ac10);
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
/*     */   public Object save(PersonnelShuXingDTO savedto) throws AppException {
/* 543 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 545 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 546 */     eventDto.setAaz002(savedto.getAaz002());
/* 547 */     eventDto.setAaz309("AC30");
/* 548 */     Long aaz308 = null;
/*     */     try {
/* 550 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 551 */     } catch (Exception e) {
/* 552 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 554 */     Long aaz308_final = aaz308;
/*     */     
/* 556 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 557 */     PersonnelShuXingDTO dto = bs.getPersonnelShuXing(
/* 558 */         Long.valueOf(this.personnelShuXingDTO.getAac001()));
/*     */     
/* 560 */     boolean checked = false;
/* 561 */     if (dto.getEac077() != null || dto.getEac076() != null || dto.getEac078() != null) {
/* 562 */       if (dto.getEac077() != null && !dto.getEac077().equalsIgnoreCase(savedto.getEac077())) {
/* 563 */         checked = true;
/* 564 */       } else if (dto.getEac076() != null && !dto.getEac076().equalsIgnoreCase(savedto.getEac076())) {
/* 565 */         checked = true;
/* 566 */       } else if (dto.getEac078() != null && !dto.getEac078().equalsIgnoreCase(savedto.getEac078())) {
/* 567 */         checked = true;
/*     */       }
/*     */     
/*     */     }
/* 571 */     else if (!savedto.getEac077().equalsIgnoreCase("0") || !savedto.getEac076().equalsIgnoreCase("00") || !savedto.getEac078().equalsIgnoreCase("0")) {
/* 572 */       checked = true;
/*     */     } 
/*     */     
/* 575 */     if (checked) {
/*     */       String akc021;
/* 577 */       Date aae035 = DateUtil.compactStringToDate(savedto.getAae035().toString());
/*     */       try {
/* 579 */         akc021 = MedicalCommonBS.getChangeQualification(this.personnelShuXingDTO.getAac001(), "3", savedto.getEac076(), savedto.getEac078(), savedto.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 580 */       } catch (Exception e) {
/* 581 */         throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */       } 
/* 583 */       savedto.setAkc021(akc021);
/*     */     } 
/*     */     
/* 586 */     List<Ac31> list = null;
/*     */     try {
/* 588 */       list = CopyEventBeanExtends.sidelongToLongitudinals(true, dto, 
/* 589 */           savedto, Ac31.class, 
/* 590 */           (CopyEventBeanInterfaceTwo)new Object(this, aaz308_final));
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
/* 608 */     catch (Exception e) {
/* 609 */       throw new AppException("妯悜鍊兼斁鍏ヤ簨浠剁旱琛ㄥ嚭閿檣" + e.getMessage() + "}!");
/*     */     } 
/* 611 */     Ac30 ac30 = new Ac30();
/* 612 */     ac30.setAaz308(aaz308);
/* 613 */     ac30.setAac001(Long.valueOf(savedto.getAac001()));
/* 614 */     ac30.setAae035(Long.valueOf(savedto.getAae035()));
/* 615 */     ac30.setAae160(savedto.getAae160());
/* 616 */     ac30.setAae036(HBUtil.getSysdate());
/* 617 */     ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 618 */     sess.save(ac30);
/*     */     
/* 620 */     for (int i = 0; i < list.size(); i++) {
/* 621 */       Ac31 ac31 = list.get(i);
/* 622 */       if (ac31.getAaz205() != null)
/*     */       {
/*     */         
/* 625 */         sess.save(ac31); } 
/*     */     } 
/* 627 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonnelShuXingDTO getPersonnelShuXingDTO() {
/* 634 */     return this.personnelShuXingDTO;
/*     */   }
/*     */   
/*     */   public void setPersonnelShuXingDTO(PersonnelShuXingDTO personnelShuXingDTO) {
/* 638 */     this.personnelShuXingDTO = personnelShuXingDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 643 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\SpcialpropertyAlterEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
