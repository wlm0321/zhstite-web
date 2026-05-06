/*    */ package WEB.com.insigma.siis.local.module.fundcollection.printdeferredpaper;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.PrintDeferredPaperBS;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.PrintDeferredPaperDTO;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.PrintDeferredPaperDetailsDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class PrintDeferredPaperVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<PrintDeferredPaperDetailsDTO> search(Long aaz001, Long aae002) throws AppException {
/* 14 */     PrintDeferredPaperBS bs = new PrintDeferredPaperBS();
/* 15 */     return bs.query(aaz001, aae002);
/*    */   }
/*    */   
/*    */   public Object save(PrintDeferredPaperDTO dto) throws AppException {
/* 19 */     PrintDeferredPaperBS bs = new PrintDeferredPaperBS();
/* 20 */     bs.setDto(dto);
/* 21 */     return bs.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\printdeferredpaper\PrintDeferredPaperVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
