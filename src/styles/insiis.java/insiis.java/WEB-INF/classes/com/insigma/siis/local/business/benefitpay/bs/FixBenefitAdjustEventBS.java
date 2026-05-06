/*     */ package WEB.com.insigma.siis.local.business.benefitpay.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitAdjustDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitAdjustItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac78;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac79;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac79Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FixBenefitAdjustEventBS
/*     */   implements IEvent
/*     */ {
/*     */   FixBenefitAdjustDTO fixBenefitAdjustDTO;
/*     */   List<FixBenefitAdjustItemDTO> items;
/*     */   
/*     */   public Object save() throws AppException {
/*  31 */     HBSession sess = HBUtil.getHBSession();
/*  32 */     Ac78 ac78 = new Ac78();
/*  33 */     BeanUtil.propertyCopy(this.fixBenefitAdjustDTO, ac78);
/*  34 */     sess.save(ac78);
/*     */     
/*  36 */     for (int i = 0; i < this.items.size(); i++) {
/*  37 */       FixBenefitAdjustItemDTO dto = this.items.get(i);
/*  38 */       Ac79Id id = new Ac79Id();
/*  39 */       BeanUtil.propertyCopy(dto, id);
/*  40 */       Ac79 ac79 = new Ac79();
/*  41 */       ac79.setId(id);
/*  42 */       BeanUtil.propertyCopy(dto, ac79);
/*  43 */       sess.save(ac79);
/*     */     } 
/*  45 */     return null;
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
/*  56 */     HBSession sess = HBUtil.getHBSession();
/*  57 */     Ac78 ac78 = (Ac78)sess.load(Ac78.class, aaz308);
/*  58 */     this.fixBenefitAdjustDTO = new FixBenefitAdjustDTO();
/*  59 */     BeanUtil.propertyCopy(ac78, this.fixBenefitAdjustDTO);
/*     */     
/*  61 */     this.items = new ArrayList<FixBenefitAdjustItemDTO>();
/*  62 */     List<Ac79> ac79List = sess.createQuery("from Ac79 a where a.id.aaz308=:aaz308").setLong("aaz308", aaz308.longValue()).list();
/*  63 */     for (int i = 0; i < ac79List.size(); i++) {
/*  64 */       Ac79 ac79 = ac79List.get(i);
/*  65 */       FixBenefitAdjustItemDTO dto = new FixBenefitAdjustItemDTO();
/*  66 */       BeanUtil.propertyCopy(ac79, dto);
/*  67 */       BeanUtil.propertyCopy(ac79.getId(), dto);
/*  68 */       this.items.add(dto);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/*  79 */     HBSession sess = HBUtil.getHBSession();
/*  80 */     SysCal syscal = new SysCal();
/*  81 */     for (int i = 0; i < this.items.size(); i++) {
/*  82 */       FixBenefitAdjustItemDTO dto = this.items.get(i);
/*  83 */       List<Ac61> ac61List = sess.createQuery("from Ac61 a where a.aac001=:aac001 and a.aaa036=:aaa036")
/*  84 */         .setLong("aac001", this.fixBenefitAdjustDTO.getAac001().longValue())
/*  85 */         .setString("aaa036", dto.getAaa036()).list();
/*  86 */       if (ac61List.size() > 0) {
/*  87 */         Ac61 ac61 = ac61List.get(0);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  92 */         if (dto.getAae019().doubleValue() == 0.0D) {
/*  93 */           ac61.setAae042(syscal.getPjym());
/*     */         }
/*  95 */         else if (ac61.getAae042() != null && ac61.getAae042().longValue() < syscal.getPyym().longValue()) {
/*  96 */           ac61.setAae042(dto.getAae042());
/*  97 */           ac61.setAae041(dto.getAae041());
/*  98 */           ac61.setAae019(dto.getAae019());
/*     */         } else {
/* 100 */           ac61.setAae019(dto.getAae019());
/* 101 */           ac61.setAae042(dto.getAae042());
/*     */         } 
/*     */         
/* 104 */         sess.update(ac61);
/*     */       } else {
/* 106 */         Ac61 ac61 = new Ac61();
/* 107 */         Long aaz179 = new Long(HBUtil.getSequence("SQ_AAZ179"));
/* 108 */         ac61.setAaz179(aaz179);
/* 109 */         ac61.setAac001(this.fixBenefitAdjustDTO.getAac001());
/* 110 */         ac61.setAaa036(dto.getAaa036());
/* 111 */         ac61.setAae019(dto.getAae019());
/* 112 */         ac61.setAae041(dto.getAae041());
/* 113 */         ac61.setAae042(dto.getAae042());
/* 114 */         sess.save(ac61);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public FixBenefitAdjustDTO getFixBenefitAdjustDTO() {
/* 120 */     return this.fixBenefitAdjustDTO;
/*     */   }
/*     */   
/*     */   public void setFixBenefitAdjustDTO(FixBenefitAdjustDTO fixBenefitAdjustDTO) {
/* 124 */     this.fixBenefitAdjustDTO = fixBenefitAdjustDTO;
/*     */   }
/*     */   
/*     */   public List<FixBenefitAdjustItemDTO> getItems() {
/* 128 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<FixBenefitAdjustItemDTO> items) {
/* 132 */     this.items = items;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\benefitpay\bs\FixBenefitAdjustEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
