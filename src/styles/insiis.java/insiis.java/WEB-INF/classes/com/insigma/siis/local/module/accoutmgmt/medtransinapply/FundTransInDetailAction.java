/*    */ package WEB.com.insigma.siis.local.module.accoutmgmt.medtransinapply;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.accoutmgmt.medtransinapply.MedTransinApplyVS;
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
/*    */ public class FundTransInDetailAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward fundTransInDetail(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 27 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 28 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 29 */       String ead134 = jsonObject.getString("ead134");
/* 30 */       String aaa121 = jsonObject.getString("aaa121");
/* 31 */       String ead164 = jsonObject.getString("ead164");
/* 32 */       String aac003 = jsonObject.getString("aac003");
/* 33 */       Object ret = (new MedTransinApplyVS()).fundTransInDetail(ead134, 
/* 34 */           aaa121, ead164, aac003);
/* 35 */       doSuccess(request, "ok", ret);
/* 36 */     } catch (Exception e) {
/* 37 */       doError(request, e);
/*    */     } 
/* 39 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\medtransinapply\FundTransInDetailAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
