/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.treatalgorithmmain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.TreatArithMgmtBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.TreatArithMgmtDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class TreatAlgorithmMainVS
/*    */   extends VSSupport {
/*    */   public List<?> query(TreatArithMgmtDTO tamdto) {
/* 12 */     TreatArithMgmtBS tambs = new TreatArithMgmtBS();
/* 13 */     return tambs.query(tamdto);
/*    */   }
/*    */   
/*    */   public void save(TreatArithMgmtDTO tamdto) throws AppException {
/* 17 */     TreatArithMgmtBS tambs = new TreatArithMgmtBS();
/* 18 */     if (tamdto.getEke029() == null || tamdto.getEke029().equals("")) {
/* 19 */       tambs.save(tamdto);
/*    */     } else {
/* 21 */       tambs.update(tamdto);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\treatalgorithmmain\TreatAlgorithmMainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
