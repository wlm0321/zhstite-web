/*    */ package WEB.com.insigma.siis.local.module.fundcollection.contrbaseadjapply;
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
/* 35 */       Long aac001 = new Long(jsonObject.getLong("aac001"));
/* 36 */       Long aaz001 = new Long(jsonObject.getLong("aaz001"));
/* 37 */       String grid = jsonObject.getString("grid");
/* 38 */       Long beg = new Long(jsonObject.getLong("beg"));
/* 39 */       Long end = new Long(jsonObject.getLong("end"));
/*    */ 
/*    */     
/*    */     }
/* 43 */     catch (Exception e) {
/* 44 */       doError(request, e);
/*    */     } 
/* 46 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\contrbaseadjapply\GetCalculateAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
