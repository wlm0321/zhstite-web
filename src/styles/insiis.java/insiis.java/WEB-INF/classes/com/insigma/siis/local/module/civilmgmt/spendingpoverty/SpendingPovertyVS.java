/*    */ package WEB.com.insigma.siis.local.module.civilmgmt.spendingpoverty;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*    */ import com.insigma.siis.local.business.civilmgmt.inforeg.personInfoDTO;
/*    */ import com.insigma.siis.local.business.civilmgmt.spendingpoverty.SpendingPovertyBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*    */ import com.insigma.siis.local.module.civilmgmt.spendingpoverty.SpendingPovertyDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ 
/*    */ public class SpendingPovertyVS
/*    */   extends VSSupport {
/*    */   public boolean clickFlag = false;
/*    */   
/*    */   public personInfoDTO checkPerson(String aac001) throws AppException {
/* 19 */     return (new SpendingPovertyBS()).checkPerson(aac001);
/*    */   }
/*    */   
/*    */   public AlterInfoDTO takeInfo(String aac001) throws AppException {
/* 23 */     return (new SpendingPovertyBS()).takeInfo(aac001);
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
/*    */   public void save(SpendingPovertyDTO infodto) throws AppException {
/* 35 */     if (!this.clickFlag) {
/* 36 */       this.clickFlag = true;
/*    */     } else {
/* 38 */       throw new AppException("璇峰嬁閲嶅鐐瑰嚮淇濆瓨鎸夐挳");
/*    */     } 
/*    */     
/* 41 */     Long aaz002 = BusinessLogBS.initializeBusLog("H00005", "2");
/* 42 */     infodto.setAaz002(aaz002);
/* 43 */     Long aae002 = (new SysCal()).getPyym();
/* 44 */     infodto.setAae002(aae002);
/* 45 */     infodto.setHkc037((new CivilUtil()).takeUserArea());
/* 46 */     (new SpendingPovertyBS()).save(infodto);
/* 47 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\spendingpoverty\SpendingPovertyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
