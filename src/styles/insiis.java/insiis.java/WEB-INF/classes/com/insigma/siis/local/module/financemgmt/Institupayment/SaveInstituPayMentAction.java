/*    */ package WEB.com.insigma.siis.local.module.financemgmt.Institupayment;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.financemgmt.Institupayment.InstituPayMentDTO;
/*    */ import com.insigma.siis.local.module.financemgmt.Institupayment.InstituPayMentForm;
/*    */ import com.insigma.siis.local.module.financemgmt.Institupayment.InstituPayMentVS;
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
/*    */ public class SaveInstituPayMentAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward saveInstituPayMent(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 40 */     HBSession sess = HBUtil.getHBSession();
/* 41 */     HBTransaction trans = null;
/*    */     try {
/* 43 */       InstituPayMentDTO dto = new InstituPayMentDTO();
/* 44 */       InstituPayMentForm form = (InstituPayMentForm)actionForm;
/* 45 */       CopyIgnoreProperty.copy(form, dto);
/* 46 */       dto.setEad131(DateUtil.stringToDate(form.getEad131(), "yyyy-MM-dd"));
/* 47 */       JSONArray jList = JSONArray.fromObject(form.getAd11listData());
/* 48 */       List<Long> list = new LinkedList<Long>();
/* 49 */       for (int i = 0; i < jList.size(); i++) {
/* 50 */         JSONObject jObj = jList.getJSONObject(i);
/* 51 */         boolean checked = jObj.getBoolean("check");
/* 52 */         if (checked && 
/* 53 */           jObj.getString("aae117").trim().equals("0")) {
/* 54 */           list.add(Long.valueOf(jObj.getLong("ead001")));
/*    */         }
/*    */       } 
/* 57 */       dto.setEad001_s(list);
/* 58 */       trans = sess.beginTransaction();
/* 59 */       doSuccess(request, "ok", (new InstituPayMentVS()).saveInstituPayMent(dto));
/* 60 */       trans.commit();
/* 61 */     } catch (Exception e) {
/* 62 */       if (trans != null)
/* 63 */         trans.rollback(); 
/* 64 */       doError(request, e);
/*    */     } 
/* 66 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\Institupayment\SaveInstituPayMentAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
