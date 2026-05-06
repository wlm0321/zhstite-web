/*     */ package WEB.com.insigma.siis.local.business.ruralmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitConfirmSaveDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.RuralAccountDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.RuralPublicBS;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Acn1;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Icn3;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Icn4;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Icn4Id;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Icn5;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Icn5Id;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.ListDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitConfirmBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private BenefitConfirmSaveDTO benefitConfirmSaveDTO;
/*     */   private List<BenefitConfirmItemDTO> items;
/*     */   private List<ListDTO> list1;
/*     */   
/*     */   public BenefitConfirmSaveDTO getBenefitConfirmSaveDTO() {
/*  48 */     return this.benefitConfirmSaveDTO;
/*     */   }
/*     */   
/*     */   public void setBenefitConfirmSaveDTO(BenefitConfirmSaveDTO benefitConfirmSaveDTO) {
/*  52 */     this.benefitConfirmSaveDTO = benefitConfirmSaveDTO;
/*     */   }
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getItems() {
/*  56 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BenefitConfirmItemDTO> items) {
/*  60 */     this.items = items;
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
/*     */   public BenefitConfirmDTO calculateBenefit(BenefitConfirmDTO benefitConfirmDTO) throws AppException {
/*  74 */     Long eac038 = new Long(DateUtil.getYM(benefitConfirmDTO.getAic162()).intValue());
/*     */ 
/*     */     
/*  77 */     RuralAccountDTO ruralAccountDTO = RuralPublicBS.calculateNbAccountPri(benefitConfirmDTO.getAac001(), eac038, "70");
/*     */ 
/*     */     
/*  80 */     benefitConfirmDTO.setEic009(ruralAccountDTO.getEic009());
/*  81 */     benefitConfirmDTO.setItem(ruralAccountDTO.getItem());
/*     */ 
/*     */     
/*  84 */     SysCal syscal = new SysCal();
/*  85 */     int month = DateUtil.monthsBetween(benefitConfirmDTO.getEae007().intValue(), syscal.getPyym().intValue());
/*     */     
/*  87 */     if (!benefitConfirmDTO.getEae007s().equals("0") && 
/*  88 */       benefitConfirmDTO.getEae007s().longValue() <= 201001L)
/*     */     {
/*     */       
/*  91 */       if (benefitConfirmDTO.getAac006().longValue() / 100L + 6000L <= DateUtil.addMonths(benefitConfirmDTO.getEae007s().intValue(), -1))
/*     */       {
/*  93 */         if (benefitConfirmDTO.getAac006().longValue() / 100L + 6000L <= DateUtil.addMonths(benefitConfirmDTO.getEae007s().intValue(), -1)) {
/*  94 */           month = DateUtil.monthsBetween(benefitConfirmDTO.getEae007().intValue(), benefitConfirmDTO.getEae007s().intValue()) + 
/*  95 */             DateUtil.monthsBetween(201001, syscal.getPyym().intValue());
/*  96 */           benefitConfirmDTO.setFlag("1");
/*     */         } 
/*     */       }
/*     */     }
/*     */     
/* 101 */     benefitConfirmDTO.setEac062(new Long(month));
/*     */ 
/*     */     
/* 104 */     benefitConfirmDTO.setEac063(Double.valueOf(Arith.round(Arith.mul(benefitConfirmDTO.getEic009().doubleValue(), month), 2)));
/*     */     
/* 106 */     return benefitConfirmDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 112 */     HBSession sess = HBUtil.getHBSession();
/* 113 */     Icn3 icn3 = new Icn3();
/* 114 */     BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, icn3);
/* 115 */     sess.save(icn3);
/*     */     
/* 117 */     Ac72 ac72 = new Ac72();
/* 118 */     BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ac72);
/* 119 */     sess.save(ac72);
/*     */     
/* 121 */     for (int i = 0; i < this.items.size(); i++) {
/* 122 */       BenefitConfirmItemDTO dto = this.items.get(i);
/*     */       
/* 124 */       Ac73Id id = new Ac73Id();
/* 125 */       id.setAaz308(dto.getAaz308());
/* 126 */       id.setAaa036(dto.getAaa036());
/* 127 */       Ac73 ac73 = new Ac73();
/* 128 */       ac73.setId(id);
/* 129 */       if (dto.getAae019().doubleValue() != 0.0D) {
/* 130 */         ac73.setAae019(dto.getAae019());
/* 131 */         sess.save(ac73);
/*     */       } 
/*     */     } 
/* 134 */     for (int j = 0; j < this.list1.size(); j++) {
/* 135 */       ListDTO dto = this.list1.get(j);
/* 136 */       Icn5 icn5 = new Icn5();
/* 137 */       Icn5Id icn5id = new Icn5Id();
/* 138 */       BeanUtil.propertyCopy(dto, icn5id);
/* 139 */       icn5.setId(icn5id);
/* 140 */       sess.save(icn5);
/*     */     } 
/* 142 */     sess.flush();
/*     */     
/* 144 */     return null;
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
/* 158 */     HBSession sess = HBUtil.getHBSession();
/* 159 */     Icn3 icn3 = (Icn3)sess.load(Icn3.class, aaz308);
/* 160 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 161 */     this.benefitConfirmSaveDTO = new BenefitConfirmSaveDTO();
/* 162 */     BeanUtil.propertyCopy(icn3, this.benefitConfirmSaveDTO);
/* 163 */     BeanUtil.propertyCopy(ac72, this.benefitConfirmSaveDTO);
/*     */     
/* 165 */     String hql = "from Ac73 ac where ac.id.aaz308=:aaz308";
/* 166 */     Query query = sess.createQuery(hql);
/* 167 */     query.setLong("aaz308", aaz308.longValue());
/* 168 */     List<Ac73> list = query.list();
/* 169 */     this.items = new ArrayList<BenefitConfirmItemDTO>();
/* 170 */     for (Ac73 a : list) {
/* 171 */       BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/* 172 */       dto.setAaz308(a.getId().getAaz308());
/* 173 */       dto.setAaa036(a.getId().getAaa036());
/* 174 */       dto.setAae019(a.getAae019());
/* 175 */       this.items.add(dto);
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
/*     */   public void audit() throws AppException {
/* 189 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 191 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003='14'";
/* 192 */     Query query = sess.createQuery(hql);
/* 193 */     query.setLong("aac001", this.benefitConfirmSaveDTO.getAac001().longValue());
/* 194 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/* 195 */     if (ac60 == null) {
/* 196 */       ac60 = new Ac60();
/* 197 */       BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ac60);
/* 198 */       Ac60Id id = new Ac60Id();
/* 199 */       id.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 200 */       id.setEae003("14");
/* 201 */       ac60.setId(id);
/* 202 */       ac60.setAaz001(this.benefitConfirmSaveDTO.getAae199());
/* 203 */       ac60.setAae116("0");
/*     */       
/* 205 */       sess.save(ac60);
/*     */     } else {
/* 207 */       BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, ac60);
/* 208 */       Ac60Id id = new Ac60Id();
/* 209 */       id.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 210 */       id.setEae003("14");
/* 211 */       ac60.setId(id);
/* 212 */       ac60.setAaz001(this.benefitConfirmSaveDTO.getAae199());
/* 213 */       ac60.setAae116("0");
/*     */       
/* 215 */       sess.update(ac60);
/*     */     } 
/*     */     
/* 218 */     hql = "from Icn4 a where a.id.aac001=:aac001 and a.id.aae140='14'";
/* 219 */     query = sess.createQuery(hql);
/* 220 */     query.setLong("aac001", this.benefitConfirmSaveDTO.getAac001().longValue());
/* 221 */     Icn4 icn4 = (Icn4)query.uniqueResult();
/* 222 */     if (icn4 == null) {
/* 223 */       icn4 = new Icn4();
/* 224 */       BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, icn4);
/* 225 */       Icn4Id icn4id = new Icn4Id();
/* 226 */       icn4id.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 227 */       icn4id.setAae140(this.benefitConfirmSaveDTO.getAae140());
/* 228 */       icn4.setId(icn4id);
/* 229 */       sess.save(icn4);
/*     */     } else {
/* 231 */       BeanUtil.propertyCopy(this.benefitConfirmSaveDTO, icn4);
/* 232 */       Icn4Id icn4id = new Icn4Id();
/* 233 */       icn4id.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 234 */       icn4id.setAae140(this.benefitConfirmSaveDTO.getAae140());
/* 235 */       icn4.setId(icn4id);
/*     */       
/* 237 */       sess.update(icn4);
/*     */     } 
/*     */ 
/*     */     
/* 241 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='14')";
/* 242 */     query = sess.createQuery(hql);
/* 243 */     query.setLong("aac001", this.benefitConfirmSaveDTO.getAac001().longValue());
/* 244 */     List<Ac61> list = query.list();
/* 245 */     if (list != null && !list.isEmpty()) {
/* 246 */       for (Ac61 a : list) {
/* 247 */         sess.delete(a);
/*     */       }
/*     */     }
/* 250 */     sess.flush();
/*     */     
/* 252 */     for (BenefitConfirmItemDTO dto : this.items) {
/* 253 */       Ac61 ac61 = new Ac61();
/* 254 */       ac61.setAaz179(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179"))));
/* 255 */       ac61.setAac001(this.benefitConfirmSaveDTO.getAac001());
/* 256 */       ac61.setAaa036(dto.getAaa036());
/* 257 */       ac61.setAae019(dto.getAae019());
/* 258 */       ac61.setAae041(this.benefitConfirmSaveDTO.getEae007());
/* 259 */       sess.save(ac61);
/*     */     } 
/*     */ 
/*     */     
/* 263 */     ArchivesCommonBS.setTreatmentIsRetire(this.benefitConfirmSaveDTO.getAaz159());
/*     */   }
/*     */ 
/*     */   
/*     */   public BenefitConfirmDTO foundmessage(Long aac001) throws AppException {
/* 268 */     BenefitConfirmDTO dto = new BenefitConfirmDTO();
/* 269 */     HBSession sess = HBUtil.getHBSession();
/* 270 */     String hql = "from Ac01 a where a.aac001=:aac001";
/* 271 */     Query query = sess.createQuery(hql);
/* 272 */     query.setLong("aac001", aac001.longValue());
/* 273 */     Ac01 ac01 = (Ac01)query.uniqueResult();
/* 274 */     BeanUtil.propertyCopy(ac01, dto);
/* 275 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkIsRetire(Long aac001) throws AppException {
/* 286 */     HBSession session = HBUtil.getHBSession();
/* 287 */     String hql = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('10','11','16') and a.aae116<>'2' ";
/* 288 */     Query query = session.createQuery(hql);
/* 289 */     query.setLong("aac001", aac001.longValue());
/* 290 */     List<Ac60> list = query.list();
/* 291 */     if (list.size() > 0) {
/* 292 */       throw new AppException("璇ヤ汉鍛樺凡缁忎韩鍙楀吇鑰佸緟閬囷紝涓嶈兘鍐嶄韩鍙楀啘淇濆緟閬囷紒");
/*     */     }
/*     */   }
/*     */   
/*     */   public List<ListDTO> getList1() {
/* 297 */     return this.list1;
/*     */   }
/*     */   
/*     */   public void setList1(List<ListDTO> list1) {
/* 301 */     this.list1 = list1;
/*     */   }
/*     */   
/*     */   public Long findac60(Long aac001) throws AppException {
/* 305 */     Long eae007s = null;
/* 306 */     HBSession session = HBUtil.getHBSession();
/* 307 */     String hql = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('12') and a.aae116<>'2' ";
/* 308 */     Query query = session.createQuery(hql);
/* 309 */     query.setLong("aac001", aac001.longValue());
/* 310 */     List<Ac60> list = query.list();
/* 311 */     if (list.size() > 0) {
/* 312 */       eae007s = ((Ac60)list.get(0)).getEae007();
/*     */     }
/* 314 */     return eae007s;
/*     */   }
/*     */   
/*     */   public KeyAndValueDTO<String, String> findbank(Long aac001) throws AppException {
/* 318 */     Long eae007s = null;
/* 319 */     HBSession session = HBUtil.getHBSession();
/* 320 */     String hql = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('12') and a.aae116<>'2' ";
/* 321 */     Query query = session.createQuery(hql);
/* 322 */     query.setLong("aac001", aac001.longValue());
/* 323 */     List<Ac60> list = query.list();
/* 324 */     KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/* 325 */     if (list.size() == 1) {
/* 326 */       dto.setKey(((Ac60)list.get(0)).getAae008());
/* 327 */       dto.setValue(((Ac60)list.get(0)).getAae010());
/*     */     } 
/* 329 */     return dto;
/*     */   }
/*     */   
/*     */   public String findEnc110(Long aac001) throws AppException {
/* 333 */     String enc110 = "";
/* 334 */     HBSession session = HBUtil.getHBSession();
/* 335 */     String hql = "from Acn1 a where a.aac001=:aac001 order by a.aaz223 desc ";
/* 336 */     Query query = session.createQuery(hql);
/* 337 */     query.setLong("aac001", aac001.longValue());
/* 338 */     List<Acn1> list = query.list();
/* 339 */     if (list.size() >= 1) {
/* 340 */       enc110 = ((Acn1)list.get(0)).getEnc110();
/*     */     }
/* 342 */     return enc110;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmgmt\bs\BenefitConfirmBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
