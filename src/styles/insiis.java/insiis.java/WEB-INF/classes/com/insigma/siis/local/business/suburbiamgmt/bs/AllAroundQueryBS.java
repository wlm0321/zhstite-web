/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic12;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Aa05;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitPayQueryDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.HistoryPayInfoDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.AllAroundQueryDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.IncumbencyAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.NewBenefitConfirmBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.PayDetailQueryDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.RetrieAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Ac67;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Ac68;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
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
/*     */ 
/*     */ 
/*     */ public class AllAroundQueryBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   public AllAroundQueryDTO loadBasicMessage(Long aac001) throws AppException {
/*  60 */     HBSession session = HBUtil.getHBSession();
/*  61 */     String hql = "from Ac02 a where a.aac001=:aac001 and a.aae140 ='12'";
/*  62 */     Query query = session.createQuery(hql);
/*  63 */     query.setLong("aac001", aac001.longValue());
/*  64 */     List<Ac02> list_ac02 = query.list();
/*     */     
/*  66 */     if (list_ac02.isEmpty()) {
/*  67 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬淇濆煄涔″眳姘戝吇鑰侀櫓绉?");
/*     */     }
/*     */     
/*  70 */     Ac02 ac02 = list_ac02.get(0);
/*     */     
/*  72 */     AllAroundQueryDTO allAroundQueryDTO = new AllAroundQueryDTO();
/*  73 */     allAroundQueryDTO.setEac070(ac02.getEac070());
/*  74 */     allAroundQueryDTO.setAac008(ac02.getAac008());
/*     */     
/*  76 */     hql = "from Ac01 a where a.aac001=:aac001";
/*  77 */     query = session.createQuery(hql);
/*  78 */     query.setLong("aac001", aac001.longValue());
/*  79 */     List<Ac01> list_ac01 = query.list();
/*     */     
/*  81 */     if (list_ac01.isEmpty()) {
/*  82 */       throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍩烘湰淇℃伅!");
/*     */     }
/*     */     
/*  85 */     Ac01 ac01 = list_ac01.get(0);
/*     */     
/*  87 */     allAroundQueryDTO.setAae005(ac01.getAae005());
/*  88 */     allAroundQueryDTO.setAae006(ac01.getAae006());
/*  89 */     allAroundQueryDTO.setAae007(ac01.getAae007());
/*  90 */     allAroundQueryDTO.setAae013(ac01.getAae013());
/*  91 */     allAroundQueryDTO.setAac009(ac01.getAac009());
/*     */ 
/*     */ 
/*     */     
/*  95 */     hql = "from Ac20 a where a.aac001=:aac001 and a.aae140 ='12'";
/*  96 */     query = session.createQuery(hql);
/*  97 */     query.setLong("aac001", aac001.longValue());
/*  98 */     List<Ac20> list_ac20 = query.list();
/*     */     
/* 100 */     if (list_ac20.isEmpty()) {
/* 101 */       throw new AppException("璇ヤ汉鍛樼殑鍩庝埂灞呮皯鍏昏€侀櫓绉嶆病鏈夊鎵樺叧绯?");
/*     */     }
/*     */     
/* 104 */     Ac20 ac20 = list_ac20.get(0);
/*     */     
/* 106 */     if (ac20.getAae036() != null) {
/* 107 */       allAroundQueryDTO.setAae036(DateUtil.formatDate(ac20.getAae036()));
/*     */     }
/*     */     
/* 110 */     allAroundQueryDTO.setAaz289(ac20.getAaz289().toString());
/*     */     
/* 112 */     hql = "from Ab01 a where a.aaz001=:aaz001";
/* 113 */     query = session.createQuery(hql);
/* 114 */     query.setLong("aaz001", ac20.getAaz001().longValue());
/* 115 */     Ab01 ab01 = (Ab01)query.uniqueResult();
/* 116 */     if (ab01 != null) {
/* 117 */       allAroundQueryDTO.setAab001(ab01.getAab001());
/*     */     }
/*     */     
/* 120 */     hql = "from Ae10 a where a.aaz001=:aaz001";
/* 121 */     query = session.createQuery(hql);
/* 122 */     query.setLong("aaz001", ac20.getAaz001().longValue());
/* 123 */     Ae10 ae10 = (Ae10)query.uniqueResult();
/* 124 */     if (ae10 != null) {
/* 125 */       allAroundQueryDTO.setAab004(ae10.getAab004());
/*     */     }
/*     */     
/* 128 */     hql = "from Aa05 a where a.aaz289=:aaz289 and a.aae100='1'";
/* 129 */     query = session.createQuery(hql);
/* 130 */     query.setLong("aaz289", ac20.getAaz289().longValue());
/* 131 */     List<Aa05> list_aa05 = query.list();
/*     */     
/* 133 */     if (list_aa05.size() > 0) {
/* 134 */       Aa05 aa05 = list_aa05.get(0);
/* 135 */       allAroundQueryDTO.setAaa041(aa05.getId().getAaa041());
/*     */     } 
/*     */     
/* 138 */     hql = "from Ac43 a where a.aac001=:aac001 and a.aae140 ='12'";
/* 139 */     query = session.createQuery(hql);
/* 140 */     query.setLong("aac001", aac001.longValue());
/* 141 */     List<Ac43> list_ac43 = query.list();
/*     */     
/* 143 */     List<PayDetailQueryDTO> grid1 = new ArrayList<PayDetailQueryDTO>();
/*     */     
/* 145 */     for (Ac43 ac43 : list_ac43) {
/* 146 */       PayDetailQueryDTO payDetailQueryDTO = new PayDetailQueryDTO();
/* 147 */       BeanUtil.propertyCopy(ac43, payDetailQueryDTO);
/* 148 */       if (ac43.getAae079() != null) {
/* 149 */         payDetailQueryDTO.setAae079s(DateUtil.formatDate(ac43.getAae079()));
/*     */       }
/* 151 */       grid1.add(payDetailQueryDTO);
/*     */     } 
/*     */     
/* 154 */     allAroundQueryDTO.setGrid1(grid1);
/*     */     
/* 156 */     return allAroundQueryDTO;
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
/*     */   public AllAroundQueryDTO loadRetireMessage(Long aac001) throws AppException {
/* 172 */     HBSession sess = HBUtil.getHBSession();
/* 173 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/* 174 */     Query query = sess.createQuery(hql);
/* 175 */     query.setLong("aac001", aac001.longValue());
/* 176 */     query.setString("eae003", "12");
/* 177 */     List<Ac60> list = query.list();
/* 178 */     Long now_time = (new SysCal()).getPyym();
/* 179 */     AllAroundQueryDTO allAroundQueryDTO = new AllAroundQueryDTO();
/* 180 */     if (list.size() == 0)
/* 181 */       throw new AppException("璇ヤ汉鍩庝埂灞呮皯鍏昏€佹湭閫€浼?"); 
/* 182 */     if (list.size() > 0) {
/*     */       
/* 184 */       Ac60 ac60 = list.get(0);
/* 185 */       BeanUtil.propertyCopy(ac60, allAroundQueryDTO);
/*     */       
/* 187 */       hql = "from Icn2 ic where ic.id.aac001=:aac001 and ic.id.aae140='12'";
/* 188 */       query = sess.createQuery(hql);
/* 189 */       query.setLong("aac001", aac001.longValue());
/* 190 */       Icn2 icn2 = (Icn2)query.uniqueResult();
/*     */       
/* 192 */       allAroundQueryDTO.setAic162(DateUtil.formatDate(icn2.getAic162()));
/* 193 */       allAroundQueryDTO.setAic165(icn2.getAic165());
/*     */       
/* 195 */       allAroundQueryDTO.setAae013s(icn2.getAae013());
/* 196 */       allAroundQueryDTO.setEnc001(icn2.getEnc001());
/* 197 */       allAroundQueryDTO.setEnc010(icn2.getEnc010());
/* 198 */       hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='12')";
/*     */       
/* 200 */       query = sess.createQuery(hql);
/* 201 */       query.setLong("aac001", aac001.longValue());
/* 202 */       List<Ac61> list_ac61 = query.list();
/*     */       
/* 204 */       List<BenefitPayQueryDTO> grid2 = new ArrayList<BenefitPayQueryDTO>();
/* 205 */       BenefitItemDTO benefitItemDTO = null;
/* 206 */       Double double_ = Double.valueOf(0.0D);
/* 207 */       for (Ac61 ac61 : list_ac61) {
/* 208 */         BenefitPayQueryDTO dto = new BenefitPayQueryDTO();
/* 209 */         BeanUtil.propertyCopy(ac61, dto);
/* 210 */         dto.setFlag("0");
/* 211 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(dto.getAaa036());
/* 212 */         dto.setAaa037(benefitItemDTO.getAaa037());
/* 213 */         if (ac61.getAae041().longValue() <= now_time.intValue() && ac61.getAae041() != null && (
/* 214 */           ac61.getAae042() == null || ac61.getAae042().longValue() >= now_time.intValue())) {
/* 215 */           double_ = Double.valueOf(double_.doubleValue() + ac61.getAae019().doubleValue());
/*     */         }
/*     */         
/* 218 */         grid2.add(dto);
/*     */       } 
/*     */       
/* 221 */       OrgInfoPublicBS orgInfoPublicBS = new OrgInfoPublicBS();
/* 222 */       SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(ac60.getAaz001());
/* 223 */       allAroundQueryDTO.setAab001(orgInfoPublicDTO.getAab001());
/* 224 */       allAroundQueryDTO.setAab004(orgInfoPublicDTO.getAab004());
/*     */ 
/*     */       
/* 227 */       String hqlq = "from Ac01 a where a.aac001=:aac001";
/* 228 */       Query query2 = sess.createQuery(hqlq);
/* 229 */       query2.setLong("aac001", aac001.longValue());
/* 230 */       List<Ac01> list_ac01 = query2.list();
/*     */       
/* 232 */       if (list_ac01.isEmpty()) {
/* 233 */         throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍩烘湰淇℃伅!");
/*     */       }
/*     */       
/* 236 */       CommonQueryBS query1 = new CommonQueryBS();
/* 237 */       query1.setConnection(sess.connection());
/* 238 */       StringBuffer sql1 = new StringBuffer();
/* 239 */       sql1.append("SELECT y.aaa036,y.aaa037,x.ksny aae041,x.jsny aae042,x.aae019,'1' flag FROM (SELECT b.aaa036,min(b.eac064) ksny,MAX(b.eac064) jsny,sum(b.aae019) aae019 FROM ac82 a,ac83 b WHERE a.aac001=" + 
/*     */           
/* 241 */           aac001 + " AND a.aae002=" + (new SysCal()).getPyym() + " AND a.eae014='1'" + 
/* 242 */           " AND a.eae003 IN ('12') AND a.eaz047=b.eaz047 and a.aae145='11' and a.eaz035 <> 4379787    " + 
/* 243 */           " GROUP BY b.aaa036) x,aa17 y WHERE x.aaa036=y.aaa036 and y.eae003 IN ('12') order by x.aaa036");
/*     */ 
/*     */ 
/*     */       
/* 247 */       query1.setQuerySQL(sql1.toString());
/* 248 */       Vector<?> vector = query1.query();
/* 249 */       Iterator<?> iterator = vector.iterator();
/* 250 */       while (iterator.hasNext()) {
/* 251 */         HashMap tmp = (HashMap)iterator.next();
/* 252 */         BenefitPayQueryDTO dto1 = new BenefitPayQueryDTO();
/* 253 */         CopyIgnoreProperty.copyHashMap(tmp, dto1);
/* 254 */         grid2.add(dto1);
/*     */       } 
/*     */ 
/*     */       
/* 258 */       Ac01 ac01 = list_ac01.get(0);
/* 259 */       CopyIgnoreProperty.copy(ac01, allAroundQueryDTO);
/*     */       
/* 261 */       allAroundQueryDTO.setEic009(Double.valueOf(Arith.round(double_.doubleValue(), 2)));
/* 262 */       allAroundQueryDTO.setGrid2(grid2);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 267 */     NewBenefitConfirmBS bs1 = new NewBenefitConfirmBS();
/*     */     
/* 269 */     Double aa = Double.valueOf(0.0D);
/* 270 */     String bb = null;
/*     */     
/* 272 */     aa = bs1.findac82(aac001);
/* 273 */     allAroundQueryDTO.setCounteac046(aa);
/* 274 */     bb = bs1.findac82eic013(aac001);
/* 275 */     allAroundQueryDTO.setEic013s(bb);
/*     */     
/* 277 */     String hql_1 = "from Ac20 a where a.aac001=:aac001 and a.aae140='12' ";
/* 278 */     Query query_1 = sess.createQuery(hql_1);
/* 279 */     query_1.setLong("aac001", aac001.longValue());
/* 280 */     Ac20 ac20 = (Ac20)query_1.uniqueResult();
/* 281 */     if (ac20 != null) {
/* 282 */       CopyIgnoreProperty.copy(ac20, allAroundQueryDTO);
/*     */     }
/*     */     
/* 285 */     String hql22 = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003 in('90','91','92') and ac.aae116='0'";
/* 286 */     Query query22 = sess.createQuery(hql22);
/* 287 */     query22.setLong("aac001", aac001.longValue());
/*     */     
/* 289 */     List<Ac60> list22 = query22.list();
/* 290 */     if (list22.size() > 0) {
/* 291 */       allAroundQueryDTO.setAa(new Long(0L));
/*     */     } else {
/* 293 */       allAroundQueryDTO.setAa(new Long(1L));
/*     */     } 
/*     */ 
/*     */     
/* 297 */     return allAroundQueryDTO;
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
/*     */   public AllAroundQueryDTO loadBenefitPayMessage(Long aac001) throws AppException {
/* 311 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 313 */     String hql = "select a.aae002,t.eac064,t.aaa036,t.aae019 from Ac82 a,Ac83 t where a.aac001=:aac001 and a.eaz047=t.eaz047 and a.eae003='12'order by a.aae002,t.eac064,t.aaa036";
/*     */ 
/*     */ 
/*     */     
/* 317 */     Query query = sess.createQuery(hql);
/* 318 */     query.setLong("aac001", aac001.longValue());
/* 319 */     Iterator<?> iterator = query.iterate();
/*     */     
/* 321 */     AllAroundQueryDTO allAroundQueryDTO = new AllAroundQueryDTO();
/* 322 */     List<BenefitPayQueryDTO> grid3 = new ArrayList<BenefitPayQueryDTO>();
/*     */     
/* 324 */     while (iterator.hasNext()) {
/*     */       
/* 326 */       BenefitPayQueryDTO benefitPayQueryDTO = new BenefitPayQueryDTO();
/* 327 */       Object[] tmp = (Object[])iterator.next();
/* 328 */       benefitPayQueryDTO.setAae002((Long)tmp[0]);
/* 329 */       benefitPayQueryDTO.setEac064((Long)tmp[1]);
/* 330 */       benefitPayQueryDTO.setAaa036((String)tmp[2]);
/* 331 */       benefitPayQueryDTO.setAae019((Double)tmp[3]);
/* 332 */       grid3.add(benefitPayQueryDTO);
/*     */     } 
/*     */ 
/*     */     
/* 336 */     BenefitItemDTO benefitItemDTO = null;
/* 337 */     for (BenefitPayQueryDTO dto : grid3) {
/* 338 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(dto.getAaa036());
/* 339 */       dto.setAaa037(benefitItemDTO.getAaa037());
/*     */     } 
/*     */     
/* 342 */     allAroundQueryDTO.setGrid3(grid3);
/*     */     
/* 344 */     return allAroundQueryDTO;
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
/*     */   public AllAroundQueryDTO loadRetrieAccountInfo(Long aac001) throws AppException {
/* 358 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 361 */     String hql = "from Ic12 t where t.aac001=:aac001 and t.aae140='12' order by t.aae001 desc";
/* 362 */     Query query = sess.createQuery(hql);
/* 363 */     query.setLong("aac001", aac001.longValue());
/* 364 */     List<Ic12> list = query.list();
/*     */     
/* 366 */     List<RetrieAccountInfoDTO> grid5 = new ArrayList<RetrieAccountInfoDTO>();
/*     */     
/* 368 */     for (Ic12 ic12 : list) {
/* 369 */       RetrieAccountInfoDTO dto = new RetrieAccountInfoDTO();
/* 370 */       BeanUtil.propertyCopy(ic12, dto);
/* 371 */       dto.setTotal(Double.valueOf(Arith.round(Arith.sub(Arith.add(dto.getAic200().doubleValue(), dto.getAic201().doubleValue()), Arith.add(dto.getAic340().doubleValue(), dto.getAic202().doubleValue())), 2)));
/* 372 */       grid5.add(dto);
/*     */     } 
/*     */     
/* 375 */     AllAroundQueryDTO allAroundQueryDTO = new AllAroundQueryDTO();
/* 376 */     allAroundQueryDTO.setGrid5(grid5);
/*     */ 
/*     */ 
/*     */     
/* 380 */     CommonQueryBS query_ic02 = new CommonQueryBS();
/* 381 */     query_ic02.setConnection(sess.connection());
/* 382 */     query_ic02.setQuerySQL("select a.aae001,a.aae253+a.aae256+a.aae254+a.aae257 as lastYearMoney,a.aae259+a.aae260 as lastYearAccrual,a.aae262+a.aae264+a.eac033+a.eac017+a.eac021+a.eac022 as lastYearPersonAccrual,a.aae263+a.aae265+a.eac034+a.eac018+a.eac023+a.eac024 as laterYearMoney,a.eac027+a.eac029+a.eac028+a.eac030 as laterYearPersonMoney,a.eac029+a.eac030 as thisYearMoney,a.eia001 as eia001,a.eac038 as eac038 from Ic02 a where a.aac001=" + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 391 */         aac001 + " and a.aaa119='12' order by a.aae001 desc");
/*     */     
/* 393 */     Vector<?> vector_icn2 = query_ic02.query();
/* 394 */     Iterator<?> iterator_ic02 = vector_icn2.iterator();
/*     */     
/* 396 */     List<IncumbencyAccountInfoDTO> grid4 = new ArrayList<IncumbencyAccountInfoDTO>();
/* 397 */     while (iterator_ic02.hasNext()) {
/* 398 */       HashMap obj = (HashMap)iterator_ic02.next();
/* 399 */       IncumbencyAccountInfoDTO dto = new IncumbencyAccountInfoDTO();
/* 400 */       CopyIgnoreProperty.copyHashMap(obj, dto);
/* 401 */       grid4.add(dto);
/*     */     } 
/*     */     
/* 404 */     allAroundQueryDTO.setGrid4(grid4);
/*     */     
/* 406 */     return allAroundQueryDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<HistoryPayInfoDTO> retrieveHisPayInfo(Long aac001, Long eaz047) {
/* 416 */     Query query = HBUtil.getHBSession().createQuery("select a.aae002,t.eac064,t.aaa036,b.aaa037,t.aae019 from Ac82 a,Ac83 t,Aa17 b where a.aac001=:aac001 and a.eaz047=:eaz047 and a.eaz047=t.eaz047 and t.aaa036=b.aaa036 order by a.aae002,t.eac064,t.aaa036");
/*     */ 
/*     */     
/* 419 */     query.setLong("aac001", aac001.longValue());
/* 420 */     query.setLong("eaz047", eaz047.longValue());
/* 421 */     List<?> list = query.list();
/* 422 */     List<HistoryPayInfoDTO> hisPayInfoLst = new ArrayList<HistoryPayInfoDTO>();
/* 423 */     for (int i = 0; i < list.size(); i++) {
/* 424 */       HistoryPayInfoDTO historyPayInfoDTO = new HistoryPayInfoDTO();
/* 425 */       historyPayInfoDTO.setAae002(Long.valueOf(String.valueOf(((Object[])list.get(i))[0])));
/* 426 */       historyPayInfoDTO.setEac064(Long.valueOf(String.valueOf(((Object[])list.get(i))[1])));
/* 427 */       historyPayInfoDTO.setAaa036(String.valueOf(((Object[])list.get(i))[2]));
/* 428 */       historyPayInfoDTO.setAaa037(String.valueOf(((Object[])list.get(i))[3]));
/* 429 */       historyPayInfoDTO.setAae019(Double.valueOf(String.valueOf(((Object[])list.get(i))[4])));
/* 430 */       hisPayInfoLst.add(historyPayInfoDTO);
/*     */     } 
/*     */     
/* 433 */     return hisPayInfoLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 448 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public AllAroundQueryDTO findbacksuccess(Long aac001) throws AppException {
/* 453 */     AllAroundQueryDTO dto = new AllAroundQueryDTO();
/*     */     
/* 455 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 457 */     String hql = "from Ac67 a where a.aac001=:aac001 and a.eae003='12' ";
/* 458 */     Query query = sess.createQuery(hql);
/* 459 */     query.setLong("aac001", aac001.longValue());
/* 460 */     Ac67 ac67 = (Ac67)query.uniqueResult();
/* 461 */     if (ac67 != null) {
/* 462 */       BeanUtil.propertyCopy(ac67, dto);
/*     */       
/* 464 */       String hql1 = "from Ac68 t where t.aaz296=:aaz296 order by t.aae002 desc";
/* 465 */       Query query1 = sess.createQuery(hql1);
/* 466 */       query1.setLong("aaz296", ac67.getAaz296().longValue());
/* 467 */       List<Ac68> list = query1.list();
/* 468 */       List<RetrieAccountInfoDTO> grid6 = new ArrayList<RetrieAccountInfoDTO>();
/*     */       
/* 470 */       for (Ac68 Ac68 : list) {
/* 471 */         RetrieAccountInfoDTO dto1 = new RetrieAccountInfoDTO();
/* 472 */         BeanUtil.propertyCopy(Ac68, dto1);
/*     */ 
/*     */ 
/*     */         
/* 476 */         grid6.add(dto1);
/*     */       } 
/* 478 */       dto.setGrid6(grid6);
/*     */     } 
/*     */     
/* 481 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\AllAroundQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
