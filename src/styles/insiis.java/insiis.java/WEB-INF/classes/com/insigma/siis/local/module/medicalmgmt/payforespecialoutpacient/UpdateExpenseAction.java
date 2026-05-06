/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.payforespecialoutpacient;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.medicalmgmt.payforespecialoutpacient.PayforespecialoutpacientVS;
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
/*    */ public class UpdateExpenseAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward updateExpense(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 27 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 28 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 29 */       Long aaz216 = new Long(jsonObject.getLong("aaz216"));
/* 30 */       Long aaz217 = new Long(jsonObject.getLong("aaz217"));
/* 31 */       Double ret = (new PayforespecialoutpacientVS()).updateExpense(aaz216, 
/* 32 */           aaz217);
/* 33 */       doSuccess(request, "ok", ret);
/* 34 */     } catch (Exception e) {
/* 35 */       doError(request, e);
/*    */     } 
/* 37 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\payforespecialoutpacient\UpdateExpenseAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
