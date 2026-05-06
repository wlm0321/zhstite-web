/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.bloodfeereleasecal;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BloodFeeReleasecalBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.bloodfeereleasecal.BloodFeeReleasecalDTO;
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
/*    */ public class BloodFeeReleasecalVS
/*    */   extends VSSupport
/*    */ {
/*    */   public BloodFeeReleasecalDTO getCardInfo(Long aac001) throws AppException {
/* 21 */     return (new BloodFeeReleasecalBS()).getCardInfo(aac001);
/*    */   }
/*    */   
/*    */   public void save(BloodFeeReleasecalDTO bfrDTO) throws AppException {
/* 25 */     (new BloodFeeReleasecalBS()).save(bfrDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\bloodfeereleasecal\BloodFeeReleasecalVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
