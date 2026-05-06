/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.specialPersonConfirm;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.specialPersonConfirm.SpecialPersonConfirmVS;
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
/*    */ public class GetPersonInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getPersonInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 31 */       Long jfnd = new Long(jsonObject.getLong("jfnd"));
/* 32 */       String lx = jsonObject.getString("lx");
/* 33 */       String eac130 = jsonObject.getString("eac130");
/* 34 */       String eac131 = jsonObject.getString("eac131");
/* 35 */       Object ret = (new SpecialPersonConfirmVS()).getPersonInfo(jfnd, lx, 
/* 36 */           eac130, eac131);
/* 37 */       doSuccess(request, "ok", ret);
/* 38 */     } catch (Exception e) {
/* 39 */       doError(request, e);
/*    */     } 
/* 41 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\specialPersonConfirm\GetPersonInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
