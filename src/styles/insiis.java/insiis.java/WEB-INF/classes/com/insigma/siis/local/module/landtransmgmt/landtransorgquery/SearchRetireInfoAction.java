/*    */ package WEB.com.insigma.siis.local.module.landtransmgmt.landtransorgquery;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.util.GlobalNames;
/*    */ import com.insigma.siis.local.module.landtransmgmt.landtransorgquery.LandtransOrgQueryVS;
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
/*    */ public class SearchRetireInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward searchRetireInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/*    */       int start, limit;
/* 36 */       Long aaz001 = null;
/* 37 */       if (request.getParameter("aaz001") != null && !request.getParameter("aaz001").equals("")) {
/* 38 */         aaz001 = new Long(request.getParameter("aaz001"));
/*    */       }
/* 40 */       String aae140 = request.getParameter("aae140");
/* 41 */       String strStart = request.getParameter("start");
/* 42 */       String strLimit = request.getParameter("limit");
/* 43 */       if (strStart == null) {
/* 44 */         start = 0;
/*    */       } else {
/* 46 */         start = Integer.parseInt(strStart);
/*    */       } 
/*    */       
/* 49 */       if (strLimit == null) {
/* 50 */         limit = GlobalNames.PAGE_SIZE;
/*    */       } else {
/* 52 */         limit = Integer.parseInt(strLimit);
/*    */       } 
/* 54 */       Object ret = (new LandtransOrgQueryVS()).searchRetireInfo(aaz001, 
/* 55 */           aae140, start, limit);
/* 56 */       JSONObject jsonobject = JSONObject.fromObject(ret);
/* 57 */       response.setContentType("text/plain;charset=GBK");
/* 58 */       PrintWriter printwriter = response.getWriter();
/* 59 */       printwriter.println(jsonobject);
/* 60 */       printwriter.flush();
/* 61 */       printwriter.close();
/* 62 */     } catch (Exception e) {
/* 63 */       doError(request, e);
/*    */     } 
/* 65 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landtransmgmt\landtransorgquery\SearchRetireInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
