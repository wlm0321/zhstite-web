/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.projectisregisteredchange;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.civilmgmt.projectisregisteredchange.ProjectIsRegisteredChangeBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.oldagemgmt.projectisregistered.ProjectIsRegisteredDTO;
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
/*    */ public class ProjectIsRegisteredChangeVS
/*    */   extends VSSupport
/*    */ {
/*    */   private Long aaz002;
/*    */   
/*    */   public ProjectIsRegisteredDTO getAllOrginfo(String aab001) throws AppException {
/* 29 */     ProjectIsRegisteredChangeBS bs = new ProjectIsRegisteredChangeBS();
/* 30 */     return bs.getAllOrginfo(aab001);
/*    */   }
/*    */   
/*    */   public void save(ProjectIsRegisteredDTO dto) throws AppException {
/* 34 */     ProjectIsRegisteredChangeBS bs = new ProjectIsRegisteredChangeBS();
/* 35 */     bs.ProjectIsRegistered(dto);
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 39 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\projectisregisteredchange\ProjectIsRegisteredChangeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
