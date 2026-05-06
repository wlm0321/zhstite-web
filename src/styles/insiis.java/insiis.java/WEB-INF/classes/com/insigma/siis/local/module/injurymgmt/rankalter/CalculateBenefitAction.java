/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.rankalter;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.injurymgmt.rankalter.RankAlterVS;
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
/*    */ public class CalculateBenefitAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward calculateBenefit(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 31 */       Long aac001 = new Long(jsonObject.getLong("aac001"));
/* 32 */       Long eae007 = new Long(jsonObject.getLong("eae007"));
/* 33 */       Double elc001 = new Double(jsonObject.getDouble("elc001"));
/* 34 */       String ala040 = jsonObject.getString("ala040");
/* 35 */       String alc060 = jsonObject.getString("alc060");
/* 36 */       String alc020 = jsonObject.getString("alc020");
/* 37 */       String biaoji = jsonObject.getString("biaoji");
/* 38 */       String biaoji2 = jsonObject.getString("biaoji2");
/* 39 */       Object ret = (new RankAlterVS()).calculateBenefit(aac001, eae007, 
/* 40 */           elc001, ala040, alc060, alc020, biaoji, biaoji2);
/* 41 */       doSuccess(request, "ok", ret);
/* 42 */     } catch (Exception e) {
/* 43 */       doError(request, e);
/*    */     } 
/* 45 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\rankalter\CalculateBenefitAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
