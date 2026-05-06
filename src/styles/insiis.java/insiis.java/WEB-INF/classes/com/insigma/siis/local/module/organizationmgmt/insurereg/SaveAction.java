/*    */ package WEB.com.insigma.siis.local.module.organizationmgmt.insurereg;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*    */ import com.insigma.siis.local.common.Tax.TaxParam;
/*    */ import com.insigma.siis.local.common.Tax.TaxService;
/*    */ import com.insigma.siis.local.module.organizationmgmt.insurereg.InsureRegForm;
/*    */ import com.insigma.siis.local.module.organizationmgmt.insurereg.InsureRegVS;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 36 */     HBSession sess = HBUtil.getHBSession();
/* 37 */     HBTransaction trans = null;
/*    */     try {
/* 39 */       InsureRegForm action = (InsureRegForm)actionForm;
/* 40 */       SaveOrgInsDTO soidto = new SaveOrgInsDTO();
/* 41 */       CopyEventBeanExtends.copy(action, soidto);
/* 42 */       soidto.setAab001(action.getAab001_());
/* 43 */       soidto.setAab004(action.getAab004_());
/* 44 */       Long aaz002 = Long.valueOf(0L);
/* 45 */       trans = sess.beginTransaction();
/*    */       
/* 47 */       SaveOrgInsDTO dto = (new InsureRegVS()).save(soidto);
/* 48 */       doSuccess(request, "ok", dto);
/* 49 */       aaz002 = dto.getAaz002();
/*    */ 
/*    */       
/* 52 */       TaxService tax = new TaxService();
/* 53 */       trans.commit();
/* 54 */       if ("0".equals(soidto.getEab026()) && "0".equals(soidto.getEab014()))
/*    */       {
/*    */         
/* 57 */         trans = sess.beginTransaction();
/*    */         
/* 59 */         (new TaxParam()).getUnitRegs(soidto.getAaz001(), aaz002, "0");
/*    */         
/* 61 */         trans.commit();
/*    */ 
/*    */       
/*    */       }
/*    */ 
/*    */     
/*    */     }
/* 68 */     catch (Exception e) {
/* 69 */       if (trans != null)
/* 70 */         trans.rollback(); 
/* 71 */       doError(request, e);
/*    */     } 
/* 73 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\insurereg\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
