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
/*    */ public class UnemploymentQueryBS
/*    */   extends BSSupport
/*    */ {
/*    */   public PageQueryData getUnemploymentInfoInCommunity(SearchDTO searchDTO, String eaz076) throws AppException {
/* 17 */     String sql = "select /*+rule*/distinct a.aac001,a.eac001,a.aac003,b.ejc001,b.ejc006,b.ajc092,b.ajc059,b.ajc151,b.ajc076,b.ajc097,b.aae005,b.eac101,b.aae006,d.aae044,f.eab001 from ac01 a,jc10 b,ae10 d,ac06 e,ab01 f where  a.aac001=b.aac001 and b.aaz001=d.aaz001 and d.aaz001=f.aaz001 and e.aae135=a.aae135 and exists (select 1 from jc20 where ejc005='0' and aac001=a.aac001 )";
/*    */ 
/*    */ 
/*    */     
/* 21 */     if (eaz076 != null && !eaz076.equalsIgnoreCase("")) {
/* 22 */       sql = String.valueOf(sql) + " and  e.eaz076= '" + eaz076 + "'";
/*    */     }
/* 24 */     CommQueryBS bs = new CommQueryBS();
/* 25 */     return bs.query(sql.toString(), "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*    */   }
/*    */ 
/*    */   
/*    */   public PageQueryData getUnemploymentTreatmentInfo(SearchDTO searchDTO, Long aac001) throws AppException {
/* 30 */     String sql = "select a.aae140,a.aaz159,b.eae003,b.eae007,b.eae008,b.aae116,b.aae145,b.aae009,b.aae008,b.aae010 from ac02 a,ac60 b where a.aaz159=b.aaz159 ";
/*    */     
/* 32 */     if (aac001 != null && !aac001.toString().equalsIgnoreCase("")) {
/* 33 */       sql = String.valueOf(sql) + " and b.aac001=" + aac001;
/*    */     }
/* 35 */     CommQueryBS bs = new CommQueryBS();
/* 36 */     return bs.query(sql.toString(), "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\communitymgmt\bs\UnemploymentQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
