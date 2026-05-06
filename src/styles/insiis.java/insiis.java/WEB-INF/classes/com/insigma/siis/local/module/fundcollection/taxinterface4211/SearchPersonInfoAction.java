/*    */ package WEB.com.insigma.siis.local.module.fundcollection.taxinterface4211;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.util.GlobalNames;
/*    */ import com.insigma.siis.local.module.fundcollection.taxinterface4211.TaxInterface4211VS;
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
/*    */ public class SearchPersonInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward searchPersonInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/*    */       int start, limit;
/* 35 */       String dsqybm = request.getParameter("dsqybm");
/* 36 */       Long aae030 = Long.valueOf(request.getParameter("aae030"));
/* 37 */       Long aae031 = Long.valueOf(request.getParameter("aae031"));
/* 38 */       String strStart = request.getParameter("start");
/* 39 */       String strLimit = request.getParameter("limit");
/* 40 */       if (strStart == null) {
/* 41 */         start = 0;
/*    */       } else {
/* 43 */         start = Integer.parseInt(strStart);
/*    */       } 
/*    */       
/* 46 */       if (strLimit == null) {
/* 47 */         limit = GlobalNames.PAGE_SIZE;
/*    */       } else {
/* 49 */         limit = Integer.parseInt(strLimit);
/*    */       } 
/* 51 */       Object ret = (new TaxInterface4211VS()).searchPersonInfo(dsqybm, aae030, aae031, start, limit);
/* 52 */       JSONObject jsonobject = JSONObject.fromObject(ret);
/* 53 */       response.setContentType("text/plain;charset=GBK");
/* 54 */       PrintWriter printwriter = response.getWriter();
/* 55 */       printwriter.println(jsonobject);
/* 56 */       printwriter.flush();
/* 57 */       printwriter.close();
/* 58 */     } catch (Exception e) {
/* 59 */       doError(request, e);
/*    */     } 
/* 61 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\taxinterface4211\SearchPersonInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
