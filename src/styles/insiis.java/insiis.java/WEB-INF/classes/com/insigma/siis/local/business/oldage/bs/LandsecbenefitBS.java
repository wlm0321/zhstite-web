/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.StatAccountMaintainDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab03;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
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
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitConfirmSaveDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcResultItemsDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RetireAdminAuditDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Iaa2;
/*     */ import com.insigma.siis.local.business.oldage.entity.Iaa2Id;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic09;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10Id;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.ListDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmBS;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class LandsecbenefitBS
/*     */ {
/*     */   private List<ListDTO> items;
/*     */   
/*     */   public AcceptConfirmDTO getIc09DTO() {
/*  54 */     return this.ic09DTO;
/*     */   }
/*     */   private BenefitConfirmSaveDTO dto; private AcceptConfirmDTO ic09DTO;
/*     */   public void setIc09DTO(AcceptConfirmDTO ic09DTO) {
/*  58 */     this.ic09DTO = ic09DTO;
/*     */   }
/*     */   
/*     */   public List<ListDTO> getItems() {
/*  62 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<ListDTO> items) {
/*  66 */     this.items = items;
/*     */   }
/*     */ 
/*     */   
/*     */   public BenefitConfirmSaveDTO getDto() {
/*  71 */     return this.dto;
/*     */   }
/*     */   
/*     */   public void setDto(BenefitConfirmSaveDTO dto) {
/*  75 */     this.dto = dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public RetireAdminAuditDTO canEnjoyFixBenefit(Long aac001) throws AppException {
/*  80 */     RetireAdminAuditDTO dto = new RetireAdminAuditDTO();
/*  81 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  83 */     Ac01 ac01 = (Ac01)session.createQuery("from Ac01 a where a.aac001=:aac001").setLong("aac001", aac001.longValue()).uniqueResult();
/*     */     
/*  85 */     String hql = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003='10' and a.aae116='0'";
/*  86 */     Query query = session.createQuery(hql);
/*  87 */     query.setLong("aac001", aac001.longValue());
/*  88 */     List<Ac60> list = query.list();
/*  89 */     if (list.isEmpty()) {
/*  90 */       throw new AppException("璇ヤ汉鍛樹笉浜彈鍏昏€佸緟閬囷紒");
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  95 */     List<Ac60> ac60_jb = session.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('12') and a.aae116<>'2'").setLong("aac001", aac001.longValue()).list();
/*  96 */     if (ac60_jb.size() > 0) {
/*  97 */       throw new AppException("璇ヤ汉鍛樿繕鍦ㄤ韩鍙楀煄涔″眳姘戝吇鑰佸緟閬囷紝璇峰厛缁堟鍏跺緟閬囷紒");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 103 */     BeanUtil.propertyCopy(list.get(0), dto);
/* 104 */     dto.setEae007o(((Ac60)list.get(0)).getEae007());
/*     */     
/* 106 */     Ab01 ab01 = (Ab01)session.load(Ab01.class, ((Ac60)list.get(0)).getAaz001());
/* 107 */     dto.setAab001o(ab01.getAab001());
/*     */     
/* 109 */     Ae10 ae10 = (Ae10)session.load(Ae10.class, ((Ac60)list.get(0)).getAaz001());
/* 110 */     dto.setAab004o(ae10.getAab004());
/*     */ 
/*     */     
/* 113 */     List<Ic10> ic10List = session.createQuery("from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='10' and a.eic081='06'").setLong("aac001", aac001.longValue()).list();
/* 114 */     if (ic10List.isEmpty()) {
/* 115 */       throw new AppException("璇ヤ汉鍛樹笉鏄寰佸湴鎶樼畻浜哄憳锛?);
/*     */     }
/* 117 */     BeanUtil.propertyCopy(ic10List.get(0), dto);
/* 118 */     dto.setAic162o(new Long(DateUtil.getYM(((Ic10)ic10List.get(0)).getAic162()).intValue()));
/* 119 */     dto.setEac115o(((Ic10)ic10List.get(0)).getEac115());
/*     */     
/* 121 */     dto.setEic022oy(Long.valueOf(((Ic10)ic10List.get(0)).getEic022().longValue() / 12L));
/* 122 */     dto.setEic022om(Long.valueOf(((Ic10)ic10List.get(0)).getEic022().longValue() % 12L));
/*     */     
/* 124 */     Long eae007 = ((Ac60)list.get(0)).getEae007();
/* 125 */     if (eae007.longValue() >= 201109L) {
/* 126 */       dto.setAic162t(new Long(DateUtil.getYM(((Ic10)ic10List.get(0)).getAic162()).intValue()));
/* 127 */       dto.setAic162(((Ic10)ic10List.get(0)).getAic162());
/*     */     } else {
/* 129 */       dto.setAic162t(Long.valueOf(201108L));
/* 130 */       dto.setAic162(DateUtil.parseDate("2011-08-31"));
/* 131 */       eae007 = Long.valueOf(201109L);
/*     */     } 
/*     */     
/* 134 */     PeopleInsuranceDTO personelDto = (new PersonnelCollectBS())
/* 135 */       .getPersonInsureInfoByStatus(aac001, "10");
/*     */     
/* 137 */     if (!personelDto.getEac070().equals("2")) {
/* 138 */       throw new AppException("璇ヤ汉鍛樿繕鏈€€浼戯紒");
/*     */     }
/*     */     
/* 141 */     dto.setAae200(new Long(0L));
/* 142 */     if (personelDto.getAic001() != null && personelDto.getAic001().longValue() > 0L) {
/* 143 */       dto.setAae200(personelDto.getAic001());
/*     */     }
/*     */ 
/*     */     
/* 147 */     String eac304 = getTueiXTime(aac001, "EAC304");
/* 148 */     if (eac304 != null) {
/* 149 */       dto.setEac304(new Long(eac304));
/*     */     } else {
/* 151 */       dto.setEac304(new Long(0L));
/*     */     } 
/*     */     
/* 154 */     dto.setAaz159(personelDto.getAaz159());
/*     */     
/* 156 */     CommonQueryBS query1 = new CommonQueryBS();
/* 157 */     query1.setConnection(session.connection());
/* 158 */     query1.setQuerySQL("select sum(t.eac003) eic022 from AC43 t  where  t.aae140='10'  and t.aae017='0' and t.aac001=" + aac001 + " and t.aaz159=" + dto.getAaz159());
/* 159 */     Vector<?> vector = query1.query();
/* 160 */     Iterator<?> iterator = vector.iterator();
/* 161 */     Long eic022 = Long.valueOf(0L);
/* 162 */     while (iterator.hasNext()) {
/* 163 */       HashMap obj = (HashMap)iterator.next();
/* 164 */       eic022 = Long.valueOf(obj.get("eic022").toString());
/*     */     } 
/* 166 */     if (eic022.longValue() + dto.getAae200().longValue() + dto.getEac304().longValue() < 180L) {
/* 167 */       throw new AppException("璇ヤ汉鍛樼即璐规湀鏁颁笉婊?5骞达紒");
/*     */     }
/* 169 */     if (eic022.longValue() > 180L) {
/* 170 */       throw new AppException("璇ヤ汉鍛樼即璐规湀鏁板凡瓒呰繃15骞翠簡锛?);
/*     */     }
/*     */     
/* 173 */     dto.setAae201(eic022);
/* 174 */     dto.setEic022(Long.valueOf(dto.getAae200().longValue() + dto.getAae201().longValue() + dto.getEac304().longValue()));
/* 175 */     Long aaz001 = null;
/*     */     
/* 177 */     aaz001 = ((Ac60)list.get(0)).getAaz001();
/*     */ 
/*     */     
/* 180 */     String aac022 = getTueiXTime(aac001, "AAC022");
/* 181 */     if (aac022 != null) {
/* 182 */       dto.setAac022(new Long(aac022));
/*     */     } else {
/* 184 */       dto.setAac022(new Long(0L));
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 189 */     String hql2 = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='10')";
/* 190 */     Query query2 = session.createQuery(hql2);
/* 191 */     query2.setLong("aac001", aac001.longValue());
/* 192 */     List<Ac61> list_ac61 = query2.list();
/* 193 */     Double aa = Double.valueOf(0.0D);
/* 194 */     Long now_time = (new SysCal()).getPyym();
/* 195 */     for (Ac61 ac61 : list_ac61) {
/* 196 */       if (ac61.getAae041().longValue() <= now_time.intValue() && ac61.getAae041() != null && (
/* 197 */         ac61.getAae042() == null || ac61.getAae042().longValue() >= now_time.intValue())) {
/* 198 */         aa = Double.valueOf(aa.doubleValue() + ac61.getAae019().doubleValue());
/*     */       }
/*     */     } 
/*     */     
/* 202 */     dto.setEic110(aa);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 208 */     String hql4 = "from Ab03 a where a.aaz001=:aaz001 and  a.aaz312='AAA111'";
/* 209 */     Query query4 = session.createQuery(hql4);
/* 210 */     query4.setLong("aaz001", aaz001.longValue());
/* 211 */     Ab03 ab03 = (Ab03)query4.uniqueResult();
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
/* 222 */     if (ab03.getAaz313().equals("0")) {
/* 223 */       dto.setAaz001(new Long(59762L));
/* 224 */     } else if (ab03.getAaz313().equals("1")) {
/* 225 */       dto.setAaz001(new Long(59761L));
/* 226 */     } else if (ab03.getAaz313().equals("2")) {
/* 227 */       dto.setAaz001(new Long(59763L));
/*     */     } 
/*     */ 
/*     */     
/* 231 */     dto.setAaz001s(aaz001);
/* 232 */     ab01 = (Ab01)session.load(Ab01.class, dto.getAaz001());
/* 233 */     dto.setAab001(ab01.getAab001());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 238 */     OldBenfitconfirmBS bs2 = new OldBenfitconfirmBS();
/* 239 */     Integer aaa = Integer.valueOf(139);
/* 240 */     aaa = bs2.findperson_age(aac001, eae007);
/*     */     
/* 242 */     List<StatAccountMaintainDTO> list_ic02 = PersonnelCollectBS.getIncumbencyPersonnelAccount(personelDto.getAaz159());
/*     */     
/* 244 */     StatAccountMaintainDTO statAccountMaintainDTO = list_ic02.get(0);
/*     */     
/* 246 */     double eic006 = Arith.round(Arith.add(statAccountMaintainDTO.getEac028().doubleValue(), statAccountMaintainDTO.getEac030().doubleValue()), 2);
/*     */ 
/*     */     
/* 249 */     double eic005 = Arith.round(Arith.add(Arith.add(Arith.add(statAccountMaintainDTO.getEac028().doubleValue(), statAccountMaintainDTO.getEac030().doubleValue()), 
/* 250 */             statAccountMaintainDTO.getEac027().doubleValue()), statAccountMaintainDTO.getEac029().doubleValue()), 2);
/*     */     
/* 252 */     double aae119 = Arith.round(eic005 / aaa.intValue(), 2);
/* 253 */     dto.setAic165(Double.valueOf(eic005));
/* 254 */     dto.setEic006(Double.valueOf(Arith.round(eic006, 2)));
/* 255 */     dto.setAic167(Double.valueOf(Arith.round(eic006 / eic005, 2)));
/*     */     
/* 257 */     List<OnceBenefitItemDTO> list_pay = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 259 */     List<OnceBenefitItemDTO> list1_pay = new ArrayList<OnceBenefitItemDTO>();
/* 260 */     List<OnceBenefitItemDTO> list2_pay = new ArrayList<OnceBenefitItemDTO>();
/*     */ 
/*     */     
/* 263 */     Double jcylj = Double.valueOf(0.0D);
/*     */     
/* 265 */     Double gdxylj = Double.valueOf(0.0D);
/*     */     
/* 267 */     Double gdxtjj = Double.valueOf(0.0D);
/*     */     
/* 269 */     Double tzje = Double.valueOf(0.0D);
/*     */     
/* 271 */     long aic001 = dto.getAae200().longValue() + dto.getEac304().longValue();
/*     */     
/* 273 */     List<CalcResultItemsDTO> list3 = new ArrayList<CalcResultItemsDTO>();
/*     */     
/* 275 */     if (aic001 > 0L) {
/*     */       
/* 277 */       Double localavg = Double.valueOf(Arith.div((new YearPolicyParaBS()).getYearPolicyPara("02", dto.getAic162t()), 12.0D, 2));
/*     */       
/* 279 */       Double grzshgz = Double.valueOf(Arith.round(Arith.mul(localavg.doubleValue(), 1.1D), 2));
/*     */       
/* 281 */       Double jfbl = Double.valueOf(Arith.mul(Arith.div(aic001, 12.0D, 2), 0.01D));
/*     */       
/* 283 */       jcylj = Double.valueOf(Arith.round(Arith.mul(Arith.div(Arith.add(localavg.doubleValue(), grzshgz.doubleValue()), 2.0D), jfbl.doubleValue()), 2));
/*     */       
/* 285 */       Double jfnx = Double.valueOf(Arith.div(aic001, 12.0D, 2));
/*     */       
/* 287 */       gdxylj = Double.valueOf(Arith.round(Arith.mul(Arith.mul(grzshgz.doubleValue(), Arith.div(aic001, 12.0D, 2)), 0.014D), 2));
/*     */       
/* 289 */       gdxtjj = Double.valueOf(Arith.round(Arith.mul(Arith.mul(1.1D, Arith.div(aic001, 12.0D, 2)), (new YearPolicyParaBS()).getYearPolicyPara("82", dto.getAic162t())), 2));
/*     */       
/* 291 */       Double jbylj = Double.valueOf(Arith.add(jcylj.doubleValue(), gdxylj.doubleValue()));
/*     */       
/* 293 */       Double total = Double.valueOf(Arith.add(Arith.add(jcylj.doubleValue(), gdxylj.doubleValue()), gdxtjj.doubleValue()));
/*     */       
/* 295 */       Double totals = Double.valueOf(Arith.div(Math.ceil(Arith.mul(Arith.add(Arith.add(jcylj.doubleValue(), gdxylj.doubleValue()), gdxtjj.doubleValue()), 10.0D)), 10.0D));
/*     */       
/* 297 */       tzje = Double.valueOf(Arith.sub(totals.doubleValue(), total.doubleValue()));
/*     */       
/* 299 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 300 */       onceBenefitItemDTO.setAaa036("101010");
/* 301 */       onceBenefitItemDTO.setAaa037("鍩虹鍏昏€侀噾");
/* 302 */       onceBenefitItemDTO.setAae019(jcylj);
/* 303 */       list2_pay.add(onceBenefitItemDTO);
/*     */       
/* 305 */       if (gdxylj.doubleValue() > 0.0D) {
/* 306 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 307 */         onceBenefitItemDTO.setAaa036("101030");
/* 308 */         onceBenefitItemDTO.setAaa037("杩囨浮鎬у吇鑰侀噾");
/* 309 */         onceBenefitItemDTO.setAae019(gdxylj);
/* 310 */         list2_pay.add(onceBenefitItemDTO);
/*     */       } 
/*     */       
/* 313 */       if (gdxtjj.doubleValue() > 0.0D) {
/* 314 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 315 */         onceBenefitItemDTO.setAaa036("101040");
/* 316 */         onceBenefitItemDTO.setAaa037("杩囨浮鎬ц皟鑺傞噾");
/* 317 */         onceBenefitItemDTO.setAae019(gdxtjj);
/* 318 */         list2_pay.add(onceBenefitItemDTO);
/*     */       } 
/*     */       
/* 321 */       if (tzje.doubleValue() > 0.0D) {
/* 322 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 323 */         onceBenefitItemDTO.setAaa036("101050");
/* 324 */         onceBenefitItemDTO.setAaa037("璋冩暣閲戦");
/* 325 */         onceBenefitItemDTO.setAae019(tzje);
/* 326 */         list2_pay.add(onceBenefitItemDTO);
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
/* 340 */       CalcResultItemsDTO dto1 = new CalcResultItemsDTO("鍩虹鍏昏€侀噾", "涓婁竴骞村叏鐪佸湪宀楄亴宸ユ湀骞冲潎宸ヨ祫");
/* 341 */       CalcResultItemsDTO dto2 = new CalcResultItemsDTO("鍩虹鍏昏€侀噾", "骞冲潎缂磋垂宸ヨ祫鎸囨暟");
/* 342 */       CalcResultItemsDTO dto3 = new CalcResultItemsDTO("鍩虹鍏昏€侀噾", "涓汉鎸囨暟鍖栨湀骞冲潎缂磋垂宸ヨ祫");
/* 343 */       CalcResultItemsDTO dto4 = new CalcResultItemsDTO("鍩虹鍏昏€侀噾", "璁″彂姣斾緥%");
/* 344 */       CalcResultItemsDTO dto5 = new CalcResultItemsDTO("鍩虹鍏昏€侀噾", "閲戦");
/* 345 */       CalcResultItemsDTO dto9 = new CalcResultItemsDTO("杩囨浮鎬у吇鑰侀噾", "1997骞村簳鍓嶅钩鍧囨寚鏁?);
/* 346 */       CalcResultItemsDTO dto10 = new CalcResultItemsDTO("杩囨浮鎬у吇鑰侀噾", "涓汉鎸囨暟鍖栨湀骞冲潎缂磋垂宸ヨ祫");
/* 347 */       CalcResultItemsDTO dto11 = new CalcResultItemsDTO("杩囨浮鎬у吇鑰侀噾", "1997骞村簳绱Н缂磋垂骞撮檺");
/* 348 */       CalcResultItemsDTO dto12 = new CalcResultItemsDTO("杩囨浮鎬у吇鑰侀噾", "姣斾緥%");
/* 349 */       CalcResultItemsDTO dto13 = new CalcResultItemsDTO("杩囨浮鎬у吇鑰侀噾", "閲戦");
/* 350 */       CalcResultItemsDTO dto14 = new CalcResultItemsDTO("", "鍩烘湰鍏昏€侀噾鍚堣");
/* 351 */       CalcResultItemsDTO dto20 = new CalcResultItemsDTO("", "鏈€浣庝繚闅滅嚎");
/* 352 */       CalcResultItemsDTO dto16 = new CalcResultItemsDTO();
/* 353 */       CalcResultItemsDTO dto17 = new CalcResultItemsDTO();
/* 354 */       CalcResultItemsDTO dto18 = new CalcResultItemsDTO("", "鏍稿畾鍏昏€侀噾");
/*     */       
/* 356 */       dto1.setXbfjf(localavg.toString());
/* 357 */       dto2.setXbfjf("1.1");
/* 358 */       dto3.setXbfjf(grzshgz.toString());
/* 359 */       dto4.setXbfjf(jfbl.toString());
/* 360 */       dto5.setXbfjf(jcylj.toString());
/* 361 */       dto9.setXbfjf("1.1");
/* 362 */       dto10.setXbfjf(grzshgz.toString());
/* 363 */       dto11.setXbfjf(jfnx.toString());
/* 364 */       dto12.setXbfjf("0.014");
/* 365 */       dto13.setXbfjf(gdxylj.toString());
/* 366 */       dto14.setXbfjf(jbylj.toString());
/* 367 */       dto20.setXbfjf("涓嶄韩鍙?);
/*     */       
/* 369 */       dto17.setXmzc("杩囨浮鎬ц皟鑺傞噾");
/* 370 */       dto17.setXmmc("璋冩暣閲戦");
/* 371 */       dto17.setXbfjf("鏍稿畾鍏昏€侀噾");
/* 372 */       dto18.setXmzc(gdxtjj.toString());
/* 373 */       dto18.setXmmc(tzje.toString());
/* 374 */       dto18.setXbfjf(totals.toString());
/*     */ 
/*     */       
/* 377 */       list3.add(dto1);
/* 378 */       list3.add(dto2);
/* 379 */       list3.add(dto3);
/* 380 */       list3.add(dto4);
/* 381 */       list3.add(dto5);
/* 382 */       list3.add(dto9);
/* 383 */       list3.add(dto10);
/* 384 */       list3.add(dto11);
/* 385 */       list3.add(dto12);
/* 386 */       list3.add(dto13);
/* 387 */       list3.add(dto14);
/* 388 */       list3.add(dto20);
/* 389 */       list3.add(dto16);
/* 390 */       list3.add(dto17);
/* 391 */       list3.add(dto18);
/*     */       
/* 393 */       dto.setList3(list3);
/*     */     } 
/*     */ 
/*     */     
/* 397 */     OnceBenefitItemDTO OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 398 */     OnceBenefitItemDTO.setAaa036("101010");
/* 399 */     OnceBenefitItemDTO.setAaa037("鍩虹鍏昏€侀噾");
/*     */ 
/*     */     
/* 402 */     OnceBenefitItemDTO.setAae019(Double.valueOf(Arith.round(Arith.sub((new YearPolicyParaBS()).getYearPolicyPara("731", dto.getAic162t()), aae119), 2)));
/*     */     
/* 404 */     list1_pay.add(OnceBenefitItemDTO);
/*     */     
/* 406 */     OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 407 */     OnceBenefitItemDTO.setAaa036("101020");
/* 408 */     OnceBenefitItemDTO.setAaa037("涓汉璐︽埛鍏昏€侀噾");
/* 409 */     OnceBenefitItemDTO.setAae019(Double.valueOf(aae119));
/* 410 */     list1_pay.add(OnceBenefitItemDTO);
/*     */ 
/*     */     
/* 413 */     OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 414 */     OnceBenefitItemDTO.setAaa036("105041");
/* 415 */     OnceBenefitItemDTO.setAaa037("鍏昏€侀噾琛ヨ创");
/* 416 */     OnceBenefitItemDTO.setAae019(Double.valueOf(150.0D));
/* 417 */     list1_pay.add(OnceBenefitItemDTO);
/*     */     
/* 419 */     OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 420 */     OnceBenefitItemDTO.setAaa036("105042");
/* 421 */     OnceBenefitItemDTO.setAaa037("绀惧尯缁煎悎琛ヨ创");
/* 422 */     OnceBenefitItemDTO.setAae019(Double.valueOf(150.0D));
/* 423 */     list1_pay.add(OnceBenefitItemDTO);
/*     */     
/* 425 */     if (dto.getAic162t().longValue() < 201201L) {
/* 426 */       OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 427 */       OnceBenefitItemDTO.setAaa036("103075");
/* 428 */       OnceBenefitItemDTO.setAaa037("娴欑ぞ(2012)64鍙峰璧?);
/* 429 */       OnceBenefitItemDTO.setAae019(Double.valueOf(85.0D));
/* 430 */       list1_pay.add(OnceBenefitItemDTO);
/*     */       
/* 432 */       String s = HBUtil.getValueFromTab("ceil(" + dto.getEic022() + "/12)", "dual", "");
/* 433 */       OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 434 */       OnceBenefitItemDTO.setAaa036("103067");
/* 435 */       OnceBenefitItemDTO.setAaa037("(2012)64鍙峰伐榫勫璧?);
/* 436 */       OnceBenefitItemDTO.setAae019(Double.valueOf(Arith.mul(Integer.valueOf(s).intValue(), 5.0D)));
/* 437 */       list1_pay.add(OnceBenefitItemDTO);
/*     */       
/* 439 */       if ((ac01.getAac004().equals("1") && ac01.getAac006().longValue() <= 19411231L) || (ac01.getAac004().equals("2") && ac01.getAac006().longValue() <= 19461231L)) {
/* 440 */         OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 441 */         OnceBenefitItemDTO.setAaa036("103068");
/* 442 */         OnceBenefitItemDTO.setAaa037("(2012)64鍙峰勾榫勫璧?);
/* 443 */         OnceBenefitItemDTO.setAae019(Double.valueOf(30.0D));
/* 444 */         list1_pay.add(OnceBenefitItemDTO);
/*     */       } 
/*     */       
/* 447 */       OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 448 */       OnceBenefitItemDTO.setAaa036("103084");
/* 449 */       OnceBenefitItemDTO.setAaa037("娴欑ぞ(2013)70鍙峰璧?);
/* 450 */       OnceBenefitItemDTO.setAae019(Double.valueOf(109.0D));
/* 451 */       list1_pay.add(OnceBenefitItemDTO);
/*     */ 
/*     */       
/* 454 */       OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 455 */       OnceBenefitItemDTO.setAaa036("103076");
/* 456 */       OnceBenefitItemDTO.setAaa037("(2013)70鍙峰伐榫勫璧?);
/* 457 */       OnceBenefitItemDTO.setAae019(Double.valueOf(Arith.mul(Integer.valueOf(s).intValue(), 5.0D)));
/* 458 */       list1_pay.add(OnceBenefitItemDTO);
/*     */       
/* 460 */       if ((ac01.getAac004().equals("1") && ac01.getAac006().longValue() <= 19421231L) || (ac01.getAac004().equals("2") && ac01.getAac006().longValue() <= 19471231L)) {
/* 461 */         OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 462 */         OnceBenefitItemDTO.setAaa036("103077");
/* 463 */         OnceBenefitItemDTO.setAaa037("(2013)70鍙峰勾榫勫璧?);
/* 464 */         OnceBenefitItemDTO.setAae019(Double.valueOf(30.0D));
/* 465 */         list1_pay.add(OnceBenefitItemDTO);
/*     */       } 
/*     */     } 
/*     */     
/* 469 */     if (dto.getAic162t().longValue() < 201301L && dto.getAic162t().longValue() >= 201201L) {
/* 470 */       OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 471 */       OnceBenefitItemDTO.setAaa036("103084");
/* 472 */       OnceBenefitItemDTO.setAaa037("娴欑ぞ(2013)70鍙峰璧?);
/* 473 */       OnceBenefitItemDTO.setAae019(Double.valueOf(109.0D));
/* 474 */       list1_pay.add(OnceBenefitItemDTO);
/*     */       
/* 476 */       String s = HBUtil.getValueFromTab("ceil(" + dto.getEic022() + "/12)", "dual", "");
/* 477 */       OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 478 */       OnceBenefitItemDTO.setAaa036("103076");
/* 479 */       OnceBenefitItemDTO.setAaa037("(2013)70鍙峰伐榫勫璧?);
/* 480 */       OnceBenefitItemDTO.setAae019(Double.valueOf(Arith.mul(Integer.valueOf(s).intValue(), 5.0D)));
/* 481 */       list1_pay.add(OnceBenefitItemDTO);
/*     */       
/* 483 */       if ((ac01.getAac004().equals("1") && ac01.getAac006().longValue() <= 19421231L) || (ac01.getAac004().equals("2") && ac01.getAac006().longValue() <= 19471231L)) {
/* 484 */         OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 485 */         OnceBenefitItemDTO.setAaa036("103077");
/* 486 */         OnceBenefitItemDTO.setAaa037("(2013)70鍙峰勾榫勫璧?);
/* 487 */         OnceBenefitItemDTO.setAae019(Double.valueOf(30.0D));
/* 488 */         list1_pay.add(OnceBenefitItemDTO);
/*     */       } 
/*     */     } 
/*     */     
/* 492 */     OnceBenefitItemDTO OnceBenefitItemDTO4 = new OnceBenefitItemDTO();
/* 493 */     OnceBenefitItemDTO4.setAaa036("101010");
/* 494 */     OnceBenefitItemDTO4.setAae019(Double.valueOf(Arith.round(Arith.add(Arith.sub((new YearPolicyParaBS()).getYearPolicyPara("731", dto.getAic162t()), aae119), jcylj.doubleValue()), 2)));
/* 495 */     list_pay.add(OnceBenefitItemDTO4);
/* 496 */     OnceBenefitItemDTO OnceBenefitItemDTO3 = new OnceBenefitItemDTO();
/* 497 */     OnceBenefitItemDTO3.setAaa036("101020");
/* 498 */     OnceBenefitItemDTO3.setAae019(Double.valueOf(aae119));
/* 499 */     list_pay.add(OnceBenefitItemDTO3);
/*     */     
/* 501 */     if (gdxylj.doubleValue() > 0.0D) {
/* 502 */       OnceBenefitItemDTO OnceBenefitItemDTO5 = new OnceBenefitItemDTO();
/* 503 */       OnceBenefitItemDTO5.setAaa036("101030");
/* 504 */       OnceBenefitItemDTO5.setAae019(gdxylj);
/* 505 */       list_pay.add(OnceBenefitItemDTO5);
/*     */     } 
/*     */     
/* 508 */     if (gdxtjj.doubleValue() > 0.0D) {
/* 509 */       OnceBenefitItemDTO OnceBenefitItemDTO6 = new OnceBenefitItemDTO();
/* 510 */       OnceBenefitItemDTO6.setAaa036("101040");
/* 511 */       OnceBenefitItemDTO6.setAae019(gdxtjj);
/* 512 */       list_pay.add(OnceBenefitItemDTO6);
/*     */     } 
/*     */     
/* 515 */     if (tzje.doubleValue() > 0.0D) {
/* 516 */       OnceBenefitItemDTO OnceBenefitItemDTO7 = new OnceBenefitItemDTO();
/* 517 */       OnceBenefitItemDTO7.setAaa036("101050");
/* 518 */       OnceBenefitItemDTO7.setAae019(tzje);
/* 519 */       list_pay.add(OnceBenefitItemDTO7);
/*     */     } 
/*     */     
/* 522 */     OnceBenefitItemDTO OnceBenefitItemDTO1 = new OnceBenefitItemDTO();
/* 523 */     OnceBenefitItemDTO1.setAaa036("105041");
/* 524 */     OnceBenefitItemDTO1.setAae019(Double.valueOf(150.0D));
/* 525 */     list_pay.add(OnceBenefitItemDTO1);
/*     */     
/* 527 */     OnceBenefitItemDTO OnceBenefitItemDTO2 = new OnceBenefitItemDTO();
/* 528 */     OnceBenefitItemDTO2.setAaa036("105042");
/* 529 */     OnceBenefitItemDTO2.setAae019(Double.valueOf(150.0D));
/* 530 */     list_pay.add(OnceBenefitItemDTO2);
/*     */     
/* 532 */     if (dto.getAic162t().longValue() < 201201L) {
/* 533 */       OnceBenefitItemDTO OnceBenefitItemDTO8 = new OnceBenefitItemDTO();
/* 534 */       OnceBenefitItemDTO8.setAaa036("103075");
/* 535 */       OnceBenefitItemDTO8.setAae019(Double.valueOf(85.0D));
/* 536 */       list_pay.add(OnceBenefitItemDTO8);
/*     */       
/* 538 */       String s = HBUtil.getValueFromTab("ceil(" + dto.getEic022() + "/12)", "dual", "");
/* 539 */       OnceBenefitItemDTO OnceBenefitItemDTO9 = new OnceBenefitItemDTO();
/* 540 */       OnceBenefitItemDTO9.setAaa036("103067");
/* 541 */       OnceBenefitItemDTO9.setAae019(Double.valueOf(Arith.mul(Integer.valueOf(s).intValue(), 5.0D)));
/* 542 */       list_pay.add(OnceBenefitItemDTO9);
/*     */       
/* 544 */       if ((ac01.getAac004().equals("1") && ac01.getAac006().longValue() <= 19411231L) || (ac01.getAac004().equals("2") && ac01.getAac006().longValue() <= 19461231L)) {
/* 545 */         OnceBenefitItemDTO OnceBenefitItemDTO10 = new OnceBenefitItemDTO();
/* 546 */         OnceBenefitItemDTO10.setAaa036("103068");
/* 547 */         OnceBenefitItemDTO10.setAae019(Double.valueOf(30.0D));
/* 548 */         list_pay.add(OnceBenefitItemDTO10);
/*     */       } 
/*     */       
/* 551 */       OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 552 */       OnceBenefitItemDTO.setAaa036("103084");
/* 553 */       OnceBenefitItemDTO.setAaa037("娴欑ぞ(2013)70鍙峰璧?);
/* 554 */       OnceBenefitItemDTO.setAae019(Double.valueOf(109.0D));
/* 555 */       list_pay.add(OnceBenefitItemDTO);
/*     */ 
/*     */       
/* 558 */       OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 559 */       OnceBenefitItemDTO.setAaa036("103076");
/* 560 */       OnceBenefitItemDTO.setAaa037("(2013)70鍙峰伐榫勫璧?);
/* 561 */       OnceBenefitItemDTO.setAae019(Double.valueOf(Arith.mul(Integer.valueOf(s).intValue(), 5.0D)));
/* 562 */       list_pay.add(OnceBenefitItemDTO);
/*     */       
/* 564 */       if ((ac01.getAac004().equals("1") && ac01.getAac006().longValue() <= 19421231L) || (ac01.getAac004().equals("2") && ac01.getAac006().longValue() <= 19471231L)) {
/* 565 */         OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 566 */         OnceBenefitItemDTO.setAaa036("103077");
/* 567 */         OnceBenefitItemDTO.setAaa037("(2013)70鍙峰勾榫勫璧?);
/* 568 */         OnceBenefitItemDTO.setAae019(Double.valueOf(30.0D));
/* 569 */         list_pay.add(OnceBenefitItemDTO);
/*     */       } 
/*     */     } 
/* 572 */     if (dto.getAic162t().longValue() < 201301L && dto.getAic162t().longValue() >= 201201L) {
/* 573 */       OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 574 */       OnceBenefitItemDTO.setAaa036("103084");
/* 575 */       OnceBenefitItemDTO.setAaa037("娴欑ぞ(2013)70鍙峰璧?);
/* 576 */       OnceBenefitItemDTO.setAae019(Double.valueOf(109.0D));
/* 577 */       list_pay.add(OnceBenefitItemDTO);
/*     */       
/* 579 */       String s = HBUtil.getValueFromTab("ceil(" + dto.getEic022() + "/12)", "dual", "");
/* 580 */       OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 581 */       OnceBenefitItemDTO.setAaa036("103076");
/* 582 */       OnceBenefitItemDTO.setAaa037("(2013)70鍙峰伐榫勫璧?);
/* 583 */       OnceBenefitItemDTO.setAae019(Double.valueOf(Arith.mul(Integer.valueOf(s).intValue(), 5.0D)));
/* 584 */       list_pay.add(OnceBenefitItemDTO);
/*     */       
/* 586 */       if ((ac01.getAac004().equals("1") && ac01.getAac006().longValue() <= 19421231L) || (ac01.getAac004().equals("2") && ac01.getAac006().longValue() <= 19471231L)) {
/* 587 */         OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 588 */         OnceBenefitItemDTO.setAaa036("103077");
/* 589 */         OnceBenefitItemDTO.setAaa037("(2013)70鍙峰勾榫勫璧?);
/* 590 */         OnceBenefitItemDTO.setAae019(Double.valueOf(30.0D));
/* 591 */         list_pay.add(OnceBenefitItemDTO);
/*     */       } 
/*     */     } 
/*     */     
/* 595 */     double eic009 = 0.0D;
/* 596 */     double eic112 = 0.0D;
/* 597 */     double tz_2013 = 0.0D;
/* 598 */     for (int i = 0; i < list_pay.size(); i++) {
/* 599 */       Query aa17Query = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where aae140='10' and aaa036=:aaa036");
/* 600 */       aa17Query.setString("aaa036", ((OnceBenefitItemDTO)list_pay.get(i)).getAaa036());
/* 601 */       String aaa037 = (String)aa17Query.uniqueResult();
/* 602 */       ((OnceBenefitItemDTO)list_pay.get(i)).setAaa037(aaa037);
/* 603 */       eic009 = Arith.add(eic009, ((OnceBenefitItemDTO)list_pay.get(i)).getAae019().doubleValue());
/* 604 */       eic112 = Arith.add(eic112, ((OnceBenefitItemDTO)list_pay.get(i)).getAae019().doubleValue());
/* 605 */       if (!((OnceBenefitItemDTO)list_pay.get(i)).getAaa036().equals("103084") && !((OnceBenefitItemDTO)list_pay.get(i)).getAaa036().equals("103076") && 
/* 606 */         !((OnceBenefitItemDTO)list_pay.get(i)).getAaa036().equals("103077")) {
/* 607 */         tz_2013 = Arith.add(tz_2013, ((OnceBenefitItemDTO)list_pay.get(i)).getAae019().doubleValue());
/*     */       }
/*     */     } 
/*     */     
/* 611 */     double ycxbt = 0.0D;
/* 612 */     if (eic112 - 150.0D - tz_2013 <= 1200.0D) {
/* 613 */       ycxbt = 800.0D;
/* 614 */     } else if (eic112 - 150.0D - tz_2013 > 1200.0D && eic112 - 150.0D - tz_2013 <= 2500.0D) {
/* 615 */       ycxbt = 700.0D;
/*     */     } else {
/* 617 */       ycxbt = 600.0D;
/*     */     } 
/* 619 */     if (dto.getAic162t().longValue() < 201201L) {
/* 620 */       OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 621 */       OnceBenefitItemDTO.setAaa036("101962");
/* 622 */       OnceBenefitItemDTO.setAaa037("2011鍙戞斁涓€娆℃€х敓娲昏ˉ璐?);
/* 623 */       OnceBenefitItemDTO.setAae019(Double.valueOf(ycxbt));
/* 624 */       list1_pay.add(OnceBenefitItemDTO);
/*     */       
/* 626 */       OnceBenefitItemDTO OnceBenefitItemDTO8 = new OnceBenefitItemDTO();
/* 627 */       OnceBenefitItemDTO8.setAaa036("101962");
/* 628 */       OnceBenefitItemDTO8.setAaa037("2011鍙戞斁涓€娆℃€х敓娲昏ˉ璐?);
/* 629 */       OnceBenefitItemDTO8.setAae019(Double.valueOf(ycxbt));
/* 630 */       list_pay.add(OnceBenefitItemDTO8);
/*     */     } 
/*     */ 
/*     */     
/* 634 */     dto.setList(list_pay);
/* 635 */     dto.setList1(list1_pay);
/* 636 */     dto.setList2(list2_pay);
/*     */     
/* 638 */     dto.setEic009(Double.valueOf(eic009));
/* 639 */     dto.setEic112(Double.valueOf(eic112));
/*     */     
/* 641 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTueiXTime(Long aac001, String aac155) throws AppException {
/* 648 */     HBSession sess = HBUtil.getHBSession();
/* 649 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155=:aac155");
/* 650 */     query_ac10.setLong("aac001", aac001.longValue());
/* 651 */     query_ac10.setString("aac155", aac155);
/* 652 */     List<Ac10> list = query_ac10.list();
/* 653 */     if (list != null && !list.isEmpty()) {
/* 654 */       return ((Ac10)list.get(0)).getAac156();
/*     */     }
/* 656 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 663 */     HBSession sess = HBUtil.getHBSession();
/* 664 */     SysCal syscal = new SysCal();
/* 665 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, this.ic09DTO.getAaz308());
/* 666 */     if (ic09.getAae002() != syscal.getPyym()) {
/* 667 */       ic09.setAae002(syscal.getPyym());
/* 668 */       sess.update(ic09);
/*     */     } 
/* 670 */     sess.flush();
/*     */     
/* 672 */     Long aac001 = this.ic09DTO.getAac001();
/*     */ 
/*     */     
/* 675 */     Query ic10Query = sess.createQuery("from Ic10 t where t.id.aac001=:aac001 and t.id.aae140 in ('10','11')");
/* 676 */     ic10Query.setLong("aac001", aac001.longValue());
/*     */     
/* 678 */     List<Ic10> ic10Lst = ic10Query.list();
/* 679 */     if (ic10Lst.isEmpty()) {
/* 680 */       Ic10 ic10 = new Ic10();
/* 681 */       Ic10Id ic10Id = new Ic10Id();
/* 682 */       BeanUtil.propertyCopy(this.ic09DTO, ic10);
/* 683 */       ic10Id.setAac001(this.ic09DTO.getAac001());
/* 684 */       ic10Id.setAae140(this.ic09DTO.getAae140());
/* 685 */       ic10.setId(ic10Id);
/* 686 */       ic10.setEkc008(Double.valueOf(0.0D));
/* 687 */       sess.save(ic10);
/*     */     } else {
/* 689 */       Ic10 ic10 = ic10Lst.get(0);
/* 690 */       Long ekc002 = ic10.getEkc002();
/* 691 */       BeanUtil.propertyCopy(this.ic09DTO, ic10);
/* 692 */       ic10.setEkc002(ekc002);
/* 693 */       sess.update(ic10);
/*     */     } 
/*     */ 
/*     */     
/* 697 */     Query ac60Query = sess.createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('10','11')");
/* 698 */     ac60Query.setLong("aac001", aac001.longValue());
/*     */     
/* 700 */     List<Ac60> ac60Lst = ac60Query.list();
/* 701 */     if (ac60Lst.isEmpty()) {
/* 702 */       Ac60 ac60 = new Ac60();
/* 703 */       Ac60Id ac60Id = new Ac60Id();
/* 704 */       BeanUtil.propertyCopy(this.ic09DTO, ac60);
/* 705 */       ac60Id.setAac001(this.ic09DTO.getAac001());
/* 706 */       ac60Id.setEae003(this.ic09DTO.getAae140());
/* 707 */       ac60.setId(ac60Id);
/* 708 */       ac60.setAaz001(this.ic09DTO.getAae199());
/*     */       
/* 710 */       ac60.setAae116("0");
/* 711 */       sess.save(ac60);
/*     */     } else {
/* 713 */       Ac60 ac60 = ac60Lst.get(0);
/* 714 */       Ac60Id ac60Id = new Ac60Id();
/* 715 */       BeanUtil.propertyCopy(this.ic09DTO, ac60);
/* 716 */       ac60Id.setAac001(this.ic09DTO.getAac001());
/* 717 */       ac60Id.setEae003(this.ic09DTO.getAae140());
/* 718 */       ac60.setId(ac60Id);
/* 719 */       ac60.setAaz001(this.ic09DTO.getAae199());
/*     */       
/* 721 */       ac60.setAae116("0");
/* 722 */       sess.update(ac60);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 727 */     List<Ac61> ac61List = sess.createQuery("from Ac61 a where a.aac001=:aac001 and a.aaa036 in (select b.aaa036 from Aa17 b where b.eae003 in ('10','11'))")
/* 728 */       .setLong("aac001", aac001.longValue()).list(); int i;
/* 729 */     for (i = 0; i < ac61List.size(); i++) {
/* 730 */       sess.delete(ac61List.get(i));
/*     */     }
/* 732 */     sess.flush();
/* 733 */     for (i = 0; i < this.items.size(); i++) {
/* 734 */       ListDTO benefitConfirmItemDTO = this.items.get(i);
/* 735 */       Ac61 ac61 = new Ac61();
/* 736 */       Long aaz179 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179")));
/* 737 */       ac61.setAaz179(aaz179);
/* 738 */       ac61.setAac001(this.ic09DTO.getAac001());
/* 739 */       ac61.setAaa036(benefitConfirmItemDTO.getAaa036());
/* 740 */       ac61.setAae019(benefitConfirmItemDTO.getAae019());
/* 741 */       if (benefitConfirmItemDTO.getAaa036().equals("103075") || benefitConfirmItemDTO.getAaa036().equals("103067") || 
/* 742 */         benefitConfirmItemDTO.getAaa036().equals("103068")) {
/* 743 */         ac61.setAae041(Long.valueOf(201201L));
/*     */       } else {
/* 745 */         ac61.setAae041(this.ic09DTO.getEae007());
/*     */       } 
/* 747 */       sess.save(ac61);
/*     */     } 
/*     */     
/* 750 */     BankAccountInfoBS.setTreatmentIsRetire(this.ic09DTO.getAaz159(), this.ic09DTO.getAaz308());
/*     */     
/* 752 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 757 */     HBSession sess = HBUtil.getHBSession();
/* 758 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, aaz308);
/* 759 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 760 */     this.ic09DTO = new AcceptConfirmDTO();
/* 761 */     BeanUtil.propertyCopy(ic09, this.ic09DTO);
/* 762 */     BeanUtil.propertyCopy(ac72, this.ic09DTO);
/* 763 */     Query query = sess.createQuery("from Ac73 where aaz308=:aaz308");
/* 764 */     query.setLong("aaz308", aaz308.longValue());
/* 765 */     Iterator<Ac73> ac73Lst = query.list().iterator();
/* 766 */     this.items = new ArrayList<ListDTO>();
/* 767 */     while (ac73Lst.hasNext()) {
/* 768 */       ListDTO dto1 = new ListDTO();
/* 769 */       Ac73 ac73 = ac73Lst.next();
/* 770 */       dto1.setAaz308(aaz308);
/* 771 */       dto1.setAae019(ac73.getAae019());
/* 772 */       dto1.setAaa036(ac73.getId().getAaa036());
/* 773 */       Aa17 aa17 = (Aa17)sess.load(Aa17.class, dto1.getAaa036());
/* 774 */       if (aa17.getEae004().equals("0")) {
/* 775 */         this.items.add(dto1);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 783 */     HBSession sess = HBUtil.getHBSession();
/* 784 */     Ic09 ic09 = new Ic09();
/* 785 */     BeanUtil.propertyCopy(this.dto, ic09);
/* 786 */     ic09.setEic081("06");
/* 787 */     sess.save(ic09);
/*     */     
/* 789 */     Ac72 ac72 = new Ac72();
/* 790 */     BeanUtil.propertyCopy(this.dto, ac72);
/* 791 */     ac72.setAae145("11");
/* 792 */     sess.save(ac72);
/*     */ 
/*     */ 
/*     */     
/* 796 */     for (int i = 0; i < this.items.size(); i++) {
/* 797 */       ListDTO dto = this.items.get(i);
/* 798 */       Ac73Id ac73Id = new Ac73Id();
/* 799 */       ac73Id.setAaz308(dto.getAaz308());
/* 800 */       ac73Id.setAaa036(dto.getAaa036());
/* 801 */       Ac73 ac73 = new Ac73();
/* 802 */       ac73.setId(ac73Id);
/* 803 */       if (dto.getAae019().doubleValue() != 0.0D) {
/* 804 */         ac73.setAae019(dto.getAae019());
/* 805 */         sess.save(ac73);
/*     */       } 
/*     */     } 
/*     */     
/* 809 */     Iaa2 iaa2 = new Iaa2();
/* 810 */     Iaa2Id id = new Iaa2Id();
/* 811 */     id.setAaz308(this.dto.getAaz308());
/* 812 */     id.setEia003("1001");
/* 813 */     id.setEia004("4050");
/* 814 */     iaa2.setId(id);
/* 815 */     iaa2.setEia008(this.dto.getEic110().toString());
/* 816 */     sess.save(iaa2);
/*     */     
/* 818 */     sess.flush();
/* 819 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public RetireAdminAuditDTO calcBenefit(Long aac001, Long eae007, Double eic009, Long eic022) throws AppException {
/* 825 */     RetireAdminAuditDTO dto = new RetireAdminAuditDTO();
/* 826 */     Long now_time = (new SysCal()).getPyym();
/* 827 */     HBSession sess = HBUtil.getHBSession();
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
/* 844 */     String hql = "select nvl(sum(b.aae019),0) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>=:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.eae003='10' and t.aaa036<>'101962')";
/*     */ 
/*     */     
/* 847 */     Query query = sess.createQuery(hql);
/* 848 */     query.setLong("aac001", aac001.longValue());
/* 849 */     query.setLong("eac064", eae007.longValue());
/*     */     
/* 851 */     Iterator<?> iterator = query.iterate();
/* 852 */     Double eic015 = Double.valueOf(0.0D);
/* 853 */     while (iterator.hasNext()) {
/* 854 */       eic015 = (Double)iterator.next();
/*     */     }
/*     */     
/* 857 */     double aa103075 = 0.0D;
/* 858 */     double aa103067 = 0.0D;
/* 859 */     double aa103068 = 0.0D;
/*     */     
/* 861 */     if (eae007.longValue() <= 201201L) {
/*     */       
/* 863 */       aa103075 = 85.0D;
/*     */       
/* 865 */       String s = HBUtil.getValueFromTab("ceil(" + eic022 + "/12)", "dual", "");
/* 866 */       aa103067 = Arith.mul(Integer.valueOf(s).intValue(), 5.0D);
/*     */       
/* 868 */       Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 a where a.aac001=:aac001").setLong("aac001", aac001.longValue()).uniqueResult();
/* 869 */       if ((ac01.getAac004().equals("1") && ac01.getAac006().longValue() <= 19411231L) || (ac01.getAac004().equals("2") && ac01.getAac006().longValue() <= 19461231L)) {
/* 870 */         aa103068 = 30.0D;
/*     */       }
/*     */     } 
/*     */     
/* 874 */     double aa103084 = 0.0D;
/* 875 */     double aa103076 = 0.0D;
/* 876 */     double aa103077 = 0.0D;
/* 877 */     if (eae007.longValue() <= 201301L) {
/*     */       
/* 879 */       aa103084 = 109.0D;
/* 880 */       String s = HBUtil.getValueFromTab("ceil(" + eic022 + "/12)", "dual", "");
/* 881 */       aa103076 = Arith.mul(Integer.valueOf(s).intValue(), 5.0D);
/* 882 */       Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 a where a.aac001=:aac001").setLong("aac001", aac001.longValue()).uniqueResult();
/* 883 */       if ((ac01.getAac004().equals("1") && ac01.getAac006().longValue() <= 19411231L) || (ac01.getAac004().equals("2") && ac01.getAac006().longValue() <= 19461231L)) {
/* 884 */         aa103077 = 30.0D;
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 890 */     dto.setEac062(new Long(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*     */     
/* 892 */     double eac063_old = Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 
/* 893 */         Arith.sub(Arith.sub(Arith.sub(Arith.sub(Arith.sub(Arith.sub(eic009.doubleValue(), aa103075), aa103067), aa103068), aa103084), aa103076), aa103077));
/*     */     
/* 895 */     double eac063_new_2012 = Arith.mul(DateUtil.monthsBetween(201201, now_time.intValue()), 
/* 896 */         Arith.add(Arith.add(aa103075, aa103067), aa103068));
/* 897 */     double eac063_new_2013 = Arith.mul(DateUtil.monthsBetween(201301, now_time.intValue()), 
/* 898 */         Arith.add(Arith.add(aa103084, aa103076), aa103077));
/* 899 */     dto.setEac063(Double.valueOf(Arith.round(Arith.sub(Arith.add(Arith.add(eac063_old, eac063_new_2012), eac063_new_2013), eic015.doubleValue()), 2)));
/*     */     
/* 901 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\LandsecbenefitBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
