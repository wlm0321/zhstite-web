/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.enterpausebenefitconfirm;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.business.oldage.bs.CalcRuleDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.enterpausebenefitconfirm.EnterPauseBenefitConfirmVS;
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
/*    */ public class CalcBenefitAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward calcBenefit(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 32 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 33 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 34 */       List<CalcRuleDTO> iaa1Lst = 
/* 35 */         (List<CalcRuleDTO>)JSONArray.toCollection(jsonObject.getJSONArray("iaa1Lst"), 
/* 36 */           CalcRuleDTO.class);
/* 37 */       Object ret = (new EnterPauseBenefitConfirmVS()).calcBenefit(iaa1Lst);
/* 38 */       doSuccess(request, "ok", ret);
/* 39 */     } catch (Exception e) {
/* 40 */       doError(request, e);
/*    */     } 
/* 42 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\enterpausebenefitconfirm\CalcBenefitAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
