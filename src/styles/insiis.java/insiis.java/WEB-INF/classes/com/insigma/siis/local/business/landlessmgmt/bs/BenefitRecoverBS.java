/*     */ package WEB.com.insigma.siis.local.business.landlessmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd7;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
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
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001, Long eac061) throws AppException {
/*  37 */     HBSession sess = HBUtil.getHBSession();
/*  38 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  39 */     Query query = sess.createQuery(hql);
/*  40 */     query.setLong("aac001", aac001.longValue());
/*  41 */     query.setString("eae003", "13");
/*  42 */     List<Ac60> list = query.list();
/*     */     
/*  44 */     if (list.isEmpty()) {
/*  45 */       throw new AppException("璇ヤ汉鍛樹笉鏄湡淇濋€€浼戜汉鍛?涓嶈兘鍔炵悊鎭㈠!");
/*     */     }
/*     */     
/*  48 */     Ac60 ac60 = list.get(0);
/*     */ 
/*     */     
/*  51 */     if (!ac60.getAae116().equals("1")) {
/*  52 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佷笉鏄殏鍋滃彂鏀撅紒");
/*     */     }
/*     */     
/*  55 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/*     */     
/*  57 */     hql = "from Ic10 ic where ic.id.aac001=:aac001 and ic.id.aae140='13'";
/*  58 */     query = sess.createQuery(hql);
/*  59 */     query.setLong("aac001", aac001.longValue());
/*  60 */     Ic10 ic10 = (Ic10)query.uniqueResult();
/*     */     
/*  62 */     SysCal sysCal = new SysCal();
/*  63 */     int date = DateUtil.addMonths(sysCal.getPjym().intValue(), 1);
/*     */ 
/*     */     
/*  66 */     Long pauseDate = null;
/*     */     
/*  68 */     hql = "from Acd7 a where a.aac001=:aac001 and a.eae003='13' order by a.aaz002 desc";
/*  69 */     query = sess.createQuery(hql);
/*  70 */     query.setLong("aac001", aac001.longValue());
/*  71 */     List<Acd7> l = query.list();
/*     */     
/*  73 */     if (l.isEmpty()) {
/*  74 */       pauseDate = Long.valueOf(date);
/*     */     } else {
/*  76 */       pauseDate = ((Acd7)l.get(0)).getEac061();
/*     */     } 
/*     */     
/*  79 */     benefitChangedDTO.setAaz001(ac60.getAaz001());
/*  80 */     benefitChangedDTO.setAic162(DateUtil.formatDate(ic10.getAic162()));
/*  81 */     benefitChangedDTO.setEae007(ac60.getEae007());
/*  82 */     benefitChangedDTO.setAic165(ic10.getAic165());
/*  83 */     benefitChangedDTO.setEic009(ic10.getEic009());
/*  84 */     benefitChangedDTO.setAaz159(ac60.getAaz159());
/*     */     
/*  86 */     if (eac061 == null) {
/*  87 */       benefitChangedDTO.setEac061(pauseDate);
/*     */     } else {
/*  89 */       benefitChangedDTO.setEac061(eac061);
/*     */     } 
/*     */     
/*  92 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='13')";
/*     */     
/*  94 */     query = sess.createQuery(hql);
/*  95 */     query.setLong("aac001", aac001.longValue());
/*  96 */     List<Ac61> list_ac61 = query.list();
/*     */ 
/*     */     
/*  99 */     List<OnceBenefitItemDTO> items = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 101 */     for (Ac61 ac61 : list_ac61) {
/* 102 */       if (ac61.getAaa036().equals("130001")) {
/* 103 */         benefitChangedDTO.setElc001(ac61.getAae019());
/* 104 */       } else if (ac61.getAaa036().equals("130002")) {
/* 105 */         benefitChangedDTO.setElc002(ac61.getAae019());
/*     */       } 
/*     */       
/* 108 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 109 */       onceBenefitItemDTO.setAaa036(ac61.getAaa036());
/* 110 */       onceBenefitItemDTO.setAaa037(BenefitPayBS.getFixBenefitItem(ac61.getAaa036()).getAaa037());
/* 111 */       onceBenefitItemDTO.setAae019(ac61.getAae019());
/* 112 */       onceBenefitItemDTO.setAae042(null);
/* 113 */       if (eac061 == null) {
/* 114 */         onceBenefitItemDTO.setAae041(pauseDate);
/*     */       } else {
/* 116 */         onceBenefitItemDTO.setAae041(eac061);
/*     */       } 
/* 118 */       items.add(onceBenefitItemDTO);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 123 */     BenefitPayBS.calcOnceBenefit(aac001, items);
/*     */ 
/*     */     
/* 126 */     benefitChangedDTO.setEac062(((OnceBenefitItemDTO)items.get(0)).getEac062());
/*     */     
/* 128 */     benefitChangedDTO.setEac063(Double.valueOf(Arith.round(Arith.mul(benefitChangedDTO.getEic009().doubleValue(), benefitChangedDTO.getEac062().longValue()), 2)));
/*     */     
/* 130 */     return benefitChangedDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landlessmgmt\bs\BenefitRecoverBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
