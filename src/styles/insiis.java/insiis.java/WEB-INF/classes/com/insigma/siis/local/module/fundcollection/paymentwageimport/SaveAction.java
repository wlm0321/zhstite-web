/*    */ package WEB.com.insigma.siis.local.module.fundcollection.paymentwageimport;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.fundcollection.paymentwageimport.PaymentWageImportDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.paymentwageimport.PaymentWageImportVS;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import org.apache.struts.action.ActionForm;
/*    */ import org.apache.struts.action.ActionForward;
/*    */ import org.apache.struts.action.ActionMapping;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 29 */     HBSession sess = HBUtil.getHBSession();
/* 30 */     HBTransaction trans = null;
/*    */     try {
/* 32 */       PaymentWageImportDTO dto = new PaymentWageImportDTO();
/* 33 */       CopyIgnoreProperty.copy(actionForm, dto);
/* 34 */       trans = sess.beginTransaction();
/* 35 */       if (dto.getMode().longValue() == 1L)
/* 36 */       { (new PaymentWageImportVS()).save(dto); }
/* 37 */       else if (dto.getMode().longValue() == 2L) { (new PaymentWageImportVS()).save2(dto); }
/* 38 */       else if (dto.getMode().longValue() == 3L) { (new PaymentWageImportVS()).save3(dto); }
/* 39 */        doSuccess(request, "ok", null);
/* 40 */       trans.commit();
/* 41 */     } catch (Exception e) {
/* 42 */       if (trans != null)
/* 43 */         trans.rollback(); 
/* 44 */       doError(request, e);
/*    */     } 
/* 46 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\paymentwageimport\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
