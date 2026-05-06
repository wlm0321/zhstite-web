/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.workquery;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.unemploymentmgmt.workquery.WorkQueryVS;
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
/* 32 */       String aab003 = jsonObject.getString("aab003");
/* 33 */       String aab030 = jsonObject.getString("aab030");
/* 34 */       String workplace1 = jsonObject.getString("workplace1");
/* 35 */       String aab020 = jsonObject.getString("aab020");
/* 36 */       String aab021 = jsonObject.getString("aab021");
/* 37 */       String aac004 = jsonObject.getString("aac004");
/* 38 */       String eab009 = jsonObject.getString("eab009");
/* 39 */       String aab019 = jsonObject.getString("aab019");
/* 40 */       String aac009 = jsonObject.getString("aac009");
/* 41 */       String cbsj = jsonObject.getString("cbsj");
/* 42 */       String cbsj_1 = jsonObject.getString("cbsj_1");
/* 43 */       String tbsj = jsonObject.getString("tbsj");
/* 44 */       String tbsj_1 = jsonObject.getString("tbsj_1");
/* 45 */       String aab001 = jsonObject.getString("aab001");
/* 46 */       Object ret = (new WorkQueryVS()).personQuery(aac001, aab003, aab030, 
/* 47 */           workplace1, aab020, aab021, aac004, eab009, aab019, aac009, 
/* 48 */           cbsj, cbsj_1, tbsj, tbsj_1, aab001);
/* 49 */       doSuccess(request, "ok", ret);
/* 50 */     } catch (Exception e) {
/* 51 */       doError(request, e);
/*    */     } 
/* 53 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\workquery\PersonQueryAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
