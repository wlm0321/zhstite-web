/*    */ package WEB.com.insigma.siis.local.module.cardmgmt.batchcardchange;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.cardmgmt.batchcardchange.BatchCardChangeVS;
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
/*    */ public class GetNewCardInfoByAaz001Action
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getNewCardInfoByAaz001(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 28 */       Long aaz001 = Long.valueOf(request.getParameter("aaz001"));
/* 29 */       String strStart = request.getParameter("start");
/* 30 */       String strLimit = request.getParameter("limit");
/* 31 */       int start = 0;
/* 32 */       int limit = 50;
/*    */       try {
/* 34 */         start = Integer.parseInt(strStart);
/* 35 */         limit = Integer.parseInt(strLimit);
/*    */       }
/* 37 */       catch (NumberFormatException numberFormatException) {}
/*    */ 
/*    */       
/* 40 */       Object ret = (new BatchCardChangeVS()).getNewCardInfoByAaz001(aaz001, start, limit);
/* 41 */       JSONObject jsonobject = JSONObject.fromObject(ret);
/* 42 */       response.setContentType("text/plain;charset=GBK");
/* 43 */       PrintWriter printwriter = response.getWriter();
/* 44 */       printwriter.println(jsonobject);
/* 45 */       printwriter.flush();
/* 46 */       printwriter.close();
/* 47 */     } catch (Exception e) {
/* 48 */       doError(request, e);
/*    */     } 
/* 50 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cardmgmt\batchcardchange\GetNewCardInfoByAaz001Action.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
