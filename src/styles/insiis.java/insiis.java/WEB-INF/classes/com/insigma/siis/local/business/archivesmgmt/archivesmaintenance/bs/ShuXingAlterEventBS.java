/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ac01DTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ac34DTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelShuXingDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac34;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.GG01;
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
/*     */ public class ShuXingAlterEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   private PersonnelShuXingDTO personnelShuXingDTO;
/*     */   private List<Ac31> ac31Lst;
/*     */   private Ac30 ac30;
/*     */   
/*     */   public void audit() throws AppException {
/*  52 */     HBSession sess = HBUtil.getHBSession();
/*  53 */     Long aac001 = this.ac30.getAac001();
/*  54 */     Long aaz308 = this.ac30.getAaz308();
/*  55 */     Ac01DTO ac01dto = new Ac01DTO();
/*  56 */     Ac01 ac01 = (Ac01)sess.get(Ac01.class, aac001);
/*  57 */     if (ac01 == null)
/*  58 */       throw new AppException("鏈壘鍒拌浜哄憳锛?); 
/*  59 */     CopyEventBeanExtends.copy(ac01, ac01dto);
/*  60 */     ac01dto = (Ac01DTO)CopyEventBeanExtends.longitudinalsToSidelongTo(this.ac31Lst, ac01dto, "aae122", "aae124");
/*  61 */     CopyEventBeanExtends.copy(ac01dto, ac01);
/*  62 */     sess.update(ac01);
/*     */ 
/*     */ 
/*     */     
/*  66 */     Query query_ac34 = sess.createQuery("from Ac34 a where a.aac001=:aac001 and a.aaz222=(select max(b.aaz222) from Ac34 b where b.aac001=:aac001)");
/*  67 */     query_ac34.setLong("aac001", aac001.longValue());
/*  68 */     List<Ac34> ac34Lst = query_ac34.list();
/*  69 */     if (ac34Lst.size() > 0) {
/*  70 */       Ac34 ac34 = ac34Lst.get(0);
/*  71 */       Ac34DTO ac34dto = new Ac34DTO();
/*  72 */       CopyEventBeanExtends.copy(ac34, ac34dto);
/*  73 */       ac34dto = (Ac34DTO)CopyEventBeanExtends.longitudinalsToSidelongTo(this.ac31Lst, ac34dto, "aae122", "aae124");
/*  74 */       Ac34 ac34_new = new Ac34();
/*  75 */       ac34dto.setAaz222(Long.valueOf(HBUtil.getSequence("SQ_AAZ222")));
/*  76 */       CopyEventBeanExtends.copy(ac34dto, ac34_new);
/*  77 */       if (ac34_new.getAac001().longValue() != ac34.getAac001().longValue() || 
/*  78 */         !ac34_new.getAac054().equals(ac34.getAac054()) || 
/*  79 */         !ac34_new.getAaa154().equals(ac34.getAaa154()))
/*     */       {
/*     */         
/*  82 */         sess.save(ac34_new); } 
/*     */     } else {
/*  84 */       Ac34 ac34 = new Ac34();
/*  85 */       ac34 = (Ac34)CopyEventBeanExtends.longitudinalsToSidelongTo(this.ac31Lst, ac34, "aae122", "aae124");
/*  86 */       ac34.setAaz222(Long.valueOf(HBUtil.getSequence("SQ_AAZ222")));
/*  87 */       ac34.setAac001(aac001);
/*  88 */       sess.save(ac34);
/*     */     } 
/*     */     
/*  91 */     ArchivesPublicBS apbs = new ArchivesPublicBS();
/*  92 */     List<KeyAndValueDTO<String, String>> list = apbs.personnelSpecialProperty(aaz308);
/*  93 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/*  94 */     query_ac10.setLong("aac001", aac001.longValue());
/*  95 */     List<Ac10> list_ac10 = query_ac10.list();
/*  96 */     if (list != null && list.size() > 0) {
/*  97 */       for (int i = 0; i < list.size(); i++) {
/*  98 */         if (list_ac10 != null && list_ac10.size() > 0) {
/*  99 */           String aac155 = (String)((KeyAndValueDTO)list.get(i)).getKey();
/* 100 */           String aac156 = (String)((KeyAndValueDTO)list.get(i)).getValue();
/* 101 */           Ac10 ac10_old = new Ac10();
/* 102 */           int flag = 1;
/* 103 */           for (int j = 0; j < list_ac10.size(); j++) {
/* 104 */             if (aac155.equalsIgnoreCase(((Ac10)list_ac10.get(j)).getAac155())) {
/*     */ 
/*     */               
/* 107 */               ac10_old = list_ac10.get(j);
/* 108 */               flag = 2;
/*     */               break;
/*     */             } 
/*     */           } 
/* 112 */           if (flag == 2) {
/* 113 */             if (aac155.equalsIgnoreCase("EAC151") && (aac156.equalsIgnoreCase("") || aac156 == null)) {
/* 114 */               sess.delete(ac10_old);
/*     */             } else {
/* 116 */               ac10_old.setAac156(aac156);
/* 117 */               sess.update(ac10_old);
/*     */             }
/*     */           
/* 120 */           } else if (flag == 1 && 
/* 121 */             !aac156.equalsIgnoreCase("") && aac156 != null) {
/* 122 */             Ac10 ac10 = new Ac10();
/* 123 */             ac10.setAac155(aac155);
/* 124 */             ac10.setAac156(aac156);
/* 125 */             ac10.setAac001(aac001);
/* 126 */             ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 127 */             sess.save(ac10);
/*     */           }
/*     */         
/*     */         } else {
/*     */           
/* 132 */           Ac10 ac10 = new Ac10();
/* 133 */           ac10.setAac001(aac001);
/* 134 */           ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 135 */           ac10.setAac155((String)((KeyAndValueDTO)list.get(i)).getKey());
/* 136 */           ac10.setAac156((String)((KeyAndValueDTO)list.get(i)).getValue());
/* 137 */           sess.save(ac10);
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
/* 157 */     HBSession sess = HBUtil.getHBSession();
/* 158 */     Long aac001 = this.ac30.getAac001();
/* 159 */     Long aaz308 = this.ac30.getAaz308();
/* 160 */     Ac01DTO ac01dto = new Ac01DTO();
/* 161 */     Ac01 ac01 = (Ac01)sess.get(Ac01.class, aac001);
/* 162 */     if (ac01 == null)
/* 163 */       throw new AppException("鏈壘鍒拌浜哄憳锛?); 
/* 164 */     CopyEventBeanExtends.copy(ac01, ac01dto);
/* 165 */     ac01dto = (Ac01DTO)CopyEventBeanExtends.longitudinalsToSidelongTo(this.ac31Lst, ac01dto, "aae122", "aae124");
/* 166 */     CopyEventBeanExtends.copy(ac01dto, ac01);
/* 167 */     sess.update(ac01);
/*     */ 
/*     */     
/* 170 */     ArchivesPublicBS apbs = new ArchivesPublicBS();
/* 171 */     List<KeyAndValueDTO<String, String>> list = apbs.personnelSpecialProperty(aaz308);
/* 172 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/* 173 */     query_ac10.setLong("aac001", aac001.longValue());
/* 174 */     List<Ac10> list_ac10 = query_ac10.list();
/* 175 */     if (list != null && list.size() > 0) {
/* 176 */       for (int i = 0; i < list.size(); i++) {
/* 177 */         if (list_ac10 != null && list_ac10.size() > 0) {
/* 178 */           String aac155 = (String)((KeyAndValueDTO)list.get(i)).getKey();
/* 179 */           String aac156 = (String)((KeyAndValueDTO)list.get(i)).getValue();
/* 180 */           Ac10 ac10_old = new Ac10();
/* 181 */           int flag = 1;
/* 182 */           for (int j = 0; j < list_ac10.size(); j++) {
/* 183 */             if (aac155.equalsIgnoreCase(((Ac10)list_ac10.get(j)).getAac155())) {
/*     */               
/* 185 */               ac10_old = list_ac10.get(j);
/* 186 */               flag = 2;
/*     */               break;
/*     */             } 
/*     */           } 
/* 190 */           if (flag == 2) {
/* 191 */             ac10_old.setAac156(aac156);
/* 192 */             sess.update(ac10_old);
/* 193 */           } else if (flag == 1) {
/* 194 */             Ac10 ac10 = new Ac10();
/* 195 */             ac10.setAac155(aac155);
/* 196 */             ac10.setAac156(aac156);
/* 197 */             ac10.setAac001(aac001);
/* 198 */             ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 199 */             sess.save(ac10);
/*     */           } 
/*     */         } else {
/*     */           
/* 203 */           Ac10 ac10 = new Ac10();
/* 204 */           ac10.setAac001(aac001);
/* 205 */           ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 206 */           ac10.setAac155((String)((KeyAndValueDTO)list.get(i)).getKey());
/* 207 */           ac10.setAac156((String)((KeyAndValueDTO)list.get(i)).getValue());
/* 208 */           sess.save(ac10);
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void recodeGG10(Long aac001, String opseno, String functionid) throws AppException {
/* 216 */     GG01 gg = new GG01();
/*     */     
/* 218 */     gg.setQmc001(HBUtil.getSequence("SQ_QMC001"));
/* 219 */     gg.setAac001(aac001);
/* 220 */     gg.setFunctionid(functionid);
/* 221 */     gg.setOpseno(opseno);
/* 222 */     HBSession sess = HBUtil.getHBSession();
/* 223 */     sess.save(gg);
/* 224 */     sess.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 235 */     Query query_ac31 = HBUtil.getHBSession().createQuery(
/* 236 */         "from Ac31 a where a.aaz308=:aaz308");
/* 237 */     query_ac31.setLong("aaz308", aaz308.longValue());
/* 238 */     this.ac31Lst = query_ac31.list();
/* 239 */     Query query_ac30 = HBUtil.getHBSession().createQuery(
/* 240 */         "from Ac30 a where a.aaz308=:aaz308");
/* 241 */     query_ac30.setLong("aaz308", aaz308.longValue());
/* 242 */     this.ac30 = (Ac30)query_ac30.uniqueResult();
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
/* 258 */     HBSession sess = HBUtil.getHBSession();
/* 259 */     Long aac001 = this.ac30.getAac001();
/* 260 */     Long aaz308 = this.ac30.getAaz308();
/* 261 */     Ac01DTO ac01dto = new Ac01DTO();
/* 262 */     Ac01 ac01 = (Ac01)sess.get(Ac01.class, aac001);
/* 263 */     if (ac01 == null)
/* 264 */       throw new AppException("鏈壘鍒拌浜哄憳锛?); 
/* 265 */     CopyEventBeanExtends.copy(ac01, ac01dto);
/* 266 */     ac01dto = (Ac01DTO)CopyEventBeanExtends.longitudinalsToSidelongTo(this.ac31Lst, ac01dto, "aae122", "aae124");
/* 267 */     CopyEventBeanExtends.copy(ac01dto, ac01);
/* 268 */     sess.update(ac01);
/*     */ 
/*     */     
/* 271 */     ArchivesPublicBS apbs = new ArchivesPublicBS();
/* 272 */     List<KeyAndValueDTO<String, String>> list = apbs.personnelSpecialProperty(aaz308);
/* 273 */     if (akc021 != null && !akc021.equals("")) {
/* 274 */       boolean flag2 = false;
/* 275 */       if (list != null && !list.isEmpty()) {
/* 276 */         for (int k = 0; k < list.size(); k++) {
/* 277 */           if (((String)((KeyAndValueDTO)list.get(k)).getKey()).equals("AKC021")) {
/* 278 */             ((KeyAndValueDTO)list.get(k)).setValue(akc021);
/* 279 */             flag2 = true;
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       } else {
/* 284 */         list = new ArrayList<KeyAndValueDTO<String, String>>();
/*     */       } 
/*     */       
/* 287 */       if (!flag2) {
/* 288 */         KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/* 289 */         dto.setKey("AKC021");
/* 290 */         dto.setValue(akc021);
/* 291 */         list.add(dto);
/*     */       } 
/*     */     } 
/*     */     
/* 295 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/* 296 */     query_ac10.setLong("aac001", aac001.longValue());
/* 297 */     List<Ac10> list_ac10 = query_ac10.list();
/* 298 */     if (list != null && list.size() > 0) {
/* 299 */       for (int i = 0; i < list.size(); i++) {
/* 300 */         if (list_ac10 != null && list_ac10.size() > 0) {
/* 301 */           String aac155 = (String)((KeyAndValueDTO)list.get(i)).getKey();
/* 302 */           String aac156 = (String)((KeyAndValueDTO)list.get(i)).getValue();
/* 303 */           Ac10 ac10_old = new Ac10();
/* 304 */           int flag = 1;
/* 305 */           for (int j = 0; j < list_ac10.size(); j++) {
/* 306 */             if (aac155.equalsIgnoreCase(((Ac10)list_ac10.get(j)).getAac155())) {
/*     */               
/* 308 */               ac10_old = list_ac10.get(j);
/* 309 */               flag = 2;
/*     */               break;
/*     */             } 
/*     */           } 
/* 313 */           if (flag == 2) {
/* 314 */             ac10_old.setAac156(aac156);
/* 315 */             sess.update(ac10_old);
/* 316 */           } else if (flag == 1) {
/* 317 */             Ac10 ac10 = new Ac10();
/* 318 */             ac10.setAac155(aac155);
/* 319 */             ac10.setAac156(aac156);
/* 320 */             ac10.setAac001(aac001);
/* 321 */             ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 322 */             sess.save(ac10);
/*     */           } 
/*     */         } else {
/*     */           
/* 326 */           Ac10 ac10 = new Ac10();
/* 327 */           ac10.setAac001(aac001);
/* 328 */           ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 329 */           ac10.setAac155((String)((KeyAndValueDTO)list.get(i)).getKey());
/* 330 */           ac10.setAac156((String)((KeyAndValueDTO)list.get(i)).getValue());
/* 331 */           sess.save(ac10);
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
/* 347 */     HBSession sess = HBUtil.getHBSession();
/* 348 */     if (akc021 == null || akc021.equalsIgnoreCase("0")) {
/* 349 */       akc021 = " ";
/*     */     }
/* 351 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/* 352 */     query_ac10.setLong("aac001", aac001.longValue());
/* 353 */     List<Ac10> list_ac10 = query_ac10.list();
/* 354 */     if (list_ac10 == null || list_ac10.isEmpty()) {
/*     */       
/* 356 */       Ac10 ac10 = new Ac10();
/* 357 */       ac10.setAac001(aac001);
/* 358 */       ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 359 */       ac10.setAac155("AKC021");
/* 360 */       ac10.setAac156(akc021);
/* 361 */       sess.save(ac10);
/*     */     } else {
/* 363 */       int flag = 1;
/* 364 */       Ac10 ac10_old = new Ac10();
/* 365 */       for (int i = 0; i < list_ac10.size(); i++) {
/* 366 */         if (((Ac10)list_ac10.get(i)).getAac155().equals("AKC021") && !((Ac10)list_ac10.get(i)).getAac156().equals(akc021)) {
/*     */           
/* 368 */           ac10_old = list_ac10.get(i);
/* 369 */           flag = 2; break;
/*     */         } 
/* 371 */         if (((Ac10)list_ac10.get(i)).getAac155().equals("AKC021") && ((Ac10)list_ac10.get(i)).getAac156().equals(akc021)) {
/*     */           
/* 373 */           flag = 3;
/*     */           break;
/*     */         } 
/*     */       } 
/* 377 */       if (flag == 2) {
/* 378 */         ac10_old.setAac156(akc021);
/* 379 */         sess.update(ac10_old);
/* 380 */       } else if (flag == 1) {
/*     */         
/* 382 */         Ac10 ac10 = new Ac10();
/* 383 */         ac10.setAac001(aac001);
/* 384 */         ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 385 */         ac10.setAac155("AKC021");
/* 386 */         ac10.setAac156(akc021);
/* 387 */         sess.save(ac10);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit3(Long aac001, Long eaa082, Long eaa083) throws AppException {
/* 395 */     HBSession sess = HBUtil.getHBSession();
/* 396 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/* 397 */     query_ac10.setLong("aac001", aac001.longValue());
/* 398 */     List<Ac10> list_ac10 = query_ac10.list();
/* 399 */     if (list_ac10 == null || list_ac10.isEmpty()) {
/*     */       
/* 401 */       Ac10 ac10 = new Ac10();
/* 402 */       ac10.setAac001(aac001);
/* 403 */       ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 404 */       ac10.setAac155("EAA082");
/* 405 */       ac10.setAac156(eaa082.toString());
/* 406 */       sess.save(ac10);
/*     */       
/* 408 */       Ac10 ac10_1 = new Ac10();
/* 409 */       ac10_1.setAac001(aac001);
/* 410 */       ac10_1.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 411 */       ac10_1.setAac155("EAA083");
/* 412 */       ac10_1.setAac156(eaa083.toString());
/* 413 */       sess.save(ac10);
/*     */     } else {
/* 415 */       int flag = 1;
/* 416 */       int flag2 = 1;
/* 417 */       Ac10 ac10_old = new Ac10(); int i;
/* 418 */       for (i = 0; i < list_ac10.size(); i++) {
/* 419 */         if (((Ac10)list_ac10.get(i)).getAac155().equals("EAA082") && !((Ac10)list_ac10.get(i)).getAac156().equals(eaa082.toString())) {
/*     */           
/* 421 */           ac10_old = list_ac10.get(i);
/* 422 */           flag = 2; break;
/*     */         } 
/* 424 */         if (((Ac10)list_ac10.get(i)).getAac155().equals("EAA082") && ((Ac10)list_ac10.get(i)).getAac156().equals(eaa082.toString())) {
/*     */           
/* 426 */           flag = 3;
/*     */           break;
/*     */         } 
/*     */       } 
/* 430 */       if (flag == 2) {
/* 431 */         ac10_old.setAac156(eaa082.toString());
/* 432 */         sess.update(ac10_old);
/* 433 */       } else if (flag == 1) {
/*     */         
/* 435 */         Ac10 ac10 = new Ac10();
/* 436 */         ac10.setAac001(aac001);
/* 437 */         ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 438 */         ac10.setAac155("EAA082");
/* 439 */         ac10.setAac156(eaa082.toString());
/* 440 */         sess.save(ac10);
/*     */       } 
/*     */       
/* 443 */       for (i = 0; i < list_ac10.size(); i++) {
/* 444 */         if (((Ac10)list_ac10.get(i)).getAac155().equals("EAA083") && !((Ac10)list_ac10.get(i)).getAac156().equals(eaa083.toString())) {
/*     */           
/* 446 */           ac10_old = list_ac10.get(i);
/* 447 */           flag2 = 2; break;
/*     */         } 
/* 449 */         if (((Ac10)list_ac10.get(i)).getAac155().equals("EAA083") && ((Ac10)list_ac10.get(i)).getAac156().equals(eaa083.toString())) {
/*     */           
/* 451 */           flag2 = 3;
/*     */           break;
/*     */         } 
/*     */       } 
/* 455 */       if (flag2 == 2) {
/* 456 */         ac10_old.setAac156(eaa083.toString());
/* 457 */         sess.update(ac10_old);
/* 458 */       } else if (flag2 == 1) {
/*     */         
/* 460 */         Ac10 ac10 = new Ac10();
/* 461 */         ac10.setAac001(aac001);
/* 462 */         ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 463 */         ac10.setAac155("EAA083");
/* 464 */         ac10.setAac156(eaa083.toString());
/* 465 */         sess.save(ac10);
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
/* 482 */     HBSession sess = HBUtil.getHBSession();
/* 483 */     Long aac001 = this.ac30.getAac001();
/* 484 */     Long aaz308 = this.ac30.getAaz308();
/* 485 */     Ac01DTO ac01dto = new Ac01DTO();
/* 486 */     Ac01 ac01 = (Ac01)sess.get(Ac01.class, aac001);
/* 487 */     if (ac01 == null)
/* 488 */       throw new AppException("鏈壘鍒拌浜哄憳锛?); 
/* 489 */     CopyEventBeanExtends.copy(ac01, ac01dto);
/* 490 */     ac01dto = (Ac01DTO)CopyEventBeanExtends.longitudinalsToSidelongTo(this.ac31Lst, ac01dto, "aae122", "aae124");
/* 491 */     CopyEventBeanExtends.copy(ac01dto, ac01);
/* 492 */     sess.update(ac01);
/*     */ 
/*     */     
/* 495 */     ArchivesPublicBS apbs = new ArchivesPublicBS();
/* 496 */     List<KeyAndValueDTO<String, String>> list = apbs.personnelSpecialProperty(aaz308);
/* 497 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/* 498 */     query_ac10.setLong("aac001", aac001.longValue());
/* 499 */     List<Ac10> list_ac10 = query_ac10.list();
/* 500 */     if (list != null && list.size() > 0) {
/* 501 */       for (int i = 0; i < list.size(); i++) {
/* 502 */         if (list_ac10 != null && list_ac10.size() > 0) {
/* 503 */           String aac155 = (String)((KeyAndValueDTO)list.get(i)).getKey();
/* 504 */           String aac156 = (String)((KeyAndValueDTO)list.get(i)).getValue();
/* 505 */           Ac10 ac10_old = new Ac10();
/* 506 */           int flag = 1;
/* 507 */           for (int j = 0; j < list_ac10.size(); j++) {
/* 508 */             if (aac155.equalsIgnoreCase(((Ac10)list_ac10.get(j)).getAac155())) {
/*     */               
/* 510 */               ac10_old = list_ac10.get(j);
/* 511 */               flag = 2;
/*     */               break;
/*     */             } 
/*     */           } 
/* 515 */           if (flag == 2) {
/* 516 */             ac10_old.setAac156(aac156);
/* 517 */             sess.update(ac10_old);
/* 518 */           } else if (flag == 1) {
/* 519 */             Ac10 ac10 = new Ac10();
/* 520 */             ac10.setAac155(aac155);
/* 521 */             ac10.setAac156(aac156);
/* 522 */             ac10.setAac001(aac001);
/* 523 */             ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 524 */             sess.save(ac10);
/*     */           } 
/*     */         } else {
/*     */           
/* 528 */           Ac10 ac10 = new Ac10();
/* 529 */           ac10.setAac001(aac001);
/* 530 */           ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 531 */           ac10.setAac155((String)((KeyAndValueDTO)list.get(i)).getKey());
/* 532 */           ac10.setAac156((String)((KeyAndValueDTO)list.get(i)).getValue());
/* 533 */           sess.save(ac10);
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
/* 554 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 556 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 557 */     eventDto.setAaz002(savedto.getAaz002());
/* 558 */     eventDto.setAaz309("AC30");
/* 559 */     Long aaz308 = null;
/*     */     try {
/* 561 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 562 */     } catch (Exception e) {
/* 563 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 565 */     Long aaz308_final = aaz308;
/*     */     
/* 567 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 568 */     PersonnelShuXingDTO dto = bs.getPersonnelShuXing(
/* 569 */         Long.valueOf(this.personnelShuXingDTO.getAac001()));
/*     */     
/* 571 */     boolean checked = false;
/* 572 */     if (dto.getEac077() != null || dto.getEac076() != null || dto.getEac078() != null) {
/* 573 */       if (dto.getEac077() != null && !dto.getEac077().equalsIgnoreCase(savedto.getEac077())) {
/* 574 */         checked = true;
/* 575 */       } else if (dto.getEac076() != null && !dto.getEac076().equalsIgnoreCase(savedto.getEac076())) {
/* 576 */         checked = true;
/* 577 */       } else if (dto.getEac078() != null && !dto.getEac078().equalsIgnoreCase(savedto.getEac078())) {
/* 578 */         checked = true;
/*     */       }
/*     */     
/*     */     }
/* 582 */     else if (!savedto.getEac077().equalsIgnoreCase("0") || !savedto.getEac076().equalsIgnoreCase("00") || !savedto.getEac078().equalsIgnoreCase("0")) {
/* 583 */       checked = true;
/*     */     } 
/*     */     
/* 586 */     if (checked) {
/*     */       String akc021;
/* 588 */       Date aae035 = DateUtil.compactStringToDate(savedto.getAae035().toString());
/*     */       try {
/* 590 */         akc021 = MedicalCommonBS.getChangeQualification(this.personnelShuXingDTO.getAac001(), "3", savedto.getEac076(), savedto.getEac078(), savedto.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 591 */       } catch (Exception e) {
/* 592 */         throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */       } 
/* 594 */       savedto.setAkc021(akc021);
/*     */     } 
/*     */     
/* 597 */     List<Ac31> list = null;
/*     */     try {
/* 599 */       list = CopyEventBeanExtends.sidelongToLongitudinals(true, dto, 
/* 600 */           savedto, Ac31.class, 
/* 601 */           (CopyEventBeanInterfaceTwo)new Object(this, aaz308_final));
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
/* 619 */     catch (Exception e) {
/* 620 */       throw new AppException("妯悜鍊兼斁鍏ヤ簨浠剁旱琛ㄥ嚭閿檣" + e.getMessage() + "}!");
/*     */     } 
/* 622 */     Ac30 ac30 = new Ac30();
/* 623 */     ac30.setAaz308(aaz308);
/* 624 */     ac30.setAac001(Long.valueOf(savedto.getAac001()));
/* 625 */     ac30.setAae035(Long.valueOf(savedto.getAae035()));
/* 626 */     ac30.setAae160(savedto.getAae160());
/* 627 */     ac30.setAae036(HBUtil.getSysdate());
/* 628 */     ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 629 */     sess.save(ac30);
/*     */     
/* 631 */     for (int i = 0; i < list.size(); i++) {
/* 632 */       Ac31 ac31 = list.get(i);
/* 633 */       if (ac31.getAaz205() != null)
/*     */       {
/*     */         
/* 636 */         sess.save(ac31); } 
/*     */     } 
/* 638 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonnelShuXingDTO getPersonnelShuXingDTO() {
/* 645 */     return this.personnelShuXingDTO;
/*     */   }
/*     */   
/*     */   public void setPersonnelShuXingDTO(PersonnelShuXingDTO personnelShuXingDTO) {
/* 649 */     this.personnelShuXingDTO = personnelShuXingDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 654 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\ShuXingAlterEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
