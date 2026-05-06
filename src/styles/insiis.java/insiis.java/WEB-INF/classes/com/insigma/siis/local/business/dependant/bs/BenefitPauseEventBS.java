/*    */ package WEB.com.insigma.siis.local.business.dependant.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*    */ import com.insigma.siis.local.business.dependant.bs.BenefitPauseDTO;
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
/*    */ public class BenefitPauseEventBS
/*    */   extends BenefitChangeEventBS
/*    */ {
/*    */   private BenefitPauseDTO benefitPauseDTO;
/*    */   
/*    */   public BenefitPauseDTO canChange(Long aac001) throws AppException {
/* 27 */     Query query = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('90','91','92','93')");
/* 28 */     query.setLong("aac001", aac001.longValue());
/* 29 */     List<Ac60> Ac60Lst = query.list();
/* 30 */     if (Ac60Lst.isEmpty()) {
/* 31 */       throw new AppException("璇ヤ汉鍛樹笉浜彈绀句細鏁戝姪寰呴亣锛?);
/*    */     }
/* 33 */     if (((Ac60)Ac60Lst.get(0)).getAae116().equals("1")) {
/* 34 */       throw new AppException("璇ヤ汉鍛樺浜庢殏鍋滅姸鎬侊紒");
/*    */     }
/* 36 */     if (((Ac60)Ac60Lst.get(0)).getAae116().equals("2")) {
/* 37 */       throw new AppException("璇ヤ汉鍛樺浜庣粓姝㈢姸鎬侊紒");
/*    */     }
/*    */     
/* 40 */     this.benefitPauseDTO = new BenefitPauseDTO();
/* 41 */     this.benefitPauseDTO.setEae003(((Ac60)Ac60Lst.get(0)).getId().getEae003());
/* 42 */     this.benefitPauseDTO.setAaz001(((Ac60)Ac60Lst.get(0)).getAaz001());
/* 43 */     this.benefitPauseDTO.setEac059("2001");
/* 44 */     this.benefitPauseDTO.setAaz159(((Ac60)Ac60Lst.get(0)).getAaz159());
/* 45 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItems(aac001, ((Ac60)Ac60Lst.get(0)).getId().getEae003());
/* 46 */     for (int i = 0; i < oldLst.size(); i++) {
/* 47 */       String aaa036 = ((FixBenefitItemDTO)oldLst.get(i)).getAaa036();
/* 48 */       Query aa17Query = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where t.aaa036=:aaa036");
/* 49 */       aa17Query.setString("aaa036", aaa036);
/* 50 */       String aaa037 = aa17Query.list().get(0);
/* 51 */       ((FixBenefitItemDTO)oldLst.get(i)).setAaa037(aaa037);
/*    */     } 
/* 53 */     this.benefitPauseDTO.setOldLst(oldLst);
/* 54 */     return this.benefitPauseDTO;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\dependant\bs\BenefitPauseEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
