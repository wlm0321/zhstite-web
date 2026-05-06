/*    */ package WEB.com.insigma.siis.local.module.financemgmt.disposablepayment;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.financemgmt.disposablepayment.DisposablePaymentDTO;
/*    */ import com.insigma.siis.local.module.financemgmt.disposablepayment.DisposablePaymentForm;
/*    */ import com.insigma.siis.local.module.financemgmt.disposablepayment.DisposablePaymentVS;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 41 */     HBSession sess = HBUtil.getHBSession();
/* 42 */     HBTransaction trans = null;
/*    */     try {
/* 44 */       DisposablePaymentDTO dto = new DisposablePaymentDTO();
/* 45 */       DisposablePaymentForm form = (DisposablePaymentForm)actionForm;
/* 46 */       CopyIgnoreProperty.copy(form, dto);
/* 47 */       dto.setEad131(DateUtil.stringToDate(form.getEad131(), "yyyy-MM-dd"));
/* 48 */       JSONArray jList = JSONArray.fromObject(form.getAd11listData());
/* 49 */       List<Long> list = new LinkedList<Long>();
/* 50 */       for (int i = 0; i < jList.size(); i++) {
/* 51 */         JSONObject jObj = jList.getJSONObject(i);
/* 52 */         boolean checked = jObj.getBoolean("check");
/* 53 */         if (checked && 
/* 54 */           jObj.getString("aae117").trim().equals("0")) {
/* 55 */           list.add(Long.valueOf(jObj.getLong("ead001")));
/*    */         }
/*    */       } 
/* 58 */       dto.setEad001_s(list);
/* 59 */       trans = sess.beginTransaction();
/* 60 */       Object obj = (new DisposablePaymentVS()).save(dto);
/* 61 */       doSuccess(request, "ok", obj);
/* 62 */       trans.commit();
/* 63 */     } catch (Exception e) {
/* 64 */       if (trans != null)
/* 65 */         trans.rollback(); 
/* 66 */       doError(request, e);
/*    */     } 
/* 68 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\disposablepayment\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
