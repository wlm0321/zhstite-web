/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.feeprovide;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.FeeProvideBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.feeprovide.FeeProvideDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FeeProvideVS
/*    */   extends VSSupport
/*    */ {
/*    */   public FeeProvideDTO getPayInfo(Long aac001) throws AppException {
/* 20 */     return (new FeeProvideBS()).getPayInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public FeeProvideDTO getEke032(Long aac001, Long aae001, String lx) throws AppException {
/* 31 */     return (new FeeProvideBS()).getEke032(aac001, aae001, lx);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public FeeProvideDTO getCardInfo(Long aac001, String eaz050) throws AppException {
/* 41 */     return (new FeeProvideBS()).getCardInfo(aac001, eaz050);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(FeeProvideDTO jzdto) throws AppException {
/* 50 */     (new FeeProvideBS()).save(jzdto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\feeprovide\FeeProvideVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
