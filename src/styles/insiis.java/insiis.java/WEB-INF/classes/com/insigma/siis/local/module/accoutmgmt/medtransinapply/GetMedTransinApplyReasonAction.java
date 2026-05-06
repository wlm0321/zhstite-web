/*    */ package WEB.com.insigma.siis.local.module.accoutmgmt.medtransinapply;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.accoutmgmt.medtransinapply.MedTransinApplyVS;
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
/*    */ public class GetMedTransinApplyReasonAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getMedTransinApplyReason(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 27 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 28 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 29 */       Long aac001 = new Long(jsonObject.getLong("aac001"));
/* 30 */       Long aaz159 = new Long(jsonObject.getLong("aaz159"));
/* 31 */       Object ret = (new MedTransinApplyVS()).getMedTransinApplyReason(
/* 32 */           aac001, aaz159);
/* 33 */       doSuccess(request, "ok", ret);
/* 34 */     } catch (Exception e) {
/* 35 */       doError(request, e);
/*    */     } 
/* 37 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\medtransinapply\GetMedTransinApplyReasonAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
