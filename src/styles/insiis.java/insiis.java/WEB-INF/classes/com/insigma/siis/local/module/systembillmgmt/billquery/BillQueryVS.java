/*    */ package WEB.com.insigma.siis.local.module.systembillmgmt.billquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.systembillmgmt.bs.BillQueryBS;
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
/*    */ public class BillQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData billQuery(int start, int limit, String billstyle, String xtbeg, String xtend, String billflag) throws AppException {
/* 23 */     SearchDTO searchDTO = new SearchDTO();
/* 24 */     searchDTO.setStart(start);
/* 25 */     searchDTO.setLimit(limit);
/* 26 */     BillQueryBS bs = new BillQueryBS();
/* 27 */     return bs.billQuery(searchDTO, billstyle, xtbeg, xtend, billflag);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\systembillmgmt\billquery\BillQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
