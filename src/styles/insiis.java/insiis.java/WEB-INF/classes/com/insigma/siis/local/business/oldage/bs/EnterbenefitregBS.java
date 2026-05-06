/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab03;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.AlertRetireEbentBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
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
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterbenefitregDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.StreetExportDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic09;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class EnterbenefitregBS extends BSSupport implements IEvent {
/*     */   private AcceptConfirmDTO enterbenefitregSaveDTO;
/*     */   
/*     */   public AcceptConfirmDTO getEnterbenefitregSaveDTO() {
/*  49 */     return this.enterbenefitregSaveDTO;
/*     */   }
/*     */   private List<BenefitConfirmItemDTO> items;
/*     */   public void setEnterbenefitregSaveDTO(AcceptConfirmDTO enterbenefitregSaveDTO) {
/*  53 */     this.enterbenefitregSaveDTO = enterbenefitregSaveDTO;
/*     */   }
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getItems() {
/*  57 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BenefitConfirmItemDTO> items) {
/*  61 */     this.items = items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EnterbenefitregDTO calculateBenefit(EnterbenefitregDTO enterbenefitregDTO) throws AppException {
/*  68 */     Long now_time = (new SysCal()).getPyym();
/*     */ 
/*     */     
/*  71 */     SysCal syscal = new SysCal();
/*  72 */     int month = DateUtil.monthsBetween(enterbenefitregDTO.getEae007()
/*  73 */         .intValue(), syscal.getPjym().intValue()) + 1;
/*  74 */     if (month < 0) {
/*  75 */       month = 0;
/*     */     }
/*     */     
/*  78 */     Double eac063 = Double.valueOf(0.0D);
/*  79 */     enterbenefitregDTO.setEac062(new Long(month));
/*  80 */     PeopleInsuranceDTO personelDto = (new PersonnelCollectBS()).getPersonInsureInfoByStatus(enterbenefitregDTO.getAac001(), "13");
/*  81 */     Long aaz001 = ((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001(); int j;
/*  82 */     for (j = enterbenefitregDTO.getEae007().intValue(); j < now_time.intValue(); j = DateUtil.addMonths(j, 1)) {
/*  83 */       eac063 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("73", Long.valueOf(j)) + eac063.doubleValue());
/*     */     }
/*     */     
/*  86 */     if (aaz001.longValue() == 10102L) {
/*  87 */       eac063 = Double.valueOf(0.0D);
/*  88 */       for (j = enterbenefitregDTO.getEae007().intValue(); j < now_time.intValue(); j = DateUtil.addMonths(j, 1)) {
/*  89 */         eac063 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("732", Long.valueOf(j)) + eac063.doubleValue());
/*     */       }
/*     */     } 
/*     */     
/*  93 */     for (j = enterbenefitregDTO.getEae007().intValue(); j < now_time.intValue(); j = DateUtil.addMonths(j, 1)) {
/*  94 */       eac063 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("81", Long.valueOf(j)) + eac063.doubleValue());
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
/* 107 */     enterbenefitregDTO.setEic009(Double.valueOf(Arith.add(enterbenefitregDTO.getBb().doubleValue(), enterbenefitregDTO.getAa().doubleValue())));
/* 108 */     enterbenefitregDTO.setEac063(eac063);
/* 109 */     return enterbenefitregDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 119 */     HBSession sess = HBUtil.getHBSession();
/* 120 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003='13'";
/* 121 */     Query query = sess.createQuery(hql);
/* 122 */     query.setLong("aac001", this.enterbenefitregSaveDTO.getAac001().longValue());
/* 123 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/* 124 */     if (ac60 == null) {
/* 125 */       ac60 = new Ac60();
/* 126 */       BeanUtil.propertyCopy(this.enterbenefitregSaveDTO, ac60);
/* 127 */       Ac60Id id = new Ac60Id();
/* 128 */       id.setAac001(this.enterbenefitregSaveDTO.getAac001());
/* 129 */       id.setEae003("13");
/* 130 */       ac60.setId(id);
/* 131 */       ac60.setAaz001(this.enterbenefitregSaveDTO.getAae199());
/* 132 */       ac60.setAae116("0");
/*     */       
/* 134 */       sess.save(ac60);
/*     */     } else {
/* 136 */       BeanUtil.propertyCopy(this.enterbenefitregSaveDTO, ac60);
/* 137 */       Ac60Id id = new Ac60Id();
/* 138 */       id.setAac001(this.enterbenefitregSaveDTO.getAac001());
/* 139 */       id.setEae003("13");
/* 140 */       ac60.setId(id);
/* 141 */       ac60.setAaz001(this.enterbenefitregSaveDTO.getAae199());
/* 142 */       ac60.setAae116("0");
/*     */       
/* 144 */       sess.update(ac60);
/*     */     } 
/*     */     
/* 147 */     hql = "from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='13'";
/* 148 */     query = sess.createQuery(hql);
/* 149 */     query.setLong("aac001", this.enterbenefitregSaveDTO.getAac001().longValue());
/* 150 */     Ic10 ic10 = (Ic10)query.uniqueResult();
/* 151 */     if (ic10 == null) {
/* 152 */       ic10 = new Ic10();
/* 153 */       BeanUtil.propertyCopy(this.enterbenefitregSaveDTO, ic10);
/* 154 */       Ic10Id ic10id = new Ic10Id();
/* 155 */       ic10id.setAac001(this.enterbenefitregSaveDTO.getAac001());
/* 156 */       ic10id.setAae140(this.enterbenefitregSaveDTO.getAae140());
/* 157 */       ic10.setEic022(new Long(0L));
/* 158 */       ic10.setId(ic10id);
/* 159 */       ic10.setEkc008(new Double(0.0D));
/* 160 */       sess.save(ic10);
/*     */     } else {
/* 162 */       BeanUtil.propertyCopy(this.enterbenefitregSaveDTO, ic10);
/* 163 */       Ic10Id ic10id = new Ic10Id();
/* 164 */       ic10id.setAac001(this.enterbenefitregSaveDTO.getAac001());
/* 165 */       ic10id.setAae140(this.enterbenefitregSaveDTO.getAae140());
/* 166 */       ic10.setId(ic10id);
/* 167 */       ic10.setEic022(new Long(0L));
/* 168 */       ic10.setEkc008(new Double(0.0D));
/* 169 */       sess.update(ic10);
/*     */     } 
/*     */ 
/*     */     
/* 173 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='13')";
/* 174 */     query = sess.createQuery(hql);
/* 175 */     query.setLong("aac001", this.enterbenefitregSaveDTO.getAac001().longValue());
/* 176 */     List<Ac61> list = query.list();
/* 177 */     if (list != null && !list.isEmpty()) {
/* 178 */       for (Ac61 a : list) {
/* 179 */         sess.delete(a);
/*     */       }
/*     */     }
/* 182 */     sess.flush();
/*     */     
/* 184 */     for (BenefitConfirmItemDTO dto : this.items) {
/* 185 */       Ac61 ac61 = new Ac61();
/* 186 */       ac61.setAaz179(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179"))));
/* 187 */       ac61.setAac001(this.enterbenefitregSaveDTO.getAac001());
/* 188 */       ac61.setAaa036(dto.getAaa036());
/* 189 */       ac61.setAae019(dto.getAae019());
/* 190 */       ac61.setAae041(this.enterbenefitregSaveDTO.getEae007());
/* 191 */       sess.save(ac61);
/*     */     } 
/*     */ 
/*     */     
/* 195 */     BankAccountInfoBS.setTreatmentIsRetire(this.enterbenefitregSaveDTO.getAaz159(), this.enterbenefitregSaveDTO.getAaz308());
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
/*     */   public void load(Long aaz308) throws AppException {
/* 207 */     HBSession sess = HBUtil.getHBSession();
/* 208 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, aaz308);
/* 209 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 210 */     this.enterbenefitregSaveDTO = new AcceptConfirmDTO();
/* 211 */     BeanUtil.propertyCopy(ic09, this.enterbenefitregSaveDTO);
/* 212 */     BeanUtil.propertyCopy(ac72, this.enterbenefitregSaveDTO);
/*     */     
/* 214 */     String hql = "from Ac73 ac where ac.id.aaz308=:aaz308";
/* 215 */     Query query = sess.createQuery(hql);
/* 216 */     query.setLong("aaz308", aaz308.longValue());
/* 217 */     List<Ac73> list = query.list();
/* 218 */     this.items = new ArrayList<BenefitConfirmItemDTO>();
/* 219 */     for (Ac73 a : list) {
/* 220 */       BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/* 221 */       dto.setAaz308(a.getId().getAaz308());
/* 222 */       dto.setAaa036(a.getId().getAaa036());
/* 223 */       dto.setAae019(a.getAae019());
/* 224 */       this.items.add(dto);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 231 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 233 */     Query ab03Query = sess.createQuery("from Ab03 t where t.aaz001=:aaz001 and t.aaz312='AAA111'");
/* 234 */     ab03Query.setLong("aaz001", this.enterbenefitregSaveDTO.getAae199().longValue());
/* 235 */     Ab03 ab03 = (Ab03)ab03Query.uniqueResult();
/*     */     
/* 237 */     if (ab03 == null) {
/* 238 */       ab03 = new Ab03();
/* 239 */       ab03.setEab017(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAB017"))));
/* 240 */       ab03.setAaz001(this.enterbenefitregSaveDTO.getAae199());
/* 241 */       ab03.setAaz312("AAA111");
/*     */       
/* 243 */       String username = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 244 */       if (username.equals("13800079") || username.equals("13800081") || username.equals("dingl")) {
/* 245 */         ab03.setAaz313("0");
/* 246 */       } else if (username.equals("13800077") || username.equals("13800080")) {
/* 247 */         ab03.setAaz313("1");
/*     */       } else {
/* 249 */         ab03.setAaz313("2");
/*     */       } 
/* 251 */       sess.save(ab03);
/*     */     } 
/*     */     
/* 254 */     Ic09 ic09 = new Ic09();
/* 255 */     BeanUtil.propertyCopy(this.enterbenefitregSaveDTO, ic09);
/* 256 */     sess.save(ic09);
/*     */     
/* 258 */     Ac72 ac72 = new Ac72();
/* 259 */     BeanUtil.propertyCopy(this.enterbenefitregSaveDTO, ac72);
/* 260 */     sess.save(ac72);
/*     */     
/* 262 */     for (int i = 0; i < this.items.size(); i++) {
/* 263 */       BenefitConfirmItemDTO dto = this.items.get(i);
/*     */       
/* 265 */       Ac73Id id = new Ac73Id();
/* 266 */       id.setAaz308(dto.getAaz308());
/* 267 */       id.setAaa036(dto.getAaa036());
/* 268 */       Ac73 ac73 = new Ac73();
/* 269 */       ac73.setId(id);
/* 270 */       if (dto.getAae019().doubleValue() != 0.0D) {
/* 271 */         ac73.setAae019(dto.getAae019());
/* 272 */         sess.save(ac73);
/*     */       } 
/*     */     } 
/* 275 */     sess.flush();
/* 276 */     return null;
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
/*     */   public void checkIsNotAudit(Long aac001) throws AppException {
/* 290 */     HBSession session = HBUtil.getHBSession();
/* 291 */     String hql = "from Ic09 a where a.aac001=:aac001 and a.aae140='13'";
/* 292 */     Query query = session.createQuery(hql);
/* 293 */     query.setLong("aac001", aac001.longValue());
/* 294 */     List<Ic09> list = query.list();
/*     */     
/* 296 */     if (list.size() > 0) {
/* 297 */       throw new AppException("璇ヤ汉鍛樺凡缁忓姙鐞嗚寰佸湴鐢熸椿鍏昏€佷繚闅滈噾鐧昏,浣嗘湭瀹℃牳锛?);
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
/*     */   public CompanyInfoDTO findCompanyCode(CompanyInfoDTO dto) throws AppException {
/* 312 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 314 */     String hql = "from Ab01 a where a.aaz001=:aaz001";
/* 315 */     Query query = session.createQuery(hql);
/* 316 */     query.setLong("aaz001", dto.getAaz001().longValue());
/* 317 */     Ab01 ab01 = (Ab01)query.uniqueResult();
/* 318 */     if (ab01 == null) {
/* 319 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*     */     }
/* 321 */     dto.setAab001(ab01.getAab001());
/*     */     
/* 323 */     hql = "from Ae10 a where a.aaz001=:aaz001";
/* 324 */     query = session.createQuery(hql);
/* 325 */     query.setLong("aaz001", dto.getAaz001().longValue());
/* 326 */     Ae10 ae10 = (Ae10)query.uniqueResult();
/* 327 */     if (ae10 == null) {
/* 328 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*     */     }
/* 330 */     dto.setAab004(ae10.getAab004());
/*     */     
/* 332 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public CompanyInfoDTO loadLandFeeList(CompanyInfoDTO companyInfoDTO) throws AppException {
/* 338 */     HBSession session = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 343 */     if (companyInfoDTO.getAaz001().longValue() != 10101L && companyInfoDTO.getAaz001().longValue() != 10118L && companyInfoDTO.getAaz001().longValue() != 10102L && 
/* 344 */       companyInfoDTO.getAaz001().longValue() != 10116L) {
/*     */       
/* 346 */       StringBuffer sql = new StringBuffer();
/*     */ 
/*     */       
/* 349 */       sql.append("select aaz289,nvl(SUM(eac003),0) eic020,nvl(min(aae003),'') aae030,nvl(max(aae003),'') aae031,nvl(sum(aae022),0) aae022 from ac43 WHERE aac001=" + companyInfoDTO.getAac001() + " and aae140='13' and aae078<>'0' group by aaz289");
/*     */       
/* 351 */       CommonQueryBS query1 = new CommonQueryBS();
/* 352 */       query1.setConnection(session.connection());
/* 353 */       query1.setQuerySQL(sql.toString());
/* 354 */       Vector<?> vector = query1.query();
/* 355 */       Iterator<?> iterator = vector.iterator();
/* 356 */       if (iterator.hasNext()) {
/* 357 */         HashMap tmp = (HashMap)iterator.next();
/* 358 */         companyInfoDTO.setEic019(tmp.get("aaz289").toString());
/* 359 */         companyInfoDTO.setEic020(Long.valueOf(tmp.get("eic020").toString()));
/* 360 */         companyInfoDTO.setAae022(Double.valueOf(tmp.get("aae022").toString()));
/* 361 */         if (companyInfoDTO.getEic020().intValue() == 0) {
/* 362 */           throw new AppException("璇ヤ汉鍛樻棤琚緛鍦扮即璐硅褰?璇峰埌寰佺即琛ュ綍锛?);
/*     */         }
/* 364 */         companyInfoDTO.setAae030(Long.valueOf(tmp.get("aae030").toString()));
/* 365 */         companyInfoDTO.setAae031(Long.valueOf(tmp.get("aae031").toString()));
/*     */       } else {
/* 367 */         throw new AppException("璇ヤ汉鍛樻棤琚緛鍦扮即璐硅褰?璇峰埌寰佺即琛ュ綍锛?);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 372 */     Long aic162 = (new AlertRetireEbentBS()).getTueiXTime(companyInfoDTO.getAac001());
/*     */     
/* 374 */     if (aic162 == null) {
/* 375 */       companyInfoDTO.setAic162t((new SysCal()).getPjym());
/* 376 */       companyInfoDTO.setAic162(DateUtil.compactStringToDate((new SysCal()).getPjym() + "01"));
/*     */     } else {
/* 378 */       companyInfoDTO.setAic162t(aic162);
/* 379 */       companyInfoDTO.setAic162(DateUtil.compactStringToDate(aic162 + "01"));
/*     */     } 
/*     */     
/* 382 */     companyInfoDTO.setAa(Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("73", (new SysCal()).getPjym())));
/* 383 */     if (companyInfoDTO.getAaz001().longValue() == 10102L) {
/* 384 */       companyInfoDTO.setAa(Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("732", (new SysCal()).getPjym())));
/*     */     }
/* 386 */     companyInfoDTO.setBb(Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("81", (new SysCal()).getPjym())));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 392 */     return companyInfoDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public StreetExportDTO StreetExport(StreetExportDTO dto) throws AppException {
/* 398 */     HBSession session = HBUtil.getHBSession();
/* 399 */     StringBuffer sb = new StringBuffer("from Ac01 a where a.aac001=:aac001");
/* 400 */     String hql = sb.toString();
/* 401 */     Query query = session.createQuery(hql);
/* 402 */     query.setLong("aac001", dto.getAac001().longValue());
/* 403 */     Ac01 ac01 = (Ac01)query.uniqueResult();
/* 404 */     if (ac01 == null) {
/* 405 */       throw new AppException("绯荤粺涓湭鎵惧埌璇ヤ汉鍛樼殑鐢熸椿鍦颁俊鎭紝璇蜂笌绠＄悊鍛樿仈绯伙紒");
/*     */     }
/* 407 */     dto.setAae147(ac01.getAae147());
/* 408 */     dto.setEab009(ac01.getEab009());
/* 409 */     dto.setEab030(ac01.getEab030());
/* 410 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\EnterbenefitregBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
