/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitadjust;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitAdjustCalDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.benefitadjust.BenefitAdjustVS;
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
/*    */ public class RetrieveItemInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward retrieveItemInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 32 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 33 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 34 */       Long aac001 = new Long(jsonObject.getLong("aac001"));
/* 35 */       List<BenefitAdjustCalDTO> grid = 
/* 36 */         (List<BenefitAdjustCalDTO>)JSONArray.toCollection(jsonObject.getJSONArray("grid"), 
/* 37 */           BenefitAdjustCalDTO.class);
/* 38 */       Object ret = (new BenefitAdjustVS()).retrieveItemInfo(aac001, grid);
/* 39 */       doSuccess(request, "ok", ret);
/* 40 */     } catch (Exception e) {
/* 41 */       doError(request, e);
/*    */     } 
/* 43 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitadjust\RetrieveItemInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
