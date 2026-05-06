/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.rankalter;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.ICommand;
/*    */ import com.insigma.odin.framework.persistence.TransactionManager;
/*    */ import com.insigma.siis.local.module.injurymgmt.rankalter.RankAlterForm;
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
/*    */ public class RankAlterAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward doSave(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 46 */       RankAlterForm injuryregform = (RankAlterForm)form;
/*    */ 
/*    */ 
/*    */       
/* 50 */       TransactionManager.trans((ICommand)new Object(this, injuryregform));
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
/* 61 */       doSuccess(request, "ok", "123");
/* 62 */     } catch (Exception e) {
/* 63 */       doError(request, e);
/*    */     } 
/*    */     
/* 66 */     System.out.println("鎴愬姛淇濆瓨");
/* 67 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\rankalter\RankAlterAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
