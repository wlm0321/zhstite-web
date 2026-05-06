/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.common.search.CorpInfoDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.MedicalRetireBenefitDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic08;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10Id;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ica1;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.module.oldagemgmt.medicalretirebenefit.SaveToLongKa05DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyEventBeanInterfaceTwo;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedicalRetireBenefitBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private MedicalRetireBenefitDTO medicalRetireBenefitDTO;
/*     */   
/*     */   public MedicalRetireBenefitDTO getMedicalRetireBenefitDTO() {
/*  49 */     return this.medicalRetireBenefitDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMedicalRetireBenefitDTO(MedicalRetireBenefitDTO medicalRetireBenefitDTO) {
/*  54 */     this.medicalRetireBenefitDTO = medicalRetireBenefitDTO;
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
/*     */   public boolean checkRetireIsNatural(Long aac001) throws AppException {
/*  67 */     HBSession session = HBUtil.getHBSession();
/*  68 */     String hql = "from Ic08 ic where ic.aac001=:aac001";
/*  69 */     Query query = session.createQuery(hql);
/*  70 */     query.setLong("aac001", aac001.longValue());
/*  71 */     Ic08 ic08 = (Ic08)query.uniqueResult();
/*     */     
/*  73 */     if (ic08 == null)
/*     */     {
/*  75 */       return true;
/*     */     }
/*     */ 
/*     */     
/*  79 */     if (ic08.getEkc003().equals("1")) {
/*  80 */       return true;
/*     */     }
/*     */     
/*  83 */     return false;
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
/*     */   public Date queryRetireDate(Long aac001) throws AppException {
/*  99 */     HBSession session = HBUtil.getHBSession();
/* 100 */     String hql = "from Ic08 ic where ic.aac001=:aac001";
/* 101 */     Query query = session.createQuery(hql);
/* 102 */     query.setLong("aac001", aac001.longValue());
/* 103 */     Ic08 ic08 = (Ic08)query.uniqueResult();
/*     */     
/* 105 */     if (ic08 == null)
/*     */     {
/* 107 */       return HBUtil.getSysdate();
/*     */     }
/*     */     
/* 110 */     return ic08.getAic162();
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
/*     */   public Double calculateBenefit(Long aac001) throws AppException {
/* 125 */     HBSession session = HBUtil.getHBSession();
/* 126 */     SysCal syscal = new SysCal();
/* 127 */     syscal.getPjym();
/* 128 */     String hql = "select eaa023 from aa02 where eaa022='95'  and eaa021=" + syscal.getPjym();
/* 129 */     List<E> s = session.createSQLQuery(hql).list();
/* 130 */     if (s.isEmpty()) {
/* 131 */       hql = "select max(eaa023) from aa02 where eaa022='95' ";
/*     */       
/* 133 */       return new Double(session.createSQLQuery(hql).uniqueResult().toString());
/*     */     } 
/* 135 */     return new Double(s.get(0).toString());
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
/*     */   public CorpInfoDTO getCorpInfoByCode(Long aaz001) throws AppException {
/* 166 */     CorpInfoDTO dto = new CorpInfoDTO();
/* 167 */     HBSession sess = HBUtil.getHBSession();
/* 168 */     String hql = "from Ae10 a where a.aaz001=:aaz001";
/* 169 */     Query query = sess.createQuery(hql);
/* 170 */     query.setLong("aaz001", aaz001.longValue());
/* 171 */     Ae10 ae10 = (Ae10)query.uniqueResult();
/*     */     
/* 173 */     hql = "from Ab01 a where a.aaz001=:aaz001";
/* 174 */     query = sess.createQuery(hql);
/* 175 */     query.setLong("aaz001", aaz001.longValue());
/* 176 */     Ab01 ab01 = (Ab01)query.uniqueResult();
/*     */     
/* 178 */     if (ab01 == null) {
/* 179 */       throw new AppException("鍗曚綅缂栫爜涓嶅瓨鍦?);
/*     */     }
/*     */     
/* 182 */     BeanUtil.propertyCopy(ab01, dto);
/* 183 */     dto.setAab004(ae10.getAab004());
/* 184 */     return dto;
/*     */   }
/*     */   
/*     */   public Object saveToLong(MedicalRetireBenefitDTO medicalRetireBenefitDTO) throws AppException {
/* 188 */     HBSession sess = HBUtil.getHBSession();
/* 189 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 190 */     eventDto.setAaz002(medicalRetireBenefitDTO.getAaz002());
/* 191 */     eventDto.setAaz309("AC05");
/* 192 */     Long aaz308 = null;
/* 193 */     List<SaveToLongKa05DTO> dtolist = new ArrayList<SaveToLongKa05DTO>();
/* 194 */     List s = null;
/* 195 */     if (medicalRetireBenefitDTO.getFlag().equals("0")) {
/* 196 */       s = sess.createQuery("from Ac02 a,Ac20 b  where   a.aaz159=b.aaz159 and a.aac001=" + medicalRetireBenefitDTO.getAac001() + " and a.eac070='1' and a.aae140 like '2%' and a.aac008='1' ").list();
/*     */     } else {
/*     */       
/* 199 */       s = sess.createQuery("from Ac02 a,Ac25 b  where   a.aaz159=b.aaz159 and a.aac001=" + medicalRetireBenefitDTO.getAac001() + " and a.eac070='1' and a.aae140 like '2%' and a.aac008='1' ").list();
/*     */     } 
/*     */     
/* 202 */     if (s.isEmpty()) {
/* 203 */       throw new AppException("鏁版嵁涓嶅噯纭?ac02 ac20 ac25");
/*     */     }
/* 205 */     for (int i = 0; i < s.size(); i++) {
/* 206 */       SaveToLongKa05DTO dto_old = new SaveToLongKa05DTO();
/* 207 */       SaveToLongKa05DTO dto = new SaveToLongKa05DTO();
/*     */       try {
/* 209 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 210 */       } catch (Exception e) {
/* 211 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/* 213 */       Ac02 ac02 = (Ac02)((Object[])s.get(i))[0];
/* 214 */       if (medicalRetireBenefitDTO.getFlag().equals("0")) {
/* 215 */         Ac20 ac20 = (Ac20)((Object[])s.get(i))[1];
/*     */         
/* 217 */         CopyEventBeanExtends.copy(ac02, dto);
/* 218 */         CopyEventBeanExtends.copy(ac20, dto);
/*     */       } else {
/* 220 */         Ac25 ac25 = (Ac25)((Object[])s.get(i))[1];
/* 221 */         CopyEventBeanExtends.copy(ac02, dto);
/* 222 */         CopyEventBeanExtends.copy(ac25, dto);
/*     */       } 
/* 224 */       CopyEventBeanExtends.copy(dto, dto_old);
/* 225 */       dto.setEac070("2");
/* 226 */       if ("20".equals(ac02.getAae140())) {
/* 227 */         dto.setAaz289(new Long(medicalRetireBenefitDTO.getAaz289_o()));
/*     */       }
/*     */       else {
/*     */         
/* 231 */         if (dto.getAaz289().longValue() == 2201L) {
/* 232 */           dto.setAaz289(new Long(2202L));
/*     */         }
/* 234 */         if (dto.getAaz289().longValue() == 2301L) {
/* 235 */           dto.setAaz289(new Long(2302L));
/*     */         }
/* 237 */         if (medicalRetireBenefitDTO.getFlag().equals("1")) {
/* 238 */           if (medicalRetireBenefitDTO.getAaz289_o().equals("2010"))
/* 239 */             dto.setAaz289(new Long(2103L)); 
/* 240 */           if (medicalRetireBenefitDTO.getAaz289_o().equals("2015")) {
/* 241 */             dto.setAaz289(new Long(2105L));
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 246 */       dto.setAaz308(aaz308);
/* 247 */       dto_old.setAaz308(aaz308);
/*     */       
/* 249 */       Ac05 ac05 = new Ac05();
/* 250 */       ac05.setAac050("08");
/* 251 */       ac05.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */       
/* 253 */       ac05.setAae035(DateUtil.sysDateToNum());
/* 254 */       ac05.setAae036(HBUtil.getSysdate());
/* 255 */       ac05.setAae160("鍖讳繚閫€浼?);
/* 256 */       ac05.setAaz159(dto.getAaz159());
/* 257 */       ac05.setAaz308(dto.getAaz308());
/* 258 */       sess.save(ac05);
/* 259 */       sess.flush();
/* 260 */       List<Ac24> ac24Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, dto_old, dto, Ac24.class, (CopyEventBeanInterfaceTwo)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 270 */       if (ac24Lst.size() > 0) {
/* 271 */         for (int j = 0; j < ac24Lst.size(); j++) {
/* 272 */           ((Ac24)ac24Lst.get(j)).setAaz162(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ162"))));
/* 273 */           ((Ac24)ac24Lst.get(j)).setAaz308(dto.getAaz308());
/* 274 */           if (((Ac24)ac24Lst.get(j)).getAae122().equals("eac070")) {
/* 275 */             ((Ac24)ac24Lst.get(j)).setEae001("AC02");
/*     */           }
/* 277 */           else if (medicalRetireBenefitDTO.getFlag().equals("0")) {
/* 278 */             ((Ac24)ac24Lst.get(j)).setEae001("AC20");
/*     */           } else {
/* 280 */             ((Ac24)ac24Lst.get(j)).setEae001("AC25");
/*     */           } 
/*     */ 
/*     */ 
/*     */           
/* 285 */           sess.save(ac24Lst.get(j));
/* 286 */           sess.flush();
/*     */         } 
/*     */       }
/*     */     } 
/* 290 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 298 */     HBSession sess = HBUtil.getHBSession();
/* 299 */     Ica1 ica1 = new Ica1();
/* 300 */     BeanUtil.propertyCopy(this.medicalRetireBenefitDTO, ica1);
/* 301 */     if (ica1.getEkc009() == null) {
/* 302 */       ica1.setEkc009(" ");
/*     */     }
/*     */     
/* 305 */     ica1.setEae007(new Long(ica1.getEae007().toString().substring(0, 6)));
/* 306 */     sess.save(ica1);
/* 307 */     sess.flush();
/* 308 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 313 */     HBSession sess = HBUtil.getHBSession();
/* 314 */     Ica1 ica1 = (Ica1)sess.load(Ica1.class, aaz308);
/* 315 */     this.medicalRetireBenefitDTO = new MedicalRetireBenefitDTO();
/* 316 */     CopyEventBeanExtends.copy(ica1, this.medicalRetireBenefitDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 322 */     HBSession session = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */     
/* 326 */     session.flush();
/*     */ 
/*     */     
/* 329 */     String eae007 = DateUtil.sysDateToNum().toString();
/*     */     
/* 331 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 334 */       CallableStatement proc = conn.prepareCall("{ call SIM_MEDICARE.P_MedRetiredMgmt(?,?,?,?,?) }");
/* 335 */       proc.setLong(1, this.medicalRetireBenefitDTO.getAac001().longValue());
/* 336 */       proc.setLong(2, Long.valueOf(eae007).longValue());
/* 337 */       proc.setString(3, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 338 */       proc.registerOutParameter(4, 4);
/* 339 */       proc.registerOutParameter(5, 12);
/* 340 */       proc.execute();
/* 341 */       Integer retcode = Integer.valueOf(proc.getInt(4));
/* 342 */       String errmsg = proc.getString(5);
/*     */       
/* 344 */       if (retcode.intValue() != 0) {
/* 345 */         throw new AppException(errmsg);
/*     */       }
/*     */     }
/* 348 */     catch (Exception e) {
/* 349 */       if (e instanceof AppException) {
/* 350 */         throw (AppException)e;
/*     */       }
/* 352 */       throw new AppException("鍩烘湰鍖荤枟淇濋櫓鍖荤枟浜哄憳绫诲埆鍙樻洿澶辫触", e);
/*     */     } 
/*     */ 
/*     */     
/* 356 */     session.flush();
/*     */ 
/*     */     
/* 359 */     String hql = "from Ic10 ic where ic.id.aac001=:aac001 and (ic.id.aae140='10' or ic.id.aae140='11' or ic.id.aae140='20')";
/* 360 */     Query query = session.createQuery(hql);
/* 361 */     query.setLong("aac001", this.medicalRetireBenefitDTO.getAac001().longValue());
/* 362 */     Ic10 ic10 = (Ic10)query.uniqueResult();
/*     */     
/* 364 */     if (ic10 != null) {
/* 365 */       ic10.setEkc008(this.medicalRetireBenefitDTO.getEkc008());
/* 366 */       session.update(ic10);
/* 367 */       session.flush();
/*     */     } else {
/* 369 */       ic10 = new Ic10();
/*     */       
/* 371 */       Ic10Id id = new Ic10Id();
/* 372 */       id.setAac001(this.medicalRetireBenefitDTO.getAac001());
/* 373 */       id.setAae140("20");
/*     */       
/* 375 */       ic10.setId(id);
/* 376 */       ic10.setAae199(this.medicalRetireBenefitDTO.getAaz001());
/* 377 */       ic10.setAic161("20");
/* 378 */       ic10.setAic162(this.medicalRetireBenefitDTO.getAic162());
/* 379 */       ic10.setAaa154("000");
/* 380 */       ic10.setAae200(new Long(0L));
/* 381 */       ic10.setAae201(new Long(0L));
/* 382 */       ic10.setAaa152("00");
/* 383 */       ic10.setAac022(new Long(0L));
/* 384 */       ic10.setAae203(new Long(0L));
/* 385 */       ic10.setAac019("0");
/* 386 */       ic10.setEac065(new Long(0L));
/* 387 */       ic10.setAae204(new Long(0L));
/* 388 */       ic10.setEkc002(new Long(0L));
/* 389 */       ic10.setAic164(new Double(0.0D));
/* 390 */       ic10.setAic165(new Double(0.0D));
/* 391 */       ic10.setEic009(new Double(0.0D));
/* 392 */       ic10.setAic166(new Double(0.0D));
/* 393 */       ic10.setAic167(new Double(0.0D));
/* 394 */       ic10.setEac048("0");
/* 395 */       ic10.setEae028("0");
/* 396 */       ic10.setEic022(new Long(0L));
/* 397 */       ic10.setEkc008(this.medicalRetireBenefitDTO.getEkc008());
/* 398 */       ic10.setAae013(this.medicalRetireBenefitDTO.getAae013());
/* 399 */       ic10.setEac115("0");
/*     */ 
/*     */       
/* 402 */       session.save(ic10);
/*     */       
/* 404 */       hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003='20'";
/* 405 */       query = session.createQuery(hql);
/* 406 */       query.setLong("aac001", this.medicalRetireBenefitDTO.getAac001().longValue());
/* 407 */       Ac60 ac60 = (Ac60)query.uniqueResult();
/* 408 */       if (ac60 == null) {
/* 409 */         ac60 = new Ac60();
/* 410 */         Ac60Id ac60_id = new Ac60Id();
/* 411 */         ac60_id.setAac001(this.medicalRetireBenefitDTO.getAac001());
/* 412 */         ac60_id.setEae003("20");
/* 413 */         ac60.setId(ac60_id);
/* 414 */         ac60.setAaz159(this.medicalRetireBenefitDTO.getAaz159());
/* 415 */         ac60.setAaz001(this.medicalRetireBenefitDTO.getAaz001());
/* 416 */         ac60.setEae007(this.medicalRetireBenefitDTO.getEae007());
/* 417 */         ac60.setAae145("0");
/* 418 */         ac60.setAae116("0");
/*     */         
/* 420 */         session.save(ac60);
/*     */       } else {
/* 422 */         Ac60Id ac60_id = new Ac60Id();
/* 423 */         ac60_id.setAac001(this.medicalRetireBenefitDTO.getAac001());
/* 424 */         ac60_id.setEae003("20");
/* 425 */         ac60.setId(ac60_id);
/* 426 */         ac60.setAaz159(this.medicalRetireBenefitDTO.getAaz159());
/* 427 */         ac60.setAaz001(this.medicalRetireBenefitDTO.getAaz001());
/* 428 */         ac60.setEae007(this.medicalRetireBenefitDTO.getEae007());
/* 429 */         ac60.setAae145("0");
/* 430 */         ac60.setAae116("0");
/*     */         
/* 432 */         session.update(ac60);
/*     */       } 
/* 434 */       session.flush();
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
/*     */   public static void setMedicalIsRetire(Long aaz308) throws AppException {
/* 479 */     HBSession sess = HBUtil.getHBSession();
/* 480 */     Query query_ac05 = sess.createQuery("from Ac05 a where a.aaz308=:aaz308");
/* 481 */     query_ac05.setLong("aaz308", aaz308.longValue());
/* 482 */     Ac05 ac05 = (Ac05)query_ac05.uniqueResult();
/* 483 */     Query query_ac02 = sess.createQuery("from Ac02 a where a.aaz159=:aaz159");
/* 484 */     query_ac02.setLong("aaz159", ac05.getAaz159().longValue());
/* 485 */     if (query_ac02.list().size() < 0)
/* 486 */       throw new AppException("鑾峰彇ac02 璁板綍澶辫触"); 
/* 487 */     Ac02 ac02 = query_ac02.list().get(0);
/* 488 */     Query query_ac24 = sess.createQuery("from Ac24 a where a.aaz308=:aaz308");
/* 489 */     query_ac24.setLong("aaz308", aaz308.longValue());
/* 490 */     List<Ac24> list_ac24 = query_ac24.list();
/* 491 */     SaveToLongKa05DTO dto = new SaveToLongKa05DTO();
/* 492 */     dto = (SaveToLongKa05DTO)CopyEventBeanExtends.longitudinalsToSidelongTo(list_ac24, dto, "aae122", "aae124");
/*     */     
/* 494 */     ac02.setAaz308(aaz308);
/* 495 */     ac02.setEac070(dto.getEac070());
/* 496 */     ac02.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 497 */     ac02.setAae036(HBUtil.getSysdate());
/* 498 */     sess.update(ac02);
/* 499 */     List<Ac20> list_ac20 = sess.createQuery("from Ac20 a where    aac031<>'3' and  a.aaz159=" + ac05.getAaz159()).list();
/* 500 */     if (!list_ac20.isEmpty()) {
/* 501 */       if (dto.getAaz289() != null) {
/* 502 */         ((Ac20)list_ac20.get(0)).setAaz289(dto.getAaz289());
/*     */       }
/* 504 */       ((Ac20)list_ac20.get(0)).setAaz308(aaz308);
/* 505 */       ((Ac20)list_ac20.get(0)).setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 506 */       ((Ac20)list_ac20.get(0)).setAae036(HBUtil.getSysdate());
/* 507 */       sess.update(list_ac20.get(0));
/*     */     } 
/*     */     
/* 510 */     List<Ac25> list_ac25 = sess.createQuery("from Ac25 a where  aac031<>'3' and  a.aaz159=" + ac05.getAaz159()).list();
/* 511 */     if (!list_ac25.isEmpty()) {
/* 512 */       if (dto.getAaz289() != null) {
/* 513 */         ((Ac25)list_ac25.get(0)).setAaz289(dto.getAaz289());
/*     */       }
/* 515 */       ((Ac25)list_ac25.get(0)).setAaz308(aaz308);
/* 516 */       ((Ac25)list_ac25.get(0)).setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 517 */       ((Ac25)list_ac25.get(0)).setAae036(HBUtil.getSysdate());
/* 518 */       sess.update(list_ac25.get(0));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\MedicalRetireBenefitBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
