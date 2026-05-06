/*    */ package WEB.com.insigma.siis.local.module.suburbiamgmt.bankback;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.Aa1aBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.AllAroundQueryBS;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.AllAroundQueryDTO;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.bankback.BankBackForm;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BankBackVS
/*    */   extends VSSupport
/*    */ {
/*    */   public AllAroundQueryDTO loadBasicMessage(Long aac001) throws AppException {
/* 24 */     AllAroundQueryBS allAroundQueryBS = new AllAroundQueryBS();
/* 25 */     return allAroundQueryBS.loadRetireMessage(aac001);
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(BankBackForm formdto) throws AppException {
/* 30 */     Long aaz002 = BusinessLogBS.initializeBusLog("A10064", "1");
/* 31 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "Aala");
/* 32 */     Aa1aBS.save6Obj(formdto, aaz002, aaz308, "save");
/* 33 */     AuditManager.addAudit(aaz002);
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
/*    */   public void audit(Long aaz002) throws AppException {
/* 56 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this, aaz002));
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\bankback\BankBackVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
