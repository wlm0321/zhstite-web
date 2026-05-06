/*    */ package WEB.com.insigma.siis.local.module.fundcollection.deferredcontrapply;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.deferredcontrapply.DeferredContrApplyForm;
/*    */ import com.insigma.siis.local.module.fundcollection.deferredcontrapply.DeferredContrApplyVS;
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
/* 40 */       DeferredContrApplyForm form = (DeferredContrApplyForm)actionForm;
/* 41 */       SubsequentCollectionDTO dto = new SubsequentCollectionDTO();
/* 42 */       BeanUtil.copyFormBeanToDTO((ActionForm)form, dto);
/*    */       
/* 44 */       JSONArray jList = JSONArray.fromObject(form.getGrid1Data());
/* 45 */       for (int i = 0; i < jList.size(); i++) {
/* 46 */         JSONObject jObj = jList.getJSONObject(i);
/* 47 */         boolean checked = jObj.getBoolean("check");
/* 48 */         if (checked) {
/* 49 */           Long eaz036 = Long.valueOf(jObj.getLong("eaz036"));
/* 50 */           Long eaz037 = Long.valueOf(jObj.getLong("eaz037"));
/* 51 */           double aic020 = jObj.getDouble("aic020");
/* 52 */           double eaa048 = jObj.getDouble("eaa048");
/* 53 */           Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/* 54 */           Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 55 */           Long aaz001 = Long.valueOf(jObj.getLong("aaz001"));
/* 56 */           Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 57 */           String aac003 = jObj.getString("aac003");
/* 58 */           String aae140 = jObj.getString("aae140");
/* 59 */           String ezd001 = jObj.getString("ezd001");
/* 60 */           String aab033 = jObj.getString("aab033");
/*    */           
/* 62 */           dto.setParameters(aaz159, aaz157, aaz001, aac001, aac003, aae140, ezd001, aic020, eaa048, aab033, eaz036, eaz037);
/*    */         } 
/*    */       } 
/* 65 */       trans = sess.beginTransaction();
/* 66 */       doSuccess(request, "ok", (new DeferredContrApplyVS()).save(dto));
/* 67 */       trans.commit();
/* 68 */     } catch (Exception e) {
/* 69 */       if (trans != null)
/* 70 */         trans.rollback(); 
/* 71 */       doError(request, e);
/*    */     } 
/* 73 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\deferredcontrapply\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
