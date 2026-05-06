/*    */ package WEB.com.insigma.siis.local.module.civilcheckmgmt.queryfinishinfo;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.util.GlobalNames;
/*    */ import com.insigma.siis.local.module.civilcheckmgmt.queryfinishinfo.QueryFinishInfoVS;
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
/*    */ public class QuerybusinessAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward querybusiness(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/*    */       int start, limit;
/* 36 */       String strStart = request.getParameter("start");
/* 37 */       String strLimit = request.getParameter("limit");
/* 38 */       String sqlStr = request.getParameter("sqlStr");
/* 39 */       if (strStart == null) {
/* 40 */         start = 0;
/*    */       } else {
/* 42 */         start = Integer.parseInt(strStart);
/*    */       } 
/* 44 */       if (strLimit == null) {
/* 45 */         limit = GlobalNames.PAGE_SIZE;
/*    */       } else {
/* 47 */         limit = Integer.parseInt(strLimit);
/*    */       } 
/* 49 */       Object ret = (new QueryFinishInfoVS()).querybusiness(start, limit, sqlStr);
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


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilcheckmgmt\queryfinishinfo\QuerybusinessAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
