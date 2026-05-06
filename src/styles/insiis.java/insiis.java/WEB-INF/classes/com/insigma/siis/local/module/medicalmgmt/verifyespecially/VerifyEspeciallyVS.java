/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.verifyespecially;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.VerifyEspeciallyBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.VerifyEspeciallyDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.entity.Kcz5;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class VerifyEspeciallyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> getPerCaseChk(VerifyEspeciallyDTO vedto) {
/* 17 */     VerifyEspeciallyBS vebs = new VerifyEspeciallyBS();
/* 18 */     return vebs.getPerCaseChk(vedto);
/*    */   }
/*    */   
/*    */   public List<Kcz5> getInfo(VerifyEspeciallyDTO vedto) throws AppException {
/* 22 */     VerifyEspeciallyBS vebs = new VerifyEspeciallyBS();
/* 23 */     return vebs.getInfo(vedto);
/*    */   }
/*    */   
/*    */   public void save(VerifyEspeciallyDTO vedto) throws NumberFormatException, AppException {
/* 27 */     VerifyEspeciallyBS vebs = new VerifyEspeciallyBS();
/* 28 */     if (vedto.getEaz031() == null) {
/* 29 */       vebs.save(vedto);
/*    */     } else {
/* 31 */       vebs.update(vedto);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\verifyespecially\VerifyEspeciallyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
