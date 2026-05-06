/*    */ package WEB.com.insigma.siis.local.module.financemgmt.financeaccountmaintain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceAccountDTO;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceAccountMaintainBS;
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
/*    */ public class FinanceAccountMaintainVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<FinanceAccountDTO> getFinanceAccount(String ead005) throws AppException {
/* 21 */     FinanceAccountMaintainBS bs = new FinanceAccountMaintainBS();
/* 22 */     return bs.getFinanceAccount(ead005);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(FinanceAccountDTO financeaccountDTO) throws AppException {
/* 30 */     FinanceAccountMaintainBS bs = new FinanceAccountMaintainBS();
/* 31 */     bs.save(financeaccountDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\financeaccountmaintain\FinanceAccountMaintainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
