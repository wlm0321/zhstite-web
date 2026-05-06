/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.StatAccountMaintainDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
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
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class LandsecspecialBenefitBS {
/*     */   private List<ListDTO> items;
/*     */   private BenefitConfirmSaveDTO dto;
/*     */   private AcceptConfirmDTO ic09DTO;
/*     */   
/*     */   public AcceptConfirmDTO getIc09DTO() {
/*  52 */     return this.ic09DTO;
/*     */   }
/*     */   
/*     */   public void setIc09DTO(AcceptConfirmDTO ic09DTO) {
/*  56 */     this.ic09DTO = ic09DTO;
/*     */   }
/*     */   
/*     */   public List<ListDTO> getItems() {
/*  60 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<ListDTO> items) {
/*  64 */     this.items = items;
/*     */   }
/*     */ 
/*     */   
/*     */   public BenefitConfirmSaveDTO getDto() {
/*  69 */     return this.dto;
/*     */   }
/*     */   
/*     */   public void setDto(BenefitConfirmSaveDTO dto) {
/*  73 */     this.dto = dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public RetireAdminAuditDTO canEnjoyFixBenefit(Long aac001) throws AppException {
/*  78 */     RetireAdminAuditDTO dto = new RetireAdminAuditDTO();
/*  79 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  81 */     Ac01 ac01 = (Ac01)session.createQuery("from Ac01 a where a.aac001=:aac001").setLong("aac001", aac001.longValue()).uniqueResult();
/*     */     
/*  83 */     String hql = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003='10' and a.aae116='0'";
/*  84 */     Query query = session.createQuery(hql);
/*  85 */     query.setLong("aac001", aac001.longValue());
/*  86 */     List<Ac60> list = query.list();
/*  87 */     if (list.isEmpty()) {
/*  88 */       throw new AppException("璇ヤ汉鍛樹笉浜彈鍏昏€佸緟閬囷紒");
/*     */     }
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
/*     */     
/* 101 */     BeanUtil.propertyCopy(list.get(0), dto);
/* 102 */     dto.setEae007o(((Ac60)list.get(0)).getEae007());
/*     */     
/* 104 */     Ab01 ab01 = (Ab01)session.load(Ab01.class, ((Ac60)list.get(0)).getAaz001());
/* 105 */     dto.setAab001o(ab01.getAab001());
/*     */     
/* 107 */     Ae10 ae10 = (Ae10)session.load(Ae10.class, ((Ac60)list.get(0)).getAaz001());
/* 108 */     dto.setAab004o(ae10.getAab004());
/*     */ 
/*     */     
/* 111 */     List<Ic10> ic10List = session.createQuery("from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='10' and a.eic081='07'").setLong("aac001", aac001.longValue()).list();
/* 112 */     if (ic10List.isEmpty()) {
/* 113 */       throw new AppException("璇ヤ汉鍛樹笉鏄啘濠氱煡闈掓姌绠椾汉鍛橈紒");
/*     */     }
/* 115 */     BeanUtil.propertyCopy(ic10List.get(0), dto);
/* 116 */     dto.setAic162o(new Long(DateUtil.getYM(((Ic10)ic10List.get(0)).getAic162()).intValue()));
/* 117 */     dto.setEac115o(((Ic10)ic10List.get(0)).getEac115());
/*     */     
/* 119 */     dto.setEic022oy(Long.valueOf(((Ic10)ic10List.get(0)).getEic022().longValue() / 12L));
/* 120 */     dto.setEic022om(Long.valueOf(((Ic10)ic10List.get(0)).getEic022().longValue() % 12L));
/*     */     
/* 122 */     Long eae007 = ((Ac60)list.get(0)).getEae007();
/* 123 */     if (eae007.longValue() >= 201109L) {
/* 124 */       dto.setAic162t(new Long(DateUtil.getYM(((Ic10)ic10List.get(0)).getAic162()).intValue()));
/* 125 */       dto.setAic162(((Ic10)ic10List.get(0)).getAic162());
/*     */     } else {
/* 127 */       dto.setAic162t(Long.valueOf(201108L));
/* 128 */       dto.setAic162(DateUtil.parseDate("2011-08-31"));
/* 129 */       eae007 = Long.valueOf(201109L);
/*     */     } 
/*     */     
/* 132 */     PeopleInsuranceDTO personelDto = (new PersonnelCollectBS())
/* 133 */       .getPersonInsureInfoByStatus(aac001, "10");
/*     */     
/* 135 */     if (!personelDto.getEac070().equals("2")) {
/* 136 */       throw new AppException("璇ヤ汉鍛樿繕鏈€€浼戯紒");
/*     */     }
/*     */     
/* 139 */     dto.setAae200(new Long(0L));
/* 140 */     if (personelDto.getAic001() != null && personelDto.getAic001().longValue() > 0L) {
/* 141 */       dto.setAae200(personelDto.getAic001());
/*     */     }
/*     */ 
/*     */     
/* 145 */     String eac304 = getTueiXTime(aac001, "EAC304");
/* 146 */     if (eac304 != null) {
/* 147 */       dto.setEac304(new Long(eac304));
/*     */     } else {
/* 149 */       dto.setEac304(new Long(0L));
/*     */     } 
/*     */     
/* 152 */     dto.setAaz159(personelDto.getAaz159());
/*     */     
/* 154 */     CommonQueryBS query1 = new CommonQueryBS();
/* 155 */     query1.setConnection(session.connection());
/* 156 */     query1.setQuerySQL("select sum(t.eac003) eic022 from AC43 t  where  t.aae140='10'  and t.aae017='0' and t.aac001=" + aac001 + " and t.aaz159=" + dto.getAaz159());
/* 157 */     Vector<?> vector = query1.query();
/* 158 */     Iterator<?> iterator = vector.iterator();
/* 159 */     Long eic022 = Long.valueOf(0L);
/* 160 */     while (iterator.hasNext()) {
/* 161 */       HashMap obj = (HashMap)iterator.next();
/* 162 */       eic022 = Long.valueOf(obj.get("eic022").toString());
/*     */     } 
/* 164 */     if (eic022.longValue() + dto.getAae200().longValue() + dto.getEac304().longValue() < 180L) {
/* 165 */       throw new AppException("璇ヤ汉鍛樼即璐规湀鏁颁笉婊?5骞达紒");
/*     */     }
/* 167 */     if (eic022.longValue() > 180L) {
/* 168 */       throw new AppException("璇ヤ汉鍛樼即璐规湀鏁板凡瓒呰繃15骞翠簡锛?);
/*     */     }
/*     */     
/* 171 */     dto.setAae201(eic022);
/* 172 */     dto.setEic022(Long.valueOf(dto.getAae200().longValue() + dto.getAae201().longValue() + dto.getEac304().longValue()));
/* 173 */     Long aaz001 = null;
/*     */     
/* 175 */     aaz001 = ((Ac60)list.get(0)).getAaz001();
/*     */ 
/*     */     
/* 178 */     String aac022 = getTueiXTime(aac001, "AAC022");
/* 179 */     if (aac022 != null) {
/* 180 */       dto.setAac022(new Long(aac022));
/*     */     } else {
/* 182 */       dto.setAac022(new Long(0L));
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 187 */     String hql2 = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='10')";
/* 188 */     Query query2 = session.createQuery(hql2);
/* 189 */     query2.setLong("aac001", aac001.longValue());
/* 190 */     List<Ac61> list_ac61 = query2.list();
/* 191 */     Double aa = Double.valueOf(0.0D);
/* 192 */     Long now_time = (new SysCal()).getPyym();
/* 193 */     for (Ac61 ac61 : list_ac61) {
/* 194 */       if (ac61.getAae041().longValue() <= now_time.intValue() && ac61.getAae041() != null && (
/* 195 */         ac61.getAae042() == null || ac61.getAae042().longValue() >= now_time.intValue())) {
/* 196 */         aa = Double.valueOf(aa.doubleValue() + ac61.getAae019().doubleValue());
/*     */       }
/*     */     } 
/*     */     
/* 200 */     dto.setEic110(aa);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 206 */     dto.setAaz001(aaz001);
/* 207 */     dto.setAaz001s(aaz001);
/* 208 */     ab01 = (Ab01)session.load(Ab01.class, dto.getAaz001());
/* 209 */     dto.setAab001(ab01.getAab001());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 214 */     OldBenfitconfirmBS bs2 = new OldBenfitconfirmBS();
/* 215 */     Integer aaa = Integer.valueOf(139);
/* 216 */     aaa = bs2.findperson_age(aac001, eae007);
/*     */     
/* 218 */     List<StatAccountMaintainDTO> list_ic02 = PersonnelCollectBS.getIncumbencyPersonnelAccount(personelDto.getAaz159());
/*     */     
/* 220 */     StatAccountMaintainDTO statAccountMaintainDTO = list_ic02.get(0);
/*     */     
/* 222 */     double eic006 = Arith.round(Arith.add(statAccountMaintainDTO.getEac028().doubleValue(), statAccountMaintainDTO.getEac030().doubleValue()), 2);
/*     */ 
/*     */     
/* 225 */     double eic005 = Arith.round(Arith.add(Arith.add(Arith.add(statAccountMaintainDTO.getEac028().doubleValue(), statAccountMaintainDTO.getEac030().doubleValue()), 
/* 226 */             statAccountMaintainDTO.getEac027().doubleValue()), statAccountMaintainDTO.getEac029().doubleValue()), 2);
/*     */     
/* 228 */     double aae119 = Arith.round(eic005 / aaa.intValue(), 2);
/* 229 */     dto.setAic165(Double.valueOf(eic005));
/* 230 */     dto.setEic006(Double.valueOf(Arith.round(eic006, 2)));
/* 231 */     dto.setAic167(Double.valueOf(Arith.round(eic006 / eic005, 2)));
/*     */     
/* 233 */     List<OnceBenefitItemDTO> list_pay = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 235 */     List<OnceBenefitItemDTO> list1_pay = new ArrayList<OnceBenefitItemDTO>();
/* 236 */     List<OnceBenefitItemDTO> list2_pay = new ArrayList<OnceBenefitItemDTO>();
/*     */ 
/*     */     
/* 239 */     Double jcylj = Double.valueOf(0.0D);
/*     */     
/* 241 */     Double gdxylj = Double.valueOf(0.0D);
/*     */     
/* 243 */     Double gdxtjj = Double.valueOf(0.0D);
/*     */     
/* 245 */     Double tzje = Double.valueOf(0.0D);
/*     */     
/* 247 */     long aic001 = dto.getAae200().longValue() + dto.getEac304().longValue();
/*     */     
/* 249 */     List<CalcResultItemsDTO> list3 = new ArrayList<CalcResultItemsDTO>();
/*     */     
/* 251 */     if (aic001 > 0L) {
/*     */       
/* 253 */       Double localavg = Double.valueOf(Arith.div((new YearPolicyParaBS()).getYearPolicyPara("02", dto.getAic162t()), 12.0D, 2));
/*     */       
/* 255 */       Double grzshgz = Double.valueOf(Arith.round(Arith.mul(localavg.doubleValue(), 1.1D), 2));
/*     */       
/* 257 */       Double jfbl = Double.valueOf(Arith.mul(Arith.div(aic001, 12.0D, 2), 0.01D));
/*     */       
/* 259 */       jcylj = Double.valueOf(Arith.round(Arith.mul(Arith.div(Arith.add(localavg.doubleValue(), grzshgz.doubleValue()), 2.0D), jfbl.doubleValue()), 2));
/*     */       
/* 261 */       Double jfnx = Double.valueOf(Arith.div(aic001, 12.0D, 2));
/*     */       
/* 263 */       gdxylj = Double.valueOf(Arith.round(Arith.mul(Arith.mul(grzshgz.doubleValue(), Arith.div(aic001, 12.0D, 2)), 0.014D), 2));
/*     */       
/* 265 */       gdxtjj = Double.valueOf(Arith.round(Arith.mul(Arith.mul(1.1D, Arith.div(aic001, 12.0D, 2)), (new YearPolicyParaBS()).getYearPolicyPara("82", dto.getAic162t())), 2));
/*     */       
/* 267 */       Double jbylj = Double.valueOf(Arith.add(jcylj.doubleValue(), gdxylj.doubleValue()));
/*     */       
/* 269 */       Double total = Double.valueOf(Arith.add(Arith.add(jcylj.doubleValue(), gdxylj.doubleValue()), gdxtjj.doubleValue()));
/*     */       
/* 271 */       Double totals = Double.valueOf(Arith.div(Math.ceil(Arith.mul(Arith.add(Arith.add(jcylj.doubleValue(), gdxylj.doubleValue()), gdxtjj.doubleValue()), 10.0D)), 10.0D));
/*     */       
/* 273 */       tzje = Double.valueOf(Arith.sub(totals.doubleValue(), total.doubleValue()));
/*     */       
/* 275 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 276 */       onceBenefitItemDTO.setAaa036("101010");
/* 277 */       onceBenefitItemDTO.setAaa037("鍩虹鍏昏€侀噾");
/* 278 */       onceBenefitItemDTO.setAae019(jcylj);
/* 279 */       list2_pay.add(onceBenefitItemDTO);
/*     */       
/* 281 */       if (gdxylj.doubleValue() > 0.0D) {
/* 282 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 283 */         onceBenefitItemDTO.setAaa036("101030");
/* 284 */         onceBenefitItemDTO.setAaa037("杩囨浮鎬у吇鑰侀噾");
/* 285 */         onceBenefitItemDTO.setAae019(gdxylj);
/* 286 */         list2_pay.add(onceBenefitItemDTO);
/*     */       } 
/*     */       
/* 289 */       if (gdxtjj.doubleValue() > 0.0D) {
/* 290 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 291 */         onceBenefitItemDTO.setAaa036("101040");
/* 292 */         onceBenefitItemDTO.setAaa037("杩囨浮鎬ц皟鑺傞噾");
/* 293 */         onceBenefitItemDTO.setAae019(gdxtjj);
/* 294 */         list2_pay.add(onceBenefitItemDTO);
/*     */       } 
/*     */       
/* 297 */       if (tzje.doubleValue() > 0.0D) {
/* 298 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 299 */         onceBenefitItemDTO.setAaa036("101050");
/* 300 */         onceBenefitItemDTO.setAaa037("璋冩暣閲戦");
/* 301 */         onceBenefitItemDTO.setAae019(tzje);
/* 302 */         list2_pay.add(onceBenefitItemDTO);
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
/* 316 */       CalcResultItemsDTO dto1 = new CalcResultItemsDTO("鍩虹鍏昏€侀噾", "涓婁竴骞村叏鐪佸湪宀楄亴宸ユ湀骞冲潎宸ヨ祫");
/* 317 */       CalcResultItemsDTO dto2 = new CalcResultItemsDTO("鍩虹鍏昏€侀噾", "骞冲潎缂磋垂宸ヨ祫鎸囨暟");
/* 318 */       CalcResultItemsDTO dto3 = new CalcResultItemsDTO("鍩虹鍏昏€侀噾", "涓汉鎸囨暟鍖栨湀骞冲潎缂磋垂宸ヨ祫");
/* 319 */       CalcResultItemsDTO dto4 = new CalcResultItemsDTO("鍩虹鍏昏€侀噾", "璁″彂姣斾緥%");
/* 320 */       CalcResultItemsDTO dto5 = new CalcResultItemsDTO("鍩虹鍏昏€侀噾", "閲戦");
/* 321 */       CalcResultItemsDTO dto9 = new CalcResultItemsDTO("杩囨浮鎬у吇鑰侀噾", "1997骞村簳鍓嶅钩鍧囨寚鏁?);
/* 322 */       CalcResultItemsDTO dto10 = new CalcResultItemsDTO("杩囨浮鎬у吇鑰侀噾", "涓汉鎸囨暟鍖栨湀骞冲潎缂磋垂宸ヨ祫");
/* 323 */       CalcResultItemsDTO dto11 = new CalcResultItemsDTO("杩囨浮鎬у吇鑰侀噾", "1997骞村簳绱Н缂磋垂骞撮檺");
/* 324 */       CalcResultItemsDTO dto12 = new CalcResultItemsDTO("杩囨浮鎬у吇鑰侀噾", "姣斾緥%");
/* 325 */       CalcResultItemsDTO dto13 = new CalcResultItemsDTO("杩囨浮鎬у吇鑰侀噾", "閲戦");
/* 326 */       CalcResultItemsDTO dto14 = new CalcResultItemsDTO("", "鍩烘湰鍏昏€侀噾鍚堣");
/* 327 */       CalcResultItemsDTO dto20 = new CalcResultItemsDTO("", "鏈€浣庝繚闅滅嚎");
/* 328 */       CalcResultItemsDTO dto16 = new CalcResultItemsDTO();
/* 329 */       CalcResultItemsDTO dto17 = new CalcResultItemsDTO();
/* 330 */       CalcResultItemsDTO dto18 = new CalcResultItemsDTO("", "鏍稿畾鍏昏€侀噾");
/*     */       
/* 332 */       dto1.setXbfjf(localavg.toString());
/* 333 */       dto2.setXbfjf("1.1");
/* 334 */       dto3.setXbfjf(grzshgz.toString());
/* 335 */       dto4.setXbfjf(jfbl.toString());
/* 336 */       dto5.setXbfjf(jcylj.toString());
/* 337 */       dto9.setXbfjf("1.1");
/* 338 */       dto10.setXbfjf(grzshgz.toString());
/* 339 */       dto11.setXbfjf(jfnx.toString());
/* 340 */       dto12.setXbfjf("0.014");
/* 341 */       dto13.setXbfjf(gdxylj.toString());
/* 342 */       dto14.setXbfjf(jbylj.toString());
/* 343 */       dto20.setXbfjf("涓嶄韩鍙?);
/*     */       
/* 345 */       dto17.setXmzc("杩囨浮鎬ц皟鑺傞噾");
/* 346 */       dto17.setXmmc("璋冩暣閲戦");
/* 347 */       dto17.setXbfjf("鏍稿畾鍏昏€侀噾");
/* 348 */       dto18.setXmzc(gdxtjj.toString());
/* 349 */       dto18.setXmmc(tzje.toString());
/* 350 */       dto18.setXbfjf(totals.toString());
/*     */ 
/*     */       
/* 353 */       list3.add(dto1);
/* 354 */       list3.add(dto2);
/* 355 */       list3.add(dto3);
/* 356 */       list3.add(dto4);
/* 357 */       list3.add(dto5);
/* 358 */       list3.add(dto9);
/* 359 */       list3.add(dto10);
/* 360 */       list3.add(dto11);
/* 361 */       list3.add(dto12);
/* 362 */       list3.add(dto13);
/* 363 */       list3.add(dto14);
/* 364 */       list3.add(dto20);
/* 365 */       list3.add(dto16);
/* 366 */       list3.add(dto17);
/* 367 */       list3.add(dto18);
/*     */       
/* 369 */       dto.setList3(list3);
/*     */     } 
/*     */ 
/*     */     
/* 373 */     OnceBenefitItemDTO OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 374 */     OnceBenefitItemDTO.setAaa036("101010");
/* 375 */     OnceBenefitItemDTO.setAaa037("鍩虹鍏昏€侀噾");
/* 376 */     OnceBenefitItemDTO.setAae019(Double.valueOf(Arith.round(Arith.sub(596.0D, aae119), 2)));
/* 377 */     list1_pay.add(OnceBenefitItemDTO);
/*     */     
/* 379 */     OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 380 */     OnceBenefitItemDTO.setAaa036("101020");
/* 381 */     OnceBenefitItemDTO.setAaa037("涓汉璐︽埛鍏昏€侀噾");
/* 382 */     OnceBenefitItemDTO.setAae019(Double.valueOf(aae119));
/* 383 */     list1_pay.add(OnceBenefitItemDTO);
/*     */ 
/*     */     
/* 386 */     OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 387 */     OnceBenefitItemDTO.setAaa036("105041");
/* 388 */     OnceBenefitItemDTO.setAaa037("鍏昏€侀噾琛ヨ创");
/* 389 */     OnceBenefitItemDTO.setAae019(Double.valueOf(150.0D));
/* 390 */     list1_pay.add(OnceBenefitItemDTO);
/*     */     
/* 392 */     OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 393 */     OnceBenefitItemDTO.setAaa036("105042");
/* 394 */     OnceBenefitItemDTO.setAaa037("绀惧尯缁煎悎琛ヨ创");
/* 395 */     OnceBenefitItemDTO.setAae019(Double.valueOf(150.0D));
/* 396 */     list1_pay.add(OnceBenefitItemDTO);
/*     */     
/* 398 */     if (dto.getAic162t().longValue() < 201201L) {
/* 399 */       OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 400 */       OnceBenefitItemDTO.setAaa036("103075");
/* 401 */       OnceBenefitItemDTO.setAaa037("娴欑ぞ(2012)64鍙峰璧?);
/* 402 */       OnceBenefitItemDTO.setAae019(Double.valueOf(85.0D));
/* 403 */       list1_pay.add(OnceBenefitItemDTO);
/*     */       
/* 405 */       String s = HBUtil.getValueFromTab("ceil(" + dto.getEic022() + "/12)", "dual", "");
/* 406 */       OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 407 */       OnceBenefitItemDTO.setAaa036("103067");
/* 408 */       OnceBenefitItemDTO.setAaa037("(2012)64鍙峰伐榫勫璧?);
/* 409 */       OnceBenefitItemDTO.setAae019(Double.valueOf(Arith.mul(Integer.valueOf(s).intValue(), 5.0D)));
/* 410 */       list1_pay.add(OnceBenefitItemDTO);
/*     */       
/* 412 */       if ((ac01.getAac004().equals("1") && ac01.getAac006().longValue() <= 19411231L) || (ac01.getAac004().equals("2") && ac01.getAac006().longValue() <= 19461231L)) {
/* 413 */         OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 414 */         OnceBenefitItemDTO.setAaa036("103068");
/* 415 */         OnceBenefitItemDTO.setAaa037("(2012)64鍙峰勾榫勫璧?);
/* 416 */         OnceBenefitItemDTO.setAae019(Double.valueOf(30.0D));
/* 417 */         list1_pay.add(OnceBenefitItemDTO);
/*     */       } 
/*     */     } 
/*     */     
/* 421 */     OnceBenefitItemDTO OnceBenefitItemDTO4 = new OnceBenefitItemDTO();
/* 422 */     OnceBenefitItemDTO4.setAaa036("101010");
/* 423 */     OnceBenefitItemDTO4.setAae019(Double.valueOf(Arith.round(Arith.add(Arith.sub(596.0D, aae119), jcylj.doubleValue()), 2)));
/* 424 */     list_pay.add(OnceBenefitItemDTO4);
/* 425 */     OnceBenefitItemDTO OnceBenefitItemDTO3 = new OnceBenefitItemDTO();
/* 426 */     OnceBenefitItemDTO3.setAaa036("101020");
/* 427 */     OnceBenefitItemDTO3.setAae019(Double.valueOf(aae119));
/* 428 */     list_pay.add(OnceBenefitItemDTO3);
/*     */     
/* 430 */     if (gdxylj.doubleValue() > 0.0D) {
/* 431 */       OnceBenefitItemDTO OnceBenefitItemDTO5 = new OnceBenefitItemDTO();
/* 432 */       OnceBenefitItemDTO5.setAaa036("101030");
/* 433 */       OnceBenefitItemDTO5.setAae019(gdxylj);
/* 434 */       list_pay.add(OnceBenefitItemDTO5);
/*     */     } 
/*     */     
/* 437 */     if (gdxtjj.doubleValue() > 0.0D) {
/* 438 */       OnceBenefitItemDTO OnceBenefitItemDTO6 = new OnceBenefitItemDTO();
/* 439 */       OnceBenefitItemDTO6.setAaa036("101040");
/* 440 */       OnceBenefitItemDTO6.setAae019(gdxtjj);
/* 441 */       list_pay.add(OnceBenefitItemDTO6);
/*     */     } 
/*     */     
/* 444 */     if (tzje.doubleValue() > 0.0D) {
/* 445 */       OnceBenefitItemDTO OnceBenefitItemDTO7 = new OnceBenefitItemDTO();
/* 446 */       OnceBenefitItemDTO7.setAaa036("101050");
/* 447 */       OnceBenefitItemDTO7.setAae019(tzje);
/* 448 */       list_pay.add(OnceBenefitItemDTO7);
/*     */     } 
/*     */     
/* 451 */     OnceBenefitItemDTO OnceBenefitItemDTO1 = new OnceBenefitItemDTO();
/* 452 */     OnceBenefitItemDTO1.setAaa036("105041");
/* 453 */     OnceBenefitItemDTO1.setAae019(Double.valueOf(150.0D));
/* 454 */     list_pay.add(OnceBenefitItemDTO1);
/*     */     
/* 456 */     OnceBenefitItemDTO OnceBenefitItemDTO2 = new OnceBenefitItemDTO();
/* 457 */     OnceBenefitItemDTO2.setAaa036("105042");
/* 458 */     OnceBenefitItemDTO2.setAae019(Double.valueOf(150.0D));
/* 459 */     list_pay.add(OnceBenefitItemDTO2);
/*     */     
/* 461 */     if (dto.getAic162t().longValue() < 201201L) {
/* 462 */       OnceBenefitItemDTO onceBenefitItemDTO1 = new OnceBenefitItemDTO();
/* 463 */       onceBenefitItemDTO1.setAaa036("103075");
/* 464 */       onceBenefitItemDTO1.setAae019(Double.valueOf(85.0D));
/* 465 */       list_pay.add(onceBenefitItemDTO1);
/*     */       
/* 467 */       String s = HBUtil.getValueFromTab("ceil(" + dto.getEic022() + "/12)", "dual", "");
/* 468 */       OnceBenefitItemDTO OnceBenefitItemDTO9 = new OnceBenefitItemDTO();
/* 469 */       OnceBenefitItemDTO9.setAaa036("103067");
/* 470 */       OnceBenefitItemDTO9.setAae019(Double.valueOf(Arith.mul(Integer.valueOf(s).intValue(), 5.0D)));
/* 471 */       list_pay.add(OnceBenefitItemDTO9);
/*     */       
/* 473 */       if ((ac01.getAac004().equals("1") && ac01.getAac006().longValue() <= 19411231L) || (ac01.getAac004().equals("2") && ac01.getAac006().longValue() <= 19461231L)) {
/* 474 */         OnceBenefitItemDTO OnceBenefitItemDTO10 = new OnceBenefitItemDTO();
/* 475 */         OnceBenefitItemDTO10.setAaa036("103068");
/* 476 */         OnceBenefitItemDTO10.setAae019(Double.valueOf(30.0D));
/* 477 */         list_pay.add(OnceBenefitItemDTO10);
/*     */       } 
/*     */     } 
/*     */     
/* 481 */     double eic009 = 0.0D;
/* 482 */     double eic112 = 0.0D;
/* 483 */     for (int i = 0; i < list_pay.size(); i++) {
/* 484 */       Query aa17Query = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where aae140='10' and aaa036=:aaa036");
/* 485 */       aa17Query.setString("aaa036", ((OnceBenefitItemDTO)list_pay.get(i)).getAaa036());
/* 486 */       String aaa037 = (String)aa17Query.uniqueResult();
/* 487 */       ((OnceBenefitItemDTO)list_pay.get(i)).setAaa037(aaa037);
/* 488 */       eic009 = Arith.add(eic009, ((OnceBenefitItemDTO)list_pay.get(i)).getAae019().doubleValue());
/*     */       
/* 490 */       if (!((OnceBenefitItemDTO)list_pay.get(i)).getAaa036().equals("103075") && !((OnceBenefitItemDTO)list_pay.get(i)).getAaa036().equals("103067") && 
/* 491 */         !((OnceBenefitItemDTO)list_pay.get(i)).getAaa036().equals("103068")) {
/* 492 */         eic112 = Arith.add(eic112, ((OnceBenefitItemDTO)list_pay.get(i)).getAae019().doubleValue());
/*     */       }
/*     */     } 
/*     */     
/* 496 */     double ycxbt = 0.0D;
/* 497 */     if (eic112 - 150.0D <= 1200.0D) {
/* 498 */       ycxbt = 800.0D;
/* 499 */     } else if (eic112 - 150.0D > 1200.0D && eic112 - 150.0D <= 2500.0D) {
/* 500 */       ycxbt = 700.0D;
/*     */     } else {
/* 502 */       ycxbt = 600.0D;
/*     */     } 
/*     */     
/* 505 */     OnceBenefitItemDTO = new OnceBenefitItemDTO();
/* 506 */     OnceBenefitItemDTO.setAaa036("101962");
/* 507 */     OnceBenefitItemDTO.setAaa037("2011鍙戞斁涓€娆℃€х敓娲昏ˉ璐?);
/* 508 */     OnceBenefitItemDTO.setAae019(Double.valueOf(ycxbt));
/* 509 */     list1_pay.add(OnceBenefitItemDTO);
/*     */     
/* 511 */     OnceBenefitItemDTO OnceBenefitItemDTO8 = new OnceBenefitItemDTO();
/* 512 */     OnceBenefitItemDTO8.setAaa036("101962");
/* 513 */     OnceBenefitItemDTO8.setAaa037("2011鍙戞斁涓€娆℃€х敓娲昏ˉ璐?);
/* 514 */     OnceBenefitItemDTO8.setAae019(Double.valueOf(ycxbt));
/* 515 */     list_pay.add(OnceBenefitItemDTO8);
/*     */     
/* 517 */     dto.setList(list_pay);
/* 518 */     dto.setList1(list1_pay);
/* 519 */     dto.setList2(list2_pay);
/*     */     
/* 521 */     dto.setEic009(Double.valueOf(eic009));
/* 522 */     dto.setEic112(Double.valueOf(eic112));
/*     */     
/* 524 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTueiXTime(Long aac001, String aac155) throws AppException {
/* 531 */     HBSession sess = HBUtil.getHBSession();
/* 532 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155=:aac155");
/* 533 */     query_ac10.setLong("aac001", aac001.longValue());
/* 534 */     query_ac10.setString("aac155", aac155);
/* 535 */     List<Ac10> list = query_ac10.list();
/* 536 */     if (list != null && !list.isEmpty()) {
/* 537 */       return ((Ac10)list.get(0)).getAac156();
/*     */     }
/* 539 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 546 */     HBSession sess = HBUtil.getHBSession();
/* 547 */     SysCal syscal = new SysCal();
/* 548 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, this.ic09DTO.getAaz308());
/* 549 */     if (ic09.getAae002() != syscal.getPyym()) {
/* 550 */       ic09.setAae002(syscal.getPyym());
/* 551 */       sess.update(ic09);
/*     */     } 
/* 553 */     sess.flush();
/*     */     
/* 555 */     Long aac001 = this.ic09DTO.getAac001();
/*     */ 
/*     */     
/* 558 */     Query ic10Query = sess.createQuery("from Ic10 t where t.id.aac001=:aac001 and t.id.aae140 in ('10','11')");
/* 559 */     ic10Query.setLong("aac001", aac001.longValue());
/*     */     
/* 561 */     List<Ic10> ic10Lst = ic10Query.list();
/* 562 */     if (ic10Lst.isEmpty()) {
/* 563 */       Ic10 ic10 = new Ic10();
/* 564 */       Ic10Id ic10Id = new Ic10Id();
/* 565 */       BeanUtil.propertyCopy(this.ic09DTO, ic10);
/* 566 */       ic10Id.setAac001(this.ic09DTO.getAac001());
/* 567 */       ic10Id.setAae140(this.ic09DTO.getAae140());
/* 568 */       ic10.setId(ic10Id);
/* 569 */       ic10.setEkc008(Double.valueOf(0.0D));
/* 570 */       sess.save(ic10);
/*     */     } else {
/* 572 */       Ic10 ic10 = ic10Lst.get(0);
/* 573 */       Long ekc002 = ic10.getEkc002();
/* 574 */       BeanUtil.propertyCopy(this.ic09DTO, ic10);
/* 575 */       ic10.setEkc002(ekc002);
/* 576 */       sess.update(ic10);
/*     */     } 
/*     */ 
/*     */     
/* 580 */     Query ac60Query = sess.createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('10','11')");
/* 581 */     ac60Query.setLong("aac001", aac001.longValue());
/*     */     
/* 583 */     List<Ac60> ac60Lst = ac60Query.list();
/* 584 */     if (ac60Lst.isEmpty()) {
/* 585 */       Ac60 ac60 = new Ac60();
/* 586 */       Ac60Id ac60Id = new Ac60Id();
/* 587 */       BeanUtil.propertyCopy(this.ic09DTO, ac60);
/* 588 */       ac60Id.setAac001(this.ic09DTO.getAac001());
/* 589 */       ac60Id.setEae003(this.ic09DTO.getAae140());
/* 590 */       ac60.setId(ac60Id);
/* 591 */       ac60.setAaz001(this.ic09DTO.getAae199());
/*     */       
/* 593 */       ac60.setAae116("0");
/* 594 */       sess.save(ac60);
/*     */     } else {
/* 596 */       Ac60 ac60 = ac60Lst.get(0);
/* 597 */       Ac60Id ac60Id = new Ac60Id();
/* 598 */       BeanUtil.propertyCopy(this.ic09DTO, ac60);
/* 599 */       ac60Id.setAac001(this.ic09DTO.getAac001());
/* 600 */       ac60Id.setEae003(this.ic09DTO.getAae140());
/* 601 */       ac60.setId(ac60Id);
/* 602 */       ac60.setAaz001(this.ic09DTO.getAae199());
/*     */       
/* 604 */       ac60.setAae116("0");
/* 605 */       sess.update(ac60);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 610 */     List<Ac61> ac61List = sess.createQuery("from Ac61 a where a.aac001=:aac001 and a.aaa036 in (select b.aaa036 from Aa17 b where b.eae003 in ('10','11'))")
/* 611 */       .setLong("aac001", aac001.longValue()).list(); int i;
/* 612 */     for (i = 0; i < ac61List.size(); i++) {
/* 613 */       sess.delete(ac61List.get(i));
/*     */     }
/* 615 */     sess.flush();
/* 616 */     for (i = 0; i < this.items.size(); i++) {
/* 617 */       ListDTO benefitConfirmItemDTO = this.items.get(i);
/* 618 */       Ac61 ac61 = new Ac61();
/* 619 */       Long aaz179 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179")));
/* 620 */       ac61.setAaz179(aaz179);
/* 621 */       ac61.setAac001(this.ic09DTO.getAac001());
/* 622 */       ac61.setAaa036(benefitConfirmItemDTO.getAaa036());
/* 623 */       ac61.setAae019(benefitConfirmItemDTO.getAae019());
/* 624 */       if (benefitConfirmItemDTO.getAaa036().equals("103075") || benefitConfirmItemDTO.getAaa036().equals("103067") || 
/* 625 */         benefitConfirmItemDTO.getAaa036().equals("103068")) {
/* 626 */         ac61.setAae041(Long.valueOf(201201L));
/*     */       } else {
/* 628 */         ac61.setAae041(this.ic09DTO.getEae007());
/*     */       } 
/* 630 */       sess.save(ac61);
/*     */     } 
/*     */     
/* 633 */     BankAccountInfoBS.setTreatmentIsRetire(this.ic09DTO.getAaz159(), this.ic09DTO.getAaz308());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 639 */     HBSession sess = HBUtil.getHBSession();
/* 640 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, aaz308);
/* 641 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 642 */     this.ic09DTO = new AcceptConfirmDTO();
/* 643 */     BeanUtil.propertyCopy(ic09, this.ic09DTO);
/* 644 */     BeanUtil.propertyCopy(ac72, this.ic09DTO);
/* 645 */     Query query = sess.createQuery("from Ac73 where aaz308=:aaz308");
/* 646 */     query.setLong("aaz308", aaz308.longValue());
/* 647 */     Iterator<Ac73> ac73Lst = query.list().iterator();
/* 648 */     this.items = new ArrayList<ListDTO>();
/* 649 */     while (ac73Lst.hasNext()) {
/* 650 */       ListDTO dto1 = new ListDTO();
/* 651 */       Ac73 ac73 = ac73Lst.next();
/* 652 */       dto1.setAaz308(aaz308);
/* 653 */       dto1.setAae019(ac73.getAae019());
/* 654 */       dto1.setAaa036(ac73.getId().getAaa036());
/* 655 */       Aa17 aa17 = (Aa17)sess.load(Aa17.class, dto1.getAaa036());
/* 656 */       if (aa17.getEae004().equals("0")) {
/* 657 */         this.items.add(dto1);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 665 */     HBSession sess = HBUtil.getHBSession();
/* 666 */     Ic09 ic09 = new Ic09();
/* 667 */     BeanUtil.propertyCopy(this.dto, ic09);
/* 668 */     ic09.setEic081("07");
/* 669 */     sess.save(ic09);
/*     */     
/* 671 */     Ac72 ac72 = new Ac72();
/* 672 */     BeanUtil.propertyCopy(this.dto, ac72);
/* 673 */     ac72.setAae145("11");
/* 674 */     sess.save(ac72);
/*     */ 
/*     */ 
/*     */     
/* 678 */     for (int i = 0; i < this.items.size(); i++) {
/* 679 */       ListDTO dto = this.items.get(i);
/* 680 */       Ac73Id ac73Id = new Ac73Id();
/* 681 */       ac73Id.setAaz308(dto.getAaz308());
/* 682 */       ac73Id.setAaa036(dto.getAaa036());
/* 683 */       Ac73 ac73 = new Ac73();
/* 684 */       ac73.setId(ac73Id);
/* 685 */       if (dto.getAae019().doubleValue() != 0.0D) {
/* 686 */         ac73.setAae019(dto.getAae019());
/* 687 */         sess.save(ac73);
/*     */       } 
/*     */     } 
/*     */     
/* 691 */     Iaa2 iaa2 = new Iaa2();
/* 692 */     Iaa2Id id = new Iaa2Id();
/* 693 */     id.setAaz308(this.dto.getAaz308());
/* 694 */     id.setEia003("1001");
/* 695 */     id.setEia004("4050");
/* 696 */     iaa2.setId(id);
/* 697 */     iaa2.setEia008(this.dto.getEic110().toString());
/* 698 */     sess.save(iaa2);
/*     */     
/* 700 */     sess.flush();
/* 701 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public RetireAdminAuditDTO calcBenefit(Long aac001, Long eae007, Double eic009, Long eic022) throws AppException {
/* 707 */     RetireAdminAuditDTO dto = new RetireAdminAuditDTO();
/* 708 */     Long now_time = (new SysCal()).getPyym();
/* 709 */     HBSession sess = HBUtil.getHBSession();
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
/* 726 */     String hql = "select nvl(sum(b.aae019),0) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>=:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.eae003='10' and t.aaa036<>'101962')";
/*     */ 
/*     */     
/* 729 */     Query query = sess.createQuery(hql);
/* 730 */     query.setLong("aac001", aac001.longValue());
/* 731 */     query.setLong("eac064", eae007.longValue());
/*     */     
/* 733 */     Iterator<?> iterator = query.iterate();
/* 734 */     Double eic015 = Double.valueOf(0.0D);
/* 735 */     while (iterator.hasNext()) {
/* 736 */       eic015 = (Double)iterator.next();
/*     */     }
/*     */     
/* 739 */     double aa103075 = 0.0D;
/* 740 */     double aa103067 = 0.0D;
/* 741 */     double aa103068 = 0.0D;
/*     */     
/* 743 */     if (eae007.longValue() <= 201201L) {
/* 744 */       aa103075 = 85.0D;
/*     */       
/* 746 */       String s = HBUtil.getValueFromTab("ceil(" + eic022 + "/12)", "dual", "");
/* 747 */       aa103067 = Arith.mul(Integer.valueOf(s).intValue(), 5.0D);
/*     */       
/* 749 */       Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 a where a.aac001=:aac001").setLong("aac001", aac001.longValue()).uniqueResult();
/* 750 */       if ((ac01.getAac004().equals("1") && ac01.getAac006().longValue() <= 19411231L) || (ac01.getAac004().equals("2") && ac01.getAac006().longValue() <= 19461231L)) {
/* 751 */         aa103068 = 30.0D;
/*     */       }
/*     */     } 
/*     */     
/* 755 */     dto.setEac062(new Long(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*     */     
/* 757 */     double eac063_old = Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 
/* 758 */         Arith.sub(Arith.sub(Arith.sub(eic009.doubleValue(), aa103075), aa103067), aa103068));
/*     */     
/* 760 */     double eac063_new = Arith.mul(DateUtil.monthsBetween(201201, now_time.intValue()), 
/* 761 */         Arith.add(Arith.add(aa103075, aa103067), aa103068));
/*     */     
/* 763 */     dto.setEac063(Double.valueOf(Arith.round(Arith.sub(Arith.add(eac063_old, eac063_new), eic015.doubleValue()), 2)));
/*     */     
/* 765 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\LandsecspecialBenefitBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
