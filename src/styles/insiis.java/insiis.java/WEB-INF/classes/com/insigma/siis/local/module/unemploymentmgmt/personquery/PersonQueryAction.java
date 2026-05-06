/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.personquery;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.unemploymentmgmt.personquery.PersonQueryVS;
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
/*    */ public class PersonQueryAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward personQuery(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 31 */       Long aac001 = new Long(jsonObject.getLong("aac001"));
/* 32 */       String ajc093 = jsonObject.getString("ajc093");
/* 33 */       String eab036 = jsonObject.getString("eab036");
/* 34 */       String aac004 = jsonObject.getString("aac004");
/* 35 */       String aac011 = jsonObject.getString("aac011");
/* 36 */       String aac005 = jsonObject.getString("aac005");
/* 37 */       String aac033 = jsonObject.getString("aac033");
/* 38 */       String aab004 = jsonObject.getString("aab004");
/* 39 */       String aac006 = jsonObject.getString("aac006");
/* 40 */       String aac006_1 = jsonObject.getString("aac006_1");
/* 41 */       Long num = new Long(jsonObject.getLong("num"));
/* 42 */       String ajc090 = jsonObject.getString("ajc090");
/* 43 */       String ajc090_1 = jsonObject.getString("ajc090_1");
/* 44 */       String ejc004 = jsonObject.getString("ejc004");
/* 45 */       Object ret = (new PersonQueryVS()).personQuery(aac001, ajc093, 
/* 46 */           eab036, aac004, aac011, aac005, aac033, aab004, aac006, 
/* 47 */           aac006_1, num, ajc090, ajc090_1, ejc004);
/* 48 */       doSuccess(request, "ok", ret);
/* 49 */     } catch (Exception e) {
/* 50 */       doError(request, e);
/*    */     } 
/* 52 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\personquery\PersonQueryAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
