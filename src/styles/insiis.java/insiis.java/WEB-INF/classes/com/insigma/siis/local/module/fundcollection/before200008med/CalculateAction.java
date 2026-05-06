/*    */ package WEB.com.insigma.siis.local.module.fundcollection.before200008med;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.fundcollection.before200008med.Before200008MedVS;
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
/* 35 */       String aaa121 = jsonObject.getString("aaa121");
/* 36 */       Long aae041 = new Long(jsonObject.getLong("aae041"));
/* 37 */       Long aae042 = new Long(jsonObject.getLong("aae042"));
/* 38 */       double aae180 = jsonObject.getDouble("aae180");
/* 39 */       Long aaz157 = new Long(jsonObject.getLong("aaz157"));
/* 40 */       Long aaz159 = new Long(jsonObject.getLong("aaz159"));
/* 41 */       String aae140 = jsonObject.getString("aae140");
/* 42 */       String aab033 = jsonObject.getString("aab033");
/* 43 */       Long eac003 = new Long(jsonObject.getLong("eac003"));
/* 44 */       String eaa035 = jsonObject.getString("eaa035");
/* 45 */       Object ret = (new Before200008MedVS()).calculate(aaa121, aae041, 
/* 46 */           aae042, aae180, aaz157, aaz159, aae140, aab033, eac003, eaa035);
/* 47 */       doSuccess(request, "ok", ret);
/* 48 */     } catch (Exception e) {
/* 49 */       doError(request, e);
/*    */     } 
/* 51 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\before200008med\CalculateAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
