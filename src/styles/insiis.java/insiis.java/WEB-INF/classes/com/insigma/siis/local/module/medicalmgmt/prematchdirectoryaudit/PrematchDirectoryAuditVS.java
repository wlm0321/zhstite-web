/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.prematchdirectoryaudit;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.prematchdirectoryaudit.bs.prematchdirectoryauditBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.prematchdirectoryaudit.PrematchDirectoryauditDTO;
/*    */ 
/*    */ public class PrematchDirectoryAuditVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void save(PrematchDirectoryauditDTO cdto) throws AppException {
/* 12 */     prematchdirectoryauditBS pre = new prematchdirectoryauditBS();
/* 13 */     if (cdto.getflag().equals("2")) {
/* 14 */       pre.unpass(cdto);
/*    */     }
/*    */     else {
/*    */       
/* 18 */       pre.pass(cdto);
/*    */     } 
/*    */   }
/*    */   
/*    */   public void saveToAll(PrematchDirectoryauditDTO cdto) throws AppException {
/* 23 */     prematchdirectoryauditBS pre = new prematchdirectoryauditBS();
/* 24 */     pre.saveToAll(cdto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\prematchdirectoryaudit\PrematchDirectoryAuditVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
