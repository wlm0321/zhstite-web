/*    */ package WEB.com.insigma.siis.local.module.organizationmgmt.common;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.organizationmgmt.common.OrgIntelligentSearchVS;
/*    */ import java.io.PrintWriter;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import net.sf.json.JSONObject;
/*    */ import org.apache.struts.action.ActionForm;
/*    */ import org.apache.struts.action.ActionForward;
/*    */ import org.apache.struts.action.ActionMapping;
/*    */ 
/*    */ 
/*    */ public class OrgIntelligentSearchAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward searchOrg(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 19 */       String searchText = request.getParameter("searchText");
/*    */       
/* 21 */       String strStart = request.getParameter("start");
/* 22 */       String strLimit = request.getParameter("limit");
/* 23 */       int start = 0;
/* 24 */       int limit = 10;
/*    */       try {
/* 26 */         start = Integer.parseInt(strStart);
/* 27 */         limit = Integer.parseInt(strLimit);
/*    */       }
/* 29 */       catch (NumberFormatException numberFormatException) {}
/*    */ 
/*    */       
/* 32 */       Object ret = (new OrgIntelligentSearchVS()).intelligentSearchOrgInfo(searchText, start, limit);
/* 33 */       JSONObject jsonobject = JSONObject.fromObject(ret);
/* 34 */       response.setContentType("text/plain;charset=GBK");
/* 35 */       PrintWriter printwriter = response.getWriter();
/* 36 */       printwriter.println(jsonobject);
/* 37 */       printwriter.flush();
/* 38 */       printwriter.close();
/* 39 */     } catch (Exception e) {
/* 40 */       doError(request, e);
/*    */     } 
/* 42 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\common\OrgIntelligentSearchAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
