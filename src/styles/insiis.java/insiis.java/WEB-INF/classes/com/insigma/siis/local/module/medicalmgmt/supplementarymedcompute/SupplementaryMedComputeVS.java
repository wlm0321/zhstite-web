/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.supplementarymedcompute;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.SupplementaryMedComputeBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.supplementarymedcompute.SupplementaryMedComputeDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SupplementaryMedComputeVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void compute(SupplementaryMedComputeDTO dto) throws AppException {
/* 14 */     (new SupplementaryMedComputeBS()).compute(dto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveAudit(SupplementaryMedComputeDTO dto) throws AppException {
/* 22 */     SupplementaryMedComputeBS smcbs = new SupplementaryMedComputeBS();
/* 23 */     if (dto.getAaz107() == null) {
/* 24 */       dto.setAaz107(Long.valueOf(0L));
/*    */     }
/* 26 */     if (dto.getAac001() == null) {
/* 27 */       dto.setAac001(Long.valueOf(0L));
/*    */     }
/* 29 */     dto.setAae036bg(dto.getAae036bg().replace("-", ""));
/* 30 */     dto.setAae036ed(dto.getAae036ed().replace("-", ""));
/* 31 */     if (dto.getAka018().equals("3") && dto.getFlag().equals("3")) {
/* 32 */       throw new AppException("宸插鏍搁€氳繃鐨勬暟鎹笉闇€瑕佸啀娆″鏍?);
/*    */     }
/* 34 */     if (dto.getAka018().equals("2") && dto.getFlag().equals("0")) {
/* 35 */       throw new AppException("鏈粡瀹℃牳鐨勬暟鎹笉闇€瑕佹鎿嶄綔");
/*    */     }
/* 37 */     smcbs.saveAudit(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\supplementarymedcompute\SupplementaryMedComputeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
