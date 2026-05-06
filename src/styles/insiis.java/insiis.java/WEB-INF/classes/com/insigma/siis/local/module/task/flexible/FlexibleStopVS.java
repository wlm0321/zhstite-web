/*    */ package WEB.com.insigma.siis.local.module.task.flexible;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.finance.entity.ZwD28;
/*    */ import com.insigma.siis.local.module.task.flexible.FlexibleStopBS;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FlexibleStopVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<ZwD28> flexibleQuery(String projid) throws AppException {
/* 20 */     return (new FlexibleStopBS()).projidQuery();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public ZwD28 projidQuery(String projid) throws AppException {
/* 26 */     return (new FlexibleStopBS()).projidlQuery(projid);
/*    */   }
/*    */   
/*    */   public void audit(ZwD28 zwd28) throws AppException {
/* 30 */     if ("10".equals(zwd28.getBjjg())) {
/* 31 */       (new FlexibleStopBS()).fiexible(zwd28);
/*    */     }
/*    */     
/* 34 */     (new FlexibleStopBS()).save8008(zwd28);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\task\flexible\FlexibleStopVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
