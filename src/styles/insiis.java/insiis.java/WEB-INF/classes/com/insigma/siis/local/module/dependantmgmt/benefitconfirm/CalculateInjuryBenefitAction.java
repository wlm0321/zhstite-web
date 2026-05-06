/*    */ package WEB.com.insigma.siis.local.module.dependantmgmt.benefitconfirm;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.dependantmgmt.benefitconfirm.BenefitConfirmVS;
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
/*    */ public class CalculateInjuryBenefitAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward calculateInjuryBenefit(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 31 */       String eac049 = jsonObject.getString("eac049");
/* 32 */       Long eae007 = Long.valueOf(jsonObject.getString("eae007"));
/* 33 */       String aae144 = jsonObject.getString("aae144");
/* 34 */       String aic333 = jsonObject.getString("aic333");
/* 35 */       String aaz253 = jsonObject.getString("aaz253");
/* 36 */       String eie001 = jsonObject.getString("eie001");
/* 37 */       String aac006 = jsonObject.getString("aac006");
/* 38 */       String elc001 = jsonObject.getString("elc001");
/* 39 */       String alc040 = jsonObject.getString("alc040");
/*    */       
/* 41 */       doSuccess(request, "ok", (new BenefitConfirmVS())
/* 42 */           .calculateInjuryBenefit(eac049, eae007, aae144, aic333, aaz253, eie001, aac006, elc001, alc040));
/* 43 */     } catch (Exception e) {
/* 44 */       doError(request, e);
/*    */     } 
/* 46 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\dependantmgmt\benefitconfirm\CalculateInjuryBenefitAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
