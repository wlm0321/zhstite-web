/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.medfeereimburse;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineSearchCandidateDTO;
/*    */ import com.insigma.siis.local.module.injurymgmt.medfeereimburse.MedFeeReimburseVS;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SearchMedicineAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward searchMedicine(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 36 */       String searchText = request.getParameter("query");
/* 37 */       String strStart = request.getParameter("start");
/* 38 */       String strLimit = request.getParameter("limit");
/* 39 */       int start = 0;
/* 40 */       int limit = 10;
/*    */       try {
/* 42 */         start = Integer.parseInt(strStart);
/* 43 */         limit = Integer.parseInt(strLimit);
/*    */       }
/* 45 */       catch (NumberFormatException numberFormatException) {}
/*    */ 
/*    */       
/* 48 */       MedicineSearchCandidateDTO ret = (new MedFeeReimburseVS())
/* 49 */         .searchMedicine(searchText, start, limit);
/* 50 */       response.setContentType("application/x-www-form-urlencoded;charset=GBK");
/* 51 */       PrintWriter printwriter = response.getWriter();
/* 52 */       String retstr = JSONObject.fromObject(ret).toString();
/* 53 */       printwriter.println(retstr);
/* 54 */       printwriter.flush();
/* 55 */       printwriter.close();
/* 56 */     } catch (Exception e) {
/* 57 */       doError(request, e);
/*    */     } 
/* 59 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\medfeereimburse\SearchMedicineAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
