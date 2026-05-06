/*    */ package WEB.com.insigma.siis.local.module.financemgmt.financeitemparamaintain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceItemParaDTO;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceItemParaMaintainBS;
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
/*    */ public class FinanceItemParaMaintainVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<FinanceItemParaDTO> getFinanceItemPara(String ead005) throws AppException {
/* 22 */     FinanceItemParaMaintainBS bs = new FinanceItemParaMaintainBS();
/* 23 */     return bs.getFinanceItemPara(ead005);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(FinanceItemParaDTO financeitemparaDTO) throws AppException {
/* 31 */     FinanceItemParaMaintainBS bs = new FinanceItemParaMaintainBS();
/* 32 */     bs.save(financeitemparaDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\financeitemparamaintain\FinanceItemParaMaintainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
