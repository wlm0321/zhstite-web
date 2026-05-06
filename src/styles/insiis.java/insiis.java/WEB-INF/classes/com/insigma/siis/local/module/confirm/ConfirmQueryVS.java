/*    */ package WEB.com.insigma.siis.local.module.confirm;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.GG20BS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.confirm.ConfirmQueryFrom;
/*    */ 
/*    */ public class ConfirmQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void save(ConfirmQueryFrom from) throws AppException {
/* 13 */     Long aaz002 = BusinessLogBS.initializeBusLog("A10062", "1");
/* 14 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "GG20");
/* 15 */     from.setAaz002(aaz002);
/* 16 */     from.setAaz308(aaz308);
/* 17 */     (new GG20BS()).conFirm(from);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\confirm\ConfirmQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
