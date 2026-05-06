/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.reimburseretrieve;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedFundPaySectionDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedReiRegInfDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.QueryExpMasterDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ReiRetrieveEventBS;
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
/*    */ 
/*    */ public class ReimburseRetrieveVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> getGridInfo(QueryExpMasterDTO qemDTO) throws AppException {
/* 31 */     return (new ReiRetrieveEventBS()).getGridInfo(qemDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<?> queryGrid1Info(Long aaz217) throws AppException {
/* 41 */     return (new ReiRetrieveEventBS()).queryGrid1Info(aaz217);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MedFundPaySectionDTO doCount(MedReiRegInfDTO mrriDTO) throws AppException {
/* 49 */     ReiRetrieveEventBS reeBS = new ReiRetrieveEventBS();
/* 50 */     return reeBS.doCount(mrriDTO);
/*    */   }
/*    */   
/*    */   public MedFundPaySectionDTO doSave(MedReiRegInfDTO mrriDTO) throws AppException {
/* 54 */     Long aaz002 = BusinessLogBS.initializeBusLog("K10001", "2");
/* 55 */     mrriDTO.setAaz002(aaz002);
/* 56 */     ReiRetrieveEventBS reeBS = new ReiRetrieveEventBS();
/* 57 */     MedFundPaySectionDTO mfpsDTO = reeBS.doSave(mrriDTO);
/* 58 */     AuditManager.addAudit(aaz002);
/*    */     
/* 60 */     PrintManager.addBillPrint("YW03010017", "", "JZID " + mfpsDTO.getAaz216(), true, 1);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 68 */     return mfpsDTO;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\reimburseretrieve\ReimburseRetrieveVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
