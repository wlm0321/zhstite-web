/*    */ package WEB.com.insigma.siis.local.module.common.feereleasecal;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.FeereleasecalBS;
/*    */ import com.insigma.siis.local.business.common.bs.FeereleasecalBSDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.MedDTO;
/*    */ import com.insigma.siis.local.module.common.feereleasecal.FeereleasecalVSDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FeereleasecalVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> queryByYear(MedDTO dto) throws AppException {
/* 21 */     List<?> list = (new FeereleasecalBS()).queryByYear(dto);
/* 22 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(FeereleasecalVSDTO vsdto) throws AppException {
/* 32 */     FeereleasecalBSDTO bsdto = new FeereleasecalBSDTO();
/* 33 */     CopyIgnoreProperty.copy(vsdto, bsdto);
/*    */     
/* 35 */     (new FeereleasecalBS()).save(bsdto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\common\feereleasecal\FeereleasecalVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
