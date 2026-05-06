/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.terminatereg;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.insuredmgmt.terminatereg.TerminateRegVS;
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
/*    */ public class GetChargeNeedBackDetailsAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getChargeNeedBackDetails(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 28 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 29 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 30 */       Long aac001 = new Long(jsonObject.getLong("aac001"));
/* 31 */       Long aaz001 = null;
/* 32 */       if (jsonObject.containsValue("aaz001")) {
/* 33 */         aaz001 = new Long(jsonObject.getLong("aaz001"));
/*    */       }
/* 35 */       String aae035 = jsonObject.getString("aae035");
/* 36 */       String eac002 = jsonObject.getString("eac002");
/* 37 */       Object ret = (new TerminateRegVS()).getChargeNeedBackDetails(aac001, aaz001, 
/* 38 */           aae035, eac002);
/* 39 */       doSuccess(request, "ok", ret);
/* 40 */     } catch (Exception e) {
/* 41 */       doError(request, e);
/*    */     } 
/* 43 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\terminatereg\GetChargeNeedBackDetailsAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
