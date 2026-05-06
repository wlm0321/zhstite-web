/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.rankalter;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.ICommand;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.injury.entity.Lc31;
/*    */ import com.insigma.siis.local.module.injurymgmt.rankalter.RankAlterAction;
/*    */ import com.insigma.siis.local.module.injurymgmt.rankalter.RankAlterForm;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class null
/*    */   implements ICommand
/*    */ {
/*    */   public Object execute() throws AppException {
/* 53 */     Lc31 lc31 = new Lc31();
/*    */     
/* 55 */     BeanUtil.propertyCopy(injuryregform, lc31);
/*    */     
/* 57 */     return "success";
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\rankalter\RankAlterAction$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
