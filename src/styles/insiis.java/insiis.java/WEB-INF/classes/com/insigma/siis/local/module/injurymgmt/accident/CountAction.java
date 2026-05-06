/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.accident;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.injurymgmt.accident.AccidentVS;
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
/*    */ public class CountAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward count(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 27 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 28 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 29 */       Double elc055 = new Double(jsonObject.getDouble("elc055"));
/* 30 */       Double alc178 = new Double(jsonObject.getDouble("alc178"));
/* 31 */       Double elc056 = new Double(jsonObject.getDouble("elc056"));
/* 32 */       Double elc057 = new Double(jsonObject.getDouble("elc057"));
/* 33 */       Double elc058 = new Double(jsonObject.getDouble("elc058"));
/* 34 */       Double elc059 = new Double(jsonObject.getDouble("elc059"));
/* 35 */       Long aaz127 = new Long(jsonObject.getLong("aaz127"));
/* 36 */       Double elc063 = new Double(jsonObject.getDouble("elc063"));
/* 37 */       Double elc064 = new Double(jsonObject.getDouble("elc064"));
/* 38 */       Double elc065 = new Double(jsonObject.getDouble("elc065"));
/* 39 */       Double elc066 = new Double(jsonObject.getDouble("elc066"));
/* 40 */       Double elc067 = new Double(jsonObject.getDouble("elc067"));
/* 41 */       Double elc068 = new Double(jsonObject.getDouble("elc068"));
/* 42 */       Double elc075 = new Double(jsonObject.getDouble("elc075"));
/* 43 */       Double elc090 = new Double(jsonObject.getDouble("elc090"));
/* 44 */       Double elc091 = new Double(jsonObject.getDouble("elc091"));
/* 45 */       Double elc093 = new Double(jsonObject.getDouble("elc093"));
/* 46 */       Double elc094 = new Double(jsonObject.getDouble("elc094"));
/* 47 */       Double elc096 = new Double(jsonObject.getDouble("elc096"));
/* 48 */       Double elc097 = new Double(jsonObject.getDouble("elc097"));
/* 49 */       Object ret = (new AccidentVS()).count(elc055, alc178, elc056, elc057, 
/* 50 */           elc058, elc059, aaz127, elc063, elc064, elc065, elc066, 
/* 51 */           elc067, elc068, elc075, elc090, elc091, elc093, elc094, elc096, elc097);
/* 52 */       doSuccess(request, "ok", ret);
/* 53 */     } catch (Exception e) {
/* 54 */       doError(request, e);
/*    */     } 
/* 56 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\accident\CountAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
