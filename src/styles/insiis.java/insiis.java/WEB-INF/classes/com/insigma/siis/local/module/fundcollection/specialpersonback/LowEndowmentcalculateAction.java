/*    */ package WEB.com.insigma.siis.local.module.fundcollection.specialpersonback;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.fundcollection.specialpersonback.SpecialPersonBackVS;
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
/*    */ public class LowEndowmentcalculateAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward lowEndowmentcalculate(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 31 */       String grid = jsonObject.getString("grid");
/* 32 */       String aaa121 = jsonObject.getString("aaa121");
/* 33 */       String aaa115 = jsonObject.getString("aaa115");
/* 34 */       String eaa035 = jsonObject.getString("eaa035");
/* 35 */       String eaz133 = jsonObject.getString("eaz133");
/* 36 */       String aab034 = jsonObject.getString("aab034");
/* 37 */       Double aic020 = new Double(jsonObject.getDouble("aic020"));
/* 38 */       Double aaa116 = new Double(jsonObject.getDouble("aaa116"));
/* 39 */       Object ret = (new SpecialPersonBackVS()).lowEndowmentcalculate(grid, 
/* 40 */           aaa121, aaa115, eaa035, eaz133, aab034, aic020, aaa116);
/* 41 */       doSuccess(request, "ok", ret);
/* 42 */     } catch (Exception e) {
/* 43 */       doError(request, e);
/*    */     } 
/* 45 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\specialpersonback\LowEndowmentcalculateAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
