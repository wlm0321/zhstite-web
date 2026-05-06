/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.shixishenglaorengs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShiXiShengRaoRenGSBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.insuredmgmt.retirement.RetirementBS;
/*    */ import com.insigma.siis.local.module.insuredmgmt.shixishenglaorengs.ShiXiShengLaoRenGSDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.shixishenglaorengs.ShixiShengLaoRenForm;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ShiXiShengLaoRenGSVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Ab02> getab02Info(Long aaz001) {
/* 20 */     return (new ShiXiShengRaoRenGSBS()).getAb02Info(aaz001);
/*    */   }
/*    */   public ShiXiShengLaoRenGSDTO getBaseInfo(Long aac001, Long aaz001) {
/* 23 */     return (new ShiXiShengRaoRenGSBS()).getBaseInfo(aac001, aaz001);
/*    */   }
/*    */   public ShiXiShengLaoRenGSDTO check(Long aac001, Long aaz001, String eac066) throws AppException {
/* 26 */     return (new ShiXiShengRaoRenGSBS()).check(aac001, aaz001, eac066);
/*    */   }
/*    */   public void save(ShixiShengLaoRenForm form) throws AppException {
/* 29 */     RetirementBS bs = new RetirementBS();
/* 30 */     Long aaz002 = BusinessLogBS.initializeBusLog("A20184", "1");
/* 31 */     form.setAaz002(aaz002);
/* 32 */     (new ShiXiShengRaoRenGSBS()).save(form);
/* 33 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 44 */     (new ShiXiShengRaoRenGSBS()).audit(aaz002);
/*    */ 
/*    */ 
/*    */     
/*    */     try {
/* 49 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 50 */     } catch (Exception e) {
/* 51 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\shixishenglaorengs\ShiXiShengLaoRenGSVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
