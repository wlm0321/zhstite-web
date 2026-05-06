/*    */ package WEB.com.insigma.siis.local.module.dependantmgmt.archivesquery;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.module.dependantmgmt.archivesquery.ArchivesQueryVS;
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
/*    */ public class RetrieveHisPayInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward retrieveHisPayInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 34 */       String start = request.getParameter("start");
/* 35 */       String limit = request.getParameter("limit");
/* 36 */       Long aac001 = new Long(request.getParameter("aac001"));
/* 37 */       PageQueryData pqd = (new ArchivesQueryVS()).retrieveHisPayInfo(aac001, start, limit);
/* 38 */       JSONObject jsonobject = JSONObject.fromObject(pqd);
/* 39 */       response.setContentType("text/plain;charset=GBK");
/* 40 */       PrintWriter printwriter = response.getWriter();
/* 41 */       printwriter.println(jsonobject);
/* 42 */       printwriter.flush();
/* 43 */       printwriter.close();
/* 44 */     } catch (Exception e) {
/* 45 */       System.out.println(e);
/* 46 */       throw new AppException("鍒嗛〉鏌ヨ澶辫触", e);
/*    */     } 
/* 48 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\dependantmgmt\archivesquery\RetrieveHisPayInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
