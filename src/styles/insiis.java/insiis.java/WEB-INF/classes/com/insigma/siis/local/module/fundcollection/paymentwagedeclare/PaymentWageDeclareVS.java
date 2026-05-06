/*    */ package WEB.com.insigma.siis.local.module.fundcollection.paymentwagedeclare;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.PaymentWageDeclareDTO;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.PaymentWageDeclareEventBS;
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
/*    */ public class PaymentWageDeclareVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PaymentWageDeclareDTO getPersonPaymentInfo(Long aac001) throws AppException {
/* 23 */     return (new PaymentWageDeclareEventBS()).getPersonPaymentInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public PageQueryData getOrgPaymentWageDeclareInfo(Long aaz001, int start, int limit) throws AppException {
/* 32 */     SearchDTO searchDTO = new SearchDTO();
/* 33 */     searchDTO.setStart(start);
/* 34 */     searchDTO.setLimit(limit);
/* 35 */     return (new PaymentWageDeclareEventBS()).getPaymentDelclareInfo(aaz001, searchDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void savePaymentWageDeclare() throws AppException {
/* 43 */     (new PaymentWageDeclareEventBS()).savePaymentWageDeclare();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\paymentwagedeclare\PaymentWageDeclareVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
