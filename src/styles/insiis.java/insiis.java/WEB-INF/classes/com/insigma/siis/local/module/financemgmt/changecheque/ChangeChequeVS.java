/*    */ package WEB.com.insigma.siis.local.module.financemgmt.changecheque;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.finance.bs.ChangeChequeBS;
/*    */ import com.insigma.siis.local.business.finance.bs.ChangeChequeDTO;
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
/*    */ public class ChangeChequeVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<ChangeChequeDTO> getChangeCheque(String eaz052, String eaz055, String eaz053) throws AppException {
/* 28 */     return (new ChangeChequeBS()).getChangeCheque(eaz052, eaz055, eaz053);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(ChangeChequeDTO dto) throws AppException {
/* 38 */     ChangeChequeBS ccbs = new ChangeChequeBS();
/* 39 */     ccbs.update(dto);
/* 40 */     ccbs.save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\changecheque\ChangeChequeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
