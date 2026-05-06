/*    */ package WEB.com.insigma.siis.local.module.fundcollection.veteransApply;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.veteransApply.SubsequentCollectionForm;
/*    */ import com.insigma.siis.local.module.fundcollection.veteransApply.veteransApplyVS;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 31 */     HBSession sess = HBUtil.getHBSession();
/* 32 */     HBTransaction trans = null;
/*    */     try {
/* 34 */       SubsequentCollectionForm form = (SubsequentCollectionForm)actionForm;
/*    */       
/* 36 */       SubsequentCollectionDTO dto = new SubsequentCollectionDTO();
/* 37 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 38 */       JSONArray jList = JSONArray.fromObject(form.getGrid1Data());
/* 39 */       for (int i = 0; i < jList.size(); i++) {
/* 40 */         JSONObject jObj = jList.getJSONObject(i);
/* 41 */         Long eaz036 = Long.valueOf(jObj.getLong("eaz036"));
/* 42 */         Long eaz037 = Long.valueOf(jObj.getLong("eaz037"));
/* 43 */         double aic020 = jObj.getDouble("aic020");
/* 44 */         double eaa048 = jObj.getDouble("eaa048");
/* 45 */         Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/* 46 */         Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 47 */         String aac003 = jObj.getString("aac003");
/* 48 */         String aae140 = jObj.getString("aae140");
/* 49 */         String ezd001 = jObj.getString("ezd001");
/* 50 */         String aab033 = jObj.getString("aab033");
/* 51 */         Long eac003 = Long.valueOf(jObj.getLong("eac003"));
/* 52 */         dto.setParameters(aaz159, aaz157, aac003, aae140, ezd001, aic020, eaa048, aab033, eac003, eaz036, eaz037);
/*    */       } 
/* 54 */       trans = sess.beginTransaction();
/* 55 */       doSuccess(request, "ok", (new veteransApplyVS()).save(dto));
/* 56 */       trans.commit();
/* 57 */     } catch (Exception e) {
/* 58 */       if (trans != null)
/* 59 */         trans.rollback(); 
/* 60 */       doError(request, e);
/*    */     } 
/* 62 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\veteransApply\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
