/*    */ package WEB.com.insigma.siis.local.module.fundcollection.ledgerparamaintain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.LedgerParaDTO;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.LedgerParaMaintainBS;
/*    */ import com.insigma.siis.local.module.fundcollection.ledgerparamaintain.Aa07DTO;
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
/*    */ public class LedgerParaMaintainVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Aa07DTO> getLedgerPara(String aae140) throws AppException {
/* 24 */     LedgerParaMaintainBS bs = new LedgerParaMaintainBS();
/* 25 */     return bs.getLedgerPara(aae140);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(LedgerParaDTO dto) throws AppException {
/* 33 */     LedgerParaMaintainBS bs = new LedgerParaMaintainBS();
/* 34 */     bs.save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\ledgerparamaintain\LedgerParaMaintainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
