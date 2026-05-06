/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.supplementarymedcompute;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.SupplementaryMedParamSetBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ka01;
/*    */ import com.insigma.siis.local.module.medicalmgmt.supplementarymedcompute.SupplementaryMedParamDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SupplementaryMedParamSetVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Ka01> query(SupplementaryMedParamDTO smpdto) {
/* 18 */     SupplementaryMedParamSetBS smpbs = new SupplementaryMedParamSetBS();
/* 19 */     return smpbs.query(smpdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(SupplementaryMedParamDTO smpdto) throws AppException {
/* 27 */     SupplementaryMedParamSetBS smpbs = new SupplementaryMedParamSetBS();
/*    */     
/* 29 */     if (smpdto.getFlag().equals("1")) {
/* 30 */       smpbs.save(smpdto);
/*    */     }
/*    */     
/* 33 */     if (smpdto.getFlag().equals("2"))
/* 34 */       smpbs.delete(smpdto); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\supplementarymedcompute\SupplementaryMedParamSetVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
