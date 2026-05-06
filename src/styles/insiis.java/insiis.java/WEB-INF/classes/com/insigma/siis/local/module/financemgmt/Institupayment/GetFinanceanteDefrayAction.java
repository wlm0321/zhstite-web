/*    */ package WEB.com.insigma.siis.local.module.financemgmt.Institupayment;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.financemgmt.Institupayment.InstituPayMentVS;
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
/* 35 */       Long aaz107 = new Long(jsonObject.getLong("aaz107"));
/* 36 */       String aaa121 = jsonObject.getString("aaa121");
/* 37 */       String aae117 = jsonObject.getString("aae117");
/* 38 */       String begin_date = jsonObject.getString("begin_date");
/* 39 */       String end_date = jsonObject.getString("end_date");
/* 40 */       Object ret = (new InstituPayMentVS()).getFinanceanteDefray(aaz107, 
/* 41 */           aaa121, aae117, begin_date, end_date);
/* 42 */       doSuccess(request, "ok", ret);
/* 43 */     } catch (Exception e) {
/* 44 */       doError(request, e);
/*    */     } 
/* 46 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\Institupayment\GetFinanceanteDefrayAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
