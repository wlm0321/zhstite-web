/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.reimburseexpense;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedReiRegInfDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.reimburseexpense.ReiExpVS;
/*    */ import java.util.Date;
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
/*    */ public class SaveMedExpInfAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward saveMedExpInf(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 30 */     HBSession sess = HBUtil.getHBSession();
/* 31 */     Date aa1 = new Date();
/* 32 */     System.out.print(aa1.toString());
/* 33 */     HBTransaction trans = null;
/*    */     try {
/* 35 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 36 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 37 */       MedReiRegInfDTO mrriDTO = (MedReiRegInfDTO)JSONObject.toBean(
/* 38 */           jsonObject.getJSONObject("mrriDTO"), MedReiRegInfDTO.class);
/* 39 */       trans = sess.beginTransaction();
/* 40 */       Object ret = (new ReiExpVS()).saveMedExpInf(mrriDTO);
/* 41 */       Date aa11 = new Date();
/* 42 */       System.out.print(aa11.toString());
/* 43 */       doSuccess(request, "ok", ret);
/* 44 */       trans.commit();
/* 45 */     } catch (Exception e) {
/* 46 */       if (trans != null)
/* 47 */         trans.rollback(); 
/* 48 */       doError(request, e);
/*    */     } 
/* 50 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\reimburseexpense\SaveMedExpInfAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
