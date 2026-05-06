/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.changhaiyiyuanmulupipei;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineSearchCandidateDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.changhaiyiyuanmulupipei.ChangHaiYiYuanMuLuPiPeiVS;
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
/*    */ public class SearchMedicineAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward searchMedicine(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 31 */       String searchText = request.getParameter("query");
/* 32 */       String strStart = request.getParameter("start");
/* 33 */       String strLimit = request.getParameter("limit");
/* 34 */       int start = 0;
/* 35 */       int limit = 5;
/*    */       try {
/* 37 */         start = Integer.parseInt(strStart);
/* 38 */         limit = Integer.parseInt(strLimit);
/*    */       }
/* 40 */       catch (NumberFormatException numberFormatException) {}
/*    */ 
/*    */       
/* 43 */       MedicineSearchCandidateDTO ret = (new ChangHaiYiYuanMuLuPiPeiVS())
/* 44 */         .searchMedicine(searchText, start, limit);
/* 45 */       response.setContentType("application/x-www-form-urlencoded;charset=GBK");
/* 46 */       PrintWriter printwriter = response.getWriter();
/* 47 */       String retstr = JSONObject.fromObject(ret).toString();
/* 48 */       printwriter.println(retstr);
/* 49 */       printwriter.flush();
/* 50 */       printwriter.close();
/*    */     
/*    */     }
/* 53 */     catch (Exception e) {
/* 54 */       doError(request, e);
/*    */     } 
/* 56 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\changhaiyiyuanmulupipei\SearchMedicineAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
