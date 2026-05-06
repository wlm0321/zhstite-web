/*    */ package WEB.com.insigma.siis.local.module.netdeclare.netdeclareverify;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.netdeclare.netdeclareverify.NetVerifyVS;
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
/*    */ public class GetComAlterInfo2Action
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getComAlterInfo2(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String aab001, cae005, jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/*    */ 
/*    */       
/* 33 */       if (jsonObject.containsKey("aab001") && jsonObject.getString("aab001") != null) {
/* 34 */         aab001 = jsonObject.getString("aab001");
/*    */       } else {
/* 36 */         aab001 = null;
/*    */       } 
/* 38 */       if (jsonObject.containsKey("cae005") && jsonObject.getString("cae005") != null) {
/* 39 */         cae005 = jsonObject.getString("cae005");
/*    */       } else {
/* 41 */         cae005 = null;
/*    */       } 
/* 43 */       String aab301 = jsonObject.getString("aab301");
/* 44 */       Object ret = (new NetVerifyVS()).getComAlterInfo2(aab001, cae005, 
/* 45 */           aab301);
/* 46 */       doSuccess(request, "ok", ret);
/* 47 */     } catch (Exception e) {
/* 48 */       doError(request, e);
/*    */     } 
/* 50 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netdeclareverify\GetComAlterInfo2Action.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
