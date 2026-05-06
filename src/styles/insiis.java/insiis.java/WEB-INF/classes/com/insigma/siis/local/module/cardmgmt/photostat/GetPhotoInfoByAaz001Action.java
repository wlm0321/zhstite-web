/*    */ package WEB.com.insigma.siis.local.module.cardmgmt.photostat;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.cardmgmt.photostat.PhotoStatVS;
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
/*    */ public class GetPhotoInfoByAaz001Action
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getPhotoInfoByAaz001(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 27 */       String searchText = request.getParameter("searchText");
/* 28 */       String orgid = request.getParameter("aaz001");
/* 29 */       Long aaz001 = null;
/* 30 */       if (orgid != null && !orgid.equalsIgnoreCase("")) {
/* 31 */         aaz001 = Long.valueOf(orgid);
/*    */       }
/* 33 */       String aab019 = request.getParameter("aab019");
/* 34 */       String aaz001_beg = request.getParameter("aaz001_beg");
/* 35 */       String aaz001_end = request.getParameter("aaz001_end");
/*    */       
/* 37 */       String strStart = request.getParameter("start");
/* 38 */       String strLimit = request.getParameter("limit");
/* 39 */       int start = 0;
/* 40 */       int limit = 500;
/*    */       try {
/* 42 */         start = Integer.parseInt(strStart);
/* 43 */         limit = Integer.parseInt(strLimit);
/*    */       }
/* 45 */       catch (NumberFormatException numberFormatException) {}
/*    */ 
/*    */       
/* 48 */       Object ret = (new PhotoStatVS()).getPhotoInfoByAaz001(searchText, aaz001, aab019, 
/* 49 */           aaz001_beg, aaz001_end, start, limit);
/* 50 */       JSONObject jsonobject = JSONObject.fromObject(ret);
/* 51 */       response.setContentType("text/plain;charset=GBK");
/* 52 */       PrintWriter printwriter = response.getWriter();
/* 53 */       printwriter.println(jsonobject);
/* 54 */       printwriter.flush();
/* 55 */       printwriter.close();
/* 56 */     } catch (Exception e) {
/* 57 */       doError(request, e);
/*    */     } 
/* 59 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cardmgmt\photostat\GetPhotoInfoByAaz001Action.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
