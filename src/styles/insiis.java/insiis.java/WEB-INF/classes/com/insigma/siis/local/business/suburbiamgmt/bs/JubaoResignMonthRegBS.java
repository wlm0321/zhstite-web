/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.IcncDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn8;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icnc;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JubaoResignMonthRegBS
/*     */   extends BSSupport
/*     */ {
/*     */   private List<IcncDTO> list;
/*     */   private Long aac001;
/*     */   
/*     */   public Long getAac001() {
/*  38 */     return this.aac001;
/*     */   }
/*     */   
/*     */   public void setAac001(Long aac001) {
/*  42 */     this.aac001 = aac001;
/*     */   }
/*     */   
/*     */   public List<IcncDTO> getList() {
/*  46 */     return this.list;
/*     */   }
/*     */   
/*     */   public void setList(List<IcncDTO> list) {
/*  50 */     this.list = list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<IcncDTO> geticnc(Long aac001) throws AppException {
/*  60 */     HBSession sess = HBUtil.getHBSession();
/*  61 */     List<IcncDTO> icnclst = new ArrayList<IcncDTO>();
/*  62 */     Query query_icnc = sess.createQuery(" from Icnc a where a.aac001 =:aac001 ");
/*  63 */     query_icnc.setLong("aac001", aac001.longValue());
/*  64 */     List<Icnc> list_icnc = query_icnc.list();
/*  65 */     for (int i = 0; i < list_icnc.size(); i++) {
/*  66 */       IcncDTO dto = new IcncDTO();
/*  67 */       Icnc icnc = list_icnc.get(i);
/*  68 */       CopyEventBeanExtends.copy(icnc, dto);
/*  69 */       icnclst.add(dto);
/*     */     } 
/*  71 */     return icnclst;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(Long aaz002) throws AppException {
/*  76 */     HBSession sess = HBUtil.getHBSession();
/*  77 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  78 */     Date aae036 = (new SysCal()).getSysdate();
/*  79 */     Long aae002 = (new SysCal()).getOpym();
/*  80 */     String eaz035 = HBUtil.getSequence("SQ_EAZ035");
/*     */     
/*  82 */     Query query = sess.createQuery("from Icn8 a where a.id.aac001=:aac001");
/*  83 */     query.setLong("aac001", this.aac001.longValue());
/*  84 */     List<Icn8> list_Icn8 = query.list();
/*  85 */     Set<Long> dtolist = new HashSet<Long>();
/*  86 */     for (int i = 0; i < list_Icn8.size(); i++) {
/*  87 */       Integer start = Integer.valueOf(((Icn8)list_Icn8.get(i)).getId().getAae007().intValue());
/*  88 */       Integer end = Integer.valueOf(((Icn8)list_Icn8.get(i)).getId().getAae008().intValue());
/*  89 */       for (int m = start.intValue(); m <= end.intValue(); m = DateUtil.addMonths(m, 1)) {
/*  90 */         dtolist.add(new Long(m));
/*     */       }
/*     */     } 
/*     */     
/*  94 */     int months_222 = dtolist.size();
/*  95 */     Double nx_222 = Double.valueOf(Math.ceil(months_222 / 12.0D));
/*     */     
/*  97 */     for (int j = 0; j < this.list.size(); j++) {
/*  98 */       Integer start = Integer.valueOf(((IcncDTO)this.list.get(j)).getAae007().intValue());
/*  99 */       Integer end = Integer.valueOf(((IcncDTO)this.list.get(j)).getAae008().intValue());
/* 100 */       for (int m = start.intValue(); m <= end.intValue(); m = DateUtil.addMonths(m, 1)) {
/* 101 */         dtolist.add(new Long(m));
/*     */       }
/*     */     } 
/*     */     
/* 105 */     int sum = dtolist.size();
/* 106 */     Double months_resign = Double.valueOf(sum - Arith.mul(nx_222.doubleValue(), 12.0D));
/* 107 */     Double aae010 = Double.valueOf(0.0D);
/* 108 */     for (int k = 0; k < this.list.size(); k++) {
/* 109 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICNC");
/* 110 */       Icnc icnc = new Icnc();
/* 111 */       BeanUtil.propertyCopy(this.list.get(k), icnc);
/* 112 */       icnc.setAaz308(aaz308);
/* 113 */       icnc.setAae011(aae011);
/* 114 */       icnc.setAae036(aae036);
/* 115 */       icnc.setAae010(Long.valueOf(0L));
/* 116 */       if (k == this.list.size() - 1) {
/* 117 */         aae010 = Double.valueOf(Math.ceil(months_resign.longValue() / 12.0D));
/*     */         
/* 119 */         icnc.setAae010(Long.valueOf(aae010.longValue()));
/* 120 */         Query query_ac20 = sess.createQuery("from Ac20 a where a.aac001 =:aac001  and a.aae140 in ('12','17') order by a.aae140 asc");
/* 121 */         query_ac20.setLong("aac001", icnc.getAac001().longValue());
/* 122 */         List<Ac20> ac20Lst = query_ac20.list();
/* 123 */         for (int m = 0; m < 2; m++) {
/* 124 */           Ac43 ac43 = new Ac43();
/* 125 */           ac43.setAaz223(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ223"))));
/* 126 */           ac43.setAaa121("T20033");
/* 127 */           ac43.setEaz058(Long.valueOf(0L));
/* 128 */           ac43.setEaz035(Long.valueOf(Long.parseLong(eaz035)));
/* 129 */           ac43.setAaa027("330400");
/* 130 */           ac43.setAae002(aae002);
/* 131 */           ac43.setAae003(aae002);
/* 132 */           ac43.setAaa115("1");
/* 133 */           ac43.setAac001(icnc.getAac001());
/* 134 */           ac43.setAaz001(((Ac20)ac20Lst.get(0)).getAaz001());
/* 135 */           ac43.setEac002("0");
/* 136 */           ac43.setEac003(Long.valueOf(icnc.getAae010().longValue() * 12L));
/* 137 */           if (m == 0) {
/* 138 */             ac43.setAab033("1");
/* 139 */             ac43.setAaz157(((Ac20)ac20Lst.get(0)).getAaz157());
/* 140 */             ac43.setAaz159(((Ac20)ac20Lst.get(0)).getAaz159());
/* 141 */             ac43.setAae140("12");
/* 142 */             ac43.setAae020(Double.valueOf(0.0D));
/* 143 */             ac43.setAae021(Double.valueOf(0.0D));
/* 144 */             ac43.setAae022(Double.valueOf(500.0D * Math.ceil(months_resign.doubleValue() / 12.0D)));
/* 145 */             ac43.setAae023(Double.valueOf(0.0D));
/* 146 */             ac43.setAae058(Double.valueOf(0.0D));
/* 147 */             ac43.setAaz289(Long.valueOf(1201L));
/*     */           } else {
/* 149 */             ac43.setAab033("7");
/* 150 */             ac43.setAaz157(((Ac20)ac20Lst.get(1)).getAaz157());
/* 151 */             ac43.setAaz159(((Ac20)ac20Lst.get(1)).getAaz159());
/* 152 */             ac43.setAae140("17");
/* 153 */             ac43.setAae020(Double.valueOf(0.0D));
/* 154 */             ac43.setAae021(Double.valueOf(0.0D));
/* 155 */             ac43.setAae022(Double.valueOf(0.0D));
/* 156 */             ac43.setAae023(Double.valueOf(0.0D));
/* 157 */             ac43.setAae058(Double.valueOf(0.0D));
/* 158 */             ac43.setAaz289(Long.valueOf(1701L));
/*     */           } 
/* 160 */           ac43.setAic020(Double.valueOf(0.0D));
/* 161 */           ac43.setAae024(Double.valueOf(0.0D));
/* 162 */           ac43.setAae025(Double.valueOf(0.0D));
/* 163 */           ac43.setAae026(Double.valueOf(0.0D));
/* 164 */           ac43.setAae027(Double.valueOf(0.0D));
/* 165 */           ac43.setAae028(Double.valueOf(0.0D));
/* 166 */           ac43.setAae029(Double.valueOf(0.0D));
/* 167 */           ac43.setEac066("70");
/* 168 */           ac43.setAac013(((Ac20)ac20Lst.get(0)).getAac013());
/* 169 */           ac43.setAae017("0");
/* 170 */           ac43.setEzd001("00");
/* 171 */           ac43.setAaz308(icnc.getAaz308());
/* 172 */           ac43.setAae078("0");
/*     */           
/* 174 */           sess.save(ac43);
/*     */         } 
/*     */       } 
/* 177 */       sess.save(icnc);
/*     */     } 
/*     */     
/* 180 */     sess.flush();
/* 181 */     CallableStatement proc = null;
/*     */     try {
/* 183 */       proc = sess
/* 184 */         .connection()
/* 185 */         .prepareCall(
/* 186 */           "{ call Sbp_Denizenoldmgmt.p_Jubaocollection(?,?,?,?,?,?) }");
/*     */       
/* 188 */       proc.setLong(1, Long.parseLong(eaz035));
/* 189 */       proc.setString(2, DateUtil.dateToString(new Date(), "yyyyMM"));
/* 190 */       proc.setString(3, "T20090");
/* 191 */       proc.setString(4, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 192 */       proc.registerOutParameter(5, 4);
/* 193 */       proc.registerOutParameter(6, 12);
/* 194 */       proc.execute();
/* 195 */       Integer ret = Integer.valueOf(proc.getInt(5));
/* 196 */       String msg = proc.getString(6);
/* 197 */       if (ret.intValue() == -1) {
/* 198 */         throw new AppException(msg);
/*     */       }
/* 200 */       sess.flush();
/* 201 */     } catch (SQLException e) {
/* 202 */       throw new AppException("鐢熸垚ab10澶辫触", e);
/*     */     } finally {
/*     */       try {
/* 205 */         if (proc != null)
/* 206 */           proc.close(); 
/* 207 */       } catch (SQLException ex) {
/* 208 */         throw new AppException("", ex);
/*     */       } 
/*     */     } 
/*     */     
/*     */     try {
/* 213 */       proc = sess
/* 214 */         .connection()
/* 215 */         .prepareCall(
/* 216 */           "{ call Sbp_Denizenoldmgmt.p_Patifycollect_Peson(?,?,?,?) }");
/*     */       
/* 218 */       proc.setLong(1, Long.parseLong(eaz035));
/* 219 */       proc.setString(2, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 220 */       proc.registerOutParameter(3, 4);
/* 221 */       proc.registerOutParameter(4, 12);
/* 222 */       proc.execute();
/* 223 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 224 */       String msg = proc.getString(4);
/* 225 */       if (ret.intValue() == -1) {
/* 226 */         throw new AppException(msg);
/*     */       }
/* 228 */       sess.flush();
/* 229 */     } catch (SQLException e) {
/* 230 */       throw new AppException("鐢熸垚ad10澶辫触", e);
/*     */     } finally {
/*     */       try {
/* 233 */         if (proc != null)
/* 234 */           proc.close(); 
/* 235 */       } catch (SQLException ex) {
/* 236 */         throw new AppException("", ex);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save1(Long aaz002) throws AppException {
/* 244 */     HBSession sess = HBUtil.getHBSession();
/* 245 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 246 */     Date aae036 = (new SysCal()).getSysdate();
/* 247 */     Long aae002 = (new SysCal()).getOpym();
/* 248 */     String eaz035 = HBUtil.getSequence("SQ_EAZ035");
/*     */     
/* 250 */     Query query = sess.createQuery("from Icn8 a where a.id.aac001=:aac001");
/* 251 */     query.setLong("aac001", this.aac001.longValue());
/* 252 */     List<Icn8> list_Icn8 = query.list();
/* 253 */     Set<Long> dtolist = new HashSet<Long>();
/* 254 */     for (int i = 0; i < list_Icn8.size(); i++) {
/* 255 */       Integer start = Integer.valueOf(((Icn8)list_Icn8.get(i)).getId().getAae007().intValue());
/* 256 */       Integer end = Integer.valueOf(((Icn8)list_Icn8.get(i)).getId().getAae008().intValue());
/* 257 */       for (int m = start.intValue(); m <= end.intValue(); m = DateUtil.addMonths(m, 1)) {
/* 258 */         dtolist.add(new Long(m));
/*     */       }
/*     */     } 
/*     */     
/* 262 */     int months_222 = dtolist.size();
/* 263 */     Double nx_222 = Double.valueOf(Math.ceil(months_222 / 12.0D));
/*     */     
/* 265 */     for (int j = 0; j < this.list.size(); j++) {
/* 266 */       Integer start = Integer.valueOf(((IcncDTO)this.list.get(j)).getAae007().intValue());
/* 267 */       Integer end = Integer.valueOf(((IcncDTO)this.list.get(j)).getAae008().intValue());
/* 268 */       for (int m = start.intValue(); m <= end.intValue(); m = DateUtil.addMonths(m, 1)) {
/* 269 */         dtolist.add(new Long(m));
/*     */       }
/*     */     } 
/*     */     
/* 273 */     int sum = dtolist.size();
/* 274 */     Double months_resign = Double.valueOf(sum - Arith.mul(nx_222.doubleValue(), 12.0D));
/* 275 */     Double aae010 = Double.valueOf(0.0D);
/* 276 */     for (int k = 0; k < this.list.size(); k++) {
/* 277 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICNC");
/* 278 */       Icnc icnc = new Icnc();
/* 279 */       BeanUtil.propertyCopy(this.list.get(k), icnc);
/* 280 */       icnc.setAaz308(aaz308);
/* 281 */       icnc.setAae011(aae011);
/* 282 */       icnc.setAae036(aae036);
/* 283 */       icnc.setAae010(Long.valueOf(0L));
/* 284 */       if (k == this.list.size() - 1) {
/* 285 */         aae010 = Double.valueOf(Math.ceil(months_resign.longValue() / 12.0D));
/*     */         
/* 287 */         icnc.setAae010(Long.valueOf(aae010.longValue()));
/* 288 */         Query query_ac20 = sess.createQuery("from Ac20 a where a.aac001 =:aac001  and a.aae140 in ('12','17') order by a.aae140 asc");
/* 289 */         query_ac20.setLong("aac001", icnc.getAac001().longValue());
/* 290 */         List<Ac20> ac20Lst = query_ac20.list();
/* 291 */         for (int m = 0; m < 2; m++) {
/* 292 */           Ac43 ac43 = new Ac43();
/* 293 */           ac43.setAaz223(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ223"))));
/* 294 */           ac43.setAaa121("T20033");
/* 295 */           ac43.setEaz058(Long.valueOf(0L));
/* 296 */           ac43.setEaz035(Long.valueOf(Long.parseLong(eaz035)));
/* 297 */           ac43.setAaa027("330400");
/* 298 */           ac43.setAae002(aae002);
/* 299 */           ac43.setAae003(aae002);
/* 300 */           ac43.setAaa115("1");
/* 301 */           ac43.setAac001(icnc.getAac001());
/* 302 */           ac43.setAaz001(((Ac20)ac20Lst.get(0)).getAaz001());
/* 303 */           ac43.setEac002("0");
/* 304 */           ac43.setEac003(Long.valueOf(icnc.getAae010().longValue() * 12L));
/* 305 */           if (m == 0) {
/* 306 */             ac43.setAab033("1");
/* 307 */             ac43.setAaz157(((Ac20)ac20Lst.get(0)).getAaz157());
/* 308 */             ac43.setAaz159(((Ac20)ac20Lst.get(0)).getAaz159());
/* 309 */             ac43.setAae140("12");
/* 310 */             ac43.setAae020(Double.valueOf(0.0D));
/* 311 */             ac43.setAae021(Double.valueOf(0.0D));
/* 312 */             ac43.setAae022(Double.valueOf(500.0D * Math.ceil(months_resign.doubleValue() / 12.0D)));
/* 313 */             ac43.setAae023(Double.valueOf(0.0D));
/* 314 */             ac43.setAae058(Double.valueOf(0.0D));
/* 315 */             ac43.setAaz289(Long.valueOf(1201L));
/*     */           } else {
/* 317 */             ac43.setAab033("7");
/* 318 */             ac43.setAaz157(((Ac20)ac20Lst.get(1)).getAaz157());
/* 319 */             ac43.setAaz159(((Ac20)ac20Lst.get(1)).getAaz159());
/* 320 */             ac43.setAae140("17");
/* 321 */             ac43.setAae020(Double.valueOf(0.0D));
/* 322 */             ac43.setAae021(Double.valueOf(0.0D));
/* 323 */             ac43.setAae022(Double.valueOf(0.0D));
/* 324 */             ac43.setAae023(Double.valueOf(0.0D));
/* 325 */             ac43.setAae058(Double.valueOf(0.0D));
/* 326 */             ac43.setAaz289(Long.valueOf(1701L));
/*     */           } 
/* 328 */           ac43.setAic020(Double.valueOf(0.0D));
/* 329 */           ac43.setAae024(Double.valueOf(0.0D));
/* 330 */           ac43.setAae025(Double.valueOf(0.0D));
/* 331 */           ac43.setAae026(Double.valueOf(0.0D));
/* 332 */           ac43.setAae027(Double.valueOf(0.0D));
/* 333 */           ac43.setAae028(Double.valueOf(0.0D));
/* 334 */           ac43.setAae029(Double.valueOf(0.0D));
/* 335 */           ac43.setEac066("70");
/* 336 */           ac43.setAac013(((Ac20)ac20Lst.get(0)).getAac013());
/* 337 */           ac43.setAae017("0");
/* 338 */           ac43.setEzd001("00");
/* 339 */           ac43.setAaz308(icnc.getAaz308());
/* 340 */           ac43.setAae078("1");
/* 341 */           ac43.setAae079(DateUtil.stringToDate(DateUtil.sysDateToNum().toString().substring(0, 8), "yyyyMMdd"));
/* 342 */           sess.save(ac43);
/*     */         } 
/*     */       } 
/* 345 */       sess.save(icnc);
/*     */     } 
/*     */     
/* 348 */     sess.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void delete(Long aac001) throws AppException {
/* 355 */     HBSession sess = HBUtil.getHBSession();
/* 356 */     Query query = sess.createQuery("from Icnc a where a.aac001=:aac001");
/* 357 */     query.setLong("aac001", aac001.longValue());
/* 358 */     List<Icnc> list = query.list();
/* 359 */     for (Icnc icnc : list) {
/* 360 */       sess.delete(icnc);
/*     */     }
/* 362 */     query = sess.createQuery("from Ac43 a where a.aac001=:aac001 and a.aaa121='T20033' and a.aae140 in ('12','17')");
/* 363 */     query.setLong("aac001", aac001.longValue());
/* 364 */     List<Ac43> list_ac43 = query.list();
/* 365 */     for (Ac43 ac43 : list_ac43) {
/* 366 */       sess.delete(ac43);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int calc() throws AppException {
/* 376 */     HBSession sess = HBUtil.getHBSession();
/* 377 */     Query query = sess.createQuery("from Icn8 a where a.id.aac001=:aac001");
/* 378 */     query.setLong("aac001", this.aac001.longValue());
/* 379 */     List<Icn8> list = query.list();
/* 380 */     Long months = Long.valueOf(0L);
/* 381 */     for (Icn8 i : list) {
/* 382 */       months = Long.valueOf(months.longValue() + i.getAae009().longValue());
/*     */     }
/* 384 */     Long month = Long.valueOf(months.longValue() % 12L);
/* 385 */     Double jw_222 = Double.valueOf(Math.ceil(month.longValue() / 12.0D));
/* 386 */     return jw_222.intValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateYear(Long aac001) throws AppException {
/* 391 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 393 */     Query query = sess.createQuery("from Icn8 a where a.id.aac001=:aac001");
/* 394 */     query.setLong("aac001", aac001.longValue());
/* 395 */     List<Icn8> list_Icn8 = query.list();
/* 396 */     Set<Long> dtolist = new HashSet<Long>();
/* 397 */     for (int i = 0; i < list_Icn8.size(); i++) {
/* 398 */       Integer start = Integer.valueOf(((Icn8)list_Icn8.get(i)).getId().getAae007().intValue());
/* 399 */       Integer end = Integer.valueOf(((Icn8)list_Icn8.get(i)).getId().getAae008().intValue());
/* 400 */       for (int k = start.intValue(); k <= end.intValue(); k = DateUtil.addMonths(k, 1)) {
/* 401 */         dtolist.add(new Long(k));
/*     */       }
/*     */     } 
/*     */     
/* 405 */     int months_222 = dtolist.size();
/*     */     
/* 407 */     Double nx_222 = Double.valueOf(Math.ceil(months_222 / 12.0D));
/*     */     
/* 409 */     query = sess.createQuery("from Icnc a where a.aac001=:aac001");
/* 410 */     query.setLong("aac001", aac001.longValue());
/* 411 */     List<Icnc> list_Icnc = query.list();
/* 412 */     for (int j = 0; j < list_Icnc.size(); j++) {
/* 413 */       Integer start = Integer.valueOf(((Icnc)list_Icnc.get(j)).getAae007().intValue());
/* 414 */       Integer end = Integer.valueOf(((Icnc)list_Icnc.get(j)).getAae008().intValue());
/* 415 */       for (int k = start.intValue(); k <= end.intValue(); k = DateUtil.addMonths(k, 1)) {
/* 416 */         dtolist.add(new Long(k));
/*     */       }
/*     */     } 
/*     */     
/* 420 */     int sum = dtolist.size();
/* 421 */     Double months_resign = Double.valueOf(sum - Arith.mul(nx_222.doubleValue(), 12.0D));
/* 422 */     Double aae010 = Double.valueOf(Math.ceil(months_resign.longValue() / 12.0D));
/*     */     
/* 424 */     query = sess.createQuery("from Icnc a where a.aac001=:aac001 and a.aae010<>0");
/* 425 */     query.setLong("aac001", aac001.longValue());
/* 426 */     Icnc icnc = (Icnc)query.uniqueResult();
/* 427 */     icnc.setAae010(Long.valueOf(aae010.longValue()));
/* 428 */     sess.update(icnc);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\JubaoResignMonthRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
