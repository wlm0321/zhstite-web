/*    */ package WEB.com.insigma.siis.local.module.fundcollection.FillMedYear2020;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.FillMedYear2020.FillmedYearApply2020Form;
/*    */ import com.insigma.siis.local.module.fundcollection.FillMedYear2020.FillmedYearApply2020VS;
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
/* 34 */       FillmedYearApply2020Form form = (FillmedYearApply2020Form)actionForm;
/* 35 */       SubsequentCollectionDTO dto = new SubsequentCollectionDTO();
/* 36 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 37 */       JSONArray jList = JSONArray.fromObject(form.getGrid1Data());
/* 38 */       for (int i = 0; i < jList.size(); i++) {
/* 39 */         JSONObject jObj = jList.getJSONObject(i);
/* 40 */         Long eaz036 = Long.valueOf(jObj.getLong("eaz036"));
/* 41 */         Long eaz037 = Long.valueOf(jObj.getLong("eaz037"));
/* 42 */         double aic020 = jObj.getDouble("aic020");
/* 43 */         double eaa048 = jObj.getDouble("eaa048");
/* 44 */         Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/* 45 */         Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 46 */         String aac003 = jObj.getString("aac003");
/* 47 */         String aae140 = jObj.getString("aae140");
/* 48 */         String ezd001 = jObj.getString("ezd001");
/* 49 */         String aab033 = jObj.getString("aab033");
/* 50 */         Long eac003 = Long.valueOf(jObj.getLong("eac003"));
/* 51 */         dto.setParameters(aaz159, aaz157, aac003, aae140, ezd001, aic020, eaa048, aab033, eac003, eaz036, eaz037);
/*    */       } 
/* 53 */       trans = sess.beginTransaction();
/* 54 */       doSuccess(request, "ok", (new FillmedYearApply2020VS()).save(dto));
/* 55 */       trans.commit();
/* 56 */     } catch (Exception e) {
/* 57 */       if (trans != null)
/* 58 */         trans.rollback(); 
/* 59 */       doError(request, e);
/*    */     } 
/* 61 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\FillMedYear2020\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
