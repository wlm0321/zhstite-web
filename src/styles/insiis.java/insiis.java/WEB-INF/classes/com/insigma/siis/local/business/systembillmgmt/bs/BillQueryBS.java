/*    */ package WEB.com.insigma.siis.local.business.systembillmgmt.bs;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BillQueryBS
/*    */   extends BSSupport
/*    */ {
/*    */   public PageQueryData billQuery(SearchDTO searchDTO, String billstyle, String xtbeg, String xtend, String billflag) throws AppException {
/* 23 */     String sql = "select * from Billmaintenance  where 1=1";
/* 24 */     if (billstyle != null && !"".equals(billstyle)) {
/* 25 */       sql = String.valueOf(sql) + " and billstyle=" + billstyle;
/*    */     }
/* 27 */     if (xtbeg != null && !"".equals(xtbeg)) {
/* 28 */       sql = String.valueOf(sql) + " and xtrq >=to_date(" + xtbeg + ",'yyyy-mm-dd')";
/*    */     }
/* 30 */     if (xtend != null && !"".equals(xtend)) {
/* 31 */       sql = String.valueOf(sql) + " and xtrq <=to_date(" + xtend + ",'yyyy-mm-dd')+1";
/*    */     }
/* 33 */     if (billflag != null && !"".equals(billflag)) {
/* 34 */       sql = String.valueOf(sql) + " and billflag=" + billflag;
/*    */     }
/* 36 */     sql = String.valueOf(sql) + " order by moduleid desc";
/* 37 */     CommQueryBS bs = new CommQueryBS();
/* 38 */     return bs.query(sql, "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\systembillmgmt\bs\BillQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
