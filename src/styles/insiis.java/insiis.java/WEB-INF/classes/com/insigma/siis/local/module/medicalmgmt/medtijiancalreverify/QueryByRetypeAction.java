/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.medtijiancalreverify;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.medicalmgmt.medtijiancalreverify.MedtijiancalreverifyVS;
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
/*    */ public class QueryByRetypeAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward queryByRetype(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 33 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 34 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 35 */       String eke054 = jsonObject.getString("eke054");
/* 36 */       String aae016 = jsonObject.getString("aae016");
/* 37 */       String aac001 = jsonObject.getString("aac001");
/* 38 */       String akc021 = jsonObject.getString("akc021");
/* 39 */       Object ret = (new MedtijiancalreverifyVS()).queryByRetype(eke054, 
/* 40 */           aae016, aac001, akc021);
/* 41 */       doSuccess(request, "ok", ret);
/* 42 */     } catch (Exception e) {
/* 43 */       doError(request, e);
/*    */     } 
/* 45 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medtijiancalreverify\QueryByRetypeAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
