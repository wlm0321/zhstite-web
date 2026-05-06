/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.retiredtwotimereimbursement;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.retiredtwotimereimbursement.bs.MedFundPaySectionDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.retiredtwotimereimbursement.bs.MedReiRegInfDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.retiredtwotimereimbursement.bs.QueryExpMasterDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.retiredtwotimereimbursement.bs.RetiredTwoTimeReimbursementBS;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RetiredTwoTimeReimbursementVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> getGridInfo(QueryExpMasterDTO qemDTO) throws AppException {
/* 23 */     return (new RetiredTwoTimeReimbursementBS()).getGridInfo(qemDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<?> queryGrid1Info(Long aaz216) throws AppException {
/* 33 */     return (new RetiredTwoTimeReimbursementBS()).queryGrid1Info(aaz216);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MedFundPaySectionDTO doCount(MedReiRegInfDTO mrriDTO) throws AppException {
/* 41 */     RetiredTwoTimeReimbursementBS reeBS = new RetiredTwoTimeReimbursementBS();
/* 42 */     return reeBS.doCount(mrriDTO);
/*    */   }
/*    */   
/*    */   public MedFundPaySectionDTO doSave(MedReiRegInfDTO mrriDTO) throws AppException {
/* 46 */     Long aaz002 = BusinessLogBS.initializeBusLog("K10001", "2");
/* 47 */     mrriDTO.setAaz002(aaz002);
/* 48 */     RetiredTwoTimeReimbursementBS reeBS = new RetiredTwoTimeReimbursementBS();
/* 49 */     MedFundPaySectionDTO mfpsDTO = reeBS.doSave(mrriDTO);
/* 50 */     AuditManager.addAudit(aaz002);
/*    */     
/* 52 */     PrintManager.addBillPrint("YW03010017", "", "JZID " + mfpsDTO.getAaz216(), true, 1);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 60 */     return mfpsDTO;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\retiredtwotimereimbursement\RetiredTwoTimeReimbursementVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
