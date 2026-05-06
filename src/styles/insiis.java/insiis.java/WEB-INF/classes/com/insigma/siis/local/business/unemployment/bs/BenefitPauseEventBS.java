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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitPauseEventBS
/*    */   extends BenefitChangeEventBS
/*    */ {
/*    */   public UnemploymentPauseDTO canChange(Long aac001) throws AppException {
/* 32 */     Query queryAc60 = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('50')");
/* 33 */     queryAc60.setLong("aac001", aac001.longValue());
/* 34 */     List<Ac60> Ac60Lst = queryAc60.list();
/* 35 */     if (Ac60Lst.isEmpty()) {
/* 36 */       throw new AppException("璇ヤ汉鍛樹笉浜彈澶变笟寰呴亣锛?);
/*    */     }
/* 38 */     if (((Ac60)Ac60Lst.get(0)).getAae116().equals("1")) {
/* 39 */       throw new AppException("璇ヤ汉鍛樺浜庢殏鍋滅姸鎬侊紒");
/*    */     }
/* 41 */     if (((Ac60)Ac60Lst.get(0)).getAae116().equals("2")) {
/* 42 */       throw new AppException("璇ヤ汉鍛樺浜庣粓姝㈢姸鎬侊紒");
/*    */     }
/*    */     
/* 45 */     Long eae007 = ((Ac60)Ac60Lst.get(0)).getEae007();
/*    */ 
/*    */     
/* 48 */     Long eae008 = ((Ac60)Ac60Lst.get(0)).getEae008();
/*    */     
/* 50 */     SysCal syscal = new SysCal();
/* 51 */     int eac061 = 0;
/* 52 */     eac061 = DateUtil.addMonths(syscal.getPjym().intValue(), 1);
/*    */     
/* 54 */     Query queryJc10 = HBUtil.getHBSession().createQuery("from Jc10 where aac001=:aac001 ");
/* 55 */     queryJc10.setLong("aac001", aac001.longValue());
/* 56 */     List<Jc10> Jc10Lst = queryJc10.list();
/* 57 */     UnemploymentPauseDTO unemploymentPauseDTO = new UnemploymentPauseDTO();
/* 58 */     unemploymentPauseDTO.setEae007(eae007);
/* 59 */     unemploymentPauseDTO.setEae008(eae008);
/* 60 */     unemploymentPauseDTO.setAjc076(((Jc10)Jc10Lst.get(0)).getAjc076());
/* 61 */     unemploymentPauseDTO.setAjc151(((Jc10)Jc10Lst.get(0)).getAjc151());
/* 62 */     unemploymentPauseDTO.setAjc097(((Jc10)Jc10Lst.get(0)).getAjc097());
/* 63 */     unemploymentPauseDTO.setEac061(eac061);
/*    */     
/* 65 */     return unemploymentPauseDTO;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\BenefitPauseEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
