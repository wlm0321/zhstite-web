/*    */ package WEB.com.insigma.siis.local.module.common.insuredefinitionrules;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.InsureRelationsBS;
/*    */ import com.insigma.siis.local.business.common.bs.InsureRelationsDTO;
/*    */ import com.insigma.siis.local.business.common.entity.Ea32;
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
/*    */ public class InsureRelationsVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Ea32> getInsureRelations(String eac066) throws AppException {
/* 23 */     return (new InsureRelationsBS()).getInsureRelations(eac066);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveInsureRelations(InsureRelationsDTO dto) throws AppException {
/* 33 */     if (dto == null && (dto.getDelData() == null || "".equalsIgnoreCase(dto.getDelData())))
/* 34 */       throw new AppException("娌℃湁瀵逛换浣曡鍒欒繘琛屾搷浣?); 
/* 35 */     InsureRelationsBS bs = new InsureRelationsBS();
/* 36 */     bs.save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\common\insuredefinitionrules\InsureRelationsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
