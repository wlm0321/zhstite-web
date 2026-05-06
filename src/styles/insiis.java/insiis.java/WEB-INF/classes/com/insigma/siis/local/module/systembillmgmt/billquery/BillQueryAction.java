/*    */ package WEB.com.insigma.siis.local.module.systembillmgmt.billquery;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.systembillmgmt.billquery.BillQueryVS;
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
/*    */ public class BillQueryAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward billQuery(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 30 */       String billstyle = request.getParameter("billstyle");
/* 31 */       String xtbeg = request.getParameter("xtbeg");
/* 32 */       String xtend = request.getParameter("xtend");
/* 33 */       String billflag = request.getParameter("billflag");
/* 34 */       String strStart = request.getParameter("start");
/* 35 */       String strLimit = request.getParameter("limit");
/* 36 */       int start = 0;
/* 37 */       int limit = 100;
/*    */       try {
/* 39 */         start = Integer.parseInt(strStart);
/* 40 */         limit = Integer.parseInt(strLimit);
/*    */       }
/* 42 */       catch (NumberFormatException numberFormatException) {}
/*    */ 
/*    */       
/* 45 */       Object ret = (new BillQueryVS()).billQuery(start, limit, billstyle, xtbeg, xtend, billflag);
/* 46 */       JSONObject jsonobject = JSONObject.fromObject(ret);
/* 47 */       response.setContentType("text/plain;charset=GBK");
/* 48 */       PrintWriter printwriter = response.getWriter();
/* 49 */       printwriter.println(jsonobject);
/* 50 */       printwriter.flush();
/* 51 */       printwriter.close();
/* 52 */     } catch (Exception e) {
/* 53 */       doError(request, e);
/*    */     } 
/* 55 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\systembillmgmt\billquery\BillQueryAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
