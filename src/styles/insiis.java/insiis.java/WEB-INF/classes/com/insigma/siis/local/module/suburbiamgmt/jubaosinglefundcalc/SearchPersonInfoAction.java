/*    */ package WEB.com.insigma.siis.local.module.suburbiamgmt.jubaosinglefundcalc;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.util.GlobalNames;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.jubaosinglefundcalc.JubaoSingleFundCalcVS;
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
/* 37 */       String strStart = request.getParameter("start");
/* 38 */       String strLimit = request.getParameter("limit");
/* 39 */       if (strStart == null) {
/* 40 */         start = 0;
/*    */       } else {
/* 42 */         start = Integer.parseInt(strStart);
/*    */       } 
/*    */       
/* 45 */       if (strLimit == null) {
/* 46 */         limit = GlobalNames.PAGE_SIZE;
/*    */       } else {
/* 48 */         limit = Integer.parseInt(strLimit);
/*    */       } 
/* 50 */       Object ret = (new JubaoSingleFundCalcVS()).searchPersonInfo(aac001, 
/* 51 */           start, limit);
/* 52 */       JSONObject jsonobject = JSONObject.fromObject(ret);
/* 53 */       response.setContentType("text/plain;charset=GBK");
/* 54 */       PrintWriter printwriter = response.getWriter();
/* 55 */       printwriter.println(jsonobject);
/* 56 */       printwriter.flush();
/* 57 */       printwriter.close();
/* 58 */     } catch (Exception e) {
/* 59 */       doError(request, e);
/*    */     } 
/* 61 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\jubaosinglefundcalc\SearchPersonInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
