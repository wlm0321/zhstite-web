/*    */ package WEB.com.insigma.siis.local.module.civilmgmt.spendingtypeapproval;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*    */ import com.insigma.siis.local.business.civilmgmt.spendingtypeapproval.SpendingTypeApprovalBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.civilmgmt.districtcheck.DistrictCheckDTO;
/*    */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*    */ import com.insigma.siis.local.module.civilmgmt.towncheck.TownCheckDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SpendingTypeApprovalVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<TownCheckDTO> checkPerson(String aac001) throws AppException {
/* 23 */     return (new SpendingTypeApprovalBS()).checkPerson(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public AlterInfoDTO takeInfo(String aac001, String aaz002, String aaz308) throws AppException {
/* 34 */     return (new SpendingTypeApprovalBS()).takeInfo(aac001, aaz002, aaz308);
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
/*    */   public void save(DistrictCheckDTO dto) throws AppException {
/* 46 */     Long aaz002 = BusinessLogBS.initializeBusLog("H00004", "2");
/*    */     
/* 48 */     dto.setHkc037((new CivilUtil()).takeUserArea());
/* 49 */     (new SpendingTypeApprovalBS()).save(dto);
/* 50 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\spendingtypeapproval\SpendingTypeApprovalVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
