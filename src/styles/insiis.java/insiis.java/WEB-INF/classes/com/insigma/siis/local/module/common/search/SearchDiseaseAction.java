/*    */ package WEB.com.insigma.siis.local.module.common.search;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineSearchCandidateDTO;
/*    */ import com.insigma.siis.local.module.common.search.DiseaseSearchVS;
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
/*    */ public class SearchDiseaseAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward searchDisease(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 24 */       String searchText = request.getParameter("query");
/* 25 */       String strStart = request.getParameter("start");
/* 26 */       String strLimit = request.getParameter("limit");
/* 27 */       int start = 0;
/* 28 */       int limit = 10;
/*    */       try {
/* 30 */         start = Integer.parseInt(strStart);
/* 31 */         limit = Integer.parseInt(strLimit);
/*    */       }
/* 33 */       catch (NumberFormatException numberFormatException) {}
/*    */ 
/*    */       
/* 36 */       MedicineSearchCandidateDTO ret = (new DiseaseSearchVS())
/* 37 */         .searchDisease(searchText, start, limit);
/* 38 */       response.setContentType("application/x-www-form-urlencoded;charset=GBK");
/* 39 */       PrintWriter printwriter = response.getWriter();
/* 40 */       String retstr = JSONObject.fromObject(ret).toString();
/* 41 */       printwriter.println(retstr);
/* 42 */       printwriter.flush();
/* 43 */       printwriter.close();
/* 44 */     } catch (Exception e) {
/* 45 */       doError(request, e);
/*    */     } 
/* 47 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\common\search\SearchDiseaseAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
