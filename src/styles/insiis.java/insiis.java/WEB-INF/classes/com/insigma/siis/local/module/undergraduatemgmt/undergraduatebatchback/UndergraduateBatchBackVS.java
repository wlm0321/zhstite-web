/*    */ package WEB.com.insigma.siis.local.module.undergraduatemgmt.undergraduatebatchback;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessInsureRegBS;
/*    */ import com.insigma.siis.local.business.undergraduatemgmt.bs.UndergraduateBatchBackEventBS;
/*    */ import com.insigma.siis.local.module.undergraduatemgmt.undergraduatebatchback.UndergraduateBatchBackDTO;
/*    */ 
/*    */ 
/*    */ public class UndergraduateBatchBackVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData searchPersonInfo(Long aae001, String eac116, int start, int limit) throws AppException {
/* 19 */     StringBuffer sb = new StringBuffer();
/* 20 */     sb.append("Select a.aac001,a.eac001,a.aae135,a.aac003,a.aac004,b.eac117,b.eac118,b.eac119,b.eac120 From ac01 a, ac85 b,(Select a.aac001 From ac02 a, aa03 b Where a.aae140 In ('25','26','27') And a.aac008='1' And a.aae041=b.aae041 And b.aae001=" + 
/*    */         
/* 22 */         aae001 + " Group By a.aac001 Having Count(0)>1) c " + 
/* 23 */         "Where a.aac001=c.aac001 And a.aae135=b.aae135 And b.eac116='" + eac116 + "'");
/* 24 */     SearchDTO searchDTO = new SearchDTO();
/* 25 */     searchDTO.setSearchText(sb.toString());
/* 26 */     searchDTO.setStart(start);
/* 27 */     searchDTO.setLimit(limit);
/* 28 */     PageQueryData data = (new LandlessInsureRegBS()).searchPersonInfo(searchDTO);
/* 29 */     return data;
/*    */   }
/*    */ 
/*    */   
/*    */   public Long save(UndergraduateBatchBackDTO dto) throws AppException {
/* 34 */     Long aaz002 = BusinessLogBS.initializeBusLog("A20034", "1");
/* 35 */     UndergraduateBatchBackEventBS bs = new UndergraduateBatchBackEventBS();
/* 36 */     bs.setAae001(dto.getAae001());
/* 37 */     bs.setAaz002(aaz002);
/* 38 */     bs.setEac116(dto.getEac116());
/* 39 */     bs.save();
/* 40 */     AuditManager.addAudit(aaz002);
/* 41 */     PrintManager.addBillPrint("YW01010093", "", "eac116 " + dto.getEac116() + 
/* 42 */         " aae001 " + dto.getAae001() + " aaz002 " + aaz002, true, 1);
/* 43 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long businessID) throws AppException {
/* 50 */     UndergraduateBatchBackEventBS bs = new UndergraduateBatchBackEventBS();
/* 51 */     bs.setAaz002(businessID);
/* 52 */     bs.audit();
/* 53 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\undergraduatemgm\\undergraduatebatchback\UndergraduateBatchBackVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
