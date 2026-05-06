/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.hzylsinglefundcalcspecial;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.util.GlobalNames;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.hzylsinglefundcalc.HZYLSingleFundCalcVS;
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
/*    */ public class SearchPersonInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward searchPersonInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/*    */       int start, limit;
/* 36 */       Long aac001 = new Long(request.getParameter("aac001"));
/* 37 */       String nd = request.getParameter("nd");
/* 38 */       String strStart = request.getParameter("start");
/* 39 */       String strLimit = request.getParameter("limit");
/* 40 */       if (strStart == null) {
/* 41 */         start = 0;
/*    */       } else {
/* 43 */         start = Integer.parseInt(strStart);
/*    */       } 
/*    */       
/* 46 */       if (strLimit == null) {
/* 47 */         limit = GlobalNames.PAGE_SIZE;
/*    */       } else {
/* 49 */         limit = Integer.parseInt(strLimit);
/*    */       } 
/* 51 */       Object ret = (new HZYLSingleFundCalcVS()).searchPersonInfo(aac001, nd, 
/* 52 */           start, limit);
/* 53 */       JSONObject jsonobject = JSONObject.fromObject(ret);
/* 54 */       response.setContentType("text/plain;charset=GBK");
/* 55 */       PrintWriter printwriter = response.getWriter();
/* 56 */       printwriter.println(jsonobject);
/* 57 */       printwriter.flush();
/* 58 */       printwriter.close();
/* 59 */     } catch (Exception e) {
/* 60 */       doError(request, e);
/*    */     } 
/* 62 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\hzylsinglefundcalcspecial\SearchPersonInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
