/*    */ package WEB.com.insigma.siis.local.module.financemgmt.financepayagain;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.module.financemgmt.financepayagain.FinancePayAgainDTO;
/*    */ import com.insigma.siis.local.module.financemgmt.financepayagain.FinancePayAgainForm;
/*    */ import com.insigma.siis.local.module.financemgmt.financepayagain.FinancePayAgainVS;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 34 */     HBSession sess = HBUtil.getHBSession();
/* 35 */     HBTransaction trans = null;
/*    */     try {
/* 37 */       FinancePayAgainDTO dto = new FinancePayAgainDTO();
/* 38 */       FinancePayAgainForm form = (FinancePayAgainForm)actionForm;
/* 39 */       BeanUtil.copyFormBeanToDTO((ActionForm)form, dto);
/* 40 */       dto.setEad131(DateUtil.stringToDate(form.getEad131(), "yyyy-MM-dd"));
/* 41 */       JSONArray jList = JSONArray.fromObject(form.getAd11listData());
/* 42 */       List<Long> list = new LinkedList<Long>();
/* 43 */       for (int i = 0; i < jList.size(); i++) {
/* 44 */         JSONObject jObj = jList.getJSONObject(i);
/* 45 */         boolean checked = jObj.getBoolean("check");
/* 46 */         if (checked && 
/* 47 */           jObj.getString("aae117").trim().equals("0")) {
/* 48 */           list.add(Long.valueOf(jObj.getLong("ead001")));
/*    */         }
/*    */       } 
/* 51 */       dto.setEad001_s(list);
/* 52 */       trans = sess.beginTransaction();
/* 53 */       doSuccess(request, "ok", (new FinancePayAgainVS()).save(dto));
/* 54 */       trans.commit();
/* 55 */     } catch (Exception e) {
/* 56 */       if (trans != null)
/* 57 */         trans.rollback(); 
/* 58 */       doError(request, e);
/*    */     } 
/* 60 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\financepayagain\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
