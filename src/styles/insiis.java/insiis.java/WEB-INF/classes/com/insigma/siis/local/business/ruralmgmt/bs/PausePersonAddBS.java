/*     */ package WEB.com.insigma.siis.local.business.ruralmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac83;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd7;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd8;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryRegEventBS;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.PausePersonAddSaveDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Acn1;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Icn4;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Icn4Id;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Icna;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class PausePersonAddBS extends BSSupport implements IEvent {
/*     */   PausePersonAddSaveDTO savedto;
/*     */   
/*     */   public PausePersonAddSaveDTO getSavedto() {
/*  36 */     return this.savedto;
/*     */   }
/*     */   
/*     */   public void setSavedto(PausePersonAddSaveDTO savedto) {
/*  40 */     this.savedto = savedto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitConfirmDTO basicVerify(Long aac001) throws AppException {
/*  54 */     BenefitConfirmDTO dto = new BenefitConfirmDTO();
/*     */     
/*  56 */     HBSession session = HBUtil.getHBSession();
/*  57 */     String hql = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('12') ";
/*  58 */     Query query = session.createQuery(hql);
/*  59 */     query.setLong("aac001", aac001.longValue());
/*  60 */     List<Ac60> list = query.list();
/*  61 */     if (list.size() > 0) {
/*  62 */       CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/*  63 */       companyInfoDTO.setAaz001(((Ac60)list.get(0)).getAaz001());
/*  64 */       InjuryRegEventBS injuryRegEventBS = new InjuryRegEventBS();
/*  65 */       companyInfoDTO = injuryRegEventBS.findCompanyCode(companyInfoDTO);
/*  66 */       dto.setAab001(companyInfoDTO.getAab001());
/*  67 */       dto.setAab004(companyInfoDTO.getAab004());
/*  68 */       dto.setAaz001(((Ac60)list.get(0)).getAaz001());
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  75 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  83 */     Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159").toString());
/*  84 */     Long aaz157 = Long.valueOf(HBUtil.getSequence("SQ_AAZ157").toString());
/*     */     
/*  86 */     this.savedto.setAaz159(aaz159);
/*     */     
/*  88 */     HBSession sess = HBUtil.getHBSession();
/*  89 */     Acd7 acd7 = new Acd7();
/*  90 */     BeanUtil.propertyCopy(this.savedto, acd7);
/*  91 */     SysCal syscal = new SysCal();
/*  92 */     acd7.setEac061(syscal.getPyym());
/*  93 */     acd7.setEac060("900202");
/*  94 */     acd7.setEac059("9002");
/*  95 */     acd7.setEae003("14");
/*  96 */     acd7.setAae013("鏆傚仠浜哄憳鏂板");
/*  97 */     acd7.setAaz159(aaz159);
/*  98 */     sess.save(acd7);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 104 */     String hql = "from Ac02 ac where ac.aac001=:aac001 and ac.aae140='14'";
/* 105 */     Query query = sess.createQuery(hql);
/* 106 */     query.setLong("aac001", this.savedto.getAac001().longValue());
/* 107 */     Ac02 ac02_14 = (Ac02)query.uniqueResult();
/*     */     
/* 109 */     String hql1 = "from Ac20 ac where ac.aac001=:aac001 and ac.aae140='14'";
/* 110 */     Query query1 = sess.createQuery(hql1);
/* 111 */     query1.setLong("aac001", this.savedto.getAac001().longValue());
/* 112 */     Ac20 ac20_14 = (Ac20)query1.uniqueResult();
/*     */     
/* 114 */     if (ac02_14 == null && ac20_14 == null) {
/* 115 */       Ac02 ac02 = new Ac02();
/*     */       
/* 117 */       ac02.setAaz159(aaz159);
/* 118 */       ac02.setAaz308(Long.valueOf(0L));
/* 119 */       ac02.setEaz132("1");
/* 120 */       ac02.setAaa027("330400");
/* 121 */       ac02.setAac001(this.savedto.getAac001());
/* 122 */       ac02.setAae140("14");
/* 123 */       ac02.setAae030(syscal.getOpym());
/* 124 */       ac02.setAic001(Long.valueOf(0L));
/* 125 */       ac02.setAac033(syscal.getOpym());
/* 126 */       ac02.setAae206(syscal.getOpym());
/* 127 */       ac02.setEac070("2");
/* 128 */       ac02.setAac008("1");
/* 129 */       ac02.setAab050(syscal.getOpym());
/* 130 */       ac02.setAae011("linf");
/* 131 */       ac02.setAae036(HBUtil.getSysdate());
/* 132 */       ac02.setEac086("1");
/* 133 */       ac02.setAae002(syscal.getOpym());
/* 134 */       sess.save(ac02);
/*     */ 
/*     */       
/* 137 */       Ac20 ac20 = new Ac20();
/* 138 */       ac20.setAaz159(aaz159);
/* 139 */       ac20.setAaz308(Long.valueOf(0L));
/* 140 */       ac20.setEaz132("1");
/* 141 */       ac20.setAaa027("330400");
/* 142 */       ac20.setAaz001(this.savedto.getAaz001());
/* 143 */       ac20.setAac001(this.savedto.getAac001());
/* 144 */       ac20.setAae140("14");
/* 145 */       ac20.setEac066("70");
/* 146 */       ac20.setAac013("");
/* 147 */       ac20.setAaz289(Long.valueOf("0"));
/* 148 */       ac20.setAab033("1");
/* 149 */       ac20.setAae030(syscal.getOpym());
/* 150 */       ac20.setAic020(Double.valueOf("0.0"));
/* 151 */       ac20.setAac031("3");
/* 152 */       ac20.setAae011("linfj");
/* 153 */       ac20.setAae036(HBUtil.getSysdate());
/* 154 */       ac20.setEzd001("00");
/* 155 */       ac20.setAae002(syscal.getOpym());
/* 156 */       ac20.setAaz157(aaz157);
/* 157 */       sess.save(ac20);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 165 */     Icna icna = new Icna();
/* 166 */     BeanUtil.propertyCopy(this.savedto, icna);
/* 167 */     sess.save(icna);
/*     */ 
/*     */     
/* 170 */     Icn4 icn4 = new Icn4();
/* 171 */     BeanUtil.propertyCopy(this.savedto, icn4);
/*     */     
/* 173 */     Icn4Id icn4id = new Icn4Id();
/* 174 */     icn4id.setAac001(this.savedto.getAac001());
/* 175 */     icn4id.setAae140("14");
/* 176 */     icn4.setId(icn4id);
/* 177 */     sess.save(icn4);
/*     */ 
/*     */     
/* 180 */     Ac61 ac61 = new Ac61();
/* 181 */     ac61.setAaz179(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179"))));
/* 182 */     ac61.setAac001(this.savedto.getAac001());
/* 183 */     ac61.setAaa036("140001");
/* 184 */     ac61.setAae019(this.savedto.getEic009());
/* 185 */     ac61.setAae041(Long.valueOf(this.savedto.getEae007().longValue()));
/* 186 */     ac61.setAae013("鏆傚仠浜哄憳鏂板");
/* 187 */     sess.save(ac61);
/*     */     
/* 189 */     Ac60 ac60 = new Ac60();
/* 190 */     Ac60Id ac60id = new Ac60Id();
/* 191 */     ac60id.setAac001(this.savedto.getAac001());
/* 192 */     ac60id.setEae003("14");
/* 193 */     ac60.setId(ac60id);
/* 194 */     ac60.setAae116("0");
/* 195 */     BeanUtil.propertyCopy(this.savedto, ac60);
/* 196 */     ac60.setAaz159(aaz159);
/* 197 */     sess.save(ac60);
/*     */     
/* 199 */     Acn1 acn1 = new Acn1();
/* 200 */     BeanUtil.propertyCopy(this.savedto, acn1);
/* 201 */     acn1.setAac001(this.savedto.getAac001());
/* 202 */     acn1.setAae002(new Long(190001L));
/* 203 */     acn1.setAae022(Double.valueOf(0.0D));
/* 204 */     acn1.setAae024(Double.valueOf(0.0D));
/* 205 */     acn1.setAae058(Double.valueOf(0.0D));
/* 206 */     acn1.setAae140("14");
/* 207 */     acn1.setAaz001(this.savedto.getAaz001());
/* 208 */     acn1.setAaz159(aaz159);
/* 209 */     acn1.setAaz223(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ223"))));
/* 210 */     acn1.setEae045(Double.valueOf(0.0D));
/* 211 */     acn1.setEnc110(this.savedto.getEnc110());
/* 212 */     acn1.setEae046(HBUtil.getSysdate());
/* 213 */     acn1.setEaz058(new Long(0L));
/* 214 */     sess.save(acn1);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 219 */     for (Long i = this.savedto.getEae007(); i.longValue() < this.savedto.getEae007s().longValue(); i = new Long(DateUtil.addMonths(i.intValue(), 1))) {
/* 220 */       Ac82 ac82 = new Ac82();
/* 221 */       BeanUtil.propertyCopy(this.savedto, ac82);
/* 222 */       Long eaz047 = new Long(HBUtil.getSequence("SQ_EAZ047"));
/* 223 */       Long eaz048 = new Long(HBUtil.getSequence("SQ_EAZ048"));
/* 224 */       Long eaz070 = new Long(HBUtil.getSequence("SQ_EAZ070"));
/* 225 */       ac82.setEaz047(eaz047);
/* 226 */       ac82.setAae002(new Long(i.longValue()));
/* 227 */       ac82.setEae014("0");
/* 228 */       ac82.setEaz070(eaz070);
/* 229 */       ac82.setEaz035(new Long(0L));
/* 230 */       ac82.setAaz308(new Long(0L));
/* 231 */       ac82.setAaz159(aaz159);
/* 232 */       ac82.setEae003("14");
/* 233 */       ac82.setEac046(this.savedto.getEic009());
/* 234 */       ac82.setEic013(Double.valueOf(0.0D));
/*     */ 
/*     */       
/* 237 */       Ac83 ac83 = new Ac83();
/* 238 */       ac83.setEaz047(eaz047);
/* 239 */       ac83.setAaa036("140001");
/* 240 */       ac83.setAae019(this.savedto.getEic009());
/* 241 */       ac83.setEac064(new Long(i.longValue()));
/* 242 */       ac83.setEaz048(eaz048);
/*     */       
/* 244 */       Acd8 acd8 = new Acd8();
/* 245 */       BeanUtil.propertyCopy(this.savedto, acd8);
/* 246 */       acd8.setEaz070(eaz070);
/* 247 */       acd8.setEad001(new Long(0L));
/* 248 */       acd8.setEaz035(new Long(0L));
/* 249 */       acd8.setAae002(new Long(i.longValue()));
/* 250 */       acd8.setEac046(this.savedto.getEic009());
/* 251 */       acd8.setEac063(Double.valueOf(0.0D));
/* 252 */       acd8.setEic013(Double.valueOf(0.0D));
/* 253 */       acd8.setEae003("14");
/* 254 */       sess.save(ac82);
/* 255 */       sess.save(ac83);
/* 256 */       sess.save(acd8);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 263 */     sess.flush();
/*     */ 
/*     */ 
/*     */     
/* 267 */     return null;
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
/* 281 */     SysCal syscal = new SysCal();
/* 282 */     int month = DateUtil.monthsBetween(benefitConfirmDTO.getEae007().intValue(), syscal.getPyym().intValue());
/*     */     
/* 284 */     if (!benefitConfirmDTO.getEae007s().equals("0") && 
/* 285 */       benefitConfirmDTO.getEae007s().longValue() <= 201001L)
/*     */     {
/*     */       
/* 288 */       if (benefitConfirmDTO.getAac006().longValue() / 100L + 6000L <= DateUtil.addMonths(benefitConfirmDTO.getEae007s().intValue(), -1))
/*     */       {
/* 290 */         if (benefitConfirmDTO.getAac006().longValue() / 100L + 6000L <= DateUtil.addMonths(benefitConfirmDTO.getEae007s().intValue(), -1)) {
/* 291 */           if (benefitConfirmDTO.getEae007().intValue() <= benefitConfirmDTO.getEae007s().intValue()) {
/* 292 */             month = DateUtil.monthsBetween(benefitConfirmDTO.getEae007().intValue(), benefitConfirmDTO.getEae007s().intValue()) + 
/* 293 */               DateUtil.monthsBetween(201001, syscal.getPyym().intValue());
/*     */           } else {
/* 295 */             month = DateUtil.monthsBetween(benefitConfirmDTO.getEae007().intValue(), syscal.getPyym().intValue());
/*     */           } 
/*     */           
/* 298 */           benefitConfirmDTO.setFlag("1");
/*     */         } 
/*     */       }
/*     */     }
/*     */     
/* 303 */     benefitConfirmDTO.setEac062(new Long(month));
/*     */ 
/*     */     
/* 306 */     benefitConfirmDTO.setEac063(Double.valueOf(Arith.round(Arith.mul(benefitConfirmDTO.getEic009().doubleValue(), month), 2)));
/*     */     
/* 308 */     return benefitConfirmDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmgmt\bs\PausePersonAddBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
