/*    */ package WEB.com.insigma.siis.local.module.financemgmt.disposablepayment;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.financemgmt.disposablepayment.DisposablePaymentVS;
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
/*    */ public class GetFinanceanteDefrayAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getFinanceanteDefray(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 33 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 34 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 35 */       Long aac001 = null;
/* 36 */       if (jsonObject.containsKey("aac001"))
/* 37 */         aac001 = new Long(jsonObject.getLong("aac001")); 
/* 38 */       Long aaz001 = null;
/* 39 */       if (jsonObject.containsKey("aaz001"))
/* 40 */         aaz001 = new Long(jsonObject.getLong("aaz001")); 
/* 41 */       String aaa121 = null;
/* 42 */       if (jsonObject.containsKey("aaa121"))
/* 43 */         aaa121 = jsonObject.getString("aaa121"); 
/* 44 */       String aae117 = null;
/* 45 */       if (jsonObject.containsKey("aae117"))
/* 46 */         aae117 = jsonObject.getString("aae117"); 
/* 47 */       String begin_date = null;
/* 48 */       if (jsonObject.containsKey("begin_date"))
/* 49 */         begin_date = jsonObject.getString("begin_date"); 
/* 50 */       String end_date = null;
/* 51 */       if (jsonObject.containsKey("end_date"))
/* 52 */         end_date = jsonObject.getString("end_date"); 
/* 53 */       Object ret = (new DisposablePaymentVS()).getFinanceanteDefray(aac001, 
/* 54 */           aaz001, aaa121, aae117, begin_date, end_date);
/* 55 */       doSuccess(request, "ok", ret);
/* 56 */     } catch (Exception e) {
/* 57 */       doError(request, e);
/*    */     } 
/* 59 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\disposablepayment\GetFinanceanteDefrayAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
