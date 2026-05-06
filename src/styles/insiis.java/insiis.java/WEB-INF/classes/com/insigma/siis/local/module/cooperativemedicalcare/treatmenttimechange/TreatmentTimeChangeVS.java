/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.treatmenttimechange;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.TreatmentTimeChangeBS;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.treatmenttimechange.TreatmentTimeChangeDTO;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TreatmentTimeChangeVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Long save(TreatmentTimeChangeDTO ChangeDTO) throws AppException {
/* 27 */     Long aaz002 = null;
/*    */     try {
/* 29 */       aaz002 = BusinessLogBS.initializeBusLog("N20016", "1");
/* 30 */     } catch (Exception e) {
/* 31 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/*    */     
/* 34 */     Long aaz308 = null;
/*    */     try {
/* 36 */       aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACN3");
/* 37 */     } catch (Exception exception) {}
/*    */ 
/*    */     
/* 40 */     ChangeDTO.setAaz002(aaz002);
/* 41 */     ChangeDTO.setAaz308(aaz308);
/*    */     
/* 43 */     ChangeDTO.setEac167(ChangeDTO.getEac167().trim());
/* 44 */     ChangeDTO.setEac168(ChangeDTO.getEac168().trim());
/*    */     
/* 46 */     TreatmentTimeChangeBS TBS = new TreatmentTimeChangeBS();
/* 47 */     TBS.save(ChangeDTO);
/* 48 */     AuditManager.addAudit(aaz002);
/* 49 */     return aaz002;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 53 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*    */     
/* 75 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\treatmenttimechange\TreatmentTimeChangeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
