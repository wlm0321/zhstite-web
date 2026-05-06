/*    */ package WEB.com.insigma.siis.local.module.landlessmgmt.landlessmove;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.landlessmgmt.bs.LandLessMoveBS;
/*    */ import com.insigma.siis.local.business.landlessmgmt.bs.LandLessMoveDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LandLessMoveVS
/*    */   extends VSSupport
/*    */ {
/*    */   private Long aaz002;
/*    */   
/*    */   public LandLessMoveDTO getPersonJbInfo(Long aac001) throws AppException {
/* 22 */     LandLessMoveBS bs = new LandLessMoveBS();
/* 23 */     LandLessMoveDTO dto = new LandLessMoveDTO();
/* 24 */     dto = bs.getPersonInfo(aac001);
/* 25 */     return dto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(LandLessMoveDTO dto) throws Exception {
/* 32 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*    */     
/* 34 */     logDto.setAaa121("A20992");
/*    */     try {
/* 36 */       this.aaz002 = BusinessLogBS.initializeBusLog("A20992", "1");
/* 37 */     } catch (Exception e) {
/* 38 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 40 */     dto.setAaz002(this.aaz002);
/* 41 */     LandLessMoveBS bs = new LandLessMoveBS();
/* 42 */     dto.setAaz002(this.aaz002);
/* 43 */     bs.save(dto);
/* 44 */     AuditManager.addAudit(this.aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/*    */     try {
/* 54 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 55 */     } catch (Exception e) {
/* 56 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\landlessmove\LandLessMoveVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
