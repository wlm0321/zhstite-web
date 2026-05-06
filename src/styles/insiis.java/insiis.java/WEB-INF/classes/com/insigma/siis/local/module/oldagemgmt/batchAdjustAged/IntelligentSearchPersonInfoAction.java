/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.batchAdjustAged;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.util.GlobalNames;
/*    */ import com.insigma.siis.local.module.oldagemgmt.batchAdjustAged.BatchAdjustAgedVS;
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
/*    */ public class IntelligentSearchPersonInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward intelligentSearchPersonInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/*    */       int start, limit;
/* 26 */       String eae003 = request.getParameter("eae003");
/* 27 */       String eae029 = request.getParameter("eae029");
/* 28 */       String aae041 = request.getParameter("aae041");
/* 29 */       String aae042 = request.getParameter("aae042");
/* 30 */       String strStart = request.getParameter("start");
/* 31 */       String strLimit = request.getParameter("limit");
/* 32 */       if (strStart == null) {
/* 33 */         start = 0;
/*    */       } else {
/* 35 */         start = Integer.parseInt(strStart);
/*    */       } 
/*    */       
/* 38 */       if (strLimit == null) {
/* 39 */         limit = GlobalNames.PAGE_SIZE;
/*    */       } else {
/* 41 */         limit = Integer.parseInt(strLimit);
/*    */       } 
/* 43 */       Object ret = (new BatchAdjustAgedVS()).intelligentSearchPersonInfo(
/* 44 */           eae003, eae029, aae041, aae042, start, limit);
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


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\batchAdjustAged\IntelligentSearchPersonInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
