/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd7;
/*     */ import com.insigma.siis.local.business.unemployment.bs.RelationDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.RemainOncePayDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentBenefitConfirmEventBS;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc10;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jca6;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class RemainOncePayEventBS
/*     */   extends BSSupport
/*     */   implements IEvent {
/*     */   RemainOncePayDTO remainOncePayDTO;
/*     */   RelationDTO relationDTO;
/*     */   BenefitChangeDTO benefitChangeDTO;
/*     */   
/*     */   public BenefitChangeDTO getBenefitChangeDTO() {
/*  30 */     return this.benefitChangeDTO;
/*     */   }
/*     */   public void setBenefitChangeDTO(BenefitChangeDTO benefitChangeDTO) {
/*  33 */     this.benefitChangeDTO = benefitChangeDTO;
/*     */   }
/*     */   public RelationDTO getRelationDTO() {
/*  36 */     return this.relationDTO;
/*     */   }
/*     */   public void setRelationDTO(RelationDTO relationDTO) {
/*  39 */     this.relationDTO = relationDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RemainOncePayDTO retriveInfo(Long aac001) throws AppException {
/*  49 */     RemainOncePayDTO remainOncePayDTO = new RemainOncePayDTO();
/*  50 */     Query query = HBUtil.getHBSession().createQuery("from Jc10 t where t.aac001=:aac001").setLong("aac001", aac001.longValue());
/*  51 */     String ejc001 = "";
/*  52 */     Long aaz001 = Long.valueOf(0L);
/*  53 */     if (query.list().isEmpty()) {
/*  54 */       throw new AppException("璇ヤ汉鍛樹笉鏄け涓氫汉鍛?);
/*     */     }
/*  56 */     Jc10 jc10 = query.list().get(0);
/*  57 */     ejc001 = jc10.getEjc001();
/*  58 */     aaz001 = jc10.getAaz001();
/*     */     
/*  60 */     List<Ac61> ac61Lst = HBUtil.getHBSession().createQuery("from Ac61 t where t.aac001=:aac001").setLong("aac001", aac001.longValue()).list();
/*  61 */     Double ajc151 = Double.valueOf("0");
/*  62 */     Double ajc076 = Double.valueOf("0");
/*  63 */     if (ac61Lst.isEmpty()) {
/*  64 */       throw new AppException("璇ヤ汉鍛樹笉浜彈寰呴亣椤圭洰");
/*     */     }
/*  66 */     for (int i = 0; i < ac61Lst.size(); i++) {
/*  67 */       String aaa036 = ((Ac61)ac61Lst.get(i)).getAaa036();
/*  68 */       if (aaa036.equals("500001")) {
/*  69 */         ajc151 = ((Ac61)ac61Lst.get(i)).getAae019();
/*  70 */       } else if (aaa036.equals("500002")) {
/*  71 */         ajc076 = ((Ac61)ac61Lst.get(i)).getAae019();
/*     */       } 
/*     */     } 
/*     */     
/*  75 */     Query ac60Query = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='50'").setLong("aac001", aac001.longValue());
/*  76 */     Long eae007 = Long.valueOf("0");
/*  77 */     Long eae008 = Long.valueOf("0");
/*  78 */     if (ac60Query.list().isEmpty()) {
/*  79 */       throw new AppException("璇ヤ汉鍛樹笉浜彈澶变笟寰呴亣");
/*     */     }
/*  81 */     Ac60 ac60 = ac60Query.list().get(0);
/*  82 */     eae007 = ac60.getEae007();
/*  83 */     eae008 = ac60.getEae008();
/*     */     
/*  85 */     int ejc011 = (new UnemploymentBenefitConfirmEventBS()).calcLastBenefit(aac001);
/*  86 */     Double eac046 = Double.valueOf((ajc151.doubleValue() + ajc076.doubleValue()) * ejc011);
/*  87 */     remainOncePayDTO.setAjc151(ajc151);
/*  88 */     remainOncePayDTO.setAjc076(ajc076);
/*  89 */     remainOncePayDTO.setEjc011(Long.valueOf(ejc011));
/*  90 */     remainOncePayDTO.setEac046(eac046);
/*  91 */     remainOncePayDTO.setEjc001(ejc001);
/*  92 */     remainOncePayDTO.setAaz001(aaz001);
/*  93 */     remainOncePayDTO.setEae007(eae007);
/*  94 */     remainOncePayDTO.setEae008(eae008);
/*  95 */     return remainOncePayDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long retriveAaz159(Long aac001) throws AppException {
/* 104 */     Query ac60Query = HBUtil.getHBSession().createQuery("select t.aaz159 from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='50'");
/* 105 */     ac60Query.setLong("aac001", aac001.longValue());
/*     */     
/* 107 */     Long aaz159 = Long.valueOf(String.valueOf(ac60Query.list().get(0)));
/* 108 */     return aaz159;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkAae116(Long aac001) {
/* 116 */     Query query = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='50'").setLong("aac001", aac001.longValue());
/* 117 */     if (!query.list().isEmpty()) {
/* 118 */       Ac60 ac60 = query.list().get(0);
/* 119 */       String aae116 = ac60.getAae116();
/* 120 */       if (!aae116.equals("2"))
/* 121 */         return Boolean.valueOf(true); 
/* 122 */       return Boolean.valueOf(false);
/* 123 */     }  return Boolean.valueOf(false);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 132 */     Jca6 jca6 = (Jca6)HBUtil.getHBSession().load(Jca6.class, aaz308);
/* 133 */     this.remainOncePayDTO = new RemainOncePayDTO();
/* 134 */     BeanUtil.propertyCopy(jca6, this.remainOncePayDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 140 */     HBSession sess = HBUtil.getHBSession();
/* 141 */     Jca6 jca6 = new Jca6();
/* 142 */     BeanUtil.propertyCopy(this.remainOncePayDTO, jca6);
/* 143 */     sess.save(jca6);
/* 144 */     Ac72 ac72 = new Ac72();
/* 145 */     BeanUtil.propertyCopy(this.relationDTO, ac72);
/* 146 */     sess.save(ac72);
/* 147 */     if (this.benefitChangeDTO != null && !this.benefitChangeDTO.equals("")) {
/* 148 */       Acd7 acd7 = new Acd7();
/* 149 */       BeanUtil.propertyCopy(this.benefitChangeDTO, acd7);
/* 150 */       sess.save(acd7);
/*     */     } 
/* 152 */     return null;
/*     */   }
/*     */   public RemainOncePayDTO getRemainOncePayDTO() {
/* 155 */     return this.remainOncePayDTO;
/*     */   }
/*     */   public void setRemainOncePayDTO(RemainOncePayDTO remainOncePayDTO) {
/* 158 */     this.remainOncePayDTO = remainOncePayDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\RemainOncePayEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
