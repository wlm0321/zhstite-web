/*    */ package WEB.com.insigma.siis.local.module.financemgmt.certificate;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.finance.bs.Ad42DTO;
/*    */ import com.insigma.siis.local.business.finance.bs.CertificateBS;
/*    */ import com.insigma.siis.local.business.finance.bs.CertificateDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CertificateVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<CertificateDTO> count(String eac064) throws AppException {
/* 23 */     return (new CertificateBS()).count(eac064);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<Ad42DTO> select(String eac064) throws AppException {
/* 32 */     return (new CertificateBS()).select(eac064);
/*    */   }
/*    */   
/*    */   public void save(CertificateDTO dto) throws AppException {
/* 36 */     Long aaz002 = BusinessLogBS.initializeBusLog("D10057", "2");
/*    */     
/* 38 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AD42");
/* 39 */     dto.setAaz308(aaz308);
/* 40 */     CertificateBS bs = new CertificateBS();
/* 41 */     bs.setCdto(dto);
/* 42 */     bs.save();
/* 43 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */   public void audit(Long aaz002) throws AppException {
/* 46 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 57 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\certificate\CertificateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
