/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.projectisregistered;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*    */ import com.insigma.siis.local.business.civilmgmt.projectisregistered.ProjectIsRegisteredBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*    */ import com.insigma.siis.local.module.oldagemgmt.projectisregistered.ProjectIsRegisteredDTO;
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
/*    */ public class ProjectIsRegisteredVS
/*    */   extends VSSupport
/*    */ {
/*    */   private Long aaz002;
/*    */   
/*    */   public String produceAab001() throws AppException {
/* 30 */     ProjectIsRegisteredBS bs = new ProjectIsRegisteredBS();
/* 31 */     return bs.produceAab001();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long produceAaz001() throws AppException {
/* 40 */     Long aaz001 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ001")));
/* 41 */     return aaz001;
/*    */   }
/*    */   
/*    */   public void save(ProjectIsRegisteredDTO dto) throws AppException {
/* 45 */     ProjectIsRegisteredBS bs = new ProjectIsRegisteredBS();
/* 46 */     bs.save(dto);
/* 47 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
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
/*    */   public void audit(Long aaz002) throws AppException {
/* 59 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\projectisregistered\ProjectIsRegisteredVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
