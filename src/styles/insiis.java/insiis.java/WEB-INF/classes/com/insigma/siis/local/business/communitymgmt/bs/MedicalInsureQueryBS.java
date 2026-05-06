/*    */ package WEB.com.insigma.siis.local.business.communitymgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.comm.CommQueryBS;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ 
/*    */ 
/*    */ public class MedicalInsureQueryBS
/*    */   extends BSSupport
/*    */ {
/*    */   public PageQueryData getMedicalInsureInCommunity(SearchDTO searchDTO, String eaz076, String aac031) throws AppException {
/* 14 */     String sql = "select /*+rule*/distinct c.aac001,a.aae180,b.aac003,b.eac001,b.aae135,b.aac007,c.aae041,c.aac008,a.aac031,d.aae044,f.eab001 from ac20 a, ac01 b,ac02 c,ae10 d,ac06 e,ab01 f where  b.aac001=c.aac001 and a.aaz159(+)=c.aaz159 and a.aaz001=d.aaz001(+) and e.aae135=b.aae135 and (c.eac070='0' or c.eac070 is null) and c.aac008='1' and c.aae140='20'  and d.aaz001=f.aaz001(+)";
/*    */ 
/*    */     
/* 17 */     if (eaz076 != null && !eaz076.equalsIgnoreCase("")) {
/* 18 */       sql = String.valueOf(sql) + " and  e.eaz076= '" + eaz076 + "'";
/*    */     }
/* 20 */     if (aac031 != null && !aac031.equalsIgnoreCase("")) {
/* 21 */       sql = String.valueOf(sql) + " and (a.aac031 is null or a.aac031='" + aac031 + "')";
/*    */     }
/* 23 */     CommQueryBS bs = new CommQueryBS();
/* 24 */     return bs.query(sql.toString(), "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public PageQueryData getPersonnelInsuranceInfo(SearchDTO searchDTO, Long aac001) throws AppException {
/* 34 */     String sql = "select  a.aaz159,a.eac070,a.aae140,a.aae041,a.aae042,a.aac033,b.aae180,b.aaz289,a.aac008,b.aac031,b.aae030,d.aae044,to_char(b.aae036,'yyyy-mm-dd hh24:mi:ss') aae036,b.aac013,b.eac066,b.aae031,max(c.aae003) aae003,a.aae200 from ac02 a,ac20 b,ac43 c,ae10 d where a.aaz159=b.aaz159(+) and b.aaz001=d.aaz001(+) and a.aaz159=c.aaz159(+) and a.aae140 in ('20','21','22','23') and a.aac008='1' and a.aaz159=c.aaz159(+) and (b.aaz157 in (select e.aaz157 from ac20 e where  e.aaz159=a.aaz159  and e.aac031 in ('1','4'))  or b.aaz157 is null) and a.aac001=" + 
/*    */       
/* 36 */       aac001 + " " + 
/* 37 */       "group by a.aaz159,a.eac070,a.aae140,a.aae041,a.aae042,a.aac033,b.aae180,b.aaz289,a.aac008," + 
/* 38 */       "b.aac031,b.aae030,d.aae044,aae036,b.aac013,b.eac066,b.aae031,a.aae200 " + 
/* 39 */       "union " + 
/* 40 */       "select  a.aaz159,a.eac070,a.aae140,a.aae041,a.aae042,a.aac033,b.aae180,b.aaz289,a.aac008,b.aac031,b.aae030,d.aae044,to_char(b.aae036,'yyyy-mm-dd hh24:mi:ss') aae036," + 
/* 41 */       "b.aac013,b.eac066,b.aae031,max(c.aae003) aae003,a.aae200 from ac02 a,ac20 b,ac43 c,ae10 d where a.aaz159=b.aaz159(+) and b.aaz001=d.aaz001(+) and a.aaz159=c.aaz159(+) and a.aae140 in ('20','21','22','23') " + 
/* 42 */       "and a.aac008='1' and a.aaz159=c.aaz159(+) and (b.aaz157 =(select max(g.aaz157) from ac20 g where g.aaz159=a.aaz159)  or b.aaz157 is null) and a.aac001=" + aac001 + " and a.aaz159 not  " + 
/* 43 */       "in (select h.aaz159 from ac02 h,ac20 k where h.aaz159=k.aaz159 and h.aac008='1' and k.aac031 in ('1','4') and h.aac001=" + aac001 + ") " + 
/* 44 */       "group by a.aaz159,a.eac070,a.aae140,a.aae041,a.aae042,a.aac033,b.aae180,b.aaz289,a.aac008," + 
/* 45 */       "b.aac031,b.aae030,d.aae044,aae036,b.aac013,b.eac066,b.aae031,a.aae200 order by aae140 asc,aae036 desc";
/* 46 */     CommQueryBS bs = new CommQueryBS();
/* 47 */     return bs.query(sql.toString(), "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\communitymgmt\bs\MedicalInsureQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
