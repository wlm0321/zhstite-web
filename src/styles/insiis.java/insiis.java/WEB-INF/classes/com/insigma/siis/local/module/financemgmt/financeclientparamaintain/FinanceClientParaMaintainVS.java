/*    */ package WEB.com.insigma.siis.local.module.financemgmt.financeclientparamaintain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceClientParaDTO;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceClientParaMaintainBS;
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
/*    */ public class FinanceClientParaMaintainVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<FinanceClientParaDTO> getFinanceClientPara(String ead005) throws AppException {
/* 22 */     FinanceClientParaMaintainBS bs = new FinanceClientParaMaintainBS();
/* 23 */     return bs.getFinanceClientPara(ead005);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(FinanceClientParaDTO financeclientparaDTO) throws AppException {
/* 31 */     FinanceClientParaMaintainBS bs = new FinanceClientParaMaintainBS();
/* 32 */     bs.save(financeclientparaDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\financeclientparamaintain\FinanceClientParaMaintainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
