/*    */ package WEB.com.insigma.siis.local.module.financemgmt.financecertificate;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.finance.bs.CreateFinanceCertificateDTO;
/*    */ import com.insigma.siis.local.module.financemgmt.financecertificate.CreateFinanceCertificateForm;
/*    */ import com.insigma.siis.local.module.financemgmt.financecertificate.FinanceCertificateVS;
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
/*    */ public class CreateFinanceCertificateAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward CreateFinanceCertificate(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 25 */     HBSession sess = HBUtil.getHBSession();
/* 26 */     HBTransaction trans = null;
/*    */     try {
/* 28 */       CreateFinanceCertificateDTO dto = new CreateFinanceCertificateDTO();
/* 29 */       CreateFinanceCertificateForm form = (CreateFinanceCertificateForm)actionForm;
/* 30 */       dto.setEad005(form.getEad005());
/* 31 */       dto.setEad153(Long.valueOf(form.getEad153()));
/* 32 */       dto.setEad154(form.getEad154());
/* 33 */       ArrayList<Long> arraylist = new ArrayList<Long>();
/* 34 */       JSONArray jList = JSONArray.fromObject(form.getAd13listsData());
/* 35 */       for (int i = 0; i < jList.size(); i++) {
/* 36 */         JSONObject jObj = jList.getJSONObject(i);
/* 37 */         if (jObj.containsKey("ead028"))
/* 38 */           arraylist.add(Long.valueOf(jObj.getLong("ead028"))); 
/*    */       } 
/* 40 */       dto.setList(arraylist);
/* 41 */       trans = sess.beginTransaction();
/* 42 */       doSuccess(request, "ok", (
/* 43 */           new FinanceCertificateVS()).CreateFinanceCertificate(dto));
/* 44 */       trans.commit();
/* 45 */     } catch (Exception e) {
/* 46 */       if (trans != null)
/* 47 */         trans.rollback(); 
/* 48 */       doError(request, e);
/*    */     } 
/* 50 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\financecertificate\CreateFinanceCertificateAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
