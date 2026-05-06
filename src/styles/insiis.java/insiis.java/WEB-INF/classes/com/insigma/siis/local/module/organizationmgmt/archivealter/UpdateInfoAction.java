/*    */ package WEB.com.insigma.siis.local.module.organizationmgmt.archivealter;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindOrgInfoRtnDTO;
/*    */ import com.insigma.siis.local.module.organizationmgmt.archivealter.ArchiveAlterVS;
/*    */ import com.insigma.siis.local.module.organizationmgmt.archivealter.FindOrgInfoRtnForm;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UpdateInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward updateInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 34 */     HBSession sess = HBUtil.getHBSession();
/* 35 */     HBTransaction trans = null;
/*    */     try {
/* 37 */       FindOrgInfoRtnForm action = (FindOrgInfoRtnForm)actionForm;
/* 38 */       FindOrgInfoRtnDTO dto = new FindOrgInfoRtnDTO();
/* 39 */       CopyEventBeanExtends.copy(action, dto);
/* 40 */       dto.setAab001(action.getAab001_());
/* 41 */       dto.setAab004(action.getAab004_());
/* 42 */       trans = sess.beginTransaction();
/* 43 */       (new ArchiveAlterVS()).updateInfo(dto);
/* 44 */       doSuccess(request, "ok", null);
/* 45 */       trans.commit();
/* 46 */     } catch (Exception e) {
/* 47 */       if (trans != null)
/* 48 */         trans.rollback(); 
/* 49 */       doError(request, e);
/*    */     } 
/* 51 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\archivealter\UpdateInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
