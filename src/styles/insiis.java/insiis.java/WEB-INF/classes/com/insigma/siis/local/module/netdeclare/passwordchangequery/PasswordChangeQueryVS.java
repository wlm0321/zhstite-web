/*    */ package WEB.com.insigma.siis.local.module.netdeclare.passwordchangequery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.netdeclare.bs.NetDeclareBS;
/*    */ import com.insigma.siis.local.business.netdeclare.bs.PasswordChangeDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PasswordChangeQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<PasswordChangeDTO> getPswChangeInfo(String aae135, String eab001, String changedate) throws AppException {
/* 15 */     return (new NetDeclareBS()).queryPswChangeInfo(aae135, eab001, changedate);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\passwordchangequery\PasswordChangeQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
