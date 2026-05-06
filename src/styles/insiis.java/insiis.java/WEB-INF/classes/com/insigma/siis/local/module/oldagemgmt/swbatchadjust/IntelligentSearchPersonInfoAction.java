/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.swbatchadjust;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.util.GlobalNames;
/*    */ import com.insigma.siis.local.module.oldagemgmt.swbatchadjust.SWBatchAdjustVS;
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
/*    */ public class IntelligentSearchPersonInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward intelligentSearchPersonInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/*    */       int start, limit;
/* 34 */       String eae003 = request.getParameter("eae003");
/* 35 */       String searchText = request.getParameter("searchText");
/* 36 */       String strStart = request.getParameter("start");
/* 37 */       String strLimit = request.getParameter("limit");
/* 38 */       if (strStart == null) {
/* 39 */         start = 0;
/*    */       } else {
/* 41 */         start = Integer.parseInt(strStart);
/*    */       } 
/*    */       
/* 44 */       if (strLimit == null) {
/* 45 */         limit = GlobalNames.PAGE_SIZE;
/*    */       } else {
/* 47 */         limit = Integer.parseInt(strLimit);
/*    */       } 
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
/* 60 */       Object ret = (new SWBatchAdjustVS()).intelligentSearchPersonInfo(
/* 61 */           eae003, searchText, start, limit);
/* 62 */       JSONObject jsonobject = JSONObject.fromObject(ret);
/* 63 */       response.setContentType("text/plain;charset=GBK");
/* 64 */       PrintWriter printwriter = response.getWriter();
/* 65 */       printwriter.println(jsonobject);
/* 66 */       printwriter.flush();
/* 67 */       printwriter.close();
/* 68 */     } catch (Exception e) {
/* 69 */       doError(request, e);
/*    */     } 
/* 71 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\swbatchadjust\IntelligentSearchPersonInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
