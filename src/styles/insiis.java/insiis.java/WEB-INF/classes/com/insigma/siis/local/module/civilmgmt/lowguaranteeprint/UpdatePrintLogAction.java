/*    */ package WEB.com.insigma.siis.local.module.civilmgmt.lowguaranteeprint;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.civilmgmt.entity.Hkcp;
/*    */ import com.insigma.siis.local.module.civilmgmt.lowguaranteeprint.LowGuaranteePrintVS;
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
/*    */ public class UpdatePrintLogAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward updatePrintLog(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 29 */     HBSession sess = HBUtil.getHBSession();
/* 30 */     HBTransaction trans = null;
/*    */     try {
/* 32 */       String hkc001 = new String();
/* 33 */       Hkcp hkcp = new Hkcp();
/* 34 */       BeanUtil.copyFormBeanToDTO(actionForm, hkcp);
/* 35 */       hkc001 = hkcp.getHkc001().toString();
/* 36 */       trans = sess.beginTransaction();
/* 37 */       (new LowGuaranteePrintVS()).updatePrintLog(hkc001);
/* 38 */       doSuccess(request, "ok", null);
/* 39 */       trans.commit();
/* 40 */     } catch (Exception e) {
/* 41 */       if (trans != null)
/* 42 */         trans.rollback(); 
/* 43 */       doError(request, e);
/*    */     } 
/* 45 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\lowguaranteeprint\UpdatePrintLogAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
