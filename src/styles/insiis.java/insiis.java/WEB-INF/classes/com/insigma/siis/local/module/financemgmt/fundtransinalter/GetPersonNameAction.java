/*    */ package WEB.com.insigma.siis.local.module.financemgmt.fundtransinalter;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.financemgmt.fundtransinalter.FundTransinAlterVS;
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
/*    */ public class GetPersonNameAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getPersonName(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 33 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 34 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 35 */       String aae140 = jsonObject.getString("aae140");
/* 36 */       Long aaz001 = new Long(jsonObject.getLong("aaz001"));
/* 37 */       Long ead014 = new Long(jsonObject.getLong("ead014"));
/* 38 */       Long aae002 = new Long(jsonObject.getLong("aae002"));
/* 39 */       String ead131 = jsonObject.getString("ead131");
/* 40 */       String ead138 = jsonObject.getString("ead138");
/* 41 */       String aae135 = jsonObject.getString("aae135");
/* 42 */       String aac003 = jsonObject.getString("aac003");
/* 43 */       Object ret = (new FundTransinAlterVS()).getPersonName(aae140, aaz001, 
/* 44 */           ead014, aae002, ead131, ead138, aae135, aac003);
/* 45 */       doSuccess(request, "ok", ret);
/* 46 */     } catch (Exception e) {
/* 47 */       doError(request, e);
/*    */     } 
/* 49 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\fundtransinalter\GetPersonNameAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
