/*    */ package WEB.com.insigma.siis.local.business.injury.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.DateUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*    */ import com.insigma.siis.local.business.injury.bs.BenefitPauseDTO;
/*    */ import com.insigma.siis.local.business.injury.bs.BenefitPauseItemDTO;
/*    */ import com.insigma.siis.local.business.injury.entity.Lc01;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitPauseBS
/*    */   extends BenefitChangeEventBS
/*    */ {
/*    */   public BenefitPauseDTO loadBasicMessage(Long aac001) throws AppException {
/* 35 */     HBSession sess = HBUtil.getHBSession();
/* 36 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/* 37 */     Query query = sess.createQuery(hql);
/* 38 */     query.setLong("aac001", aac001.longValue());
/* 39 */     query.setString("eae003", "30");
/* 40 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/*    */     
/* 42 */     if (ac60 == null) {
/* 43 */       throw new AppException("璇ヤ汉鍛樹笉鏄伐浼ゅ畾鏈熶韩鍙椾汉鍛橈紒");
/*    */     }
/*    */ 
/*    */     
/* 47 */     if (!ac60.getAae116().equals("0")) {
/* 48 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佷笉鏄甯稿彂鏀撅紒");
/*    */     }
/*    */     
/* 51 */     hql = "from Lc01 lc where lc.aac001=:aac001";
/* 52 */     query = sess.createQuery(hql);
/* 53 */     query.setLong("aac001", aac001.longValue());
/* 54 */     Lc01 lc01 = (Lc01)query.uniqueResult();
/*    */     
/* 56 */     SysCal sysCal = new SysCal();
/* 57 */     int date = DateUtil.addMonths(sysCal.getPjym().intValue(), 1);
/*    */     
/* 59 */     BenefitPauseDTO benefitPauseDTO = new BenefitPauseDTO();
/* 60 */     benefitPauseDTO.setAlc020(DateUtil.formatDate(lc01.getAlc020()));
/* 61 */     benefitPauseDTO.setAla040(lc01.getAla040());
/* 62 */     benefitPauseDTO.setAlc060(lc01.getAlc060());
/* 63 */     benefitPauseDTO.setEac061(Long.valueOf(date));
/*    */     
/* 65 */     benefitPauseDTO.setAaz001(ac60.getAaz001());
/* 66 */     benefitPauseDTO.setAaz159(ac60.getAaz159());
/*    */     
/* 68 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='30')";
/* 69 */     query = sess.createQuery(hql);
/* 70 */     query.setLong("aac001", aac001.longValue());
/* 71 */     List<Ac61> list = query.list();
/*    */ 
/*    */     
/* 74 */     List<BenefitPauseItemDTO> items = new ArrayList<BenefitPauseItemDTO>();
/*    */     
/* 76 */     for (Ac61 ac : list) {
/*    */       
/* 78 */       hql = "from Aa17 a where a.aaa036=:aaa036";
/* 79 */       query = sess.createQuery(hql);
/* 80 */       query.setString("aaa036", ac.getAaa036());
/* 81 */       Aa17 aa17 = (Aa17)query.uniqueResult();
/*    */       
/* 83 */       BenefitPauseItemDTO benefitPauseItemDTO = new BenefitPauseItemDTO();
/* 84 */       benefitPauseItemDTO.setAaa036(ac.getAaa036());
/* 85 */       benefitPauseItemDTO.setAaa037(aa17.getAaa037());
/* 86 */       benefitPauseItemDTO.setAae019(ac.getAae019());
/* 87 */       items.add(benefitPauseItemDTO);
/*    */     } 
/*    */     
/* 90 */     benefitPauseDTO.setList(items);
/*    */     
/* 92 */     return benefitPauseDTO;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\BenefitPauseBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
