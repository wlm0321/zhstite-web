/*    */ package WEB.com.insigma.siis.local.module.fundcollection.deferredcontrapply;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.deferredcontrapply.LowEndowmentPayForm;
/*    */ import com.insigma.siis.local.module.fundcollection.deferredcontrapply.LowEndowmentPayVS;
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
/*    */ public class LowEndowmentSaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward lowEndowmentSave(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 30 */     HBSession sess = HBUtil.getHBSession();
/* 31 */     HBTransaction trans = null;
/*    */     try {
/* 33 */       LowEndowmentPayForm form = (LowEndowmentPayForm)actionForm;
/* 34 */       SubsequentCollectionDTO dto = new SubsequentCollectionDTO();
/* 35 */       BeanUtil.copyFormBeanToDTO((ActionForm)form, dto);
/* 36 */       JSONArray jList = JSONArray.fromObject(form.getAc20Data());
/* 37 */       for (int i = 0; i < jList.size(); i++) {
/* 38 */         JSONObject jObj = jList.getJSONObject(i);
/* 39 */         boolean checked = jObj.getBoolean("check");
/* 40 */         if (checked) {
/* 41 */           Long eaz036 = Long.valueOf(jObj.getLong("eaz036"));
/* 42 */           Long eaz037 = Long.valueOf(jObj.getLong("eaz037"));
/* 43 */           double aic020 = jObj.getDouble("aic020");
/* 44 */           double eaa048 = jObj.getDouble("eaa048");
/* 45 */           Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/* 46 */           Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 47 */           Long aaz001 = Long.valueOf(jObj.getLong("aaz001"));
/* 48 */           Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 49 */           String aac003 = jObj.getString("aac003");
/* 50 */           String aae140 = jObj.getString("aae140");
/* 51 */           String ezd001 = jObj.getString("ezd001");
/* 52 */           String aab033 = jObj.getString("aab033");
/* 53 */           dto.setParameters(aaz159, aaz157, aaz001, aac001, aac003, aae140, ezd001, aic020, eaa048, aab033, eaz036, eaz037);
/*    */         } 
/*    */       } 
/* 56 */       trans = sess.beginTransaction();
/* 57 */       doSuccess(request, "ok", (
/* 58 */           new LowEndowmentPayVS()).lowEndowmentSave(dto));
/* 59 */       trans.commit();
/* 60 */     } catch (Exception e) {
/* 61 */       if (trans != null)
/* 62 */         trans.rollback(); 
/* 63 */       doError(request, e);
/*    */     } 
/* 65 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\deferredcontrapply\LowEndowmentSaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
