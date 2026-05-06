/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.medtijiancal;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.MedtijiancalBSDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.medtijiancal.MedtijiancalVS;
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
/*    */ public class QueryByYearAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward queryByYear(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 26 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 27 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 28 */       MedtijiancalBSDTO dto = (MedtijiancalBSDTO)JSONObject.toBean(
/* 29 */           jsonObject.getJSONObject("dto"), MedtijiancalBSDTO.class);
/* 30 */       Object ret = (new MedtijiancalVS()).queryByYear(dto);
/* 31 */       doSuccess(request, "ok", ret);
/* 32 */     } catch (Exception e) {
/* 33 */       doError(request, e);
/*    */     } 
/* 35 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medtijiancal\QueryByYearAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
