/*    */ package WEB.com.insigma.siis.local.module.civilmgmt.towntercheck;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*    */ import com.insigma.siis.local.business.civilmgmt.towntercheck.TownTerCheckBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.civilmgmt.districtcheck.DistrictCheckDTO;
/*    */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*    */ import com.insigma.siis.local.module.civilmgmt.towncheck.TownCheckDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class TownTerCheckVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<TownCheckDTO> checkPerson(String aac001) throws AppException {
/* 18 */     return (new TownTerCheckBS()).checkPerson(aac001);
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
/* 29 */     return (new TownTerCheckBS()).takeInfo(aac001, aaz002, aaz308);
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
/* 41 */     Long aaz002 = BusinessLogBS.initializeBusLog("H00003", "2");
/*    */     
/* 43 */     dto.setHkc037((new CivilUtil()).takeUserArea());
/* 44 */     (new TownTerCheckBS()).save(dto);
/* 45 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\towntercheck\TownTerCheckVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
