/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.jbpaymentapproved;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.Ac65DTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbpaymentapproved.JBPaymentApprovedDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbpaymentapproved.JBPaymentApprovedForm;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbpaymentapproved.JBPaymentApprovedVS;
/*    */ import java.util.ArrayList;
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
/*    */     try {
/* 39 */       JBPaymentApprovedDTO FundCalcDTO = new JBPaymentApprovedDTO();
/* 40 */       BeanUtil.copyFormBeanToDTO(actionForm, FundCalcDTO);
/* 41 */       List<Ac65DTO> gridlist = new ArrayList<Ac65DTO>();
/* 42 */       JSONArray jList = JSONArray.fromObject(((JBPaymentApprovedForm)actionForm).getGridData());
/* 43 */       for (int i = 0; i < jList.size(); i++) {
/* 44 */         JSONObject jObj = jList.getJSONObject(i);
/* 45 */         if (jObj.getBoolean("check")) {
/* 46 */           Ac65DTO dto = new Ac65DTO();
/* 47 */           dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 48 */           dto.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/* 49 */           dto.setAaz157(Long.valueOf(jObj.getLong("aaz157")));
/* 50 */           dto.setAaz159(Long.valueOf(jObj.getLong("aaz159")));
/* 51 */           dto.setAaz289(Long.valueOf(jObj.getLong("aaz289")));
/* 52 */           dto.setAac006(Long.valueOf(jObj.getLong("aac006")));
/*    */           
/* 54 */           dto.setAae140(jObj.getString("aae140"));
/* 55 */           dto.setEac001(jObj.getString("eac001"));
/* 56 */           dto.setAac004(jObj.getString("aac004"));
/* 57 */           dto.setAab033(jObj.getString("aab033"));
/* 58 */           dto.setEac066(jObj.getString("eac066"));
/* 59 */           dto.setAac013(jObj.getString("aac013"));
/* 60 */           dto.setEzd001(jObj.getString("ezd001"));
/* 61 */           gridlist.add(dto);
/*    */         } 
/*    */       } 
/* 64 */       FundCalcDTO.setGridDataList(gridlist);
/* 65 */       trans = sess.beginTransaction();
/*    */       
/* 67 */       doSuccess(request, "ok", (new JBPaymentApprovedVS()).save(FundCalcDTO));
/* 68 */       trans.commit();
/* 69 */     } catch (Exception e) {
/* 70 */       if (trans != null)
/* 71 */         trans.rollback(); 
/* 72 */       doError(request, e);
/*    */     } 
/* 74 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\jbpaymentapproved\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
