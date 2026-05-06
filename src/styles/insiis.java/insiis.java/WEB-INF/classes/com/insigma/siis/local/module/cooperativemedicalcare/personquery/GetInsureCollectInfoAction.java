/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.personquery;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.personquery.PersonQueryVS;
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
/*    */ public class GetInsureCollectInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getInsureCollectInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 31 */       Long aac001 = new Long(jsonObject.getLong("aac001"));
/* 32 */       String aae140 = jsonObject.getString("aae140");
/* 33 */       String aae003beg = jsonObject.getString("aae003beg");
/* 34 */       String aae003end = jsonObject.getString("aae003end");
/* 35 */       String aae078 = jsonObject.getString("aae078");
/* 36 */       String aac008 = jsonObject.getString("aac008");
/* 37 */       String aae017 = jsonObject.getString("aae017");
/* 38 */       Object ret = (new PersonQueryVS()).getInsureCollectInfo(aac001, 
/* 39 */           aae140, aae003beg, aae003end, aae078, aac008, aae017);
/* 40 */       doSuccess(request, "ok", ret);
/* 41 */     } catch (Exception e) {
/* 42 */       doError(request, e);
/*    */     } 
/* 44 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\personquery\GetInsureCollectInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
