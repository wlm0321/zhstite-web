/*    */ package WEB.com.insigma.siis.local.module.fundcollection.blacklistproduce;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.BlacklistProduceBS;
/*    */ import com.insigma.siis.local.module.oldagemgmt.oldagemedadjust.OldageMedAdjustDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BlacklistProduceVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Long getAae002Info() throws AppException {
/* 16 */     return (new BlacklistProduceBS()).getYm();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(OldageMedAdjustDTO dto) throws AppException {
/* 23 */     BlacklistProduceBS bs = new BlacklistProduceBS();
/* 24 */     bs.setAdjustDto(dto);
/* 25 */     bs.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\blacklistproduce\BlacklistProduceVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
