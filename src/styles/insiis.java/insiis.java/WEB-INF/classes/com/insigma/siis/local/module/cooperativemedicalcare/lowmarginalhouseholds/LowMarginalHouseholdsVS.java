/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.lowmarginalhouseholds;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLBackDTO;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLPublicBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLnewpeopleBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.LowMarginalHouseholdsBS;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.lowmarginalhouseholds.LowMarginalHouseholdsDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LowMarginalHouseholdsVS
/*    */   extends VSSupport
/*    */ {
/*    */   public boolean opinionExistsAc45(Long aac001) throws AppException {
/* 25 */     return (new HZYLPublicBS()).opinionExistsAc45(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public HZYLBackDTO getACN2(Long aac001) throws AppException {
/* 35 */     return (new HZYLnewpeopleBS()).getACN2(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean judgeLowMarginalHouseholds(Long aac001) throws AppException {
/* 43 */     return (new LowMarginalHouseholdsBS()).judgeLowMarginalHouseholds(aac001);
/*    */   }
/*    */   
/*    */   public Long save(LowMarginalHouseholdsDTO dto) throws AppException {
/* 47 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 48 */     Long aaz002 = null;
/*    */     try {
/* 50 */       aaz002 = BusinessLogBS.initializeBusLog("N20013", "1");
/* 51 */     } catch (Exception e) {
/* 52 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/*    */     
/* 55 */     (new LowMarginalHouseholdsBS()).save(dto, aaz002);
/* 56 */     AuditManager.addAudit(aaz002);
/* 57 */     return aaz002;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\lowmarginalhouseholds\LowMarginalHouseholdsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
