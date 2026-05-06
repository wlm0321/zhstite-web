/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab03;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterbenefitpatchInfoDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic09;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10Id;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic14;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class EnterbenefitpatchBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private AcceptConfirmDTO SaveDTO;
/*     */   private List<BenefitConfirmItemDTO> items;
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getItems() {
/*  45 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BenefitConfirmItemDTO> items) {
/*  49 */     this.items = items;
/*     */   }
/*     */   
/*     */   public AcceptConfirmDTO getSaveDTO() {
/*  53 */     return this.SaveDTO;
/*     */   }
/*     */   
/*     */   public void setSaveDTO(AcceptConfirmDTO saveDTO) {
/*  57 */     this.SaveDTO = saveDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<EnterbenefitpatchInfoDTO> loadBasicInfo(String aac001, String aaz001, String eab009, String aae008, Long aae002) throws AppException {
/*  63 */     SysCal syscal = new SysCal();
/*  64 */     List<EnterbenefitpatchInfoDTO> list = new ArrayList<EnterbenefitpatchInfoDTO>();
/*     */     
/*  66 */     HBSession sess = HBUtil.getHBSession();
/*  67 */     String hql = "from Ic14 a where a.aae002=" + aae002;
/*  68 */     if (aac001 != null && !aac001.equals("")) {
/*  69 */       hql = String.valueOf(hql) + " and a.aac001=" + aac001;
/*     */     }
/*  71 */     if (aaz001 != null && !aaz001.equals("")) {
/*  72 */       hql = String.valueOf(hql) + " and a.aaz001=" + aaz001;
/*     */     }
/*  74 */     if (eab009 != null && !eab009.equals("")) {
/*  75 */       hql = String.valueOf(hql) + " and a.eab009=" + eab009;
/*     */     }
/*  77 */     if (aae008 != null && !aae008.equals("")) {
/*  78 */       hql = String.valueOf(hql) + " and a.aae008=" + aae008;
/*     */     }
/*     */     
/*  81 */     Query query = sess.createQuery(hql);
/*  82 */     List<Ic14> ic14List = query.list();
/*     */     
/*  84 */     for (Ic14 ic14 : ic14List) {
/*     */       
/*  86 */       String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('10','11','13','16')";
/*  87 */       Query query_ac60 = sess.createQuery(hql_ac60);
/*  88 */       query_ac60.setLong("aac001", ic14.getAac001().longValue());
/*  89 */       List<Ac60> list_ac60 = query_ac60.list();
/*  90 */       if (!list_ac60.isEmpty()) {
/*     */         continue;
/*     */       }
/*     */       
/*  94 */       EnterbenefitpatchInfoDTO dto = new EnterbenefitpatchInfoDTO();
/*  95 */       BeanUtil.propertyCopy(ic14, dto);
/*  96 */       String hql_ac43 = "from Ac43 a where a.aac001=:aac001 and a.aae140='13' and a.aae078<>'0'";
/*  97 */       Query query_ac43 = sess.createQuery(hql_ac43);
/*  98 */       query_ac43.setLong("aac001", ic14.getAac001().longValue());
/*  99 */       List<Ac43> list_ac43 = query_ac43.list();
/* 100 */       if (list_ac43.isEmpty()) {
/* 101 */         dto.setFlag("鏈埌甯?);
/*     */       } else {
/* 103 */         dto.setFlag("宸插埌甯?);
/*     */       } 
/*     */       
/* 106 */       String hql_ac01 = "from Ac01 a where a.aac001=:aac001";
/* 107 */       Query query_ac01 = sess.createQuery(hql_ac01);
/* 108 */       query_ac01.setLong("aac001", ic14.getAac001().longValue());
/* 109 */       Ac01 ac01 = (Ac01)query_ac01.uniqueResult();
/* 110 */       dto.setAac003(ac01.getAac003());
/* 111 */       dto.setAac004(ac01.getAac004());
/* 112 */       dto.setAae135(ac01.getAae135());
/*     */       
/* 114 */       String hql_ab01 = "from Ab01 a where a.aaz001=:aaz001";
/* 115 */       Query query_ab01 = sess.createQuery(hql_ab01);
/* 116 */       query_ab01.setLong("aaz001", ic14.getAaz001().longValue());
/* 117 */       Ab01 ab01 = (Ab01)query_ab01.uniqueResult();
/* 118 */       dto.setAab001(ab01.getAab001());
/*     */ 
/*     */       
/* 121 */       int eae007 = DateUtil.addMonths((new Integer(ic14.getAic162())).intValue(), 1);
/*     */       
/* 123 */       int month = DateUtil.monthsBetween(eae007, syscal.getPjym().intValue()) + 1;
/* 124 */       if (month < 0) {
/* 125 */         month = 0;
/*     */       }
/*     */ 
/*     */       
/* 129 */       dto.setAa(Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("73", (new SysCal()).getPjym())));
/* 130 */       dto.setBb(Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("81", (new SysCal()).getPjym())));
/*     */ 
/*     */       
/* 133 */       dto.setEic009(Double.valueOf(dto.getAa().doubleValue() + dto.getBb().doubleValue()));
/*     */       
/* 135 */       dto.setEac062(new Long(month));
/*     */       
/* 137 */       Double eac063 = Double.valueOf(0.0D);
/* 138 */       Long now_time = (new SysCal()).getPyym();
/*     */ 
/*     */ 
/*     */       
/* 142 */       for (int kssj = eae007; kssj < now_time.intValue(); kssj = DateUtil.addMonths(kssj, 1)) {
/* 143 */         eac063 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("73", Long.valueOf(kssj)) + eac063.doubleValue());
/*     */       }
/*     */ 
/*     */       
/* 147 */       if (eae007 >= 201101) {
/* 148 */         eac063 = Double.valueOf(Arith.round(Arith.mul((new YearPolicyParaBS()).getYearPolicyPara("81", (new SysCal()).getPjym()), DateUtil.monthsBetween(eae007, now_time.intValue())), 2) + eac063.doubleValue());
/* 149 */       } else if (eae007 < 201101) {
/* 150 */         eac063 = Double.valueOf(Arith.mul((new YearPolicyParaBS()).getYearPolicyPara("81", (new SysCal()).getPjym()), DateUtil.monthsBetween(201101, now_time.intValue())) + eac063.doubleValue());
/*     */       } 
/*     */ 
/*     */       
/* 154 */       dto.setEac063(eac063);
/*     */       
/* 156 */       list.add(dto);
/*     */     } 
/*     */     
/* 159 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EnterbenefitpatchInfoDTO loadBasicInfo(Long aac001, Long aae002) throws AppException {
/* 166 */     SysCal syscal = new SysCal();
/*     */     
/* 168 */     HBSession sess = HBUtil.getHBSession();
/* 169 */     String hql = "from Ic14 a where a.aae002=" + aae002 + " and a.aac001=" + aac001;
/* 170 */     Query query = sess.createQuery(hql);
/* 171 */     Ic14 ic14 = (Ic14)query.uniqueResult();
/* 172 */     EnterbenefitpatchInfoDTO dto = new EnterbenefitpatchInfoDTO();
/* 173 */     CopyIgnoreProperty.copy(ic14, dto);
/*     */     
/* 175 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 181 */     HBSession sess = HBUtil.getHBSession();
/* 182 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003='13'";
/* 183 */     Query query = sess.createQuery(hql);
/* 184 */     query.setLong("aac001", this.SaveDTO.getAac001().longValue());
/* 185 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/* 186 */     if (ac60 == null) {
/* 187 */       ac60 = new Ac60();
/* 188 */       BeanUtil.propertyCopy(this.SaveDTO, ac60);
/* 189 */       Ac60Id id = new Ac60Id();
/* 190 */       id.setAac001(this.SaveDTO.getAac001());
/* 191 */       id.setEae003("13");
/* 192 */       ac60.setId(id);
/* 193 */       ac60.setAaz001(this.SaveDTO.getAae199());
/* 194 */       ac60.setAae116("0");
/*     */       
/* 196 */       sess.save(ac60);
/*     */     } else {
/* 198 */       BeanUtil.propertyCopy(this.SaveDTO, ac60);
/* 199 */       Ac60Id id = new Ac60Id();
/* 200 */       id.setAac001(this.SaveDTO.getAac001());
/* 201 */       id.setEae003("13");
/* 202 */       ac60.setId(id);
/* 203 */       ac60.setAaz001(this.SaveDTO.getAae199());
/* 204 */       ac60.setAae116("0");
/*     */       
/* 206 */       sess.update(ac60);
/*     */     } 
/*     */     
/* 209 */     hql = "from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='13'";
/* 210 */     query = sess.createQuery(hql);
/* 211 */     query.setLong("aac001", this.SaveDTO.getAac001().longValue());
/* 212 */     Ic10 ic10 = (Ic10)query.uniqueResult();
/* 213 */     if (ic10 == null) {
/* 214 */       ic10 = new Ic10();
/* 215 */       BeanUtil.propertyCopy(this.SaveDTO, ic10);
/* 216 */       Ic10Id ic10id = new Ic10Id();
/* 217 */       ic10id.setAac001(this.SaveDTO.getAac001());
/* 218 */       ic10id.setAae140(this.SaveDTO.getAae140());
/* 219 */       ic10.setEic022(new Long(0L));
/* 220 */       ic10.setId(ic10id);
/* 221 */       ic10.setEkc008(new Double(0.0D));
/* 222 */       sess.save(ic10);
/*     */     } else {
/* 224 */       BeanUtil.propertyCopy(this.SaveDTO, ic10);
/* 225 */       Ic10Id ic10id = new Ic10Id();
/* 226 */       ic10id.setAac001(this.SaveDTO.getAac001());
/* 227 */       ic10id.setAae140(this.SaveDTO.getAae140());
/* 228 */       ic10.setId(ic10id);
/* 229 */       ic10.setEic022(new Long(0L));
/* 230 */       ic10.setEkc008(new Double(0.0D));
/* 231 */       sess.update(ic10);
/*     */     } 
/*     */ 
/*     */     
/* 235 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='13')";
/* 236 */     query = sess.createQuery(hql);
/* 237 */     query.setLong("aac001", this.SaveDTO.getAac001().longValue());
/* 238 */     List<Ac61> list = query.list();
/* 239 */     if (list != null && !list.isEmpty()) {
/* 240 */       for (Ac61 a : list) {
/* 241 */         sess.delete(a);
/*     */       }
/*     */     }
/* 244 */     sess.flush();
/*     */     
/* 246 */     for (BenefitConfirmItemDTO dto : this.items) {
/* 247 */       Ac61 ac61 = new Ac61();
/* 248 */       ac61.setAaz179(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179"))));
/* 249 */       ac61.setAac001(this.SaveDTO.getAac001());
/* 250 */       ac61.setAaa036(dto.getAaa036());
/* 251 */       ac61.setAae019(dto.getAae019());
/* 252 */       ac61.setAae041(this.SaveDTO.getEae007());
/* 253 */       sess.save(ac61);
/*     */     } 
/*     */ 
/*     */     
/* 257 */     BankAccountInfoBS.setTreatmentIsRetire(this.SaveDTO.getAaz159(), this.SaveDTO.getAaz308());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 264 */     HBSession sess = HBUtil.getHBSession();
/* 265 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, aaz308);
/* 266 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 267 */     this.SaveDTO = new AcceptConfirmDTO();
/* 268 */     BeanUtil.propertyCopy(ic09, this.SaveDTO);
/* 269 */     BeanUtil.propertyCopy(ac72, this.SaveDTO);
/*     */     
/* 271 */     String hql = "from Ac73 ac where ac.id.aaz308=:aaz308";
/* 272 */     Query query = sess.createQuery(hql);
/* 273 */     query.setLong("aaz308", aaz308.longValue());
/* 274 */     List<Ac73> list = query.list();
/* 275 */     this.items = new ArrayList<BenefitConfirmItemDTO>();
/* 276 */     for (Ac73 a : list) {
/* 277 */       BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/* 278 */       dto.setAaz308(a.getId().getAaz308());
/* 279 */       dto.setAaa036(a.getId().getAaa036());
/* 280 */       dto.setAae019(a.getAae019());
/* 281 */       this.items.add(dto);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 288 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 290 */     Query ab03Query = session.createQuery("from Ab03 t where t.aaz001=:aaz001 and t.aaz312='AAA111'");
/* 291 */     ab03Query.setLong("aaz001", this.SaveDTO.getAae199().longValue());
/* 292 */     Ab03 ab03 = (Ab03)ab03Query.uniqueResult();
/*     */     
/* 294 */     if (ab03 == null) {
/* 295 */       ab03 = new Ab03();
/* 296 */       ab03.setEab017(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAB017"))));
/* 297 */       ab03.setAaz001(this.SaveDTO.getAae199());
/* 298 */       ab03.setAaz312("AAA111");
/*     */       
/* 300 */       String username = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 301 */       if (username.equals("13800079") || username.equals("13800081") || username.equals("dingl")) {
/* 302 */         ab03.setAaz313("0");
/* 303 */       } else if (username.equals("13800077") || username.equals("13800080")) {
/* 304 */         ab03.setAaz313("1");
/*     */       } else {
/* 306 */         ab03.setAaz313("2");
/*     */       } 
/* 308 */       session.save(ab03);
/*     */     } 
/*     */     
/* 311 */     Ic09 ic09 = new Ic09();
/* 312 */     BeanUtil.propertyCopy(this.SaveDTO, ic09);
/* 313 */     session.save(ic09);
/*     */     
/* 315 */     Ac72 ac72 = new Ac72();
/* 316 */     BeanUtil.propertyCopy(this.SaveDTO, ac72);
/* 317 */     session.save(ac72);
/*     */     
/* 319 */     for (int i = 0; i < this.items.size(); i++) {
/* 320 */       BenefitConfirmItemDTO dto = this.items.get(i);
/* 321 */       Ac73Id id = new Ac73Id();
/* 322 */       id.setAaz308(dto.getAaz308());
/* 323 */       id.setAaa036(dto.getAaa036());
/* 324 */       Ac73 ac73 = new Ac73();
/* 325 */       ac73.setId(id);
/* 326 */       if (dto.getAae019().doubleValue() != 0.0D) {
/* 327 */         ac73.setAae019(dto.getAae019());
/* 328 */         session.save(ac73);
/*     */       } 
/*     */     } 
/*     */     
/* 332 */     session.flush();
/* 333 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\EnterbenefitpatchBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
