/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.common.search.CorpInfoDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.AllAroundQueryDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitPayQueryDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.ConfirmMessageQueryDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryMessageQueryDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryRegDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.MedFeeMessageQueryDTO;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc01;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc04;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc12;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc31;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AllAroundQueryBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   public AllAroundQueryDTO loadBasicMessage(Long aac001) throws AppException {
/*  45 */     HBSession sess = HBUtil.getHBSession();
/*  46 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  47 */     Query query = sess.createQuery(hql);
/*  48 */     query.setLong("aac001", aac001.longValue());
/*  49 */     query.setString("eae003", "30");
/*  50 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/*     */     
/*  52 */     if (ac60 == null) {
/*  53 */       throw new AppException("璇ヤ汉鍛樹笉鏄伐浼ゅ畾鏈熶韩鍙椾汉鍛橈紒");
/*     */     }
/*     */     
/*  56 */     hql = "from Lc01 lc where lc.aac001=:aac001";
/*  57 */     query = sess.createQuery(hql);
/*  58 */     query.setLong("aac001", aac001.longValue());
/*  59 */     Lc01 lc01 = (Lc01)query.uniqueResult();
/*     */     
/*  61 */     AllAroundQueryDTO allAroundQueryDTO = new AllAroundQueryDTO();
/*  62 */     BeanUtil.propertyCopy(ac60, allAroundQueryDTO);
/*  63 */     allAroundQueryDTO.setEae003(ac60.getId().getEae003());
/*  64 */     allAroundQueryDTO.setAaz127(lc01.getAaz127());
/*  65 */     allAroundQueryDTO.setAlc020(DateUtil.formatDate(lc01.getAlc020()));
/*  66 */     allAroundQueryDTO.setAla040(lc01.getAla040());
/*  67 */     allAroundQueryDTO.setAlc060(lc01.getAlc060());
/*  68 */     allAroundQueryDTO.setElc001(lc01.getElc001());
/*  69 */     allAroundQueryDTO.setAae013(lc01.getAae013());
/*     */     
/*  71 */     CorpInfoDTO corpInfoDTO = null;
/*  72 */     corpInfoDTO = getCorpInfoByCode(lc01.getAaz001());
/*  73 */     allAroundQueryDTO.setAae044s(corpInfoDTO.getAab004());
/*  74 */     allAroundQueryDTO.setEab001s(corpInfoDTO.getAab001());
/*     */     
/*  76 */     corpInfoDTO = getCorpInfoByCode(ac60.getAaz001());
/*  77 */     allAroundQueryDTO.setAae044(corpInfoDTO.getAab004());
/*  78 */     allAroundQueryDTO.setEab001(corpInfoDTO.getAab001());
/*     */     
/*  80 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='30')";
/*  81 */     query = sess.createQuery(hql);
/*  82 */     query.setLong("aac001", aac001.longValue());
/*  83 */     List<Ac61> list = query.list();
/*     */ 
/*     */     
/*  86 */     List<OnceBenefitItemDTO> items = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/*  88 */     for (Ac61 ac : list) {
/*     */       
/*  90 */       hql = "from Aa17 a where a.aaa036=:aaa036";
/*  91 */       query = sess.createQuery(hql);
/*  92 */       query.setString("aaa036", ac.getAaa036());
/*  93 */       Aa17 aa17 = (Aa17)query.uniqueResult();
/*     */       
/*  95 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  96 */       onceBenefitItemDTO.setAaa036(ac.getAaa036());
/*  97 */       onceBenefitItemDTO.setAaa037(aa17.getAaa037());
/*  98 */       onceBenefitItemDTO.setAae019(ac.getAae019());
/*  99 */       items.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 102 */     allAroundQueryDTO.setList(items);
/*     */     
/* 104 */     return allAroundQueryDTO;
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
/*     */   public CorpInfoDTO getCorpInfoByCode(Long aaz001) throws AppException {
/* 117 */     CorpInfoDTO dto = new CorpInfoDTO();
/* 118 */     HBSession sess = HBUtil.getHBSession();
/* 119 */     String hql = "from Ae10 a where a.aaz001=:aaz001";
/* 120 */     Query query = sess.createQuery(hql);
/* 121 */     query.setLong("aaz001", aaz001.longValue());
/* 122 */     Ae10 ae10 = (Ae10)query.uniqueResult();
/*     */     
/* 124 */     hql = "from Ab01 a where a.aaz001=:aaz001";
/* 125 */     query = sess.createQuery(hql);
/* 126 */     query.setLong("aaz001", aaz001.longValue());
/* 127 */     Ab01 ab01 = (Ab01)query.uniqueResult();
/*     */     
/* 129 */     if (ab01 == null) {
/* 130 */       throw new AppException("鍗曚綅缂栫爜涓嶅瓨鍦?);
/*     */     }
/*     */     
/* 133 */     BeanUtil.propertyCopy(ab01, dto);
/* 134 */     dto.setAab004(ae10.getAab004());
/* 135 */     return dto;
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
/*     */   public InjuryMessageQueryDTO loadInjuryMessage(Long aac001) throws AppException {
/* 150 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 152 */     String hql = "from Lc31 lc where lc.aac001=:aac001 order by lc.aaz127";
/* 153 */     Query query = sess.createQuery(hql);
/* 154 */     query.setLong("aac001", aac001.longValue());
/* 155 */     List<Lc31> list = query.list();
/*     */     
/* 157 */     InjuryMessageQueryDTO injuryMessageQueryDTO = new InjuryMessageQueryDTO();
/* 158 */     List<InjuryRegDTO> list_injury = new ArrayList<InjuryRegDTO>();
/*     */     
/* 160 */     for (Lc31 lc : list) {
/* 161 */       InjuryRegDTO injuryRegDTO = new InjuryRegDTO();
/* 162 */       BeanUtil.propertyCopy(lc, injuryRegDTO);
/*     */       
/* 164 */       injuryRegDTO.setAlc020s(DateUtil.formatDate(lc.getAlc020()));
/* 165 */       if (lc.getAlc026() != null) {
/* 166 */         injuryRegDTO.setAlc026s(DateUtil.formatDate(lc.getAlc026()));
/*     */       }
/* 168 */       if (lc.getAlc031() != null) {
/* 169 */         injuryRegDTO.setAlc031s(DateUtil.formatDate(lc.getAlc031()));
/*     */       }
/* 171 */       if (lc.getAlc034() != null) {
/* 172 */         injuryRegDTO.setAla040Name(DateUtil.formatDate(lc.getAlc034()));
/*     */       }
/* 174 */       if (lc.getElc013() != null) {
/* 175 */         injuryRegDTO.setAlc060Name(DateUtil.formatDate(lc.getElc013()));
/*     */       }
/* 177 */       if (lc.getAlc040() != null) {
/* 178 */         injuryRegDTO.setAlc040s(DateUtil.formatDate(lc.getAlc040()));
/*     */       }
/*     */       
/* 181 */       CorpInfoDTO corpInfoDTO = null;
/* 182 */       corpInfoDTO = getCorpInfoByCode(lc.getAaz001());
/*     */       
/* 184 */       injuryRegDTO.setAab004(corpInfoDTO.getAab004());
/* 185 */       injuryRegDTO.setAae100(corpInfoDTO.getAab001());
/*     */       
/* 187 */       list_injury.add(injuryRegDTO);
/*     */     } 
/*     */     
/* 190 */     injuryMessageQueryDTO.setList(list_injury);
/*     */     
/* 192 */     return injuryMessageQueryDTO;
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
/*     */   public InjuryMessageQueryDTO loadConfirmMessage(Long aac001) throws AppException {
/* 206 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 208 */     String hql = "from Lc04 lc where lc.aac001=:aac001 order by lc.aaz127";
/* 209 */     Query query = sess.createQuery(hql);
/* 210 */     query.setLong("aac001", aac001.longValue());
/* 211 */     List<Lc04> list = query.list();
/*     */     
/* 213 */     InjuryMessageQueryDTO injuryMessageQueryDTO = new InjuryMessageQueryDTO();
/* 214 */     List<ConfirmMessageQueryDTO> list_confirm = new ArrayList<ConfirmMessageQueryDTO>();
/*     */     
/* 216 */     for (Lc04 lc : list) {
/* 217 */       Ac72 ac72 = (Ac72)sess.load(Ac72.class, lc.getAaz308());
/* 218 */       ConfirmMessageQueryDTO confirmMessageQueryDTO = new ConfirmMessageQueryDTO();
/* 219 */       BeanUtil.propertyCopy(lc, confirmMessageQueryDTO);
/* 220 */       BeanUtil.propertyCopy(ac72, confirmMessageQueryDTO);
/*     */       
/* 222 */       CorpInfoDTO corpInfoDTO = null;
/* 223 */       corpInfoDTO = getCorpInfoByCode(lc.getAaz001());
/*     */       
/* 225 */       confirmMessageQueryDTO.setAae044(corpInfoDTO.getAab004());
/* 226 */       confirmMessageQueryDTO.setEab001(corpInfoDTO.getAab001());
/*     */       
/* 228 */       list_confirm.add(confirmMessageQueryDTO);
/*     */     } 
/*     */     
/* 231 */     injuryMessageQueryDTO.setList1(list_confirm);
/*     */     
/* 233 */     return injuryMessageQueryDTO;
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
/*     */   public InjuryMessageQueryDTO loadMedFeeMessage(Long aac001) throws AppException {
/* 247 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 249 */     String hql = "from Lc12 lc where lc.aac001=:aac001 order by lc.aaz127";
/* 250 */     Query query = sess.createQuery(hql);
/* 251 */     query.setLong("aac001", aac001.longValue());
/* 252 */     List<Lc12> list = query.list();
/*     */     
/* 254 */     InjuryMessageQueryDTO injuryMessageQueryDTO = new InjuryMessageQueryDTO();
/* 255 */     List<MedFeeMessageQueryDTO> list_med = new ArrayList<MedFeeMessageQueryDTO>();
/*     */     
/* 257 */     for (Lc12 lc : list) {
/* 258 */       Ac72 ac72 = (Ac72)sess.load(Ac72.class, lc.getAaz308());
/* 259 */       MedFeeMessageQueryDTO dto = new MedFeeMessageQueryDTO();
/* 260 */       BeanUtil.propertyCopy(lc, dto);
/* 261 */       BeanUtil.propertyCopy(ac72, dto);
/*     */       
/* 263 */       if (lc.getElc002() != null) {
/* 264 */         dto.setElc002s(DateUtil.formatDate(lc.getElc002()));
/*     */       }
/*     */       
/* 267 */       if (lc.getElc003() != null) {
/* 268 */         dto.setElc003s(DateUtil.formatDate(lc.getElc003()));
/*     */       }
/*     */       
/* 271 */       CorpInfoDTO corpInfoDTO = null;
/* 272 */       corpInfoDTO = getCorpInfoByCode(lc.getAaz001());
/*     */       
/* 274 */       dto.setAae044s(corpInfoDTO.getAab004());
/* 275 */       dto.setEab001(corpInfoDTO.getAab001());
/*     */       
/* 277 */       list_med.add(dto);
/*     */     } 
/*     */     
/* 280 */     injuryMessageQueryDTO.setList2(list_med);
/*     */     
/* 282 */     return injuryMessageQueryDTO;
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
/*     */   public InjuryMessageQueryDTO loadBenefitPayMessage(Long aac001) throws AppException {
/* 297 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 299 */     String hql = "select a.aae002,a.aaz001,t.eac064,t.aaa036,t.aae019,a.aae145 from Ac82 a,Ac83 t where a.aac001=:aac001 and a.eaz047=t.eaz047 and a.eae003='30'order by a.aae002,t.eac064,t.aaa036";
/*     */ 
/*     */ 
/*     */     
/* 303 */     Query query = sess.createQuery(hql);
/* 304 */     query.setLong("aac001", aac001.longValue());
/* 305 */     Iterator<?> iterator = query.iterate();
/*     */     
/* 307 */     InjuryMessageQueryDTO injuryMessageQueryDTO = new InjuryMessageQueryDTO();
/* 308 */     List<BenefitPayQueryDTO> list_pay = new ArrayList<BenefitPayQueryDTO>();
/*     */     
/* 310 */     while (iterator.hasNext()) {
/* 311 */       BenefitPayQueryDTO benefitPayQueryDTO = new BenefitPayQueryDTO();
/*     */       
/* 313 */       Object[] tmp = (Object[])iterator.next();
/* 314 */       benefitPayQueryDTO.setAae002((Long)tmp[0]);
/* 315 */       benefitPayQueryDTO.setAaz001((Long)tmp[1]);
/* 316 */       benefitPayQueryDTO.setEac064((Long)tmp[2]);
/* 317 */       benefitPayQueryDTO.setAaa036((String)tmp[3]);
/* 318 */       benefitPayQueryDTO.setAae019((Double)tmp[4]);
/* 319 */       benefitPayQueryDTO.setAae145((String)tmp[5]);
/*     */       
/* 321 */       list_pay.add(benefitPayQueryDTO);
/*     */     } 
/*     */     
/* 324 */     CorpInfoDTO corpInfoDTO = null;
/* 325 */     BenefitItemDTO benefitItemDTO = null;
/*     */     
/* 327 */     for (BenefitPayQueryDTO dto : list_pay) {
/*     */       
/* 329 */       corpInfoDTO = getCorpInfoByCode(dto.getAaz001());
/* 330 */       dto.setAae044(corpInfoDTO.getAab004());
/* 331 */       dto.setEab001(corpInfoDTO.getAab001());
/*     */       
/* 333 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(dto.getAaa036());
/* 334 */       dto.setAaa037(benefitItemDTO.getAaa037());
/*     */     } 
/*     */ 
/*     */     
/* 338 */     injuryMessageQueryDTO.setList3(list_pay);
/*     */     
/* 340 */     return injuryMessageQueryDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 356 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\AllAroundQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
