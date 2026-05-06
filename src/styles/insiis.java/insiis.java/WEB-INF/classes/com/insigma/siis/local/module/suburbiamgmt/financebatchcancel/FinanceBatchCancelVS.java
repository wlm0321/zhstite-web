/*    */ package WEB.com.insigma.siis.local.module.suburbiamgmt.financebatchcancel;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.FinanceBatchCancelBS;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.financebatchcancel.FinanceBatchCancelDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FinanceBatchCancelVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData querySendInfo(Long aaz001, Long begin, Long end, int start, int limit) throws AppException {
/* 15 */     FinanceBatchCancelBS bs = new FinanceBatchCancelBS();
/* 16 */     return bs.querySendInfo(aaz001, begin, end, start, limit);
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(FinanceBatchCancelDTO dto) throws AppException {
/* 21 */     FinanceBatchCancelBS bs = new FinanceBatchCancelBS();
/* 22 */     bs.save(dto.getAaz001(), dto.getBegin(), dto.getEnd());
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\financebatchcancel\FinanceBatchCancelVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
