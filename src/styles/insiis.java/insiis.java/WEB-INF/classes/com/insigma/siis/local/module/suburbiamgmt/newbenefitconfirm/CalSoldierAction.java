/*    */ package WEB.com.insigma.siis.local.module.suburbiamgmt.newbenefitconfirm;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.newbenefitconfirm.BenefitConfirmVS;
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
/*    */ public class CalSoldierAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward calSoldier(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 31 */       Long aac001 = new Long(jsonObject.getLong("aac001"));
/* 32 */       Long aaz159 = new Long(jsonObject.getLong("aaz159"));
/* 33 */       Long aaz159s = new Long(jsonObject.getLong("aaz159s"));
/* 34 */       String aic162 = jsonObject.getString("aic162");
/* 35 */       Long aae201 = new Long(jsonObject.getLong("aae201"));
/* 36 */       Long aac022 = new Long(jsonObject.getLong("aac022"));
/* 37 */       Long eae007 = new Long(jsonObject.getLong("eae007"));
/* 38 */       String param1 = jsonObject.getString("param1");
/* 39 */       Object ret = (new BenefitConfirmVS()).calSoldier(aac001, aaz159, 
/* 40 */           aaz159s, aic162, aae201, aac022, eae007, param1);
/* 41 */       doSuccess(request, "ok", ret);
/* 42 */     } catch (Exception e) {
/* 43 */       doError(request, e);
/*    */     } 
/* 45 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\newbenefitconfirm\CalSoldierAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
