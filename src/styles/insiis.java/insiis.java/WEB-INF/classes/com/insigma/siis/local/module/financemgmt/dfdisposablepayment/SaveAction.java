/*    */ package WEB.com.insigma.siis.local.module.financemgmt.dfdisposablepayment;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.financemgmt.dfdisposablepayment.DfDisposablePaymentForm;
/*    */ import com.insigma.siis.local.module.financemgmt.dfdisposablepayment.DfDisposablePaymentVS;
/*    */ import com.insigma.siis.local.module.financemgmt.disposablepayment.DisposablePaymentDTO;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 36 */     HBSession sess = HBUtil.getHBSession();
/* 37 */     HBTransaction trans = null;
/*    */ 
/*    */     
/*    */     try {
/* 41 */       DisposablePaymentDTO dto = new DisposablePaymentDTO();
/* 42 */       DfDisposablePaymentForm form = (DfDisposablePaymentForm)actionForm;
/* 43 */       CopyIgnoreProperty.copy(form, dto);
/* 44 */       dto.setEad131(DateUtil.stringToDate(form.getEad131(), "yyyy-MM-dd"));
/* 45 */       JSONArray jList = JSONArray.fromObject(form.getAd11listData());
/* 46 */       List<Long> list = new LinkedList<Long>();
/* 47 */       for (int i = 0; i < jList.size(); i++) {
/* 48 */         JSONObject jObj = jList.getJSONObject(i);
/* 49 */         boolean checked = jObj.getBoolean("check");
/* 50 */         if (checked && 
/* 51 */           jObj.getString("aae117").trim().equals("0")) {
/* 52 */           list.add(Long.valueOf(jObj.getLong("ead001")));
/*    */         }
/*    */       } 
/* 55 */       dto.setEad001_s(list);
/* 56 */       trans = sess.beginTransaction();
/*    */       
/* 58 */       doSuccess(request, "ok", (
/* 59 */           new DfDisposablePaymentVS()).save(dto));
/* 60 */       trans.commit();
/* 61 */     } catch (Exception e) {
/* 62 */       if (trans != null)
/* 63 */         trans.rollback(); 
/* 64 */       doError(request, e);
/*    */     } 
/* 66 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\dfdisposablepayment\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
