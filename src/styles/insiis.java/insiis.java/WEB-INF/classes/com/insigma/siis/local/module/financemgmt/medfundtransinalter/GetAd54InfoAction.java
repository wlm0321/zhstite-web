/*    */ package WEB.com.insigma.siis.local.module.financemgmt.medfundtransinalter;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.financemgmt.medfundtransinalter.MedFundTransinAlterVS;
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
/*    */ public class GetAd54InfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getAd54Info(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 33 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 34 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 35 */       String aaa121 = jsonObject.getString("aaa121");
/* 36 */       String sd = jsonObject.getString("sd");
/* 37 */       String ed = jsonObject.getString("ed");
/* 38 */       Double ead041 = new Double(jsonObject.getDouble("ead041"));
/* 39 */       String aac003 = jsonObject.getString("aac003");
/* 40 */       String aae135 = jsonObject.getString("aae135");
/* 41 */       Double ead041new = new Double(jsonObject.getDouble("ead041new"));
/* 42 */       String ead138 = jsonObject.getString("ead138");
/* 43 */       Object ret = (new MedFundTransinAlterVS()).getAd54Info(aaa121, sd, 
/* 44 */           ed, ead041, aac003, aae135, ead041new, ead138);
/* 45 */       doSuccess(request, "ok", ret);
/* 46 */     } catch (Exception e) {
/* 47 */       doError(request, e);
/*    */     } 
/* 49 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\medfundtransinalter\GetAd54InfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
