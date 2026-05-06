/*    */ package WEB.com.insigma.siis.local.business.dependant.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*    */ import com.insigma.siis.local.business.dependant.bs.BenefitTerminateDTO;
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
/*    */ public class BenefitTerminateEventBS
/*    */   extends BenefitChangeEventBS
/*    */ {
/*    */   private BenefitTerminateDTO benefitTerminateDTO;
/*    */   
/*    */   public BenefitTerminateDTO canChange(Long aac001) throws AppException {
/* 30 */     Query query = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('90','91','92','93')");
/* 31 */     query.setLong("aac001", aac001.longValue());
/* 32 */     List<Ac60> Ac60Lst = query.list();
/* 33 */     if (Ac60Lst.isEmpty()) {
/* 34 */       throw new AppException("璇ヤ汉鍛樹笉浜彈渚涘吇寰呴亣锛?);
/*    */     }
/* 36 */     if (((Ac60)Ac60Lst.get(0)).getAae116().equals("2")) {
/* 37 */       throw new AppException("璇ヤ汉鍛樺浜庣粓姝㈢姸鎬侊紒");
/*    */     }
/*    */ 
/*    */     
/* 41 */     this.benefitTerminateDTO = new BenefitTerminateDTO();
/* 42 */     this.benefitTerminateDTO.setAae116(((Ac60)Ac60Lst.get(0)).getAae116());
/* 43 */     this.benefitTerminateDTO.setEae003(((Ac60)Ac60Lst.get(0)).getId().getEae003());
/* 44 */     this.benefitTerminateDTO.setAaz001(((Ac60)Ac60Lst.get(0)).getAaz001());
/* 45 */     this.benefitTerminateDTO.setEac059("2003");
/* 46 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItems(aac001, ((Ac60)Ac60Lst.get(0)).getId().getEae003());
/* 47 */     for (int i = 0; i < oldLst.size(); i++) {
/* 48 */       String aaa036 = ((FixBenefitItemDTO)oldLst.get(i)).getAaa036();
/* 49 */       Query aa17Query = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where t.aaa036=:aaa036");
/* 50 */       aa17Query.setString("aaa036", aaa036);
/* 51 */       String aaa037 = aa17Query.list().get(0);
/* 52 */       ((FixBenefitItemDTO)oldLst.get(i)).setAaa037(aaa037);
/*    */     } 
/* 54 */     Long aaz159 = new Long(0L);
/* 55 */     Query aaz159Query = HBUtil.getHBSession().createQuery("select t.aaz159 from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('90','91','92','93')");
/* 56 */     aaz159Query.setLong("aac001", aac001.longValue());
/* 57 */     List<Long> aaz159Lst = aaz159Query.list();
/* 58 */     if (!aaz159Lst.isEmpty()) {
/* 59 */       aaz159 = aaz159Lst.get(0);
/*    */     } else {
/*    */       
/* 62 */       throw new AppException("璇ヤ汉鍛樹笉浜彈渚涘吇寰呴亣!");
/*    */     } 
/* 64 */     this.benefitTerminateDTO.setAaz159(aaz159);
/* 65 */     this.benefitTerminateDTO.setOldLst(oldLst);
/* 66 */     return this.benefitTerminateDTO;
/*    */   }
/*    */   public void audit() throws AppException {
/* 69 */     super.audit();
/*    */     
/* 71 */     BenefitChangeDTO benefitChangeDTO = getBenefitChangeDTO();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\dependant\bs\BenefitTerminateEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
