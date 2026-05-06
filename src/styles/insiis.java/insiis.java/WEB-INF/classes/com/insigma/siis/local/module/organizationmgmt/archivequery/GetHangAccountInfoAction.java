/*    */ package WEB.com.insigma.siis.local.module.organizationmgmt.archivequery;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.organizationmgmt.archivequery.ArchiveQueryVS;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class GetHangAccountInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getHangAccountInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 33 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 34 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 35 */       Long aaz001 = new Long(jsonObject.getLong("aaz001"));
/* 36 */       String aae140 = null;
/* 37 */       Long aae030 = null;
/* 38 */       Long aae031 = null;
/* 39 */       String aab051 = null;
/* 40 */       if (jsonObject.containsKey("aae140"))
/* 41 */         aae140 = jsonObject.getString("aae140"); 
/* 42 */       if (jsonObject.containsKey("aae030"))
/* 43 */         aae030 = new Long(jsonObject.getLong("aae030")); 
/* 44 */       if (jsonObject.containsKey("aae031"))
/* 45 */         aae031 = new Long(jsonObject.getLong("aae031")); 
/* 46 */       if (jsonObject.containsKey("aab051"))
/* 47 */         aab051 = jsonObject.getString("aab051"); 
/* 48 */       Object ret = (new ArchiveQueryVS()).getHangAccountInfo(aaz001, 
/* 49 */           aae140, aae030, aae031, aab051);
/* 50 */       doSuccess(request, "ok", ret);
/* 51 */     } catch (Exception e) {
/* 52 */       doError(request, e);
/*    */     } 
/* 54 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\archivequery\GetHangAccountInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
