/*    */ package WEB.com.insigma.siis.local.module.suburbiamgmt.financesendforresidentinsur;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.util.GlobalNames;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.financesendforresidentinsur.FinanceSendForResidentInsurVS;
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
/*    */ public class QuerySendInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward querySendInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/*    */       int start, limit;
/* 35 */       Long begin = new Long(request.getParameter("begin"));
/* 36 */       Long end = new Long(request.getParameter("end"));
/* 37 */       String selectValue = request.getParameter("selectValue");
/* 38 */       int flag = (new Integer(request.getParameter("flag").toString())).intValue();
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
/*    */       
/* 53 */       Object ret = (new FinanceSendForResidentInsurVS()).querySendInfo(
/* 54 */           begin, end, selectValue, flag, start, limit);
/* 55 */       JSONObject jsonobject = JSONObject.fromObject(ret);
/* 56 */       response.setContentType("text/plain;charset=GBK");
/* 57 */       PrintWriter printwriter = response.getWriter();
/* 58 */       printwriter.println(jsonobject);
/* 59 */       printwriter.flush();
/* 60 */       printwriter.close();
/* 61 */     } catch (Exception e) {
/* 62 */       doError(request, e);
/*    */     } 
/* 64 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\financesendforresidentinsur\QuerySendInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
