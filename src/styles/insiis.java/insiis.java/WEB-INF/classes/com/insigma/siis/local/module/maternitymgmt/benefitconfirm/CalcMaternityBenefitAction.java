/*    */ package WEB.com.insigma.siis.local.module.maternitymgmt.benefitconfirm;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.maternitymgmt.benefitconfirm.MaternityBenefitConfirmVS;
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
/*    */ public class CalcMaternityBenefitAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward calcMaternityBenefit(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 31 */       Long aac001 = new Long(jsonObject.getLong("aac001"));
/* 32 */       String amc026 = jsonObject.getString("amc026");
/* 33 */       String amc024 = jsonObject.getString("amc024");
/* 34 */       Long amc028 = new Long(jsonObject.getLong("amc028"));
/* 35 */       Double emc001 = new Double(jsonObject.getDouble("emc001"));
/* 36 */       String sum = jsonObject.getString("sum");
/* 37 */       String amc020 = jsonObject.getString("amc020");
/* 38 */       String amc030 = jsonObject.getString("amc030");
/* 39 */       String aaz313 = jsonObject.getString("aaz313");
/* 40 */       String ekb020 = jsonObject.getString("ekb020");
/* 41 */       Object ret = (new MaternityBenefitConfirmVS()).calcMaternityBenefit(
/* 42 */           aac001, amc026, amc024, amc028, emc001, sum, amc020, 
/* 43 */           amc030, aaz313, ekb020);
/* 44 */       doSuccess(request, "ok", ret);
/* 45 */     } catch (Exception e) {
/* 46 */       doError(request, e);
/*    */     } 
/* 48 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\maternitymgmt\benefitconfirm\CalcMaternityBenefitAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
