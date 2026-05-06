/*    */ package WEB.com.insigma.siis.local.module.accoutmgmt.personaccount;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.accoutmgmt.personaccount.PersonAccountVS;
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
/*    */ public class GetOldAgeAccountInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getOldAgeAccountInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 31 */       String aab023 = jsonObject.getString("aab023");
/* 32 */       String eab009 = jsonObject.getString("eab009");
/* 33 */       String aab001 = jsonObject.getString("aab001");
/* 34 */       String aab002 = jsonObject.getString("aab002");
/* 35 */       String eac001 = jsonObject.getString("eac001");
/* 36 */       String eac002 = jsonObject.getString("eac002");
/* 37 */       String aac031 = jsonObject.getString("aac031");
/* 38 */       String aae140 = jsonObject.getString("aae140");
/* 39 */       String aae001 = jsonObject.getString("aae001");
/* 40 */       String aab301 = jsonObject.getString("aab301");
/* 41 */       String eac040 = jsonObject.getString("eac040");
/* 42 */       (new PersonAccountVS()).getOldAgeAccountInfo(aab023, eab009, aab001, 
/* 43 */           aab002, eac001, eac002, aac031, aae140, aae001, aab301, 
/* 44 */           eac040);
/* 45 */       Object ret = null;
/* 46 */       doSuccess(request, "ok", ret);
/* 47 */     } catch (Exception e) {
/* 48 */       doError(request, e);
/*    */     } 
/* 50 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\personaccount\GetOldAgeAccountInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
