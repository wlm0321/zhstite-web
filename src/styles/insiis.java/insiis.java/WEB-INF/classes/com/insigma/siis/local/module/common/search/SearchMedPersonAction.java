/*    */ package WEB.com.insigma.siis.local.module.common.search;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.business.common.search.PersonSearchCandidateDTO;
/*    */ import com.insigma.siis.local.module.common.search.IntelligentMedSearchVS;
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
/*    */ public class SearchMedPersonAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward searchPerson(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 27 */       String searchText = request.getParameter("query");
/* 28 */       String strStart = request.getParameter("start");
/* 29 */       String strLimit = request.getParameter("limit");
/* 30 */       int start = 0;
/* 31 */       int limit = 10;
/*    */       try {
/* 33 */         start = Integer.parseInt(strStart);
/* 34 */         limit = Integer.parseInt(strLimit);
/*    */       }
/* 36 */       catch (NumberFormatException numberFormatException) {}
/*    */ 
/*    */       
/* 39 */       PersonSearchCandidateDTO ret = (new IntelligentMedSearchVS())
/* 40 */         .searchPerson(searchText, start, limit);
/* 41 */       response.setContentType("application/x-www-form-urlencoded;charset=GBK");
/* 42 */       PrintWriter printwriter = response.getWriter();
/* 43 */       String retstr = JSONObject.fromObject(ret).toString();
/* 44 */       printwriter.println(retstr);
/* 45 */       printwriter.flush();
/* 46 */       printwriter.close();
/* 47 */     } catch (Exception e) {
/* 48 */       doError(request, e);
/*    */     } 
/* 50 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\common\search\SearchMedPersonAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
