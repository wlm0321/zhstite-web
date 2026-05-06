/*    */ package WEB.com.insigma.siis.local.module.fundcollection.deferredparamaintain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.DeferredParaDTO;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.DeferredParaMaintainBS;
/*    */ import com.insigma.siis.local.business.fundcollect.entity.Aa49;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DeferredParaMaintainVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Aa49> getTransferRulesInfo(String aaz314) throws AppException {
/* 34 */     DeferredParaMaintainBS bs = new DeferredParaMaintainBS();
/* 35 */     return bs.getTransferRulesInfo(aaz314);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(DeferredParaDTO dto) throws AppException {
/* 43 */     DeferredParaMaintainBS bs = new DeferredParaMaintainBS();
/* 44 */     if (dto.getAaz314() == null)
/* 45 */       throw new AppException("娌℃湁鏂板鐨勭即璐硅鍒欐垨鏄病鏈夐€夋嫨缂磋垂瑙勫垯锛岃纭"); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\deferredparamaintain\DeferredParaMaintainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
