/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.relativeNursingClac;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.RelativeNursingClacBS;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.relativeNursingClac.RelativeNursingClacDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RelativeNursingClacVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void payBalance(Long aae002) throws AppException {
/* 14 */     RelativeNursingClacDTO dto = new RelativeNursingClacDTO();
/* 15 */     dto.setAae002(aae002);
/*    */     
/* 17 */     RelativeNursingClacBS bs = new RelativeNursingClacBS();
/* 18 */     bs.payBalance(dto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void rollback(Long eaz035) throws AppException {
/* 27 */     RelativeNursingClacDTO dto = new RelativeNursingClacDTO();
/* 28 */     dto.setEaz035(eaz035);
/*    */     
/* 30 */     RelativeNursingClacBS bs = new RelativeNursingClacBS();
/* 31 */     bs.rollback(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\relativeNursingClac\RelativeNursingClacVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
