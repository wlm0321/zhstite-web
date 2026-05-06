/*    */ package WEB.com.insigma.siis.demo;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.ICommand;
/*    */ import com.insigma.odin.framework.persistence.TransactionManager;
/*    */ import com.insigma.siis.demo.EmployeeDTO;
/*    */ import com.insigma.siis.demo.EmployeeForm;
/*    */ import com.insigma.siis.demo.EmployeeModifyVS;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import org.apache.struts.action.ActionForm;
/*    */ import org.apache.struts.action.ActionForward;
/*    */ import org.apache.struts.action.ActionMapping;
/*    */ 
/*    */ 
/*    */ public class EmployeeModifyAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward modify(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 21 */       EmployeeForm empForm = (EmployeeForm)actionForm;
/* 22 */       String aae074 = (String)TransactionManager.trans((ICommand)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 29 */       doSuccess(request, "ok", aae074);
/* 30 */     } catch (Exception e) {
/* 31 */       doError(request, e);
/*    */     } 
/*    */     
/* 34 */     return ajaxResponse(request, response);
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionForward getEmployeeInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 40 */       String aac001 = request.getParameter("aac001");
/* 41 */       String aac003 = request.getParameter("aac003");
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 47 */       EmployeeDTO empDTO = (new EmployeeModifyVS()).getEmployeeInfo(aac001);
/*    */       
/* 49 */       doSuccess(request, "ok", empDTO);
/* 50 */     } catch (Exception e) {
/* 51 */       doError(request, e);
/*    */     } 
/* 53 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\demo\EmployeeModifyAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
