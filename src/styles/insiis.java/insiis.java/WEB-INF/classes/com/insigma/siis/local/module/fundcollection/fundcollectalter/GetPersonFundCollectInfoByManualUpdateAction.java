/*    */ package WEB.com.insigma.siis.local.module.fundcollection.fundcollectalter;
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
/*    */ public class GetPersonFundCollectInfoByManualUpdateAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getPersonFundCollectInfoByManualUpdate(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 28 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 29 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 30 */       String aae140 = jsonObject.getString("aae140");
/* 31 */       Long eac003 = new Long(jsonObject.getLong("eac003"));
/* 32 */       Long aae003 = new Long(jsonObject.getLong("aae003"));
/* 33 */       Long aaz157 = new Long(jsonObject.getLong("aaz157"));
/* 34 */       Double aae180 = new Double(jsonObject.getDouble("aae180"));
/*    */ 
/*    */ 
/*    */     
/*    */     }
/* 39 */     catch (Exception e) {
/* 40 */       doError(request, e);
/*    */     } 
/* 42 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\fundcollectalter\GetPersonFundCollectInfoByManualUpdateAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
