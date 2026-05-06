/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.paycostauditing;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.CooperativeMedFundCalcDTO;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.PayCostAuditingBS;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.paycostauditing.PayCostAuditingDto;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class PayCostAuditingVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<CooperativeMedFundCalcDTO> loadInsureInfo(Long aaz001, String eac132, String aae135) throws AppException {
/* 20 */     PayCostAuditingBS bs = new PayCostAuditingBS();
/* 21 */     return bs.loadInsureInfo(aaz001, eac132, aae135);
/*    */   }
/*    */   
/*    */   public PageQueryData getInsureInfo(Long aaz001, String eac132, String aae135, int start, int limit) throws AppException {
/* 25 */     SearchDTO searchDTO = new SearchDTO();
/* 26 */     searchDTO.setStart(start);
/* 27 */     searchDTO.setLimit(limit);
/* 28 */     PayCostAuditingBS bs = new PayCostAuditingBS();
/* 29 */     return bs.getPersonInfoByAaz001(searchDTO, aaz001, eac132, aae135);
/*    */   }
/*    */   
/*    */   public Long save(PayCostAuditingDto dto) throws AppException {
/* 33 */     Long aaz002 = null;
/*    */     try {
/* 35 */       aaz002 = BusinessLogBS.initializeBusLog("N20009", "1");
/* 36 */     } catch (Exception e) {
/* 37 */       throw new AppException("鏃ュ織鐢熸垚澶辫触");
/*    */     } 
/* 39 */     PayCostAuditingBS bs = new PayCostAuditingBS();
/* 40 */     dto.setAaz002(aaz002);
/* 41 */     bs.save(dto);
/* 42 */     AuditManager.addAudit(aaz002);
/* 43 */     PrintManager.addBillPrint("JX11071909", "", "aaz002 " + aaz002, true, 1);
/* 44 */     PrintManager.addBillPrint("JX11071910", "", "aaz002 " + aaz002, true, 2);
/*    */     
/* 46 */     return aaz002;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\paycostauditing\PayCostAuditingVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
