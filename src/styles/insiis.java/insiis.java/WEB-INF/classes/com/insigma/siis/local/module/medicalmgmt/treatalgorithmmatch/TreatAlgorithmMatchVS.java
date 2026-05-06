/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.treatalgorithmmatch;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.TreatAlgorithmMatchBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.TreatAlgorithmMatchDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class TreatAlgorithmMatchVS
/*    */   extends VSSupport {
/*    */   public List<?> query(TreatAlgorithmMatchDTO tamdto) {
/* 12 */     TreatAlgorithmMatchBS tambs = new TreatAlgorithmMatchBS();
/* 13 */     return tambs.query(tamdto);
/*    */   }
/*    */   public List<?> queryInfo(TreatAlgorithmMatchDTO tamdto) {
/* 16 */     TreatAlgorithmMatchBS tambs = new TreatAlgorithmMatchBS();
/* 17 */     return tambs.queryInfo(tamdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(TreatAlgorithmMatchDTO tamdto) throws AppException {
/* 25 */     TreatAlgorithmMatchBS tambs = new TreatAlgorithmMatchBS();
/* 26 */     if (tamdto.getFlag().equals("1")) {
/* 27 */       tambs.save(tamdto);
/*    */     }
/* 29 */     if (tamdto.getFlag().equals("2"))
/* 30 */       tambs.update(tamdto); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\treatalgorithmmatch\TreatAlgorithmMatchVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
