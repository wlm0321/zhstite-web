/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitbatchadjust;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.benefitbatchadjust.BenefitBatchAdjustVS;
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
/*    */ public class LoadAllBenefitItemAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward loadAllBenefitItem(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 34 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 35 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 36 */       BenefitItemDTO benefitItemDTO = (BenefitItemDTO)JSONObject.toBean(
/* 37 */           jsonObject.getJSONObject("benefitItemDTO"), 
/* 38 */           BenefitItemDTO.class);
/* 39 */       Object ret = (new BenefitBatchAdjustVS())
/* 40 */         .loadAllBenefitItem(benefitItemDTO);
/* 41 */       doSuccess(request, "ok", ret);
/* 42 */     } catch (Exception e) {
/* 43 */       doError(request, e);
/*    */     } 
/* 45 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitbatchadjust\LoadAllBenefitItemAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
