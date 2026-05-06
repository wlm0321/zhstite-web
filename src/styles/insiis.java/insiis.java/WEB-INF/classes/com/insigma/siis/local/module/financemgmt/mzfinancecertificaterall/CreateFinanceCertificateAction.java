/*    */ package WEB.com.insigma.siis.local.module.financemgmt.mzfinancecertificaterall;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.finance.bs.CreateFinanceCertificateDTO;
/*    */ import com.insigma.siis.local.module.financemgmt.mzfinancecertificaterall.MzFinanceCertificateAllForm;
/*    */ import com.insigma.siis.local.module.financemgmt.mzfinancecertificaterall.MzFinanceCertificateAllVS;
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
/*    */ public class CreateFinanceCertificateAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward CreateFinanceCertificate(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 33 */     HBSession sess = HBUtil.getHBSession();
/* 34 */     HBTransaction trans = null;
/*    */     try {
/* 36 */       CreateFinanceCertificateDTO dto = new CreateFinanceCertificateDTO();
/* 37 */       MzFinanceCertificateAllForm form = (MzFinanceCertificateAllForm)actionForm;
/* 38 */       dto.setEad005(form.getEad005());
/* 39 */       dto.setEad153(Long.valueOf(form.getEad153()));
/* 40 */       dto.setEad154(form.getEad154());
/* 41 */       ArrayList<Long> arraylist = new ArrayList<Long>();
/* 42 */       JSONArray jList = JSONArray.fromObject(form.getAd13listsData());
/* 43 */       for (int i = 0; i < jList.size(); i++) {
/* 44 */         JSONObject jObj = jList.getJSONObject(i);
/* 45 */         if (jObj.containsKey("ead028"))
/* 46 */           arraylist.add(Long.valueOf(jObj.getLong("ead028"))); 
/*    */       } 
/* 48 */       dto.setList(arraylist);
/* 49 */       trans = sess.beginTransaction();
/* 50 */       doSuccess(request, "ok", (
/* 51 */           new MzFinanceCertificateAllVS()).CreateFinanceCertificate(dto));
/* 52 */       trans.commit();
/* 53 */     } catch (Exception e) {
/* 54 */       if (trans != null)
/* 55 */         trans.rollback(); 
/* 56 */       doError(request, e);
/*    */     } 
/* 58 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\mzfinancecertificaterall\CreateFinanceCertificateAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
