/*    */ package WEB.com.insigma.siis.local.module.financemgmt.fundentrybyicbcback;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.finance.bs.FundEntryByICBCBackBS;
/*    */ import com.insigma.siis.local.business.finance.bs.FundEntryByICBCDTO;
/*    */ 
/*    */ public class FundEntryByICBCBackVS
/*    */   extends VSSupport {
/*    */   public FundEntryByICBCDTO getFundEntryByICBCB(String ead184) throws AppException {
/* 14 */     FundEntryByICBCBackBS bs = new FundEntryByICBCBackBS();
/* 15 */     return bs.getFundEntryByICBCB(ead184);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(FundEntryByICBCDTO dto) throws AppException {
/* 21 */     Long aaz002 = BusinessLogBS.initializeBusLog("D10053", "1");
/* 22 */     FundEntryByICBCBackBS bs = new FundEntryByICBCBackBS();
/* 23 */     bs.setDto(dto);
/* 24 */     bs.setAaz002(aaz002);
/* 25 */     bs.save();
/* 26 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */   
/*    */   public void audit(Long sno) throws AppException {
/* 30 */     BusinessLogBS.eventAudit(sno, (IEventAudit)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     try {
/* 40 */       BusinessLogBS.auditBusLog(sno, "1", "1");
/* 41 */     } catch (Exception e) {
/* 42 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\fundentrybyicbcback\FundEntryByICBCBackVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
