/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.benefitconfirm;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.injurymgmt.benefitconfirm.BenefitConfirmVS;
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
/*    */ public class CalculateBenefitAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward calculateBenefit(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 31 */       Long aac001 = new Long(jsonObject.getLong("aac001"));
/* 32 */       Long eae007 = new Long(jsonObject.getLong("eae007"));
/* 33 */       Double elc001 = new Double(jsonObject.getDouble("elc001"));
/* 34 */       String ala041 = jsonObject.getString("ala041");
/* 35 */       String ala040 = jsonObject.getString("ala040");
/* 36 */       String alc060 = jsonObject.getString("alc060");
/* 37 */       String alc040 = jsonObject.getString("alc040");
/* 38 */       String alc020 = jsonObject.getString("alc020");
/* 39 */       Double aae019 = new Double(jsonObject.getDouble("aae019"));
/* 40 */       String alc034 = jsonObject.getString("alc034");
/* 41 */       String alc031 = jsonObject.getString("alc031");
/* 42 */       Long eae007_hlf = new Long(jsonObject.getLong("eae007_hlf"));
/* 43 */       Object ret = (new BenefitConfirmVS()).calculateBenefit(aac001, 
/* 44 */           eae007, elc001, ala041, ala040, alc060, alc040, alc020, 
/* 45 */           aae019, alc034, alc031, eae007_hlf);
/* 46 */       doSuccess(request, "ok", ret);
/* 47 */     } catch (Exception e) {
/* 48 */       doError(request, e);
/*    */     } 
/* 50 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\benefitconfirm\CalculateBenefitAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
