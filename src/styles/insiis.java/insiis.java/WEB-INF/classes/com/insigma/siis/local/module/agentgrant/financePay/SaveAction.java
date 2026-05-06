/*    */ package WEB.com.insigma.siis.local.module.agentgrant.financePay;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.agentgrant.financePay.FinancePayVS;
/*    */ import com.insigma.siis.local.module.agentgrant.financePay.FinancePayVSForm;
/*    */ import com.insigma.siis.local.module.financemgmt.disposablepayment.DisposablePaymentDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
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
/* 35 */     HBSession sess = HBUtil.getHBSession();
/* 36 */     HBTransaction trans = null;
/*    */     try {
/* 38 */       DisposablePaymentDTO dto = new DisposablePaymentDTO();
/* 39 */       FinancePayVSForm form = (FinancePayVSForm)actionForm;
/* 40 */       CopyIgnoreProperty.copy(form, dto);
/*    */       
/* 42 */       JSONArray jList = JSONArray.fromObject(form.getAd11listData());
/* 43 */       List<Long> list = new LinkedList<Long>();
/* 44 */       for (int i = 0; i < jList.size(); i++) {
/* 45 */         JSONObject jObj = jList.getJSONObject(i);
/* 46 */         boolean checked = jObj.getBoolean("check");
/* 47 */         if (checked && 
/* 48 */           jObj.getString("aae117").trim().equals("0")) {
/* 49 */           list.add(Long.valueOf(jObj.getLong("ead001")));
/*    */         }
/*    */       } 
/* 52 */       dto.setEad001_s(list);
/* 53 */       trans = sess.beginTransaction();
/* 54 */       doSuccess(request, "ok", (new FinancePayVS()).save(dto));
/* 55 */       trans.commit();
/* 56 */     } catch (Exception e) {
/* 57 */       if (trans != null)
/* 58 */         trans.rollback(); 
/* 59 */       doError(request, e);
/*    */     } 
/* 61 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\agentgrant\financePay\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
