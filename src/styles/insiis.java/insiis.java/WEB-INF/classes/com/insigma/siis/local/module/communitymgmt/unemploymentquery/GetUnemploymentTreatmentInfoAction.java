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
/*    */ 
/*    */ public class GetUnemploymentTreatmentInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getUnemploymentTreatmentInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 32 */       String strStart = request.getParameter("start");
/* 33 */       String strLimit = request.getParameter("limit");
/* 34 */       int start = 0;
/* 35 */       int limit = 50;
/*    */       try {
/* 37 */         start = Integer.parseInt(strStart);
/* 38 */         limit = Integer.parseInt(strLimit);
/*    */       }
/* 40 */       catch (NumberFormatException numberFormatException) {}
/*    */ 
/*    */       
/* 43 */       Long aac001 = Long.valueOf(request.getParameter("aac001"));
/* 44 */       Object ret = (new UnemploymentQueryVS()).getUnemploymentTreatmentInfo(aac001, start, limit);
/* 45 */       JSONObject jsonobject = JSONObject.fromObject(ret);
/* 46 */       response.setContentType("text/plain;charset=GBK");
/* 47 */       PrintWriter printwriter = response.getWriter();
/* 48 */       printwriter.println(jsonobject);
/* 49 */       printwriter.flush();
/* 50 */       printwriter.close();
/* 51 */     } catch (Exception e) {
/* 52 */       doError(request, e);
/*    */     } 
/* 54 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\communitymgm\\unemploymentquery\GetUnemploymentTreatmentInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
