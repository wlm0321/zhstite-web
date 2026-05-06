/*    */ package WEB.com.insigma.siis.local.module.maternitymgmt.benefitquerymonthly;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateMonthlyDTO;
/*    */ import com.insigma.siis.local.module.maternitymgmt.benefitquerymonthly.BenefitMonthlyVS;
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
/*    */ public class SaveTiaoZhenAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward saveTiaoZhen(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 30 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 31 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 32 */       AllocateMonthlyDTO amdto = 
/* 33 */         (AllocateMonthlyDTO)JSONObject.toBean(jsonObject.getJSONObject("amdto"), 
/* 34 */           AllocateMonthlyDTO.class);
/* 35 */       (new BenefitMonthlyVS()).saveTiaoZhen(amdto);
/* 36 */       Object ret = null;
/* 37 */       doSuccess(request, "ok", ret);
/* 38 */     } catch (Exception e) {
/* 39 */       doError(request, e);
/*    */     } 
/* 41 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\maternitymgmt\benefitquerymonthly\SaveTiaoZhenAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
