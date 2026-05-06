/*    */ package WEB.com.insigma.siis.local.module.common.yearpolicypara;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.YearPolParDTO;
/*    */ import com.insigma.siis.local.business.common.bs.YearPolParMgmtBS;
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
/*    */ 
/*    */ 
/*    */ public class YearPolParMgmtVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<YearPolParDTO> getAa02Info(String eaa022) throws AppException {
/* 24 */     YearPolParMgmtBS bs = new YearPolParMgmtBS();
/* 25 */     return bs.getAa02Info(eaa022);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(YearPolParDTO yppDTO) throws AppException {
/* 33 */     YearPolParMgmtBS bs = new YearPolParMgmtBS();
/* 34 */     bs.save(yppDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\common\yearpolicypara\YearPolParMgmtVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
