/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.outpacientverify;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseMasterDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.outpacientverify.OutpacientVerifyVS;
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
/*    */ public class ApplyQueryAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward applyQuery(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 31 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 32 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 33 */       ExpenseMasterDTO emdto = (ExpenseMasterDTO)JSONObject.toBean(
/* 34 */           jsonObject.getJSONObject("emdto"), ExpenseMasterDTO.class);
/* 35 */       Object ret = (new OutpacientVerifyVS()).applyQuery(emdto);
/* 36 */       doSuccess(request, "ok", ret);
/* 37 */     } catch (Exception e) {
/* 38 */       doError(request, e);
/*    */     } 
/* 40 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\outpacientverify\ApplyQueryAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
