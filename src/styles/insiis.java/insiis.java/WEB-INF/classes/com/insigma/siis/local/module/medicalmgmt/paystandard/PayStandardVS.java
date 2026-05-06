/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.paystandard;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.PayStandardBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.PayStandardDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ka11;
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
/*    */ public class PayStandardVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Ka11> query(PayStandardDTO psdto) {
/* 22 */     PayStandardBS psbs = new PayStandardBS();
/* 23 */     return psbs.query(psdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(PayStandardDTO psdto) throws AppException {
/* 31 */     PayStandardBS psbs = new PayStandardBS();
/* 32 */     if (psdto.getFlag().equals("1")) {
/* 33 */       psbs.save(psdto);
/*    */     }
/* 35 */     if (psdto.getFlag().equals("2"))
/* 36 */       psbs.update(psdto); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\paystandard\PayStandardVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
