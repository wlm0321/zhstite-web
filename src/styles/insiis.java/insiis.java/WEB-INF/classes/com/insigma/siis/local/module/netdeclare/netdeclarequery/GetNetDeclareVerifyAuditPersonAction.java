/*    */ package WEB.com.insigma.siis.local.module.netdeclare.netdeclarequery;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.netdeclare.netdeclarequery.NetDeclareQueryVS;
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
/*    */ public class GetNetDeclareVerifyAuditPersonAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getNetDeclareVerifyAuditPerson(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 27 */       Object ret = (new NetDeclareQueryVS())
/* 28 */         .getNetDeclareVerifyAuditPerson();
/* 29 */       doSuccess(request, "ok", ret);
/* 30 */     } catch (Exception e) {
/* 31 */       doError(request, e);
/*    */     } 
/* 33 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netdeclarequery\GetNetDeclareVerifyAuditPersonAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
