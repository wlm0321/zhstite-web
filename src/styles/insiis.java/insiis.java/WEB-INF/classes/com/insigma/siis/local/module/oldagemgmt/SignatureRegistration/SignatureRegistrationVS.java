/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.SignatureRegistration;
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.SignatureRegistrationBS;
/*    */ import com.insigma.siis.local.business.oldage.entity.Ic31;
/*    */ import com.insigma.siis.local.module.oldagemgmt.SignatureRegistration.SignatureRegistrationForm;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ 
/*    */ public class SignatureRegistrationVS extends VSSupport {
/*    */   public Object save(SignatureRegistrationForm form) throws AppException {
/* 13 */     Long aaz002 = BusinessLogBS.initializeBusLog("A78987", "2");
/*    */     
/* 15 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC31");
/* 16 */     Ic31 ic31 = new Ic31();
/* 17 */     CopyIgnoreProperty.copy(form, ic31);
/* 18 */     ic31.setAaz308(aaz308);
/* 19 */     ic31.setAaz002(aaz002);
/* 20 */     ic31.setEqz001("1");
/* 21 */     (new SignatureRegistrationBS()).save(ic31);
/* 22 */     AuditManager.addAudit(aaz002);
/* 23 */     return null;
/*    */   }
/*    */   public Object check(Long aac001) {
/* 26 */     return null;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 30 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\SignatureRegistration\SignatureRegistrationVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
