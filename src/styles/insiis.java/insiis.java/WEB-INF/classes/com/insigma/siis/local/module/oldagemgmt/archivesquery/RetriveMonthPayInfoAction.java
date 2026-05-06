/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.archivesquery;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.module.oldagemgmt.archivesquery.ArchivesQueryVS;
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
/*    */ public class RetriveMonthPayInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward retriveMonthPayInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 33 */       String start = request.getParameter("start");
/* 34 */       String limit = request.getParameter("limit");
/* 35 */       Long aac001 = new Long(request.getParameter("aac001"));
/* 36 */       Long bgAae002 = Long.valueOf(0L);
/* 37 */       if (request.getParameter("bgAae002") != null && !request.getParameter("bgAae002").equals("")) {
/* 38 */         bgAae002 = new Long(request.getParameter("bgAae002"));
/*    */       }
/* 40 */       Long edAae002 = Long.valueOf(0L);
/* 41 */       if (request.getParameter("edAae002") != null && !request.getParameter("edAae002").equals("")) {
/* 42 */         edAae002 = new Long(request.getParameter("edAae002"));
/*    */       }
/* 44 */       PageQueryData pqd = (new ArchivesQueryVS()).retriveMonthPayInfo(aac001, bgAae002, edAae002, start, limit);
/* 45 */       JSONObject jsonobject = JSONObject.fromObject(pqd);
/* 46 */       response.setContentType("text/plain;charset=GBK");
/* 47 */       PrintWriter printwriter = response.getWriter();
/* 48 */       printwriter.println(jsonobject);
/* 49 */       printwriter.flush();
/* 50 */       printwriter.close();
/* 51 */     } catch (Exception e) {
/* 52 */       System.out.println(e);
/* 53 */       throw new AppException("鍒嗛〉鏌ヨ澶辫触", e);
/*    */     } 
/* 55 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\archivesquery\RetriveMonthPayInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
