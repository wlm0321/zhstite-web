/*    */ package WEB.com.insigma.siis.local.module.fundcollection.disposablePayment;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.disposablePayment.DisposablePaymentForm;
/*    */ import com.insigma.siis.local.module.fundcollection.disposablePayment.disposablePaymentVS;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 37 */     HBSession sess = HBUtil.getHBSession();
/* 38 */     HBTransaction trans = null;
/*    */     try {
/* 40 */       DisposablePaymentForm form = (DisposablePaymentForm)actionForm;
/* 41 */       SubsequentCollectionDTO dto = new SubsequentCollectionDTO();
/* 42 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 43 */       JSONArray jList = JSONArray.fromObject(form.getGrid1Data());
/* 44 */       for (int i = 0; i < jList.size(); i++) {
/* 45 */         JSONObject jObj = jList.getJSONObject(i);
/* 46 */         boolean checked = jObj.getBoolean("check");
/* 47 */         if (checked) {
/* 48 */           Long eaz036 = Long.valueOf(jObj.getLong("eaz036"));
/* 49 */           Long eaz037 = Long.valueOf(jObj.getLong("eaz037"));
/* 50 */           double aic020 = jObj.getDouble("aic020");
/* 51 */           double eaa048 = jObj.getDouble("eaa048");
/* 52 */           Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/* 53 */           Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 54 */           String aac003 = jObj.getString("aac003");
/* 55 */           String aae140 = jObj.getString("aae140");
/* 56 */           String ezd001 = jObj.getString("ezd001");
/* 57 */           String aab033 = jObj.getString("aab033");
/* 58 */           dto.setParameters(aaz159, aaz157, aac003, aae140, ezd001, aic020, eaa048, aab033, eaz036, eaz037);
/*    */         } 
/*    */       } 
/* 61 */       trans = sess.beginTransaction();
/* 62 */       doSuccess(request, "ok", (new disposablePaymentVS()).save(dto));
/* 63 */       trans.commit();
/* 64 */     } catch (Exception e) {
/* 65 */       if (trans != null)
/* 66 */         trans.rollback(); 
/* 67 */       doError(request, e);
/*    */     } 
/* 69 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\disposablePayment\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
