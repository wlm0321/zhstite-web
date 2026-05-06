/*    */ package WEB.com.insigma.siis.local.module.financemgmt.founditem;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.finance.bs.FoundItemDTO;
/*    */ import com.insigma.siis.local.module.financemgmt.founditem.FoundItemVS;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SaveAndUpdateAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward saveAndUpdate(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 34 */     HBSession sess = HBUtil.getHBSession();
/* 35 */     HBTransaction trans = null;
/*    */     try {
/* 37 */       FoundItemDTO dto = new FoundItemDTO();
/* 38 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 39 */       trans = sess.beginTransaction();
/* 40 */       doSuccess(request, "ok", (new FoundItemVS()).saveAndUpdate(dto));
/* 41 */       trans.commit();
/* 42 */     } catch (Exception e) {
/* 43 */       if (trans != null)
/* 44 */         trans.rollback(); 
/* 45 */       doError(request, e);
/*    */     } 
/* 47 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\founditem\SaveAndUpdateAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
