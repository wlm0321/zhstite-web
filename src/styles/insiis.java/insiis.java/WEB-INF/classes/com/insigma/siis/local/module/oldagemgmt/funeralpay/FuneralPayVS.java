/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.funeralpay;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.FuneralPayBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.FuneralPayDTO;
/*    */ 
/*    */ public class FuneralPayVS extends VSSupport {
/*    */   public FuneralPayDTO checkpersno(Long aac001, Long aae042) throws AppException {
/* 11 */     FuneralPayBS bs = new FuneralPayBS();
/* 12 */     return bs.checkpersno(aac001, aae042);
/*    */   }
/*    */   
/*    */   public Long save(FuneralPayDTO dto) throws AppException {
/* 16 */     FuneralPayBS bs = new FuneralPayBS();
/* 17 */     Long aaz002 = BusinessLogBS.initializeBusLog("T50001", "1");
/* 18 */     dto.setAaz002(aaz002);
/* 19 */     bs.setDto(dto);
/* 20 */     bs.save();
/* 21 */     return aaz002;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\funeralpay\FuneralPayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
