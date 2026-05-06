/*    */ package WEB.com.insigma.siis.local.module.fundcollection.deferredparamaintain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.DeferredParaMaintainBS;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.DeferredPayRulesDTO;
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
/*    */ public class DeferredPayRulesVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<DeferredPayRulesDTO> getPayRulesInfo(String aaa121, String aae140) throws AppException {
/* 24 */     DeferredParaMaintainBS bs = new DeferredParaMaintainBS();
/* 25 */     return bs.getPayRulesInfo(aaa121, aae140);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void savePayRules(DeferredPayRulesDTO dto) throws AppException {
/* 33 */     DeferredParaMaintainBS bs = new DeferredParaMaintainBS();
/* 34 */     if (dto.getAaz314() == null)
/* 35 */       throw new AppException("娌℃湁鏂板鎴栦慨鏀圭殑琛ョ即缂磋垂瑙勫垯锛岃纭"); 
/* 36 */     bs.savePayRules(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\deferredparamaintain\DeferredPayRulesVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
