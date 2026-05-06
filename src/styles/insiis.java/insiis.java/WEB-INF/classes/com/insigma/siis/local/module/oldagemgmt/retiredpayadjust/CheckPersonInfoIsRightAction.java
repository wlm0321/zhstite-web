/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.retiredpayadjust;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.oldagemgmt.retiredpayadjust.RetiredPayAdjustVS;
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
/*    */ public class CheckPersonInfoIsRightAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward checkPersonInfoIsRight(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 27 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 28 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 29 */       String info = jsonObject.getString("info");
/* 30 */       Long aaz001 = Long.valueOf(jsonObject.getLong("aaz001"));
/* 31 */       Long aae041 = Long.valueOf(jsonObject.getLong("aae041"));
/* 32 */       Object ret = (new RetiredPayAdjustVS()).checkPersonInfoIsRight(aaz001, aae041, info);
/* 33 */       doSuccess(request, "ok", ret);
/* 34 */     } catch (Exception e) {
/* 35 */       doError(request, e);
/*    */     } 
/* 37 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\retiredpayadjust\CheckPersonInfoIsRightAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
