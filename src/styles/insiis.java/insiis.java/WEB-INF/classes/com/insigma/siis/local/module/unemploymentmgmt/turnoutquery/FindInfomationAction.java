/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.turnoutquery;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.unemploymentmgmt.turnoutquery.TurnOutQueryVS;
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
/*    */ public class FindInfomationAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward findInfomation(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 31 */       String ead184 = jsonObject.getString("ead184");
/* 32 */       String aac001 = jsonObject.getString("aac001");
/* 33 */       String aa = jsonObject.getString("aa");
/* 34 */       String bb = jsonObject.getString("bb");
/* 35 */       String eac170 = jsonObject.getString("eac170");
/* 36 */       String eac071 = jsonObject.getString("eac071");
/* 37 */       String ejc003 = jsonObject.getString("ejc003");
/* 38 */       String eac072 = jsonObject.getString("eac072");
/* 39 */       Object ret = (new TurnOutQueryVS()).findInfomation(ead184, aac001, 
/* 40 */           aa, bb, eac170, eac071, ejc003, eac072);
/* 41 */       doSuccess(request, "ok", ret);
/* 42 */     } catch (Exception e) {
/* 43 */       doError(request, e);
/*    */     } 
/* 45 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\turnoutquery\FindInfomationAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
