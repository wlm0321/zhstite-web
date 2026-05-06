/*    */ package WEB.com.insigma.siis.local.module.agentgrant.personaltain;
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.agentgrant.personaltain.PersonalTainBS;
/*    */ import com.insigma.siis.local.module.agentgrant.personaltain.PersonaltainForm;
/*    */ 
/*    */ public class PersonaltainVS extends VSSupport {
/*    */   public void save(PersonaltainForm form) throws AppException {
/* 10 */     PersonalTainBS ptb = new PersonalTainBS();
/* 11 */     Long aaz308 = ptb.save(form);
/* 12 */     AuditManager.addAudit(aaz308);
/*    */   }
/*    */   public void audit(Long aaz308) throws AppException {
/* 15 */     PersonalTainBS ptb = new PersonalTainBS();
/* 16 */     ptb.audit(aaz308);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\agentgrant\personaltain\PersonaltainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
