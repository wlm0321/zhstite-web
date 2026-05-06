/*    */ package WEB.com.insigma.siis.local.module.financemgmt.financecertificateall;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.util.GlobalNames;
/*    */ import com.insigma.siis.local.module.financemgmt.financecertificateall.FinanceCertificateAllVS;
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
/*    */ public class GetAd13Action
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getAd13(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/*    */       int start, limit;
/* 50 */       String ead005 = request.getParameter("ead005");
/* 51 */       String aaa121_s = request.getParameter("aaa121");
/* 52 */       String ead040 = request.getParameter("ead040");
/* 53 */       String ead130 = request.getParameter("ead130");
/* 54 */       String begin_time = request.getParameter("begin_time");
/* 55 */       String end_time = request.getParameter("end_time");
/* 56 */       String strStart = request.getParameter("start");
/* 57 */       String strLimit = request.getParameter("limit");
/* 58 */       if (strStart == null) {
/* 59 */         start = 0;
/*    */       } else {
/* 61 */         start = Integer.parseInt(strStart);
/*    */       } 
/*    */       
/* 64 */       if (strLimit == null) {
/* 65 */         limit = GlobalNames.PAGE_SIZE;
/*    */       } else {
/* 67 */         limit = Integer.parseInt(strLimit);
/*    */       } 
/* 69 */       Object ret = (new FinanceCertificateAllVS()).getAd13(ead005, 
/* 70 */           aaa121_s, ead040, ead130, begin_time, end_time, start, limit);
/* 71 */       JSONObject jsonobject = JSONObject.fromObject(ret);
/* 72 */       response.setContentType("text/plain;charset=GBK");
/* 73 */       PrintWriter printwriter = response.getWriter();
/* 74 */       printwriter.println(jsonobject);
/* 75 */       printwriter.flush();
/* 76 */       printwriter.close();
/* 77 */     } catch (Exception e) {
/* 78 */       doError(request, e);
/*    */     } 
/* 80 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\financecertificateall\GetAd13Action.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
