/*    */ package WEB.com.insigma.siis.local.module.fundcollection.fundcollectalter;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.fundcollection.fundcollectalter.FundCollectAlterVS;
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
/*    */ public class GetPersonFundCollectInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getPersonFundCollectInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 27 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 28 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 29 */       Long aac001 = new Long(jsonObject.getLong("aac001"));
/* 30 */       String aae140 = jsonObject.getString("aae140");
/* 31 */       String aae078 = jsonObject.getString("aae078");
/* 32 */       Long aae003beg = null;
/* 33 */       Long aae003end = null;
/* 34 */       if (jsonObject.getString("aae003beg") != null && !jsonObject.getString("aae003beg").equalsIgnoreCase("")) {
/* 35 */         aae003beg = new Long(jsonObject.getLong("aae003beg"));
/*    */       }
/* 37 */       if (jsonObject.getString("aae003end") != null && !jsonObject.getString("aae003end").equalsIgnoreCase("")) {
/* 38 */         aae003end = new Long(jsonObject.getLong("aae003end"));
/*    */       }
/* 40 */       Object ret = (new FundCollectAlterVS()).getPersonFundCollectInfo(
/* 41 */           aac001, aae140, aae078, aae003beg, aae003end);
/* 42 */       doSuccess(request, "ok", ret);
/* 43 */     } catch (Exception e) {
/* 44 */       doError(request, e);
/*    */     } 
/* 46 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\fundcollectalter\GetPersonFundCollectInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
