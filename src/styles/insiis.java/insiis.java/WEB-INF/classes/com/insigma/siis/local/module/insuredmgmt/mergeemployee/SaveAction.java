/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.mergeemployee;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.MergeEmployeeDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.mergeemployee.MergeEmployeeForm;
/*    */ import com.insigma.siis.local.module.insuredmgmt.mergeemployee.MergeEmployeeVS;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 28 */     HBSession sess = HBUtil.getHBSession();
/* 29 */     HBTransaction trans = null;
/*    */     try {
/* 31 */       MergeEmployeeDTO dto = new MergeEmployeeDTO();
/* 32 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 33 */       MergeEmployeeForm form = (MergeEmployeeForm)actionForm;
/* 34 */       dto.setAac001_med(Long.valueOf(form.getMedId()));
/* 35 */       trans = sess.beginTransaction();
/* 36 */       (new MergeEmployeeVS()).save(dto);
/* 37 */       doSuccess(request, "ok", null);
/* 38 */       trans.commit();
/* 39 */     } catch (Exception e) {
/* 40 */       if (trans != null)
/* 41 */         trans.rollback(); 
/* 42 */       doError(request, e);
/*    */     } 
/* 44 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\mergeemployee\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
