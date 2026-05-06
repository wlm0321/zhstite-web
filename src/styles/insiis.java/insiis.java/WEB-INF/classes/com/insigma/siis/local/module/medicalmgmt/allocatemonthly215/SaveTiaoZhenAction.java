/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.allocatemonthly215;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateMonthlyDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.allocatemonthly215.AllocateMonthly215VS;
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
/*    */ public class SaveTiaoZhenAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward saveTiaoZhen(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 29 */     HBSession sess = HBUtil.getHBSession();
/* 30 */     HBTransaction trans = null;
/*    */     try {
/* 32 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 33 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 34 */       AllocateMonthlyDTO amdto = 
/* 35 */         (AllocateMonthlyDTO)JSONObject.toBean(jsonObject.getJSONObject("amdto"), 
/* 36 */           AllocateMonthlyDTO.class);
/* 37 */       trans = sess.beginTransaction();
/* 38 */       (new AllocateMonthly215VS()).saveTiaoZhen(amdto);
/* 39 */       Object ret = null;
/* 40 */       doSuccess(request, "ok", ret);
/* 41 */       trans.commit();
/* 42 */     } catch (Exception e) {
/* 43 */       if (trans != null)
/* 44 */         trans.rollback(); 
/* 45 */       doError(request, e);
/*    */     } 
/* 47 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\allocatemonthly215\SaveTiaoZhenAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
