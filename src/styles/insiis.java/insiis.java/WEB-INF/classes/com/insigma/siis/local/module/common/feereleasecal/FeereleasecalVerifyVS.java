/*    */ package WEB.com.insigma.siis.local.module.common.feereleasecal;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.FeereleasecalVerifyBS;
/*    */ import com.insigma.siis.local.business.common.bs.FeereleasecalVerifyBSDTO;
/*    */ import com.insigma.siis.local.module.common.feereleasecal.FeereleasecalVerifyVSDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.List;
/*    */ 
/*    */ public class FeereleasecalVerifyVS extends VSSupport {
/*    */   public List<?> queryByType(String eke054, String eaz002) throws AppException {
/* 13 */     return (new FeereleasecalVerifyBS()).queryByType(eke054, eaz002);
/*    */   }
/*    */   public void saveVerify(FeereleasecalVerifyVSDTO vsdto) throws AppException {
/* 16 */     FeereleasecalVerifyBSDTO bsdto = new FeereleasecalVerifyBSDTO();
/* 17 */     CopyIgnoreProperty.copy(vsdto, bsdto);
/* 18 */     (new FeereleasecalVerifyBS()).saveVerify(bsdto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\common\feereleasecal\FeereleasecalVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
