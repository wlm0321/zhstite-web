/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitadjustpolicy;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.util.GlobalNames;
/*    */ import com.insigma.siis.local.module.oldagemgmt.benefitadjustpolicy.BenefitAdjustPolicyVS;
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
/*    */ public class IntelligentSearchOrgInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward intelligentSearchOrgInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/*    */       int start, limit;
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
/* 62 */       Object ret = (new BenefitAdjustPolicyVS()).intelligentSearchOrgInfo(
/* 63 */           start, limit);
/* 64 */       JSONObject jsonobject = JSONObject.fromObject(ret);
/* 65 */       response.setContentType("text/plain;charset=GBK");
/* 66 */       PrintWriter printwriter = response.getWriter();
/* 67 */       printwriter.println(jsonobject);
/* 68 */       printwriter.flush();
/* 69 */       printwriter.close();
/* 70 */     } catch (Exception e) {
/* 71 */       doError(request, e);
/*    */     } 
/* 73 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitadjustpolicy\IntelligentSearchOrgInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
