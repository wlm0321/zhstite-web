/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.outexamverify;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.medicalmgmt.outexamverify.OutExamVerifyVS;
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
/*    */ public class RetiredQueryAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward retiredQuery(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 27 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 28 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 29 */       String eke054 = jsonObject.getString("eke054");
/* 30 */       String eke084 = jsonObject.getString("eke084");
/* 31 */       String eaz002 = jsonObject.getString("eaz002");
/* 32 */       String aac001 = jsonObject.getString("aac001");
/* 33 */       String akc021 = jsonObject.getString("akc021");
/* 34 */       String aae015beg = jsonObject.getString("aae015beg");
/* 35 */       String aae015end = jsonObject.getString("aae015end");
/* 36 */       String eaz051 = jsonObject.getString("eaz051");
/* 37 */       Object ret = (new OutExamVerifyVS()).retiredQuery(eke054, eke084, eaz002, aac001, akc021, aae015beg, aae015end, eaz051);
/* 38 */       doSuccess(request, "ok", ret);
/* 39 */     } catch (Exception e) {
/* 40 */       doError(request, e);
/*    */     } 
/* 42 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\outexamverify\RetiredQueryAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
