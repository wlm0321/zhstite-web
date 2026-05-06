/*    */ package WEB.com.insigma.siis.local.module.common.feereleasecal;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.RetiredfeereleaseverifyBS;
/*    */ import com.insigma.siis.local.business.common.bs.RetiredfeereleaseverifyBSDTO;
/*    */ import com.insigma.siis.local.module.common.feereleasecal.RetiredfeereleaseverifyVSDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.List;
/*    */ 
/*    */ public class RetiredfeereleaseverifyVS
/*    */   extends VSSupport {
/*    */   public List<?> retiredQuery(String eke054, String eke084, String eaz002, String eac001) throws AppException {
/* 14 */     return (new RetiredfeereleaseverifyBS()).retiredQuery(eke054, eke084, eaz002, eac001);
/*    */   }
/*    */   public void retiredSave(RetiredfeereleaseverifyVSDTO vsdto) throws AppException {
/* 17 */     RetiredfeereleaseverifyBSDTO bsdto = new RetiredfeereleaseverifyBSDTO();
/* 18 */     CopyIgnoreProperty.copy(vsdto, bsdto);
/* 19 */     (new RetiredfeereleaseverifyBS()).retiredSave(bsdto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\common\feereleasecal\RetiredfeereleaseverifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
