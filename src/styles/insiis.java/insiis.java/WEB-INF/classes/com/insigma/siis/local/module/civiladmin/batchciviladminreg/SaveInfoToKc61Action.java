/*    */ package WEB.com.insigma.siis.local.module.civiladmin.batchciviladminreg;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.civiladmin.batchciviladminreg.BatchCivilAdminRegVS;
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
/*    */ public class SaveInfoToKc61Action
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward saveInfoToKc61(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 32 */     HBSession sess = HBUtil.getHBSession();
/* 33 */     HBTransaction trans = null;
/*    */     try {
/* 35 */       trans = sess.beginTransaction();
/* 36 */       (new BatchCivilAdminRegVS()).saveInfoToKc61();
/* 37 */       Object ret = null;
/* 38 */       doSuccess(request, "ok", ret);
/* 39 */       trans.commit();
/* 40 */     } catch (Exception e) {
/* 41 */       if (trans != null)
/* 42 */         trans.rollback(); 
/* 43 */       doError(request, e);
/*    */     } 
/* 45 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civiladmin\batchciviladminreg\SaveInfoToKc61Action.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
