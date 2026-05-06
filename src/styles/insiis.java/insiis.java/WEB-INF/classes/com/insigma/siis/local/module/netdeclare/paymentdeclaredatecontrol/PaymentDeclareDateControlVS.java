/*    */ package WEB.com.insigma.siis.local.module.netdeclare.paymentdeclaredatecontrol;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.netdeclare.bs.NetDeclareBS;
/*    */ import com.insigma.siis.local.module.netdeclare.paymentdeclaredatecontrol.PaymentDeclareDateControlDTO;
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
/*    */ public class PaymentDeclareDateControlVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<PaymentDeclareDateControlDTO> getHistoryDateControlInfo() throws AppException {
/* 22 */     NetDeclareBS bs = new NetDeclareBS();
/* 23 */     return bs.getHistoryDateControlInfo();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(PaymentDeclareDateControlDTO dto) throws AppException {
/* 33 */     (new NetDeclareBS()).savePaymentDeclareDateControl(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\paymentdeclaredatecontrol\PaymentDeclareDateControlVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
