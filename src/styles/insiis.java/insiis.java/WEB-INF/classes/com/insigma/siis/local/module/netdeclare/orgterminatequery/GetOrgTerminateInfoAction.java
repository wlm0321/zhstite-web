/*    */ package WEB.com.insigma.siis.local.module.netdeclare.orgterminatequery;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.netdeclare.orgterminatequery.OrgTerminateQueryVS;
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
/*    */ public class GetOrgTerminateInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getOrgTerminateInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsrq = request.getParameter("jsrq");
/* 30 */       String aae036 = request.getParameter("aae036");
/* 31 */       String flag = request.getParameter("flag");
/* 32 */       String strStart = request.getParameter("start");
/* 33 */       String strLimit = request.getParameter("limit");
/* 34 */       int start = 0;
/* 35 */       int limit = 100;
/*    */       try {
/* 37 */         start = Integer.parseInt(strStart);
/* 38 */         limit = Integer.parseInt(strLimit);
/*    */       }
/* 40 */       catch (NumberFormatException numberFormatException) {}
/*    */ 
/*    */       
/* 43 */       Object ret = (new OrgTerminateQueryVS()).getOrgTerminateInfo(jsrq, aae036, flag, start, limit);
/* 44 */       JSONObject jsonobject = JSONObject.fromObject(ret);
/* 45 */       response.setContentType("text/plain;charset=GBK");
/* 46 */       PrintWriter printwriter = response.getWriter();
/* 47 */       printwriter.println(jsonobject);
/* 48 */       printwriter.flush();
/* 49 */       printwriter.close();
/* 50 */     } catch (Exception e) {
/* 51 */       doError(request, e);
/*    */     } 
/* 53 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\orgterminatequery\GetOrgTerminateInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
