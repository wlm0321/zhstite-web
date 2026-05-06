/*    */ package WEB.com.insigma.siis.local.module.financemgmt.injurypayments;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.financemgmt.injurypayments.InjuryPaymentsVS;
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
/* 31 */       String aae117 = jsonObject.getString("aae117");
/* 32 */       String begin_date = jsonObject.getString("begin_date");
/* 33 */       String end_date = jsonObject.getString("end_date");
/* 34 */       String parm = jsonObject.getString("parm");
/* 35 */       String aab301 = jsonObject.getString("aab301");
/* 36 */       String aaa121_s = jsonObject.getString("aaa121_s");
/* 37 */       String aac001 = jsonObject.getString("aac001s");
/* 38 */       Object ret = (new InjuryPaymentsVS()).getFinanceanteDefray(aae117, begin_date, end_date, parm, aab301, aaa121_s, aac001);
/*    */       
/* 40 */       doSuccess(request, "ok", ret);
/* 41 */     } catch (Exception e) {
/* 42 */       doError(request, e);
/*    */     } 
/* 44 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\injurypayments\GetFinanceanteDefrayAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
