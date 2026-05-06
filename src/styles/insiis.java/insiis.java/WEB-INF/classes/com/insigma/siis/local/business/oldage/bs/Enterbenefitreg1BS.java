/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab03;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.AlertRetireEbentBS;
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
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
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
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class Enterbenefitreg1BS extends BSSupport implements IEvent {
/*     */   private AcceptConfirmDTO enterbenefitregSaveDTO;
/*     */   private List<BenefitConfirmItemDTO> items;
/*     */   
/*     */   public AcceptConfirmDTO getEnterbenefitregSaveDTO() {
/*  43 */     return this.enterbenefitregSaveDTO;
/*     */   }
/*     */   
/*     */   public void setEnterbenefitregSaveDTO(AcceptConfirmDTO enterbenefitregSaveDTO) {
/*  47 */     this.enterbenefitregSaveDTO = enterbenefitregSaveDTO;
/*     */   }
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getItems() {
/*  51 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BenefitConfirmItemDTO> items) {
/*  55 */     this.items = items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EnterbenefitregDTO calculateBenefit1(EnterbenefitregDTO enterbenefitregDTO) throws AppException {
/*  64 */     SysCal syscal = new SysCal();
/*  65 */     int month = DateUtil.monthsBetween(enterbenefitregDTO.getEae007()
/*  66 */         .intValue(), syscal.getPjym().intValue()) + 1;
/*  67 */     if (month < 0) {
/*  68 */       month = 0;
/*     */     }
/*     */ 
/*     */     
/*  72 */     enterbenefitregDTO.setEac062(new Long(month));
/*     */ 
/*     */     
/*  75 */     enterbenefitregDTO.setEac063(Double.valueOf(Arith.round(Arith.mul(enterbenefitregDTO.getEic009().doubleValue(), month), 2)));
/*     */     
/*  77 */     return enterbenefitregDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/*  87 */     HBSession sess = HBUtil.getHBSession();
/*  88 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003='16'";
/*  89 */     Query query = sess.createQuery(hql);
/*  90 */     query.setLong("aac001", this.enterbenefitregSaveDTO.getAac001().longValue());
/*  91 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/*  92 */     if (ac60 == null) {
/*  93 */       ac60 = new Ac60();
/*  94 */       BeanUtil.propertyCopy(this.enterbenefitregSaveDTO, ac60);
/*  95 */       Ac60Id id = new Ac60Id();
/*  96 */       id.setAac001(this.enterbenefitregSaveDTO.getAac001());
/*  97 */       id.setEae003("16");
/*  98 */       ac60.setId(id);
/*  99 */       ac60.setAaz001(this.enterbenefitregSaveDTO.getAae199());
/* 100 */       ac60.setAae116("0");
/*     */       
/* 102 */       sess.save(ac60);
/*     */     } else {
/* 104 */       BeanUtil.propertyCopy(this.enterbenefitregSaveDTO, ac60);
/* 105 */       Ac60Id id = new Ac60Id();
/* 106 */       id.setAac001(this.enterbenefitregSaveDTO.getAac001());
/* 107 */       id.setEae003("16");
/* 108 */       ac60.setId(id);
/* 109 */       ac60.setAaz001(this.enterbenefitregSaveDTO.getAae199());
/* 110 */       ac60.setAae116("0");
/*     */       
/* 112 */       sess.update(ac60);
/*     */     } 
/*     */     
/* 115 */     hql = "from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='16'";
/* 116 */     query = sess.createQuery(hql);
/* 117 */     query.setLong("aac001", this.enterbenefitregSaveDTO.getAac001().longValue());
/* 118 */     Ic10 ic10 = (Ic10)query.uniqueResult();
/* 119 */     if (ic10 == null) {
/* 120 */       ic10 = new Ic10();
/* 121 */       BeanUtil.propertyCopy(this.enterbenefitregSaveDTO, ic10);
/* 122 */       Ic10Id ic10id = new Ic10Id();
/* 123 */       ic10id.setAac001(this.enterbenefitregSaveDTO.getAac001());
/* 124 */       ic10id.setAae140(this.enterbenefitregSaveDTO.getAae140());
/* 125 */       ic10.setEic022(new Long(0L));
/* 126 */       ic10.setId(ic10id);
/* 127 */       ic10.setEkc008(new Double(0.0D));
/* 128 */       sess.save(ic10);
/*     */     } else {
/* 130 */       BeanUtil.propertyCopy(this.enterbenefitregSaveDTO, ic10);
/* 131 */       Ic10Id ic10id = new Ic10Id();
/* 132 */       ic10id.setAac001(this.enterbenefitregSaveDTO.getAac001());
/* 133 */       ic10id.setAae140(this.enterbenefitregSaveDTO.getAae140());
/* 134 */       ic10.setId(ic10id);
/* 135 */       ic10.setEic022(new Long(0L));
/* 136 */       ic10.setEkc008(new Double(0.0D));
/* 137 */       sess.update(ic10);
/*     */     } 
/*     */ 
/*     */     
/* 141 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='16')";
/* 142 */     query = sess.createQuery(hql);
/* 143 */     query.setLong("aac001", this.enterbenefitregSaveDTO.getAac001().longValue());
/* 144 */     List<Ac61> list = query.list();
/* 145 */     if (list != null && !list.isEmpty()) {
/* 146 */       for (Ac61 a : list) {
/* 147 */         sess.delete(a);
/*     */       }
/*     */     }
/* 150 */     sess.flush();
/*     */     
/* 152 */     for (BenefitConfirmItemDTO dto : this.items) {
/* 153 */       Ac61 ac61 = new Ac61();
/* 154 */       ac61.setAaz179(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179"))));
/* 155 */       ac61.setAac001(this.enterbenefitregSaveDTO.getAac001());
/* 156 */       ac61.setAaa036(dto.getAaa036());
/* 157 */       ac61.setAae019(dto.getAae019());
/* 158 */       ac61.setAae041(this.enterbenefitregSaveDTO.getEae007());
/* 159 */       sess.save(ac61);
/*     */     } 
/*     */ 
/*     */     
/* 163 */     BankAccountInfoBS.setTreatmentIsRetire(this.enterbenefitregSaveDTO.getAaz159(), this.enterbenefitregSaveDTO.getAaz308());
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
/* 174 */     HBSession sess = HBUtil.getHBSession();
/* 175 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, aaz308);
/* 176 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 177 */     this.enterbenefitregSaveDTO = new AcceptConfirmDTO();
/* 178 */     BeanUtil.propertyCopy(ic09, this.enterbenefitregSaveDTO);
/* 179 */     BeanUtil.propertyCopy(ac72, this.enterbenefitregSaveDTO);
/*     */     
/* 181 */     String hql = "from Ac73 ac where ac.id.aaz308=:aaz308";
/* 182 */     Query query = sess.createQuery(hql);
/* 183 */     query.setLong("aaz308", aaz308.longValue());
/* 184 */     List<Ac73> list = query.list();
/* 185 */     this.items = new ArrayList<BenefitConfirmItemDTO>();
/* 186 */     for (Ac73 a : list) {
/* 187 */       BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/* 188 */       dto.setAaz308(a.getId().getAaz308());
/* 189 */       dto.setAaa036(a.getId().getAaa036());
/* 190 */       dto.setAae019(a.getAae019());
/* 191 */       this.items.add(dto);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 198 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 200 */     Query ab03Query = sess.createQuery("from Ab03 t where t.aaz001=:aaz001 and t.aaz312='AAA111'");
/* 201 */     ab03Query.setLong("aaz001", this.enterbenefitregSaveDTO.getAae199().longValue());
/* 202 */     Ab03 ab03 = (Ab03)ab03Query.uniqueResult();
/*     */     
/* 204 */     if (ab03 == null) {
/* 205 */       ab03 = new Ab03();
/* 206 */       ab03.setEab017(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAB017"))));
/* 207 */       ab03.setAaz001(this.enterbenefitregSaveDTO.getAae199());
/* 208 */       ab03.setAaz312("AAA111");
/*     */       
/* 210 */       String username = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 211 */       if (username.equals("13800079") || username.equals("13800081") || username.equals("dingl")) {
/* 212 */         ab03.setAaz313("0");
/* 213 */       } else if (username.equals("13800077") || username.equals("13800080")) {
/* 214 */         ab03.setAaz313("1");
/*     */       } else {
/* 216 */         ab03.setAaz313("2");
/*     */       } 
/* 218 */       sess.save(ab03);
/*     */     } 
/*     */     
/* 221 */     Ic09 ic09 = new Ic09();
/* 222 */     BeanUtil.propertyCopy(this.enterbenefitregSaveDTO, ic09);
/* 223 */     sess.save(ic09);
/*     */     
/* 225 */     Ac72 ac72 = new Ac72();
/* 226 */     BeanUtil.propertyCopy(this.enterbenefitregSaveDTO, ac72);
/* 227 */     sess.save(ac72);
/*     */     
/* 229 */     for (int i = 0; i < this.items.size(); i++) {
/* 230 */       BenefitConfirmItemDTO dto = this.items.get(i);
/*     */       
/* 232 */       Ac73Id id = new Ac73Id();
/* 233 */       id.setAaz308(dto.getAaz308());
/* 234 */       id.setAaa036(dto.getAaa036());
/* 235 */       Ac73 ac73 = new Ac73();
/* 236 */       ac73.setId(id);
/* 237 */       if (dto.getAae019().doubleValue() != 0.0D) {
/* 238 */         ac73.setAae019(dto.getAae019());
/* 239 */         sess.save(ac73);
/*     */       } 
/*     */     } 
/* 242 */     sess.flush();
/* 243 */     return null;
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
/*     */   public void checkIsNotAudit1(Long aac001) throws AppException {
/* 257 */     HBSession session = HBUtil.getHBSession();
/* 258 */     String hql = "from Ic09 a where a.aac001=:aac001 and a.aae140='16'";
/* 259 */     Query query = session.createQuery(hql);
/* 260 */     query.setLong("aac001", aac001.longValue());
/* 261 */     List<Ic09> list = query.list();
/*     */     
/* 263 */     if (list.size() > 0) {
/* 264 */       throw new AppException("璇ヤ汉鍛樺凡缁忓姙鐞嗗啘濠氱煡闈掔敓娲诲吇鑰佷繚闅滈噾鐧昏,浣嗘湭瀹℃牳锛?);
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
/*     */   public CompanyInfoDTO findCompanyCode1(CompanyInfoDTO dto) throws AppException {
/* 278 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 280 */     String hql = "from Ab01 a where a.aaz001=:aaz001";
/* 281 */     Query query = session.createQuery(hql);
/* 282 */     query.setLong("aaz001", dto.getAaz001().longValue());
/* 283 */     Ab01 ab01 = (Ab01)query.uniqueResult();
/* 284 */     if (ab01 == null) {
/* 285 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*     */     }
/* 287 */     dto.setAab001(ab01.getAab001());
/*     */     
/* 289 */     hql = "from Ae10 a where a.aaz001=:aaz001";
/* 290 */     query = session.createQuery(hql);
/* 291 */     query.setLong("aaz001", dto.getAaz001().longValue());
/* 292 */     Ae10 ae10 = (Ae10)query.uniqueResult();
/* 293 */     if (ae10 == null) {
/* 294 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*     */     }
/* 296 */     dto.setAab004(ae10.getAab004());
/*     */     
/* 298 */     Long aic162 = (new AlertRetireEbentBS()).getTueiXTime(dto.getAac001());
/*     */     
/* 300 */     if (aic162 == null) {
/* 301 */       dto.setAic162t((new SysCal()).getPjym());
/* 302 */       dto.setAic162(DateUtil.compactStringToDate((new SysCal()).getPjym() + "01"));
/*     */     } else {
/* 304 */       dto.setAic162t(aic162);
/* 305 */       dto.setAic162(DateUtil.compactStringToDate(aic162 + "01"));
/*     */     } 
/*     */     
/* 308 */     dto.setEic009(Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("79", (new SysCal()).getPjym())));
/*     */     
/* 310 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public StreetExportDTO StreetExport1(StreetExportDTO dto) throws AppException {
/* 315 */     HBSession session = HBUtil.getHBSession();
/* 316 */     StringBuffer sb = new StringBuffer("from Ac01 a where a.aac001=:aac001");
/* 317 */     String hql = sb.toString();
/* 318 */     Query query = session.createQuery(hql);
/* 319 */     query.setLong("aac001", dto.getAac001().longValue());
/* 320 */     Ac01 ac01 = (Ac01)query.uniqueResult();
/* 321 */     if (ac01 == null) {
/* 322 */       throw new AppException("绯荤粺涓湭鎵惧埌璇ヤ汉鍛樼殑鐢熸椿鍦颁俊鎭紝璇蜂笌绠＄悊鍛樿仈绯伙紒");
/*     */     }
/* 324 */     dto.setAae147(ac01.getAae147());
/* 325 */     dto.setEab009(ac01.getEab009());
/* 326 */     dto.setEab030(ac01.getEab030());
/* 327 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\Enterbenefitreg1BS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
