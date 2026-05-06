/*    */ package WEB.com.insigma.siis.local.module.financemgmt.taxaccount;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.finance.bs.Ad10DTO;
/*    */ import com.insigma.siis.local.module.financemgmt.taxaccount.TaxAccountDTO;
/*    */ import com.insigma.siis.local.module.financemgmt.taxaccount.TaxAccountForm;
/*    */ import com.insigma.siis.local.module.financemgmt.taxaccount.TaxAccountVS;
/*    */ import java.util.ArrayList;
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
/* 39 */     HBSession sess = HBUtil.getHBSession();
/* 40 */     HBTransaction trans = null;
/*    */     try {
/* 42 */       TaxAccountDTO dto = new TaxAccountDTO();
/* 43 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 44 */       ArrayList<Ad10DTO> arraylist = new ArrayList<Ad10DTO>();
/* 45 */       JSONArray jList = JSONArray.fromObject(((TaxAccountForm)actionForm).getAd10listData());
/* 46 */       for (int i = 0; i < jList.size(); i++) {
/* 47 */         JSONObject jObj = jList.getJSONObject(i);
/* 48 */         boolean checked = jObj.getBoolean("check");
/* 49 */         if (checked) {
/* 50 */           Ad10DTO ad10dto = new Ad10DTO();
/* 51 */           ad10dto.setEad001(Long.valueOf(jObj.getLong("ead001")));
/* 52 */           ad10dto.setEad168(Double.valueOf(jObj.getDouble("ead168")));
/* 53 */           ad10dto.setEad169(Double.valueOf(jObj.getDouble("ead169")));
/* 54 */           arraylist.add(ad10dto);
/*    */         } 
/*    */       } 
/* 57 */       dto.setList(arraylist);
/* 58 */       trans = sess.beginTransaction();
/* 59 */       doSuccess(request, "ok", (new TaxAccountVS()).save(dto));
/* 60 */       trans.commit();
/* 61 */     } catch (Exception e) {
/* 62 */       if (trans != null)
/* 63 */         trans.rollback(); 
/* 64 */       doError(request, e);
/*    */     } 
/* 66 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\taxaccount\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
