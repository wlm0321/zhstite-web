/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.applyespeciallyreverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.ApplyEspecialVerifyDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.ApplyEspeciallyReverifyEventBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.ApplyResultDTO;
/*    */ import java.util.List;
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
/*    */ 
/*    */ 
/*    */ public class ApplyEspeciallyReverifyEventVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<ApplyResultDTO> applyQuery(ApplyEspecialVerifyDTO aevDTO) throws AppException {
/* 25 */     return (new ApplyEspeciallyReverifyEventBS()).reverifyApply(aevDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(ApplyResultDTO arDTO) throws AppException {
/* 33 */     ApplyEspeciallyReverifyEventBS aerBS = new ApplyEspeciallyReverifyEventBS();
/* 34 */     Long aaz107 = aerBS.save(arDTO);
/* 35 */     return aaz107;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\applyespeciallyreverify\ApplyEspeciallyReverifyEventVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
