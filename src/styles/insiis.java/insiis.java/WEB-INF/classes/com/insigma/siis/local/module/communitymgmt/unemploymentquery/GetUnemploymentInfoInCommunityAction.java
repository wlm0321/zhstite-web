/*    */ package WEB.com.insigma.siis.local.module.communitymgmt.unemploymentquery;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.communitymgmt.unemploymentquery.UnemploymentQueryVS;
/*    */ import java.io.PrintWriter;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import net.sf.json.JSONObject;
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
/*    */ public class GetUnemploymentInfoInCommunityAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getUnemploymentInfoInCommunity(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 31 */       String strStart = request.getParameter("start");
/* 32 */       String strLimit = request.getParameter("limit");
/* 33 */       int start = 0;
/* 34 */       int limit = 50;
/*    */       try {
/* 36 */         start = Integer.parseInt(strStart);
/* 37 */         limit = Integer.parseInt(strLimit);
/*    */       }
/* 39 */       catch (NumberFormatException numberFormatException) {}
/*    */ 
/*    */       
/* 42 */       String eaz076 = request.getParameter("eaz076");
/* 43 */       Object ret = (new UnemploymentQueryVS()).getUnemploymentInfoInCommunity(eaz076, start, limit);
/* 44 */       JSONObject jsonobject = JSONObject.fromObject(ret);
/* 45 */       response.setContentType("text/plain;charset=GBK");
/* 46 */       PrintWriter printwriter = response.getWriter();
/* 47 */       printwriter.println(jsonobject);
/* 48 */       printwriter.flush();
/* 49 */       printwriter.close();
/* 50 */     } catch (Exception e) {
/* 51 */       doError(request, e);
/*    */     } 
/* 53 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\communitymgm\\unemploymentquery\GetUnemploymentInfoInCommunityAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
