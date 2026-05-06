/*    */ package WEB.com.insigma.siis.local.module.accoutmgmt.oldagetransinapply;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.OldageTransinApplyDTO;
/*    */ import com.insigma.siis.local.module.accoutmgmt.oldagetransinapply.OldageTransinApplyVS;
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
/*    */ public class SaveSIInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward saveSIInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 29 */     HBSession sess = HBUtil.getHBSession();
/* 30 */     HBTransaction trans = null;
/*    */     try {
/* 32 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 33 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 34 */       OldageTransinApplyDTO dto = 
/* 35 */         (OldageTransinApplyDTO)JSONObject.toBean(jsonObject.getJSONObject("dto"), 
/* 36 */           OldageTransinApplyDTO.class);
/* 37 */       trans = sess.beginTransaction();
/* 38 */       (new OldageTransinApplyVS()).saveSIInfo(dto);
/* 39 */       Object ret = null;
/* 40 */       doSuccess(request, "ok", ret);
/* 41 */       trans.commit();
/* 42 */     } catch (Exception e) {
/* 43 */       doError(request, e);
/*    */     } 
/* 45 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\oldagetransinapply\SaveSIInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
