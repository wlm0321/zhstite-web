/*    */ package WEB.com.insigma.siis.local.module.financemgmt.mzfinancecertificaterall;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.financemgmt.mzfinancecertificaterall.MzFinanceCertificateAllVS;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import net.sf.json.JSONObject;
/*    */ import net.sf.json.JSONSerializer;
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
/*    */ public class GetAd13Action
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getAd13(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 31 */       String ead005 = jsonObject.getString("ead005");
/* 32 */       String aaa121_s = jsonObject.getString("aaa121_s");
/* 33 */       String ead040 = jsonObject.getString("ead040");
/* 34 */       String ead130 = jsonObject.getString("ead130");
/* 35 */       String begin_time = jsonObject.getString("begin_time");
/* 36 */       String end_time = jsonObject.getString("end_time");
/* 37 */       String ead041s = jsonObject.getString("ead041s");
/* 38 */       String aaa122 = jsonObject.getString("aaa122");
/* 39 */       String eac001 = jsonObject.getString("eac001");
/* 40 */       Object ret = (new MzFinanceCertificateAllVS()).getAd13(ead005, 
/* 41 */           aaa121_s, ead040, ead130, begin_time, end_time, ead041s, 
/* 42 */           aaa122, eac001);
/* 43 */       doSuccess(request, "ok", ret);
/* 44 */     } catch (Exception e) {
/* 45 */       doError(request, e);
/*    */     } 
/* 47 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\mzfinancecertificaterall\GetAd13Action.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
