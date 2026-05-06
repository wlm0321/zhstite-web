/*    */ package WEB.com.insigma.siis.local.module.financemgmt.mzfinancepayfail;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.finance.bs.FinancePayDTO;
/*    */ import com.insigma.siis.local.business.finance.bs.FinancePayFailBS;
/*    */ import java.util.List;
/*    */ 
/*    */ public class MzFinancePayFailVSVS
/*    */   extends VSSupport {
/*    */   public List<FinancePayDTO> querySendInfo(String vouno) throws AppException {
/* 12 */     FinancePayFailBS bs = new FinancePayFailBS();
/* 13 */     return bs.queryPayInfo(vouno);
/*    */   }
/*    */   
/*    */   public void save(FinancePayDTO dto) throws AppException {
/* 17 */     FinancePayFailBS bs = new FinancePayFailBS();
/* 18 */     bs.save(dto.getEzd001(), dto.getEad185());
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\mzfinancepayfail\MzFinancePayFailVSVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
