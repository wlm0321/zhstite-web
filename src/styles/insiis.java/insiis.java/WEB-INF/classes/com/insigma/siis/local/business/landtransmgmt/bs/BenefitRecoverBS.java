/*     */ package WEB.com.insigma.siis.local.business.landtransmgmt.bs;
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
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.BenefitChangedDTO;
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
/*     */ 
/*     */ public class BenefitRecoverBS
/*     */   extends BenefitChangeEventBS
/*     */ {
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001, Long eac061) throws AppException {
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*  39 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  40 */     Query query = sess.createQuery(hql);
/*  41 */     query.setLong("aac001", aac001.longValue());
/*  42 */     query.setString("eae003", "15");
/*  43 */     List<Ac60> list = query.list();
/*     */     
/*  45 */     if (list.isEmpty()) {
/*  46 */       throw new AppException("璇ヤ汉鍛樹笉鏄湡鍦版祦杞吇鑰侀€€浼戜汉鍛?涓嶈兘鍔炵悊鎭㈠!");
/*     */     }
/*     */     
/*  49 */     Ac60 ac60 = list.get(0);
/*     */ 
/*     */     
/*  52 */     if (!ac60.getAae116().equals("1")) {
/*  53 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佷笉鏄殏鍋滃彂鏀撅紒");
/*     */     }
/*     */     
/*  56 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/*     */     
/*  58 */     hql = "from Ic10 ic where ic.id.aac001=:aac001 and ic.id.aae140='15'";
/*  59 */     query = sess.createQuery(hql);
/*  60 */     query.setLong("aac001", aac001.longValue());
/*  61 */     Ic10 ic10 = (Ic10)query.uniqueResult();
/*     */     
/*  63 */     SysCal sysCal = new SysCal();
/*  64 */     int date = DateUtil.addMonths(sysCal.getPjym().intValue(), 1);
/*     */ 
/*     */     
/*  67 */     Long pauseDate = null;
/*     */     
/*  69 */     hql = "from Acd7 a where a.aac001=:aac001 and a.eae003='15' order by a.aaz002 desc";
/*  70 */     query = sess.createQuery(hql);
/*  71 */     query.setLong("aac001", aac001.longValue());
/*  72 */     List<Acd7> l = query.list();
/*     */     
/*  74 */     if (l.isEmpty()) {
/*  75 */       pauseDate = Long.valueOf(date);
/*     */     } else {
/*  77 */       pauseDate = ((Acd7)l.get(0)).getEac061();
/*     */     } 
/*     */     
/*  80 */     benefitChangedDTO.setAaz001(ac60.getAaz001());
/*  81 */     benefitChangedDTO.setAic162(DateUtil.formatDate(ic10.getAic162()));
/*  82 */     benefitChangedDTO.setEae007(ac60.getEae007());
/*  83 */     benefitChangedDTO.setAic165(ic10.getAic165());
/*  84 */     benefitChangedDTO.setEic009(ic10.getEic009());
/*  85 */     benefitChangedDTO.setAaz159(ac60.getAaz159());
/*     */     
/*  87 */     if (eac061 == null) {
/*  88 */       benefitChangedDTO.setEac061(pauseDate);
/*     */     } else {
/*  90 */       benefitChangedDTO.setEac061(eac061);
/*     */     } 
/*     */     
/*  93 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='15')";
/*     */     
/*  95 */     query = sess.createQuery(hql);
/*  96 */     query.setLong("aac001", aac001.longValue());
/*  97 */     List<Ac61> list_ac61 = query.list();
/*     */ 
/*     */     
/* 100 */     List<OnceBenefitItemDTO> items = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 102 */     for (Ac61 ac61 : list_ac61) {
/* 103 */       if (ac61.getAaa036().equals("150001")) {
/* 104 */         benefitChangedDTO.setElc001(ac61.getAae019());
/* 105 */       } else if (ac61.getAaa036().equals("150002")) {
/* 106 */         benefitChangedDTO.setElc002(ac61.getAae019());
/*     */       } 
/*     */       
/* 109 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 110 */       onceBenefitItemDTO.setAaa036(ac61.getAaa036());
/* 111 */       onceBenefitItemDTO.setAaa037(BenefitPayBS.getFixBenefitItem(ac61.getAaa036()).getAaa037());
/* 112 */       onceBenefitItemDTO.setAae019(ac61.getAae019());
/* 113 */       onceBenefitItemDTO.setAae042(null);
/* 114 */       if (eac061 == null) {
/* 115 */         onceBenefitItemDTO.setAae041(pauseDate);
/*     */       } else {
/* 117 */         onceBenefitItemDTO.setAae041(eac061);
/*     */       } 
/* 119 */       items.add(onceBenefitItemDTO);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 124 */     BenefitPayBS.calcOnceBenefit(aac001, items);
/*     */ 
/*     */     
/* 127 */     benefitChangedDTO.setEac062(((OnceBenefitItemDTO)items.get(0)).getEac062());
/*     */     
/* 129 */     benefitChangedDTO.setEac063(Double.valueOf(Arith.round(Arith.mul(benefitChangedDTO.getEic009().doubleValue(), benefitChangedDTO.getEac062().longValue()), 2)));
/*     */     
/* 131 */     return benefitChangedDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landtransmgmt\bs\BenefitRecoverBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
