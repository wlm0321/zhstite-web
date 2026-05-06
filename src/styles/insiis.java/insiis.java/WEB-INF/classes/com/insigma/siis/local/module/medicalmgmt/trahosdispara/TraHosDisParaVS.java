/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.trahosdispara;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.TraHosDisParaBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.TraHosDisParaDTO;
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
/*    */ public class TraHosDisParaVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> query(TraHosDisParaDTO thdpdto) {
/* 22 */     TraHosDisParaBS thdpbs = new TraHosDisParaBS();
/* 23 */     return thdpbs.query(thdpdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(TraHosDisParaDTO thdpdto) throws AppException {
/* 32 */     TraHosDisParaBS thdpbs = new TraHosDisParaBS();
/* 33 */     if (thdpdto.getFlag().equals("1")) {
/* 34 */       thdpbs.save(thdpdto);
/*    */     }
/* 36 */     if (thdpdto.getFlag().equals("2"))
/* 37 */       thdpbs.update(thdpdto); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\trahosdispara\TraHosDisParaVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
