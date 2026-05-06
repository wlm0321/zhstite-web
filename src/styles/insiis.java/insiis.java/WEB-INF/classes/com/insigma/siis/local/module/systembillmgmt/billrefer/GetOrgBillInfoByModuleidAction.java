/*    */ package WEB.com.insigma.siis.local.module.systembillmgmt.billrefer;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.systembillmgmt.billrefer.BillReferVS;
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
/*    */ public class GetOrgBillInfoByModuleidAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getOrgBillInfoByModuleid(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 27 */     HBSession sess = HBUtil.getHBSession();
/* 28 */     HBTransaction trans = null;
/*    */     try {
/* 30 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 31 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 32 */       Long moduleid = new Long(jsonObject.getLong("moduleid"));
/* 33 */       trans = sess.beginTransaction();
/* 34 */       Object ret = (new BillReferVS()).getOrgBillInfoByModuleid(moduleid);
/* 35 */       doSuccess(request, "ok", ret);
/* 36 */       trans.commit();
/* 37 */     } catch (Exception e) {
/* 38 */       if (trans != null)
/* 39 */         trans.rollback(); 
/* 40 */       doError(request, e);
/*    */     } 
/* 42 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\systembillmgmt\billrefer\GetOrgBillInfoByModuleidAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
