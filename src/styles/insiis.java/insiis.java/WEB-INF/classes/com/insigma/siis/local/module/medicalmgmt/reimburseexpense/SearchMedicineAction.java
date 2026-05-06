/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.reimburseexpense;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineSearchCandidateDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.reimburseexpense.ReiExpVS;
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
/*    */ public class SearchMedicineAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward searchMedicine(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 25 */       String searchText = request.getParameter("query");
/* 26 */       String strStart = request.getParameter("start");
/* 27 */       String strLimit = request.getParameter("limit");
/* 28 */       int start = 0;
/* 29 */       int limit = 5;
/*    */       try {
/* 31 */         start = Integer.parseInt(strStart);
/* 32 */         limit = Integer.parseInt(strLimit);
/*    */       }
/* 34 */       catch (NumberFormatException numberFormatException) {}
/*    */ 
/*    */       
/* 37 */       MedicineSearchCandidateDTO ret = (new ReiExpVS())
/* 38 */         .searchMedicine(searchText, start, limit);
/* 39 */       response.setContentType("application/x-www-form-urlencoded;charset=GBK");
/* 40 */       PrintWriter printwriter = response.getWriter();
/* 41 */       String retstr = JSONObject.fromObject(ret).toString();
/* 42 */       printwriter.println(retstr);
/* 43 */       printwriter.flush();
/* 44 */       printwriter.close();
/* 45 */     } catch (Exception e) {
/* 46 */       doError(request, e);
/*    */     } 
/* 48 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\reimburseexpense\SearchMedicineAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
