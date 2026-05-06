/*    */ package WEB.com.insigma.siis.local.module.civilmgmt.spendingtypepoverty;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.InterfaceQueryDTO;
/*    */ import com.insigma.siis.local.business.civilmgmt.spendingtypepoverty.SpendingTypePovertyBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.module.civilmedical.civilmedclaimsaudit.CivilMedClaimsAuditDTO;
/*    */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*    */ import com.insigma.siis.local.module.civilmgmt.spendingtypepoverty.SpendingTypePovertyDTO;
/*    */ import com.insigma.siis.local.module.civilmgmt.towncheck.TownCheckDTO;
/*    */ import java.text.ParseException;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SpendingTypePovertyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<TownCheckDTO> checkPerson(String aac001) throws AppException {
/* 26 */     return (new SpendingTypePovertyBS()).checkPerson(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public AlterInfoDTO takeInfo(InterfaceQueryDTO dto) throws AppException {
/* 37 */     return (new SpendingTypePovertyBS()).takeInfo(dto);
/*    */   }
/*    */ 
/*    */   
/*    */   public CivilMedClaimsAuditDTO takeMedExpenses(CivilMedClaimsAuditDTO dto) throws AppException {
/* 42 */     return (new SpendingTypePovertyBS()).takeMedExpenses(dto);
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
/*    */   public void save(SpendingTypePovertyDTO dto) throws AppException, ParseException {
/* 55 */     Long aaz002 = BusinessLogBS.initializeBusLog("H00009", "2");
/* 56 */     dto.setAaz002(aaz002);
/*    */     
/* 58 */     dto.setHkc037((new CivilUtil()).takeUserArea());
/* 59 */     (new SpendingTypePovertyBS()).save(dto);
/* 60 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 64 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 72 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\spendingtypepoverty\SpendingTypePovertyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
