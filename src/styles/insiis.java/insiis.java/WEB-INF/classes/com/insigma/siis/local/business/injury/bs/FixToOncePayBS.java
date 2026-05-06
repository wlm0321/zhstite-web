/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac83;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.injury.bs.FixToOncePayDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.FixToOncePayItemsDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.FixToOncePaySaveDTO;
/*     */ import com.insigma.siis.local.business.injury.entity.La03;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc01;
/*     */ import com.insigma.siis.local.business.injury.entity.Lca2;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class FixToOncePayBS
/*     */   extends BSSupport implements IEvent {
/*     */   private FixToOncePaySaveDTO fixToOncePaySaveDTO;
/*     */   private List<FixToOncePayItemsDTO> items;
/*     */   
/*     */   public FixToOncePaySaveDTO getFixToOncePaySaveDTO() {
/*  35 */     return this.fixToOncePaySaveDTO;
/*     */   }
/*     */   
/*     */   public void setFixToOncePaySaveDTO(FixToOncePaySaveDTO fixToOncePaySaveDTO) {
/*  39 */     this.fixToOncePaySaveDTO = fixToOncePaySaveDTO;
/*     */   }
/*     */   
/*     */   public List<FixToOncePayItemsDTO> getItems() {
/*  43 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<FixToOncePayItemsDTO> items) {
/*  47 */     this.items = items;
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
/*     */   public FixToOncePayDTO loadBasicMessage(Long aac001) throws AppException {
/*  62 */     HBSession sess = HBUtil.getHBSession();
/*  63 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  64 */     Query query = sess.createQuery(hql);
/*  65 */     query.setLong("aac001", aac001.longValue());
/*  66 */     query.setString("eae003", "30");
/*  67 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/*     */     
/*  69 */     if (ac60 == null) {
/*  70 */       throw new AppException("璇ヤ汉鍛樹笉鏄伐浼ゅ畾鏈熶韩鍙椾汉鍛橈紒");
/*     */     }
/*     */ 
/*     */     
/*  74 */     if (!ac60.getAae116().equals("0") && !ac60.getAae116().equals("1")) {
/*  75 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佸凡缁忔槸缁堟鍙戞斁锛?);
/*     */     }
/*     */     
/*  78 */     hql = "from Lc01 lc where lc.aac001=:aac001";
/*  79 */     query = sess.createQuery(hql);
/*  80 */     query.setLong("aac001", aac001.longValue());
/*  81 */     Lc01 lc01 = (Lc01)query.uniqueResult();
/*     */ 
/*     */     
/*  84 */     hql = "from La03 a where a.ala041=:ala041 and a.ala040=:ala040 and a.aaa036=:aaa036";
/*  85 */     query = sess.createQuery(hql);
/*  86 */     query.setString("ala041", "05");
/*  87 */     query.setString("ala040", lc01.getAla040());
/*  88 */     query.setString("aaa036", "300006");
/*  89 */     La03 la03 = (La03)query.uniqueResult();
/*     */     
/*  91 */     if (la03 == null) {
/*  92 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勫緟閬囦俊鎭紒");
/*     */     }
/*     */ 
/*     */     
/*  96 */     FixToOncePayDTO fixToOncePayDTO = new FixToOncePayDTO();
/*     */     
/*  98 */     YearPolicyParaBS yearPolicyParaBS = new YearPolicyParaBS();
/*     */     
/* 100 */     String str = DateUtil.formatDate(lc01.getAlc020());
/*     */     
/* 102 */     Double localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("01", 
/* 103 */           Long.valueOf(str.replaceAll("-", "").substring(0, 6))));
/*     */     
/* 105 */     double elc015 = 0.0D;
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
/* 121 */     if (la03.getEae011().equals("0")) {
/* 122 */       fixToOncePayDTO.setElc014(Double.valueOf(Arith.round(Arith.mul(la03.getEae010().doubleValue(), Arith.div(localavg.doubleValue(), 12.0D)), 2)));
/* 123 */     } else if (la03.getEae011().equals("1")) {
/* 124 */       fixToOncePayDTO.setElc014(Double.valueOf(Arith.round(Arith.mul(la03.getEae010().doubleValue(), lc01.getElc001().doubleValue()), 2)));
/*     */     } else {
/* 126 */       fixToOncePayDTO.setElc014(Double.valueOf(Arith.round(la03.getEae010().doubleValue(), 2)));
/*     */     } 
/*     */     
/* 129 */     BenefitItemDTO benefitItemDTO = null;
/* 130 */     List<FixToOncePayItemsDTO> items = new ArrayList<FixToOncePayItemsDTO>();
/*     */ 
/*     */     
/* 133 */     hql = "from Ac83 a where a.eaz047 in (select ac.eaz047 from Ac82 ac where ac.aac001=:aac001 and ac.eae003='30') and a.aaa036 not in ('300007','300008','300010','300011') order by a.eac064,a.aaa036";
/* 134 */     query = sess.createQuery(hql);
/* 135 */     query.setLong("aac001", aac001.longValue());
/* 136 */     List<Ac83> list_ac83 = query.list();
/*     */ 
/*     */ 
/*     */     
/* 140 */     for (Ac83 a : list_ac83) {
/* 141 */       FixToOncePayItemsDTO dto = new FixToOncePayItemsDTO();
/* 142 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(a.getAaa036());
/* 143 */       dto.setAaa036(a.getAaa036());
/* 144 */       dto.setAaa037(benefitItemDTO.getAaa037());
/* 145 */       dto.setAae019(a.getAae019());
/* 146 */       dto.setEac064(a.getEac064());
/* 147 */       items.add(dto);
/* 148 */       elc015 = Arith.add(elc015, dto.getAae019().doubleValue());
/*     */     } 
/*     */     
/* 151 */     fixToOncePayDTO.setItems(items);
/* 152 */     fixToOncePayDTO.setElc015(Double.valueOf(Arith.round(elc015, 2)));
/* 153 */     fixToOncePayDTO.setElc016(Double.valueOf(Arith.round(Arith.sub(fixToOncePayDTO.getElc014().doubleValue(), fixToOncePayDTO.getElc015().doubleValue()), 2)));
/*     */     
/* 155 */     BeanUtil.propertyCopy(ac60, fixToOncePayDTO);
/*     */     
/* 157 */     fixToOncePayDTO.setAlc020(DateUtil.formatDate(lc01.getAlc020()));
/* 158 */     fixToOncePayDTO.setAla040(lc01.getAla040());
/* 159 */     fixToOncePayDTO.setAlc060(lc01.getAlc060());
/* 160 */     fixToOncePayDTO.setAae013(lc01.getAae013());
/*     */     
/* 162 */     return fixToOncePayDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 173 */     HBSession sess = HBUtil.getHBSession();
/* 174 */     Lca2 lca2 = new Lca2();
/* 175 */     BeanUtil.propertyCopy(this.fixToOncePaySaveDTO, lca2);
/* 176 */     sess.save(lca2);
/*     */     
/* 178 */     Ac72 ac72 = new Ac72();
/* 179 */     BeanUtil.propertyCopy(this.fixToOncePaySaveDTO, ac72);
/* 180 */     sess.save(ac72);
/*     */     
/* 182 */     for (FixToOncePayItemsDTO dto : this.items) {
/* 183 */       Ac73Id a_id = new Ac73Id();
/* 184 */       a_id.setAaz308(dto.getAaz308());
/* 185 */       a_id.setAaa036(dto.getAaa036());
/* 186 */       Ac73 ac73 = new Ac73();
/* 187 */       ac73.setId(a_id);
/* 188 */       if (dto.getAae019().doubleValue() != 0.0D) {
/* 189 */         ac73.setAae019(dto.getAae019());
/* 190 */         sess.save(ac73);
/*     */       } 
/*     */     } 
/* 193 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 198 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 200 */     String hql = "from Lca2 t where t.aaz308=:aaz308";
/* 201 */     Query query = sess.createQuery(hql);
/* 202 */     query.setLong("aaz308", aaz308.longValue());
/* 203 */     Lca2 lca2 = (Lca2)query.uniqueResult();
/* 204 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 205 */     this.fixToOncePaySaveDTO = new FixToOncePaySaveDTO();
/* 206 */     BeanUtil.propertyCopy(lca2, this.fixToOncePaySaveDTO);
/* 207 */     BeanUtil.propertyCopy(ac72, this.fixToOncePaySaveDTO);
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\FixToOncePayBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
