/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab03;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab04;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab58;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae52;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindOrgInfoRtnDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgFundDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad10;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab08;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab10;
/*     */ import com.insigma.siis.local.module.organizationmgmt.archivequery.OrgFundInfoOfYearDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ 
/*     */ 
/*     */ public class OrganizationPublicBS
/*     */ {
/*     */   public FindOrgInfoRtnDTO getAllOrginfo(String aab001) throws AppException {
/*  50 */     FindOrgInfoRtnDTO dto = new FindOrgInfoRtnDTO();
/*  51 */     HBSession session = HBUtil.getHBSession();
/*  52 */     Ab01 ab01 = getOrgInfo(aab001);
/*  53 */     Ae10 ae10 = (Ae10)session.get(Ae10.class, ab01.getAaz001());
/*  54 */     CopyEventBeanExtends.copy(ab01, dto);
/*  55 */     CopyEventBeanExtends.copy(ae10, dto);
/*  56 */     Query query_ab03 = session.createQuery("from Ab03 where aaz001=:aaz001 and aaz312='tcq001'");
/*  57 */     query_ab03.setLong("aaz001", ab01.getAaz001().longValue());
/*  58 */     Ab03 ab03 = (Ab03)query_ab03.uniqueResult();
/*  59 */     if (ab03 != null)
/*  60 */       dto.setTcq001(ab03.getAaz313()); 
/*  61 */     Query query_ab58 = session.createQuery("from Ab58 where aaz001=:aaz001");
/*  62 */     query_ab58.setLong("aaz001", ab01.getAaz001().longValue());
/*  63 */     Ab58 ab58 = (Ab58)query_ab58.uniqueResult();
/*  64 */     if (ab58 != null && ab58.getAab036() != null) {
/*  65 */       dto.setAab036(ab58.getAab036().toString());
/*  66 */       Long aab036 = Long.valueOf(ab58.getAab036().longValue() + 40000L);
/*  67 */       dto.setAab036_(DateUtil.dateToString(DateUtil.addDays(aab036.toString(), "yyyyMMdd", -1), "yyyyMMdd"));
/*  68 */       dto.setAab002(ab58.getAab002());
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  77 */     Query ab04Query = session.createQuery("from Ab04 a where a.aaz001=:aaz001");
/*  78 */     ab04Query.setLong("aaz001", ab01.getAaz001().longValue());
/*  79 */     List<Ab04> ab04list = ab04Query.list();
/*  80 */     if (ab04list != null) {
/*  81 */       dto.setAb04List(ab04list);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  90 */     Query ab08 = session.createQuery("from Ab08 where aaz001=:aaz001 ");
/*  91 */     ab08.setLong("aaz001", ab01.getAaz001().longValue());
/*  92 */     Ab08 Ab08 = (Ab08)ab08.uniqueResult();
/*  93 */     if (Ab08 != null) {
/*  94 */       dto.setAae006(Ab08.getAae006());
/*  95 */       dto.setAae004(Ab08.getAae004());
/*  96 */       dto.setAae005(Ab08.getAae005());
/*     */     } 
/*     */     
/*  99 */     SQLQuery query = session.createSQLQuery("SELECT to_char(JSRQ,'yyyy/mm/dd hh24:mi:ss') djsj,to_char(clrq,'yyyy/mm/dd hh24:mi:ss') clsj, cljg  FROM jxyrb where bab010='" + ab01.getAab030() + "'");
/* 100 */     Iterator<Object[]> ite = query.list().iterator();
/* 101 */     while (ite.hasNext()) {
/* 102 */       Object[] obj = ite.next();
/* 103 */       dto.setDjsj((obj[0] == null) ? "" : obj[0].toString());
/* 104 */       dto.setClsj((obj[1] == null) ? "" : obj[1].toString());
/* 105 */       dto.setCljg((obj[2] == null) ? "" : obj[2].toString());
/*     */     } 
/*     */     
/* 108 */     SQLQuery queryy = session.createSQLQuery("SELECT to_char(JSRQ,'yyyy/mm/dd hh24:mi:ss') jsrq,to_char(CLRQ,'yyyy/mm/dd hh24:mi:ss') clrq, CLJG clj  FROM task.ZW_QYDJ where bab010='" + ab01.getAab030() + "'");
/* 109 */     Iterator<Object[]> it = queryy.list().iterator();
/* 110 */     while (it.hasNext()) {
/* 111 */       Object[] obj = it.next();
/* 112 */       dto.setJsrq((obj[0] == null) ? "" : obj[0].toString());
/* 113 */       dto.setClrq((obj[1] == null) ? "" : obj[1].toString());
/* 114 */       dto.setClj((obj[2] == null) ? "" : obj[2].toString());
/*     */     } 
/*     */     
/* 117 */     return dto;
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
/*     */   public FindOrgInfoRtnDTO getOrginfo(String aab001) throws AppException {
/* 129 */     FindOrgInfoRtnDTO dto = new FindOrgInfoRtnDTO();
/* 130 */     dto = getAllOrginfo(aab001);
/* 131 */     if ("1".equalsIgnoreCase(dto.getEab026()))
/* 132 */       throw new AppException("鍗曚綅宸叉敞閿€锛屾棤娉曚慨鏀逛俊鎭?); 
/* 133 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ab58 getOrgInfoByAab002(String aab002) throws AppException {
/* 142 */     HBSession session = HBUtil.getHBSession();
/* 143 */     Query query_ab58 = session.createQuery("from Ab58 where aab002=:aab002");
/* 144 */     query_ab58.setString("aab002", aab002);
/* 145 */     Ab58 ab58 = (Ab58)query_ab58.uniqueResult();
/* 146 */     return ab58;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ab01 getOrgInfo(String aab001) throws AppException {
/* 156 */     HBSession session = HBUtil.getHBSession();
/* 157 */     Query query = session.createQuery("from Ab01 a where a.aab001='" + aab001 + "'");
/* 158 */     if (query.list().size() <= 0) {
/* 159 */       throw new AppException("鍗曚綅缂栫爜涓嶅瓨鍦?);
/*     */     }
/* 161 */     Ab01 ab01 = query.list().get(0);
/* 162 */     return ab01;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ae52> getOrgAccInfo(Long aaz001) throws AppException {
/* 170 */     HBSession session = HBUtil.getHBSession();
/* 171 */     Query ae52Query = session.createQuery("from Ae52 a where a.aaz001=:aaz001");
/* 172 */     ae52Query.setLong("aaz001", aaz001.longValue());
/* 173 */     List<Ae52> ae52list = ae52Query.list();
/* 174 */     return ae52list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ad10> getOrgFundInfo(Long aaz001, String aae140, Long aae002beg, Long aae002end, String ead136) throws AppException {
/* 183 */     HBSession sess = HBUtil.getHBSession();
/* 184 */     String hql = "from Ad10 a where a.aaz001=:aaz001 ";
/* 185 */     if (aae140 != null && !aae140.equalsIgnoreCase("璇锋偍閫夋嫨...") && !aae140.equalsIgnoreCase("")) {
/* 186 */       hql = String.valueOf(hql) + " and a.aae140='" + aae140 + "'";
/*     */     }
/* 188 */     if (aae002beg != null && !aae002beg.toString().equalsIgnoreCase("")) {
/* 189 */       hql = String.valueOf(hql) + " and a.aae002>=" + aae002beg;
/*     */     }
/* 191 */     if (aae002end != null && !aae002end.toString().equalsIgnoreCase("")) {
/* 192 */       hql = String.valueOf(hql) + " and a.aae002<=" + aae002end;
/*     */     }
/* 194 */     if (ead136 != null && !ead136.equalsIgnoreCase("")) {
/* 195 */       hql = String.valueOf(hql) + " and a.ead136='" + ead136 + "'";
/*     */     }
/* 197 */     hql = String.valueOf(hql) + " order by a.aae002,a.aae140,a.ezd001 desc";
/* 198 */     Query query = sess.createQuery(hql);
/* 199 */     query.setLong("aaz001", aaz001.longValue());
/* 200 */     return query.list();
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
/*     */   public List<OrgFundInfoOfYearDTO> getOrgFundInfoOfYear(Long aaz001, String aae140, Long aae002beg, Long aae002end) throws AppException {
/* 215 */     List<OrgFundInfoOfYearDTO> list_dto = new ArrayList<OrgFundInfoOfYearDTO>();
/*     */     
/* 217 */     List<Ab10> list_ab10 = getOrgAb10FundInfo(aaz001, aae140, aae002beg, aae002end, null);
/* 218 */     if (list_ab10.size() > 0) {
/*     */       
/* 220 */       OrgFundInfoOfYearDTO fdto = new OrgFundInfoOfYearDTO();
/* 221 */       fdto.setAae140(((Ab10)list_ab10.get(0)).getAae140());
/* 222 */       fdto.setYear(((Ab10)list_ab10.get(0)).getAae002().toString().substring(0, 4));
/* 223 */       list_dto.add(fdto);
/* 224 */       for (int i = 0; i < list_ab10.size(); i++) {
/*     */         
/* 226 */         boolean flag = true;
/* 227 */         for (int j = 0; j < list_dto.size(); j++) {
/*     */           
/* 229 */           if (((Ab10)list_ab10.get(i)).getAae140().equalsIgnoreCase(((OrgFundInfoOfYearDTO)list_dto.get(j)).getAae140()) && (
/* 230 */             (Ab10)list_ab10.get(i)).getAae002().toString().substring(0, 4).equalsIgnoreCase(((OrgFundInfoOfYearDTO)list_dto.get(j)).getYear())) {
/*     */             
/* 232 */             flag = false;
/*     */             
/*     */             break;
/*     */           } 
/* 236 */           if (j == list_dto.size() - 1 && flag) {
/*     */             
/* 238 */             OrgFundInfoOfYearDTO dto = new OrgFundInfoOfYearDTO();
/* 239 */             dto.setAae140(((Ab10)list_ab10.get(i)).getAae140());
/* 240 */             dto.setYear(((Ab10)list_ab10.get(i)).getAae002().toString().substring(0, 4));
/* 241 */             list_dto.add(dto);
/* 242 */             j = list_dto.size();
/*     */           } 
/*     */         } 
/*     */       } 
/* 246 */       for (int m = 0; m < list_dto.size(); m++) {
/*     */         
/* 248 */         String year = ((OrgFundInfoOfYearDTO)list_dto.get(m)).getYear();
/* 249 */         Long aae002b = Long.valueOf(String.valueOf(year) + "00");
/* 250 */         Long aae002e = Long.valueOf(String.valueOf(year) + "12");
/* 251 */         String[] a = { " 鈥?, " 鈥?, " 鈥?, " 鈥?, " 鈥?, " 鈥?, " 鈥?, " 鈥?, " 鈥?, " 鈥?, " 鈥?, " 鈥? };
/* 252 */         for (int n = 0; n < list_ab10.size(); n++) {
/*     */           
/* 254 */           if (((Ab10)list_ab10.get(n)).getAae002().longValue() >= aae002b.longValue() && ((Ab10)list_ab10.get(n)).getAae002().longValue() <= aae002e.longValue() && (
/* 255 */             (Ab10)list_ab10.get(n)).getAae140().equalsIgnoreCase(((OrgFundInfoOfYearDTO)list_dto.get(m)).getAae140())) {
/*     */             
/* 257 */             Ab10 ab10_old = list_ab10.get(n);
/* 258 */             int month = Integer.valueOf(ab10_old.getAae002().toString().substring(4, 6)).intValue();
/* 259 */             if ("0".equalsIgnoreCase(ab10_old.getAae078()))
/* 260 */               a[month - 1] = " 鈼?; 
/* 261 */             if ("1".equalsIgnoreCase(ab10_old.getAae078()) || "9".equalsIgnoreCase(ab10_old.getAae078()))
/* 262 */               a[month - 1] = " 鈽?; 
/*     */           } 
/*     */         } 
/* 265 */         String aae078 = a[0];
/* 266 */         for (int k = 1; k < 12; k++)
/* 267 */           aae078 = String.valueOf(aae078) + a[k]; 
/* 268 */         ((OrgFundInfoOfYearDTO)list_dto.get(m)).setAae078(aae078);
/*     */       } 
/*     */     } 
/* 271 */     return list_dto;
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
/*     */   public List<Ab10> getOrgAb10FundInfo(Long aaz001, String aae140, Long aae002beg, Long aae002end, String aae078) throws AppException {
/* 285 */     HBSession sess = HBUtil.getHBSession();
/* 286 */     String hql = "from Ab10 a where a.aaz001=:aaz001";
/* 287 */     if (aae140 != null && !aae140.equalsIgnoreCase("璇锋偍閫夋嫨...") && !aae140.equalsIgnoreCase("")) {
/* 288 */       hql = String.valueOf(hql) + " and a.aae140='" + aae140 + "'";
/*     */     }
/* 290 */     if (aae002beg != null && !aae002beg.toString().equalsIgnoreCase("")) {
/* 291 */       hql = String.valueOf(hql) + " and a.aae002>=" + aae002beg;
/*     */     }
/* 293 */     if (aae002end != null && !aae002end.toString().equalsIgnoreCase("")) {
/* 294 */       hql = String.valueOf(hql) + " and a.aae002<=" + aae002end;
/*     */     }
/* 296 */     if (aae078 != null && !aae078.equalsIgnoreCase("")) {
/* 297 */       hql = String.valueOf(hql) + " and a.aae078='" + aae078 + "'";
/*     */     }
/* 299 */     hql = String.valueOf(hql) + " order by aae002 desc";
/* 300 */     Query query = sess.createQuery(hql);
/* 301 */     query.setLong("aaz001", aaz001.longValue());
/* 302 */     List<Ab10> ab10List = query.list();
/* 303 */     return ab10List;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<OrgFundDTO> getOrgFundInfoByEad001(Long ead001, String aaa121) throws AppException {
/* 313 */     HBSession sess = HBUtil.getHBSession();
/* 314 */     CommonQueryBS query = new CommonQueryBS();
/* 315 */     query.setConnection(sess.connection());
/* 316 */     List<OrgFundDTO> dtolst = new ArrayList<OrgFundDTO>();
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
/* 332 */     query.setQuerySQL("select c.aab001,b.aab004,a.ead001,a.aab033,a.aab119,a.aae020,a.aae022,a.aae024,a.aae026,a.aae028,a.eaz058,a.eaz035,a.ezd001,a.aae078,a.aae140,a.aae002,a.aaa121 from ab10 a,ae10 b,ab01 c where a.aaz001 = b.aaz001 and b.aaz001 = c.aaz001 and a.ead001=" + 
/*     */         
/* 334 */         ead001);
/* 335 */     Vector<?> vector = query.query();
/* 336 */     Iterator<?> iterator = vector.iterator();
/* 337 */     if (iterator.hasNext()) {
/* 338 */       while (iterator.hasNext()) {
/* 339 */         HashMap tmp = (HashMap)iterator.next();
/* 340 */         OrgFundDTO dto = new OrgFundDTO();
/* 341 */         CopyEventBeanExtends.copyHashMap(tmp, dto);
/* 342 */         dto.setYear(Long.valueOf(dto.getAae002().toString().substring(0, 4)));
/* 343 */         dtolst.add(dto);
/*     */       } 
/*     */     }
/* 346 */     return dtolst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FindOrgInfoRtnDTO getOrgInfoByAac001(Long aac001) throws AppException {
/* 355 */     HBSession sess = HBUtil.getHBSession();
/* 356 */     FindOrgInfoRtnDTO dto = new FindOrgInfoRtnDTO();
/* 357 */     Query ac20Query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140=:aae140  and a.aac031='1'");
/* 358 */     ac20Query.setLong("aac001", aac001.longValue());
/* 359 */     ac20Query.setString("aae140", "20");
/* 360 */     List<Ac20> ac20List = ac20Query.list();
/* 361 */     if (ac20List.size() <= 0) {
/* 362 */       throw new AppException("鏃犱汉鍛樼即璐逛俊鎭?);
/*     */     }
/* 364 */     Query ae10Query = sess.createQuery("from Ae10 a where a.aaz001=:aaz001");
/* 365 */     ae10Query.setLong("aaz001", ((Ac20)ac20List.get(0)).getAaz001().longValue());
/* 366 */     List<Ae10> ae10List = ae10Query.list();
/* 367 */     if (ae10List.size() <= 0) {
/* 368 */       throw new AppException("鎵句笉鍒板崟浣?);
/*     */     }
/* 370 */     Query ab01Query = sess.createQuery("from Ab01 b where b.aaz001=:aaz001");
/* 371 */     ab01Query.setLong("aaz001", ((Ac20)ac20List.get(0)).getAaz001().longValue());
/* 372 */     List<Ab01> ab01List = ab01Query.list();
/* 373 */     dto.setAab004(((Ae10)ae10List.get(0)).getAab004());
/* 374 */     dto.setAaz001(((Ac20)ac20List.get(0)).getAaz001());
/* 375 */     dto.setAab001(((Ab01)ab01List.get(0)).getAab001());
/* 376 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FindOrgInfoRtnDTO getOrgInfoByAac001ForCardReg(Long aac001) throws AppException {
/* 386 */     HBSession sess = HBUtil.getHBSession();
/* 387 */     FindOrgInfoRtnDTO dto = new FindOrgInfoRtnDTO();
/* 388 */     Query ac20Query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140=:aae140  and (a.aac031='1' or a.aac031='4')");
/* 389 */     ac20Query.setLong("aac001", aac001.longValue());
/* 390 */     ac20Query.setString("aae140", "20");
/* 391 */     List<Ac20> ac20List = ac20Query.list();
/* 392 */     if (ac20List.size() <= 0) {
/* 393 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬淇濆熀鏈尰鐤椾繚闄?");
/*     */     }
/* 395 */     Query ae10Query = sess.createQuery("from Ae10 a where a.aaz001=:aaz001");
/* 396 */     ae10Query.setLong("aaz001", ((Ac20)ac20List.get(0)).getAaz001().longValue());
/* 397 */     List<Ae10> ae10List = ae10Query.list();
/* 398 */     if (ae10List.size() <= 0) {
/* 399 */       throw new AppException("璇ヤ汉鍛樿繕鏈簬鍗曚綅寤虹珛鍏崇郴");
/*     */     }
/* 401 */     Query ab01Query = sess.createQuery("from Ab01 b where b.aaz001=:aaz001");
/* 402 */     ab01Query.setLong("aaz001", ((Ac20)ac20List.get(0)).getAaz001().longValue());
/* 403 */     List<Ab01> ab01List = ab01Query.list();
/* 404 */     dto.setAab004(((Ae10)ae10List.get(0)).getAab004());
/* 405 */     dto.setAaz001(((Ac20)ac20List.get(0)).getAaz001());
/* 406 */     dto.setAab001(((Ab01)ab01List.get(0)).getAab001());
/* 407 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FindOrgInfoRtnDTO getPerOrgInfoByAac001(Long aac001) throws AppException {
/* 417 */     HBSession sess = HBUtil.getHBSession();
/* 418 */     FindOrgInfoRtnDTO dto = new FindOrgInfoRtnDTO();
/* 419 */     Query ac20Query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='20'");
/* 420 */     ac20Query.setLong("aac001", aac001.longValue());
/* 421 */     List<Ac20> ac20List = ac20Query.list();
/* 422 */     if (ac20List.size() <= 0) {
/* 423 */       throw new AppException("鏃犱汉鍛樹俊鎭?);
/*     */     }
/* 425 */     Query ae10Query = sess.createQuery("from Ae10 a where a.aaz001=:aaz001");
/* 426 */     ae10Query.setLong("aaz001", ((Ac20)ac20List.get(0)).getAaz001().longValue());
/* 427 */     List<Ae10> ae10List = ae10Query.list();
/* 428 */     if (ae10List.size() <= 0) {
/* 429 */       throw new AppException("璇ヤ汉鍛樿繕鏈簬鍗曚綅寤虹珛鍏崇郴");
/*     */     }
/* 431 */     Query ab01Query = sess.createQuery("from Ab01 b where b.aaz001=:aaz001");
/* 432 */     ab01Query.setLong("aaz001", ((Ac20)ac20List.get(0)).getAaz001().longValue());
/* 433 */     List<Ab01> ab01List = ab01Query.list();
/* 434 */     dto.setAab004(((Ae10)ae10List.get(0)).getAab004());
/* 435 */     dto.setAaz001(((Ac20)ac20List.get(0)).getAaz001());
/* 436 */     dto.setAab001(((Ab01)ab01List.get(0)).getAab001());
/* 437 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<OrgFundDTO> getOrgAd10Info(Long aaz001, String aae140, Long aae002beg, Long aae002end, String flag) throws AppException {
/* 446 */     HBSession sess = HBUtil.getHBSession();
/* 447 */     String hql = "from Ad10 a where a.aaz001=:aaz001 and a.aae017='0' and (a.aab033 in('2','4'))";
/* 448 */     if (aae140 != null && !aae140.equalsIgnoreCase("璇锋偍閫夋嫨...") && !aae140.equalsIgnoreCase("")) {
/* 449 */       hql = String.valueOf(hql) + " and a.aae140='" + aae140 + "'";
/*     */     }
/* 451 */     if (aae002beg != null && !aae002beg.toString().equalsIgnoreCase("")) {
/* 452 */       hql = String.valueOf(hql) + " and a.aae002>=" + aae002beg;
/*     */     }
/* 454 */     if (aae002end != null && !aae002end.toString().equalsIgnoreCase("")) {
/* 455 */       hql = String.valueOf(hql) + " and a.aae002<=" + aae002end;
/*     */     }
/* 457 */     if (flag.equals("1")) {
/* 458 */       hql = String.valueOf(hql) + " and a.ead136 in ('0','1','9')";
/*     */     } else {
/*     */       
/* 461 */       hql = String.valueOf(hql) + " and a.ead136='0'";
/*     */     } 
/* 463 */     hql = String.valueOf(hql) + " order by aae002,aae140 desc";
/* 464 */     Query query = sess.createQuery(hql);
/* 465 */     query.setLong("aaz001", aaz001.longValue());
/* 466 */     List<Ad10> ad10List = query.list();
/* 467 */     List<OrgFundDTO> dtolst = new ArrayList<OrgFundDTO>();
/* 468 */     for (int i = 0; i < ad10List.size(); i++) {
/* 469 */       OrgFundDTO dto = new OrgFundDTO();
/* 470 */       dto.setEad001(((Ad10)ad10List.get(i)).getEad001());
/* 471 */       dto.setAae002(((Ad10)ad10List.get(i)).getAae002());
/* 472 */       dto.setAae140(((Ad10)ad10List.get(i)).getAae140());
/* 473 */       dto.setAaa121(((Ad10)ad10List.get(i)).getAaa121());
/* 474 */       dto.setAab033(((Ad10)ad10List.get(i)).getAab033());
/* 475 */       dto.setAae020(((Ad10)ad10List.get(i)).getAae020());
/* 476 */       dto.setAae022(((Ad10)ad10List.get(i)).getAae022());
/* 477 */       dto.setEad136(((Ad10)ad10List.get(i)).getEad136());
/* 478 */       dtolst.add(dto);
/*     */     } 
/* 480 */     return dtolst;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\OrganizationPublicBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
