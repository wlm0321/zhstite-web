/*    */ package WEB.com.insigma.siis.local.module.common.feereleasecal;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.MedDTO;
/*    */ import com.insigma.siis.local.module.common.feereleasecal.RetiredFeeReleaseCalVS;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import net.sf.json.JSONObject;
/*    */ import net.sf.json.JSONSerializer;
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
/*    */ public class QueryByRetireAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward queryByRetire(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 32 */     HBSession sess = HBUtil.getHBSession();
/* 33 */     HBTransaction trans = null;
/*    */     try {
/* 35 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 36 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 37 */       trans = sess.beginTransaction();
/* 38 */       MedDTO dto = (MedDTO)JSONObject.toBean(jsonObject
/* 39 */           .getJSONObject("medDTO"), MedDTO.class);
/*    */       
/* 41 */       Object ret = (new RetiredFeeReleaseCalVS()).queryByRetire(dto);
/* 42 */       doSuccess(request, "ok", ret);
/* 43 */       trans.commit();
/* 44 */     } catch (Exception e) {
/* 45 */       if (trans != null)
/* 46 */         trans.rollback(); 
/* 47 */       doError(request, e);
/*    */     } 
/* 49 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\common\feereleasecal\QueryByRetireAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
