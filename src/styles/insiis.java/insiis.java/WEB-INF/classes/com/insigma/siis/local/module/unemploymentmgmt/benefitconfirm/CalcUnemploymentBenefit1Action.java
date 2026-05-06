/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.benefitconfirm;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.unemploymentmgmt.benefitconfirm.UnemploymentBenefitConfirmVS;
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
/*    */ public class CalcUnemploymentBenefit1Action
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward calcUnemploymentBenefit1(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 31 */       Long aac001 = new Long(jsonObject.getLong("aac001"));
/* 32 */       Long ajc092 = new Long(jsonObject.getLong("ajc092"));
/* 33 */       Long ajc059 = new Long(jsonObject.getLong("ajc059"));
/* 34 */       Long ejc006 = new Long(jsonObject.getLong("ejc006"));
/* 35 */       String eje002 = jsonObject.getString("eje002");
/* 36 */       Object ret = (new UnemploymentBenefitConfirmVS())
/* 37 */         .calcUnemploymentBenefit1(aac001, ajc092, ajc059, ejc006, 
/* 38 */           eje002);
/* 39 */       doSuccess(request, "ok", ret);
/* 40 */     } catch (Exception e) {
/* 41 */       doError(request, e);
/*    */     } 
/* 43 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\benefitconfirm\CalcUnemploymentBenefit1Action.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
