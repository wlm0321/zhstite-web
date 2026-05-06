/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.allocatemonthlydrgsreverify;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.medicalmgmt.allocatemonthlydrgsreverify.AllocateMonthlyDrgsDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.allocatemonthlydrgsreverify.AllocateMonthlyDrgsReverifyVS;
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
/*    */ public class QueryItemAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward queryItem(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 31 */       AllocateMonthlyDrgsDTO amdto = 
/* 32 */         (AllocateMonthlyDrgsDTO)JSONObject.toBean(jsonObject.getJSONObject("amdto"), 
/* 33 */           AllocateMonthlyDrgsDTO.class);
/* 34 */       Object ret = (new AllocateMonthlyDrgsReverifyVS()).queryItem(amdto);
/* 35 */       doSuccess(request, "ok", ret);
/* 36 */     } catch (Exception e) {
/* 37 */       doError(request, e);
/*    */     } 
/* 39 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\allocatemonthlydrgsreverify\QueryItemAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
