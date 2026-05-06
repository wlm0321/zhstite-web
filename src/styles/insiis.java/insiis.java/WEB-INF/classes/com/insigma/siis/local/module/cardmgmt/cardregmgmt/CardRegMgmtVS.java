/*    */ package WEB.com.insigma.siis.local.module.cardmgmt.cardregmgmt;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardRegMgmtBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardRegMgmtDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CardRegMgmtVS
/*    */   extends VSSupport
/*    */ {
/*    */   public CardRegMgmtDTO initQuery() {
/* 21 */     CardRegMgmtBS bs = new CardRegMgmtBS();
/*    */     
/* 23 */     return bs.initQuery();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(CardRegMgmtDTO dto) throws AppException {
/*    */     Long aaz002;
/*    */     try {
/* 31 */       aaz002 = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/*    */     }
/* 33 */     catch (Exception e) {
/* 34 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/*    */     
/* 37 */     CardRegMgmtBS eventBs = new CardRegMgmtBS();
/* 38 */     dto.setAaz002(aaz002);
/* 39 */     eventBs.setCardRegMgmtDto(dto);
/* 40 */     eventBs.save();
/* 41 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 51 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 63 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cardmgmt\cardregmgmt\CardRegMgmtVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
