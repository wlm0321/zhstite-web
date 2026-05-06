/*    */ package WEB.com.insigma.siis.local.module.ruralmgmt.benefitoncepaysshenhe;
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.entity.Operationaudit;
/*    */ import com.insigma.siis.local.business.transfer.util.CreatOne;
/*    */ import com.insigma.siis.local.module.ruralmgmt.benefitoncepays.BenefitOncePaysVS;
/*    */ import com.insigma.siis.local.module.ruralmgmt.benefitoncepaysshenhe.BenefitOnceFuHeForm;
/*    */ import com.insigma.siis.local.module.ruralmgmt.benefitoncepaysshenhe.BenefitOncePaysSHDTO;
/*    */ import com.insigma.siis.local.module.ruralmgmt.benefitoncepaysshenhe.BenefitOnceShenHeForm;
/*    */ import java.util.List;
/*    */ 
/*    */ public class BenefitOncePaysSHVS extends VSSupport {
/*    */   public void chushen(BenefitOnceShenHeForm from) throws AppException {
/* 16 */     CreatOne<BenefitOncePaysSHDTO> co = new CreatOne();
/* 17 */     HBSession sess = HBUtil.getHBSession();
/* 18 */     List<BenefitOncePaysSHDTO> li = null;
/*    */     try {
/* 20 */       li = co.JSONCreate1(from.getGrid1Date(), BenefitOncePaysSHDTO.class, "");
/* 21 */     } catch (Exception e) {
/*    */       
/* 23 */       e.printStackTrace();
/*    */     } 
/* 25 */     for (int i = 0; i < li.size(); i++) {
/* 26 */       if (((BenefitOncePaysSHDTO)li.get(i)).getZfje().doubleValue() < 5000.0D) {
/* 27 */         BenefitOncePaysVS bp = new BenefitOncePaysVS();
/* 28 */         bp.audit(((BenefitOncePaysSHDTO)li.get(i)).getSeno());
/* 29 */         List<Operationaudit> li_op = sess.createQuery(" from Operationaudit where opseno=" + ((BenefitOncePaysSHDTO)li.get(i)).getOpseno()).list();
/* 30 */         if (li_op.size() > 0) {
/* 31 */           ((Operationaudit)li_op.get(0)).setAuflag("1");
/* 32 */           sess.update(li_op.get(0));
/*    */         } 
/*    */       } else {
/* 35 */         List<Operationaudit> li_op = sess.createQuery(" from Operationaudit where opseno=" + ((BenefitOncePaysSHDTO)li.get(i)).getOpseno()).list();
/* 36 */         if (li_op.size() > 0) {
/* 37 */           ((Operationaudit)li_op.get(0)).setAuflag("2");
/* 38 */           sess.update(li_op.get(0));
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */   public void fushen(BenefitOnceFuHeForm from) throws AppException {
/* 44 */     CreatOne<BenefitOncePaysSHDTO> co = new CreatOne();
/* 45 */     List<BenefitOncePaysSHDTO> li = null;
/* 46 */     HBSession sess = HBUtil.getHBSession();
/*    */     try {
/* 48 */       li = co.JSONCreate1(from.getGrid1Date(), BenefitOncePaysSHDTO.class, "");
/* 49 */     } catch (Exception e) {
/*    */       
/* 51 */       e.printStackTrace();
/*    */     } 
/* 53 */     for (int i = 0; i < li.size(); i++) {
/* 54 */       BenefitOncePaysVS bp = new BenefitOncePaysVS();
/* 55 */       bp.audit(((BenefitOncePaysSHDTO)li.get(i)).getSeno());
/* 56 */       List<Operationaudit> li_op = sess.createQuery(" from Operationaudit where opseno=" + ((BenefitOncePaysSHDTO)li.get(i)).getOpseno()).list();
/* 57 */       if (li_op.size() > 0) {
/* 58 */         ((Operationaudit)li_op.get(0)).setAuflag("1");
/* 59 */         sess.update(li_op.get(0));
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\benefitoncepaysshenhe\BenefitOncePaysSHVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
