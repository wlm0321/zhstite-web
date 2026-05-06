/*    */ package WEB.com.insigma.siis.local.module.fundcollection.paymentwagequery;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.fundcollection.paymentwagequery.PaymentWageQueryVS;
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
/*    */ public class GetOrgPaymentWageParaInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getOrgPaymentWageParaInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 27 */       String searchText = request.getParameter("aaz001");
/* 28 */       Long aaz001 = null;
/* 29 */       if (searchText != null && !searchText.equalsIgnoreCase("")) {
/* 30 */         aaz001 = Long.valueOf(searchText);
/*    */       }
/* 32 */       String strStart = request.getParameter("start");
/* 33 */       String strLimit = request.getParameter("limit");
/* 34 */       int start = 0;
/* 35 */       int limit = 50;
/*    */       try {
/* 37 */         start = Integer.parseInt(strStart);
/* 38 */         limit = Integer.parseInt(strLimit);
/*    */       }
/* 40 */       catch (NumberFormatException numberFormatException) {}
/*    */       
/* 42 */       Object ret = (new PaymentWageQueryVS()).getOrgPaymentWageParaInfo(aaz001, start, limit);
/* 43 */       JSONObject jsonobject = JSONObject.fromObject(ret);
/* 44 */       response.setContentType("text/plain;charset=GBK");
/* 45 */       PrintWriter printwriter = response.getWriter();
/* 46 */       printwriter.println(jsonobject);
/* 47 */       printwriter.flush();
/* 48 */       printwriter.close();
/* 49 */     } catch (Exception e) {
/* 50 */       doError(request, e);
/*    */     } 
/* 52 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\paymentwagequery\GetOrgPaymentWageParaInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
