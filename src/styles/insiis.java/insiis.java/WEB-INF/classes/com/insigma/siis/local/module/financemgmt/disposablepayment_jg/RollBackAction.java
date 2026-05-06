/*    */ package WEB.com.insigma.siis.local.module.financemgmt.disposablepayment_jg;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.financemgmt.disposablepayment_jg.DisposablePayment_jgVS;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RollBackAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward rollBack(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 35 */     HBSession sess = HBUtil.getHBSession();
/* 36 */     HBTransaction trans = null;
/*    */     try {
/* 38 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 39 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 40 */       Long ead001 = new Long(jsonObject.getLong("ead001"));
/* 41 */       String aaa121 = jsonObject.getString("aaa121");
/* 42 */       String aaa121s = jsonObject.getString("aaa121s");
/* 43 */       trans = sess.beginTransaction();
/* 44 */       (new DisposablePayment_jgVS()).rollBack(ead001, aaa121, aaa121s);
/* 45 */       Object ret = null;
/* 46 */       doSuccess(request, "ok", ret);
/* 47 */       trans.commit();
/* 48 */     } catch (Exception e) {
/* 49 */       if (trans != null)
/* 50 */         trans.rollback(); 
/* 51 */       doError(request, e);
/*    */     } 
/* 53 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\disposablepayment_jg\RollBackAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
