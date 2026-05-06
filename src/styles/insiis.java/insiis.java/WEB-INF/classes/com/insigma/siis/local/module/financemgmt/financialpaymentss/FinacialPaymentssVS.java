/*    */ package WEB.com.insigma.siis.local.module.financemgmt.financialpaymentss;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.finance.bs.Ad41DTO;
/*    */ import com.insigma.siis.local.business.finance.bs.FinacialPaymentssBS;
/*    */ import com.insigma.siis.local.module.financemgmt.financialpaymentss.FinancialPaymentFormDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FinacialPaymentssVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Ad41DTO> query(String aae002) throws AppException {
/* 22 */     return (new FinacialPaymentssBS()).query(aae002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<Ad41DTO> selectChange(String aae002) throws AppException {
/* 31 */     return (new FinacialPaymentssBS()).selectChange(aae002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(FinancialPaymentFormDTO formDTO) throws AppException {
/* 41 */     Long aaz002 = BusinessLogBS.initializeBusLog("D10041", "2");
/* 42 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AD41");
/* 43 */     Ad41DTO dto = new Ad41DTO();
/* 44 */     BeanUtil.propertyCopy(formDTO, dto);
/* 45 */     dto.setAaz308(aaz308);
/* 46 */     FinacialPaymentssBS financialPaymentsBS = new FinacialPaymentssBS();
/* 47 */     financialPaymentsBS.setDto(dto);
/* 48 */     financialPaymentsBS.save();
/* 49 */     AuditManager.addAudit(aaz002);
/*    */     
/* 51 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 60 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 70 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\financialpaymentss\FinacialPaymentssVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
