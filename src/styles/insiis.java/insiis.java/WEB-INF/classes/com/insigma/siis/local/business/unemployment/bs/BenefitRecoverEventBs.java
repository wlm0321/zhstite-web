/*    */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.DateUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*    */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentPauseDTO;
/*    */ import com.insigma.siis.local.business.unemployment.entity.Jc10;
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
/*    */ public class BenefitRecoverEventBs
/*    */   extends BenefitChangeEventBS
/*    */ {
/*    */   public UnemploymentPauseDTO canChange(Long aac001) throws AppException {
/* 28 */     Query queryAc60 = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('50')");
/* 29 */     queryAc60.setLong("aac001", aac001.longValue());
/* 30 */     List<Ac60> Ac60Lst = queryAc60.list();
/* 31 */     if (Ac60Lst.isEmpty()) {
/* 32 */       throw new AppException("璇ヤ汉鍛樹笉浜彈澶变笟寰呴亣锛?);
/*    */     }
/* 34 */     if (((Ac60)Ac60Lst.get(0)).getAae116().equals("0")) {
/* 35 */       throw new AppException("璇ヤ汉鍛樺凡缁忔槸姝ｅ父鍙戞斁锛?);
/*    */     }
/* 37 */     if (((Ac60)Ac60Lst.get(0)).getAae116().equals("2")) {
/* 38 */       throw new AppException("璇ヤ汉鍛樺浜庣粓姝㈢姸鎬侊紝涓嶈兘鎭㈠锛?);
/*    */     }
/*    */     
/* 41 */     Long eae007 = ((Ac60)Ac60Lst.get(0)).getEae007();
/*    */ 
/*    */     
/* 44 */     Long eae008 = ((Ac60)Ac60Lst.get(0)).getEae008();
/*    */     
/* 46 */     SysCal syscal = new SysCal();
/* 47 */     int eac061 = 0;
/* 48 */     eac061 = DateUtil.addMonths(syscal.getPjym().intValue(), 1);
/*    */     
/* 50 */     Query queryJc10 = HBUtil.getHBSession().createQuery("from Jc10 where aac001=:aac001 ");
/* 51 */     queryJc10.setLong("aac001", aac001.longValue());
/* 52 */     List<Jc10> Jc10Lst = queryJc10.list();
/* 53 */     UnemploymentPauseDTO unemploymentPauseDTO = new UnemploymentPauseDTO();
/* 54 */     unemploymentPauseDTO.setEae007(eae007);
/* 55 */     unemploymentPauseDTO.setEae008(eae008);
/* 56 */     unemploymentPauseDTO.setAjc076(((Jc10)Jc10Lst.get(0)).getAjc076());
/* 57 */     unemploymentPauseDTO.setAjc151(((Jc10)Jc10Lst.get(0)).getAjc151());
/* 58 */     unemploymentPauseDTO.setAjc097(((Jc10)Jc10Lst.get(0)).getAjc097());
/* 59 */     unemploymentPauseDTO.setEac061(eac061);
/*    */     
/* 61 */     return unemploymentPauseDTO;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\BenefitRecoverEventBs.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
