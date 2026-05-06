/*    */ package WEB.com.insigma.siis.local.module.organizationmgmt.archivequery;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.organizationmgmt.archivequery.ArchiveQueryVS;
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
/*    */ 
/*    */ 
/*    */ public class GetPersonInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getPersonInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 37 */       String tablename = request.getParameter("tablename");
/* 38 */       String aae140 = request.getParameter("aae140");
/* 39 */       Long aaz001 = new Long(request.getParameter("aaz001"));
/* 40 */       String ezd001 = request.getParameter("ezd001");
/* 41 */       String aac031 = request.getParameter("aac031");
/* 42 */       String strStart = request.getParameter("start");
/* 43 */       String strLimit = request.getParameter("limit");
/* 44 */       int start = 0;
/* 45 */       int limit = 50;
/*    */       try {
/* 47 */         start = Integer.parseInt(strStart);
/* 48 */         limit = Integer.parseInt(strLimit);
/*    */       }
/* 50 */       catch (NumberFormatException numberFormatException) {}
/*    */ 
/*    */ 
/*    */       
/* 54 */       Object ret = (new ArchiveQueryVS()).getPersonInfo(tablename, aae140, 
/* 55 */           aaz001, ezd001, aac031, start, limit);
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


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\archivequery\GetPersonInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
