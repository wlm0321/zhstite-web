/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.turninquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.unemployment.bs.TurnInQueryBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.TurnInQueryDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class TurnInQueryVS
/*    */   extends VSSupport {
/*    */   public List<TurnInQueryDTO> findInfomation(String ejc001, String aac001, String aa, String bb, String eac170, String eac071, String ejc003, String aac077) throws AppException {
/* 12 */     return (new TurnInQueryBS()).findInfomation(ejc001, aac001, aa, bb, eac170, eac071, ejc003, aac077);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\turninquery\TurnInQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
