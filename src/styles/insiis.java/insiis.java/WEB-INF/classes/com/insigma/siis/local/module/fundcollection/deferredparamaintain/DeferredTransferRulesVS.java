/*    */ package WEB.com.insigma.siis.local.module.fundcollection.deferredparamaintain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.DeferredParaMaintainBS;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.DeferredTransferRulesDTO;
/*    */ import com.insigma.siis.local.business.fundcollect.entity.Aa49;
/*    */ import com.insigma.siis.local.business.fundcollect.entity.Aa51;
/*    */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*    */ public class DeferredTransferRulesVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<KeyAndValueDTO<Long, String>> getPayRules() throws AppException {
/* 26 */     DeferredParaMaintainBS bs = new DeferredParaMaintainBS();
/* 27 */     return bs.getPayRules();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Aa51 getPayRule(Long aaz314) throws AppException {
/* 36 */     return (new DeferredParaMaintainBS()).getPayRule(aaz314);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<Aa49> getTransferRulesInfo(String aaz314) throws AppException {
/* 45 */     DeferredParaMaintainBS bs = new DeferredParaMaintainBS();
/* 46 */     return bs.getTransferRulesInfo(aaz314);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveTransferRules(DeferredTransferRulesDTO dto) throws AppException {
/* 54 */     DeferredParaMaintainBS bs = new DeferredParaMaintainBS();
/* 55 */     if (dto.getAaz316() == null)
/* 56 */       throw new AppException("娌℃湁鏂板鎴栦慨鏀圭殑琛ョ即鍒掕处瑙勫垯锛岃纭"); 
/* 57 */     bs.saveTransferRules(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\deferredparamaintain\DeferredTransferRulesVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
