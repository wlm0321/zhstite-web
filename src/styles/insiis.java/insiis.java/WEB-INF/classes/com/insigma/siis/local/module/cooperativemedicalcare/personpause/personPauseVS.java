/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.personpause;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.personPauseBS;
/*    */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.personpause.personPauseDTO;
/*    */ 
/*    */ public class personPauseVS extends VSSupport {
/*    */   public void checkPerson(Long aac001, String eac177) throws AppException {
/* 14 */     personPauseBS bs = new personPauseBS();
/* 15 */     bs.checkPerson(aac001, eac177);
/*    */   }
/*    */   
/*    */   public Long save(personPauseDTO dto) throws AppException {
/* 19 */     Long aaz002 = null;
/*    */     try {
/* 21 */       aaz002 = BusinessLogBS.initializeBusLog("N20022", "1");
/* 22 */     } catch (Exception exception) {}
/*    */ 
/*    */     
/* 25 */     personPauseBS bs = new personPauseBS();
/* 26 */     dto.setAaz002(aaz002);
/* 27 */     bs.save(dto);
/*    */     
/* 29 */     AuditManager.addAudit(aaz002);
/* 30 */     return aaz002;
/*    */   }
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 35 */     personPauseBS bs = new personPauseBS();
/* 36 */     bs.audit(aaz002);
/* 37 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean getPersonInsurance(Long aac001) throws AppException {
/* 47 */     personPauseBS bs = new personPauseBS();
/* 48 */     return bs.getPersonInsurance(aac001);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\personpause\personPauseVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
