/*    */ package WEB.com.insigma.siis.local.module.fundcollection.taxinterface4211;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.CommQueryBS;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.TaxInterface4205SingleBS;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.TaxInterface4211BS;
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
/*    */ 
/*    */ 
/*    */ public class TaxInterface4211VS
/*    */   extends VSSupport
/*    */ {
/*    */   public String getDsqybm(Long id, String flag) throws AppException {
/* 27 */     TaxInterface4205SingleBS bs = new TaxInterface4205SingleBS();
/* 28 */     return bs.getDsqybm(id, flag);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long send4211(String dsqybm, Long aae030, Long aae031) throws AppException {
/* 39 */     TaxInterface4211BS bs = new TaxInterface4211BS();
/* 40 */     return bs.send4211(dsqybm, aae030, aae031);
/*    */   }
/*    */   
/*    */   public PageQueryData searchPersonInfo(String dsqybm, Long aae030, Long aae031, int start, int limit) throws AppException {
/* 44 */     StringBuffer sb = new StringBuffer();
/* 45 */     sb.append("Select a.Bm, a.Mc, a.Dsqybm From ");
/* 46 */     sb.append("(Select a.Aab001 Bm, b.Aab004 Mc, a.Aab030 Dsqybm,2 flag ");
/* 47 */     sb.append("From Ab01 a, Ae10 b Where a.Aaz001 = b.Aaz001 and exists (select 1 from ab02 c where c.aaz001=a.aaz001 And c.Aab033 = '2' and c.aab051='1') And Trim(a.Aab030) Is Not Null ");
/* 48 */     sb.append("Union All ");
/* 49 */     sb.append("Select a.Eac001 Bm, a.Aac003 Mc, b.Aac156 Dsqybm,1 flag");
/* 50 */     sb.append(" From Ac01 a, Ac10 b  Where a.Aac001 = b.Aac001 And b.Aac155 = 'EAC151'  And Trim(b.Aac156) Is Not Null ) a ");
/* 51 */     sb.append(" Where Not Exists (Select 1 From Taxdb04 b Where b.Dsqybm = a.Dsqybm And b.Jzrq Between " + aae030 + " and " + aae031 + ")");
/* 52 */     sb.append(" And Exists (Select 1 From taxdb03 c Where c.sbbm=a.dsqybm And c.flag='1' And c.sbcsyzsyf<=" + (aae030.longValue() / 100L) + ")");
/* 53 */     if (dsqybm != null && !dsqybm.equals("")) {
/* 54 */       sb.append("    And a.Dsqybm = '" + dsqybm + "'");
/*    */     } else {
/* 56 */       sb.append(" and a.flag=2");
/*    */     } 
/*    */     
/* 59 */     SearchDTO searchDTO = new SearchDTO();
/* 60 */     searchDTO.setSearchText(sb.toString());
/* 61 */     searchDTO.setStart(start);
/* 62 */     searchDTO.setLimit(limit);
/* 63 */     CommQueryBS bs = new CommQueryBS();
/* 64 */     return bs.query(searchDTO.getSearchText(), "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*    */   }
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
/*    */   public void save(String aab030) throws AppException {
/* 88 */     TaxInterface4211BS bs = new TaxInterface4211BS();
/* 89 */     bs.save(Long.valueOf(0L), Long.valueOf(0L), aab030);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\taxinterface4211\TaxInterface4211VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
