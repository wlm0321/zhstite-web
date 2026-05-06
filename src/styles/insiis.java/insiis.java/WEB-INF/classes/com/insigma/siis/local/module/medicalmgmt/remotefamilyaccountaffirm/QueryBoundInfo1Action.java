/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.remotefamilyaccountaffirm;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.medicalmgmt.remotefamilyaccountaffirm.RemoteFamilyAccountAffirmVS;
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
/*    */ public class QueryBoundInfo1Action
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward queryBoundInfo1(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 31 */       String aae135 = jsonObject.getString("aae135");
/* 32 */       String aac003 = jsonObject.getString("aac003");
/* 33 */       String aae100 = jsonObject.getString("aae100");
/* 34 */       String aae016 = jsonObject.getString("aae016");
/* 35 */       Object ret = (new RemoteFamilyAccountAffirmVS()).queryBoundInfo1(
/* 36 */           aae135, aac003, aae100, aae016);
/* 37 */       doSuccess(request, "ok", ret);
/* 38 */     } catch (Exception e) {
/* 39 */       doError(request, e);
/*    */     } 
/* 41 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\remotefamilyaccountaffirm\QueryBoundInfo1Action.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
