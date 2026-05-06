/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.medtijianverify;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.medicalmgmt.medtijianverify.MedtijianverifyVS;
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
/*    */ public class RetiredQueryAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward retiredQuery(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 31 */       String eke054 = jsonObject.getString("eke054");
/* 32 */       String eke084 = jsonObject.getString("eke084");
/* 33 */       String eaz002 = jsonObject.getString("eaz002");
/* 34 */       String aac001 = jsonObject.getString("aac001");
/* 35 */       String akc021 = jsonObject.getString("akc021");
/* 36 */       String aae015beg = jsonObject.getString("aae015beg");
/* 37 */       String aae015end = jsonObject.getString("aae015end");
/* 38 */       String eaz051 = jsonObject.getString("eaz051");
/* 39 */       Object ret = (new MedtijianverifyVS()).retiredQuery(eke054, eke084, 
/* 40 */           eaz002, aac001, akc021, aae015beg, aae015end, eaz051);
/* 41 */       doSuccess(request, "ok", ret);
/* 42 */     } catch (Exception e) {
/* 43 */       doError(request, e);
/*    */     } 
/* 45 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medtijianverify\RetiredQueryAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
