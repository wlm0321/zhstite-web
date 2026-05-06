/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.examexpensereturn;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.module.medicalmgmt.examexpensereturn.ExamExpenseReturnDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.examexpensereturn.ExamExpenseReturnVS;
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
/*    */ public class ExamReturnAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward examReturn(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 26 */     HBSession sess = HBUtil.getHBSession();
/* 27 */     HBTransaction trans = null;
/*    */     try {
/* 29 */       ExamExpenseReturnDTO examDTO = new ExamExpenseReturnDTO();
/* 30 */       BeanUtil.copyFormBeanToDTO(actionForm, examDTO);
/* 31 */       trans = sess.beginTransaction();
/* 32 */       (new ExamExpenseReturnVS()).examReturn(examDTO);
/* 33 */       doSuccess(request, "ok", null);
/* 34 */       trans.commit();
/* 35 */     } catch (Exception e) {
/* 36 */       if (trans != null)
/* 37 */         trans.rollback(); 
/* 38 */       doError(request, e);
/*    */     } 
/* 40 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\examexpensereturn\ExamReturnAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
