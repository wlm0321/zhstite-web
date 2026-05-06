/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.conceitedmaintain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.ConceitedMaintainBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.ConceitedMaintainDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.ConceitedMaintainEventBS;
/*    */ import java.sql.SQLException;
/*    */ import java.util.List;
/*    */ 
/*    */ public class ConceitedMaintainVS
/*    */   extends VSSupport {
/*    */   public List<?> query(ConceitedMaintainDTO cmdto) {
/* 17 */     ConceitedMaintainBS cmbs = new ConceitedMaintainBS();
/* 18 */     return cmbs.query();
/*    */   }
/*    */   
/*    */   public void save(ConceitedMaintainDTO cmdto) throws NumberFormatException, AppException, SQLException {
/* 22 */     Long aaz002 = null;
/*    */     try {
/* 24 */       aaz002 = BusinessLogBS.initializeBusLog("K10054", "1");
/*    */     }
/* 26 */     catch (Exception e) {
/* 27 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 29 */     cmdto.setAaz002(aaz002);
/* 30 */     ConceitedMaintainEventBS cmbs = new ConceitedMaintainEventBS();
/* 31 */     cmbs.setMaindto(cmdto);
/* 32 */     cmbs.save();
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
/* 44 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     try {
/* 68 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 69 */     } catch (Exception e) {
/* 70 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\conceitedmaintain\ConceitedMaintainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
