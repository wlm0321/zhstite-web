/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.treatmentofstaffenjoythetimechange;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.TreatmentOfStaffenjoyTheTimeChangeDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.treatmentofstaffenjoythetimechange.TreatmentOfStaffenjoyTheTimeChangeVS;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 29 */     HBSession sess = HBUtil.getHBSession();
/* 30 */     HBTransaction trans = null;
/*    */     try {
/* 32 */       TreatmentOfStaffenjoyTheTimeChangeDTO ChangeDTO = new TreatmentOfStaffenjoyTheTimeChangeDTO();
/* 33 */       BeanUtil.copyFormBeanToDTO(actionForm, ChangeDTO);
/* 34 */       trans = sess.beginTransaction();
/* 35 */       (new TreatmentOfStaffenjoyTheTimeChangeVS()).save(ChangeDTO);
/* 36 */       doSuccess(request, "ok", null);
/* 37 */       trans.commit();
/* 38 */     } catch (Exception e) {
/* 39 */       if (trans != null)
/* 40 */         trans.rollback(); 
/* 41 */       doError(request, e);
/*    */     } 
/* 43 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\treatmentofstaffenjoythetimechange\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
