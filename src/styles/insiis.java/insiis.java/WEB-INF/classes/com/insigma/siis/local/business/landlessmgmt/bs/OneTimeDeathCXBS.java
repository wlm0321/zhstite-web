/*     */ package WEB.com.insigma.siis.local.business.landlessmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageTransoutApplyEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.RetirePersonnelAccountDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.CalcOnceBenefitBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac83;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd1;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd2;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd8;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.dependant.entity.Ac80;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.OneTimeDeathCXDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitCalculateDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.JBbeneFitOnlinePayBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitTerminateDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Ac67;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Ict1;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.retirebenefitterminate.SuburRetireTerminateFormDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.io.Serializable;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class OneTimeDeathCXBS
/*     */   implements IEvent
/*     */ {
/*     */   OnceBenefitDTO onceBenefitDTO;
/*     */   List<OnceBenefitItemDTO> items;
/*     */   
/*     */   public static void checkJoinInsurance(Long aac001) throws AppException {
/*  85 */     HBSession sess = HBUtil.getHBSession();
/*  86 */     String hql = "from Ict1 ic where ic.aac001=:aac001 and eac060 ='800319' ";
/*  87 */     Query query = sess.createQuery(hql);
/*  88 */     query.setLong("aac001", aac001.longValue());
/*  89 */     List<Ict1> list = query.list();
/*  90 */     if (list != null && !list.isEmpty()) {
/*  91 */       throw new AppException("宸茬粡鍔炵悊杩囧煄涔″眳姘戝吇鑰佺粓姝㈡敮浠橈紒");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OneTimeDeathCXDTO loadBasicMessage(Long aac001) throws AppException {
/* 100 */     HBSession sess = HBUtil.getHBSession();
/* 101 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/* 102 */     Query query = sess.createQuery(hql);
/* 103 */     query.setLong("aac001", aac001.longValue());
/* 104 */     query.setString("eae003", "12");
/* 105 */     List<Ac60> list = query.list();
/*     */     
/* 107 */     if (list.isEmpty()) {
/* 108 */       throw new AppException("璇ヤ汉鍛樹笉鏄煄涔″眳姘戝吇鑰侀€€浼戜汉鍛?涓嶈兘鍔炵悊閫€浼戠粓姝?");
/*     */     }
/*     */     
/* 111 */     Ac60 ac60 = list.get(0);
/*     */ 
/*     */     
/* 114 */     if (!ac60.getAae116().equals("0") && !ac60.getAae116().equals("1")) {
/* 115 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佸凡缁忔槸缁堟鍙戞斁锛?);
/*     */     }
/* 117 */     if (ac60.getAae116().equals("1")) {
/* 118 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佹槸鏆傚仠鐘舵€?璇峰厛鍋氭仮澶嶏紒");
/*     */     }
/* 120 */     OneTimeDeathCXDTO OneTimeDeathCXDTO = new OneTimeDeathCXDTO();
/* 121 */     String hql1 = null;
/* 122 */     hql1 = "from Icn2 ic where ic.id.aac001=:aac001 ";
/* 123 */     Query query1 = sess.createQuery(hql1);
/* 124 */     query1.setLong("aac001", aac001.longValue());
/* 125 */     Icn2 icn2 = (Icn2)query1.uniqueResult();
/*     */     
/* 127 */     OneTimeDeathCXDTO.setAaz001(ac60.getAaz001());
/* 128 */     if (icn2 != null) {
/* 129 */       OneTimeDeathCXDTO.setAic162(DateUtil.formatDate(icn2.getAic162()));
/* 130 */       OneTimeDeathCXDTO.setAic165(Double.valueOf(icn2.getAic165().doubleValue() + icn2.getEnc003().doubleValue()));
/* 131 */       OneTimeDeathCXDTO.setEic009(icn2.getEic009());
/* 132 */       OneTimeDeathCXDTO.setAic167(icn2.getAic167());
/*     */     } 
/* 134 */     OneTimeDeathCXDTO.setEae007(ac60.getEae007());
/* 135 */     OneTimeDeathCXDTO.setAaz159(ac60.getAaz159());
/*     */     
/* 137 */     SysCal sysCal = new SysCal();
/* 138 */     int date = sysCal.getPyym().intValue();
/* 139 */     OneTimeDeathCXDTO.setEac061(Long.valueOf(date));
/* 140 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='12')";
/*     */     
/* 142 */     query = sess.createQuery(hql);
/* 143 */     query.setLong("aac001", aac001.longValue());
/* 144 */     List<Ac61> list_ac61 = query.list();
/*     */     
/* 146 */     for (Ac61 ac61 : list_ac61) {
/* 147 */       if (ac61.getAaa036().equals("129991")) {
/* 148 */         OneTimeDeathCXDTO.setElc001(ac61.getAae019()); continue;
/* 149 */       }  if (ac61.getAaa036().equals("129992")) {
/* 150 */         OneTimeDeathCXDTO.setElc002(ac61.getAae019());
/*     */       }
/*     */     } 
/*     */     
/* 154 */     String hql2 = "from Ac01 a where a.aac001=:aac001";
/* 155 */     Query query2 = sess.createQuery(hql2);
/* 156 */     query2.setLong("aac001", aac001.longValue());
/* 157 */     Ac01 ac01 = (Ac01)query2.uniqueResult();
/* 158 */     CopyIgnoreProperty.copy(ac01, OneTimeDeathCXDTO);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 163 */     String hql3 = "from Ac67 a where a.aac001=:aac001 and a.eae003='12' ";
/* 164 */     Query query3 = sess.createQuery(hql3);
/* 165 */     query3.setLong("aac001", aac001.longValue());
/* 166 */     Ac67 ac67 = (Ac67)query3.uniqueResult();
/* 167 */     if (ac67 != null) {
/* 168 */       OneTimeDeathCXDTO.setCc(ac67.getAae019());
/*     */     }
/*     */ 
/*     */     
/* 172 */     String hql4 = " from Ac82 ic where ic.aac001=:aac001 and  ic.eae003='12' and ic.aae002=:aae002 and ic.aae145='11' ";
/* 173 */     Query query4 = sess.createQuery(hql4);
/* 174 */     query4.setLong("aac001", aac001.longValue());
/* 175 */     query4.setLong("aae002", date);
/* 176 */     List<Ac82> list4 = query4.list();
/*     */     
/* 178 */     if (list4 != null && !list4.isEmpty()) {
/* 179 */       throw new AppException("璇ヤ汉鍛樺湪鏈笟鍔℃湡鏈夎皟璧勬垨琛ュ彂锛岃鍏堝鐞嗭紝鍐嶅仛缁堟锛?);
/*     */     }
/*     */ 
/*     */     
/* 183 */     String hql_11 = "from Ac20 a where a.aac001=:aac001 and a.aae140='12' ";
/* 184 */     Query query11 = sess.createQuery(hql_11);
/* 185 */     query11.setLong("aac001", aac001.longValue());
/* 186 */     Ac20 ac20 = (Ac20)query11.uniqueResult();
/* 187 */     if (ac20 != null) {
/* 188 */       CopyIgnoreProperty.copy(ac20, OneTimeDeathCXDTO);
/*     */     }
/* 190 */     return OneTimeDeathCXDTO;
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
/*     */   public BenefitTerminateDTO calculateBenefit(OneTimeDeathCXDTO benefitChangedDTO) throws AppException {
/* 205 */     BenefitTerminateDTO benefitTerminateDTO = new BenefitTerminateDTO();
/*     */     
/* 207 */     HBSession sess = HBUtil.getHBSession();
/* 208 */     HBTransaction trans = null;
/*     */     
/* 210 */     String hql2 = null;
/* 211 */     hql2 = "from Icn2 ic where ic.id.aac001=:aac001 ";
/* 212 */     Query query2 = sess.createQuery(hql2);
/* 213 */     query2.setLong("aac001", benefitChangedDTO.getAac001().longValue());
/* 214 */     Icn2 icn2 = (Icn2)query2.uniqueResult();
/* 215 */     Double eic007 = Double.valueOf(0.0D);
/* 216 */     if (icn2 != null) {
/*     */ 
/*     */       
/* 219 */       calculatePsAccount(benefitChangedDTO.getAac001(), benefitChangedDTO.getAaz159(), benefitChangedDTO.getEac061());
/*     */ 
/*     */ 
/*     */       
/* 223 */       List<RetirePersonnelAccountDTO> list = ArchivesCommonBS.getRetirePersonnelAccount(benefitChangedDTO.getAaz159());
/* 224 */       if (list == null || list.isEmpty()) {
/* 225 */         throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍩庝埂灞呮皯鍏昏€侀€€浼戣处鎴蜂俊鎭紒");
/*     */       }
/*     */       
/* 228 */       RetirePersonnelAccountDTO retirePersonnelAccountDTO = list.get(0);
/* 229 */       eic007 = Double.valueOf(Arith.round(Arith.sub(Arith.add(retirePersonnelAccountDTO.getAic200().doubleValue(), retirePersonnelAccountDTO.getAic201().doubleValue()), 
/* 230 */               Arith.add(retirePersonnelAccountDTO.getAic340().doubleValue(), retirePersonnelAccountDTO.getAic202().doubleValue())), 2));
/*     */     } else {
/* 232 */       BenefitCalculateDTO benefitCalculateDTO = new BenefitCalculateDTO();
/* 233 */       JBbeneFitOnlinePayBS bsonline = new JBbeneFitOnlinePayBS();
/* 234 */       benefitCalculateDTO.setAac001(benefitChangedDTO.getAac001());
/* 235 */       benefitCalculateDTO.setAae140("12");
/* 236 */       benefitCalculateDTO.setAae042(benefitChangedDTO.getEac061());
/* 237 */       benefitCalculateDTO.setFlag1("0");
/* 238 */       benefitCalculateDTO = bsonline.benifitInitialization(benefitCalculateDTO);
/* 239 */       OldageTransoutApplyEventBS bs = new OldageTransoutApplyEventBS();
/* 240 */       bs.OldAccountCalculate(benefitChangedDTO.getAaz159(), benefitChangedDTO.getEac061(), "2");
/*     */       
/* 242 */       HBSession session = HBUtil.getHBSession();
/* 243 */       SQLQuery sqlquery = session.createSQLQuery("Select nvl(sum(a.eac027+a.eac028+a.eac029+a.eac030),0) eic005,nvl(Sum(a.eac028+a.eac030),0) eic006  From Ic02 a,(Select Max(a.aae001) aae001,a.aaz159 From ic02 a Where a.aaz159 In (:aaz159) Group By a.aaz159) b Where a.aaz159 = b.aaz159 And a.aae001 = b.aae001 ");
/*     */ 
/*     */ 
/*     */       
/* 247 */       sqlquery.setParameter("aaz159", benefitChangedDTO.getAaz159());
/* 248 */       Object[] obj = (Object[])sqlquery.uniqueResult();
/* 249 */       if (obj != null) {
/* 250 */         eic007 = Double.valueOf(Double.valueOf(obj[0].toString()).doubleValue());
/*     */       }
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
/* 273 */     benefitTerminateDTO.setEic007(eic007);
/*     */ 
/*     */ 
/*     */     
/* 277 */     String hql = "select nvl(sum(b.aae019),0) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140='12')";
/*     */ 
/*     */ 
/*     */     
/* 281 */     Query query = sess.createQuery(hql);
/* 282 */     query.setLong("aac001", benefitChangedDTO.getAac001().longValue());
/* 283 */     query.setLong("eac064", benefitChangedDTO.getEac061().longValue());
/*     */     
/* 285 */     Iterator<?> iterator = query.iterate();
/* 286 */     Double eic015 = null;
/* 287 */     if (iterator.hasNext()) {
/* 288 */       eic015 = (Double)iterator.next();
/*     */     }
/*     */     
/* 291 */     Double money = Double.valueOf(0.0D);
/* 292 */     String hql_ac01 = null;
/* 293 */     hql_ac01 = "from Ac01 ic where ic.aac001=:aac001";
/* 294 */     Query queryac01 = sess.createQuery(hql_ac01);
/* 295 */     queryac01.setLong("aac001", benefitChangedDTO.getAac001().longValue());
/* 296 */     Ac01 ac01 = (Ac01)queryac01.uniqueResult();
/*     */ 
/*     */     
/* 299 */     benefitTerminateDTO.setEic015(Double.valueOf(eic015.doubleValue() * -1.0D));
/* 300 */     benefitTerminateDTO.setSzfje(Double.valueOf(4000.0D));
/* 301 */     benefitTerminateDTO.setFxjje(Double.valueOf(10000.0D));
/*     */     
/* 303 */     benefitTerminateDTO.setEac046(Double.valueOf(Arith.round(Arith.sub(benefitTerminateDTO.getEic007().doubleValue() + 14000.0D, eic015.doubleValue()), 2)));
/*     */     
/* 305 */     return benefitTerminateDTO;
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
/*     */   public void calculatePsAccount(Long aac001, Long aaz159, Long eac061) throws AppException {
/* 323 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 326 */       CallableStatement proc = conn.prepareCall("{ call SBP_NTBAccount.P_CalculateRtAccount(?,?,?,?) }");
/* 327 */       proc.setLong(1, aac001.longValue());
/* 328 */       proc.setLong(2, aaz159.longValue());
/* 329 */       proc.setLong(3, eac061.longValue());
/* 330 */       proc.setString(4, "2");
/* 331 */       proc.execute();
/* 332 */     } catch (Exception e) {
/* 333 */       if (e instanceof AppException) {
/* 334 */         throw (AppException)e;
/*     */       }
/* 336 */       throw new AppException("閫€浼戜汉鍛樹釜浜鸿处鎴风粨鎭け璐?, e);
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
/*     */   public Object save(SuburRetireTerminateFormDTO benefitTerminateFormDTO, Long aaz308) throws AppException {
/* 349 */     HBSession sess = HBUtil.getHBSession();
/* 350 */     Ac60Id id = new Ac60Id();
/* 351 */     id.setAac001(benefitTerminateFormDTO.getAac001());
/* 352 */     id.setEae003("12");
/* 353 */     Ac60 ac60 = (Ac60)sess.load(Ac60.class, (Serializable)id);
/* 354 */     ac60.setAae116("2");
/* 355 */     sess.update(ac60);
/*     */ 
/*     */     
/* 358 */     Ac02 ac02 = (Ac02)sess.load(Ac02.class, benefitTerminateFormDTO.getAaz159());
/* 359 */     if (ac02 == null) {
/* 360 */       throw new AppException("璇ヤ汉鍛樻棤姝ゅ弬淇濆叧绯伙紒");
/*     */     }
/* 362 */     Ac02DTO ac02_new = new Ac02DTO();
/* 363 */     CopyEventBeanExtends.copy(ac02, ac02_new);
/* 364 */     ac02_new.setAac008("4");
/* 365 */     ac02_new.setAaz308(aaz308);
/* 366 */     ac02_new.setEaz132("2");
/* 367 */     ac02_new.setAae031((new SysCal()).getOpym());
/* 368 */     ac02_new.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 369 */     ac02_new.setAae036((new SysCal()).getSysdate());
/* 370 */     List<Ac02DTO> list = new ArrayList<Ac02DTO>();
/* 371 */     list.add(ac02_new);
/*     */ 
/*     */     
/* 374 */     (new ArchivesPublicBS()).insuredRelationMaintain(list, null, (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     
/* 376 */     String hql = "from Ac20 a where a.aaz159=:aaz159";
/* 377 */     Query query = sess.createQuery(hql);
/* 378 */     query.setLong("aaz159", benefitTerminateFormDTO.getAaz159().longValue());
/* 379 */     List<Ac20> list_ac20 = query.list();
/* 380 */     if (list_ac20.isEmpty()) {
/* 381 */       throw new AppException("璇ヤ汉鍛樻棤濮旀墭鍏崇郴锛?);
/*     */     }
/* 383 */     List<Ac20DTO> list_dto = new ArrayList<Ac20DTO>();
/* 384 */     for (Ac20 ac20 : list_ac20) {
/* 385 */       Ac20DTO ac20DTO = new Ac20DTO();
/* 386 */       CopyEventBeanExtends.copy(ac20, ac20DTO);
/* 387 */       ac20DTO.setAac031("3");
/* 388 */       ac20DTO.setAaz308(aaz308);
/* 389 */       ac20DTO.setEaz132("2");
/* 390 */       ac20DTO.setAae031((new SysCal()).getOpym());
/* 391 */       ac20DTO.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 392 */       ac20DTO.setAae036((new SysCal()).getSysdate());
/* 393 */       list_dto.add(ac20DTO);
/*     */     } 
/* 395 */     (new ArchivesPublicBS()).entrustRelationMaintain(list_dto, null, (InsuranceRelationInterFace)new InsuranceRelation());
/*     */ 
/*     */     
/* 398 */     Ac82 ac82 = new Ac82();
/* 399 */     BeanUtil.propertyCopy(this.onceBenefitDTO, ac82);
/* 400 */     if ((this.onceBenefitDTO.getAae009() == null || this.onceBenefitDTO.getAae009().equals("")) && this.onceBenefitDTO.getAae010() != null && !this.onceBenefitDTO.getAae010().equals("") && this.onceBenefitDTO.getAae133() != null && !this.onceBenefitDTO.getAae133().equals("")) {
/* 401 */       ac82.setAae009(this.onceBenefitDTO.getAae133());
/*     */     }
/* 403 */     Long eaz047 = new Long(HBUtil.getSequence("SQ_EAZ047"));
/* 404 */     SysCal syscal = new SysCal();
/* 405 */     ac82.setEaz047(eaz047);
/* 406 */     ac82.setAae002(syscal.getPyym());
/* 407 */     ac82.setEae014("1");
/*     */ 
/*     */     
/* 410 */     Ae02 ae02 = (Ae02)sess.load(Ae02.class, this.onceBenefitDTO.getAaz002());
/* 411 */     String aaa121 = ae02.getAaa121();
/*     */     
/* 413 */     double eac046 = 0.0D;
/* 414 */     int count = 0;
/* 415 */     for (int i = 0; i < this.items.size(); i++) {
/* 416 */       OnceBenefitItemDTO obiDTO = this.items.get(i);
/* 417 */       CalcOnceBenefitBS cobBS = new CalcOnceBenefitBS();
/* 418 */       cobBS.setAac001(ac82.getAac001());
/* 419 */       cobBS.setAaa036(obiDTO.getAaa036());
/* 420 */       cobBS.setAae019(obiDTO.getAae019());
/* 421 */       cobBS.setAae041(obiDTO.getAae041());
/* 422 */       cobBS.setAae042(obiDTO.getAae042());
/* 423 */       cobBS.setCheckTermYM(false);
/* 424 */       cobBS.calc();
/* 425 */       for (int j = 0; j < cobBS.getDetailList().size(); j++) {
/* 426 */         Long eaz048 = new Long(HBUtil.getSequence("SQ_EAZ048"));
/* 427 */         BenefitPayDetailDTO detailDTO = cobBS.getDetailList().get(j);
/* 428 */         Ac83 ac83 = new Ac83();
/* 429 */         BeanUtil.propertyCopy(detailDTO, ac83);
/* 430 */         ac83.setEaz048(eaz048);
/* 431 */         ac83.setEaz047(eaz047);
/* 432 */         sess.save(ac83);
/* 433 */         eac046 = Arith.add(eac046, ac83.getAae019().doubleValue());
/* 434 */         count++;
/*     */       } 
/*     */     } 
/* 437 */     if (count > 0) {
/* 438 */       Long eaz070 = null;
/* 439 */       Long eaz035 = null;
/* 440 */       if (ac82.getAae145().equals("21")) {
/* 441 */         eaz070 = new Long(HBUtil.getSequence("SQ_EAZ070"));
/* 442 */         eaz035 = new Long(HBUtil.getSequence("SQ_EAZ035"));
/*     */       } else {
/* 444 */         eaz070 = new Long(0L);
/* 445 */         eaz035 = new Long(0L);
/*     */       } 
/* 447 */       ac82.setEaz070(eaz070);
/* 448 */       ac82.setEaz035(eaz035);
/* 449 */       ac82.setEac046(Double.valueOf(eac046));
/* 450 */       double eic013 = 0.0D;
/* 451 */       ac82.setEic013(new Double(eic013));
/* 452 */       sess.save(ac82);
/*     */ 
/*     */       
/* 455 */       if (ac82.getAae145().equals("21") && !ac82.getEae003().equals("50")) {
/*     */ 
/*     */         
/* 458 */         Long aac001 = ac82.getAac001();
/* 459 */         if (ae02.getAaa121().equals("L20001")) {
/* 460 */           List<Ac80> Ac80List = sess.createQuery("from Ac80 a where a.aaz002=:aaz002 and a.eac049='17' and a.eje002='1'").setLong("aaz002", ae02.getAaz002().longValue()).list();
/* 461 */           if (!Ac80List.isEmpty() && ((Ac80)Ac80List.get(0)).getAaz253() != null) {
/* 462 */             aac001 = ((Ac80)Ac80List.get(0)).getAaz253();
/*     */           }
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 468 */         FinancePayDTO fp = new FinancePayDTO();
/* 469 */         Ae10 ae10 = (Ae10)sess.load(Ae10.class, ac82.getAaz001());
/* 470 */         Ab01 ab01 = (Ab01)sess.load(Ab01.class, ac82.getAaz001());
/* 471 */         Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/*     */         
/* 473 */         fp.setAaa121(ae02.getAaa121());
/* 474 */         fp.setAaz002(this.onceBenefitDTO.getAaz002());
/* 475 */         fp.setAae002(ac82.getAae002());
/* 476 */         fp.setAae145(ac82.getAae145());
/* 477 */         fp.setEad031(ac82.getEac046());
/* 478 */         fp.setAaz001(ac82.getAaz001());
/* 479 */         fp.setAac001(aac001);
/* 480 */         fp.setAae008(ac82.getEaz049());
/* 481 */         if ((ac82.getEaz049() == null || ac82.getEaz049().equals("")) && ac82.getAae008() != null && !ac82.getAae008().equals("")) {
/* 482 */           fp.setAae008(ac82.getAae008());
/*     */         }
/* 484 */         fp.setAae009(ac82.getAae009());
/* 485 */         fp.setAae010(ac82.getAae010());
/* 486 */         fp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 487 */         FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/* 488 */         fpa.setAaz159(ac82.getAaz159());
/* 489 */         fpa.setAab001(ab01.getAab001());
/* 490 */         fpa.setAab004(ae10.getAab004());
/* 491 */         fpa.setEac001(ac01.getEac001());
/* 492 */         fpa.setAac003(ac01.getAac003());
/* 493 */         fpa.setEae021(this.onceBenefitDTO.getEae021());
/* 494 */         fpa.setAae133(this.onceBenefitDTO.getAae133());
/* 495 */         fpa.setAae136(this.onceBenefitDTO.getAae136());
/* 496 */         fpa.setAab019(ab01.getAab019());
/* 497 */         fpa.setAab020(ab01.getAab020());
/* 498 */         fpa.setEae055(this.onceBenefitDTO.getEae055());
/* 499 */         fpa.setEae056(this.onceBenefitDTO.getEae056());
/*     */         
/* 501 */         Iterator<Object[]> it = sess.createQuery("select c.aaa157,sum(b.aae019) from Ac82 a,Ac83 b,Aa17 c where a.eaz047=b.eaz047 and b.aaa036=c.aaa036 and a.aaz308=:aaz308 group by c.aaa157")
/* 502 */           .setLong("aaz308", ac82.getAaz308().longValue()).list().iterator();
/* 503 */         ArrayList<FinancePayItemDTO> fundList = new ArrayList<FinancePayItemDTO>();
/* 504 */         while (it.hasNext()) {
/* 505 */           Object[] obj = it.next();
/* 506 */           FinancePayItemDTO item = new FinancePayItemDTO();
/* 507 */           item.setAaa157((String)obj[0]);
/* 508 */           item.setEad018((Double)obj[1]);
/* 509 */           fundList.add(item);
/*     */         } 
/* 511 */         StringBuffer sb = new StringBuffer();
/* 512 */         JSONObject jsonin = JSONObject.fromObject(fp);
/* 513 */         sb.append(jsonin.toString());
/* 514 */         sb.append(";");
/* 515 */         JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 516 */         sb.append(jsonarr.toString());
/* 517 */         sb.append(";");
/* 518 */         jsonin = JSONObject.fromObject(fpa);
/* 519 */         sb.append(jsonin.toString());
/*     */         
/* 521 */         String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 522 */         JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 523 */         if (jsonobj.getInt("ri_ret") != 0) {
/* 524 */           throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */         }
/* 526 */         Long ead001 = Long.valueOf(jsonobj.getLong("ead001"));
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 531 */         if (this.onceBenefitDTO.getEaz049() != null && !this.onceBenefitDTO.getEaz049().equals("") && 
/* 532 */           this.onceBenefitDTO.getAae009() != null && !this.onceBenefitDTO.getAae009().equals("") && 
/* 533 */           this.onceBenefitDTO.getAae010() != null && !this.onceBenefitDTO.getAae010().equals(""))
/*     */         {
/* 535 */           if (!aaa121.equals("I10009") && !aaa121.equals("I10014") && !aaa121.equals("M10001") && 
/* 536 */             !aaa121.equals("L10002") && !aaa121.equals("L10003") && !aaa121.equals("L10004")) aaa121.equals("L10009");
/*     */         
/*     */         }
/*     */ 
/*     */ 
/*     */         
/* 542 */         Acd8 acd8 = new Acd8();
/* 543 */         BeanUtil.propertyCopy(ac82, acd8);
/* 544 */         acd8.setEad001(ead001);
/* 545 */         acd8.setEaz035(eaz035);
/* 546 */         acd8.setEac063(acd8.getEac046());
/* 547 */         sess.save(acd8);
/* 548 */         sess.flush();
/*     */ 
/*     */         
/* 551 */         String sql = "insert into abc1(aae002,ead001,eaz035,eae003,aae008,aae145,aaz001,eac046,eac063,eac090) ";
/* 552 */         sql = String.valueOf(sql) + "select aae002,ead001,eaz035,eae003,aae008,aae145,aaz001,eac046,eac063,eac090 ";
/* 553 */         sql = String.valueOf(sql) + "from (select a.aae002,a.ead001,a.eaz035,a.eae003,'9999' aae008,a.aae145,a.aaz001,sum(a.eac046) eac046,sum(a.eac063) eac063,count(distinct a.aac001) eac090 ";
/* 554 */         sql = String.valueOf(sql) + "from acd8 a where a.eaz070=" + eaz070;
/* 555 */         sql = String.valueOf(sql) + " group by a.aae002,a.ead001,a.eaz035,a.eae003,a.aae145,a.aaz001)";
/* 556 */         HBUtil.executeUpdate(sql);
/*     */ 
/*     */         
/* 559 */         sql = "insert into abc2(aae002,ead001,eaz035,eae003,aae008,aae145,aaz001,aab019,aaa157,eac046) ";
/* 560 */         sql = String.valueOf(sql) + "select  aae002,ead001,eaz035,eae003,aae008,aae145,aaz001,aab019,aaa157,eac046 ";
/* 561 */         sql = String.valueOf(sql) + "from (select a.aae002,a.ead001,a.eaz035,a.eae003,'9999' aae008,a.aae145,a.aaz001,d.aab019,e.aaa157,sum(c.aae019) eac046 ";
/* 562 */         sql = String.valueOf(sql) + "from acd8 a,ac82 b,ac83 c,ab01 d,aa17 e ";
/* 563 */         sql = String.valueOf(sql) + "where a.eaz070=" + eaz070 + " and a.eaz070=b.eaz070 and b.eaz047=c.eaz047 and a.aaz001=d.aaz001 and c.aaa036=e.aaa036 ";
/* 564 */         sql = String.valueOf(sql) + "group by a.aae002,a.ead001,a.eaz035,a.eae003,a.aae145,a.aaz001,d.aab019,e.aaa157)";
/* 565 */         HBUtil.executeUpdate(sql);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 572 */     return null;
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
/* 583 */     HBSession sess = HBUtil.getHBSession();
/* 584 */     Acd1 acd1 = (Acd1)sess.load(Acd1.class, aaz308);
/* 585 */     this.onceBenefitDTO = new OnceBenefitDTO();
/* 586 */     BeanUtil.propertyCopy(acd1, this.onceBenefitDTO);
/*     */     
/* 588 */     this.items = new ArrayList<OnceBenefitItemDTO>();
/* 589 */     List<Acd2> acd2List = sess.createQuery("from Acd2 a where a.id.aaz308=" + aaz308).list();
/* 590 */     for (int i = 0; i < acd2List.size(); i++) {
/* 591 */       Acd2 acd2 = acd2List.get(i);
/* 592 */       OnceBenefitItemDTO obiDTO = new OnceBenefitItemDTO();
/* 593 */       BeanUtil.propertyCopy(acd2, obiDTO);
/* 594 */       obiDTO.setAaz308(acd2.getId().getAaz308());
/* 595 */       obiDTO.setAaa036(acd2.getId().getAaa036());
/* 596 */       this.items.add(obiDTO);
/*     */     } 
/*     */   }
/*     */ 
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
/*     */   
/*     */   public OnceBenefitDTO getOnceBenefitDTO() {
/* 612 */     return this.onceBenefitDTO;
/*     */   }
/*     */   
/*     */   public void setOnceBenefitDTO(OnceBenefitDTO onceBenefitDTO) {
/* 616 */     this.onceBenefitDTO = onceBenefitDTO;
/*     */   }
/*     */   
/*     */   public List<OnceBenefitItemDTO> getItems() {
/* 620 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<OnceBenefitItemDTO> items) {
/* 624 */     this.items = items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 631 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landlessmgmt\bs\OneTimeDeathCXBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
