/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.rehabilitation;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.module.injurymgmt.rehabilitation.InjuryRehabilitationForm;
/*    */ import com.insigma.siis.local.module.injurymgmt.rehabilitation.InjuryRehabilitationFormDTO;
/*    */ import com.insigma.siis.local.module.injurymgmt.rehabilitation.InjuryRehabilitationVS;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 27 */     HBSession sess = HBUtil.getHBSession();
/* 28 */     HBTransaction trans = null;
/*    */     try {
/* 30 */       InjuryRehabilitationFormDTO injuryFormDTO = new InjuryRehabilitationFormDTO();
/*    */       
/* 32 */       InjuryRehabilitationForm actionForm1 = new InjuryRehabilitationForm();
/* 33 */       BeanUtil.copyFormBeanToDTO(actionForm, actionForm1);
/* 34 */       actionForm1.setAac006(actionForm1.getAac006().replace("-", ""));
/* 35 */       BeanUtil.copyFormBeanToDTO((ActionForm)actionForm1, injuryFormDTO);
/* 36 */       trans = sess.beginTransaction();
/* 37 */       doSuccess(request, "ok", (
/* 38 */           new InjuryRehabilitationVS()).save(injuryFormDTO));
/* 39 */       trans.commit();
/* 40 */     } catch (Exception e) {
/* 41 */       if (trans != null)
/* 42 */         trans.rollback(); 
/* 43 */       doError(request, e);
/*    */     } 
/* 45 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\rehabilitation\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
