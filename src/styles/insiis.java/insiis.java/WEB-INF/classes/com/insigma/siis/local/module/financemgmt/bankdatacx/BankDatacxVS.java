/*    */ package WEB.com.insigma.siis.local.module.financemgmt.bankdatacx;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.finance.bs.CentralizedPaymentBS;
/*    */ import com.insigma.siis.local.business.finance.bs.FinancePayDTO;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BankDatacxVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<FinancePayDTO> querySendInfo(String balanceproject, String ead185_str, String ead185_end, String aac003, String aae135) throws AppException {
/* 28 */     CentralizedPaymentBS bs = new CentralizedPaymentBS();
/* 29 */     return bs.queryPayInfo(balanceproject, ead185_str, ead185_end, aac003, aae135);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\bankdatacx\BankDatacxVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
