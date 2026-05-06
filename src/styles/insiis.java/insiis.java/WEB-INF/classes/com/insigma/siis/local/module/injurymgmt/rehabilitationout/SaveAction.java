/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.rehabilitationout;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.module.injurymgmt.rehabilitationout.InjuryRehabilitationOutFrom;
/*    */ import com.insigma.siis.local.module.injurymgmt.rehabilitationout.InjuryRehabilitationOutVS;
/*    */ import com.insigma.siis.local.module.injurymgmt.rehabilitationout.InjuryRehabilitionOutFormDTO;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 29 */     HBSession sess = HBUtil.getHBSession();
/* 30 */     HBTransaction trans = null;
/*    */     try {
/* 32 */       InjuryRehabilitionOutFormDTO injuryFormDTO = new InjuryRehabilitionOutFormDTO();
/*    */       
/* 34 */       InjuryRehabilitationOutFrom actionForm1 = new InjuryRehabilitationOutFrom();
/* 35 */       BeanUtil.copyFormBeanToDTO(actionForm, actionForm1);
/* 36 */       actionForm1.setAac006(actionForm1.getAac006().replace("-", ""));
/* 37 */       BeanUtil.copyFormBeanToDTO((ActionForm)actionForm1, injuryFormDTO);
/* 38 */       trans = sess.beginTransaction();
/* 39 */       doSuccess(request, "ok", (
/* 40 */           new InjuryRehabilitationOutVS()).save(injuryFormDTO));
/* 41 */       trans.commit();
/* 42 */     } catch (Exception e) {
/* 43 */       if (trans != null)
/* 44 */         trans.rollback(); 
/* 45 */       doError(request, e);
/*    */     } 
/* 47 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\rehabilitationout\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
