/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.organizationregister;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.organizationregister.InsureRegForm;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.organizationregister.OrganizationRegisterVS;
/*    */ import com.insigma.siis.local.util.CopyEventBeanExtends;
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
/* 30 */     HBSession sess = HBUtil.getHBSession();
/* 31 */     HBTransaction trans = null;
/*    */     try {
/* 33 */       InsureRegForm action = (InsureRegForm)actionForm;
/* 34 */       SaveOrgInsDTO soidto = new SaveOrgInsDTO();
/* 35 */       CopyEventBeanExtends.copy(action, soidto);
/* 36 */       soidto.setAab001(action.getAab001_());
/* 37 */       soidto.setAab004(action.getAab004_());
/* 38 */       BeanUtil.copyFormBeanToDTO(actionForm, soidto);
/* 39 */       trans = sess.beginTransaction();
/* 40 */       doSuccess(request, "ok", (
/* 41 */           new OrganizationRegisterVS()).save(soidto));
/* 42 */       trans.commit();
/* 43 */     } catch (Exception e) {
/* 44 */       if (trans != null)
/* 45 */         trans.rollback(); 
/* 46 */       doError(request, e);
/*    */     } 
/* 48 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\organizationregister\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
