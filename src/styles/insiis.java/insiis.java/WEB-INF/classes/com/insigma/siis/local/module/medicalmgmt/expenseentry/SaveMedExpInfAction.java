/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.expenseentry;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedReiRegInfDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.expenseentry.ExpenseEntryVS;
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
/*    */ public class SaveMedExpInfAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward saveMedExpInf(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 35 */     HBSession sess = HBUtil.getHBSession();
/* 36 */     HBTransaction trans = null;
/*    */     try {
/* 38 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 39 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 40 */       MedReiRegInfDTO mrriDTO = (MedReiRegInfDTO)JSONObject.toBean(
/* 41 */           jsonObject.getJSONObject("mrriDTO"), MedReiRegInfDTO.class);
/* 42 */       trans = sess.beginTransaction();
/* 43 */       Object ret = (new ExpenseEntryVS()).saveMedExpInf(mrriDTO);
/* 44 */       doSuccess(request, "ok", ret);
/* 45 */       trans.commit();
/* 46 */     } catch (Exception e) {
/* 47 */       if (trans != null)
/* 48 */         trans.rollback(); 
/* 49 */       doError(request, e);
/*    */     } 
/* 51 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\expenseentry\SaveMedExpInfAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
