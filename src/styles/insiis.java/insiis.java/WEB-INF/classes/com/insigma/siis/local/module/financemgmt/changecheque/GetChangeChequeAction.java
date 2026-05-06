/*    */ package WEB.com.insigma.siis.local.module.financemgmt.changecheque;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.financemgmt.changecheque.ChangeChequeVS;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import net.sf.json.JSONObject;
/*    */ import net.sf.json.JSONSerializer;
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
/*    */ public class GetChangeChequeAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getChangeCheque(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 33 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 34 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 35 */       String eaz052 = jsonObject.getString("eaz052");
/* 36 */       String eaz055 = jsonObject.getString("eaz055");
/* 37 */       String eaz053 = jsonObject.getString("eaz053");
/* 38 */       Object ret = (new ChangeChequeVS()).getChangeCheque(eaz052, eaz055, 
/* 39 */           eaz053);
/* 40 */       doSuccess(request, "ok", ret);
/* 41 */     } catch (Exception e) {
/* 42 */       doError(request, e);
/*    */     } 
/* 44 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\changecheque\GetChangeChequeAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
