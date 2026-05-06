/*    */ package WEB.com.insigma.siis.local.module.financemgmt.financialpayments;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.finance.bs.Ad41DTO;
/*    */ import com.insigma.siis.local.business.finance.bs.FinacialPaymentsBS;
/*    */ import com.insigma.siis.local.module.financemgmt.financialpayments.FinancialpaymentsFromDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FinacialPaymentsVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Ad41DTO> query(String aae002) throws AppException {
/* 24 */     return (new FinacialPaymentsBS()).query(aae002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<Ad41DTO> selectChange(String aae002) throws AppException {
/* 33 */     return (new FinacialPaymentsBS()).selectChange(aae002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(FinancialpaymentsFromDTO formDTO) throws AppException {
/* 43 */     Long aaz002 = BusinessLogBS.initializeBusLog("D10041", "2");
/* 44 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AD41");
/* 45 */     Ad41DTO dto = new Ad41DTO();
/* 46 */     BeanUtil.propertyCopy(formDTO, dto);
/* 47 */     dto.setAaz308(aaz308);
/* 48 */     FinacialPaymentsBS financialPaymentsBS = new FinacialPaymentsBS();
/* 49 */     financialPaymentsBS.setDto(dto);
/* 50 */     financialPaymentsBS.save();
/* 51 */     AuditManager.addAudit(aaz002);
/*    */     
/* 53 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 62 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 73 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\financialpayments\FinacialPaymentsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
