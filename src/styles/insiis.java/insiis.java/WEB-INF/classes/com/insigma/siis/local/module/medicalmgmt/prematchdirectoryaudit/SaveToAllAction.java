/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.prematchdirectoryaudit;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.medicalmgmt.prematchdirectoryaudit.PrematchDirectoryAuditVS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.prematchdirectoryaudit.PrematchDirectoryauditDTO;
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
/*    */ public class SaveToAllAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward saveToAll(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 28 */     HBSession sess = HBUtil.getHBSession();
/* 29 */     HBTransaction trans = null;
/*    */     try {
/* 31 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 32 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 33 */       PrematchDirectoryauditDTO cdto = 
/* 34 */         (PrematchDirectoryauditDTO)JSONObject.toBean(jsonObject.getJSONObject("cdto"), 
/* 35 */           PrematchDirectoryauditDTO.class);
/* 36 */       trans = sess.beginTransaction();
/* 37 */       (new PrematchDirectoryAuditVS()).saveToAll(cdto);
/* 38 */       Object ret = null;
/* 39 */       doSuccess(request, "ok", ret);
/* 40 */       trans.commit();
/* 41 */     } catch (Exception e) {
/* 42 */       if (trans != null)
/* 43 */         trans.rollback(); 
/* 44 */       doError(request, e);
/*    */     } 
/* 46 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\prematchdirectoryaudit\SaveToAllAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
