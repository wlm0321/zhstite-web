/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.StatAccountMaintainDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab03;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.AlertRetireEbentBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitConfirmSaveDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcResultItemsDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RetireAdminAuditDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic09;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10Id;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.ListDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmBS;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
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
/*     */ public class LandbenefitBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private List<ListDTO> items;
/*     */   private BenefitConfirmSaveDTO dto;
/*     */   private AcceptConfirmDTO ic09DTO;
/*     */   
/*     */   public AcceptConfirmDTO getIc09DTO() {
/*  62 */     return this.ic09DTO;
/*     */   }
/*     */   
/*     */   public void setIc09DTO(AcceptConfirmDTO ic09DTO) {
/*  66 */     this.ic09DTO = ic09DTO;
/*     */   }
/*     */   
/*     */   public List<ListDTO> getItems() {
/*  70 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<ListDTO> items) {
/*  74 */     this.items = items;
/*     */   }
/*     */ 
/*     */   
/*     */   public BenefitConfirmSaveDTO getDto() {
/*  79 */     return this.dto;
/*     */   }
/*     */   
/*     */   public void setDto(BenefitConfirmSaveDTO dto) {
/*  83 */     this.dto = dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public RetireAdminAuditDTO canEnjoyFixBenefit(Long aac001) throws AppException {
/*  88 */     RetireAdminAuditDTO dto = new RetireAdminAuditDTO();
/*  89 */     HBSession session = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */     
/*  93 */     List<Ac60> ac60_jb = session.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('12') and a.aae116<>'2'").setLong("aac001", aac001.longValue()).list();
/*  94 */     if (ac60_jb.size() > 0) {
/*  95 */       throw new AppException("璇ヤ汉鍛樿繕鍦ㄤ韩鍙楀煄涔″眳姘戝吇鑰佸緟閬囷紝璇峰厛缁堟鍏跺緟閬囷紒");
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 100 */     Ac01 ac01 = (Ac01)session.createQuery("from Ac01 a where a.aac001=:aac001").setLong("aac001", aac001.longValue()).uniqueResult();
/*     */     
/* 102 */     String hql = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('13') and a.aae116='0'";
/* 103 */     Query query = session.createQuery(hql);
/* 104 */     query.setLong("aac001", aac001.longValue());
/* 105 */     List<Ac60> list = query.list();
/* 106 */     if (list.isEmpty()) {
/* 107 */       throw new AppException("璇ヤ汉鍛樹笉浜彈琚緛鍦板緟閬? 鎴栬€呭凡缁忚鍙戣繃浜嗭紒");
/*     */     }
/* 109 */     BeanUtil.propertyCopy(list.get(0), dto);
/* 110 */     dto.setEae007o(((Ac60)list.get(0)).getEae007());
/*     */     
/* 112 */     Ab01 ab01 = (Ab01)session.load(Ab01.class, ((Ac60)list.get(0)).getAaz001());
/* 113 */     dto.setAab001o(ab01.getAab001());
/*     */     
/* 115 */     Ae10 ae10 = (Ae10)session.load(Ae10.class, ((Ac60)list.get(0)).getAaz001());
/* 116 */     dto.setAab004o(ae10.getAab004());
/*     */     
/* 118 */     List<Ic10> ic10temp = session.createQuery("from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='13' and a.eae028 in ('0','1')").setLong("aac001", aac001.longValue()).list();
/* 119 */     if (!ic10temp.isEmpty()) {
/* 120 */       throw new AppException("璇ヤ汉鍛樻槸93骞村墠琚緛鍦颁韩鍙椾汉鍛?涓嶈兘鍦ㄨ妯″潡鍋氾紒");
/*     */     }
/*     */ 
/*     */     
/* 124 */     List<Ic10> ic10List = session.createQuery("from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='13'").setLong("aac001", aac001.longValue()).list();
/* 125 */     if (ic10List.isEmpty()) {
/* 126 */       throw new AppException("璇ヤ汉鍛樺吇鑰佸熀纭€妗ｆ涓棤鏁版嵁锛?);
/*     */     }
/*     */ 
/*     */     
/* 130 */     List<Ic09> ic09List = session.createQuery("from Ic09 a where a.aac001=:aac001 and a.aae140='10' and a.eic081='06' order by a.aaz308 desc").setLong("aac001", aac001.longValue()).list();
/* 131 */     if (ic09List.size() > 0) {
/* 132 */       Long aaz002 = ((Ic09)ic09List.get(0)).getAaz002();
/* 133 */       Ae02 ae02 = (Ae02)session.get(Ae02.class, aaz002);
/* 134 */       if (ae02 != null && ae02.getAae016().equals("0")) {
/* 135 */         throw new AppException("璇ヤ汉鍛橀€€浼戝緟閬囧凡缁忔牳瀹氾紝浣嗚繕鏈鏍革紝璇峰姞蹇鏍歌繘搴︼紒");
/*     */       }
/*     */     } 
/*     */     
/* 139 */     BeanUtil.propertyCopy(ic10List.get(0), dto);
/* 140 */     dto.setAic162o(new Long(DateUtil.getYM(((Ic10)ic10List.get(0)).getAic162()).intValue()));
/* 141 */     dto.setEac115o(((Ic10)ic10List.get(0)).getEac115());
/*     */     
/* 143 */     dto.setEic022oy(Long.valueOf(((Ic10)ic10List.get(0)).getEic022().longValue() / 12L));
/* 144 */     dto.setEic022om(Long.valueOf(((Ic10)ic10List.get(0)).getEic022().longValue() % 12L));
/*     */     
/* 146 */     String eac310 = getTueiXTime(aac001, "EAC310");
/* 147 */     if (eac310 == null) {
/* 148 */       eac310 = "0";
/*     */     }
/*     */     
/* 151 */     Long eae007 = ((Ac60)list.get(0)).getEae007();
/* 152 */     if (eac310.equals("0")) {
/* 153 */       if (eae007.longValue() >= 201109L) {
/* 154 */         dto.setAic162t(new Long(DateUtil.getYM(((Ic10)ic10List.get(0)).getAic162()).intValue()));
/* 155 */         dto.setAic162(((Ic10)ic10List.get(0)).getAic162());
/*     */       } else {
/* 157 */         dto.setAic162t(Long.valueOf(201108L));
/* 158 */         dto.setAic162(DateUtil.parseDate("2011-08-31"));
/* 159 */         eae007 = Long.valueOf(201109L);
/*     */       } 
/*     */     } else {
/* 162 */       Long aic162 = (new AlertRetireEbentBS()).getTueiXTime(aac001);
/* 163 */       if (aic162 == null) {
/* 164 */         dto.setAic162t((new SysCal()).getPjym());
/* 165 */         dto.setAic162(DateUtil.compactStringToDate((new SysCal()).getPjym() + "01"));
/*     */       } else {
/* 167 */         dto.setAic162t(aic162);
/* 168 */         dto.setAic162(DateUtil.compactStringToDate(aic162 + "01"));
/*     */       } 
/* 170 */       eae007 = new Long(DateUtil.addMonths(dto.getAic162t().intValue(), 1));
/*     */     } 
/* 172 */     dto.setEac310(eac310);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 177 */     PeopleInsuranceDTO personelDto = (new PersonnelCollectBS())
/* 178 */       .getPersonInsureInfoByStatus(aac001, "10");
/*     */     
/* 180 */     if (!personelDto.getEac070().equals("1")) {
/* 181 */       throw new AppException("璇ヤ汉鍛樿繕鏈姙鐞嗭紙鍦ㄨ亴杞€€浼戯級涓氬姟锛?);
/*     */     }
/*     */     
/* 184 */     dto.setAae200(new Long(0L));
/* 185 */     if (personelDto.getAic001() != null && personelDto.getAic001().longValue() > 0L) {
/* 186 */       dto.setAae200(personelDto.getAic001());
/*     */     }
/*     */ 
/*     */     
/* 190 */     String eac304 = getTueiXTime(aac001, "EAC304");
/* 191 */     if (eac304 != null) {
/* 192 */       dto.setEac304(new Long(eac304));
/*     */     } else {
/* 194 */       dto.setEac304(new Long(0L));
/*     */     } 
/*     */     
/* 197 */     dto.setAaz159(personelDto.getAaz159());
/*     */     
/* 199 */     CommonQueryBS query1 = new CommonQueryBS();
/* 200 */     query1.setConnection(session.connection());
/* 201 */     query1.setQuerySQL("select sum(t.eac003) eic022 from AC43 t  where  t.aae140='10'  and t.aae017='0' and t.aac001=" + aac001 + " and t.aaz159=" + dto.getAaz159());
/* 202 */     Vector<?> vector = query1.query();
/* 203 */     Iterator<?> iterator = vector.iterator();
/* 204 */     Long eic022 = Long.valueOf(0L);
/* 205 */     while (iterator.hasNext()) {
/* 206 */       HashMap obj = (HashMap)iterator.next();
/* 207 */       eic022 = Long.valueOf(obj.get("eic022").toString());
/*     */     } 
/*     */ 
/*     */     
/* 211 */     if (eic022.longValue() + dto.getAae200().longValue() + dto.getEac304().longValue() < 180L) {
/* 212 */       throw new AppException("璇ヤ汉鍛樼即璐规湀鏁颁笉婊?5骞达紒");
/*     */     }
/* 214 */     if (eic022.longValue() > 180L) {
/* 215 */       throw new AppException("璇ヤ汉鍛樼即璐规湀鏁板凡瓒呰繃15骞翠簡锛?);
/*     */     }
/*     */     
/* 218 */     dto.setAae201(eic022);
/* 219 */     dto.setEic022(Long.valueOf(dto.getAae200().longValue() + dto.getAae201().longValue() + dto.getEac304().longValue()));
/* 220 */     Long aaz001 = null;
/*     */     
/* 222 */     aaz001 = ((Ac60)list.get(0)).getAaz001();
/*     */ 
/*     */     
/* 225 */     String aac022 = getTueiXTime(aac001, "AAC022");
/* 226 */     if (aac022 != null) {
/* 227 */       dto.setAac022(new Long(aac022));
/*     */     } else {
/* 229 */       dto.setAac022(new Long(0L));
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 234 */     String hql2 = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='13')";
/* 235 */     Query query2 = session.createQuery(hql2);
/* 236 */     query2.setLong("aac001", aac001.longValue());
/* 237 */     List<Ac61> list_ac61 = query2.list();
/* 238 */     Double aa = Double.valueOf(0.0D);
/* 239 */     Long now_time = (new SysCal()).getPyym();
/* 240 */     for (Ac61 ac61 : list_ac61) {
/* 241 */       if (ac61.getAae041().longValue() <= now_time.intValue() && ac61.getAae041() != null && (
/* 242 */         ac61.getAae042() == null || ac61.getAae042().longValue() >= now_time.intValue())) {
/* 243 */         aa = Double.valueOf(aa.doubleValue() + ac61.getAae019().doubleValue());
/*     */       }
/*     */     } 
/*     */     
/* 247 */     dto.setEic110(aa);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 257 */     String hql4 = "from Ab03 a where a.aaz001=:aaz001 and  a.aaz312='AAA111'";
/* 258 */     Query query4 = session.createQuery(hql4);
/* 259 */     query4.setLong("aaz001", aaz001.longValue());
/* 260 */     Ab03 ab03 = (Ab03)query4.uniqueResult();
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
/* 297 */     if (ab03.getAaz313().equals("0")) {
/* 298 */       dto.setAaz001(new Long(251052L));
/* 299 */     } else if (ab03.getAaz313().equals("1")) {
/* 300 */       dto.setAaz001(new Long(251051L));
/* 301 */     } else if (ab03.getAaz313().equals("2")) {
/* 302 */       dto.setAaz001(new Long(251053L));
/*     */     } 
/*     */     
/* 305 */     dto.setAaz001s(aaz001);
/* 306 */     ab01 = (Ab01)session.load(Ab01.class, dto.getAaz001());
/* 307 */     dto.setAab001(ab01.getAab001());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 312 */     OldBenfitconfirmBS bs2 = new OldBenfitconfirmBS();
/* 313 */     Integer aaa = Integer.valueOf(139);
/* 314 */     aaa = bs2.findperson_age(aac001, eae007);
/*     */     
/* 316 */     List<StatAccountMaintainDTO> list_ic02 = PersonnelCollectBS.getIncumbencyPersonnelAccount(personelDto.getAaz159());
/*     */     
/* 318 */     StatAccountMaintainDTO statAccountMaintainDTO = list_ic02.get(0);
/*     */     
/* 320 */     double eic006 = Arith.round(Arith.add(statAccountMaintainDTO.getEac028().doubleValue(), statAccountMaintainDTO.getEac030().doubleValue()), 2);
/*     */ 
/*     */     
/* 323 */     double eic005 = Arith.round(Arith.add(Arith.add(Arith.add(statAccountMaintainDTO.getEac028().doubleValue(), statAccountMaintainDTO.getEac030().doubleValue()), 
/* 324 */             statAccountMaintainDTO.getEac027().doubleValue()), statAccountMaintainDTO.getEac029().doubleValue()), 2);
/*     */     
/* 326 */     double aae119 = Arith.round(eic005 / aaa.intValue(), 2);
/* 327 */     dto.setAic165(Double.valueOf(eic005));
/* 328 */     dto.setEic006(Double.valueOf(Arith.round(eic006, 2)));
/* 329 */     dto.setAic167(Double.valueOf(Arith.round(eic006 / eic005, 2)));
/*     */     
/* 331 */     List<OnceBenefitItemDTO> list_pay = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 333 */     List<OnceBenefitItemDTO> list1_pay = new ArrayList<OnceBenefitItemDTO>();
/* 334 */     List<OnceBenefitItemDTO> list2_pay = new ArrayList<OnceBenefitItemDTO>();
/*     */ 
/*     */     
/* 337 */     Double jcylj = Double.valueOf(0.0D);
/*     */     
/* 339 */     Double gdxylj = Double.valueOf(0.0D);
/*     */     
/* 341 */     Double gdxtjj = Double.valueOf(0.0D);
/*     */     
/* 343 */     Double tzje = Double.valueOf(0.0D);
/*     */     
/* 345 */     long aic001 = dto.getAae200().longValue() + dto.getEac304().longValue();
/*     */     
/* 347 */     List<CalcResultItemsDTO> list3 = new ArrayList<CalcResultItemsDTO>();
/*     */     
/* 349 */     if (aic001 > 0L) {
/*     */       
/* 351 */       Double localavg = Double.valueOf(Arith.div((new YearPolicyParaBS()).getYearPolicyPara("02", dto.getAic162t()), 12.0D, 2));
/*     */       
/* 353 */       Double grzshgz = Double.valueOf(Arith.round(Arith.mul(localavg.doubleValue(), 1.1D), 2));
/*     */       
/* 355 */       Double jfbl = Double.valueOf(Arith.mul(Arith.div(aic001, 12.0D, 2), 0.01D));
/*     */       
/* 357 */       jcylj = Double.valueOf(Arith.round(Arith.mul(Arith.div(Arith.add(localavg.doubleValue(), grzshgz.doubleValue()), 2.0D), jfbl.doubleValue()), 2));
/*     */       
/* 359 */       Double jfnx = Double.valueOf(Arith.div(aic001, 12.0D, 2));
/*     */       
/* 361 */       gdxylj = Double.valueOf(Arith.round(Arith.mul(Arith.mul(grzshgz.doubleValue(), Arith.div(aic001, 12.0D, 2)), 0.014D), 2));
/*     */       
/* 363 */       gdxtjj = Double.valueOf(Arith.round(Arith.mul(Arith.mul(1.1D, Arith.div(aic001, 12.0D, 2)), (new YearPolicyParaBS()).getYearPolicyPara("82", dto.getAic162t())), 2));
/*     */       
/* 365 */       Double jbylj = Double.valueOf(Arith.add(jcylj.doubleValue(), gdxylj.doubleValue()));
/*     */       
/* 367 */       Double total = Double.valueOf(Arith.add(Arith.add(jcylj.doubleValue(), gdxylj.doubleValue()), gdxtjj.doubleValue()));
/*     */       
/* 369 */       Double totals = Double.valueOf(Arith.div(Math.ceil(Arith.mul(Arith.add(Arith.add(jcylj.doubleValue(), gdxylj.doubleValue()), gdxtjj.doubleValue()), 10.0D)), 10.0D));
/*     */       
/* 371 */       tzje = Double.valueOf(Arith.sub(totals.doubleValue(), total.doubleValue()));
/*     */ 
/*     */       
/* 374 */       OnceBenefitItemDTO OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 375 */       OnceBenefitItemDTO.setAaa036("101010");
/* 376 */       OnceBenefitItemDTO.setAaa037("鍩虹鍏昏€侀噾");
/* 377 */       OnceBenefitItemDTO.setAae019(jcylj);
/* 378 */       list2_pay.add(OnceBenefitItemDTO);
/*     */       
/* 380 */       if (gdxylj.doubleValue() > 0.0D) {
/* 381 */         OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 382 */         OnceBenefitItemDTO.setAaa036("101030");
/* 383 */         OnceBenefitItemDTO.setAaa037("杩囨浮鎬у吇鑰侀噾");
/* 384 */         OnceBenefitItemDTO.setAae019(gdxylj);
/* 385 */         list2_pay.add(OnceBenefitItemDTO);
/*     */       } 
/*     */       
/* 388 */       if (gdxtjj.doubleValue() > 0.0D) {
/* 389 */         OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 390 */         OnceBenefitItemDTO.setAaa036("101040");
/* 391 */         OnceBenefitItemDTO.setAaa037("杩囨浮鎬ц皟鑺傞噾");
/* 392 */         OnceBenefitItemDTO.setAae019(gdxtjj);
/* 393 */         list2_pay.add(OnceBenefitItemDTO);
/*     */       } 
/*     */       
/* 396 */       if (tzje.doubleValue() > 0.0D) {
/* 397 */         OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 398 */         OnceBenefitItemDTO.setAaa036("101050");
/* 399 */         OnceBenefitItemDTO.setAaa037("璋冩暣閲戦");
/* 400 */         OnceBenefitItemDTO.setAae019(tzje);
/* 401 */         list2_pay.add(OnceBenefitItemDTO);
/*     */       } 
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
/* 415 */       CalcResultItemsDTO dto1 = new CalcResultItemsDTO("鍩虹鍏昏€侀噾", "涓婁竴骞村叏鐪佸湪宀楄亴宸ユ湀骞冲潎宸ヨ祫");
/* 416 */       CalcResultItemsDTO dto2 = new CalcResultItemsDTO("鍩虹鍏昏€侀噾", "骞冲潎缂磋垂宸ヨ祫鎸囨暟");
/* 417 */       CalcResultItemsDTO dto3 = new CalcResultItemsDTO("鍩虹鍏昏€侀噾", "涓汉鎸囨暟鍖栨湀骞冲潎缂磋垂宸ヨ祫");
/* 418 */       CalcResultItemsDTO dto4 = new CalcResultItemsDTO("鍩虹鍏昏€侀噾", "璁″彂姣斾緥%");
/* 419 */       CalcResultItemsDTO dto5 = new CalcResultItemsDTO("鍩虹鍏昏€侀噾", "閲戦");
/* 420 */       CalcResultItemsDTO dto9 = new CalcResultItemsDTO("杩囨浮鎬у吇鑰侀噾", "1997骞村簳鍓嶅钩鍧囨寚鏁?);
/* 421 */       CalcResultItemsDTO dto10 = new CalcResultItemsDTO("杩囨浮鎬у吇鑰侀噾", "涓汉鎸囨暟鍖栨湀骞冲潎缂磋垂宸ヨ祫");
/* 422 */       CalcResultItemsDTO dto11 = new CalcResultItemsDTO("杩囨浮鎬у吇鑰侀噾", "1997骞村簳绱Н缂磋垂骞撮檺");
/* 423 */       CalcResultItemsDTO dto12 = new CalcResultItemsDTO("杩囨浮鎬у吇鑰侀噾", "姣斾緥%");
/* 424 */       CalcResultItemsDTO dto13 = new CalcResultItemsDTO("杩囨浮鎬у吇鑰侀噾", "閲戦");
/* 425 */       CalcResultItemsDTO dto14 = new CalcResultItemsDTO("", "鍩烘湰鍏昏€侀噾鍚堣");
/* 426 */       CalcResultItemsDTO dto20 = new CalcResultItemsDTO("", "鏈€浣庝繚闅滅嚎");
/* 427 */       CalcResultItemsDTO dto16 = new CalcResultItemsDTO();
/* 428 */       CalcResultItemsDTO dto17 = new CalcResultItemsDTO();
/* 429 */       CalcResultItemsDTO dto18 = new CalcResultItemsDTO("", "鏍稿畾鍏昏€侀噾");
/*     */       
/* 431 */       dto1.setXbfjf(localavg.toString());
/* 432 */       dto2.setXbfjf("1.1");
/* 433 */       dto3.setXbfjf(grzshgz.toString());
/* 434 */       dto4.setXbfjf(jfbl.toString());
/* 435 */       dto5.setXbfjf(jcylj.toString());
/* 436 */       dto9.setXbfjf("1.1");
/* 437 */       dto10.setXbfjf(grzshgz.toString());
/* 438 */       dto11.setXbfjf(jfnx.toString());
/* 439 */       dto12.setXbfjf("0.014");
/* 440 */       dto13.setXbfjf(gdxylj.toString());
/* 441 */       dto14.setXbfjf(jbylj.toString());
/* 442 */       dto20.setXbfjf("涓嶄韩鍙?);
/*     */       
/* 444 */       dto17.setXmzc("杩囨浮鎬ц皟鑺傞噾");
/* 445 */       dto17.setXmmc("璋冩暣閲戦");
/* 446 */       dto17.setXbfjf("鏍稿畾鍏昏€侀噾");
/* 447 */       dto18.setXmzc(gdxtjj.toString());
/* 448 */       dto18.setXmmc(tzje.toString());
/* 449 */       dto18.setXbfjf(totals.toString());
/*     */ 
/*     */       
/* 452 */       list3.add(dto1);
/* 453 */       list3.add(dto2);
/* 454 */       list3.add(dto3);
/* 455 */       list3.add(dto4);
/* 456 */       list3.add(dto5);
/* 457 */       list3.add(dto9);
/* 458 */       list3.add(dto10);
/* 459 */       list3.add(dto11);
/* 460 */       list3.add(dto12);
/* 461 */       list3.add(dto13);
/* 462 */       list3.add(dto14);
/* 463 */       list3.add(dto20);
/* 464 */       list3.add(dto16);
/* 465 */       list3.add(dto17);
/* 466 */       list3.add(dto18);
/*     */       
/* 468 */       dto.setList3(list3);
/*     */     } 
/*     */ 
/*     */     
/* 472 */     OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 473 */     onceBenefitItemDTO.setAaa036("101010");
/* 474 */     onceBenefitItemDTO.setAaa037("鍩虹鍏昏€侀噾");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 483 */     onceBenefitItemDTO.setAae019(Double.valueOf(Arith.round(Arith.sub((new YearPolicyParaBS()).getYearPolicyPara("731", dto.getAic162t()), aae119), 2)));
/*     */     
/* 485 */     list1_pay.add(onceBenefitItemDTO);
/*     */     
/* 487 */     onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 488 */     onceBenefitItemDTO.setAaa036("101020");
/* 489 */     onceBenefitItemDTO.setAaa037("涓汉璐︽埛鍏昏€侀噾");
/* 490 */     onceBenefitItemDTO.setAae019(Double.valueOf(aae119));
/* 491 */     list1_pay.add(onceBenefitItemDTO);
/*     */ 
/*     */     
/* 494 */     onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 495 */     onceBenefitItemDTO.setAaa036("105041");
/* 496 */     onceBenefitItemDTO.setAaa037("鍏昏€侀噾琛ヨ创");
/* 497 */     onceBenefitItemDTO.setAae019(Double.valueOf(150.0D));
/* 498 */     list1_pay.add(onceBenefitItemDTO);
/*     */     
/* 500 */     onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 501 */     onceBenefitItemDTO.setAaa036("105042");
/* 502 */     onceBenefitItemDTO.setAaa037("绀惧尯缁煎悎琛ヨ创");
/* 503 */     onceBenefitItemDTO.setAae019(Double.valueOf(150.0D));
/* 504 */     list1_pay.add(onceBenefitItemDTO);
/*     */     
/* 506 */     if (dto.getAic162t().longValue() < 201201L) {
/* 507 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 508 */       onceBenefitItemDTO.setAaa036("103075");
/* 509 */       onceBenefitItemDTO.setAaa037("娴欑ぞ(2012)64鍙峰璧?);
/* 510 */       onceBenefitItemDTO.setAae019(Double.valueOf(85.0D));
/* 511 */       list1_pay.add(onceBenefitItemDTO);
/*     */       
/* 513 */       String s = HBUtil.getValueFromTab("ceil(" + dto.getEic022() + "/12)", "dual", "");
/* 514 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 515 */       onceBenefitItemDTO.setAaa036("103067");
/* 516 */       onceBenefitItemDTO.setAaa037("(2012)64鍙峰伐榫勫璧?);
/* 517 */       onceBenefitItemDTO.setAae019(Double.valueOf(Arith.mul(Integer.valueOf(s).intValue(), 5.0D)));
/* 518 */       list1_pay.add(onceBenefitItemDTO);
/*     */       
/* 520 */       if ((ac01.getAac004().equals("1") && ac01.getAac006().longValue() <= 19411231L) || (ac01.getAac004().equals("2") && ac01.getAac006().longValue() <= 19461231L)) {
/* 521 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 522 */         onceBenefitItemDTO.setAaa036("103068");
/* 523 */         onceBenefitItemDTO.setAaa037("(2012)64鍙峰勾榫勫璧?);
/* 524 */         onceBenefitItemDTO.setAae019(Double.valueOf(30.0D));
/* 525 */         list1_pay.add(onceBenefitItemDTO);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 530 */     OnceBenefitItemDTO OnceBenefitItemDTO4 = new OnceBenefitItemDTO();
/* 531 */     OnceBenefitItemDTO4.setAaa036("101010");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 538 */     OnceBenefitItemDTO4.setAae019(Double.valueOf(Arith.round(Arith.add(Arith.sub((new YearPolicyParaBS()).getYearPolicyPara("731", dto.getAic162t()), aae119), jcylj.doubleValue()), 2)));
/* 539 */     list_pay.add(OnceBenefitItemDTO4);
/* 540 */     OnceBenefitItemDTO OnceBenefitItemDTO3 = new OnceBenefitItemDTO();
/* 541 */     OnceBenefitItemDTO3.setAaa036("101020");
/* 542 */     OnceBenefitItemDTO3.setAae019(Double.valueOf(aae119));
/* 543 */     list_pay.add(OnceBenefitItemDTO3);
/*     */     
/* 545 */     if (gdxylj.doubleValue() > 0.0D) {
/* 546 */       OnceBenefitItemDTO OnceBenefitItemDTO5 = new OnceBenefitItemDTO();
/* 547 */       OnceBenefitItemDTO5.setAaa036("101030");
/* 548 */       OnceBenefitItemDTO5.setAae019(gdxylj);
/* 549 */       list_pay.add(OnceBenefitItemDTO5);
/*     */     } 
/*     */     
/* 552 */     if (gdxtjj.doubleValue() > 0.0D) {
/* 553 */       OnceBenefitItemDTO OnceBenefitItemDTO6 = new OnceBenefitItemDTO();
/* 554 */       OnceBenefitItemDTO6.setAaa036("101040");
/* 555 */       OnceBenefitItemDTO6.setAae019(gdxtjj);
/* 556 */       list_pay.add(OnceBenefitItemDTO6);
/*     */     } 
/*     */     
/* 559 */     if (tzje.doubleValue() > 0.0D) {
/* 560 */       OnceBenefitItemDTO OnceBenefitItemDTO7 = new OnceBenefitItemDTO();
/* 561 */       OnceBenefitItemDTO7.setAaa036("101050");
/* 562 */       OnceBenefitItemDTO7.setAae019(tzje);
/* 563 */       list_pay.add(OnceBenefitItemDTO7);
/*     */     } 
/*     */     
/* 566 */     OnceBenefitItemDTO OnceBenefitItemDTO1 = new OnceBenefitItemDTO();
/* 567 */     OnceBenefitItemDTO1.setAaa036("105041");
/* 568 */     OnceBenefitItemDTO1.setAae019(Double.valueOf(150.0D));
/* 569 */     list_pay.add(OnceBenefitItemDTO1);
/*     */     
/* 571 */     OnceBenefitItemDTO OnceBenefitItemDTO2 = new OnceBenefitItemDTO();
/* 572 */     OnceBenefitItemDTO2.setAaa036("105042");
/* 573 */     OnceBenefitItemDTO2.setAae019(Double.valueOf(150.0D));
/* 574 */     list_pay.add(OnceBenefitItemDTO2);
/*     */     
/* 576 */     if (dto.getAic162t().longValue() < 201201L) {
/* 577 */       OnceBenefitItemDTO OnceBenefitItemDTO8 = new OnceBenefitItemDTO();
/* 578 */       OnceBenefitItemDTO8.setAaa036("103075");
/* 579 */       OnceBenefitItemDTO8.setAae019(Double.valueOf(85.0D));
/* 580 */       list_pay.add(OnceBenefitItemDTO8);
/*     */       
/* 582 */       String s = HBUtil.getValueFromTab("ceil(" + dto.getEic022() + "/12)", "dual", "");
/* 583 */       OnceBenefitItemDTO OnceBenefitItemDTO9 = new OnceBenefitItemDTO();
/* 584 */       OnceBenefitItemDTO9.setAaa036("103067");
/* 585 */       OnceBenefitItemDTO9.setAae019(Double.valueOf(Arith.mul(Integer.valueOf(s).intValue(), 5.0D)));
/* 586 */       list_pay.add(OnceBenefitItemDTO9);
/*     */       
/* 588 */       if ((ac01.getAac004().equals("1") && ac01.getAac006().longValue() <= 19411231L) || (ac01.getAac004().equals("2") && ac01.getAac006().longValue() <= 19461231L)) {
/* 589 */         OnceBenefitItemDTO OnceBenefitItemDTO10 = new OnceBenefitItemDTO();
/* 590 */         OnceBenefitItemDTO10.setAaa036("103068");
/* 591 */         OnceBenefitItemDTO10.setAae019(Double.valueOf(30.0D));
/* 592 */         list_pay.add(OnceBenefitItemDTO10);
/*     */       } 
/*     */     } 
/*     */     
/* 596 */     double eic009 = 0.0D;
/* 597 */     double eic112 = 0.0D;
/* 598 */     for (int i = 0; i < list_pay.size(); i++) {
/* 599 */       Query aa17Query = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where aae140='10' and aaa036=:aaa036");
/* 600 */       aa17Query.setString("aaa036", ((OnceBenefitItemDTO)list_pay.get(i)).getAaa036());
/* 601 */       String aaa037 = (String)aa17Query.uniqueResult();
/* 602 */       ((OnceBenefitItemDTO)list_pay.get(i)).setAaa037(aaa037);
/* 603 */       eic009 = Arith.add(eic009, ((OnceBenefitItemDTO)list_pay.get(i)).getAae019().doubleValue());
/*     */       
/* 605 */       if (!((OnceBenefitItemDTO)list_pay.get(i)).getAaa036().equals("103075") && !((OnceBenefitItemDTO)list_pay.get(i)).getAaa036().equals("103067") && 
/* 606 */         !((OnceBenefitItemDTO)list_pay.get(i)).getAaa036().equals("103068")) {
/* 607 */         eic112 = Arith.add(eic112, ((OnceBenefitItemDTO)list_pay.get(i)).getAae019().doubleValue());
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 616 */     if (eac310.equals("0")) {
/* 617 */       double ycxbt = 0.0D;
/* 618 */       if (eic112 - 150.0D <= 1200.0D) {
/* 619 */         ycxbt = 800.0D;
/* 620 */       } else if (eic112 - 150.0D > 1200.0D && eic112 - 150.0D <= 2500.0D) {
/* 621 */         ycxbt = 700.0D;
/*     */       } else {
/* 623 */         ycxbt = 600.0D;
/*     */       } 
/* 625 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 626 */       onceBenefitItemDTO.setAaa036("101962");
/* 627 */       onceBenefitItemDTO.setAaa037("2011鍙戞斁涓€娆℃€х敓娲昏ˉ璐?);
/* 628 */       onceBenefitItemDTO.setAae019(Double.valueOf(ycxbt));
/* 629 */       list1_pay.add(onceBenefitItemDTO);
/*     */       
/* 631 */       OnceBenefitItemDTO OnceBenefitItemDTO8 = new OnceBenefitItemDTO();
/* 632 */       OnceBenefitItemDTO8.setAaa036("101962");
/* 633 */       OnceBenefitItemDTO8.setAaa037("2011鍙戞斁涓€娆℃€х敓娲昏ˉ璐?);
/* 634 */       OnceBenefitItemDTO8.setAae019(Double.valueOf(ycxbt));
/* 635 */       list_pay.add(OnceBenefitItemDTO8);
/*     */     } 
/*     */ 
/*     */     
/* 639 */     dto.setList(list_pay);
/* 640 */     dto.setList1(list1_pay);
/* 641 */     dto.setList2(list2_pay);
/*     */     
/* 643 */     dto.setEic009(Double.valueOf(eic009));
/* 644 */     dto.setEic112(Double.valueOf(eic112));
/*     */     
/* 646 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTueiXTime(Long aac001, String aac155) throws AppException {
/* 653 */     HBSession sess = HBUtil.getHBSession();
/* 654 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155=:aac155");
/* 655 */     query_ac10.setLong("aac001", aac001.longValue());
/* 656 */     query_ac10.setString("aac155", aac155);
/* 657 */     List<Ac10> list = query_ac10.list();
/* 658 */     if (list != null && !list.isEmpty()) {
/* 659 */       return ((Ac10)list.get(0)).getAac156();
/*     */     }
/* 661 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 667 */     HBSession sess = HBUtil.getHBSession();
/* 668 */     Query ab03Query = sess.createQuery("from Ab03 t where t.aaz001=:aaz001 and t.aaz312='AAA111'");
/* 669 */     ab03Query.setLong("aaz001", this.ic09DTO.getAaz101().longValue());
/* 670 */     List<Ab03> ab03Lst = ab03Query.list();
/* 671 */     String aaa111 = ((Ab03)ab03Lst.get(0)).getAaz313();
/*     */     
/* 673 */     Aa50 aa50tmp = (Aa50)sess.load(Aa50.class, this.ic09DTO.getAaz308());
/* 674 */     Query aa50Query = sess.createQuery("from Aa50 t where t.aaz002=:aaz002 and t.aaz309='ACD7'");
/* 675 */     aa50Query.setLong("aaz002", aa50tmp.getAaz002().longValue());
/* 676 */     Aa50 aa50 = (Aa50)aa50Query.uniqueResult();
/* 677 */     if (aaa111.equals("0")) {
/* 678 */       aa50.setAae011("13800079");
/* 679 */     } else if (aaa111.equals("1")) {
/* 680 */       aa50.setAae011("13800080");
/*     */     } else {
/* 682 */       aa50.setAae011("13800083");
/*     */     } 
/*     */     
/* 685 */     sess.update(aa50);
/* 686 */     sess.flush();
/*     */ 
/*     */     
/* 689 */     SysCal syscal = new SysCal();
/* 690 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, this.ic09DTO.getAaz308());
/* 691 */     if (ic09.getAae002() != syscal.getPyym()) {
/* 692 */       ic09.setAae002(syscal.getPyym());
/* 693 */       sess.update(ic09);
/*     */     } 
/* 695 */     sess.flush();
/*     */     
/* 697 */     Long aac001 = this.ic09DTO.getAac001();
/*     */ 
/*     */     
/* 700 */     Query ic10Query = sess.createQuery("from Ic10 t where t.id.aac001=:aac001 and t.id.aae140 in ('10','11')");
/* 701 */     ic10Query.setLong("aac001", aac001.longValue());
/*     */     
/* 703 */     List<Ic10> ic10Lst = ic10Query.list();
/* 704 */     if (ic10Lst.isEmpty()) {
/* 705 */       Ic10 ic10 = new Ic10();
/* 706 */       Ic10Id ic10Id = new Ic10Id();
/* 707 */       BeanUtil.propertyCopy(this.ic09DTO, ic10);
/* 708 */       ic10Id.setAac001(this.ic09DTO.getAac001());
/* 709 */       ic10Id.setAae140(this.ic09DTO.getAae140());
/* 710 */       ic10.setId(ic10Id);
/* 711 */       ic10.setEkc008(Double.valueOf(0.0D));
/* 712 */       sess.save(ic10);
/*     */     } else {
/* 714 */       Ic10 ic10 = ic10Lst.get(0);
/* 715 */       Long ekc002 = ic10.getEkc002();
/* 716 */       BeanUtil.propertyCopy(this.ic09DTO, ic10);
/* 717 */       ic10.setEkc002(ekc002);
/* 718 */       sess.update(ic10);
/*     */     } 
/*     */ 
/*     */     
/* 722 */     Query ac60Query = sess.createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('10','11')");
/* 723 */     ac60Query.setLong("aac001", aac001.longValue());
/*     */     
/* 725 */     List<Ac60> ac60Lst = ac60Query.list();
/* 726 */     if (ac60Lst.isEmpty()) {
/* 727 */       Ac60 ac60 = new Ac60();
/* 728 */       Ac60Id ac60Id = new Ac60Id();
/* 729 */       BeanUtil.propertyCopy(this.ic09DTO, ac60);
/* 730 */       ac60Id.setAac001(this.ic09DTO.getAac001());
/* 731 */       ac60Id.setEae003(this.ic09DTO.getAae140());
/* 732 */       ac60.setId(ac60Id);
/* 733 */       ac60.setAaz001(this.ic09DTO.getAae199());
/*     */       
/* 735 */       ac60.setAae116("0");
/* 736 */       sess.save(ac60);
/*     */     } else {
/* 738 */       Ac60 ac60 = ac60Lst.get(0);
/* 739 */       Ac60Id ac60Id = new Ac60Id();
/* 740 */       BeanUtil.propertyCopy(this.ic09DTO, ac60);
/* 741 */       ac60Id.setAac001(this.ic09DTO.getAac001());
/* 742 */       ac60Id.setEae003(this.ic09DTO.getAae140());
/* 743 */       ac60.setId(ac60Id);
/* 744 */       ac60.setAaz001(this.ic09DTO.getAae199());
/*     */       
/* 746 */       ac60.setAae116("0");
/* 747 */       sess.update(ac60);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 752 */     List<Ac61> ac61List = sess.createQuery("from Ac61 a where a.aac001=:aac001 and a.aaa036 in (select b.aaa036 from Aa17 b where b.eae003 in ('10','11'))")
/* 753 */       .setLong("aac001", aac001.longValue()).list(); int i;
/* 754 */     for (i = 0; i < ac61List.size(); i++) {
/* 755 */       sess.delete(ac61List.get(i));
/*     */     }
/* 757 */     sess.flush();
/* 758 */     for (i = 0; i < this.items.size(); i++) {
/* 759 */       ListDTO benefitConfirmItemDTO = this.items.get(i);
/* 760 */       Ac61 ac61 = new Ac61();
/* 761 */       Long aaz179 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179")));
/* 762 */       ac61.setAaz179(aaz179);
/* 763 */       ac61.setAac001(this.ic09DTO.getAac001());
/* 764 */       ac61.setAaa036(benefitConfirmItemDTO.getAaa036());
/* 765 */       ac61.setAae019(benefitConfirmItemDTO.getAae019());
/* 766 */       if (benefitConfirmItemDTO.getAaa036().equals("103075") || benefitConfirmItemDTO.getAaa036().equals("103067") || 
/* 767 */         benefitConfirmItemDTO.getAaa036().equals("103068")) {
/* 768 */         ac61.setAae041(Long.valueOf(201201L));
/*     */       } else {
/* 770 */         ac61.setAae041(this.ic09DTO.getEae007());
/*     */       } 
/* 772 */       sess.save(ac61);
/*     */     } 
/*     */     
/* 775 */     BankAccountInfoBS.setTreatmentIsRetire(this.ic09DTO.getAaz159(), this.ic09DTO.getAaz308());
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 780 */     HBSession sess = HBUtil.getHBSession();
/* 781 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, aaz308);
/* 782 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 783 */     this.ic09DTO = new AcceptConfirmDTO();
/* 784 */     BeanUtil.propertyCopy(ic09, this.ic09DTO);
/* 785 */     BeanUtil.propertyCopy(ac72, this.ic09DTO);
/* 786 */     Query query = sess.createQuery("from Ac73 where aaz308=:aaz308");
/* 787 */     query.setLong("aaz308", aaz308.longValue());
/* 788 */     Iterator<Ac73> ac73Lst = query.list().iterator();
/* 789 */     this.items = new ArrayList<ListDTO>();
/* 790 */     while (ac73Lst.hasNext()) {
/* 791 */       ListDTO dto1 = new ListDTO();
/* 792 */       Ac73 ac73 = ac73Lst.next();
/* 793 */       dto1.setAaz308(aaz308);
/* 794 */       dto1.setAae019(ac73.getAae019());
/* 795 */       dto1.setAaa036(ac73.getId().getAaa036());
/* 796 */       Aa17 aa17 = (Aa17)sess.load(Aa17.class, dto1.getAaa036());
/* 797 */       if (aa17.getEae004().equals("0")) {
/* 798 */         this.items.add(dto1);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 806 */     HBSession sess = HBUtil.getHBSession();
/* 807 */     Ic09 ic09 = new Ic09();
/* 808 */     BeanUtil.propertyCopy(this.dto, ic09);
/* 809 */     ic09.setEic081("06");
/* 810 */     sess.save(ic09);
/*     */     
/* 812 */     Ac72 ac72 = new Ac72();
/* 813 */     BeanUtil.propertyCopy(this.dto, ac72);
/* 814 */     ac72.setAae145("11");
/* 815 */     sess.save(ac72);
/*     */     
/* 817 */     for (int i = 0; i < this.items.size(); i++) {
/* 818 */       ListDTO dto = this.items.get(i);
/* 819 */       Ac73Id id = new Ac73Id();
/* 820 */       id.setAaz308(dto.getAaz308());
/* 821 */       id.setAaa036(dto.getAaa036());
/* 822 */       Ac73 ac73 = new Ac73();
/* 823 */       ac73.setId(id);
/* 824 */       if (dto.getAae019().doubleValue() != 0.0D) {
/* 825 */         ac73.setAae019(dto.getAae019());
/* 826 */         sess.save(ac73);
/*     */       } 
/*     */     } 
/*     */     
/* 830 */     sess.flush();
/* 831 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public RetireAdminAuditDTO calcBenefit(Long aac001, Long eae007, Double eic009, String eie001, Long eic022) throws AppException {
/* 837 */     RetireAdminAuditDTO dto = new RetireAdminAuditDTO();
/* 838 */     Long now_time = (new SysCal()).getPyym();
/* 839 */     HBSession sess = HBUtil.getHBSession();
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
/* 855 */     List<OnceBenefitItemDTO> list_pay = new ArrayList<OnceBenefitItemDTO>();
/* 856 */     List<OnceBenefitItemDTO> list1_pay = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 858 */     if (eie001.equals("1")) {
/* 859 */       SysCal syscal = new SysCal();
/* 860 */       if (eic022.longValue() < 204L) {
/* 861 */         eic009 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("141", syscal.getPyym()));
/* 862 */       } else if (eic022.longValue() < 252L) {
/* 863 */         eic009 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("142", syscal.getPyym()));
/* 864 */       } else if (eic022.longValue() < 300L) {
/* 865 */         eic009 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("143", syscal.getPyym()));
/* 866 */       } else if (eic022.longValue() < 336L) {
/* 867 */         eic009 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("144", syscal.getPyym()));
/* 868 */       } else if (eic022.longValue() < 360L) {
/* 869 */         eic009 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("145", syscal.getPyym()));
/* 870 */       } else if (eic022.longValue() < 396L) {
/* 871 */         eic009 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("146", syscal.getPyym()));
/*     */       } else {
/* 873 */         eic009 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("147", syscal.getPyym()));
/*     */       } 
/*     */       
/* 876 */       OnceBenefitItemDTO OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 877 */       OnceBenefitItemDTO.setAaa036("101060");
/* 878 */       OnceBenefitItemDTO.setAaa037("棰勫彂鍏昏€侀噾");
/* 879 */       OnceBenefitItemDTO.setAae019(eic009);
/* 880 */       list1_pay.add(OnceBenefitItemDTO);
/* 881 */       list_pay.add(OnceBenefitItemDTO);
/*     */       
/* 883 */       dto.setList(list_pay);
/* 884 */       dto.setList1(list1_pay);
/* 885 */       dto.setEic009(eic009);
/* 886 */       dto.setEic112(eic009);
/*     */     } 
/*     */     
/* 889 */     String hql = "select nvl(sum(b.aae019),0) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>=:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.eae003='13')";
/*     */ 
/*     */     
/* 892 */     Query query = sess.createQuery(hql);
/* 893 */     query.setLong("aac001", aac001.longValue());
/* 894 */     query.setLong("eac064", eae007.longValue());
/*     */     
/* 896 */     Iterator<?> iterator = query.iterate();
/* 897 */     Double eic015 = Double.valueOf(0.0D);
/* 898 */     while (iterator.hasNext()) {
/* 899 */       eic015 = (Double)iterator.next();
/*     */     }
/*     */     
/* 902 */     double aa103075 = 0.0D;
/* 903 */     double aa103067 = 0.0D;
/* 904 */     double aa103068 = 0.0D;
/*     */     
/* 906 */     if (eae007.longValue() <= 201201L) {
/* 907 */       aa103075 = 85.0D;
/*     */       
/* 909 */       String s = HBUtil.getValueFromTab("ceil(" + eic022 + "/12)", "dual", "");
/* 910 */       aa103067 = Arith.mul(Integer.valueOf(s).intValue(), 5.0D);
/*     */       
/* 912 */       Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 a where a.aac001=:aac001").setLong("aac001", aac001.longValue()).uniqueResult();
/* 913 */       if ((ac01.getAac004().equals("1") && ac01.getAac006().longValue() <= 19411231L) || (ac01.getAac004().equals("2") && ac01.getAac006().longValue() <= 19461231L)) {
/* 914 */         aa103068 = 30.0D;
/*     */       }
/*     */     } 
/*     */     
/* 918 */     dto.setEac062(new Long(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*     */     
/* 920 */     double eac063_old = Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 
/* 921 */         Arith.sub(Arith.sub(Arith.sub(eic009.doubleValue(), aa103075), aa103067), aa103068));
/*     */     
/* 923 */     double eac063_new = Arith.mul(DateUtil.monthsBetween(201201, now_time.intValue()), 
/* 924 */         Arith.add(Arith.add(aa103075, aa103067), aa103068));
/*     */     
/* 926 */     dto.setEac063(Double.valueOf(Arith.round(Arith.sub(Arith.add(eac063_old, eac063_new), eic015.doubleValue()), 2)));
/*     */     
/* 928 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\LandbenefitBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
