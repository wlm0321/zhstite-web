/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.oldprint;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.oldage.bs.OldPrintBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.OldPrintDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class OldPrintVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<OldPrintDTO> findOldageInfo(String eae003, Long aae002) throws AppException {
/* 14 */     return (new OldPrintBS()).findOldageInfo(eae003, aae002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\oldprint\OldPrintVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
