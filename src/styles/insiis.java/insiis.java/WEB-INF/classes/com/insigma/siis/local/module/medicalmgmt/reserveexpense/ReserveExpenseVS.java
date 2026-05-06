/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.reserveexpense;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs.ReserveExpenseBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs.ReserveExpenseDTO;
/*    */ import java.sql.SQLException;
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
/*    */ public class ReserveExpenseVS
/*    */   extends VSSupport
/*    */ {
/*    */   public ReserveExpenseDTO reserveQuery(Integer aae001) throws AppException {
/* 27 */     return (new ReserveExpenseBS()).reserveQuery(aae001);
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
/*    */   public void save(ReserveExpenseDTO reDTO) throws AppException, SQLException {
/* 41 */     Long aaz002 = null;
/*    */     try {
/* 43 */       aaz002 = BusinessLogBS.initializeBusLog("K10056", "1");
/* 44 */     } catch (Exception e) {
/* 45 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 47 */     reDTO.setAaz002(aaz002);
/* 48 */     ReserveExpenseBS reBS = new ReserveExpenseBS();
/* 49 */     reBS.setReDTO(reDTO);
/* 50 */     reBS.save();
/* 51 */     AuditManager.addAudit(aaz002);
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
/*    */   public void audit(Long aaz002) throws AppException {
/* 63 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*    */     try {
/* 82 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 83 */     } catch (Exception e) {
/* 84 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\reserveexpense\ReserveExpenseVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
