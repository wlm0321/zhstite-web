/*    */ package WEB.com.insigma.siis.local.business.communitymgmt.bs;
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
/*    */ public class RetirePersonQueryBS
/*    */   extends BSSupport
/*    */ {
/*    */   public PageQueryData getRetireInsureInCommunity(SearchDTO searchDTO, String eaz076, String eac070) throws AppException {
/* 18 */     String sql = "select /*+rule*/distinct a.aac001,a.aae180,b.aac003,b.eac001,b.aae135,b.aac007,c.aae041,c.aac008,a.aac031,d.aae044,f.eab001 from ac20 a, ac01 b,ac02 c,ae10 d,ac06 e,ab01 f where  b.aac001=c.aac001 and a.aaz159=c.aaz159 and a.aaz001=d.aaz001 and e.aae135=b.aae135  and c.aac008='1' and d.aaz001=f.aaz001";
/*    */ 
/*    */     
/* 21 */     if (eaz076 != null && !eaz076.equalsIgnoreCase("")) {
/* 22 */       sql = String.valueOf(sql) + " and  e.eaz076= '" + eaz076 + "'";
/*    */     }
/* 24 */     if (eac070 != null && !eac070.equalsIgnoreCase("")) {
/* 25 */       sql = String.valueOf(sql) + " and (c.eac070='" + eac070 + "' or c.eac070 is null)";
/*    */     }
/* 27 */     CommQueryBS bs = new CommQueryBS();
/* 28 */     return bs.query(sql.toString(), "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\communitymgmt\bs\RetirePersonQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
