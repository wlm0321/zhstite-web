/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitbatchadjust;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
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
/*    */ public class SearchPersonInfoDependAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward searchPersonInfoDepend(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 33 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 34 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 35 */       Long aaz001 = new Long(jsonObject.getLong("aaz001"));
/* 36 */       String eae003 = jsonObject.getString("eae003");
/* 37 */       String aaa036 = jsonObject.getString("aaa036");
/* 38 */       String eac049 = jsonObject.getString("eac049");
/* 39 */       String aae144 = jsonObject.getString("aae144");
/* 40 */       String aae019s = jsonObject.getString("aae019s");
/* 41 */       Object ret = (new BenefitBatchAdjustVS()).searchPersonInfoDepend(
/* 42 */           aaz001, eae003, aaa036, eac049, aae144, aae019s);
/* 43 */       doSuccess(request, "ok", ret);
/* 44 */     } catch (Exception e) {
/* 45 */       doError(request, e);
/*    */     } 
/* 47 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitbatchadjust\SearchPersonInfoDependAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
