/*    */ package WEB.com.insigma.siis.local.module.netdeclare.netdeclarequery;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.netdeclare.netdeclarequery.NetDeclareQueryVS;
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
/*    */ public class GetNetDeclareVerifyInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getNetDeclareVerifyInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 30 */       String aaa121 = request.getParameter("aaa121");
/* 31 */       String aae002beg = request.getParameter("aae002beg");
/* 32 */       String aae002end = request.getParameter("aae002end");
/* 33 */       String orgInfo = request.getParameter("orgInfo");
/* 34 */       String aac003 = request.getParameter("aac003");
/* 35 */       String aae135 = request.getParameter("aae135");
/* 36 */       String strStart = request.getParameter("start");
/* 37 */       String strLimit = request.getParameter("limit");
/* 38 */       int start = 0;
/* 39 */       int limit = 100;
/*    */       try {
/* 41 */         start = Integer.parseInt(strStart);
/* 42 */         limit = Integer.parseInt(strLimit);
/*    */       }
/* 44 */       catch (NumberFormatException numberFormatException) {}
/*    */ 
/*    */       
/* 47 */       Object ret = (new NetDeclareQueryVS()).getNetDeclareVerifyInfo(start, 
/* 48 */           limit, aaa121, aae002beg, aae002end, orgInfo, aac003, aae135);
/* 49 */       JSONObject jsonobject = JSONObject.fromObject(ret);
/* 50 */       response.setContentType("text/plain;charset=GBK");
/* 51 */       PrintWriter printwriter = response.getWriter();
/* 52 */       printwriter.println(jsonobject);
/* 53 */       printwriter.flush();
/* 54 */       printwriter.close();
/* 55 */     } catch (Exception e) {
/* 56 */       doError(request, e);
/*    */     } 
/* 58 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netdeclarequery\GetNetDeclareVerifyInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
