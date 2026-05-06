/*    */ package WEB.com.insigma.siis.local.module.suburbiamgmt.benfitconfirmresignagain;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.benfitconfirmresignagain.BenfitconfirmResignAgainVS;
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
/*    */ public class CountcalAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward countcal(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 31 */       Long aac001 = new Long(jsonObject.getLong("aac001"));
/* 32 */       Long eae007 = new Long(jsonObject.getLong("eae007"));
/* 33 */       String aac013 = jsonObject.getString("aac013");
/* 34 */       String enc010 = jsonObject.getString("enc010");
/* 35 */       Long aae201 = new Long(jsonObject.getLong("aae201"));
/* 36 */       Object ret = (new BenfitconfirmResignAgainVS()).countcal(aac001, 
/* 37 */           eae007, aac013, enc010, aae201);
/* 38 */       doSuccess(request, "ok", ret);
/* 39 */     } catch (Exception e) {
/* 40 */       doError(request, e);
/*    */     } 
/* 42 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\benfitconfirmresignagain\CountcalAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
