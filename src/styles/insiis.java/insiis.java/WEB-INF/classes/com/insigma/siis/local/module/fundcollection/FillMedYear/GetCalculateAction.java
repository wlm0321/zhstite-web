/*    */ package WEB.com.insigma.siis.local.module.fundcollection.FillMedYear;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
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
/*    */ 
/*    */ public class GetCalculateAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getCalculate(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 33 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 34 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 35 */       String aaa121 = jsonObject.getString("aaa121");
/* 36 */       Long aae041 = new Long(jsonObject.getLong("aae041"));
/* 37 */       Long aae042 = new Long(jsonObject.getLong("aae042"));
/* 38 */       double aae180 = jsonObject.getDouble("aae180");
/* 39 */       Long aaz157 = new Long(jsonObject.getLong("aaz157"));
/* 40 */       String aae140 = jsonObject.getString("aae140");
/* 41 */       String aab033 = jsonObject.getString("aab033");
/* 42 */       Long eac003 = new Long(jsonObject.getLong("eac003"));
/* 43 */       String eaa035 = jsonObject.getString("eaa035");
/*    */ 
/*    */     
/*    */     }
/* 47 */     catch (Exception e) {
/* 48 */       doError(request, e);
/*    */     } 
/* 50 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\FillMedYear\GetCalculateAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
