/*    */ package WEB.com.insigma.siis.local.module.dependantmgmt.backinput;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.dependant.bs.BackInputBS;
/*    */ import com.insigma.siis.local.business.dependant.bs.BackInputDTO;
/*    */ import com.insigma.siis.local.business.dependant.bs.BackInputSaveDTO;
/*    */ import com.insigma.siis.local.module.dependantmgmt.backinput.BackInputFormDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ 
/*    */ public class BackInputVS
/*    */   extends VSSupport
/*    */ {
/*    */   public BackInputDTO loadBasicMessage(Long aac001) throws AppException {
/* 18 */     BackInputBS bs = new BackInputBS();
/* 19 */     return bs.loadBasicMessage(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(BackInputFormDTO FormDTO) throws AppException {
/* 27 */     BackInputSaveDTO savedto = new BackInputSaveDTO();
/* 28 */     Long aaz002 = null;
/* 29 */     SysCal syscal = new SysCal();
/* 30 */     aaz002 = BusinessLogBS.initializeBusLog("T30017", "2");
/*    */     
/* 32 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC67");
/* 33 */     savedto.setAae002(syscal.getPyym());
/* 34 */     savedto.setAaz308(aaz308);
/* 35 */     savedto.setAac001(FormDTO.getAac001());
/* 36 */     savedto.setAae019(FormDTO.getAae019());
/* 37 */     savedto.setAae013(FormDTO.getAae013());
/* 38 */     savedto.setEae003(FormDTO.getEae003());
/*    */     
/* 40 */     BackInputBS bs = new BackInputBS();
/*    */     
/* 42 */     bs.setSavedto(savedto);
/* 43 */     bs.save();
/* 44 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 49 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 57 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\dependantmgmt\backinput\BackInputVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
