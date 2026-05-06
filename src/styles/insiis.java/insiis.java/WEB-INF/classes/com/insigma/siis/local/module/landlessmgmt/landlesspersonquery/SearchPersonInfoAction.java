/*    */ package WEB.com.insigma.siis.local.module.landlessmgmt.landlesspersonquery;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.util.GlobalNames;
/*    */ import com.insigma.siis.local.module.landlessmgmt.landlesspersonquery.LandlessPersonQueryVS;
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
/*    */ public class SearchPersonInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward searchPersonInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/*    */       int start, limit;
/* 36 */       Long aaz001 = null;
/* 37 */       if (request.getParameter("aaz001") != null && !request.getParameter("aaz001").equals("")) {
/* 38 */         aaz001 = new Long(request.getParameter("aaz001"));
/*    */       }
/*    */       
/* 41 */       String ryzt = request.getParameter("ryzt");
/* 42 */       String aae140 = request.getParameter("aae140");
/* 43 */       String check = request.getParameter("check");
/* 44 */       String strStart = request.getParameter("start");
/* 45 */       String strLimit = request.getParameter("limit");
/* 46 */       if (strStart == null) {
/* 47 */         start = 0;
/*    */       } else {
/* 49 */         start = Integer.parseInt(strStart);
/*    */       } 
/*    */       
/* 52 */       if (strLimit == null) {
/* 53 */         limit = GlobalNames.PAGE_SIZE;
/*    */       } else {
/* 55 */         limit = Integer.parseInt(strLimit);
/*    */       } 
/* 57 */       Object ret = (new LandlessPersonQueryVS()).searchPersonInfo(aaz001, 
/* 58 */           ryzt, aae140, check, start, limit);
/* 59 */       JSONObject jsonobject = JSONObject.fromObject(ret);
/* 60 */       response.setContentType("text/plain;charset=GBK");
/* 61 */       PrintWriter printwriter = response.getWriter();
/* 62 */       printwriter.println(jsonobject);
/* 63 */       printwriter.flush();
/* 64 */       printwriter.close();
/* 65 */     } catch (Exception e) {
/* 66 */       doError(request, e);
/*    */     } 
/* 68 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\landlesspersonquery\SearchPersonInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
