/*    */ package WEB.com.insigma.siis.local.module.undergraduatemgmt.undergraduatebatchback;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.util.GlobalNames;
/*    */ import com.insigma.siis.local.module.undergraduatemgmt.undergraduatebatchback.UndergraduateBatchBackVS;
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
/*    */ public class SearchPersonInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward searchPersonInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/*    */       int start, limit;
/* 32 */       Long aae001 = new Long(request.getParameter("aae001"));
/* 33 */       String eac116 = request.getParameter("eac116");
/* 34 */       String strStart = request.getParameter("start");
/* 35 */       String strLimit = request.getParameter("limit");
/* 36 */       if (strStart == null) {
/* 37 */         start = 0;
/*    */       } else {
/* 39 */         start = Integer.parseInt(strStart);
/*    */       } 
/*    */       
/* 42 */       if (strLimit == null) {
/* 43 */         limit = GlobalNames.PAGE_SIZE;
/*    */       } else {
/* 45 */         limit = Integer.parseInt(strLimit);
/*    */       } 
/*    */       
/* 48 */       Object ret = (new UndergraduateBatchBackVS()).searchPersonInfo(
/* 49 */           aae001, eac116, start, limit);
/* 50 */       JSONObject jsonobject = JSONObject.fromObject(ret);
/* 51 */       response.setContentType("text/plain;charset=GBK");
/* 52 */       PrintWriter printwriter = response.getWriter();
/* 53 */       printwriter.println(jsonobject);
/* 54 */       printwriter.flush();
/* 55 */       printwriter.close();
/* 56 */     } catch (Exception e) {
/* 57 */       doError(request, e);
/*    */     } 
/* 59 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\undergraduatemgm\\undergraduatebatchback\SearchPersonInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
