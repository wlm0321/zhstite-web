/*    */ package WEB.com.insigma.siis.local.module.fundcollection.paymentwagedeclare;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.fundcollection.paymentwagedeclare.PaymentWageDeclareVS;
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
/*    */ public class GetOrgPaymentWageDeclareInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getOrgPaymentWageDeclareInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 29 */     String searchText = request.getParameter("aaz001");
/* 30 */     Long aaz001 = null;
/* 31 */     if (searchText != null && !searchText.equalsIgnoreCase("")) {
/* 32 */       aaz001 = Long.valueOf(searchText);
/*    */     }
/* 34 */     String strStart = request.getParameter("start");
/* 35 */     String strLimit = request.getParameter("limit");
/* 36 */     int start = 0;
/* 37 */     int limit = 100;
/*    */     try {
/* 39 */       start = Integer.parseInt(strStart);
/* 40 */       limit = Integer.parseInt(strLimit);
/*    */     }
/* 42 */     catch (NumberFormatException numberFormatException) {}
/*    */     
/* 44 */     Object ret = (new PaymentWageDeclareVS()).getOrgPaymentWageDeclareInfo(aaz001, start, limit);
/* 45 */     JSONObject jsonobject = JSONObject.fromObject(ret);
/* 46 */     response.setContentType("text/plain;charset=GBK");
/* 47 */     PrintWriter printwriter = response.getWriter();
/* 48 */     printwriter.println(jsonobject);
/* 49 */     printwriter.flush();
/* 50 */     printwriter.close();
/* 51 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\paymentwagedeclare\GetOrgPaymentWageDeclareInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
