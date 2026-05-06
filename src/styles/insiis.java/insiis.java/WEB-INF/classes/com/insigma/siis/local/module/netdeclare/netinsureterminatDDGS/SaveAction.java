/*    */ package WEB.com.insigma.siis.local.module.netdeclare.netinsureterminatDDGS;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.netdeclare.bs.NetInsureTerminatDDGSDTO;
/*    */ import com.insigma.siis.local.module.netdeclare.netinsureterminatDDGS.NetInsureTerminatDDGSVS;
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
/* 32 */       NetInsureTerminatDDGSDTO dto = new NetInsureTerminatDDGSDTO();
/* 33 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 34 */       trans = sess.beginTransaction();
/* 35 */       if (dto.getBiaoji().equals("1")) {
/* 36 */         (new NetInsureTerminatDDGSVS()).save(dto);
/*    */       }
/* 38 */       if (dto.getBiaoji().equals("2")) {
/* 39 */         (new NetInsureTerminatDDGSVS()).saveFail(dto);
/*    */       }
/* 41 */       doSuccess(request, "ok", null);
/* 42 */       trans.commit();
/* 43 */     } catch (Exception e) {
/* 44 */       if (trans != null)
/* 45 */         trans.rollback(); 
/* 46 */       doError(request, e);
/*    */     } 
/* 48 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netinsureterminatDDGS\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
