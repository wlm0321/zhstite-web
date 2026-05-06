/*    */ package WEB.com.insigma.siis.local.module.cardmgmt.madecardinfoquery;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.cardmgmt.madecardinfoquery.MadeCardInfoQueryVS;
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
/*    */ public class GetMadeCardInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getMadeCardInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 33 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 34 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 35 */       String eab001 = jsonObject.getString("eab001");
/* 36 */       String aae135 = jsonObject.getString("aae135");
/* 37 */       String eac052 = jsonObject.getString("eac052");
/* 38 */       String eac116 = jsonObject.getString("eac116");
/* 39 */       Boolean flag1 = new Boolean(jsonObject.getBoolean("flag1"));
/* 40 */       Boolean flag2 = new Boolean(jsonObject.getBoolean("flag2"));
/* 41 */       Object ret = (new MadeCardInfoQueryVS()).getMadeCardInfo(eab001, 
/* 42 */           aae135, eac052, eac116, flag1, flag2);
/* 43 */       doSuccess(request, "ok", ret);
/* 44 */     } catch (Exception e) {
/* 45 */       doError(request, e);
/*    */     } 
/* 47 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cardmgmt\madecardinfoquery\GetMadeCardInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
