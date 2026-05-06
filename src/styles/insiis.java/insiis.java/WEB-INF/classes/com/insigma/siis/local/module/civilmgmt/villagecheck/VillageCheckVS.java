/*    */ package WEB.com.insigma.siis.local.module.civilmgmt.villagecheck;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.civilmgmt.villagecheck.ArchiveQueryDTO;
/*    */ import com.insigma.siis.local.business.civilmgmt.villagecheck.VillageCheckBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.civilmgmt.villagecheck.VillageCheckFormDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class VillageCheckVS
/*    */   extends VSSupport
/*    */ {
/*    */   public ArchiveQueryDTO getPeopleArchiveQuery(Long aac001) throws AppException {
/* 19 */     VillageCheckBS bs = new VillageCheckBS();
/* 20 */     return bs.getPersonArchiveQuery(aac001, "change");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(VillageCheckFormDTO dto) throws AppException {
/* 31 */     Long aaz002 = BusinessLogBS.initializeBusLog("H00002", "2");
/* 32 */     dto.setAaz002(aaz002);
/* 33 */     (new VillageCheckBS()).save(dto);
/* 34 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\villagecheck\VillageCheckVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
