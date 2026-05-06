/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.medfeereimburse;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.injurymgmt.medfeereimburse.MedFeeReimburseVS;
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
/*    */ public class FindDayAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward findDay(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 25 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 26 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 27 */       String date_str = jsonObject.getString("date_str");
/* 28 */       String date_end = jsonObject.getString("date_end");
/* 29 */       Object ret = Integer.valueOf((new MedFeeReimburseVS()).findDay(date_str, date_end));
/* 30 */       doSuccess(request, "ok", ret);
/* 31 */     } catch (Exception e) {
/* 32 */       doError(request, e);
/*    */     } 
/* 34 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\medfeereimburse\FindDayAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
