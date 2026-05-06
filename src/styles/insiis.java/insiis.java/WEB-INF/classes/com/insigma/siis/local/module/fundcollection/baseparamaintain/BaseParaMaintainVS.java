/*    */ package WEB.com.insigma.siis.local.module.fundcollection.baseparamaintain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.BaseParaDTO;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.BaseParaMaintainBS;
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
/*    */ public class BaseParaMaintainVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<BaseParaDTO> getBasePara(String aae140) throws AppException {
/* 23 */     BaseParaMaintainBS bs = new BaseParaMaintainBS();
/* 24 */     return bs.getBasePara(aae140);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(BaseParaDTO bpDTO) throws AppException {
/* 32 */     BaseParaMaintainBS bs = new BaseParaMaintainBS();
/* 33 */     bs.save(bpDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\baseparamaintain\BaseParaMaintainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
