/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.alertretirebzd;
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.AlertRetireDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.RetireInfoDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac43DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredContrApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac13;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac14;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kc54;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterbenefitConfirmEventBS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.ResultSet;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class AlertRetireEbentBS extends BSSupport {
/*     */   private List<Ac05> ac05List;
/*     */   
/*     */   public Long getAic001() {
/*  56 */     return this.aic001;
/*     */   } private Long aaz308_all; private Long aic001;
/*     */   public void setAic001(Long aic001) {
/*  59 */     this.aic001 = aic001;
/*     */   }
/*     */   public AlertRetireEbentBS() {
/*  62 */     if (this.ac05List == null) {
/*  63 */       this.ac05List = new ArrayList<Ac05>();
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
/*     */   public Boolean checkRetire(Long aac001, Long ym) throws AppException, SQLException {
/*  77 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  79 */     if (ym.equals((new SysCal()).getOpym())) {
/*     */       
/*  81 */       Query query = sess.createQuery("select a from Ac20 a,Ab01 b where a.aac001=" + aac001 + " and a.aae140='10' and a.aaz001=b.aaz001 and b.eab014='0' and a.aab033='2' " + 
/*  82 */           " and not exists (select c from Ac43 c where  c.aae140='10' and a.aac001=c.aac001 and c.eac003<>0 and c.aac001=" + aac001 + " and c.aae003 =" + ym + ")");
/*  83 */       if (query.list().size() >= 1) {
/*  84 */         return Boolean.valueOf(true);
/*     */       }
/*  86 */       return Boolean.valueOf(false);
/*     */     } 
/*     */     
/*  89 */     return Boolean.valueOf(false);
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
/*     */   public Long get98nx(Long aac001) throws AppException, SQLException {
/* 105 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 107 */     CommonQueryBS query2 = new CommonQueryBS();
/* 108 */     query2.setConnection(sess.connection());
/* 109 */     query2.setQuerySQL("select nvl(sum(aic079),0) as aic079 from Ica5 where aac001=" + aac001 + " and aae140 in (10,11)  and aae001<1998");
/* 110 */     Vector<?> vector1 = query2.query();
/* 111 */     Iterator<?> iterator1 = vector1.iterator();
/* 112 */     Long tong = Long.valueOf(0L);
/* 113 */     while (iterator1.hasNext()) {
/* 114 */       HashMap tmp = (HashMap)iterator1.next();
/* 115 */       tong = Long.valueOf(tmp.get("aic079").toString());
/*     */     } 
/* 117 */     return tong;
/*     */   }
/*     */ 
/*     */   
/*     */   public Long mrdz(Long aac001, Long ym) throws AppException, SQLException {
/* 122 */     HBSession sess = HBUtil.getHBSession();
/* 123 */     long mrdz = 0L;
/* 124 */     Long ym1 = (new SysCal()).getOpym();
/* 125 */     String sql3 = "select nvl(sum(b.eac003), 0) mrdz  from Ac43 b where b.aae140 = 20 and aac001=" + aac001 + " and b.eac002 = '0' and b.aae017 = '0'  and b.aae078 = '0' and aaa115='1' and b.aae003 =(SELECT MAX(AAE003) FROM AC43 WHERE AAE140=20 AND AAC001=B.AAC001 and aaa115 = '1' and b.eac002 = '0' and b.aae017 = '0') and aae003>= sbp_public.f_Add_Month(" + ym1 + ", -2) and aae003<=" + ym;
/* 126 */     CommonQueryBS query3 = new CommonQueryBS();
/* 127 */     query3.setConnection(sess.connection());
/* 128 */     query3.setQuerySQL(sql3.toString());
/* 129 */     Vector<?> vector3 = query3.query();
/* 130 */     Iterator<?> iterator3 = vector3.iterator();
/* 131 */     while (iterator3.hasNext()) {
/* 132 */       HashMap tmp = (HashMap)iterator3.next();
/* 133 */       mrdz = Long.valueOf(tmp.get("mrdz").toString()).longValue();
/*     */     } 
/* 135 */     return Long.valueOf(mrdz);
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
/*     */   public Long getYlnx(Long aac001, Long ym) throws AppException, SQLException {
/* 150 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 152 */     Query query = sess.createQuery("from Ac02 a where a.aac001=" + aac001 + " and a.aae140='10'");
/* 153 */     Ac02 ac02 = (Ac02)query.uniqueResult();
/* 154 */     if (ac02 != null) {
/* 155 */       (new EnterbenefitConfirmEventBS()).newElementInfo(ac02.getAac001(), ym);
/* 156 */       PreparedStatement ps = sess.connection().prepareStatement("select sbp_benefitpay.f_calclandrealmonths(?,?,?) from dual");
/* 157 */       ps.setLong(1, aac001.longValue());
/* 158 */       ps.setLong(2, ac02.getAaz159().longValue());
/* 159 */       ps.setLong(3, ac02.getAic001().longValue());
/* 160 */       setAic001(ac02.getAic001());
/* 161 */       ResultSet rs = ps.executeQuery();
/* 162 */       Long value = null;
/* 163 */       if (rs.next())
/* 164 */         value = Long.valueOf(rs.getLong(1)); 
/* 165 */       if (rs != null)
/* 166 */         rs.close(); 
/* 167 */       if (ps != null)
/* 168 */         ps.close(); 
/* 169 */       return Long.valueOf(value.longValue() + ac02.getAic001().longValue());
/*     */     } 
/* 171 */     return Long.valueOf(0L);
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
/*     */   public Long getYbnx(Long aac001) throws AppException, SQLException {
/* 186 */     HBSession sess = HBUtil.getHBSession();
/* 187 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='ZHNX'");
/* 188 */     query_ac10.setLong("aac001", aac001.longValue());
/* 189 */     if (query_ac10.list().size() > 0) {
/* 190 */       Ac10 ac10 = query_ac10.list().get(0);
/* 191 */       Long tzqyf = get98nx(aac001);
/* 192 */       if (tzqyf.longValue() > 0L) {
/* 193 */         return Long.valueOf(Long.valueOf(ac10.getAac156()).longValue() + tzqyf.longValue());
/*     */       }
/* 195 */       return Long.valueOf(ac10.getAac156());
/*     */     } 
/*     */     
/* 198 */     Long aaz159 = Long.valueOf(0L);
/* 199 */     Query query = sess.createQuery("from Ac02 a where a.aac001=" + aac001 + " and a.aae140='20'");
/* 200 */     Ac02 ac02 = (Ac02)query.uniqueResult();
/* 201 */     if (ac02 != null) {
/* 202 */       aaz159 = ac02.getAaz159();
/*     */     } else {
/*     */       
/* 205 */       aaz159 = Long.valueOf(0L);
/*     */     } 
/* 207 */     PreparedStatement ps = sess.connection().prepareStatement("select sbm_medcare.f_calcmedmonths(?,?,?) from dual");
/* 208 */     ps.setLong(1, aac001.longValue());
/* 209 */     ps.setLong(2, aaz159.longValue());
/* 210 */     ps.setLong(3, getAic001().longValue());
/* 211 */     ResultSet rs = ps.executeQuery();
/* 212 */     Long value = null;
/* 213 */     if (rs.next())
/* 214 */       value = Long.valueOf(rs.getLong(1)); 
/* 215 */     if (rs != null)
/* 216 */       rs.close(); 
/* 217 */     if (ps != null)
/* 218 */       ps.close(); 
/* 219 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getYlstnx(Long aac001) throws AppException, SQLException {
/* 226 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 228 */     Query query = sess.createQuery("from Ac02 a where a.aac001=" + aac001 + " and a.aae140='10'");
/* 229 */     Ac02 ac02 = (Ac02)query.uniqueResult();
/* 230 */     if (ac02 != null) {
/* 231 */       return ac02.getAic001();
/*     */     }
/* 233 */     return Long.valueOf(0L);
/*     */   }
/*     */ 
/*     */   
/*     */   public Long getYlnx15(Long aac001) throws AppException, SQLException {
/* 238 */     HBSession sess = HBUtil.getHBSession();
/* 239 */     CommonQueryBS query = new CommonQueryBS();
/* 240 */     query.setConnection(sess.connection());
/* 241 */     String sql = "Select Nvl(Sum(Eac003), 0) nx From (Select Distinct Aae003, Eac003 From Ac43 Where Aac001 = " + 
/*     */ 
/*     */       
/* 244 */       aac001 + 
/* 245 */       " And Aae140 In ('10', '11', '13')" + 
/* 246 */       " And Eac002 = '0'" + 
/* 247 */       " And Aae017 = '0'" + 
/* 248 */       " and aae078='1'" + 
/* 249 */       " And Aae003 >= 201501)";
/* 250 */     query.setQuerySQL(sql);
/* 251 */     Vector<?> vector = query.query();
/* 252 */     Iterator<?> iterator = vector.iterator();
/* 253 */     Long Ylnx15 = Long.valueOf(0L);
/* 254 */     if (iterator.hasNext()) {
/* 255 */       HashMap tmp = (HashMap)iterator.next();
/* 256 */       Ylnx15 = Long.valueOf(tmp.get("nx").toString());
/*     */     } 
/* 258 */     return Ylnx15;
/*     */   }
/*     */   
/*     */   public Long getYbnx15(Long aac001) throws AppException, SQLException {
/* 262 */     HBSession sess = HBUtil.getHBSession();
/* 263 */     CommonQueryBS query = new CommonQueryBS();
/* 264 */     query.setConnection(sess.connection());
/* 265 */     Long aaz159 = Long.valueOf(0L);
/* 266 */     Query query1 = sess.createQuery("from Ac02 a where a.aac001=" + aac001 + " and a.aae140='20'");
/* 267 */     Ac02 ac02 = (Ac02)query1.uniqueResult();
/* 268 */     if (ac02 != null) {
/* 269 */       aaz159 = ac02.getAaz159();
/*     */     } else {
/*     */       
/* 272 */       aaz159 = Long.valueOf(0L);
/*     */     } 
/* 274 */     String sql = "Select Nvl(Sum(a.Eac003), 0) nx1 From Ac43 a Where a.aaz159 = " + 
/*     */       
/* 276 */       aaz159 + 
/* 277 */       "  And a.Aae017 = '0'" + 
/* 278 */       "  And a.Eac002 = '0'" + 
/* 279 */       "  And a.Aae078 <> '0'" + 
/* 280 */       "  And Aae003 >= 201501";
/*     */     
/* 282 */     String sql1 = "SELECT count(1) nx2 FROM ac43 a Where a.aaz159 = " + 
/*     */       
/* 284 */       aaz159 + 
/* 285 */       " And a.Aae017 = '0'" + 
/* 286 */       " And a.Eac002 = '0'" + 
/* 287 */       " And a.Aae078 = '0'" + 
/* 288 */       " and aae003 =(SELECT MAX(aae003) FROM AC43 WHERE aaz159=" + aaz159 + ")";
/* 289 */     query.setQuerySQL(sql);
/* 290 */     Vector<?> vector = query.query();
/* 291 */     Iterator<?> iterator = vector.iterator();
/* 292 */     Long Ybnx15 = Long.valueOf(0L);
/* 293 */     Long Ybnx151 = Long.valueOf(0L);
/* 294 */     if (iterator.hasNext()) {
/* 295 */       HashMap tmp = (HashMap)iterator.next();
/* 296 */       Ybnx151 = Long.valueOf(tmp.get("nx1").toString());
/*     */     } 
/* 298 */     query.setQuerySQL(sql1);
/* 299 */     Vector<?> vector1 = query.query();
/* 300 */     Iterator<?> iterator1 = vector1.iterator();
/* 301 */     Long Ybnx152 = Long.valueOf(0L);
/* 302 */     if (iterator1.hasNext()) {
/* 303 */       HashMap tmp = (HashMap)iterator1.next();
/* 304 */       Ybnx152 = Long.valueOf(tmp.get("nx2").toString());
/*     */     } 
/* 306 */     Ybnx15 = Long.valueOf(Ybnx151.longValue() + Ybnx152.longValue());
/* 307 */     return Ybnx15;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getmonth(Long end) {
/* 313 */     String nf = String.valueOf(end).substring(0, 4);
/* 314 */     String yf = String.valueOf(end).substring(4, 6);
/* 315 */     long ljyf = (Long.valueOf(nf).longValue() - 2015L) * 12L + Long.valueOf(yf).longValue() - 1L;
/* 316 */     return Long.valueOf(ljyf);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean check(Long aac001) throws AppException {
/* 326 */     HBSession sess = HBUtil.getHBSession();
/* 327 */     Query query = sess.createQuery(" from Kc51 a where a.aac001 =:aac001 and a.eae020 = '20' and a.akc021 like '2%' and a.aae100 = '1' and to_char(sysdate, 'yyyymmdd') between a.aae030 and nvl(a.aae031, 99999999)");
/* 328 */     query.setLong("aac001", aac001.longValue());
/* 329 */     List<Kc51> list = query.list();
/* 330 */     if (list.size() > 0) {
/*     */       
/* 332 */       query = sess.createQuery(" from Ac25 a where a.aac001 =:aac001 and a.aae140 = '20' and   a.aac031 = '1' ");
/* 333 */       query.setLong("aac001", aac001.longValue());
/* 334 */       List<Ac25> list_Ac25 = query.list();
/* 335 */       if (list_Ac25.size() > 0) {
/* 336 */         return Boolean.valueOf(true);
/*     */       }
/* 338 */       return Boolean.valueOf(false);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 343 */     return Boolean.valueOf(false);
/*     */   }
/*     */   public void audit(Long aaz002) throws AppException {
/* 346 */     SysCal syscal = new SysCal();
/* 347 */     Boolean medstop = Boolean.valueOf(false);
/* 348 */     HBSession session = HBUtil.getHBSession();
/* 349 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 350 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 351 */     List<Ac20> list = new ArrayList<Ac20>();
/* 352 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 353 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 354 */     for (int i = 0; i < this.ac05List.size(); i++) {
/* 355 */       Query query_ac02 = session.createQuery("from Ac02 a where a.aaz159=:aaz159");
/* 356 */       query_ac02.setLong("aaz159", ((Ac05)this.ac05List.get(i)).getAaz159().longValue());
/* 357 */       List<Ac02> ac02Lst = query_ac02.list();
/* 358 */       Ac02 ac02 = ac02Lst.get(0);
/* 359 */       Ac02DTO ac02dto = new Ac02DTO();
/* 360 */       CopyEventBeanExtends.copy(ac02, ac02dto);
/* 361 */       ac02dto.setEac070("1");
/* 362 */       ac02dto.setEaz132("4");
/* 363 */       ac02dto.setEac040("4");
/* 364 */       ac02dto.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 365 */       ac02dto.setAaz308(((Ac05)this.ac05List.get(i)).getAaz308());
/* 366 */       ac02dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 367 */       ac02dto.setAae036(HBUtil.getSysdate());
/* 368 */       Ac02DTO ac02_new = new Ac02DTO();
/* 369 */       CopyEventBeanExtends.copy(ac02dto, ac02_new);
/* 370 */       list_ac02.add(ac02_new);
/*     */ 
/*     */       
/* 373 */       Query query_ac20two = session.createQuery("from Ac20 a where a.aaz159=:aaz159 ");
/* 374 */       query_ac20two.setLong("aaz159", ((Ac05)this.ac05List.get(i)).getAaz159().longValue());
/* 375 */       List<Ac20> ac20Lsts = query_ac20two.list();
/* 376 */       if (ac20Lsts != null && !ac20Lsts.isEmpty()) {
/* 377 */         list.add(ac20Lsts.get(0));
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 382 */       Query query_ac20 = session.createQuery("from Ac20 a where a.aaz159=:aaz159 and a.aac031 in ('1','2')");
/* 383 */       query_ac20.setLong("aaz159", ((Ac05)this.ac05List.get(i)).getAaz159().longValue());
/* 384 */       List<Ac20> ac20Lst = query_ac20.list();
/* 385 */       if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 386 */         for (int j = 0; j < ac20Lst.size(); j++) {
/* 387 */           Ac20 ac20 = ac20Lst.get(j);
/* 388 */           if (!ac20.getAae140().substring(0, 1).equals("2")) {
/* 389 */             Ac20DTO ac20dto = new Ac20DTO();
/* 390 */             CopyEventBeanExtends.copy(ac20, ac20dto);
/* 391 */             ac20dto.setAac031("3");
/* 392 */             ac20dto.setEaz132("4");
/* 393 */             ac20dto.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 394 */             ac20dto.setAaz308(((Ac05)this.ac05List.get(i)).getAaz308());
/* 395 */             ac20dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 396 */             ac20dto.setAae036(HBUtil.getSysdate());
/* 397 */             list_ac20.add(ac20dto);
/*     */           } else {
/*     */             
/* 400 */             Long aaz001 = ((Ac20)ac20Lst.get(j)).getAaz001();
/* 401 */             if (aaz001.longValue() != 0L && ppbs.getEab014(aaz001).equalsIgnoreCase("8")) {
/* 402 */               Query query = session.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AIC003'").setLong("aac001", ((Ac20)ac20Lst.get(j)).getAac001().longValue());
/* 403 */               Ac10 ac10 = (Ac10)query.uniqueResult();
/* 404 */               if (ac10 != null && Long.valueOf(ac10.getAac156()).longValue() > 0L) {
/*     */                 
/* 406 */                 medstop = Boolean.valueOf(true);
/* 407 */                 Ac20DTO ac20dto = new Ac20DTO();
/* 408 */                 CopyEventBeanExtends.copy(ac20, ac20dto);
/* 409 */                 ac20dto.setAac031("3");
/* 410 */                 ac20dto.setEaz132("4");
/* 411 */                 ac20dto.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 412 */                 ac20dto.setAaz308(((Ac05)this.ac05List.get(i)).getAaz308());
/* 413 */                 ac20dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 414 */                 ac20dto.setAae036(HBUtil.getSysdate());
/* 415 */                 list_ac20.add(ac20dto);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       }
/* 421 */       Query query_ac25 = session.createQuery("from Ac25 a where a.aaz159=:aaz159 and a.aac031 in ('1','2')");
/* 422 */       query_ac25.setLong("aaz159", ((Ac05)this.ac05List.get(i)).getAaz159().longValue());
/* 423 */       List<Ac25> ac25Lst = query_ac25.list();
/* 424 */       if (ac25Lst != null && !ac25Lst.isEmpty()) {
/* 425 */         for (int j = 0; j < ac25Lst.size(); j++) {
/* 426 */           Ac25 ac25 = ac25Lst.get(j);
/* 427 */           if (!ac25.getAae140().substring(0, 1).equals("2")) {
/* 428 */             Ea31 ea31 = new Ea31();
/* 429 */             CopyEventBeanExtends.copy(ac25, ea31);
/* 430 */             ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 431 */             ea31.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 432 */             ea31.setAae002(syscal.getOpym());
/* 433 */             session.save(ea31);
/* 434 */             Ac20DTO ac20dto = new Ac20DTO();
/* 435 */             CopyIgnoreProperty.copy(ac25, ac20dto);
/* 436 */             ac25.setAac031("3");
/* 437 */             ac25.setEaz132("4");
/* 438 */             ac25.setAaz308(((Ac05)this.ac05List.get(i)).getAaz308());
/* 439 */             ac25.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 440 */             ac25.setAae036(HBUtil.getSysdate());
/* 441 */             ac25.setAae002(syscal.getOpym());
/* 442 */             session.update(ac25);
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 450 */     if (this.aaz308_all != null) {
/* 451 */       String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 452 */       Long aae002 = Long.valueOf(0L);
/* 453 */       String aaa121 = "A20022";
/* 454 */       aae002 = syscal.getOpym();
/*     */       try {
/* 456 */         CallableStatement proc = session.connection().prepareCall(
/* 457 */             "{call SBP_FUNDCOLLECT.p_Backfee(?,?,?,?,?,?)}");
/* 458 */         proc.setLong(1, this.aaz308_all.longValue());
/* 459 */         proc.setLong(2, aae002.longValue());
/* 460 */         proc.setString(3, aaa121);
/* 461 */         proc.setString(4, aae011);
/* 462 */         proc.registerOutParameter(5, 4);
/* 463 */         proc.registerOutParameter(6, 12);
/* 464 */         proc.execute();
/* 465 */         int return_ret = proc.getInt(5);
/* 466 */         String return_msg = proc.getString(6);
/* 467 */         proc.close();
/* 468 */         if (return_ret == -1) {
/* 469 */           throw new AppException(return_msg);
/*     */         }
/* 471 */       } catch (Exception e) {
/* 472 */         throw new AppException("璋冪敤鍩洪噾閫€杩樺瓨鍌ㄨ繃绋嬪紓甯?, e);
/*     */       } 
/*     */     } 
/* 475 */     session.flush();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 482 */     Long systime = syscal.getOpym();
/* 483 */     Long aae0351 = ((Ac05)this.ac05List.get(0)).getAae035();
/*     */ 
/*     */     
/* 486 */     DeferredContrApplyBS dcbs = new DeferredContrApplyBS();
/* 487 */     SubsequentCollectionDTO scdto = new SubsequentCollectionDTO();
/* 488 */     String date = DateUtil.dateToNormalString(syscal.getSysdate());
/* 489 */     Long aae030 = Long.valueOf(String.valueOf(date.substring(0, 4)) + date.substring(5, 7) + date.substring(8, 10));
/* 490 */     scdto.setSno(aaz002);
/* 491 */     if (list != null && !list.isEmpty()) {
/* 492 */       for (int j = 0; j < list.size(); j++) {
/* 493 */         String aae140 = ((Ac20)list.get(j)).getAae140();
/*     */         
/* 495 */         Long aaz001 = ((Ac20)list.get(j)).getAaz001();
/* 496 */         String aac031 = ((Ac20)list.get(j)).getAac031();
/* 497 */         String aab033 = ((Ac20)list.get(j)).getAab033();
/* 498 */         if (ppbs.getEab014(aaz001).equalsIgnoreCase("0") && (aae0351.longValue() > systime.longValue() || aae0351.longValue() == systime.longValue()) && (
/* 499 */           aac031.equalsIgnoreCase("1") || aac031.equalsIgnoreCase("2")) && aab033.equals("2")) {
/* 500 */           PropertyAlterDTO propertydto = ppbs.getPersonInfotoo(((Ac20)list.get(0)).getAac001(), aaz001);
/* 501 */           List<Ac43DTO> ac43Lst = ppbs.getLasttime(((Ac20)list.get(j)).getAaz159(), aae0351);
/* 502 */           if (ac43Lst == null || ac43Lst.isEmpty()) {
/* 503 */             scdto.setEaa035("1");
/* 504 */             scdto.setAaa115("1");
/* 505 */             scdto.setAab033(aab033);
/* 506 */             scdto.setAaa121("A20031");
/* 507 */             if (propertydto.getEab014().equals("0")) {
/* 508 */               scdto.setEaz133("1");
/*     */ 
/*     */ 
/*     */               
/* 512 */               scdto.setParameters(((Ac20)list.get(j)).getAaz159(), ((Ac20)list.get(j)).getAaz157(), aaz001, ((Ac20)list.get(j)).getAac001(), propertydto.getAac003(), ((Ac20)list.get(j)).getAae140(), ((Ac20)list.get(j)).getEzd001(), ((Ac20)list.get(j)).getAic020().doubleValue(), ((Ac20)list.get(j)).getAic020().doubleValue(), aab033, syscal.getOpym(), aae0351);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 519 */       if (scdto.getList() != null && !scdto.getList().isEmpty()) {
/* 520 */         dcbs.saveRetire(aaz002, scdto);
/* 521 */         (new DeferredContrApplyBS(aaz002)).auditRetire(aae030);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 531 */     session.flush();
/*     */ 
/*     */     
/* 534 */     if (list_ac20 == null || list_ac20.isEmpty()) {
/* 535 */       bs.insuredRelationMaintain(list_ac02, null, (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     } else {
/* 537 */       bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 538 */       bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     } 
/*     */     
/* 541 */     session.flush();
/*     */     
/* 543 */     (new BenefitPublicBS()).createElementInfo(((Ac02DTO)list_ac02.get(0)).getAac001(), aaz002, aae0351);
/*     */     
/* 545 */     int l = 0;
/* 546 */     for (int k = 0; k < list_ac02.size(); k++) {
/* 547 */       if (((Ac02DTO)list_ac02.get(k)).getAae140().equalsIgnoreCase("20") || ((Ac02DTO)list_ac02.get(k)).getAae140().equalsIgnoreCase("10") || ((Ac02DTO)list_ac02.get(k)).getAae140().equalsIgnoreCase("11") || ((Ac02DTO)list_ac02.get(k)).getAae140().equalsIgnoreCase("13") || ((Ac02DTO)list_ac02.get(k)).getAae140().equalsIgnoreCase("16") || ((Ac02DTO)list_ac02.get(k)).getAae140().equalsIgnoreCase("12")) {
/* 548 */         l = 1;
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 553 */     if (l == 1) {
/* 554 */       Query query_ac10 = session.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AIC162'");
/* 555 */       query_ac10.setLong("aac001", ((Ac02DTO)list_ac02.get(0)).getAac001().longValue());
/* 556 */       List<Ac10> list_ac10 = query_ac10.list();
/* 557 */       if (list_ac10 != null && !list_ac10.isEmpty()) {
/* 558 */         Ac10 ac10 = list_ac10.get(0);
/* 559 */         ac10.setAac156(String.valueOf(((Ac05)this.ac05List.get(0)).getAae035()));
/* 560 */         session.update(ac10);
/*     */       } else {
/* 562 */         Ac10 ac10 = new Ac10();
/* 563 */         ac10.setAac001(((Ac02DTO)list_ac02.get(0)).getAac001());
/* 564 */         ac10.setAac155("AIC162");
/* 565 */         ac10.setAac156(String.valueOf(((Ac05)this.ac05List.get(0)).getAae035()));
/* 566 */         ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 567 */         session.save(ac10);
/*     */       } 
/*     */     } 
/*     */     
/* 571 */     if (medstop.booleanValue()) {
/* 572 */       String akc021; ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 573 */       PeopertyDTO dto_old = sxAlter.getPeopertyDTO(((Ac20)list.get(0)).getAac001());
/* 574 */       Date aae035 = DateUtil.compactStringToDate(String.valueOf(syscal.getOpym() + "01"));
/*     */       
/*     */       try {
/* 577 */         akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(((Ac20)list.get(0)).getAac001()), "2", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 578 */       } catch (Exception e) {
/* 579 */         throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */       } 
/* 581 */       if (akc021 != null) {
/* 582 */         if (dto_old.getAkc021() != null && !dto_old.getAkc021().equals("akc021")) {
/* 583 */           Query query_ac10 = session.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 584 */           query_ac10.setLong("aac001", ((Ac20)list.get(0)).getAac001().longValue());
/* 585 */           Ac10 ac10 = query_ac10.list().get(0);
/* 586 */           ac10.setAac156(akc021);
/* 587 */           session.update(ac10);
/* 588 */         } else if (dto_old.getAkc021() == null) {
/* 589 */           Ac10 ac10 = new Ac10();
/* 590 */           ac10.setAac155("AKC021");
/* 591 */           ac10.setAac156(akc021);
/* 592 */           ac10.setAac001(((Ac20)list.get(0)).getAac001());
/* 593 */           ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 594 */           session.save(ac10);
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
/* 611 */     Query query_ac05 = HBUtil.getHBSession().createQuery(
/* 612 */         "from Ac05 a where a.aaz308=:aaz308");
/* 613 */     query_ac05.setLong("aaz308", aaz308.longValue());
/* 614 */     List<Ac05> list = query_ac05.list();
/* 615 */     if (list != null && !list.isEmpty())
/* 616 */       this.ac05List.addAll(list); 
/*     */   }
/*     */   
/*     */   public void load1(Long aaz308) throws AppException {
/* 620 */     if (this.aaz308_all == null) {
/* 621 */       this.aaz308_all = new Long(aaz308.longValue());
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
/*     */   public Object save(AlertRetireDTO dto) throws AppException {
/* 640 */     HBSession sess = HBUtil.getHBSession();
/* 641 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 642 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 643 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 644 */     SysCal syscal = new SysCal();
/* 645 */     eventDto.setAaz002(dto.getAaz002());
/* 646 */     eventDto.setAaz309("AC05");
/* 647 */     Long aaz308 = null;
/* 648 */     Long aaz001 = Long.valueOf(0L);
/* 649 */     List<Long> aaz159Lst = new ArrayList<Long>();
/* 650 */     for (int i = 0; i < dto.getAb02List().size(); i++) {
/* 651 */       if (((RetireInfoDTO)dto.getAb02List().get(i)).getAae140().equalsIgnoreCase("10") || ((RetireInfoDTO)dto.getAb02List().get(i)).getAae140().equalsIgnoreCase("11")) {
/* 652 */         aaz001 = ((RetireInfoDTO)dto.getAb02List().get(i)).getAaz001();
/* 653 */         checkJBRetire(dto.getAac001());
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 662 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 663 */       } catch (Exception e) {
/* 664 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/* 666 */       Long aaz157 = Long.valueOf(0L);
/* 667 */       Long aaz159 = Long.valueOf(0L);
/* 668 */       int pp = 0;
/* 669 */       if (aaz159Lst != null && !aaz159Lst.isEmpty()) {
/* 670 */         for (int t = 0; t < aaz159Lst.size(); t++) {
/* 671 */           if (((Long)aaz159Lst.get(t)).toString().equalsIgnoreCase((String)((RetireInfoDTO)dto.getAb02List().get(i)).getAaz159())) {
/* 672 */             pp = 1;
/*     */             break;
/*     */           } 
/*     */         } 
/* 676 */         if (pp == 0) {
/* 677 */           aaz159 = Long.valueOf(((RetireInfoDTO)dto.getAb02List().get(i)).getAaz159().longValue());
/*     */         }
/*     */       } else {
/* 680 */         aaz159 = Long.valueOf(((RetireInfoDTO)dto.getAb02List().get(i)).getAaz159().longValue());
/*     */       } 
/*     */       
/* 683 */       if (pp == 0) {
/* 684 */         aaz159Lst.add(aaz159);
/* 685 */         Query query_ac201 = sess.createQuery("from Ac20 a where a.aaz159=:aaz159");
/* 686 */         query_ac201.setLong("aaz159", aaz159.longValue());
/* 687 */         List<Ac20> ac201Lst = query_ac201.list();
/* 688 */         if (ac201Lst != null && !ac201Lst.isEmpty()) {
/* 689 */           aaz157 = ((Ac20)ac201Lst.get(0)).getAaz157();
/*     */         } else {
/* 691 */           Query query_ac202 = sess.createQuery("from Ac25 a where a.aaz159=:aaz159");
/* 692 */           query_ac202.setLong("aaz159", aaz159.longValue());
/* 693 */           List<Ac25> ac202Lst = query_ac202.list();
/* 694 */           aaz157 = ((Ac25)ac202Lst.get(0)).getAaz157();
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 699 */         Ac05 ac05 = new Ac05();
/* 700 */         ac05.setAaz308(aaz308);
/* 701 */         ac05.setAac050(dto.getAac050());
/* 702 */         ac05.setAaz159(aaz159);
/* 703 */         ac05.setAaz157(aaz157);
/*     */         
/* 705 */         ac05.setAae035(Long.valueOf(dto.getAae035()));
/*     */ 
/*     */ 
/*     */         
/* 709 */         ac05.setAae160(dto.getAae160());
/* 710 */         ac05.setAae036(HBUtil.getSysdate());
/* 711 */         ac05.setAae011(name);
/* 712 */         sess.save(ac05);
/* 713 */         if (((RetireInfoDTO)dto.getAb02List().get(i)).getAae140().substring(0, 1).equals("2")) {
/*     */           
/* 715 */           Ac24 ac24_n = new Ac24();
/* 716 */           ac24_n.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 717 */           ac24_n.setAaz308(aaz308);
/* 718 */           ac24_n.setEae001("AC02");
/* 719 */           ac24_n.setAae122("EAC070");
/* 720 */           ac24_n.setAae123("0");
/* 721 */           ac24_n.setAae124("1");
/* 722 */           ac24_n.setAae121("浜彈寰呴亣鐘舵€?鍦ㄨ亴銆佸緟閫€浼戙€侀€€浼?");
/* 723 */           sess.save(ac24_n);
/*     */         } else {
/* 725 */           Query query_ac20 = sess.createQuery("from Ac20 a where a.aaz159=:aaz159 and a.aac031 in ('1','2')");
/* 726 */           query_ac20.setLong("aaz159", aaz159.longValue());
/* 727 */           List<Ac20> ac20Lst = query_ac20.list();
/*     */ 
/*     */           
/* 730 */           if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 731 */             for (int j = 0; j < ac20Lst.size(); j++) {
/*     */ 
/*     */               
/* 734 */               Ac24 ac24 = new Ac24();
/* 735 */               ac24.setAaz308(aaz308);
/* 736 */               ac24.setEae001("AC20");
/* 737 */               ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 738 */               ac24.setAae122("AAC031");
/* 739 */               ac24.setAae123(((Ac20)ac20Lst.get(j)).getAac031());
/* 740 */               ac24.setAae124("3");
/* 741 */               ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 742 */               sess.save(ac24);
/*     */             } 
/*     */             
/* 745 */             Ac24 ac24_n = new Ac24();
/* 746 */             ac24_n.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 747 */             ac24_n.setAaz308(aaz308);
/* 748 */             ac24_n.setEae001("AC02");
/* 749 */             ac24_n.setAae122("EAC070");
/* 750 */             ac24_n.setAae123("0");
/* 751 */             ac24_n.setAae124("1");
/* 752 */             ac24_n.setAae121("浜彈寰呴亣鐘舵€?鍦ㄨ亴銆佸緟閫€浼戙€侀€€浼?");
/* 753 */             sess.save(ac24_n);
/*     */           } else {
/* 755 */             Query query_ac25 = sess.createQuery("from Ac25 a where a.aaz159=:aaz159 and a.aac031 in ('1','2')");
/* 756 */             query_ac25.setLong("aaz159", aaz159.longValue());
/* 757 */             List<Ac25> ac25Lst = query_ac25.list();
/*     */ 
/*     */             
/* 760 */             if (ac25Lst != null && !ac25Lst.isEmpty()) {
/* 761 */               for (int j = 0; j < ac25Lst.size(); j++) {
/*     */ 
/*     */                 
/* 764 */                 Ac24 ac24 = new Ac24();
/* 765 */                 ac24.setAaz308(aaz308);
/* 766 */                 ac24.setEae001("AC25");
/* 767 */                 ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 768 */                 ac24.setAae122("AAC031");
/* 769 */                 ac24.setAae123(((Ac25)ac25Lst.get(j)).getAac031());
/* 770 */                 ac24.setAae124("3");
/* 771 */                 ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 772 */                 sess.save(ac24);
/*     */               } 
/*     */               
/* 775 */               Ac24 ac24_n = new Ac24();
/* 776 */               ac24_n.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 777 */               ac24_n.setAaz308(aaz308);
/* 778 */               ac24_n.setEae001("AC02");
/* 779 */               ac24_n.setAae122("EAC070");
/* 780 */               ac24_n.setAae123("0");
/* 781 */               ac24_n.setAae124("1");
/* 782 */               ac24_n.setAae121("浜彈寰呴亣鐘舵€?鍦ㄨ亴銆佸緟閫€浼戙€侀€€浼?");
/* 783 */               sess.save(ac24_n);
/*     */             } else {
/*     */               
/* 786 */               Ac24 ac24_n = new Ac24();
/* 787 */               ac24_n.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 788 */               ac24_n.setAaz308(aaz308);
/* 789 */               ac24_n.setEae001("AC02");
/* 790 */               ac24_n.setAae122("EAC070");
/* 791 */               ac24_n.setAae123("0");
/* 792 */               ac24_n.setAae124("1");
/* 793 */               ac24_n.setAae121("浜彈寰呴亣鐘舵€?鍦ㄨ亴銆佸緟閫€浼戙€侀€€浼?");
/* 794 */               sess.save(ac24_n);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 803 */     if (dto.getYl() != null) {
/*     */       
/* 805 */       Ac10 ac10 = new Ac10();
/* 806 */       ac10.setAaz305(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ305"))));
/* 807 */       ac10.setAac001(dto.getAac001());
/* 808 */       ac10.setAac155("EIC022");
/* 809 */       ac10.setAac156(dto.getYl().toString());
/* 810 */       sess.save(ac10);
/*     */     } 
/*     */     
/* 813 */     if (dto.getYl() != null) {
/*     */       
/* 815 */       Ac10 ac10 = new Ac10();
/* 816 */       ac10.setAaz305(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ305"))));
/* 817 */       ac10.setAac001(dto.getAac001());
/* 818 */       ac10.setAac155("EKC002");
/* 819 */       ac10.setAac156(dto.getYb().toString());
/* 820 */       sess.save(ac10);
/*     */     } 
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
/* 832 */     if (aaz001.longValue() != 0L && ppbs.getEab014(aaz001).equalsIgnoreCase("0") && 
/* 833 */       dto.getChecked().equals("1")) {
/* 834 */       UnitsPublicBS upbs = new UnitsPublicBS();
/* 835 */       Long maxmonth = Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1));
/* 836 */       Long minmonth = Long.valueOf(DateUtil.addMonths(Integer.parseInt(dto.getAae035().toString()), 1));
/* 837 */       eventDto.setAaz309("AC13");
/* 838 */       Long aaz308_ac13 = BusinessLogBS.initializeBusEvent(eventDto);
/* 839 */       Ac13 ac13 = new Ac13();
/* 840 */       ac13.setAab033(dto.getAab033());
/* 841 */       ac13.setAaz308(aaz308_ac13);
/* 842 */       ac13.setEaa035(dto.getEaa035());
/* 843 */       ac13.setEaz040("鍦ㄨ亴杞€€浼戜骇鐢熼€€璐癸紒");
/* 844 */       ac13.setEaz133("1");
/* 845 */       sess.save(ac13);
/* 846 */       for (int j = 0; j < dto.getAb02List().size(); j++) {
/* 847 */         if (((RetireInfoDTO)dto.getAb02List().get(j)).getAae140().equals("10") || ((RetireInfoDTO)dto.getAb02List().get(j)).getAae140().equals("11")) {
/* 848 */           String aae140 = ((RetireInfoDTO)dto.getAb02List().get(j)).getAae140();
/* 849 */           List<Ac43> ac43Lst = upbs.checkac43two(dto.getAac001(), minmonth, maxmonth, aae140, aaz001);
/* 850 */           if (ac43Lst != null && !ac43Lst.isEmpty()) {
/* 851 */             for (int k = 0; k < ac43Lst.size(); k++) {
/* 852 */               Ac14 ac14 = new Ac14();
/* 853 */               ac14.setAaz223(((Ac43)ac43Lst.get(k)).getAaz223());
/* 854 */               ac14.setAaz308(ac13.getAaz308());
/* 855 */               ac14.setEaz039(Long.valueOf(HBUtil.getSequence("SQ_EAZ039")));
/* 856 */               sess.save(ac14);
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 865 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getTueiXTime(Long aac001) throws AppException {
/* 871 */     HBSession sess = HBUtil.getHBSession();
/* 872 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AIC162'");
/* 873 */     query_ac10.setLong("aac001", aac001.longValue());
/* 874 */     List<Ac10> list = query_ac10.list();
/* 875 */     if (list != null && !list.isEmpty()) {
/* 876 */       return Long.valueOf(((Ac10)list.get(0)).getAac156());
/*     */     }
/* 878 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkJBRetire(Long aac001) throws AppException {
/* 888 */     HBSession sess = HBUtil.getHBSession();
/* 889 */     Query query = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003='12' and a.aae116='0'");
/* 890 */     query.setLong("aac001", aac001.longValue());
/* 891 */     if (query.list().size() > 0) {
/* 892 */       throw new AppException("璇ヤ汉鍛樹韩鍙楁甯稿眳淇濆緟閬囷紝璇峰厛鍋氬眳淇濆緟閬囩粓姝紒");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void getInYb(Long aac001) throws AppException {
/* 902 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     try {
/* 904 */       CallableStatement proc = conn.prepareCall("Call sbp_insure.p_insuremed(?,?,?)");
/* 905 */       proc.setLong(1, aac001.longValue());
/* 906 */       proc.registerOutParameter(2, 4);
/* 907 */       proc.registerOutParameter(3, 12);
/* 908 */       proc.execute();
/* 909 */       int return_ret = proc.getInt(2);
/* 910 */       String return_msg = proc.getString(3);
/* 911 */       proc.close();
/* 912 */       if (return_ret == -1)
/*     */       {
/* 914 */         throw new AppException(return_msg);
/*     */       }
/* 916 */     } catch (SQLException e) {
/*     */       
/* 918 */       throw new AppException("璋冪敤瀛樺偍杩囩▼寮傚父", e);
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
/*     */   public String checkDoubleDown(Long aac001) throws AppException {
/* 931 */     HBSession session = HBUtil.getHBSession();
/* 932 */     Query queryAc43 = session.createQuery("from Ac43 where (ezd001='10' or aaz289=1008) and aac001=:aac001 ");
/* 933 */     queryAc43.setLong("aac001", aac001.longValue());
/* 934 */     List<Ac43> ac43List = queryAc43.list();
/* 935 */     if (ac43List.size() > 0) {
/* 936 */       return "1";
/*     */     }
/* 938 */     return "0";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String judgeKc54(Long aac001) throws AppException {
/* 947 */     HBSession sess = HBUtil.getHBSession();
/* 948 */     Query queryKc54 = sess.createQuery("from Kc54 a where a.aac001=:aac001 and a.aae100='1' and a.eaz050='1' ");
/* 949 */     queryKc54.setLong("aac001", aac001.longValue());
/* 950 */     List<Kc54> listKc54 = queryKc54.list();
/* 951 */     if (listKc54.size() > 0) {
/* 952 */       return "1";
/*     */     }
/* 954 */     return "0";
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
/*     */   public boolean checkaccount(Long aac001) throws AppException {
/* 966 */     HBSession sess = HBUtil.getHBSession();
/* 967 */     Query query = sess.createQuery("from Kc54 a where a.aac001=:aac001 and a.eaz050='1' and a.aae100='1'").setLong("aac001", aac001.longValue());
/* 968 */     List<Kc54> list = query.list();
/* 969 */     if (list.size() > 0) {
/* 970 */       return true;
/*     */     }
/* 972 */     return false;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\alertretirebzd\AlertRetireEbentBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
