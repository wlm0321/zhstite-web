/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardInfoDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardRegDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac90;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac90Id;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac93;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac95;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac96;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Acc2;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa02;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ public class CardInfoBS
/*     */ {
/*     */   public CardInfoDTO getCardInfo(Long aac001) throws AppException {
/*  43 */     HBSession session = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  50 */     Query queryAc90 = session
/*  51 */       .createQuery("from Ac90  a  where  a.id.aac001=:aac001 and a.eac054='2'");
/*  52 */     queryAc90.setLong("aac001", aac001.longValue());
/*  53 */     List<Ac90> ac90Lst = queryAc90.list();
/*  54 */     if (ac90Lst.size() <= 0) {
/*  55 */       throw new AppException("璇ヤ汉鍛樻病鏈夋甯稿崱鏃犳硶鎸傚け");
/*     */     }
/*  57 */     Ac90 ac90 = ac90Lst.get(0);
/*  58 */     CardInfoDTO cardDto = new CardInfoDTO();
/*  59 */     BeanUtil.propertyCopy(ac90, cardDto);
/*  60 */     BeanUtil.propertyCopy(ac90.getId(), cardDto);
/*  61 */     return cardDto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CardInfoDTO getLostCardInfo(Long aac001) throws AppException {
/*  71 */     HBSession session = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  78 */     Query queryAc90 = session
/*  79 */       .createQuery("from Ac90  a  where  a.id.eac051=(select max(b.id.eac051) from Ac90 b where b.id.aac001=:aac001 and b.eac054='3')");
/*  80 */     queryAc90.setLong("aac001", aac001.longValue());
/*  81 */     List<Ac90> ac90Lst = queryAc90.list();
/*  82 */     if (ac90Lst.size() <= 0) {
/*  83 */       throw new AppException("璇ヤ汉鍛樻病鏈夋寕澶卞崱鏃犻渶瑙ｆ寕!");
/*     */     }
/*  85 */     Ac90 ac90 = ac90Lst.get(0);
/*  86 */     CardInfoDTO cardDto = new CardInfoDTO();
/*  87 */     BeanUtil.propertyCopy(ac90, cardDto);
/*  88 */     BeanUtil.propertyCopy(ac90.getId(), cardDto);
/*  89 */     return cardDto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int countCardList(Long aac001) throws AppException {
/*  97 */     HBSession session = HBUtil.getHBSession();
/*  98 */     Query query_Ac90 = session
/*  99 */       .createQuery("from Ac90 a  where  a.id.aac001=:aac001 and a.eac054=:eac054");
/* 100 */     query_Ac90.setLong("aac001", aac001.longValue());
/* 101 */     query_Ac90.setString("eac054", "2");
/* 102 */     return query_Ac90.list().size();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int countCardListForRemoveLink(Long aac001) throws AppException {
/* 110 */     HBSession session = HBUtil.getHBSession();
/* 111 */     Query query_Ac90 = session
/* 112 */       .createQuery("from Ac90 a  where  a.id.aac001=:aac001 and a.eac054=:eac054");
/* 113 */     query_Ac90.setLong("aac001", aac001.longValue());
/* 114 */     query_Ac90.setString("eac054", "3");
/* 115 */     return query_Ac90.list().size();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CardRegDTO> getCardAndPersonInfo(Long aac001) throws AppException {
/* 124 */     HBSession session = HBUtil.getHBSession();
/* 125 */     Query ac01Query = session.createQuery("from Ac01 a where a.aac001=:aac001");
/* 126 */     ac01Query.setLong("aac001", aac001.longValue());
/* 127 */     List<Ac01> ac01Lst = ac01Query.list();
/* 128 */     List<CardRegDTO> lst = new ArrayList<CardRegDTO>();
/* 129 */     if (ac01Lst.size() <= 0) {
/* 130 */       throw new AppException("浜哄憳淇℃伅涓嶅瓨鍦?);
/*     */     }
/* 132 */     Ac01 ac01 = ac01Lst.get(0);
/* 133 */     CardRegDTO dto = new CardRegDTO();
/* 134 */     dto.setAac001(aac001);
/* 135 */     dto.setAac003(ac01.getAac003());
/* 136 */     dto.setAae135(ac01.getAae135());
/* 137 */     Query ac90Query = session.createQuery("from Ac90 a where a.id.aac001=:aac001 and a.eac054=:eac054");
/* 138 */     ac90Query.setLong("aac001", aac001.longValue());
/* 139 */     ac90Query.setString("eac054", "5");
/* 140 */     List<Ac90> ac90Lst = ac90Query.list();
/* 141 */     if (ac90Lst.size() <= 0) {
/* 142 */       throw new AppException("鍗′俊鎭笉瀛樺湪");
/*     */     }
/* 144 */     Ac90 ac90 = ac90Lst.get(0);
/* 145 */     dto.setEac051(ac90.getId().getEac051());
/* 146 */     lst.add(dto);
/* 147 */     return lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CardRegDTO> getCardInfoByAaz001(Long aaz001) throws AppException {
/* 156 */     HBSession session = HBUtil.getHBSession();
/* 157 */     Query ac20Query = session.createQuery("from Ac20  a where a.aaz001=:aaz001 and a.aae140='20' and a.aac031='1'");
/* 158 */     ac20Query.setLong("aaz001", aaz001.longValue());
/* 159 */     List<Ac20> ac20Lst = ac20Query.list();
/* 160 */     if (ac20Lst.size() <= 0) {
/* 161 */       throw new AppException("璇ュ崟浣嶆棤浜哄憳淇℃伅");
/*     */     }
/* 163 */     List<CardRegDTO> lst = new ArrayList<CardRegDTO>();
/* 164 */     for (int i = 0; i < ac20Lst.size(); i++) {
/* 165 */       CardRegDTO dto = new CardRegDTO();
/* 166 */       Ac20 ac20 = ac20Lst.get(i);
/* 167 */       Query ac01Query = session.createQuery("from Ac01 a where a.aac001=:aac001");
/* 168 */       ac01Query.setLong("aac001", ac20.getAac001().longValue());
/* 169 */       List<Ac01> ac01Lst = ac01Query.list();
/* 170 */       Ac01 ac01 = ac01Lst.get(0);
/* 171 */       Query ac90Query = session.createQuery("from Ac90 a where a.id.aac001=:aac001 and a.eac054=:eac054");
/* 172 */       ac90Query.setLong("aac001", ac20.getAac001().longValue());
/* 173 */       ac90Query.setString("eac054", "5");
/* 174 */       List<Ac90> ac90Lst = ac90Query.list();
/* 175 */       if (ac90Lst.size() > 0) {
/* 176 */         Ac90 ac90 = ac90Lst.get(0);
/* 177 */         dto.setAac001(ac20.getAac001());
/* 178 */         dto.setAac003(ac01.getAac003());
/* 179 */         dto.setAae135(ac01.getAae135());
/* 180 */         dto.setEac051(ac90.getId().getEac051());
/* 181 */         lst.add(dto);
/*     */       } 
/*     */     } 
/* 184 */     return lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CardRegDTO getCardNum(Long aac001) throws AppException {
/* 193 */     CardRegDTO dto = new CardRegDTO();
/* 194 */     dto.setEac055("1");
/* 195 */     dto.setAac001(aac001);
/* 196 */     dto.setEac051(HBUtil.getSequence("SQ_EAC051"));
/* 197 */     dto.setEac054("0");
/* 198 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CardRegDTO> getNewCardAndPersonInfo(Long aac001) throws AppException {
/* 208 */     HBSession session = HBUtil.getHBSession();
/* 209 */     Query ac01Query = session.createQuery("from Ac01 a where a.aac001=:aac001");
/* 210 */     ac01Query.setLong("aac001", aac001.longValue());
/* 211 */     List<Ac01> ac01Lst = ac01Query.list();
/* 212 */     List<CardRegDTO> lst = new ArrayList<CardRegDTO>();
/* 213 */     if (ac01Lst.size() <= 0) {
/* 214 */       throw new AppException("浜哄憳淇℃伅涓嶅瓨鍦?);
/*     */     }
/* 216 */     Ac01 ac01 = ac01Lst.get(0);
/* 217 */     CardRegDTO dto = new CardRegDTO();
/* 218 */     dto.setAac001(aac001);
/* 219 */     dto.setAac003(ac01.getAac003());
/* 220 */     dto.setAac004(ac01.getAac004());
/* 221 */     dto.setAac006(ac01.getAac006());
/* 222 */     dto.setAae135(ac01.getAae135());
/* 223 */     dto.setAae005(ac01.getAae005());
/* 224 */     dto.setAae006(ac01.getAae006());
/* 225 */     Query ac10Query = session.createQuery("from Ac10 a where a.aac001=:aac001");
/* 226 */     ac10Query.setLong("aac001", aac001.longValue());
/* 227 */     List<Ac10> ac10List = ac10Query.list();
/* 228 */     if (ac10List.size() > 0) {
/* 229 */       for (int i = 0; i < ac10List.size(); i++) {
/* 230 */         if (((Ac10)ac10List.get(i)).getAac155().equalsIgnoreCase("EAC114")) {
/* 231 */           dto.setAac156(((Ac10)ac10List.get(i)).getAac156());
/*     */         }
/*     */       } 
/*     */     }
/* 235 */     Query ac90Query = session.createQuery("from Ac90 a where a.id.aac001=:aac001 and (a.eac054='0' or a.eac054='1')");
/* 236 */     ac90Query.setLong("aac001", aac001.longValue());
/* 237 */     List<Ac90> ac90Lst = ac90Query.list();
/* 238 */     if (ac90Lst.size() <= 0) {
/* 239 */       throw new AppException("鏃犳柊鍔炲崱淇℃伅");
/*     */     }
/* 241 */     Ac90 ac90 = ac90Lst.get(0);
/*     */     
/* 243 */     Query ac93Query = session.createQuery("from Ac93 a where a.aac001=:aac001 and a.aaz308=(select max(b.aaz308) from Ac93 b where b.aac001=:aac001)");
/*     */     
/* 245 */     ac93Query.setLong("aac001", aac001.longValue());
/* 246 */     Ac93 ac93 = (Ac93)ac93Query.uniqueResult();
/* 247 */     dto.setEac051(ac90.getId().getEac051());
/* 248 */     String eac109 = HBUtil.getSequence("SQ_EAC109");
/* 249 */     dto.setEac109(Long.valueOf(eac109));
/* 250 */     dto.setEac054(ac90.getEac054());
/* 251 */     if (ac93 != null) {
/* 252 */       dto.setEac057(ac93.getEac057());
/* 253 */       dto.setEac056(ac93.getEac056());
/*     */     } 
/* 255 */     lst.add(dto);
/* 256 */     return lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CardRegDTO> getNewCardInfoByAaz001(Long aaz001) throws AppException {
/* 266 */     HBSession session = HBUtil.getHBSession();
/* 267 */     Query ac20Query = session.createQuery("from Ac20  a where a.aaz001=:aaz001 and a.aae140=:aae140 and a.aac031='1'");
/* 268 */     ac20Query.setLong("aaz001", aaz001.longValue());
/* 269 */     ac20Query.setString("aae140", "20");
/* 270 */     List<Ac20> ac20Lst = ac20Query.list();
/* 271 */     if (ac20Lst.size() <= 0) {
/* 272 */       throw new AppException("璇ュ崟浣嶆棤浜哄憳淇℃伅");
/*     */     }
/* 274 */     String eac109 = HBUtil.getSequence("SQ_EAC109");
/* 275 */     List<CardRegDTO> lst = new ArrayList<CardRegDTO>();
/* 276 */     for (int i = 0; i < ac20Lst.size(); i++) {
/* 277 */       CardRegDTO dto = new CardRegDTO();
/* 278 */       Ac20 ac20 = ac20Lst.get(i);
/* 279 */       Query ac01Query = session.createQuery("from Ac01 a where a.aac001=:aac001");
/* 280 */       ac01Query.setLong("aac001", ac20.getAac001().longValue());
/* 281 */       List<Ac01> ac01Lst = ac01Query.list();
/* 282 */       if (ac01Lst.size() > 0) {
/* 283 */         Ac01 ac01 = ac01Lst.get(0);
/* 284 */         Query ac10Query = session.createQuery("from Ac10 a where a.aac001=:aac001");
/* 285 */         ac10Query.setLong("aac001", ac20.getAac001().longValue());
/* 286 */         List<Ac10> ac10List = ac10Query.list();
/* 287 */         if (ac10List.size() > 0) {
/* 288 */           for (int j = 0; j < ac10List.size(); j++) {
/* 289 */             if (((Ac10)ac10List.get(j)).getAac155().equalsIgnoreCase("EAC114")) {
/* 290 */               dto.setAac156(((Ac10)ac10List.get(j)).getAac156());
/*     */             }
/*     */           } 
/*     */         }
/* 294 */         Query ac90Query = session.createQuery("from Ac90 a where a.id.aac001=:aac001 and (a.eac054='0' or a.eac054='1')");
/* 295 */         ac90Query.setLong("aac001", ac20.getAac001().longValue());
/*     */         
/* 297 */         List<Ac90> ac90Lst = ac90Query.list();
/* 298 */         if (ac90Lst.size() > 0) {
/* 299 */           Ac90 ac90 = ac90Lst.get(0);
/* 300 */           Query ac93Query = session.createQuery("from Ac93 a where a.aac001=:aac001 and a.aaz308=(select max(b.aaz308) from Ac93 b where b.aac001=:aac001)");
/*     */           
/* 302 */           ac93Query.setLong("aac001", ac20.getAac001().longValue());
/* 303 */           Ac93 ac93 = (Ac93)ac93Query.uniqueResult();
/* 304 */           dto.setAac001(ac20.getAac001());
/* 305 */           dto.setAac003(ac01.getAac003());
/* 306 */           dto.setAac004(ac01.getAac004());
/* 307 */           dto.setAac006(ac01.getAac006());
/* 308 */           dto.setAae135(ac01.getAae135());
/* 309 */           dto.setEac051(ac90.getId().getEac051());
/* 310 */           dto.setAae005(ac01.getAae005());
/* 311 */           dto.setAae006(ac01.getAae006());
/* 312 */           dto.setEac109(Long.valueOf(eac109));
/* 313 */           dto.setEac054(ac90.getEac054());
/* 314 */           if (ac93 != null) {
/* 315 */             dto.setEac057(ac93.getEac057());
/* 316 */             dto.setEac056(ac93.getEac056());
/*     */           } 
/* 318 */           lst.add(dto);
/*     */         } 
/*     */       } 
/*     */     } 
/* 322 */     return lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CardRegDTO> getNewCardInfo() throws AppException {
/* 332 */     HBSession sess = HBUtil.getHBSession();
/* 333 */     Query ac90Query = sess.createQuery("from Ac90 a where (a.eac054='0' or a.eac054='1')");
/*     */     
/* 335 */     List<Ac90> ac90Lst = ac90Query.list();
/* 336 */     String eac109 = HBUtil.getSequence("SQ_EAC109");
/* 337 */     List<CardRegDTO> lst = new ArrayList<CardRegDTO>();
/* 338 */     for (int i = 0; i < ac90Lst.size(); i++) {
/* 339 */       CardRegDTO dto = new CardRegDTO();
/* 340 */       Ac90 ac90 = ac90Lst.get(i);
/* 341 */       dto.setAac001(ac90.getId().getAac001());
/* 342 */       Query ac01Query = sess.createQuery("from Ac01 a where a.aac001=:aac001");
/* 343 */       ac01Query.setLong("aac001", ac90.getId().getAac001().longValue());
/* 344 */       Ac01 ac01 = (Ac01)ac01Query.uniqueResult();
/* 345 */       if (ac01 != null) {
/*     */ 
/*     */         
/* 348 */         Query ac10Query = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/* 349 */         ac10Query.setLong("aac001", ac90.getId().getAac001().longValue());
/* 350 */         List<Ac10> ac10List = ac10Query.list();
/* 351 */         if (ac10List.size() > 0) {
/* 352 */           for (int j = 0; j < ac10List.size(); j++) {
/* 353 */             if (((Ac10)ac10List.get(j)).getAac155().equalsIgnoreCase("EAC114")) {
/* 354 */               dto.setAac156(((Ac10)ac10List.get(j)).getAac156());
/*     */               break;
/*     */             } 
/*     */           } 
/*     */         }
/* 359 */         dto.setAac003(ac01.getAac003());
/* 360 */         dto.setAac004(ac01.getAac004());
/* 361 */         dto.setAac006(ac01.getAac006());
/* 362 */         dto.setAae135(ac01.getAae135());
/* 363 */         dto.setEac051(ac90.getId().getEac051());
/* 364 */         dto.setAae005(ac01.getAae005());
/* 365 */         dto.setAae006(ac01.getAae006());
/* 366 */         dto.setEac109(Long.valueOf(eac109));
/* 367 */         lst.add(dto);
/*     */       } 
/* 369 */     }  return lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CardRegDTO> getNeedRepairCardInfo() throws AppException {
/* 379 */     HBSession sess = HBUtil.getHBSession();
/* 380 */     Query ac90Query = sess.createQuery("from Ac90 a where  a.eac054='1'");
/*     */     
/* 382 */     List<Ac90> ac90Lst = ac90Query.list();
/* 383 */     String eac109 = HBUtil.getSequence("SQ_EAC109");
/* 384 */     List<CardRegDTO> lst = new ArrayList<CardRegDTO>();
/* 385 */     for (int i = 0; i < ac90Lst.size(); i++) {
/* 386 */       CardRegDTO dto = new CardRegDTO();
/* 387 */       Ac90 ac90 = ac90Lst.get(i);
/* 388 */       dto.setAac001(ac90.getId().getAac001());
/* 389 */       Query ac01Query = sess.createQuery("from Ac01 a where a.aac001=:aac001");
/* 390 */       ac01Query.setLong("aac001", ac90.getId().getAac001().longValue());
/* 391 */       Ac01 ac01 = (Ac01)ac01Query.uniqueResult();
/* 392 */       if (ac01 != null) {
/*     */ 
/*     */         
/* 395 */         Query ac10Query = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/* 396 */         ac10Query.setLong("aac001", ac90.getId().getAac001().longValue());
/* 397 */         List<Ac10> ac10List = ac10Query.list();
/* 398 */         if (ac10List.size() > 0) {
/* 399 */           for (int j = 0; j < ac10List.size(); j++) {
/* 400 */             if (((Ac10)ac10List.get(j)).getAac155().equalsIgnoreCase("EAC114")) {
/* 401 */               dto.setAac156(((Ac10)ac10List.get(j)).getAac156());
/*     */               break;
/*     */             } 
/*     */           } 
/*     */         }
/* 406 */         Query ac93Query = sess.createQuery("from Ac93 a where a.aac001=:aac001 and a.aaz308=(select max(b.aaz308) from Ac93 b where b.aac001=:aac001)");
/*     */         
/* 408 */         ac93Query.setLong("aac001", ac01.getAac001().longValue());
/* 409 */         Ac93 ac93 = (Ac93)ac93Query.uniqueResult();
/* 410 */         dto.setAac003(ac01.getAac003());
/* 411 */         dto.setAac004(ac01.getAac004());
/* 412 */         dto.setAac006(ac01.getAac006());
/* 413 */         dto.setAae135(ac01.getAae135());
/* 414 */         dto.setEac051(ac90.getId().getEac051());
/* 415 */         dto.setAae005(ac01.getAae005());
/* 416 */         dto.setAae006(ac01.getAae006());
/* 417 */         dto.setEac109(Long.valueOf(eac109));
/* 418 */         dto.setEac054(ac90.getEac054());
/* 419 */         if (ac93 != null) {
/* 420 */           dto.setEac057(ac93.getEac057());
/* 421 */           dto.setEac056(ac93.getEac056());
/*     */         } 
/* 423 */         lst.add(dto);
/*     */       } 
/* 425 */     }  return lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CardInfoDTO repairCardInfo(Long aac001) throws AppException {
/* 436 */     HBSession session = HBUtil.getHBSession();
/* 437 */     Query ac90_query = session.createQuery("from Ac90 a where a.id.aac001=:aac001 and a.eac054=:eac054");
/* 438 */     ac90_query.setLong("aac001", aac001.longValue());
/* 439 */     ac90_query.setString("eac054", "1");
/* 440 */     List<Ac90> ac90list = ac90_query.list();
/* 441 */     if (ac90list.size() >= 1) {
/* 442 */       throw new AppException("璇ヤ汉鍛樺凡鍋氳繃琛ュ崱鐧昏");
/*     */     }
/* 444 */     Query ac90query1 = session.createQuery("from Ac90 a where a.id.aac001=:aac001 and a.eac055='2' and a.eac054 not in('3','4')");
/* 445 */     ac90query1.setLong("aac001", aac001.longValue());
/* 446 */     List<Ac90> ac90list1 = ac90query1.list();
/* 447 */     if (ac90list1.size() > 0) {
/* 448 */       throw new AppException("璇ヤ汉鍛樹笉鑳借繘琛岃ˉ鍔炵ぞ淇濆崱");
/*     */     }
/* 450 */     Query ac90Query = session.createQuery("from Ac90 a where  a.id.aac001=:aac001 and a.eac054 in('3','4')  and a.id.eac051=(select max(b.id.eac051) from Ac90 b where b.id.aac001=" + aac001 + ")");
/* 451 */     ac90Query.setLong("aac001", aac001.longValue());
/* 452 */     List<Ac90> ac90List = ac90Query.list();
/* 453 */     CardInfoDTO dto = new CardInfoDTO();
/* 454 */     if (ac90List.size() <= 0) {
/* 455 */       throw new AppException("褰撳墠鍗＄姸鎬佷笉鍏佽鍋氳ˉ鍗′笟鍔?);
/*     */     }
/* 457 */     Ac90 ac90 = ac90List.get(0);
/* 458 */     dto.setEac051(ac90.getId().getEac051());
/* 459 */     dto.setEac055(ac90.getEac055());
/* 460 */     dto.setEac054(ac90.getEac054());
/*     */     
/* 462 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(CardInfoDTO dto) throws AppException {
/* 470 */     HBSession session = HBUtil.getHBSession();
/* 471 */     Ac90 ac90 = new Ac90();
/* 472 */     Ac90Id ac90id = new Ac90Id();
/* 473 */     ac90id.setAac001(dto.getAac001());
/*     */     
/* 475 */     ac90id.setEac051(getSocietyCardId());
/*     */ 
/*     */ 
/*     */     
/* 479 */     ac90.setEac054("1");
/* 480 */     ac90.setEac055("2");
/* 481 */     ac90.setId(ac90id);
/* 482 */     session.save(ac90);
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
/*     */   public List<CardRegDTO> getCardInfoByEac109(Long eac109) throws AppException {
/* 501 */     HBSession session = HBUtil.getHBSession();
/* 502 */     List<CardRegDTO> cardLst = new ArrayList<CardRegDTO>();
/* 503 */     Query ac96Query = session.createQuery("from Ac96 a where a.eac109=:eac109");
/* 504 */     ac96Query.setLong("eac109", eac109.longValue());
/* 505 */     List<Ac96> ac96List = ac96Query.list();
/* 506 */     for (int i = 0; i < ac96List.size(); i++) {
/* 507 */       Ac96 ac96 = ac96List.get(i);
/* 508 */       Query ac95Query = session.createQuery("from Ac95 a where a.aaz308=:aaz308");
/* 509 */       ac95Query.setLong("aaz308", ac96.getAaz308().longValue());
/* 510 */       List<Ac95> ac95Lst = ac95Query.list();
/* 511 */       for (int j = 0; j < ac95Lst.size(); j++) {
/* 512 */         Ac95 ac95 = ac95Lst.get(j);
/* 513 */         CardRegDTO dto = new CardRegDTO();
/* 514 */         Query ac01Query = session.createQuery("select a.aac001,a.aae135,a.aac003 from Ac01 a,Ac90 b where a.aac001=b.id.aac001 and b.id.eac051=:eac051 and b.eac054='5'");
/* 515 */         ac01Query.setString("eac051", ac95.getEac051());
/* 516 */         Iterator<?> iterator = ac01Query.iterate();
/* 517 */         if (iterator.hasNext()) {
/* 518 */           Object[] obj = (Object[])iterator.next();
/* 519 */           dto.setAac001((Long)obj[0]);
/* 520 */           dto.setAac003((String)obj[2]);
/* 521 */           dto.setAae135((String)obj[1]);
/* 522 */           dto.setEac051(ac95.getEac051());
/* 523 */           cardLst.add(dto);
/*     */         } 
/*     */       } 
/*     */     } 
/* 527 */     return cardLst;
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
/*     */   public CardRegDTO getCardInfoByAac001(Long aac001) throws AppException {
/* 539 */     HBSession sess = HBUtil.getHBSession();
/* 540 */     Query query_ac90 = sess
/* 541 */       .createQuery("from Ac90 a where a.id.aac001=:aac001 and a.id.eac051=(select max(b.id.eac051) from Ac90 b where b.id.aac001=:aac001)");
/*     */     
/* 543 */     query_ac90.setLong("aac001", aac001.longValue());
/* 544 */     List<Ac90> ac90Lst = query_ac90.list();
/* 545 */     CardRegDTO dto = null;
/* 546 */     if (ac90Lst.size() > 0) {
/* 547 */       Ac90 ac90 = ac90Lst.get(0);
/* 548 */       dto = new CardRegDTO();
/* 549 */       CopyIgnoreProperty.copy(ac90, dto);
/* 550 */       CopyIgnoreProperty.copy(ac90.getId(), dto);
/*     */     } 
/* 552 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkSocietyCardIdState() throws AppException {
/* 562 */     HBSession sess = HBUtil.getHBSession();
/* 563 */     Query query = sess
/* 564 */       .createQuery("from Aa02 a where a.eaa022='80'");
/* 565 */     Aa02 aa02 = (Aa02)query.uniqueResult();
/* 566 */     if (aa02 != null) {
/* 567 */       if (aa02.getEaa023().doubleValue() == 0.0D) {
/* 568 */         return Boolean.valueOf(false);
/*     */       }
/* 570 */       return Boolean.valueOf(true);
/*     */     } 
/* 572 */     return Boolean.valueOf(false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSocietyCardId() throws AppException {
/* 583 */     String xxx = HBUtil.getSequence("SQ_SOCIETYCARDID");
/* 584 */     String cardID = Integer.toHexString(Integer.parseInt(xxx)).toUpperCase();
/* 585 */     int length = cardID.length();
/* 586 */     for (int i = 0; i < 7 - length; i++) {
/* 587 */       cardID = "0" + cardID;
/*     */     }
/* 589 */     String carId = "C" + cardID;
/* 590 */     return String.valueOf(carId) + calCardNo(carId);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String calCardNo(String cardId) throws AppException {
/*     */     long l1;
/* 600 */     String CalCardNo = null;
/* 601 */     String strTmp = null;
/* 602 */     long TempNoAll = 0L;
/* 603 */     long TempNo = 0L;
/* 604 */     long iTmp = 0L;
/* 605 */     if (cardId.length() != 8) {
/* 606 */       CalCardNo = "";
/*     */     }
/* 608 */     long[] w = new long[8];
/* 609 */     w[0] = 3L; w[1] = 7L; w[2] = 9L; w[3] = 10L; w[4] = 5L; w[5] = 8L; w[6] = 4L; w[7] = 2L;
/*     */     
/* 611 */     long[] c = new long[8]; int i;
/* 612 */     for (i = 0; i < 8; i++) {
/* 613 */       strTmp = cardId.substring(i, i + 1).toUpperCase();
/* 614 */       Character a = new Character(strTmp.charAt(0));
/* 615 */       Character a2 = new Character("F".charAt(0));
/* 616 */       if (a.hashCode() > a2.hashCode()) {
/* 617 */         iTmp = (15 + a.hashCode() - a2.hashCode());
/* 618 */         c[i] = iTmp;
/*     */       } else {
/* 620 */         c[i] = Integer.parseInt(strTmp, 16);
/*     */       } 
/*     */     } 
/*     */     
/* 624 */     for (i = 0; i < 8; i++) {
/* 625 */       TempNoAll += c[i] * w[i];
/*     */     }
/*     */     
/* 628 */     TempNo = 11L - TempNoAll % 11L;
/*     */     
/* 630 */     if (TempNo == 10L) {
/* 631 */       CalCardNo = "X";
/* 632 */     } else if (TempNo == 11L) {
/* 633 */       CalCardNo = "0";
/*     */     } else {
/* 635 */       l1 = TempNo;
/*     */     } 
/*     */     
/* 638 */     return l1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CardRegDTO> getPersonCardForMadeInfo(Long aac001) throws AppException {
/* 648 */     HBSession session = HBUtil.getHBSession();
/* 649 */     CommonQueryBS query = new CommonQueryBS();
/* 650 */     query.setConnection(session.connection());
/* 651 */     String sql = null;
/* 652 */     sql = "Select Distinct a.eac001,a.aac001,a.aac003,a.aac004,a.aae135,a.eac001,c.eab001,d.aae044,e.eac051 From ac01 a , ac20 b, ab01 c, ae10 d, ac90 e Where a.aac001=e.aac001 And b.aac001=e.aac001 And c.aaz001=b.aaz001 And d.aaz001=c.aaz001 And e.aac001=" + 
/* 653 */       aac001 + " And e.eac054 In('0','1') and exists (select 1 from xx_czrkxp t where t.czrkgmsfhm=a.aae135) ";
/* 654 */     query.setQuerySQL(sql);
/* 655 */     Vector<?> vector = query.query();
/* 656 */     Iterator<?> iterator = vector.iterator();
/* 657 */     List<CardRegDTO> list = new LinkedList<CardRegDTO>();
/* 658 */     if (iterator.hasNext()) {
/* 659 */       CardRegDTO dto = new CardRegDTO();
/* 660 */       HashMap tmp = (HashMap)iterator.next();
/* 661 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 662 */       list.add(dto);
/*     */     } 
/* 664 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CardRegDTO> getOrgPersonCardForMadeInfo(Long aaz001) throws AppException {
/* 674 */     HBSession session = HBUtil.getHBSession();
/* 675 */     CommonQueryBS query = new CommonQueryBS();
/* 676 */     query.setConnection(session.connection());
/* 677 */     String sql = null;
/* 678 */     sql = "Select d.Eac001,d.aac001,d.Aae135,d.Aac003,d.Aac004,e.Eac051,(Select Eab001 From Ab01 Where Aaz001 =" + aaz001 + ") Eab001," + 
/* 679 */       "(Select Aae044 From Ae10 Where Aaz001 =" + aaz001 + ") Aae044 From (Select /*+rule*/ Distinct b.Aac001 From Ac20 a, Ac01 b, Ac02 c " + 
/* 680 */       "Where a.Aac001 = b.Aac001 And a.Aaz159 = c.Aaz159 And a.Aaz001 =" + aaz001 + " And (c.Eac070 = '0' Or c.Eac070 Is Null) And c.Aac008 = '1' And c.Aae140 In ('10', '20', '11')" + 
/* 681 */       " And a.Aac031 = '1') a,Ac01 d,Ac90 e Where a.Aac001 = d.Aac001 And e.Aac001 = a.Aac001 And e.eac054 In('0','1') and exists (select 1 from xx_czrkxp t where t.czrkgmsfhm=d.aae135)";
/* 682 */     query.setQuerySQL(sql);
/* 683 */     Vector<?> vector = query.query();
/* 684 */     Iterator<?> iterator = vector.iterator();
/* 685 */     List<CardRegDTO> list = new LinkedList<CardRegDTO>();
/* 686 */     if (iterator.hasNext()) {
/* 687 */       while (iterator.hasNext()) {
/* 688 */         CardRegDTO dto = new CardRegDTO();
/* 689 */         HashMap tmp = (HashMap)iterator.next();
/* 690 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 691 */         list.add(dto);
/*     */       } 
/*     */     }
/* 694 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CardRegDTO> getPersonCardInfoForSend(Long aac001) throws AppException {
/* 704 */     HBSession session = HBUtil.getHBSession();
/* 705 */     CommonQueryBS query = new CommonQueryBS();
/* 706 */     query.setConnection(session.connection());
/* 707 */     String sql = null;
/* 708 */     sql = "Select b.aae135,b.aac001,b.aac003,b.eac001,b.aac004,a.eac051,c.eac115,c.eac116 From ac90 a,ac01 b,acc1 c Where a.aac001=b.aac001 And a.eac051=c.eac051 And a.eac055='2' And a.eac054='5' And a.aac001=" + 
/* 709 */       aac001;
/* 710 */     query.setQuerySQL(sql);
/* 711 */     Vector<?> vector = query.query();
/* 712 */     Iterator<?> iterator = vector.iterator();
/* 713 */     List<CardRegDTO> list = new LinkedList<CardRegDTO>();
/* 714 */     if (iterator.hasNext()) {
/* 715 */       while (iterator.hasNext()) {
/* 716 */         CardRegDTO dto = new CardRegDTO();
/* 717 */         HashMap tmp = (HashMap)iterator.next();
/* 718 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 719 */         list.add(dto);
/*     */       } 
/*     */     }
/* 722 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CardRegDTO> getOrgPersonCardInfoForSend(String eab001) throws AppException {
/* 732 */     HBSession session = HBUtil.getHBSession();
/* 733 */     CommonQueryBS query = new CommonQueryBS();
/* 734 */     query.setConnection(session.connection());
/* 735 */     String sql = null;
/* 736 */     sql = "Select a.Aac001, a.Aae135, a.Aac003, a.Aac004, a.Eac051, b.Eac001 From Acc1 a, Ac01 b Where Eab001 = '" + eab001 + "'" + 
/* 737 */       " And a.Aac001 = b.Aac001 And a.eac052='1'";
/* 738 */     query.setQuerySQL(sql);
/* 739 */     Vector<?> vector = query.query();
/* 740 */     Iterator<?> iterator = vector.iterator();
/* 741 */     List<CardRegDTO> list = new LinkedList<CardRegDTO>();
/* 742 */     if (iterator.hasNext()) {
/* 743 */       while (iterator.hasNext()) {
/* 744 */         CardRegDTO dto = new CardRegDTO();
/* 745 */         HashMap tmp = (HashMap)iterator.next();
/* 746 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 747 */         list.add(dto);
/*     */       } 
/*     */     }
/* 750 */     return list;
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
/*     */   public List<CardDTO> querySendCardInfo(String eab001, String aae135, String eaz117, String eac113, String eac116, String eaz044) throws AppException {
/* 767 */     HBSession session = HBUtil.getHBSession();
/* 768 */     CommonQueryBS query = new CommonQueryBS();
/* 769 */     query.setConnection(session.connection());
/* 770 */     List<CardDTO> list = new ArrayList<CardDTO>();
/* 771 */     String sql = " select Distinct b.aae135,b.aac003,b.aac004,a.eac051,a.eac116,a.eac115,a.eaz117,a.eaz044,a.eaz045 from acc2 a, ac01 b Where a.aac001=b.aac001 ";
/*     */     
/* 773 */     if (eab001 != null && !eab001.equalsIgnoreCase("")) {
/* 774 */       sql = String.valueOf(sql) + " and a.eab001='" + eab001 + "'";
/*     */     }
/* 776 */     if (aae135 != null && !aae135.equalsIgnoreCase("")) {
/* 777 */       sql = String.valueOf(sql) + " and b.aae135='" + aae135 + "'";
/*     */     }
/* 779 */     if (eac116 != null && !eac116.equalsIgnoreCase("")) {
/* 780 */       sql = String.valueOf(sql) + " and a.eac116='" + eac116 + "'";
/*     */     }
/* 782 */     if (eac113 != null && !eac113.equalsIgnoreCase("")) {
/* 783 */       sql = String.valueOf(sql) + " and a.eac113='" + eac113 + "'";
/*     */     }
/* 785 */     if (eaz117 != null && !eaz117.equalsIgnoreCase("")) {
/* 786 */       sql = String.valueOf(sql) + " and a.eaz117='" + eaz117 + "'";
/*     */     }
/* 788 */     if (eaz044 != null && !eaz044.equalsIgnoreCase("")) {
/* 789 */       sql = String.valueOf(sql) + " and a.eaz044='" + eaz044 + "'";
/*     */     }
/* 791 */     query.setQuerySQL(sql);
/* 792 */     Vector<?> vector = query.query();
/* 793 */     Iterator<?> iterator = vector.iterator();
/* 794 */     if (iterator.hasNext()) {
/* 795 */       while (iterator.hasNext()) {
/* 796 */         CardDTO dto = new CardDTO();
/* 797 */         HashMap tmp = (HashMap)iterator.next();
/* 798 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 799 */         list.add(dto);
/*     */       } 
/*     */     }
/* 802 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CardRegDTO getReceiveCardInfo(Long aac001) throws AppException {
/* 813 */     HBSession session = HBUtil.getHBSession();
/* 814 */     Query query = session.createQuery("from Acc2 a where a.aac001=:aac001 order by a.eaz116 desc");
/* 815 */     query.setLong("aac001", aac001.longValue());
/* 816 */     List<Acc2> acc2Lst = query.list();
/* 817 */     CardRegDTO dto = null;
/* 818 */     if (acc2Lst.size() > 0) {
/* 819 */       Acc2 acc2 = acc2Lst.get(0);
/* 820 */       dto = new CardRegDTO();
/* 821 */       if (acc2.getEaz044() != null && !"".equalsIgnoreCase(acc2.getEaz044())) {
/* 822 */         dto.setEaz044(acc2.getEaz044());
/*     */       } else {
/* 824 */         dto.setEaz044("鏃?);
/*     */       } 
/* 826 */       if (acc2.getAae036() != null) {
/* 827 */         dto.setReceivetime(DateUtil.dateToString(acc2.getAae036(), "yyyy-MM-dd"));
/*     */       } else {
/* 829 */         dto.setReceivetime("鏃?);
/*     */       } 
/* 831 */       if (acc2.getEac051() != null && !"".equalsIgnoreCase(acc2.getEac051())) {
/* 832 */         dto.setEac051(acc2.getEac051());
/*     */       } else {
/* 834 */         dto.setEac051("鏃?);
/*     */       } 
/* 836 */       dto.setEac051(acc2.getEac051());
/*     */     } else {
/* 838 */       dto = new CardRegDTO();
/* 839 */       dto.setEaz044("鏃?);
/* 840 */       dto.setReceivetime("鏃?);
/* 841 */       dto.setEac051("鏃?);
/*     */     } 
/*     */     
/* 844 */     query = session.createQuery("from Ac90 a where a.id.aac001=:aac001 and a.eac055='2' order by a.id.eac051 desc");
/* 845 */     query.setLong("aac001", aac001.longValue());
/* 846 */     List<Ac90> ac90Lst = query.list();
/* 847 */     if (ac90Lst.size() > 0) {
/* 848 */       Ac90 ac90 = ac90Lst.get(0);
/* 849 */       dto.setEac054(CodeManager.getValueByCode("EAC054", ac90.getEac054()));
/* 850 */       dto.setEac051(ac90.getId().getEac051());
/*     */     } else {
/* 852 */       dto.setEac054("鏃?);
/*     */     } 
/* 854 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void producecard() throws AppException {
/* 862 */     HBSession session = HBUtil.getHBSession();
/* 863 */     CommonQueryBS query = new CommonQueryBS();
/* 864 */     query.setConnection(session.connection());
/* 865 */     String sql = "select distinct a.aac001 from Ac02 a,Ac20 b where a.aaz159=b.aaz159 and a.aac008='1' and a.aae140 in ('10','11','20') and b.aac031 in ('1','4') and not exists (select 1 from Ac90 c where c.aac001=a.aac001 and c.eac055='2')";
/*     */     
/* 867 */     query.setQuerySQL(sql);
/* 868 */     Vector<?> vector = query.query();
/* 869 */     Iterator<?> iterator = vector.iterator();
/* 870 */     if (iterator.hasNext())
/* 871 */       while (iterator.hasNext()) {
/* 872 */         HashMap tmp = (HashMap)iterator.next();
/* 873 */         Long aac001 = Long.valueOf(tmp.get("aac001").toString());
/* 874 */         Ac90 ac90 = new Ac90();
/* 875 */         Ac90Id ac90id = new Ac90Id();
/* 876 */         ac90id.setAac001(aac001);
/* 877 */         ac90id.setEac051(getSocietyCardId());
/* 878 */         ac90.setEac054("0");
/* 879 */         ac90.setEac055("2");
/* 880 */         ac90.setId(ac90id);
/* 881 */         session.save(ac90);
/*     */       }  
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\cardmgmt\bs\CardInfoBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
