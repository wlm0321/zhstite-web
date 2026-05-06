/*    */ package WEB.com.insigma.siis.local.module.fundcollection.jbpaytheapplication;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.jbpaytheapplication.JBPayTheApplicationForm;
/*    */ import com.insigma.siis.local.module.fundcollection.jbpaytheapplication.JBPayTheApplicationVS;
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
/* 34 */       JBPayTheApplicationForm form = (JBPayTheApplicationForm)actionForm;
/* 35 */       SubsequentCollectionDTO dto = new SubsequentCollectionDTO();
/* 36 */       BeanUtil.copyFormBeanToDTO((ActionForm)form, dto);
/* 37 */       JSONArray jList = JSONArray.fromObject(form.getGrid1Data());
/* 38 */       for (int i = 0; i < jList.size(); i++) {
/* 39 */         JSONObject jObj = jList.getJSONObject(i);
/* 40 */         boolean checked = jObj.getBoolean("check");
/* 41 */         if (checked) {
/* 42 */           Long eaz036 = Long.valueOf(jObj.getLong("eaz036"));
/* 43 */           Long eaz037 = Long.valueOf(jObj.getLong("eaz037"));
/* 44 */           double aic020 = jObj.getDouble("aic020");
/* 45 */           double eaa048 = jObj.getDouble("eaa048");
/* 46 */           Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/* 47 */           Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 48 */           Long aaz001 = Long.valueOf(jObj.getLong("aaz001"));
/* 49 */           Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 50 */           String aac003 = jObj.getString("aac003");
/* 51 */           String aae140 = jObj.getString("aae140");
/* 52 */           String ezd001 = jObj.getString("ezd001");
/* 53 */           String aab033 = jObj.getString("aab033");
/* 54 */           dto.setEzd017(form.getEzd017());
/* 55 */           dto.setParameters(aaz159, aaz157, aaz001, aac001, aac003, aae140, ezd001, aic020, eaa048, aab033, eaz036, eaz037);
/*    */         } 
/*    */       } 
/* 58 */       trans = sess.beginTransaction();
/*    */       
/* 60 */       doSuccess(request, "ok", (
/* 61 */           new JBPayTheApplicationVS()).save(dto));
/* 62 */       trans.commit();
/* 63 */     } catch (Exception e) {
/* 64 */       if (trans != null)
/* 65 */         trans.rollback(); 
/* 66 */       doError(request, e);
/*    */     } 
/* 68 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\jbpaytheapplication\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
