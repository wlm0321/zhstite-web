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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AdisAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward adiss(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 33 */       String searchText = request.getParameter("query");
/* 34 */       String strStart = request.getParameter("start");
/* 35 */       String strLimit = request.getParameter("limit");
/* 36 */       int start = 0;
/* 37 */       int limit = 10;
/*    */       try {
/* 39 */         start = Integer.parseInt(strStart);
/* 40 */         limit = Integer.parseInt(strLimit);
/*    */       }
/* 42 */       catch (NumberFormatException numberFormatException) {}
/*    */ 
/*    */       
/* 45 */       MedicineSearchCandidateDTO ret = (new DiseaseSearchVS())
/* 46 */         .adis(searchText, start, limit);
/* 47 */       response.setContentType("application/x-www-form-urlencoded;charset=GBK");
/* 48 */       PrintWriter printwriter = response.getWriter();
/* 49 */       String retstr = JSONObject.fromObject(ret).toString();
/* 50 */       printwriter.println(retstr);
/* 51 */       printwriter.flush();
/* 52 */       printwriter.close();
/* 53 */     } catch (Exception e) {
/* 54 */       doError(request, e);
/*    */     } 
/* 56 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\common\search\AdisAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
