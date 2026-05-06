/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.jzgzdq;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.medicalmgmt.jzgzdq.JzgzdqDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.jzgzdq.JzgzdqVS;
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
/*    */ public class AuditAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward audit(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 27 */     HBTransaction trans = null;
/* 28 */     HBSession sess = HBUtil.getHBSession();
/*    */     try {
/* 30 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 31 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 32 */       JzgzdqDTO jzdto = (JzgzdqDTO)JSONObject.toBean(jsonObject
/* 33 */           .getJSONObject("jzdto"), JzgzdqDTO.class);
/* 34 */       trans = sess.beginTransaction();
/* 35 */       (new JzgzdqVS()).audit(jzdto);
/* 36 */       Object ret = null;
/* 37 */       doSuccess(request, "ok", ret);
/* 38 */       trans.commit();
/* 39 */     } catch (Exception e) {
/* 40 */       doError(request, e);
/*    */     } 
/* 42 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\jzgzdq\AuditAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
