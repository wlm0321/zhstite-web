/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.EnterbenefitPrint;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.oldagemgmt.EnterbenefitPrint.EnterbenefitPrint;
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
/*    */ public class SelePrintAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward selePrint(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 31 */       Long aac001 = new Long(jsonObject.getLong("aac001"));
/* 32 */       String eie001 = jsonObject.getString("eie001");
/* 33 */       Long aaz002 = new Long(jsonObject.getLong("aaz002"));
/* 34 */       Long aic162 = new Long(jsonObject.getLong("aic162"));
/* 35 */       String eic071 = jsonObject.getString("eic071");
/* 36 */       Long eic020 = new Long(jsonObject.getLong("eic020"));
/* 37 */       String eic072 = jsonObject.getString("eic072");
/* 38 */       String ret = (new EnterbenefitPrint()).selePrint(aac001, eie001, 
/* 39 */           aaz002, aic162, eic071, eic020, eic072);
/* 40 */       doSuccess(request, "ok", ret);
/* 41 */     } catch (Exception e) {
/* 42 */       doError(request, e);
/*    */     } 
/* 44 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\EnterbenefitPrint\SelePrintAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
