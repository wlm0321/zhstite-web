/*    */ package WEB.com.insigma.siis.local.module.organizationmgmt.orgfloatfeemaintain;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgFloatFeeMaintainDTO;
/*    */ import com.insigma.siis.local.module.organizationmgmt.orgfloatfeemaintain.OrgFloatFeeMaintainVS;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 34 */     HBSession sess = HBUtil.getHBSession();
/* 35 */     HBTransaction trans = null;
/*    */     try {
/* 37 */       OrgFloatFeeMaintainDTO feeDto = new OrgFloatFeeMaintainDTO();
/* 38 */       CopyIgnoreProperty.copy(actionForm, feeDto);
/* 39 */       trans = sess.beginTransaction();
/* 40 */       (new OrgFloatFeeMaintainVS()).save(feeDto);
/* 41 */       doSuccess(request, "ok", null);
/* 42 */       trans.commit();
/* 43 */     } catch (Exception e) {
/* 44 */       if (trans != null)
/* 45 */         trans.rollback(); 
/* 46 */       doError(request, e);
/*    */     } 
/* 48 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\orgfloatfeemaintain\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
