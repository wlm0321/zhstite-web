/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.enterspeciallandbenefit;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.business.oldage.bs.CalcRuleDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.enterspeciallandbenefit.EnterSpecialLandBenefitVS;
/*    */ import java.util.List;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import net.sf.json.JSONArray;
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
/*    */ 
/*    */ public class CalcBenefitAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward calcBenefit(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 37 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 38 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 39 */       List<CalcRuleDTO> iaa1Lst = 
/* 40 */         (List<CalcRuleDTO>)JSONArray.toCollection(jsonObject.getJSONArray("iaa1Lst"), 
/* 41 */           CalcRuleDTO.class);
/* 42 */       Object ret = (new EnterSpecialLandBenefitVS()).calcBenefit(iaa1Lst);
/* 43 */       doSuccess(request, "ok", ret);
/* 44 */     } catch (Exception e) {
/* 45 */       doError(request, e);
/*    */     } 
/* 47 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\enterspeciallandbenefit\CalcBenefitAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
