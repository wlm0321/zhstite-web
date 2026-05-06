/*    */ package WEB.com.insigma.siis.local.module.accoutmgmt.medcollectapply;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.MedCollectApplyDTO;
/*    */ import com.insigma.siis.local.module.accoutmgmt.medcollectapply.MedCollectApplyVS;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 30 */     HBSession sess = HBUtil.getHBSession();
/* 31 */     HBTransaction trans = null;
/*    */     try {
/* 33 */       MedCollectApplyDTO medCollectApplyDTO = new MedCollectApplyDTO();
/* 34 */       CopyEventBeanExtends.copy(actionForm, medCollectApplyDTO);
/* 35 */       trans = sess.beginTransaction();
/* 36 */       doSuccess(request, "ok", (
/* 37 */           new MedCollectApplyVS()).save(medCollectApplyDTO));
/* 38 */       trans.commit();
/* 39 */     } catch (Exception e) {
/* 40 */       if (trans != null)
/* 41 */         trans.rollback(); 
/* 42 */       doError(request, e);
/*    */     } 
/* 44 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\medcollectapply\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
