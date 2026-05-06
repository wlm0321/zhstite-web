/*    */ package WEB.com.insigma.siis.local.module.landtransmgmt.landtransinsurereg;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.util.GlobalNames;
/*    */ import com.insigma.siis.local.module.landtransmgmt.landtransinsurereg.LandtransInsureRegVS;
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
/*    */ public class SearchPersonInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward searchPersonInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/*    */       int start, limit;
/* 32 */       Long aaz001 = new Long(request.getParameter("aaz001"));
/* 33 */       String strStart = request.getParameter("start");
/* 34 */       String strLimit = request.getParameter("limit");
/* 35 */       if (strStart == null) {
/* 36 */         start = 0;
/*    */       } else {
/* 38 */         start = Integer.parseInt(strStart);
/*    */       } 
/*    */       
/* 41 */       if (strLimit == null) {
/* 42 */         limit = GlobalNames.PAGE_SIZE;
/*    */       } else {
/* 44 */         limit = Integer.parseInt(strLimit);
/*    */       } 
/* 46 */       Object ret = (new LandtransInsureRegVS()).searchPersonInfo(aaz001, 
/* 47 */           start, limit);
/* 48 */       JSONObject jsonobject = JSONObject.fromObject(ret);
/* 49 */       response.setContentType("text/plain;charset=GBK");
/* 50 */       PrintWriter printwriter = response.getWriter();
/* 51 */       printwriter.println(jsonobject);
/* 52 */       printwriter.flush();
/* 53 */       printwriter.close();
/* 54 */     } catch (Exception e) {
/* 55 */       doError(request, e);
/*    */     } 
/* 57 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landtransmgmt\landtransinsurereg\SearchPersonInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
