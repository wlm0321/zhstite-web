/*    */ package WEB.com.insigma.siis.local.module.civilmgmt.edgeterminate;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*    */ import com.insigma.siis.local.business.civilmgmt.edgeterminate.EdgeTerminateBS;
/*    */ import com.insigma.siis.local.business.civilmgmt.inforeg.personInfoDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*    */ import com.insigma.siis.local.module.civilmgmt.terminate.TerminateDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ 
/*    */ 
/*    */ public class EdgeTerminateVS
/*    */   extends VSSupport
/*    */ {
/*    */   public boolean clickFlag = false;
/*    */   
/*    */   public personInfoDTO checkPerson(String aac001) throws AppException {
/* 21 */     return (new EdgeTerminateBS()).checkPerson(aac001);
/*    */   }
/*    */   
/*    */   public AlterInfoDTO takeInfo(String aac001) throws AppException {
/* 25 */     return (new EdgeTerminateBS()).takeInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(TerminateDTO infodto) throws AppException {
/* 36 */     if (!this.clickFlag) {
/* 37 */       this.clickFlag = true;
/*    */     } else {
/* 39 */       throw new AppException("璇峰嬁閲嶅鐐瑰嚮淇濆瓨鎸夐挳");
/*    */     } 
/*    */     
/* 42 */     Long aaz002 = BusinessLogBS.initializeBusLog("H00030", "2");
/* 43 */     infodto.setAaz002(aaz002);
/* 44 */     Long aae002 = (new SysCal()).getPyym();
/* 45 */     infodto.setAae002(aae002);
/* 46 */     infodto.setHkc037((new CivilUtil()).takeUserArea());
/* 47 */     (new EdgeTerminateBS()).save(infodto);
/* 48 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\edgeterminate\EdgeTerminateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
