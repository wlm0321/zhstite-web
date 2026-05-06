/*    */ package WEB.com.insigma.siis.local.module.organizationmgmt.collectamountalter;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.CollectAmountAlterDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.CollectAmountAlterEventBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CollectAmountAlterVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void save(CollectAmountAlterDTO collectAmountAlterDTO) throws AppException {
/*    */     Long aaz002;
/*    */     try {
/* 44 */       aaz002 = BusinessLogBS.initializeBusLog("A10060", "1");
/* 45 */     } catch (Exception e) {
/* 46 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 48 */     collectAmountAlterDTO.setAaz002(aaz002);
/* 49 */     CollectAmountAlterEventBS bs = new CollectAmountAlterEventBS();
/* 50 */     bs.setCollectAmountAlterDTO(collectAmountAlterDTO);
/* 51 */     bs.save();
/* 52 */     AuditManager.addAudit(aaz002);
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
/* 64 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\collectamountalter\CollectAmountAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
