/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.psespdiseasemgmt;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.EspDiseaseCatalogDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.psespdiseasemgmt.PsEspDiseaseMgmtVS;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DoAddAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward doAdd(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 36 */     HBSession sess = HBUtil.getHBSession();
/* 37 */     HBTransaction trans = null;
/*    */     try {
/* 39 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 40 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 41 */       EspDiseaseCatalogDTO edcDTO = 
/* 42 */         (EspDiseaseCatalogDTO)JSONObject.toBean(jsonObject.getJSONObject("edcDTO"), 
/* 43 */           EspDiseaseCatalogDTO.class);
/* 44 */       trans = sess.beginTransaction();
/* 45 */       (new PsEspDiseaseMgmtVS()).doAdd(edcDTO);
/* 46 */       Object ret = null;
/* 47 */       doSuccess(request, "ok", ret);
/* 48 */       trans.commit();
/* 49 */     } catch (Exception e) {
/* 50 */       if (trans != null)
/* 51 */         trans.rollback(); 
/* 52 */       doError(request, e);
/*    */     } 
/* 54 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\psespdiseasemgmt\DoAddAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
