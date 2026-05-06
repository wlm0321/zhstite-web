/*    */ package WEB.com.insigma.siis.local.module.fundcollection.orgcontrbaseadjapply;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.fundcollection.orgcontrbaseadjapply.OrgContrBaseAdjApplyVS;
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
/*    */ public class CalculateAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward calculate(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 33 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 34 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 35 */       Long aaz001 = new Long(jsonObject.getLong("aaz001"));
/* 36 */       String grid = jsonObject.getString("grid");
/* 37 */       Long begin = new Long(jsonObject.getLong("begin"));
/* 38 */       Long end = new Long(jsonObject.getLong("end"));
/* 39 */       String aab033 = jsonObject.getString("aab033");
/* 40 */       Object ret = (new OrgContrBaseAdjApplyVS()).calculate(aaz001, grid, begin, end, aab033);
/* 41 */       doSuccess(request, "ok", ret);
/* 42 */     } catch (Exception e) {
/* 43 */       doError(request, e);
/*    */     } 
/* 45 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\orgcontrbaseadjapply\CalculateAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
