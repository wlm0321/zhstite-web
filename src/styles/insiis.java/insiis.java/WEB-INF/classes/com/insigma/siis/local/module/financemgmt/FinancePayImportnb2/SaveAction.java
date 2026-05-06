/*    */ package WEB.com.insigma.siis.local.module.financemgmt.FinancePayImportnb2;
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.module.financemgmt.FinancePayImportnb2.FinancePayImportnb2VS;
/*    */ import com.insigma.siis.local.module.financemgmt.financepayimport.FinancePayImportDTO;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import org.apache.struts.action.ActionForm;
/*    */ import org.apache.struts.action.ActionForward;
/*    */ import org.apache.struts.action.ActionMapping;
/*    */ 
/*    */ public class SaveAction extends ActionSupport {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 17 */     HBSession sess = HBUtil.getHBSession();
/* 18 */     HBTransaction trans = null;
/*    */     try {
/* 20 */       FinancePayImportDTO financepayimportDTO = new FinancePayImportDTO();
/* 21 */       BeanUtil.copyFormBeanToDTO(actionForm, financepayimportDTO);
/* 22 */       trans = sess.beginTransaction();
/* 23 */       (new FinancePayImportnb2VS()).save(financepayimportDTO);
/* 24 */       doSuccess(request, "ok", null);
/* 25 */       trans.commit();
/* 26 */     } catch (Exception e) {
/* 27 */       if (trans != null)
/* 28 */         trans.rollback(); 
/* 29 */       doError(request, e);
/*    */     } 
/* 31 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\FinancePayImportnb2\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
