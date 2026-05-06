/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.kmnreg;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.KmnRegDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.kmnreg.KmnRegVS;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 34 */     HBSession sess = HBUtil.getHBSession();
/* 35 */     HBTransaction trans = null;
/*    */     try {
/* 37 */       KmnRegDTO kmndto = new KmnRegDTO();
/* 38 */       BeanUtil.copyFormBeanToDTO(actionForm, kmndto);
/* 39 */       trans = sess.beginTransaction();
/* 40 */       if (!"".equals(kmndto.getAae030()) && kmndto.getAae030() != null) {
/* 41 */         kmndto.setAae030(kmndto.getAae030().replace("-", ""));
/*    */       }
/* 43 */       if (!"".equals(kmndto.getAae031()) && kmndto.getAae031() != null) {
/* 44 */         kmndto.setAae031(kmndto.getAae031().replace("-", ""));
/*    */       } else {
/*    */         
/* 47 */         kmndto.setAae031("99999999");
/*    */       } 
/* 49 */       if (kmndto.getMode().longValue() == 1L) {
/* 50 */         (new KmnRegVS()).save(kmndto);
/*    */       }
/* 52 */       if (kmndto.getMode().longValue() == 2L) {
/* 53 */         (new KmnRegVS()).save2(kmndto);
/*    */       }
/* 55 */       if (kmndto.getMode().longValue() == 3L) {
/* 56 */         (new KmnRegVS()).save3(kmndto);
/*    */       }
/* 58 */       doSuccess(request, "ok", null);
/* 59 */       trans.commit();
/* 60 */     } catch (Exception e) {
/* 61 */       if (trans != null)
/* 62 */         trans.rollback(); 
/* 63 */       doError(request, e);
/*    */     } 
/* 65 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\kmnreg\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
