/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.YWSL;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kc54;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kc55;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.CardReadAcceptDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.math.BigDecimal;
/*     */ import java.util.Calendar;
/*     */ import java.util.Date;
/*     */ import java.util.List;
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
/*     */ public class CardReadAcceptBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private List<CardReadAcceptDTO> ywsllist;
/*     */   
/*     */   public List<CardReadAcceptDTO> queryCardInfo(CardReadAcceptDTO cradto) throws AppException {
/*  39 */     HBSession sess = HBUtil.getHBSession();
/*  40 */     StringBuffer sql = new StringBuffer();
/*  41 */     sql.append(" select a.eac001,y.aae030,y.aae031,y.ake013,y.aae044,a.aac003,a.aae135,a.aac004, to_char(y.aae014,'yyyy-mm-dd hh24:mi:ss'),y.aae013,y.eke058,y.aae610,y.aae145,k.aae008,k.eaz049,y.eaz050,k.aae009,k.aae010,y.aae005,y.ekz001,y.aae600,y.aae602,y.aae604,y.aae607,y.aae606,decode((select 1 from ywsl aaa where aaa.aae610 in ( select aa.aae610 from ywsltokci5 aa where aa.aae610 = y.aae610) and rownum =1),'1','宸蹭娇鐢?,'鏈娇鐢?)  from ac01 a,YWSL y left join Kc54 k on (k.aae145 in ('11','51') and k.aae100='1' and y.aac001=k.aac001 and y.eaz050=nvl(k.eaz050,'2'))  where a.aac001=y.aac001 and y.aae100='1'  ");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  47 */     if (!cradto.getAac001().equals("") && cradto.getAac001() != null && cradto.getAac001().longValue() != 0L) {
/*  48 */       sql.append(" and y.aac001= " + cradto.getAac001());
/*     */     }
/*     */     
/*  51 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  52 */     List<CardReadAcceptDTO> queryList = sQLQuery.list();
/*     */ 
/*     */ 
/*     */     
/*  56 */     return queryList;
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
/*     */   public CardReadAcceptDTO saveCardInfo(CardReadAcceptDTO cradto) throws AppException {
/*  69 */     HBSession sess = HBUtil.getHBSession();
/*  70 */     CardReadAcceptDTO result = new CardReadAcceptDTO();
/*  71 */     BigDecimal aaz159 = null;
/*  72 */     BigDecimal straaz001 = null;
/*  73 */     String straab004 = "";
/*  74 */     String str = "";
/*  75 */     str = String.valueOf(str) + " select aaz159,aac001 from v_Ac02 where aac001=" + cradto.getAac001() + " and aae140=20 and substr(Aae030, 1, 6) <=to_char(sysdate,'yyyymmdd') " + 
/*  76 */       " And to_char(sysdate,'yyyymmdd')<= substr(nvl(Aae031, 99999999),1,6) and rownum=1";
/*  77 */     List<Object[]> list = sess.createSQLQuery(str).list();
/*  78 */     if (!list.isEmpty() && list.size() > 0) {
/*     */ 
/*     */       
/*  81 */       Object[] obj = list.get(0);
/*  82 */       aaz159 = (BigDecimal)obj[0];
/*     */     } 
/*     */     
/*  85 */     String aaz001 = "";
/*  86 */     aaz001 = String.valueOf(aaz001) + " select aaz001,aac001 " + 
/*  87 */       " from (select aaz001,aac001 from v_ac20 where aac001 = " + cradto.getAac001() + " and aaz159 =" + aaz159 + " " + 
/*  88 */       "and substr(Aae030, 1, 6) <=to_char(sysdate,'yyyymmdd')" + 
/*  89 */       "And to_char(sysdate,'yyyymmdd') <= substr(nvl(Aae031, 99999999), 1, 6) order by aac031)" + 
/*  90 */       "where rownum = '1' ";
/*  91 */     List<?> l = sess.createSQLQuery(aaz001).list();
/*  92 */     if (!l.isEmpty() && l.size() > 0) {
/*     */ 
/*     */       
/*  95 */       Object[] ob = (Object[])l.get(0);
/*  96 */       straaz001 = (BigDecimal)ob[0];
/*  97 */       String aab004 = "";
/*  98 */       aab004 = "  from Ae10 where aaz001 =" + straaz001;
/*  99 */       Ae10 ae10 = new Ae10();
/* 100 */       ae10 = (Ae10)sess.createQuery(aab004).uniqueResult();
/* 101 */       straab004 = ae10.getAab004();
/*     */     } 
/*     */     
/* 104 */     String ac01 = "";
/* 105 */     ac01 = " from Ac01 where aac001=" + cradto.getAac001();
/* 106 */     Ac01 a = new Ac01();
/* 107 */     a = (Ac01)sess.createQuery(ac01).uniqueResult();
/*     */     
/* 109 */     YWSL y = new YWSL();
/* 110 */     y.setEke058(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKE058"))));
/* 111 */     y.setAac001(cradto.getAac001());
/* 112 */     y.setAae013(cradto.getAae013());
/* 113 */     y.setAke006(cradto.getAke006());
/* 114 */     y.setAke007(cradto.getAke007());
/* 115 */     y.setAke008(cradto.getAke008());
/* 116 */     y.setAae030(cradto.getAae030());
/* 117 */     y.setAae031(cradto.getAae031());
/*     */     
/* 119 */     if (cradto.getAae044() != null) {
/* 120 */       y.setAae044(cradto.getAae044());
/*     */     }
/* 122 */     if (cradto.getAaz107() != null) {
/* 123 */       y.setAaz107(cradto.getAaz107());
/*     */     }
/*     */     
/* 126 */     y.setAkc021(cradto.getAkc021());
/* 127 */     y.setAke013(cradto.getAke013());
/* 128 */     y.setAaz002(cradto.getAaz002());
/* 129 */     y.setAaz308(cradto.getAaz308());
/* 130 */     y.setAka130(cradto.getAka130());
/*     */     
/* 132 */     if (cradto.getAae005() != null) {
/* 133 */       y.setAae005(cradto.getAae005());
/*     */     }
/* 135 */     if (cradto.getEkz001() != null) {
/* 136 */       y.setEkz001(cradto.getEkz001());
/*     */     }
/* 138 */     if (cradto.getAae600() != null) {
/* 139 */       y.setAae600(cradto.getAae600());
/*     */     }
/* 141 */     if (cradto.getAae601() != null) {
/* 142 */       y.setAae601(cradto.getAae601());
/*     */     }
/* 144 */     if (cradto.getAae602() != null) {
/* 145 */       y.setAae602(cradto.getAae602());
/*     */     }
/* 147 */     if (cradto.getAae603() != null) {
/* 148 */       y.setAae603(cradto.getAae603());
/*     */     }
/* 150 */     if (cradto.getAae604() != null) {
/* 151 */       y.setAae604(cradto.getAae604());
/*     */     }
/* 153 */     if (cradto.getAae605() != null) {
/* 154 */       y.setAae605(cradto.getAae605());
/*     */     }
/* 156 */     if (cradto.getAae606() != null) {
/* 157 */       y.setAae606(cradto.getAae606());
/*     */     }
/* 159 */     if (cradto.getAae607() != null) {
/* 160 */       y.setAae607(cradto.getAae607());
/*     */     }
/* 162 */     if (cradto.getAae608() != null) {
/* 163 */       y.setAae608(cradto.getAae608());
/*     */     }
/* 165 */     if (cradto.getAae145() != null) {
/* 166 */       y.setAae145(cradto.getAae145());
/*     */     }
/*     */     
/* 169 */     if (cradto.getEaz050() != null) {
/* 170 */       y.setEaz050(cradto.getEaz050());
/*     */     }
/* 172 */     String aae610 = HBUtil.getSequence("SQ_AAE610");
/* 173 */     Calendar aaaa = Calendar.getInstance();
/*     */ 
/*     */     
/* 176 */     if (!aae610.substring(1, 5).trim().equals(String.valueOf(aaaa.get(1)).trim())) {
/* 177 */       throw new AppException("鍙楃悊缂栧彿2鑷?浣嶄笉绛変簬鏈勾搴︼紝璇烽€氱煡绠＄悊鍛樺鍙楃悊缂栧彿杩涜鍒濆鍖?);
/*     */     }
/* 179 */     y.setAae610(Long.valueOf(aae610));
/*     */     
/* 181 */     y.setAab004(straab004);
/* 182 */     y.setAae016(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 183 */     y.setAae014(DateUtil.getSqlDate(new Date()));
/* 184 */     y.setAae100("1");
/*     */     
/* 186 */     result.setAae610(y.getAae610());
/* 187 */     sess.save(y);
/* 188 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CardReadAcceptDTO saveCardInfo2(CardReadAcceptDTO cradto) throws AppException {
/* 198 */     HBSession sess = HBUtil.getHBSession();
/* 199 */     CardReadAcceptDTO result = new CardReadAcceptDTO();
/* 200 */     BigDecimal aaz159 = null;
/* 201 */     BigDecimal straaz001 = null;
/* 202 */     String straab004 = "";
/* 203 */     String str = "";
/* 204 */     str = String.valueOf(str) + " select aaz159,aac001 from v_Ac02 where aac001=" + cradto.getAac001() + " and aae140=20 and substr(Aae030, 1, 6) <=to_char(sysdate,'yyyymmdd') " + 
/* 205 */       " And to_char(sysdate,'yyyymmdd')<= substr(nvl(Aae031, 99999999),1,6) and rownum=1";
/* 206 */     List<Object[]> list = sess.createSQLQuery(str).list();
/* 207 */     if (!list.isEmpty() && list.size() > 0) {
/*     */ 
/*     */       
/* 210 */       Object[] obj = list.get(0);
/* 211 */       aaz159 = (BigDecimal)obj[0];
/*     */     } 
/*     */     
/* 214 */     String aaz001 = "";
/* 215 */     aaz001 = String.valueOf(aaz001) + " select aaz001,aac001 " + 
/* 216 */       " from (select aaz001,aac001 from v_ac20 where aac001 = " + cradto.getAac001() + " and aaz159 =" + aaz159 + " " + 
/* 217 */       "and substr(Aae030, 1, 6) <=to_char(sysdate,'yyyymmdd')" + 
/* 218 */       "And to_char(sysdate,'yyyymmdd') <= substr(nvl(Aae031, 99999999), 1, 6) order by aac031)" + 
/* 219 */       "where rownum = '1' ";
/* 220 */     List<?> l = sess.createSQLQuery(aaz001).list();
/* 221 */     if (!l.isEmpty() && l.size() > 0) {
/*     */ 
/*     */       
/* 224 */       Object[] ob = (Object[])l.get(0);
/* 225 */       straaz001 = (BigDecimal)ob[0];
/* 226 */       String aab004 = "";
/* 227 */       aab004 = "  from Ae10 where aaz001 =" + straaz001;
/* 228 */       Ae10 ae10 = new Ae10();
/* 229 */       ae10 = (Ae10)sess.createQuery(aab004).uniqueResult();
/* 230 */       straab004 = ae10.getAab004();
/*     */     } 
/*     */     
/* 233 */     String ac01 = "";
/* 234 */     ac01 = " from Ac01 where aac001=" + cradto.getAac001();
/* 235 */     Ac01 a = new Ac01();
/* 236 */     a = (Ac01)sess.createQuery(ac01).uniqueResult();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 241 */     if (cradto.getAae610() == null) {
/* 242 */       throw new AppException("鏂板鐨勮涓嶈鐐瑰嚮鏇存柊");
/*     */     }
/* 244 */     Query queryywsl = sess.createQuery("from YWSL where aae610 = :aae610");
/* 245 */     queryywsl.setLong("aae610", cradto.getAae610().longValue());
/* 246 */     List<YWSL> ywslList = queryywsl.list();
/* 247 */     if (ywslList.size() > 0) {
/* 248 */       YWSL y = ywslList.get(0);
/*     */ 
/*     */ 
/*     */       
/* 252 */       y.setAac001(cradto.getAac001());
/* 253 */       y.setAae013(cradto.getAae013());
/* 254 */       y.setAke006(cradto.getAke006());
/* 255 */       y.setAke007(cradto.getAke007());
/* 256 */       y.setAke008(cradto.getAke008());
/* 257 */       y.setAae030(cradto.getAae030());
/* 258 */       y.setAae031(cradto.getAae031());
/* 259 */       if (cradto.getAae044() != null) {
/* 260 */         y.setAae044(cradto.getAae044());
/*     */       }
/* 262 */       if (cradto.getAaz107() != null) {
/* 263 */         y.setAaz107(cradto.getAaz107());
/*     */       }
/* 265 */       y.setAkc021(cradto.getAkc021());
/* 266 */       y.setAke013(cradto.getAke013());
/*     */ 
/*     */       
/* 269 */       y.setAka130(cradto.getAka130());
/* 270 */       if (cradto.getAae005() != null) {
/* 271 */         y.setAae005(cradto.getAae005());
/*     */       }
/* 273 */       if (cradto.getEkz001() != null) {
/* 274 */         y.setEkz001(cradto.getEkz001());
/*     */       }
/* 276 */       if (cradto.getAae600() != null) {
/* 277 */         y.setAae600(cradto.getAae600());
/*     */       }
/* 279 */       if (cradto.getAae601() != null) {
/* 280 */         y.setAae601(cradto.getAae601());
/*     */       }
/* 282 */       if (cradto.getAae602() != null) {
/* 283 */         y.setAae602(cradto.getAae602());
/*     */       }
/* 285 */       if (cradto.getAae603() != null) {
/* 286 */         y.setAae603(cradto.getAae603());
/*     */       }
/* 288 */       if (cradto.getAae604() != null) {
/* 289 */         y.setAae604(cradto.getAae604());
/*     */       }
/* 291 */       if (cradto.getAae605() != null) {
/* 292 */         y.setAae605(cradto.getAae605());
/*     */       }
/* 294 */       if (cradto.getAae606() != null) {
/* 295 */         y.setAae606(cradto.getAae606());
/*     */       }
/* 297 */       if (cradto.getAae607() != null) {
/* 298 */         y.setAae607(cradto.getAae607());
/*     */       }
/* 300 */       if (cradto.getAae608() != null) {
/* 301 */         y.setAae608(cradto.getAae608());
/*     */       }
/* 303 */       if (cradto.getAae145() != null) {
/* 304 */         y.setAae145(cradto.getAae145());
/*     */       }
/* 306 */       if (cradto.getEaz050() != null) {
/* 307 */         y.setEaz050(cradto.getEaz050());
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 315 */       y.setAab004(straab004);
/* 316 */       y.setAae016(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 317 */       y.setAae014(DateUtil.getSqlDate(new Date()));
/* 318 */       y.setAae100("1");
/* 319 */       result.setAae610(y.getAae610());
/* 320 */       sess.update(y);
/*     */     } 
/*     */ 
/*     */     
/* 324 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveKc55(CardReadAcceptDTO dto) throws AppException {
/* 331 */     HBSession sess = HBUtil.getHBSession();
/* 332 */     Query query = sess.createQuery("from Kc55 where aac001=:aac001");
/* 333 */     query.setLong("aac001", dto.getAac001().longValue());
/* 334 */     List<Kc55> listKc55 = query.list();
/* 335 */     if (listKc55.size() > 0) {
/* 336 */       if (dto.getEac101() != null && !"".equals(dto.getEac101())) {
/* 337 */         if (((Kc55)listKc55.get(0)).getEac101() == null || "".equals(((Kc55)listKc55.get(0)).getEac101())) {
/* 338 */           ((Kc55)listKc55.get(0)).setEac101(dto.getEac101());
/* 339 */         } else if (!((Kc55)listKc55.get(0)).getEac101().equals(dto.getEac101())) {
/* 340 */           ((Kc55)listKc55.get(0)).setEac101(dto.getEac101());
/*     */         } 
/*     */       }
/* 343 */       if (dto.getAae0142() != null && !"".equals(dto.getAae0142())) {
/* 344 */         if (((Kc55)listKc55.get(0)).getAae014() == null || "".equals(((Kc55)listKc55.get(0)).getAae014())) {
/* 345 */           ((Kc55)listKc55.get(0)).setAae014(dto.getAae0142());
/* 346 */         } else if (!((Kc55)listKc55.get(0)).getAae014().equals(dto.getAae0142())) {
/* 347 */           ((Kc55)listKc55.get(0)).setAae014(dto.getAae0142());
/*     */         } 
/*     */       }
/* 350 */       sess.update(listKc55.get(0));
/*     */     } else {
/* 352 */       Kc55 kc55 = new Kc55();
/* 353 */       kc55.setEkz041(Long.valueOf(HBUtil.getSequence("SQ_EKZ041")));
/* 354 */       if (dto.getEac101() != null && !"".equals(dto.getEac101())) {
/* 355 */         kc55.setEac101(dto.getEac101());
/*     */       }
/* 357 */       if (dto.getAae0142() != null && !"".equals(dto.getAae0142())) {
/* 358 */         kc55.setAae014(dto.getAae0142());
/*     */       }
/* 360 */       if ((dto.getEac101() != null && !"".equals(dto.getEac101())) || (dto.getAae0142() != null && !"".equals(dto.getAae0142()))) {
/* 361 */         kc55.setAac001(dto.getAac001());
/* 362 */         sess.save(kc55);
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
/*     */   public void updatetimeCardInfo(CardReadAcceptDTO craDTO) throws AppException {
/* 375 */     if (craDTO.getAae031() != null && craDTO.getAae030() != null && craDTO.getAae031().longValue() < craDTO.getAae030().longValue()) {
/* 376 */       throw new AppException("澶辨晥鏃堕棿涓嶈兘灏忎簬鐢熸晥鏃堕棿 璇蜂笟鍔＄‘璁?);
/*     */     }
/* 378 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 380 */     String str = "";
/* 381 */     str = " from YWSL where  eke058=" + craDTO.getEke058() + " ";
/* 382 */     YWSL y = new YWSL();
/* 383 */     y = (YWSL)sess.createQuery(str).uniqueResult();
/* 384 */     y.setAae030(craDTO.getAae030());
/* 385 */     y.setAae031(craDTO.getAae031());
/* 386 */     y.setAka130(craDTO.getAka130());
/* 387 */     y.setAke013(craDTO.getAke013());
/* 388 */     y.setAae013(craDTO.getAae013());
/* 389 */     y.setAae044(craDTO.getAae044());
/* 390 */     y.setAke008(craDTO.getAke008());
/* 391 */     y.setAke006(craDTO.getAke006());
/* 392 */     y.setAke007(craDTO.getAke007());
/* 393 */     y.setAae016(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 394 */     sess.update(y);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void deleteCardInfo(CardReadAcceptDTO craDTO) throws AppException {
/* 404 */     HBSession sess = HBUtil.getHBSession();
/* 405 */     String str = "";
/*     */ 
/*     */     
/* 408 */     str = " from YWSL where  eke058=" + craDTO.getEke058() + " ";
/* 409 */     YWSL y = new YWSL();
/* 410 */     y = (YWSL)sess.createQuery(str).uniqueResult();
/* 411 */     y.setAae016(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 412 */     y.setAae100("0");
/* 413 */     sess.update(y);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 426 */     Query query = HBUtil.getHBSession().createQuery("from YWSL a where a.aaz308=:aaz308");
/* 427 */     query.setLong("aaz308", aaz308.longValue());
/* 428 */     this.ywsllist = query.list();
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 433 */     return null;
/*     */   }
/*     */   
/*     */   public void saveKc54(CardReadAcceptDTO dto) throws AppException {
/* 437 */     HBSession sess = HBUtil.getHBSession();
/* 438 */     if (dto.getEaz050() != null && "2".equals(dto.getEaz050())) {
/* 439 */       Query queryKc54 = sess.createQuery("from Kc54 a where a.aac001=:aac001 and a.aae145='11' and a.aae100='1'");
/* 440 */       queryKc54.setLong("aac001", dto.getAac001().longValue());
/* 441 */       List<Kc54> kc54List = queryKc54.list();
/* 442 */       if (kc54List.size() > 0) {
/* 443 */         Kc54 kc54 = kc54List.get(0);
/* 444 */         if (kc54.getEaz050() != null && "1".equals(kc54.getEaz050())) {
/* 445 */           throw new AppException("璇ヤ汉鍛樼殑閾惰璐︽埛鏄粦瀹氱殑锛屼笉闇€瑕佷慨鏀?);
/*     */         }
/* 447 */         if (dto.getAae008() != null && !dto.getAae008().equals("") && dto.getAae009() != null && !dto.getAae009().equals("") && dto.getAae010() != null && !dto.getAae010().equals("")) {
/* 448 */           kc54.setAae100("0");
/* 449 */           kc54.setAae036_2(HBUtil.getSysdate());
/* 450 */           sess.update(kc54);
/*     */           
/* 452 */           Kc54 newKc54 = new Kc54();
/* 453 */           CopyIgnoreProperty.copy(kc54, newKc54);
/* 454 */           newKc54.setEke100(Long.valueOf(HBUtil.getSequence("SQ_EKE100")));
/* 455 */           newKc54.setAae008(dto.getAae008());
/* 456 */           newKc54.setEaz049(dto.getEaz049());
/* 457 */           newKc54.setAae009(dto.getAae009());
/* 458 */           newKc54.setAae010(dto.getAae010());
/* 459 */           newKc54.setAae036(HBUtil.getSysdate());
/* 460 */           newKc54.setAae036_2(null);
/* 461 */           sess.save(newKc54);
/*     */         
/*     */         }
/*     */       
/*     */       }
/* 466 */       else if (dto.getAae008() != null && !dto.getAae008().equals("") && dto.getAae009() != null && !dto.getAae009().equals("") && dto.getAae010() != null && !dto.getAae010().equals("")) {
/* 467 */         Kc54 newKc54 = new Kc54();
/* 468 */         newKc54.setEke100(Long.valueOf(HBUtil.getSequence("SQ_EKE100")));
/* 469 */         newKc54.setAac001(dto.getAac001());
/* 470 */         newKc54.setAae145("11");
/* 471 */         newKc54.setAae008(dto.getAae008());
/* 472 */         newKc54.setEaz049(dto.getEaz049());
/* 473 */         newKc54.setAae009(dto.getAae009());
/* 474 */         newKc54.setAae010(dto.getAae010());
/* 475 */         newKc54.setAaz002(dto.getAaz002());
/* 476 */         newKc54.setEaz050("2");
/* 477 */         newKc54.setAae100("1");
/* 478 */         newKc54.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 479 */         newKc54.setAae036(HBUtil.getSysdate());
/* 480 */         newKc54.setAae036_2(null);
/* 481 */         sess.save(newKc54);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void del(Long aae610) throws AppException {
/* 491 */     HBSession sess = HBUtil.getHBSession();
/* 492 */     Query queryYwsl = sess.createQuery("from YWSL where aae610=:aae610");
/* 493 */     queryYwsl.setLong("aae610", aae610.longValue());
/* 494 */     List<YWSL> ywslList = queryYwsl.list();
/* 495 */     if (ywslList.size() < 1) {
/* 496 */       throw new AppException("鑾峰彇鍙楃悊鍗曞嚭閿?);
/*     */     }
/* 498 */     if (ywslList.size() > 1) {
/* 499 */       throw new AppException("鑾峰彇鍙楃悊鍗曞嚭閿?);
/*     */     }
/* 501 */     if (ywslList.size() == 1) {
/* 502 */       YWSL ywsl = ywslList.get(0);
/* 503 */       ywsl.setAae100("0");
/* 504 */       sess.update(ywsl);
/* 505 */       sess.flush();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\CardReadAcceptBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
