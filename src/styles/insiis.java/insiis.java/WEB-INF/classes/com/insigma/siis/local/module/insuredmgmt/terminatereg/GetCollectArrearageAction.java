/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.terminatereg;
/*    */ import com.insigma.siis.local.module.insuredmgmt.terminatereg.TerminateRegVS;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import net.sf.json.JSONObject;
/*    */ import net.sf.json.JSONSerializer;
/*    */ import org.apache.struts.action.ActionForm;
/*    */ import org.apache.struts.action.ActionForward;
/*    */ import org.apache.struts.action.ActionMapping;
/*    */ 
/*    */ public class GetCollectArrearageAction extends ActionSupport {
/*    */   public ActionForward getCollectArrearage(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 14 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 15 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 16 */       Long aac001 = new Long(jsonObject.getString("aac001"));
/* 17 */       Object ret = (new TerminateRegVS()).getCollectArrearage(aac001);
/* 18 */       doSuccess(request, "ok", ret);
/* 19 */     } catch (Exception e) {
/* 20 */       doError(request, e);
/*    */     } 
/* 22 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\terminatereg\GetCollectArrearageAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
