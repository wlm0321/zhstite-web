/*    */ package WEB.com.insigma.siis.local.module.financemgmt.perccbbackaccountmgmt;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.finance.bs.PerBankAccountDTO;
/*    */ import com.insigma.siis.local.business.finance.bs.PerCCBBankAccountBS;
/*    */ import com.insigma.siis.local.util.SysCal;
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
/*    */ public class PerCCBBackAccountVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PerBankAccountDTO getPerCCBAccount(Long aac001) throws AppException {
/* 26 */     PerCCBBankAccountBS bs = new PerCCBBankAccountBS();
/* 27 */     return bs.getPerCCBAccount(aac001);
/*    */   }
/*    */   
/*    */   public void save(PerBankAccountDTO dto) throws AppException {
/* 31 */     Long aaz002 = BusinessLogBS.initializeBusLog("D10054", "2");
/* 32 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AD78");
/* 33 */     dto.setAaz002(aaz002);
/* 34 */     dto.setAaz308(aaz308);
/* 35 */     Long aae002 = (new SysCal()).getPjym();
/* 36 */     dto.setAae002(aae002);
/* 37 */     PerCCBBankAccountBS bs = new PerCCBBankAccountBS();
/* 38 */     bs.setDto(dto);
/* 39 */     bs.save();
/* 40 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long sno) throws AppException {
/* 48 */     BusinessLogBS.eventAudit(sno, (IEventAudit)new Object(this));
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
/*    */     try {
/* 62 */       BusinessLogBS.auditBusLog(sno, "1", "1");
/* 63 */     } catch (Exception e) {
/* 64 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\perccbbackaccountmgmt\PerCCBBackAccountVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
