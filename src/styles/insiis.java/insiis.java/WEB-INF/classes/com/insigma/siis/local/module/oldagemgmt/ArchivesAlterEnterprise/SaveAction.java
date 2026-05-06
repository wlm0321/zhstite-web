/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.ArchivesAlterEnterprise;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.module.oldagemgmt.ArchivesAlterEnterprise.ArchivesAlterEnterpriseVS;
/*    */ import com.insigma.siis.local.module.oldagemgmt.ArchivesAlterEnterprise.OldAgeArchivesAlterEnterpriseFormDTO;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import org.apache.struts.action.ActionForm;
/*    */ import org.apache.struts.action.ActionForward;
/*    */ import org.apache.struts.action.ActionMapping;
/*    */ 
/*    */ public class SaveAction
/*    */   extends ActionSupport {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 19 */     HBSession sess = HBUtil.getHBSession();
/* 20 */     HBTransaction trans = null;
/*    */     try {
/* 22 */       OldAgeArchivesAlterEnterpriseFormDTO oldAgeArchivesAlterFormDTO = new OldAgeArchivesAlterEnterpriseFormDTO();
/* 23 */       BeanUtil.copyFormBeanToDTO(actionForm, oldAgeArchivesAlterFormDTO);
/*    */       
/* 25 */       trans = sess.beginTransaction();
/* 26 */       (new ArchivesAlterEnterpriseVS()).save(oldAgeArchivesAlterFormDTO);
/* 27 */       doSuccess(request, "ok", null);
/* 28 */       trans.commit();
/* 29 */     } catch (Exception e) {
/* 30 */       if (trans != null)
/* 31 */         trans.rollback(); 
/* 32 */       doError(request, e);
/*    */     } 
/* 34 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\ArchivesAlterEnterprise\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
