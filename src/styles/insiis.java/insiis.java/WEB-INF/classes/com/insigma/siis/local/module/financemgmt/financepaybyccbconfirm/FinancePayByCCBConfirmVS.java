/*    */ package WEB.com.insigma.siis.local.module.financemgmt.financepaybyccbconfirm;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.finance.bs.Adc1DTO;
/*    */ import com.insigma.siis.local.business.finance.bs.FinancePayByCCBConfirmBS;
/*    */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*    */ public class FinancePayByCCBConfirmVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Adc1DTO> getConfirmInfo(String date) throws AppException {
/* 25 */     FinancePayByCCBConfirmBS bs = new FinancePayByCCBConfirmBS();
/* 26 */     return bs.getConfirmInfo(date);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public KeyAndValueDTO<String, String> save(Adc1DTO adc1dto) throws AppException {
/* 36 */     FinancePayByCCBConfirmBS bs = new FinancePayByCCBConfirmBS();
/* 37 */     return bs.save(adc1dto.getEad184());
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\financepaybyccbconfirm\FinancePayByCCBConfirmVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
