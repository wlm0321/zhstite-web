/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.injuryregalter;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.injurymgmt.injuryregalter.InjuryRegAlterVS;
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
/*    */ public class CheckInjuryDateAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward checkInjuryDate(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 31 */       Long aac001 = new Long(jsonObject.getLong("aac001"));
/* 32 */       Long aaz001 = new Long(jsonObject.getLong("aaz001"));
/* 33 */       String alc020 = jsonObject.getString("alc020");
/* 34 */       String alc020y = jsonObject.getString("alc020y");
/* 35 */       String alc020m = jsonObject.getString("alc020m");
/* 36 */       String alc020s = jsonObject.getString("alc020s");
/* 37 */       (new InjuryRegAlterVS()).checkInjuryDate(aac001, aaz001, alc020, 
/* 38 */           alc020y, alc020m, alc020s);
/* 39 */       Object ret = null;
/* 40 */       doSuccess(request, "ok", ret);
/* 41 */     } catch (Exception e) {
/* 42 */       doError(request, e);
/*    */     } 
/* 44 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\injuryregalter\CheckInjuryDateAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
