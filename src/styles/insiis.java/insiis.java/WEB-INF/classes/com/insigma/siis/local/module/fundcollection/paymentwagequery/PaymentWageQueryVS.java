/*    */ package WEB.com.insigma.siis.local.module.fundcollection.paymentwagequery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.PaymentWageDeclareEventBS;
/*    */ import com.insigma.siis.local.module.fundcollection.paymentwagequery.PaymentWageQueryDTO;
/*    */ import java.util.List;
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
/*    */ public class PaymentWageQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData getOrgPaymentWageParaInfo(Long aaz001, int start, int limit) throws AppException {
/* 24 */     SearchDTO searchDTO = new SearchDTO();
/* 25 */     searchDTO.setStart(start);
/* 26 */     searchDTO.setLimit(limit);
/* 27 */     return (new PaymentWageDeclareEventBS()).getOrgPaymentWageParaInfo(aaz001, searchDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<PaymentWageQueryDTO> getPaymentWageParaInfoByAaz001(Long aaz001, String declareFlag) throws AppException {
/* 38 */     return (new PaymentWageDeclareEventBS()).getPaymentWageParaInfoByAaz001(aaz001, declareFlag);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\paymentwagequery\PaymentWageQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
