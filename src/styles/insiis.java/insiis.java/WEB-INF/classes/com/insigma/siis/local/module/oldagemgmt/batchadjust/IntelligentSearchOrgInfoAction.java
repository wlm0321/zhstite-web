/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.batchadjust;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.util.GlobalNames;
/*    */ import com.insigma.siis.local.module.oldagemgmt.batchadjust.BatchAdjustVS;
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
/*    */ public class IntelligentSearchOrgInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward intelligentSearchOrgInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/*    */       int start, limit;
/* 37 */       String strStart = request.getParameter("start");
/* 38 */       String strLimit = request.getParameter("limit");
/* 39 */       if (strStart == null) {
/* 40 */         start = 0;
/*    */       } else {
/* 42 */         start = Integer.parseInt(strStart);
/*    */       } 
/*    */       
/* 45 */       if (strLimit == null) {
/* 46 */         limit = GlobalNames.PAGE_SIZE;
/*    */       } else {
/* 48 */         limit = Integer.parseInt(strLimit);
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
/*    */ 
/*    */       
/* 63 */       Object ret = (new BatchAdjustVS()).intelligentSearchOrgInfo(
/* 64 */           start, limit);
/* 65 */       JSONObject jsonobject = JSONObject.fromObject(ret);
/* 66 */       response.setContentType("text/plain;charset=GBK");
/* 67 */       PrintWriter printwriter = response.getWriter();
/* 68 */       printwriter.println(jsonobject);
/* 69 */       printwriter.flush();
/* 70 */       printwriter.close();
/* 71 */     } catch (Exception e) {
/* 72 */       doError(request, e);
/*    */     } 
/* 74 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\batchadjust\IntelligentSearchOrgInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
