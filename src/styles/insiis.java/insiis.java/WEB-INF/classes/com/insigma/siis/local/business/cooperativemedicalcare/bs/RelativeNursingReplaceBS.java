/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac83;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd1;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd2;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Ac75;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Ac76;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.relativeNursingReplace.RelativeNursingReplaceForm;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ 
/*     */ public class RelativeNursingReplaceBS
/*     */   extends BSSupport {
/*     */   private Acd1 acd1;
/*     */   private Acd2 acd2;
/*     */   private Ac75 ac75;
/*     */   private Ac75 ac75_old;
/*     */   Ac76 ac76;
/*     */   
/*     */   public void checkdy(Long aac001) throws AppException {
/*  29 */     HBSession sess = HBUtil.getHBSession();
/*  30 */     List<Ac75> ac75list = sess.createQuery("from Ac75 where aac001=" + aac001 + " and aae100='1' " + 
/*  31 */         "and aae016='1' ").list();
/*  32 */     if (ac75list.size() < 1)
/*  33 */       throw new AppException("璇ヤ汉鍛樻湭鍔炵悊杩戜翰灞炴姢鐞嗗緟閬?); 
/*  34 */     if (ac75list.size() > 1) {
/*  35 */       throw new AppException("璇ヤ汉鍛樻湁澶氭潯閲嶅淇℃伅锛岃鑱旂郴绠＄悊鍛?);
/*     */     }
/*     */   }
/*     */   
/*     */   public Long save(RelativeNursingReplaceForm dto) throws AppException {
/*  40 */     HBSession sess = HBUtil.getHBSession();
/*  41 */     Ac75 ac75 = (Ac75)sess.createQuery("from Ac75 where aac001=" + dto.getAac001() + " and aae100='1' " + 
/*  42 */         "and aae016='1' ").uniqueResult();
/*     */     
/*  44 */     SysCal syscal = new SysCal();
/*  45 */     Ac76 ac76 = new Ac76();
/*  46 */     BeanUtil.propertyCopy(dto, ac76);
/*  47 */     ac76.setAae002(syscal.getPyym());
/*  48 */     ac76.setAaz159(ac75.getAaz159());
/*  49 */     ac76.setEae003("27");
/*  50 */     ac76.setEac059("2703");
/*  51 */     sess.save(ac76);
/*  52 */     ac76.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  53 */     ac76.setAae036(new Date());
/*  54 */     ac76.setAae016("0");
/*  55 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  61 */     HBSession sess = HBUtil.getHBSession();
/*  62 */     this.acd1 = (Acd1)sess.createQuery("from Acd1 where aaz308=" + aaz308).uniqueResult();
/*  63 */     this.acd2 = (Acd2)sess.createQuery("from Acd2 where aaz308=" + aaz308).uniqueResult();
/*     */   }
/*     */ 
/*     */   
/*     */   public void load1(Long aaz308) throws AppException {
/*  68 */     HBSession sess = HBUtil.getHBSession();
/*  69 */     this.ac76 = (Ac76)sess.get(Ac76.class, aaz308);
/*  70 */     this.ac75 = (Ac75)sess.createQuery("from Ac75 where aaz308=" + aaz308).uniqueResult();
/*  71 */     this.ac75_old = 
/*  72 */       (Ac75)sess.createQuery("from Ac75 where aac001=" + this.ac75.getAac001() + " and aae100='1' and aae016='1'").uniqueResult();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/*  78 */     HBSession sess = HBUtil.getHBSession();
/*  79 */     SysCal syscal = new SysCal();
/*  80 */     Long eaz047 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAZ047")));
/*  81 */     Ac82 ac82 = new Ac82();
/*  82 */     Long eaz070 = null;
/*  83 */     Long eaz035 = null;
/*  84 */     eaz070 = new Long(HBUtil.getSequence("SQ_EAZ070"));
/*  85 */     eaz035 = Long.valueOf(0L);
/*  86 */     if (this.acd1 != null) {
/*  87 */       BeanUtil.propertyCopy(this.acd1, ac82);
/*  88 */       ac82.setEaz070(eaz070);
/*  89 */       ac82.setEaz035(eaz035);
/*  90 */       ac82.setEaz047(eaz047);
/*  91 */       ac82.setEae014("1");
/*  92 */       ac82.setEic013(Double.valueOf(0.0D));
/*  93 */       ac82.setAae002(syscal.getPyym());
/*  94 */       Ac83 ac83 = new Ac83();
/*  95 */       BeanUtil.propertyCopy(this.acd2, ac83);
/*  96 */       ac83.setEaz047(eaz047);
/*  97 */       ac83.setAaa036(this.acd2.getId().getAaa036());
/*  98 */       ac83.setEaz048(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAZ048"))));
/*  99 */       ac83.setEac064(this.acd2.getAae041());
/* 100 */       ac83.setAae019(this.acd2.getEac063());
/* 101 */       sess.save(ac82);
/* 102 */       sess.save(ac83);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit1() throws AppException {
/* 108 */     HBSession sess = HBUtil.getHBSession();
/* 109 */     this.ac76.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 110 */     this.ac76.setAae015(new Date());
/* 111 */     this.ac76.setAae016("1");
/* 112 */     sess.update(this.ac76);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\RelativeNursingReplaceBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
