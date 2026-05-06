/*    */ package WEB.com.insigma.siis.local.module.organizationmgmt.abnormalrecover;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.organizationmgmt.abnormalrecover.AbnormalRecoverVS;
/*    */ import com.insigma.siis.local.module.organizationmgmt.abnormalunit.UnitInsureDTO;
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
/*    */ public class GetAbnormalInsureAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getAbnormalInsure(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 34 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 35 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 36 */       UnitInsureDTO dto = (UnitInsureDTO)JSONObject.toBean(jsonObject
/* 37 */           .getJSONObject("dto"), UnitInsureDTO.class);
/* 38 */       Object ret = (new AbnormalRecoverVS()).getAbnormalInsure(dto);
/* 39 */       doSuccess(request, "ok", ret);
/* 40 */     } catch (Exception e) {
/* 41 */       doError(request, e);
/*    */     } 
/* 43 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\abnormalrecover\GetAbnormalInsureAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
