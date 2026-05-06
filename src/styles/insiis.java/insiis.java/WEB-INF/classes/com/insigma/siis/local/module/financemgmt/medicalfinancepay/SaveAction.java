/*    */ package WEB.com.insigma.siis.local.module.financemgmt.medicalfinancepay;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.financemgmt.medicalfinancepay.MedicalFinancePayDTO;
/*    */ import com.insigma.siis.local.module.financemgmt.medicalfinancepay.MedicalFinancePayForm;
/*    */ import com.insigma.siis.local.module.financemgmt.medicalfinancepay.MedicalFinancePayVS;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import java.util.LinkedList;
/*    */ import java.util.List;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 37 */     HBSession sess = HBUtil.getHBSession();
/* 38 */     HBTransaction trans = null;
/*    */     try {
/* 40 */       MedicalFinancePayDTO dto = new MedicalFinancePayDTO();
/* 41 */       MedicalFinancePayForm form = (MedicalFinancePayForm)actionForm;
/* 42 */       CopyIgnoreProperty.copy(form, dto);
/* 43 */       dto.setEad131(DateUtil.stringToDate(form.getEad131(), "yyyy-MM-dd"));
/* 44 */       JSONArray jList = JSONArray.fromObject(form.getAd11listData());
/* 45 */       List<Long> list = new LinkedList<Long>();
/* 46 */       for (int i = 0; i < jList.size(); i++) {
/* 47 */         JSONObject jObj = jList.getJSONObject(i);
/* 48 */         boolean checked = jObj.getBoolean("check");
/* 49 */         if (checked && 
/* 50 */           jObj.getString("aae117").trim().equals("0")) {
/* 51 */           list.add(Long.valueOf(jObj.getLong("ead001")));
/*    */         }
/*    */       } 
/* 54 */       dto.setEad001_s(list);
/* 55 */       trans = sess.beginTransaction();
/* 56 */       doSuccess(request, "ok", (new MedicalFinancePayVS()).save(dto));
/* 57 */       trans.commit();
/* 58 */     } catch (Exception e) {
/* 59 */       if (trans != null)
/* 60 */         trans.rollback(); 
/* 61 */       doError(request, e);
/*    */     } 
/* 63 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\medicalfinancepay\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
