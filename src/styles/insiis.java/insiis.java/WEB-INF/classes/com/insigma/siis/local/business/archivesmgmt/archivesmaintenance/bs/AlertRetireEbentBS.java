/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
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
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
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
/*  57 */     return this.aic001;
/*     */   } private Long aaz308_all; private Long aic001;
/*     */   public void setAic001(Long aic001) {
/*  60 */     this.aic001 = aic001;
/*     */   }
/*     */   public AlertRetireEbentBS() {
/*  63 */     if (this.ac05List == null) {
/*  64 */       this.ac05List = new ArrayList<Ac05>();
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
/*  78 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  80 */     if (ym.equals((new SysCal()).getOpym())) {
/*     */       
/*  82 */       Query query = sess.createQuery("select a from Ac20 a,Ab01 b where a.aac001=" + aac001 + " and a.aae140='10' and a.aaz001=b.aaz001 and b.eab014='0' and a.aab033='2' " + 
/*  83 */           " and not exists (select c from Ac43 c where  c.aae140='10' and a.aac001=c.aac001 and c.eac003<>0 and c.aac001=" + aac001 + " and c.aae003 =" + ym + ")");
/*  84 */       if (query.list().size() >= 1) {
/*  85 */         return Boolean.valueOf(true);
/*     */       }
/*  87 */       return Boolean.valueOf(false);
/*     */     } 
/*     */     
/*  90 */     return Boolean.valueOf(false);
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
/* 106 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 108 */     CommonQueryBS query2 = new CommonQueryBS();
/* 109 */     query2.setConnection(sess.connection());
/* 110 */     query2.setQuerySQL("select nvl(sum(aic079),0) as aic079 from Ica5 where aac001=" + aac001 + " and aae140 in (10,11)  and aae001<1998");
/* 111 */     Vector<?> vector1 = query2.query();
/* 112 */     Iterator<?> iterator1 = vector1.iterator();
/* 113 */     Long tong = Long.valueOf(0L);
/* 114 */     while (iterator1.hasNext()) {
/* 115 */       HashMap tmp = (HashMap)iterator1.next();
/* 116 */       tong = Long.valueOf(tmp.get("aic079").toString());
/*     */     } 
/* 118 */     return tong;
/*     */   }
/*     */ 
/*     */   
/*     */   public Long mrdz(Long aac001, Long ym) throws AppException, SQLException {
/* 123 */     HBSession sess = HBUtil.getHBSession();
/* 124 */     long mrdz = 0L;
/* 125 */     Long ym1 = (new SysCal()).getOpym();
/* 126 */     String sql3 = "select nvl(sum(b.eac003), 0) mrdz  from Ac43 b where b.aae140 = 20 and aac001=" + aac001 + " and b.eac002 = '0' and b.aae017 = '0'  and b.aae078 = '0' and aaa115='1' and b.aae003 =(SELECT MAX(AAE003) FROM AC43 WHERE AAE140=20 AND AAC001=B.AAC001 and aaa115 = '1' and b.eac002 = '0' and b.aae017 = '0') and aae003>= sbp_public.f_Add_Month(" + ym1 + ", -2) and aae003<=" + ym;
/* 127 */     CommonQueryBS query3 = new CommonQueryBS();
/* 128 */     query3.setConnection(sess.connection());
/* 129 */     query3.setQuerySQL(sql3.toString());
/* 130 */     Vector<?> vector3 = query3.query();
/* 131 */     Iterator<?> iterator3 = vector3.iterator();
/* 132 */     while (iterator3.hasNext()) {
/* 133 */       HashMap tmp = (HashMap)iterator3.next();
/* 134 */       mrdz = Long.valueOf(tmp.get("mrdz").toString()).longValue();
/*     */     } 
/* 136 */     return Long.valueOf(mrdz);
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
/* 151 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 153 */     Query query = sess.createQuery("from Ac02 a where a.aac001=" + aac001 + " and a.aae140='10'");
/* 154 */     Ac02 ac02 = (Ac02)query.uniqueResult();
/* 155 */     if (ac02 != null) {
/* 156 */       (new EnterbenefitConfirmEventBS()).newElementInfo(ac02.getAac001(), ym);
/* 157 */       PreparedStatement ps = sess.connection().prepareStatement("select sbp_benefitpay.f_calclandrealmonths(?,?,?) from dual");
/* 158 */       ps.setLong(1, aac001.longValue());
/* 159 */       ps.setLong(2, ac02.getAaz159().longValue());
/* 160 */       ps.setLong(3, ac02.getAic001().longValue());
/* 161 */       setAic001(ac02.getAic001());
/* 162 */       ResultSet rs = ps.executeQuery();
/* 163 */       Long value = null;
/* 164 */       if (rs.next())
/* 165 */         value = Long.valueOf(rs.getLong(1)); 
/* 166 */       if (rs != null)
/* 167 */         rs.close(); 
/* 168 */       if (ps != null)
/* 169 */         ps.close(); 
/* 170 */       return Long.valueOf(value.longValue() + ac02.getAic001().longValue());
/*     */     } 
/* 172 */     return Long.valueOf(0L);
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
/* 187 */     HBSession sess = HBUtil.getHBSession();
/* 188 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='ZHNX'");
/* 189 */     query_ac10.setLong("aac001", aac001.longValue());
/* 190 */     if (query_ac10.list().size() > 0) {
/* 191 */       Ac10 ac10 = query_ac10.list().get(0);
/* 192 */       Long tzqyf = get98nx(aac001);
/* 193 */       if (tzqyf.longValue() > 0L) {
/* 194 */         return Long.valueOf(Long.valueOf(ac10.getAac156()).longValue() + tzqyf.longValue());
/*     */       }
/* 196 */       return Long.valueOf(ac10.getAac156());
/*     */     } 
/*     */     
/* 199 */     Long aaz159 = Long.valueOf(0L);
/* 200 */     Query query = sess.createQuery("from Ac02 a where a.aac001=" + aac001 + " and a.aae140='20'");
/* 201 */     Ac02 ac02 = (Ac02)query.uniqueResult();
/* 202 */     if (ac02 != null) {
/* 203 */       aaz159 = ac02.getAaz159();
/*     */     } else {
/*     */       
/* 206 */       aaz159 = Long.valueOf(0L);
/*     */     } 
/* 208 */     PreparedStatement ps = sess.connection().prepareStatement("select sbm_medcare.f_calcmedmonths(?,?,?) from dual");
/* 209 */     ps.setLong(1, aac001.longValue());
/* 210 */     ps.setLong(2, aaz159.longValue());
/* 211 */     ps.setLong(3, getAic001().longValue());
/* 212 */     ResultSet rs = ps.executeQuery();
/* 213 */     Long value = null;
/* 214 */     if (rs.next())
/* 215 */       value = Long.valueOf(rs.getLong(1)); 
/* 216 */     if (rs != null)
/* 217 */       rs.close(); 
/* 218 */     if (ps != null)
/* 219 */       ps.close(); 
/* 220 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getYlstnx(Long aac001) throws AppException, SQLException {
/* 227 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 229 */     Query query = sess.createQuery("from Ac02 a where a.aac001=" + aac001 + " and a.aae140='10'");
/* 230 */     Ac02 ac02 = (Ac02)query.uniqueResult();
/* 231 */     if (ac02 != null) {
/* 232 */       return ac02.getAic001();
/*     */     }
/* 234 */     return Long.valueOf(0L);
/*     */   }
/*     */ 
/*     */   
/*     */   public Long getYlnx15(Long aac001) throws AppException, SQLException {
/* 239 */     HBSession sess = HBUtil.getHBSession();
/* 240 */     CommonQueryBS query = new CommonQueryBS();
/* 241 */     query.setConnection(sess.connection());
/* 242 */     String sql = "Select Nvl(Sum(Eac003), 0) nx From (Select Distinct Aae003, Eac003 From Ac43 Where Aac001 = " + 
/*     */ 
/*     */       
/* 245 */       aac001 + 
/* 246 */       " And Aae140 In ('10', '11', '13')" + 
/* 247 */       " And Eac002 = '0'" + 
/* 248 */       " And Aae017 = '0'" + 
/* 249 */       " and aae078='1'" + 
/* 250 */       " And Aae003 >= 201501)";
/* 251 */     query.setQuerySQL(sql);
/* 252 */     Vector<?> vector = query.query();
/* 253 */     Iterator<?> iterator = vector.iterator();
/* 254 */     Long Ylnx15 = Long.valueOf(0L);
/* 255 */     if (iterator.hasNext()) {
/* 256 */       HashMap tmp = (HashMap)iterator.next();
/* 257 */       Ylnx15 = Long.valueOf(tmp.get("nx").toString());
/*     */     } 
/* 259 */     return Ylnx15;
/*     */   }
/*     */   
/*     */   public Long getYbnx15(Long aac001) throws AppException, SQLException {
/* 263 */     HBSession sess = HBUtil.getHBSession();
/* 264 */     CommonQueryBS query = new CommonQueryBS();
/* 265 */     query.setConnection(sess.connection());
/* 266 */     Long aaz159 = Long.valueOf(0L);
/* 267 */     Query query1 = sess.createQuery("from Ac02 a where a.aac001=" + aac001 + " and a.aae140='20'");
/* 268 */     Ac02 ac02 = (Ac02)query1.uniqueResult();
/* 269 */     if (ac02 != null) {
/* 270 */       aaz159 = ac02.getAaz159();
/*     */     } else {
/*     */       
/* 273 */       aaz159 = Long.valueOf(0L);
/*     */     } 
/* 275 */     String sql = "Select Nvl(Sum(a.Eac003), 0) nx1 From Ac43 a Where a.aaz159 = " + 
/*     */       
/* 277 */       aaz159 + 
/* 278 */       "  And a.Aae017 = '0'" + 
/* 279 */       "  And a.Eac002 = '0'" + 
/* 280 */       "  And a.Aae078 <> '0'" + 
/* 281 */       "  And Aae003 >= 201501";
/*     */     
/* 283 */     String sql1 = "SELECT count(1) nx2 FROM ac43 a Where a.aaz159 = " + 
/*     */       
/* 285 */       aaz159 + 
/* 286 */       " And a.Aae017 = '0'" + 
/* 287 */       " And a.Eac002 = '0'" + 
/* 288 */       " And a.Aae078 = '0'" + 
/* 289 */       " and aae003 =(SELECT MAX(aae003) FROM AC43 WHERE aaz159=" + aaz159 + ")";
/* 290 */     query.setQuerySQL(sql);
/* 291 */     Vector<?> vector = query.query();
/* 292 */     Iterator<?> iterator = vector.iterator();
/* 293 */     Long Ybnx15 = Long.valueOf(0L);
/* 294 */     Long Ybnx151 = Long.valueOf(0L);
/* 295 */     if (iterator.hasNext()) {
/* 296 */       HashMap tmp = (HashMap)iterator.next();
/* 297 */       Ybnx151 = Long.valueOf(tmp.get("nx1").toString());
/*     */     } 
/* 299 */     query.setQuerySQL(sql1);
/* 300 */     Vector<?> vector1 = query.query();
/* 301 */     Iterator<?> iterator1 = vector1.iterator();
/* 302 */     Long Ybnx152 = Long.valueOf(0L);
/* 303 */     if (iterator1.hasNext()) {
/* 304 */       HashMap tmp = (HashMap)iterator1.next();
/* 305 */       Ybnx152 = Long.valueOf(tmp.get("nx2").toString());
/*     */     } 
/* 307 */     Ybnx15 = Long.valueOf(Ybnx151.longValue() + Ybnx152.longValue());
/* 308 */     return Ybnx15;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getmonth(Long end) {
/* 314 */     String nf = String.valueOf(end).substring(0, 4);
/* 315 */     String yf = String.valueOf(end).substring(4, 6);
/* 316 */     long ljyf = (Long.valueOf(nf).longValue() - 2015L) * 12L + Long.valueOf(yf).longValue() - 1L;
/* 317 */     return Long.valueOf(ljyf);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean check(Long aac001) throws AppException {
/* 327 */     HBSession sess = HBUtil.getHBSession();
/* 328 */     Query query = sess.createQuery(" from Kc51 a where a.aac001 =:aac001 and a.eae020 = '20' and a.akc021 like '2%' and a.aae100 = '1' and to_char(sysdate, 'yyyymmdd') between a.aae030 and nvl(a.aae031, 99999999)");
/* 329 */     query.setLong("aac001", aac001.longValue());
/* 330 */     List<Kc51> list = query.list();
/* 331 */     if (list.size() > 0) {
/*     */       
/* 333 */       query = sess.createQuery(" from Ac25 a where a.aac001 =:aac001 and a.aae140 = '20' and   a.aac031 = '1' ");
/* 334 */       query.setLong("aac001", aac001.longValue());
/* 335 */       List<Ac25> list_Ac25 = query.list();
/* 336 */       if (list_Ac25.size() > 0) {
/* 337 */         return Boolean.valueOf(true);
/*     */       }
/* 339 */       return Boolean.valueOf(false);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 344 */     return Boolean.valueOf(false);
/*     */   }
/*     */   public void audit(Long aaz002) throws AppException {
/* 347 */     SysCal syscal = new SysCal();
/* 348 */     Boolean medstop = Boolean.valueOf(false);
/* 349 */     HBSession session = HBUtil.getHBSession();
/* 350 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 351 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 352 */     List<Ac20> list = new ArrayList<Ac20>();
/* 353 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 354 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 355 */     for (int i = 0; i < this.ac05List.size(); i++) {
/* 356 */       Query query_ac02 = session.createQuery("from Ac02 a where a.aaz159=:aaz159");
/* 357 */       query_ac02.setLong("aaz159", ((Ac05)this.ac05List.get(i)).getAaz159().longValue());
/* 358 */       List<Ac02> ac02Lst = query_ac02.list();
/* 359 */       Ac02 ac02 = ac02Lst.get(0);
/* 360 */       Ac02DTO ac02dto = new Ac02DTO();
/* 361 */       CopyEventBeanExtends.copy(ac02, ac02dto);
/* 362 */       ac02dto.setEac070("1");
/* 363 */       ac02dto.setEaz132("4");
/* 364 */       ac02dto.setEac040("4");
/* 365 */       ac02dto.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 366 */       ac02dto.setAaz308(((Ac05)this.ac05List.get(i)).getAaz308());
/* 367 */       ac02dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 368 */       ac02dto.setAae036(HBUtil.getSysdate());
/* 369 */       Ac02DTO ac02_new = new Ac02DTO();
/* 370 */       CopyEventBeanExtends.copy(ac02dto, ac02_new);
/* 371 */       list_ac02.add(ac02_new);
/*     */ 
/*     */       
/* 374 */       Query query_ac20two = session.createQuery("from Ac20 a where a.aaz159=:aaz159 ");
/* 375 */       query_ac20two.setLong("aaz159", ((Ac05)this.ac05List.get(i)).getAaz159().longValue());
/* 376 */       List<Ac20> ac20Lsts = query_ac20two.list();
/* 377 */       if (ac20Lsts != null && !ac20Lsts.isEmpty()) {
/* 378 */         list.add(ac20Lsts.get(0));
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 383 */       Query query_ac20 = session.createQuery("from Ac20 a where a.aaz159=:aaz159 and a.aac031 in ('1','2')");
/* 384 */       query_ac20.setLong("aaz159", ((Ac05)this.ac05List.get(i)).getAaz159().longValue());
/* 385 */       List<Ac20> ac20Lst = query_ac20.list();
/* 386 */       if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 387 */         for (int j = 0; j < ac20Lst.size(); j++) {
/* 388 */           Ac20 ac20 = ac20Lst.get(j);
/* 389 */           if (!ac20.getAae140().substring(0, 1).equals("2")) {
/* 390 */             Ac20DTO ac20dto = new Ac20DTO();
/* 391 */             CopyEventBeanExtends.copy(ac20, ac20dto);
/* 392 */             ac20dto.setAac031("3");
/* 393 */             ac20dto.setEaz132("4");
/* 394 */             ac20dto.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 395 */             ac20dto.setAaz308(((Ac05)this.ac05List.get(i)).getAaz308());
/* 396 */             ac20dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 397 */             ac20dto.setAae036(HBUtil.getSysdate());
/* 398 */             list_ac20.add(ac20dto);
/*     */           } else {
/*     */             
/* 401 */             Long aaz001 = ((Ac20)ac20Lst.get(j)).getAaz001();
/* 402 */             if (aaz001.longValue() != 0L && ppbs.getEab014(aaz001).equalsIgnoreCase("8")) {
/* 403 */               Query query = session.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AIC003'").setLong("aac001", ((Ac20)ac20Lst.get(j)).getAac001().longValue());
/* 404 */               Ac10 ac10 = (Ac10)query.uniqueResult();
/* 405 */               if (ac10 != null && Long.valueOf(ac10.getAac156()).longValue() > 0L) {
/*     */                 
/* 407 */                 medstop = Boolean.valueOf(true);
/* 408 */                 Ac20DTO ac20dto = new Ac20DTO();
/* 409 */                 CopyEventBeanExtends.copy(ac20, ac20dto);
/* 410 */                 ac20dto.setAac031("3");
/* 411 */                 ac20dto.setEaz132("4");
/* 412 */                 ac20dto.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 413 */                 ac20dto.setAaz308(((Ac05)this.ac05List.get(i)).getAaz308());
/* 414 */                 ac20dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 415 */                 ac20dto.setAae036(HBUtil.getSysdate());
/* 416 */                 list_ac20.add(ac20dto);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       }
/* 422 */       Query query_ac25 = session.createQuery("from Ac25 a where a.aaz159=:aaz159 and a.aac031 in ('1','2')");
/* 423 */       query_ac25.setLong("aaz159", ((Ac05)this.ac05List.get(i)).getAaz159().longValue());
/* 424 */       List<Ac25> ac25Lst = query_ac25.list();
/* 425 */       if (ac25Lst != null && !ac25Lst.isEmpty()) {
/* 426 */         for (int j = 0; j < ac25Lst.size(); j++) {
/* 427 */           Ac25 ac25 = ac25Lst.get(j);
/* 428 */           if (!ac25.getAae140().substring(0, 1).equals("2")) {
/* 429 */             Ea31 ea31 = new Ea31();
/* 430 */             CopyEventBeanExtends.copy(ac25, ea31);
/* 431 */             ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 432 */             ea31.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 433 */             ea31.setAae002(syscal.getOpym());
/* 434 */             session.save(ea31);
/* 435 */             Ac20DTO ac20dto = new Ac20DTO();
/* 436 */             CopyIgnoreProperty.copy(ac25, ac20dto);
/* 437 */             ac25.setAac031("3");
/* 438 */             ac25.setEaz132("4");
/* 439 */             ac25.setAaz308(((Ac05)this.ac05List.get(i)).getAaz308());
/* 440 */             ac25.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 441 */             ac25.setAae036(HBUtil.getSysdate());
/* 442 */             ac25.setAae002(syscal.getOpym());
/* 443 */             session.update(ac25);
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 451 */     if (this.aaz308_all != null) {
/* 452 */       String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 453 */       Long aae002 = Long.valueOf(0L);
/* 454 */       String aaa121 = "A20022";
/* 455 */       aae002 = syscal.getOpym();
/*     */       try {
/* 457 */         CallableStatement proc = session.connection().prepareCall(
/* 458 */             "{call SBP_FUNDCOLLECT.p_Backfee(?,?,?,?,?,?)}");
/* 459 */         proc.setLong(1, this.aaz308_all.longValue());
/* 460 */         proc.setLong(2, aae002.longValue());
/* 461 */         proc.setString(3, aaa121);
/* 462 */         proc.setString(4, aae011);
/* 463 */         proc.registerOutParameter(5, 4);
/* 464 */         proc.registerOutParameter(6, 12);
/* 465 */         proc.execute();
/* 466 */         int return_ret = proc.getInt(5);
/* 467 */         String return_msg = proc.getString(6);
/* 468 */         proc.close();
/* 469 */         if (return_ret == -1) {
/* 470 */           throw new AppException(return_msg);
/*     */         }
/* 472 */       } catch (Exception e) {
/* 473 */         throw new AppException("璋冪敤鍩洪噾閫€杩樺瓨鍌ㄨ繃绋嬪紓甯?, e);
/*     */       } 
/*     */     } 
/* 476 */     session.flush();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 483 */     Long systime = syscal.getOpym();
/* 484 */     Long aae0351 = ((Ac05)this.ac05List.get(0)).getAae035();
/*     */ 
/*     */     
/* 487 */     DeferredContrApplyBS dcbs = new DeferredContrApplyBS();
/* 488 */     SubsequentCollectionDTO scdto = new SubsequentCollectionDTO();
/* 489 */     String date = DateUtil.dateToNormalString(syscal.getSysdate());
/* 490 */     Long aae030 = Long.valueOf(String.valueOf(date.substring(0, 4)) + date.substring(5, 7) + date.substring(8, 10));
/* 491 */     scdto.setSno(aaz002);
/* 492 */     if (list != null && !list.isEmpty()) {
/* 493 */       for (int j = 0; j < list.size(); j++) {
/* 494 */         String aae140 = ((Ac20)list.get(j)).getAae140();
/*     */         
/* 496 */         Long aaz001 = ((Ac20)list.get(j)).getAaz001();
/* 497 */         String aac031 = ((Ac20)list.get(j)).getAac031();
/* 498 */         String aab033 = ((Ac20)list.get(j)).getAab033();
/* 499 */         if (ppbs.getEab014(aaz001).equalsIgnoreCase("0") && (aae0351.longValue() > systime.longValue() || aae0351.longValue() == systime.longValue()) && (
/* 500 */           aac031.equalsIgnoreCase("1") || aac031.equalsIgnoreCase("2")) && aab033.equals("2")) {
/* 501 */           PropertyAlterDTO propertydto = ppbs.getPersonInfotoo(((Ac20)list.get(0)).getAac001(), aaz001);
/* 502 */           List<Ac43DTO> ac43Lst = ppbs.getLasttime(((Ac20)list.get(j)).getAaz159(), aae0351);
/* 503 */           if (ac43Lst == null || ac43Lst.isEmpty()) {
/* 504 */             scdto.setEaa035("1");
/* 505 */             scdto.setAaa115("1");
/* 506 */             scdto.setAab033(aab033);
/* 507 */             scdto.setAaa121("A20031");
/* 508 */             if (propertydto.getEab014().equals("0")) {
/* 509 */               scdto.setEaz133("1");
/*     */ 
/*     */ 
/*     */               
/* 513 */               scdto.setParameters(((Ac20)list.get(j)).getAaz159(), ((Ac20)list.get(j)).getAaz157(), aaz001, ((Ac20)list.get(j)).getAac001(), propertydto.getAac003(), ((Ac20)list.get(j)).getAae140(), ((Ac20)list.get(j)).getEzd001(), ((Ac20)list.get(j)).getAic020().doubleValue(), ((Ac20)list.get(j)).getAic020().doubleValue(), aab033, syscal.getOpym(), aae0351);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 520 */       if (scdto.getList() != null && !scdto.getList().isEmpty()) {
/* 521 */         dcbs.saveRetire(aaz002, scdto);
/* 522 */         (new DeferredContrApplyBS(aaz002)).auditRetire(aae030);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 532 */     session.flush();
/*     */ 
/*     */     
/* 535 */     if (list_ac20 == null || list_ac20.isEmpty()) {
/* 536 */       bs.insuredRelationMaintain(list_ac02, null, (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     } else {
/* 538 */       bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 539 */       bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     } 
/*     */     
/* 542 */     session.flush();
/*     */     
/* 544 */     (new BenefitPublicBS()).createElementInfo(((Ac02DTO)list_ac02.get(0)).getAac001(), aaz002, aae0351);
/*     */     
/* 546 */     int l = 0;
/* 547 */     for (int k = 0; k < list_ac02.size(); k++) {
/* 548 */       if (((Ac02DTO)list_ac02.get(k)).getAae140().equalsIgnoreCase("20") || ((Ac02DTO)list_ac02.get(k)).getAae140().equalsIgnoreCase("10") || ((Ac02DTO)list_ac02.get(k)).getAae140().equalsIgnoreCase("11") || ((Ac02DTO)list_ac02.get(k)).getAae140().equalsIgnoreCase("13") || ((Ac02DTO)list_ac02.get(k)).getAae140().equalsIgnoreCase("16") || ((Ac02DTO)list_ac02.get(k)).getAae140().equalsIgnoreCase("12")) {
/* 549 */         l = 1;
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 554 */     if (l == 1) {
/* 555 */       Query query_ac10 = session.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AIC162'");
/* 556 */       query_ac10.setLong("aac001", ((Ac02DTO)list_ac02.get(0)).getAac001().longValue());
/* 557 */       List<Ac10> list_ac10 = query_ac10.list();
/* 558 */       if (list_ac10 != null && !list_ac10.isEmpty()) {
/* 559 */         Ac10 ac10 = list_ac10.get(0);
/* 560 */         ac10.setAac156(String.valueOf(((Ac05)this.ac05List.get(0)).getAae035()));
/* 561 */         session.update(ac10);
/*     */       } else {
/* 563 */         Ac10 ac10 = new Ac10();
/* 564 */         ac10.setAac001(((Ac02DTO)list_ac02.get(0)).getAac001());
/* 565 */         ac10.setAac155("AIC162");
/* 566 */         ac10.setAac156(String.valueOf(((Ac05)this.ac05List.get(0)).getAae035()));
/* 567 */         ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 568 */         session.save(ac10);
/*     */       } 
/*     */     } 
/*     */     
/* 572 */     if (medstop.booleanValue()) {
/* 573 */       String akc021; ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 574 */       PeopertyDTO dto_old = sxAlter.getPeopertyDTO(((Ac20)list.get(0)).getAac001());
/* 575 */       Date aae035 = DateUtil.compactStringToDate(String.valueOf(syscal.getOpym() + "01"));
/*     */       
/*     */       try {
/* 578 */         akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(((Ac20)list.get(0)).getAac001()), "2", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 579 */       } catch (Exception e) {
/* 580 */         throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */       } 
/* 582 */       if (akc021 != null) {
/* 583 */         if (dto_old.getAkc021() != null && !dto_old.getAkc021().equals("akc021")) {
/* 584 */           Query query_ac10 = session.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 585 */           query_ac10.setLong("aac001", ((Ac20)list.get(0)).getAac001().longValue());
/* 586 */           Ac10 ac10 = query_ac10.list().get(0);
/* 587 */           ac10.setAac156(akc021);
/* 588 */           session.update(ac10);
/* 589 */         } else if (dto_old.getAkc021() == null) {
/* 590 */           Ac10 ac10 = new Ac10();
/* 591 */           ac10.setAac155("AKC021");
/* 592 */           ac10.setAac156(akc021);
/* 593 */           ac10.setAac001(((Ac20)list.get(0)).getAac001());
/* 594 */           ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 595 */           session.save(ac10);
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
/* 612 */     Query query_ac05 = HBUtil.getHBSession().createQuery(
/* 613 */         "from Ac05 a where a.aaz308=:aaz308");
/* 614 */     query_ac05.setLong("aaz308", aaz308.longValue());
/* 615 */     List<Ac05> list = query_ac05.list();
/* 616 */     if (list != null && !list.isEmpty())
/* 617 */       this.ac05List.addAll(list); 
/*     */   }
/*     */   
/*     */   public void load1(Long aaz308) throws AppException {
/* 621 */     if (this.aaz308_all == null) {
/* 622 */       this.aaz308_all = new Long(aaz308.longValue());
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
/* 641 */     HBSession sess = HBUtil.getHBSession();
/* 642 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 643 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 644 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 645 */     SysCal syscal = new SysCal();
/* 646 */     eventDto.setAaz002(dto.getAaz002());
/* 647 */     eventDto.setAaz309("AC05");
/* 648 */     Long aaz308 = null;
/* 649 */     Long aaz001 = Long.valueOf(0L);
/* 650 */     List<Long> aaz159Lst = new ArrayList<Long>();
/* 651 */     for (int i = 0; i < dto.getAb02List().size(); i++) {
/* 652 */       if (((RetireInfoDTO)dto.getAb02List().get(i)).getAae140().equalsIgnoreCase("10") || ((RetireInfoDTO)dto.getAb02List().get(i)).getAae140().equalsIgnoreCase("11")) {
/* 653 */         aaz001 = ((RetireInfoDTO)dto.getAb02List().get(i)).getAaz001();
/* 654 */         checkJBRetire(dto.getAac001());
/*     */       } 
/* 656 */       if (((RetireInfoDTO)dto.getAb02List().get(i)).getAae140().equalsIgnoreCase("20") && 
/* 657 */         TreatmentcoverVS.checkKk06(((RetireInfoDTO)dto.getAb02List().get(i)).getAaz001())) {
/* 658 */         throw new AppException("鍖荤枟鎵€鍦ㄥ崟浣嶄负杩炵画娆犺垂鍗曚綅!");
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 668 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 669 */       } catch (Exception e) {
/* 670 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/* 672 */       Long aaz157 = Long.valueOf(0L);
/* 673 */       Long aaz159 = Long.valueOf(0L);
/* 674 */       int pp = 0;
/* 675 */       if (aaz159Lst != null && !aaz159Lst.isEmpty()) {
/* 676 */         for (int t = 0; t < aaz159Lst.size(); t++) {
/* 677 */           if (((Long)aaz159Lst.get(t)).toString().equalsIgnoreCase((String)((RetireInfoDTO)dto.getAb02List().get(i)).getAaz159())) {
/* 678 */             pp = 1;
/*     */             break;
/*     */           } 
/*     */         } 
/* 682 */         if (pp == 0) {
/* 683 */           aaz159 = Long.valueOf(((RetireInfoDTO)dto.getAb02List().get(i)).getAaz159().longValue());
/*     */         }
/*     */       } else {
/* 686 */         aaz159 = Long.valueOf(((RetireInfoDTO)dto.getAb02List().get(i)).getAaz159().longValue());
/*     */       } 
/*     */       
/* 689 */       if (pp == 0) {
/* 690 */         aaz159Lst.add(aaz159);
/* 691 */         Query query_ac201 = sess.createQuery("from Ac20 a where a.aaz159=:aaz159");
/* 692 */         query_ac201.setLong("aaz159", aaz159.longValue());
/* 693 */         List<Ac20> ac201Lst = query_ac201.list();
/* 694 */         if (ac201Lst != null && !ac201Lst.isEmpty()) {
/* 695 */           aaz157 = ((Ac20)ac201Lst.get(0)).getAaz157();
/*     */         } else {
/* 697 */           Query query_ac202 = sess.createQuery("from Ac25 a where a.aaz159=:aaz159");
/* 698 */           query_ac202.setLong("aaz159", aaz159.longValue());
/* 699 */           List<Ac25> ac202Lst = query_ac202.list();
/* 700 */           aaz157 = ((Ac25)ac202Lst.get(0)).getAaz157();
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 705 */         Ac05 ac05 = new Ac05();
/* 706 */         ac05.setAaz308(aaz308);
/* 707 */         ac05.setAac050(dto.getAac050());
/* 708 */         ac05.setAaz159(aaz159);
/* 709 */         ac05.setAaz157(aaz157);
/*     */         
/* 711 */         ac05.setAae035(Long.valueOf(dto.getAae035()));
/*     */ 
/*     */ 
/*     */         
/* 715 */         ac05.setAae160(dto.getAae160());
/* 716 */         ac05.setAae036(HBUtil.getSysdate());
/* 717 */         ac05.setAae011(name);
/* 718 */         sess.save(ac05);
/* 719 */         if (((RetireInfoDTO)dto.getAb02List().get(i)).getAae140().substring(0, 1).equals("2")) {
/*     */           
/* 721 */           Ac24 ac24_n = new Ac24();
/* 722 */           ac24_n.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 723 */           ac24_n.setAaz308(aaz308);
/* 724 */           ac24_n.setEae001("AC02");
/* 725 */           ac24_n.setAae122("EAC070");
/* 726 */           ac24_n.setAae123("0");
/* 727 */           ac24_n.setAae124("1");
/* 728 */           ac24_n.setAae121("浜彈寰呴亣鐘舵€?鍦ㄨ亴銆佸緟閫€浼戙€侀€€浼?");
/* 729 */           sess.save(ac24_n);
/*     */         } else {
/* 731 */           Query query_ac20 = sess.createQuery("from Ac20 a where a.aaz159=:aaz159 and a.aac031 in ('1','2')");
/* 732 */           query_ac20.setLong("aaz159", aaz159.longValue());
/* 733 */           List<Ac20> ac20Lst = query_ac20.list();
/*     */ 
/*     */           
/* 736 */           if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 737 */             for (int j = 0; j < ac20Lst.size(); j++) {
/*     */ 
/*     */               
/* 740 */               Ac24 ac24 = new Ac24();
/* 741 */               ac24.setAaz308(aaz308);
/* 742 */               ac24.setEae001("AC20");
/* 743 */               ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 744 */               ac24.setAae122("AAC031");
/* 745 */               ac24.setAae123(((Ac20)ac20Lst.get(j)).getAac031());
/* 746 */               ac24.setAae124("3");
/* 747 */               ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 748 */               sess.save(ac24);
/*     */             } 
/*     */             
/* 751 */             Ac24 ac24_n = new Ac24();
/* 752 */             ac24_n.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 753 */             ac24_n.setAaz308(aaz308);
/* 754 */             ac24_n.setEae001("AC02");
/* 755 */             ac24_n.setAae122("EAC070");
/* 756 */             ac24_n.setAae123("0");
/* 757 */             ac24_n.setAae124("1");
/* 758 */             ac24_n.setAae121("浜彈寰呴亣鐘舵€?鍦ㄨ亴銆佸緟閫€浼戙€侀€€浼?");
/* 759 */             sess.save(ac24_n);
/*     */           } else {
/* 761 */             Query query_ac25 = sess.createQuery("from Ac25 a where a.aaz159=:aaz159 and a.aac031 in ('1','2')");
/* 762 */             query_ac25.setLong("aaz159", aaz159.longValue());
/* 763 */             List<Ac25> ac25Lst = query_ac25.list();
/*     */ 
/*     */             
/* 766 */             if (ac25Lst != null && !ac25Lst.isEmpty()) {
/* 767 */               for (int j = 0; j < ac25Lst.size(); j++) {
/*     */ 
/*     */                 
/* 770 */                 Ac24 ac24 = new Ac24();
/* 771 */                 ac24.setAaz308(aaz308);
/* 772 */                 ac24.setEae001("AC25");
/* 773 */                 ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 774 */                 ac24.setAae122("AAC031");
/* 775 */                 ac24.setAae123(((Ac25)ac25Lst.get(j)).getAac031());
/* 776 */                 ac24.setAae124("3");
/* 777 */                 ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 778 */                 sess.save(ac24);
/*     */               } 
/*     */               
/* 781 */               Ac24 ac24_n = new Ac24();
/* 782 */               ac24_n.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 783 */               ac24_n.setAaz308(aaz308);
/* 784 */               ac24_n.setEae001("AC02");
/* 785 */               ac24_n.setAae122("EAC070");
/* 786 */               ac24_n.setAae123("0");
/* 787 */               ac24_n.setAae124("1");
/* 788 */               ac24_n.setAae121("浜彈寰呴亣鐘舵€?鍦ㄨ亴銆佸緟閫€浼戙€侀€€浼?");
/* 789 */               sess.save(ac24_n);
/*     */             } else {
/*     */               
/* 792 */               Ac24 ac24_n = new Ac24();
/* 793 */               ac24_n.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 794 */               ac24_n.setAaz308(aaz308);
/* 795 */               ac24_n.setEae001("AC02");
/* 796 */               ac24_n.setAae122("EAC070");
/* 797 */               ac24_n.setAae123("0");
/* 798 */               ac24_n.setAae124("1");
/* 799 */               ac24_n.setAae121("浜彈寰呴亣鐘舵€?鍦ㄨ亴銆佸緟閫€浼戙€侀€€浼?");
/* 800 */               sess.save(ac24_n);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 809 */     if (dto.getYl() != null) {
/*     */       
/* 811 */       Ac10 ac10 = new Ac10();
/* 812 */       ac10.setAaz305(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ305"))));
/* 813 */       ac10.setAac001(dto.getAac001());
/* 814 */       ac10.setAac155("EIC022");
/* 815 */       ac10.setAac156(dto.getYl().toString());
/* 816 */       sess.save(ac10);
/*     */     } 
/*     */     
/* 819 */     if (dto.getYl() != null) {
/*     */       
/* 821 */       Ac10 ac10 = new Ac10();
/* 822 */       ac10.setAaz305(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ305"))));
/* 823 */       ac10.setAac001(dto.getAac001());
/* 824 */       ac10.setAac155("EKC002");
/* 825 */       ac10.setAac156(dto.getYb().toString());
/* 826 */       sess.save(ac10);
/*     */     } 
/*     */     
/* 829 */     if (dto.getYl() != null) {
/*     */       
/* 831 */       Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AIC003'");
/* 832 */       query_ac10.setLong("aac001", dto.getAac001().longValue());
/* 833 */       if (query_ac10.list().size() > 0) {
/* 834 */         Ac10 ac10 = query_ac10.list().get(0);
/* 835 */         ac10.setAac156(dto.getBjyb().toString());
/* 836 */         sess.update(ac10);
/*     */       } else {
/* 838 */         Ac10 ac10 = new Ac10();
/* 839 */         ac10.setAac155("AIC003");
/* 840 */         ac10.setAac156(dto.getBjyb().toString());
/* 841 */         ac10.setAac001(dto.getAac001());
/* 842 */         ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 843 */         sess.save(ac10);
/*     */       } 
/*     */     } 
/* 846 */     if (aaz001.longValue() != 0L && ppbs.getEab014(aaz001).equalsIgnoreCase("0") && 
/* 847 */       dto.getChecked().equals("1")) {
/* 848 */       UnitsPublicBS upbs = new UnitsPublicBS();
/* 849 */       Long maxmonth = Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1));
/* 850 */       Long minmonth = Long.valueOf(DateUtil.addMonths(Integer.parseInt(dto.getAae035().toString()), 1));
/* 851 */       eventDto.setAaz309("AC13");
/* 852 */       Long aaz308_ac13 = BusinessLogBS.initializeBusEvent(eventDto);
/* 853 */       Ac13 ac13 = new Ac13();
/* 854 */       ac13.setAab033(dto.getAab033());
/* 855 */       ac13.setAaz308(aaz308_ac13);
/* 856 */       ac13.setEaa035(dto.getEaa035());
/* 857 */       ac13.setEaz040("鍦ㄨ亴杞€€浼戜骇鐢熼€€璐癸紒");
/* 858 */       ac13.setEaz133("1");
/* 859 */       sess.save(ac13);
/* 860 */       for (int j = 0; j < dto.getAb02List().size(); j++) {
/* 861 */         if (((RetireInfoDTO)dto.getAb02List().get(j)).getAae140().equals("10") || ((RetireInfoDTO)dto.getAb02List().get(j)).getAae140().equals("11")) {
/* 862 */           String aae140 = ((RetireInfoDTO)dto.getAb02List().get(j)).getAae140();
/* 863 */           List<Ac43> ac43Lst = upbs.checkac43two(dto.getAac001(), minmonth, maxmonth, aae140, aaz001);
/* 864 */           if (ac43Lst != null && !ac43Lst.isEmpty()) {
/* 865 */             for (int k = 0; k < ac43Lst.size(); k++) {
/* 866 */               Ac14 ac14 = new Ac14();
/* 867 */               ac14.setAaz223(((Ac43)ac43Lst.get(k)).getAaz223());
/* 868 */               ac14.setAaz308(ac13.getAaz308());
/* 869 */               ac14.setEaz039(Long.valueOf(HBUtil.getSequence("SQ_EAZ039")));
/* 870 */               sess.save(ac14);
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 879 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getTueiXTime(Long aac001) throws AppException {
/* 885 */     HBSession sess = HBUtil.getHBSession();
/* 886 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AIC162'");
/* 887 */     query_ac10.setLong("aac001", aac001.longValue());
/* 888 */     List<Ac10> list = query_ac10.list();
/* 889 */     if (list != null && !list.isEmpty()) {
/* 890 */       return Long.valueOf(((Ac10)list.get(0)).getAac156());
/*     */     }
/* 892 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkJBRetire(Long aac001) throws AppException {
/* 902 */     HBSession sess = HBUtil.getHBSession();
/* 903 */     Query query = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003='12' and a.aae116='0'");
/* 904 */     query.setLong("aac001", aac001.longValue());
/* 905 */     if (query.list().size() > 0) {
/* 906 */       throw new AppException("璇ヤ汉鍛樹韩鍙楁甯稿眳淇濆緟閬囷紝璇峰厛鍋氬眳淇濆緟閬囩粓姝紒");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void getInYb(Long aac001) throws AppException {
/* 916 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     try {
/* 918 */       CallableStatement proc = conn.prepareCall("Call sbp_insure.p_insuremed(?,?,?)");
/* 919 */       proc.setLong(1, aac001.longValue());
/* 920 */       proc.registerOutParameter(2, 4);
/* 921 */       proc.registerOutParameter(3, 12);
/* 922 */       proc.execute();
/* 923 */       int return_ret = proc.getInt(2);
/* 924 */       String return_msg = proc.getString(3);
/* 925 */       proc.close();
/* 926 */       if (return_ret == -1)
/*     */       {
/* 928 */         throw new AppException(return_msg);
/*     */       }
/* 930 */     } catch (SQLException e) {
/*     */       
/* 932 */       throw new AppException("璋冪敤瀛樺偍杩囩▼寮傚父", e);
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
/* 945 */     HBSession session = HBUtil.getHBSession();
/* 946 */     Query queryAc43 = session.createQuery("from Ac43 where (ezd001='10' or aaz289=1008) and aac001=:aac001 ");
/* 947 */     queryAc43.setLong("aac001", aac001.longValue());
/* 948 */     List<Ac43> ac43List = queryAc43.list();
/* 949 */     if (ac43List.size() > 0) {
/* 950 */       return "1";
/*     */     }
/* 952 */     return "0";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String judgeKc54(Long aac001) throws AppException {
/* 961 */     HBSession sess = HBUtil.getHBSession();
/* 962 */     Query queryKc54 = sess.createQuery("from Kc54 a where a.aac001=:aac001 and a.aae100='1' and a.eaz050='1' ");
/* 963 */     queryKc54.setLong("aac001", aac001.longValue());
/* 964 */     List<Kc54> listKc54 = queryKc54.list();
/* 965 */     if (listKc54.size() > 0) {
/* 966 */       return "1";
/*     */     }
/* 968 */     return "0";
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
/* 980 */     HBSession sess = HBUtil.getHBSession();
/* 981 */     Query query = sess.createQuery("from Kc54 a where a.aac001=:aac001 and a.eaz050='1' and a.aae100='1'").setLong("aac001", aac001.longValue());
/* 982 */     List<Kc54> list = query.list();
/* 983 */     if (list.size() > 0) {
/* 984 */       return true;
/*     */     }
/* 986 */     return false;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\AlertRetireEbentBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
