/*    */ package WEB.com.insigma.siis.local.module.civilmgmt.allaroundfamilyquery;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustDTO;
/*    */ import com.insigma.siis.local.module.civilmgmt.allaroundfamilyquery.AllAroundFamilyQueryVS;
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
/*    */ public class PatchUpSQLAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward patchUpSQL(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 34 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 35 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 36 */       BatchAdjustDTO batchAdjustDTO = (BatchAdjustDTO)JSONObject.toBean(
/* 37 */           jsonObject.getJSONObject("batchAdjustDTO"), 
/* 38 */           BatchAdjustDTO.class);
/* 39 */       String ret = (new AllAroundFamilyQueryVS())
/* 40 */         .patchUpSQL(batchAdjustDTO);
/* 41 */       doSuccess(request, "ok", ret);
/* 42 */     } catch (Exception e) {
/* 43 */       doError(request, e);
/*    */     } 
/* 45 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\allaroundfamilyquery\PatchUpSQLAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
