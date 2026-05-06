/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.batchinsureadd;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.batchinsureadd.BatchInsureAddForm;
/*    */ import com.insigma.siis.local.module.insuredmgmt.batchinsureadd.BatchInsureAddVS;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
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
/* 34 */     HBSession sess = HBUtil.getHBSession();
/* 35 */     HBTransaction trans = null;
/*    */     try {
/* 37 */       ArchiveregDTO archiveregDto = new ArchiveregDTO();
/* 38 */       CopyIgnoreProperty.copy(actionForm, archiveregDto);
/* 39 */       String payBaseFalg = ((BatchInsureAddForm)actionForm).getPayBaseFlag();
/* 40 */       trans = sess.beginTransaction();
/* 41 */       (new BatchInsureAddVS()).save(archiveregDto, payBaseFalg);
/* 42 */       doSuccess(request, "ok", null);
/* 43 */       trans.commit();
/* 44 */     } catch (Exception e) {
/* 45 */       if (trans != null)
/* 46 */         trans.rollback(); 
/* 47 */       doError(request, e);
/*    */     } 
/* 49 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\batchinsureadd\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
