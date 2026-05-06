/*    */ package WEB.com.insigma.siis.local.module.financemgmt.sendbanksb;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.finance.bs.CentralizedPaymentBS;
/*    */ import com.insigma.siis.local.business.finance.bs.FinancePayDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SendBankSbVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<FinancePayDTO> querySendInfo(Long begin, Long end, String aaz030) throws AppException {
/* 23 */     CentralizedPaymentBS bs = new CentralizedPaymentBS();
/* 24 */     return bs.queryPayInfoacdhFail(begin, end, aaz030);
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(FinancePayDTO financepayimportDTO) throws AppException {
/* 29 */     Long aaz002 = BusinessLogBS.initializeBusLog("D10028", "2");
/* 30 */     String jsonstr = financepayimportDTO.getEzd001s();
/* 31 */     String[] vounoArray = jsonstr.split(",");
/* 32 */     for (int i = 0; i < vounoArray.length; i++) {
/* 33 */       String vouno = vounoArray[i];
/* 34 */       if (!"0".equals(vouno)) {
/* 35 */         CentralizedPaymentBS yhbs = new CentralizedPaymentBS();
/* 36 */         yhbs.savehz(vouno, "0120003");
/* 37 */         String updateSQL = "update acdh set aae117='1' where aaz030=(select aaz030 from we21 where bsb001='" + vouno + "')";
/* 38 */         HBUtil.executeUpdate(updateSQL);
/* 39 */         String updateSQLWe21 = "update we21 set aaz031=aaz030 where aaz030='" + vouno + "'";
/* 40 */         HBUtil.executeUpdate(updateSQLWe21);
/*    */       } 
/*    */     } 
/*    */     
/* 44 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\sendbanksb\SendBankSbVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
