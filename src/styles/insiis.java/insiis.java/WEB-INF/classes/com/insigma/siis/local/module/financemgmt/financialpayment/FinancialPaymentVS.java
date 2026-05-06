/*    */ package WEB.com.insigma.siis.local.module.financemgmt.financialpayment;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.finance.bs.Ad41DTO;
/*    */ import com.insigma.siis.local.business.finance.bs.FinancialPaymentBS;
/*    */ import com.insigma.siis.local.module.financemgmt.financialpayment.FinancialPaymentFormDTO;
/*    */ import java.util.List;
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
/*    */ public class FinancialPaymentVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Ad41DTO> query(String begin_date, String end_date, String param1) throws AppException {
/* 30 */     return (new FinancialPaymentBS()).querys(begin_date, end_date, param1);
/*    */   }
/*    */   public List<Ad41DTO> selectChange(String aae002, String param1) throws AppException {
/* 33 */     return (new FinancialPaymentBS()).selectChange(aae002, param1);
/*    */   }
/*    */ 
/*    */   
/*    */   public Long save(FinancialPaymentFormDTO formDTO) throws AppException {
/*    */     Long aaz002;
/* 39 */     if (formDTO.getParams().equals("RTTRMT_NJS")) {
/* 40 */       aaz002 = BusinessLogBS.initializeBusLog("D10042", "2");
/*    */     } else {
/* 42 */       aaz002 = BusinessLogBS.initializeBusLog("D10041", "2");
/*    */     } 
/* 44 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AD41");
/* 45 */     Ad41DTO dto = new Ad41DTO();
/* 46 */     BeanUtil.propertyCopy(formDTO, dto);
/* 47 */     dto.setAaz308(aaz308);
/* 48 */     FinancialPaymentBS financialPaymentBS = new FinancialPaymentBS();
/* 49 */     financialPaymentBS.setDto(dto);
/* 50 */     financialPaymentBS.save();
/* 51 */     AuditManager.addAudit(aaz002);
/* 52 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 61 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 72 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\financialpayment\FinancialPaymentVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
