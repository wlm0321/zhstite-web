/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.changhaiyiyuanmulupipei;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.ChangHaiPiPeiDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.changhaiyiyuanmulupipei.ChangHaiYiYuanMuLuPiPeiVS;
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
/*    */ public class SaveToDateAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward saveToDate(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 34 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 35 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 36 */       ChangHaiPiPeiDTO dto = (ChangHaiPiPeiDTO)JSONObject.toBean(
/* 37 */           jsonObject.getJSONObject("dto"), ChangHaiPiPeiDTO.class);
/* 38 */       (new ChangHaiYiYuanMuLuPiPeiVS()).saveToDate(dto);
/* 39 */       Object ret = null;
/* 40 */       doSuccess(request, "ok", ret);
/* 41 */     } catch (Exception e) {
/* 42 */       doError(request, e);
/*    */     } 
/* 44 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\changhaiyiyuanmulupipei\SaveToDateAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
