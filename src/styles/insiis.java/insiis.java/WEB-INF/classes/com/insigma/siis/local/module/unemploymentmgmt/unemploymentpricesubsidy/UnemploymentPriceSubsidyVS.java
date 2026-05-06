/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.unemploymentpricesubsidy;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.unemployment.bs.BenefitBatchApplyRegBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentPriceSubsidyBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentPriceSubsidyDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UnemploymentPriceSubsidyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<UnemploymentPriceSubsidyDTO> retrivePerson(String eab009, String eab030, String zzz999, String eae008) throws AppException {
/* 20 */     return (new UnemploymentPriceSubsidyBS()).retrivePerson(eab009, eab030, zzz999, eae008);
/*    */   }
/*    */   
/*    */   public void dochanges(Long aae002, String eab036) throws AppException {
/* 24 */     UnemploymentPriceSubsidyBS BS = new UnemploymentPriceSubsidyBS();
/* 25 */     BS.dochanges(aae002, eab036);
/*    */   }
/*    */   
/*    */   public void payBalance(Long aae002, String eab036) throws AppException {
/* 29 */     UnemploymentPriceSubsidyBS BS = new UnemploymentPriceSubsidyBS();
/* 30 */     BS.payBalance(aae002, eab036);
/*    */   }
/*    */   
/*    */   public void rollback(Long aae002, String eab036) throws AppException {
/* 34 */     UnemploymentPriceSubsidyBS BS = new UnemploymentPriceSubsidyBS();
/* 35 */     BS.rollback(aae002, eab036);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String searchStreet(String aae011) throws AppException {
/* 44 */     return (new BenefitBatchApplyRegBS()).searchStreet(aae011);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgm\\unemploymentpricesubsidy\UnemploymentPriceSubsidyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
