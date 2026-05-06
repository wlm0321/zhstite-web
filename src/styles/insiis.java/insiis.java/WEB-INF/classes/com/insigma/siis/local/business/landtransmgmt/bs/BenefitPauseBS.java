/*    */ package WEB.com.insigma.siis.local.business.landtransmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.DateUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*    */ import com.insigma.siis.local.business.landtransmgmt.bs.BenefitChangedDTO;
/*    */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*    */ import com.insigma.siis.local.util.SysCal;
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
/*    */ 
/*    */ public class BenefitPauseBS
/*    */   extends BenefitChangeEventBS
/*    */ {
/*    */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/* 33 */     HBSession sess = HBUtil.getHBSession();
/* 34 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/* 35 */     Query query = sess.createQuery(hql);
/* 36 */     query.setLong("aac001", aac001.longValue());
/* 37 */     query.setString("eae003", "15");
/* 38 */     List<Ac60> list = query.list();
/*    */     
/* 40 */     if (list.isEmpty()) {
/* 41 */       throw new AppException("璇ヤ汉鍛樹笉鏄湡鍦版祦杞€€浼戜汉鍛?涓嶈兘鍔炵悊鏆傚仠!");
/*    */     }
/*    */     
/* 44 */     Ac60 ac60 = list.get(0);
/*    */ 
/*    */     
/* 47 */     if (!ac60.getAae116().equals("0")) {
/* 48 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佷笉鏄甯稿彂鏀撅紒");
/*    */     }
/*    */     
/* 51 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/*    */     
/* 53 */     hql = "from Ic10 ic where ic.id.aac001=:aac001 and ic.id.aae140='15'";
/* 54 */     query = sess.createQuery(hql);
/* 55 */     query.setLong("aac001", aac001.longValue());
/* 56 */     Ic10 ic10 = (Ic10)query.uniqueResult();
/*    */     
/* 58 */     benefitChangedDTO.setAaz001(ac60.getAaz001());
/* 59 */     benefitChangedDTO.setAic162(DateUtil.formatDate(ic10.getAic162()));
/* 60 */     benefitChangedDTO.setEae007(ac60.getEae007());
/* 61 */     benefitChangedDTO.setAic165(ic10.getAic165());
/* 62 */     benefitChangedDTO.setEic009(ic10.getEic009());
/* 63 */     benefitChangedDTO.setAaz159(ac60.getAaz159());
/*    */     
/* 65 */     SysCal sysCal = new SysCal();
/* 66 */     int date = DateUtil.addMonths(sysCal.getPjym().intValue(), 1);
/*    */     
/* 68 */     benefitChangedDTO.setEac061(Long.valueOf(date));
/*    */     
/* 70 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='15')";
/*    */     
/* 72 */     query = sess.createQuery(hql);
/* 73 */     query.setLong("aac001", aac001.longValue());
/* 74 */     List<Ac61> list_ac61 = query.list();
/*    */     
/* 76 */     for (Ac61 ac61 : list_ac61) {
/* 77 */       if (ac61.getAaa036().equals("150001")) {
/* 78 */         benefitChangedDTO.setElc001(ac61.getAae019()); continue;
/* 79 */       }  if (ac61.getAaa036().equals("150002")) {
/* 80 */         benefitChangedDTO.setElc002(ac61.getAae019());
/*    */       }
/*    */     } 
/*    */     
/* 84 */     return benefitChangedDTO;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landtransmgmt\bs\BenefitPauseBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
