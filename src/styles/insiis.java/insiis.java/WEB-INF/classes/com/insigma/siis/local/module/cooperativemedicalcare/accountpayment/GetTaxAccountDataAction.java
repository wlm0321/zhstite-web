/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.accountpayment;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.accountpayment.AccountPaymentVS;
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
/*    */ public class GetTaxAccountDataAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getTaxAccountData(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 31 */       Long aaz001 = new Long(jsonObject.getLong("aaz001"));
/* 32 */       Long aac001 = new Long(jsonObject.getLong("aac001"));
/* 33 */       String aae140 = jsonObject.getString("aae140");
/* 34 */       Long begin_time = new Long(jsonObject.getLong("begin_time"));
/* 35 */       Long end_time = new Long(jsonObject.getLong("end_time"));
/* 36 */       String ead136 = jsonObject.getString("ead136");
/* 37 */       String aab033 = jsonObject.getString("aab033");
/* 38 */       Object ret = (new AccountPaymentVS()).getTaxAccountData(aaz001, 
/* 39 */           aac001, aae140, begin_time, end_time, ead136, aab033);
/* 40 */       doSuccess(request, "ok", ret);
/* 41 */     } catch (Exception e) {
/* 42 */       doError(request, e);
/*    */     } 
/* 44 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\accountpayment\GetTaxAccountDataAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
