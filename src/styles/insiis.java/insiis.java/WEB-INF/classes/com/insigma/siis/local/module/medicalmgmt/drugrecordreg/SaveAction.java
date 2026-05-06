/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.drugrecordreg;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.module.medicalmgmt.drugrecordreg.DrugRecordRegDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.drugrecordreg.DrugRecordRegVS;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 28 */     HBSession sess = HBUtil.getHBSession();
/* 29 */     HBTransaction trans = null;
/*    */     try {
/* 31 */       DrugRecordRegDTO dto = new DrugRecordRegDTO();
/* 32 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 33 */       trans = sess.beginTransaction();
/* 34 */       if (dto.getMode().longValue() == 1L)
/* 35 */         (new DrugRecordRegVS()).save(dto); 
/* 36 */       if (dto.getMode().longValue() == 2L)
/* 37 */         (new DrugRecordRegVS()).save2(dto); 
/* 38 */       if (dto.getMode().longValue() == 3L)
/* 39 */         (new DrugRecordRegVS()).save3(dto); 
/* 40 */       doSuccess(request, "ok", null);
/* 41 */       trans.commit();
/* 42 */     } catch (Exception e) {
/* 43 */       if (trans != null)
/* 44 */         trans.rollback(); 
/* 45 */       doError(request, e);
/*    */     } 
/* 47 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\drugrecordreg\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
