/*    */ package WEB.com.insigma.siis.local.module.landlessmgmt.paperprint;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.util.GlobalNames;
/*    */ import com.insigma.siis.local.module.landlessmgmt.paperprint.PaperPrintVS;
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
/* 36 */       Long aaz001 = new Long(request.getParameter("aaz001"));
/* 37 */       Long aac001 = new Long(request.getParameter("aac001"));
/* 38 */       String aae140 = request.getParameter("aae140");
/* 39 */       String strStart = request.getParameter("start");
/* 40 */       String strLimit = request.getParameter("limit");
/* 41 */       if (strStart == null) {
/* 42 */         start = 0;
/*    */       } else {
/* 44 */         start = Integer.parseInt(strStart);
/*    */       } 
/*    */       
/* 47 */       if (strLimit == null) {
/* 48 */         limit = GlobalNames.PAGE_SIZE;
/*    */       } else {
/* 50 */         limit = Integer.parseInt(strLimit);
/*    */       } 
/* 52 */       Object ret = (new PaperPrintVS()).searchPersonInfo(aaz001, 
/* 53 */           aac001, aae140, start, limit);
/* 54 */       JSONObject jsonobject = JSONObject.fromObject(ret);
/* 55 */       response.setContentType("text/plain;charset=GBK");
/* 56 */       PrintWriter printwriter = response.getWriter();
/* 57 */       printwriter.println(jsonobject);
/* 58 */       printwriter.flush();
/* 59 */       printwriter.close();
/* 60 */     } catch (Exception e) {
/* 61 */       doError(request, e);
/*    */     } 
/* 63 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\paperprint\SearchPersonInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
