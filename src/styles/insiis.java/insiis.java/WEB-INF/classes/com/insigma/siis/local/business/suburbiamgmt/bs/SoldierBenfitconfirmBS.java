/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.SoldierBenfitconfirmSaveDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn1;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class SoldierBenfitconfirmBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private List<BenefitConfirmItemDTO> items;
/*     */   private SoldierBenfitconfirmSaveDTO savedto;
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getItems() {
/*  33 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BenefitConfirmItemDTO> items) {
/*  37 */     this.items = items;
/*     */   }
/*     */   
/*     */   public SoldierBenfitconfirmSaveDTO getSavedto() {
/*  41 */     return this.savedto;
/*     */   }
/*     */   
/*     */   public void setSavedto(SoldierBenfitconfirmSaveDTO savedto) {
/*  45 */     this.savedto = savedto;
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/*  49 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  51 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003='12'";
/*  52 */     Query query = sess.createQuery(hql);
/*  53 */     query.setLong("aac001", this.savedto.getAac001().longValue());
/*  54 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/*  55 */     if (ac60 == null) {
/*  56 */       ac60 = new Ac60();
/*  57 */       BeanUtil.propertyCopy(this.savedto, ac60);
/*  58 */       Ac60Id id = new Ac60Id();
/*  59 */       id.setAac001(this.savedto.getAac001());
/*  60 */       id.setEae003("12");
/*  61 */       ac60.setId(id);
/*  62 */       ac60.setAaz001(this.savedto.getAae199());
/*  63 */       ac60.setAae116("0");
/*     */       
/*  65 */       sess.save(ac60);
/*     */     } else {
/*  67 */       BeanUtil.propertyCopy(this.savedto, ac60);
/*  68 */       Ac60Id id = new Ac60Id();
/*  69 */       id.setAac001(this.savedto.getAac001());
/*  70 */       id.setEae003("12");
/*  71 */       ac60.setId(id);
/*  72 */       ac60.setAaz001(this.savedto.getAae199());
/*  73 */       ac60.setAae116("0");
/*     */       
/*  75 */       sess.update(ac60);
/*     */     } 
/*     */     
/*  78 */     hql = "from Icn2 a where a.id.aac001=:aac001 and a.id.aae140='12'";
/*  79 */     query = sess.createQuery(hql);
/*  80 */     query.setLong("aac001", this.savedto.getAac001().longValue());
/*  81 */     Icn2 icn2 = (Icn2)query.uniqueResult();
/*  82 */     if (icn2 == null) {
/*  83 */       icn2 = new Icn2();
/*  84 */       BeanUtil.propertyCopy(this.savedto, icn2);
/*  85 */       Icn2Id icn2id = new Icn2Id();
/*  86 */       icn2id.setAac001(this.savedto.getAac001());
/*  87 */       icn2id.setAae140(this.savedto.getAae140());
/*  88 */       icn2.setId(icn2id);
/*  89 */       sess.save(icn2);
/*     */     } else {
/*  91 */       BeanUtil.propertyCopy(this.savedto, icn2);
/*  92 */       Icn2Id icn2id = new Icn2Id();
/*  93 */       icn2id.setAac001(this.savedto.getAac001());
/*  94 */       icn2id.setAae140(this.savedto.getAae140());
/*  95 */       icn2.setId(icn2id);
/*  96 */       sess.update(icn2);
/*     */     } 
/*     */ 
/*     */     
/* 100 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='12')";
/* 101 */     query = sess.createQuery(hql);
/* 102 */     query.setLong("aac001", this.savedto.getAac001().longValue());
/* 103 */     List<Ac61> list = query.list();
/* 104 */     if (list != null && !list.isEmpty()) {
/* 105 */       for (Ac61 a : list) {
/* 106 */         sess.delete(a);
/*     */       }
/*     */     }
/* 109 */     sess.flush();
/*     */     
/* 111 */     for (BenefitConfirmItemDTO dto : this.items) {
/* 112 */       Ac61 ac61 = new Ac61();
/* 113 */       ac61.setAaz179(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179"))));
/* 114 */       ac61.setAac001(this.savedto.getAac001());
/* 115 */       ac61.setAaa036(dto.getAaa036());
/* 116 */       ac61.setAae019(dto.getAae019());
/* 117 */       ac61.setAae041(Long.valueOf(this.savedto.getEae007()));
/* 118 */       sess.save(ac61);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 124 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 127 */     String hql1 = "from Icn1 a where a.aaz308=:aaz308";
/* 128 */     Query query1 = sess.createQuery(hql1);
/* 129 */     query1.setLong("aaz308", aaz308.longValue());
/* 130 */     Icn1 icn1 = (Icn1)query1.uniqueResult();
/* 131 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/*     */     
/* 133 */     this.savedto = new SoldierBenfitconfirmSaveDTO();
/*     */ 
/*     */ 
/*     */     
/* 137 */     CopyEventBeanExtends.copy(icn1, this.savedto);
/* 138 */     CopyEventBeanExtends.copy(ac72, this.savedto);
/*     */     
/* 140 */     String hql = "from Ac73 ac where ac.id.aaz308=:aaz308";
/* 141 */     Query query = sess.createQuery(hql);
/* 142 */     query.setLong("aaz308", aaz308.longValue());
/* 143 */     List<Ac73> list = query.list();
/* 144 */     this.items = new ArrayList<BenefitConfirmItemDTO>();
/* 145 */     for (Ac73 a : list) {
/* 146 */       BenefitConfirmItemDTO dto = new BenefitConfirmItemDTO();
/* 147 */       dto.setAaz308(a.getId().getAaz308());
/* 148 */       dto.setAaa036(a.getId().getAaa036());
/* 149 */       dto.setAae019(a.getAae019());
/* 150 */       this.items.add(dto);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 171 */     HBSession sess = HBUtil.getHBSession();
/* 172 */     Icn1 icn1 = new Icn1();
/* 173 */     BeanUtil.propertyCopy(this.savedto, icn1);
/* 174 */     sess.save(icn1);
/*     */     
/* 176 */     Ac72 ac72 = new Ac72();
/* 177 */     BeanUtil.propertyCopy(this.savedto, ac72);
/* 178 */     sess.save(ac72);
/*     */     
/* 180 */     for (int i = 0; i < this.items.size(); i++) {
/* 181 */       BenefitConfirmItemDTO dto = this.items.get(i);
/* 182 */       Ac73Id id = new Ac73Id();
/* 183 */       id.setAaz308(dto.getAaz308());
/* 184 */       id.setAaa036(dto.getAaa036());
/* 185 */       Ac73 ac73 = new Ac73();
/* 186 */       ac73.setId(id);
/* 187 */       if (dto.getAae019().doubleValue() != 0.0D) {
/* 188 */         ac73.setAae019(dto.getAae019());
/* 189 */         sess.save(ac73);
/*     */       } 
/*     */     } 
/* 192 */     sess.flush();
/* 193 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\SoldierBenfitconfirmBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
