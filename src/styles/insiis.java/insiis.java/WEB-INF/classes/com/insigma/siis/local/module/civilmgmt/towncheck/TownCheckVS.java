/*    */ package WEB.com.insigma.siis.local.module.civilmgmt.towncheck;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*    */ import com.insigma.siis.local.business.civilmgmt.towncheck.TownCheckBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*    */ import com.insigma.siis.local.module.civilmgmt.towncheck.TownCheckDTO;
/*    */ import com.insigma.siis.local.module.civilmgmt.towncheck.TownCheckSaveDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class TownCheckVS
/*    */   extends VSSupport {
/*    */   public List<TownCheckDTO> checkPerson(String aac001) throws AppException {
/* 17 */     return (new TownCheckBS()).checkPerson(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public AlterInfoDTO takeInfo(String aac001) throws AppException {
/* 28 */     return (new TownCheckBS()).takeInfo(aac001);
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
/*    */   public void save(TownCheckSaveDTO dto) throws AppException {
/* 40 */     Long aaz002 = BusinessLogBS.initializeBusLog("H00003", "2");
/* 41 */     dto.setAaz002(aaz002);
/* 42 */     dto.setHkc037((new CivilUtil()).takeUserArea());
/* 43 */     (new TownCheckBS()).save(dto);
/* 44 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\towncheck\TownCheckVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
