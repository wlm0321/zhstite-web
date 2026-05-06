/*    */ package WEB.com.insigma.siis.local.module.suburbiamgmt.jubaospecialbatchfundcalc;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.util.GlobalNames;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.jubaospecialbatchfundcalc.JubaoSpecialBatchFundCalcVS;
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
/*    */ public class SearchPersonInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward searchPersonInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/*    */       int start, limit;
/* 34 */       String eab009 = request.getParameter("eab009");
/* 35 */       Long aaz001 = new Long(request.getParameter("aaz001"));
/* 36 */       String strStart = request.getParameter("start");
/* 37 */       String strLimit = request.getParameter("limit");
/* 38 */       if (strStart == null) {
/* 39 */         start = 0;
/*    */       } else {
/* 41 */         start = Integer.parseInt(strStart);
/*    */       } 
/*    */       
/* 44 */       if (strLimit == null) {
/* 45 */         limit = GlobalNames.PAGE_SIZE;
/*    */       } else {
/* 47 */         limit = Integer.parseInt(strLimit);
/*    */       } 
/* 49 */       Object ret = (new JubaoSpecialBatchFundCalcVS()).searchPersonInfo(aaz001, eab009, 
/* 50 */           start, limit);
/* 51 */       JSONObject jsonobject = JSONObject.fromObject(ret);
/* 52 */       response.setContentType("text/plain;charset=GBK");
/* 53 */       PrintWriter printwriter = response.getWriter();
/* 54 */       printwriter.println(jsonobject);
/* 55 */       printwriter.flush();
/* 56 */       printwriter.close();
/* 57 */     } catch (Exception e) {
/* 58 */       doError(request, e);
/*    */     } 
/* 60 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\jubaospecialbatchfundcalc\SearchPersonInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
