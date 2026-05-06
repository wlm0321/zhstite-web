/*    */ package WEB.com.insigma.siis.local.module.financemgmt.cashpaymentquery;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.financemgmt.cashpaymentquery.CashpPaymentQueryVS;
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
/*    */ public class GetCashPaymentInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getCashPaymentInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 27 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 28 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 29 */       Long aac001 = null;
/* 30 */       Long aaz001 = null;
/* 31 */       String aaa121 = null;
/* 32 */       String aae117 = null;
/* 33 */       String begin_date = null;
/* 34 */       String end_date = null;
/* 35 */       if (jsonObject.getString("aac001") != null && !jsonObject.getString("aac001").equalsIgnoreCase("")) {
/* 36 */         aac001 = new Long(jsonObject.getLong("aac001"));
/*    */       }
/* 38 */       if (jsonObject.getString("aaz001") != null && !jsonObject.getString("aaz001").equalsIgnoreCase("")) {
/* 39 */         aaz001 = new Long(jsonObject.getLong("aaz001"));
/*    */       }
/* 41 */       if (jsonObject.getString("aaa121") != null && !jsonObject.getString("aaa121").equalsIgnoreCase("")) {
/* 42 */         aaa121 = jsonObject.getString("aaa121");
/*    */       }
/* 44 */       if (jsonObject.getString("aae117") != null && !jsonObject.getString("aae117").equalsIgnoreCase("")) {
/* 45 */         aae117 = jsonObject.getString("aae117");
/*    */       }
/* 47 */       if (jsonObject.getString("begin_date") != null && !jsonObject.getString("begin_date").equalsIgnoreCase("")) {
/* 48 */         begin_date = jsonObject.getString("begin_date");
/*    */       }
/* 50 */       if (jsonObject.getString("end_date") != null && !jsonObject.getString("end_date").equalsIgnoreCase("")) {
/* 51 */         end_date = jsonObject.getString("end_date");
/*    */       }
/* 53 */       Object ret = (new CashpPaymentQueryVS()).getCashPaymentInfo(aac001, 
/* 54 */           aaz001, aaa121, aae117, begin_date, end_date);
/* 55 */       doSuccess(request, "ok", ret);
/* 56 */     } catch (Exception e) {
/* 57 */       doError(request, e);
/*    */     } 
/* 59 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\cashpaymentquery\GetCashPaymentInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
