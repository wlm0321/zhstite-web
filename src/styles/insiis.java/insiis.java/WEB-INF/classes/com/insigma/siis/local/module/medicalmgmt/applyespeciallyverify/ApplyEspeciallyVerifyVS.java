/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.applyespeciallyverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.ApplyEspecialDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.ApplyEspecialItemDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.ApplyEspeciallyVerifyEventBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.ApplyQueryDTO;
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
/*    */ public class ApplyEspeciallyVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public ApplyEspecialItemDTO queryItem(Long aaz216) throws AppException {
/* 24 */     return (new ApplyEspeciallyVerifyEventBS()).queryItem(aaz216);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ApplyEspecialItemDTO queryInfoMsg(ApplyQueryDTO aqDTO) throws AppException {
/* 33 */     return (new ApplyEspeciallyVerifyEventBS()).queryInfo(aqDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(ApplyEspecialDTO aeDTO) throws AppException {
/* 41 */     ApplyEspeciallyVerifyEventBS aeveBS = new ApplyEspeciallyVerifyEventBS();
/* 42 */     aeveBS.setAeDTO(aeDTO);
/* 43 */     Long aaz107 = aeveBS.save(aeDTO);
/* 44 */     return aaz107;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\applyespeciallyverify\ApplyEspeciallyVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
