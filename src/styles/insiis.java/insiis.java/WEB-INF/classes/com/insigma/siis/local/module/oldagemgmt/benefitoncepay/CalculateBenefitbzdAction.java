/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitoncepay;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.oldagemgmt.benefitoncepay.BenefitOncePayCalcDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.benefitoncepay.BenefitOncePayVS;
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
/*    */ public class CalculateBenefitbzdAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward calculateBenefitbzd(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 31 */       BenefitOncePayCalcDTO benefitOncePayCalcDTO = 
/* 32 */         (BenefitOncePayCalcDTO)JSONObject.toBean(jsonObject.getJSONObject("benefitOncePayCalcDTO"), 
/* 33 */           BenefitOncePayCalcDTO.class);
/* 34 */       Object ret = (new BenefitOncePayVS())
/* 35 */         .calculateBenefitbzd(benefitOncePayCalcDTO);
/* 36 */       doSuccess(request, "ok", ret);
/* 37 */     } catch (Exception e) {
/* 38 */       doError(request, e);
/*    */     } 
/* 40 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitoncepay\CalculateBenefitbzdAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
