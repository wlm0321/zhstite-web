/*    */ package WEB.com.insigma.siis.local.module.financemgmt.Institupaymentchx;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.financemgmt.Institupaymentchx.InstituPayMentChxVS;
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
/*    */ public class SnedfinanceAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward snedfinance(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 28 */     HBSession sess = HBUtil.getHBSession();
/* 29 */     HBTransaction trans = null;
/*    */     try {
/* 31 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 32 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 33 */       Long aaz107 = new Long(jsonObject.getLong("aaz107"));
/* 34 */       String aaa121 = jsonObject.getString("aaa121");
/* 35 */       String aae117 = jsonObject.getString("aae117");
/* 36 */       String begin_date = jsonObject.getString("begin_date");
/* 37 */       String end_date = jsonObject.getString("end_date");
/* 38 */       trans = sess.beginTransaction();
/* 39 */       (new InstituPayMentChxVS()).snedfinance(aaz107, aaa121, aae117, 
/* 40 */           begin_date, end_date);
/* 41 */       Object ret = null;
/* 42 */       doSuccess(request, "ok", ret);
/* 43 */       trans.commit();
/* 44 */     } catch (Exception e) {
/* 45 */       if (trans != null)
/* 46 */         trans.rollback(); 
/* 47 */       doError(request, e);
/*    */     } 
/* 49 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\Institupaymentchx\SnedfinanceAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
