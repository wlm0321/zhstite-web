/*    */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.comm.CommQueryBS;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MedPersonInsureQueryBS
/*    */   extends BSSupport
/*    */ {
/*    */   public PageQueryData query(SearchDTO searchDTO) throws AppException {
/* 17 */     String sql = searchDTO.getSearchText();
/* 18 */     CommQueryBS bs = new CommQueryBS();
/* 19 */     return bs.query(sql, "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\MedPersonInsureQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
