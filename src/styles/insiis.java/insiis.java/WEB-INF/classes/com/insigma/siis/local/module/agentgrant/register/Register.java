/*    */ package WEB.com.insigma.siis.local.module.agentgrant.register;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.agentgrant.register.CheckInfoDTO;
/*    */ import com.insigma.siis.local.business.agentgrant.register.RegisterBS;
/*    */ import com.insigma.siis.local.module.agentgrant.register.RegisterForm;
/*    */ import java.util.List;
/*    */ 
/*    */ public class Register extends VSSupport {
/*    */   public void save(RegisterForm from) throws AppException {
/* 12 */     RegisterBS bs = new RegisterBS();
/* 13 */     bs.save(from);
/*    */   }
/*    */   public List<CheckInfoDTO> checkshuju(String info) {
/* 16 */     return (new RegisterBS()).checkinfo(info);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\agentgrant\register\Register.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
