/*    */ package WEB.com.insigma.siis.local.module.common.search;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.business.common.search.HospitalInfoDTO;
/*    */ import com.insigma.siis.local.module.common.search.IntelligentSearchVS;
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
/*    */ public class GetHospitalInfoByCodeAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getHospitalInfoByCode(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 21 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 22 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 23 */       HospitalInfoDTO dto = (HospitalInfoDTO)JSONObject.toBean(
/* 24 */           jsonObject.getJSONObject("dto"), HospitalInfoDTO.class);
/* 25 */       Object ret = (new IntelligentSearchVS()).getHospitalInfoByCode(dto);
/* 26 */       doSuccess(request, "ok", ret);
/* 27 */     } catch (Exception e) {
/* 28 */       doError(request, e);
/*    */     } 
/* 30 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\common\search\GetHospitalInfoByCodeAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
