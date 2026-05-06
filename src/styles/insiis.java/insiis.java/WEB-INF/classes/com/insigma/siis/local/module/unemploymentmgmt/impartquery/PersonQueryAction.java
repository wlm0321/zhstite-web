/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.impartquery;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.unemploymentmgmt.impartquery.ImpartQueryVS;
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
/* 32 */       String eab036 = jsonObject.getString("eab036");
/* 33 */       String aac004 = jsonObject.getString("aac004");
/* 34 */       Long num = new Long(jsonObject.getLong("num"));
/* 35 */       String aac011 = jsonObject.getString("aac011");
/* 36 */       String aac005 = jsonObject.getString("aac005");
/* 37 */       String aac033 = jsonObject.getString("aac033");
/* 38 */       String aac006 = jsonObject.getString("aac006");
/* 39 */       String aac006_1 = jsonObject.getString("aac006_1");
/* 40 */       String ejc016 = jsonObject.getString("ejc016");
/* 41 */       Long aae002 = new Long(jsonObject.getLong("aae002"));
/* 42 */       Long aae002_1 = new Long(jsonObject.getLong("aae002_1"));
/* 43 */       String aae116 = jsonObject.getString("aae116");
/* 44 */       String ajc090 = jsonObject.getString("ajc090");
/* 45 */       String ajc090_1 = jsonObject.getString("ajc090_1");
/* 46 */       Object ret = (new ImpartQueryVS()).personQuery(aac001, eab036, 
/* 47 */           aac004, num, aac011, aac005, aac033, aac006, aac006_1, 
/* 48 */           ejc016, aae002, aae002_1, aae116, ajc090, ajc090_1);
/* 49 */       doSuccess(request, "ok", ret);
/* 50 */     } catch (Exception e) {
/* 51 */       doError(request, e);
/*    */     } 
/* 53 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\impartquery\PersonQueryAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
