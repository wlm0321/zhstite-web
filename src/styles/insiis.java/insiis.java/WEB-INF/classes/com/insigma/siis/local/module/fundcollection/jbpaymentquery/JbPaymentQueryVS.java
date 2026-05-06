/*    */ package WEB.com.insigma.siis.local.module.fundcollection.jbpaymentquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*    */ import com.insigma.siis.local.util.DateUtil;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JbPaymentQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public ArchiveQueryDTO getInsureCollectInfo(Long aac001, String aae140, String aae003beg, String aae003end, String aae078, String aac008, String aae017) throws AppException {
/* 32 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 33 */     Long aae003begin = null;
/* 34 */     Long aae003en = null;
/* 35 */     if (aae003beg != null && !aae003beg.equalsIgnoreCase("")) {
/* 36 */       aae003begin = DateUtil.strDateToNum(aae003beg);
/*    */     }
/* 38 */     if (aae003end != null && !aae003end.equalsIgnoreCase("")) {
/* 39 */       aae003en = DateUtil.strDateToNum(aae003end);
/*    */     }
/* 41 */     return bs.getInsureCollectInfotwo(aac001, aae140, aae003begin, aae003en, aae078, aac008, aae017);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\jbpaymentquery\JbPaymentQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
