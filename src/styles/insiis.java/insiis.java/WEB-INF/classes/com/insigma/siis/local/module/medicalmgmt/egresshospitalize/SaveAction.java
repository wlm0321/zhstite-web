/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.egresshospitalize;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EgressHospitalizeDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.egresshospitalize.EgressHospitalizeVS;
/*    */ import com.insigma.siis.local.util.CopyEventBeanExtends;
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
/* 38 */       EgressHospitalizeDTO ehDTO = new EgressHospitalizeDTO();
/*    */       
/* 40 */       CopyEventBeanExtends.copy(actionForm, ehDTO);
/* 41 */       trans = sess.beginTransaction();
/*    */       
/* 43 */       doSuccess(request, "ok", (
/* 44 */           new EgressHospitalizeVS()).save(ehDTO));
/* 45 */       trans.commit();
/* 46 */     } catch (Exception e) {
/* 47 */       if (trans != null)
/* 48 */         trans.rollback(); 
/* 49 */       doError(request, e);
/*    */     } 
/* 51 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\egresshospitalize\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
