/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.retireactivefeesearch;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.oldage.bs.RetireactivefeeSearchBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.RetireactivefeeSearchDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RetireactivefeeSearchVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<RetireactivefeeSearchDTO> findInfo(String aaz001, String aae001) throws AppException {
/* 15 */     return (new RetireactivefeeSearchBS()).findInfo(aaz001, aae001);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\retireactivefeesearch\RetireactivefeeSearchVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
