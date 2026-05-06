/*    */ package WEB.com.insigma.siis.local.module.civilmgmt.terminate;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*    */ import com.insigma.siis.local.business.civilmgmt.inforeg.personInfoDTO;
/*    */ import com.insigma.siis.local.business.civilmgmt.terminate.TerminateBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*    */ import com.insigma.siis.local.module.civilmgmt.terminate.TerminateDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ 
/*    */ public class TerminateVS extends VSSupport {
/*    */   public boolean clickFlag = false;
/*    */   
/*    */   public personInfoDTO checkPerson(String aac001) throws AppException {
/* 18 */     return (new TerminateBS()).checkPerson(aac001);
/*    */   }
/*    */   
/*    */   public AlterInfoDTO takeInfo(String aac001) throws AppException {
/* 22 */     return (new TerminateBS()).takeInfo(aac001);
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
/*    */   public void save(TerminateDTO infodto) throws AppException {
/* 34 */     if (!this.clickFlag) {
/* 35 */       this.clickFlag = true;
/*    */     } else {
/* 37 */       throw new AppException("璇峰嬁閲嶅鐐瑰嚮淇濆瓨鎸夐挳");
/*    */     } 
/*    */     
/* 40 */     Long aaz002 = BusinessLogBS.initializeBusLog("H00005", "2");
/* 41 */     infodto.setAaz002(aaz002);
/* 42 */     Long aae002 = (new SysCal()).getPyym();
/* 43 */     infodto.setAae002(aae002);
/* 44 */     infodto.setHkc037((new CivilUtil()).takeUserArea());
/* 45 */     (new TerminateBS()).save(infodto);
/* 46 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\terminate\TerminateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
