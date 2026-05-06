/*    */ package WEB.com.insigma.siis.local.module.financemgmt.jbfinancecertificateall;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.finance.bs.JBFinanceCertificateAllBS;
/*    */ import com.insigma.siis.local.business.finance.bs.JBFinanceCertificateAllDTO;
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
/*    */ public class JBFinanceCertificateAllVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData getAd13(String ead005, String aaa121_s, String ead040, String ead130, String begin_time, String end_time, int start, int limit) throws AppException {
/* 33 */     return (new JBFinanceCertificateAllBS()).getAd13(ead005, aaa121_s, ead040, ead130, begin_time, end_time, start, limit);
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
/*    */   public Double getTotal(String ead005, String aaa121_s, String ead040, String ead130, String begin_time, String end_time) throws AppException {
/* 49 */     return (new JBFinanceCertificateAllBS()).getTotal(ead005, aaa121_s, ead040, ead130, begin_time, end_time);
/*    */   }
/*    */ 
/*    */   
/*    */   public Object CreateFinanceCertificate(JBFinanceCertificateAllDTO dto) throws AppException {
/* 54 */     Long aaz002 = BusinessLogBS.initializeBusLog("D10078", "1");
/* 55 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AD56");
/* 56 */     JBFinanceCertificateAllBS fbs = new JBFinanceCertificateAllBS();
/* 57 */     dto.setAaz002(aaz002);
/* 58 */     dto.setAaz308(aaz308);
/* 59 */     fbs.setDto(dto);
/* 60 */     fbs.save();
/*    */     
/* 62 */     AuditManager.addAudit(aaz002);
/* 63 */     return aaz308;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long businessID) throws AppException {
/* 73 */     BusinessLogBS.eventAudit(businessID, (IEventAudit)new Object(this));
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
/* 86 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\jbfinancecertificateall\JBFinanceCertificateAllVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
