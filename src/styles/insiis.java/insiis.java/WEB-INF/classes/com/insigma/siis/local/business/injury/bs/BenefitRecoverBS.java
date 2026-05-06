/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd7;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitRecoverDTO;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc01;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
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
/*     */ public class BenefitRecoverBS
/*     */   extends BenefitChangeEventBS
/*     */ {
/*     */   public BenefitRecoverDTO loadBasicMessage(Long aac001, Long eac061) throws AppException {
/*  37 */     HBSession sess = HBUtil.getHBSession();
/*  38 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  39 */     Query query = sess.createQuery(hql);
/*  40 */     query.setLong("aac001", aac001.longValue());
/*  41 */     query.setString("eae003", "30");
/*  42 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/*     */     
/*  44 */     if (ac60 == null) {
/*  45 */       throw new AppException("璇ヤ汉鍛樹笉鏄伐浼ゅ畾鏈熶韩鍙椾汉鍛橈紒");
/*     */     }
/*     */ 
/*     */     
/*  49 */     if (!ac60.getAae116().equals("1")) {
/*  50 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佷笉鏄殏鍋滃彂鏀撅紒");
/*     */     }
/*     */     
/*  53 */     hql = "from Lc01 lc where lc.aac001=:aac001";
/*  54 */     query = sess.createQuery(hql);
/*  55 */     query.setLong("aac001", aac001.longValue());
/*  56 */     Lc01 lc01 = (Lc01)query.uniqueResult();
/*     */     
/*  58 */     SysCal sysCal = new SysCal();
/*  59 */     int date = DateUtil.addMonths(sysCal.getPjym().intValue(), 1);
/*     */ 
/*     */     
/*  62 */     Long pauseDate = null;
/*     */     
/*  64 */     hql = "from Acd7 a where a.aac001=:aac001 and a.eae003='30' order by a.aaz002 desc";
/*  65 */     query = sess.createQuery(hql);
/*  66 */     query.setLong("aac001", aac001.longValue());
/*  67 */     List<Acd7> l = query.list();
/*     */     
/*  69 */     if (l.isEmpty()) {
/*  70 */       pauseDate = Long.valueOf(date);
/*     */     } else {
/*  72 */       pauseDate = ((Acd7)l.get(0)).getEac061();
/*     */     } 
/*     */     
/*  75 */     BenefitRecoverDTO benefitRecoverDTO = new BenefitRecoverDTO();
/*  76 */     benefitRecoverDTO.setAaz001(ac60.getAaz001());
/*  77 */     benefitRecoverDTO.setAaz159(ac60.getAaz159());
/*  78 */     benefitRecoverDTO.setAla040(lc01.getAla040());
/*  79 */     benefitRecoverDTO.setAlc020(DateUtil.formatDate(lc01.getAlc020()));
/*  80 */     benefitRecoverDTO.setAlc060(lc01.getAlc060());
/*  81 */     benefitRecoverDTO.setEae007(ac60.getEae007().toString());
/*  82 */     if (eac061 == null) {
/*  83 */       benefitRecoverDTO.setEac061(pauseDate);
/*     */     } else {
/*  85 */       benefitRecoverDTO.setEac061(eac061);
/*     */     } 
/*  87 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='30')";
/*  88 */     query = sess.createQuery(hql);
/*  89 */     query.setLong("aac001", aac001.longValue());
/*  90 */     List<Ac61> list = query.list();
/*     */ 
/*     */     
/*  93 */     List<OnceBenefitItemDTO> items = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/*  95 */     for (Ac61 ac : list) {
/*     */       
/*  97 */       hql = "from Aa17 a where a.aaa036=:aaa036";
/*  98 */       query = sess.createQuery(hql);
/*  99 */       query.setString("aaa036", ac.getAaa036());
/* 100 */       Aa17 aa17 = (Aa17)query.uniqueResult();
/*     */       
/* 102 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 103 */       onceBenefitItemDTO.setAaa036(ac.getAaa036());
/* 104 */       onceBenefitItemDTO.setAaa037(aa17.getAaa037());
/* 105 */       onceBenefitItemDTO.setAae019(ac.getAae019());
/* 106 */       onceBenefitItemDTO.setAae042(null);
/* 107 */       if (eac061 == null) {
/* 108 */         onceBenefitItemDTO.setAae041(pauseDate);
/*     */       } else {
/* 110 */         onceBenefitItemDTO.setAae041(eac061);
/*     */       } 
/* 112 */       items.add(onceBenefitItemDTO);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 117 */     benefitRecoverDTO.setEac046(BenefitPayBS.calcOnceBenefit(aac001, items));
/* 118 */     benefitRecoverDTO.setList(items);
/*     */     
/* 120 */     return benefitRecoverDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\BenefitRecoverBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
