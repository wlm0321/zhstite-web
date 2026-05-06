/*    */ package WEB.com.insigma.siis.local.module.civilrelief.capitaspending;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.civilrelief.capitaspending.CapitaspendingBS;
/*    */ import com.insigma.siis.local.module.civilrelief.capitaspending.CapitaspendingDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CapitaspendingVS
/*    */   extends VSSupport
/*    */ {
/*    */   public CapitaspendingDTO getStandard() throws AppException {
/* 19 */     CapitaspendingBS bs = new CapitaspendingBS();
/* 20 */     return bs.getStandard();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(CapitaspendingDTO dto) throws AppException {
/* 29 */     CapitaspendingBS bs = new CapitaspendingBS();
/* 30 */     bs.save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilrelief\capitaspending\CapitaspendingVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
