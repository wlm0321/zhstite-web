/*    */ package WEB.com.insigma.siis.local.module.financemgmt.disposablepayment_jg;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.financemgmt.disposablepayment_jg.DisposablePayment_jgVS;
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
/*    */ public class GetFinanceanteDefrayAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getFinanceanteDefray(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 31 */       Long aac001 = new Long(jsonObject.getLong("aac001"));
/* 32 */       Long aaz001 = new Long(jsonObject.getLong("aaz001"));
/* 33 */       String aaa121 = jsonObject.getString("aaa121");
/* 34 */       String aae117 = jsonObject.getString("aae117");
/* 35 */       String begin_date = jsonObject.getString("begin_date");
/* 36 */       String end_date = jsonObject.getString("end_date");
/* 37 */       Object ret = (new DisposablePayment_jgVS()).getFinanceanteDefray(
/* 38 */           aac001, aaz001, aaa121, aae117, begin_date, end_date);
/* 39 */       doSuccess(request, "ok", ret);
/* 40 */     } catch (Exception e) {
/* 41 */       doError(request, e);
/*    */     } 
/* 43 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\disposablepayment_jg\GetFinanceanteDefrayAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
