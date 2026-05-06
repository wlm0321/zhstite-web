/*    */ package WEB.com.insigma.siis.local.module.financemgmt.financepaybyccbquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.finance.bs.Adc1DTO;
/*    */ import com.insigma.siis.local.business.finance.bs.FinancePayByCCBQueryBS;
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
/*    */ public class FinancePayByCCBQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Adc1DTO> getPayInfo(String ead185, String aae140, String ead202) throws AppException {
/* 23 */     return (new FinancePayByCCBQueryBS()).getPayInfo(ead185, aae140, ead202);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\financepaybyccbquery\FinancePayByCCBQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
