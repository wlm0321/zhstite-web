/*    */ package WEB.com.insigma.siis.local.module.financemgmt.socializedpayment;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.finance.bs.Ad11DTO;
/*    */ import com.insigma.siis.local.module.financemgmt.socializedpayment.SocializedPaymentDTO;
/*    */ import com.insigma.siis.local.module.financemgmt.socializedpayment.SocializedPaymentForm;
/*    */ import com.insigma.siis.local.module.financemgmt.socializedpayment.SocializedPaymentVS;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 41 */     HBSession sess = HBUtil.getHBSession();
/* 42 */     HBTransaction trans = null;
/*    */     try {
/* 44 */       SocializedPaymentDTO dto = new SocializedPaymentDTO();
/* 45 */       SocializedPaymentForm form = (SocializedPaymentForm)actionForm;
/* 46 */       CopyIgnoreProperty.copy(form, dto);
/* 47 */       dto.setEad131(DateUtil.stringToDate(form.getEad131(), "yyyy-MM-dd"));
/* 48 */       JSONArray jList = JSONArray.fromObject(form.getAd11listData());
/* 49 */       List<Ad11DTO> list = new LinkedList<Ad11DTO>();
/* 50 */       for (int i = 0; i < jList.size(); i++) {
/* 51 */         JSONObject jObj = jList.getJSONObject(i);
/* 52 */         boolean checked = jObj.getBoolean("check");
/* 53 */         if (checked && 
/* 54 */           jObj.getString("aae117").trim().equals("0")) {
/* 55 */           Ad11DTO ad11dto = new Ad11DTO();
/* 56 */           ad11dto.setAaa121(jObj.getString("aaa121"));
/* 57 */           ad11dto.setAae002(Long.valueOf(jObj.getLong("aae002")));
/* 58 */           ad11dto.setEad031(Double.valueOf(jObj.getDouble("ead031")));
/* 59 */           ad11dto.setAae008(jObj.getString("aae008"));
/* 60 */           ad11dto.setAae117(jObj.getString("aae117"));
/* 61 */           list.add(ad11dto);
/*    */         } 
/*    */       } 
/*    */       
/* 65 */       dto.setSpList(list);
/* 66 */       trans = sess.beginTransaction();
/* 67 */       doSuccess(request, "ok", (new SocializedPaymentVS()).save(dto));
/* 68 */       trans.commit();
/* 69 */     } catch (Exception e) {
/* 70 */       if (trans != null)
/* 71 */         trans.rollback(); 
/* 72 */       doError(request, e);
/*    */     } 
/* 74 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\socializedpayment\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
