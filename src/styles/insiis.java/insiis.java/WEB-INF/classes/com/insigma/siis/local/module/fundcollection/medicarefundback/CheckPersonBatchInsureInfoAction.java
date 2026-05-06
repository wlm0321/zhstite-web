/*    */ package WEB.com.insigma.siis.local.module.fundcollection.medicarefundback;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.fundcollection.medicarefundback.MedicareFundBackVS;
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
/*    */ public class CheckPersonBatchInsureInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward checkPersonBatchInsureInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 31 */       String ac01Data = jsonObject.getString("ac01Data");
/* 32 */       String aaa121 = jsonObject.getString("aaa121");
/* 33 */       Double aaa122 = new Double(jsonObject.getDouble("aaa122"));
/* 34 */       Double aaa123 = new Double(jsonObject.getDouble("aaa123"));
/* 35 */       Double aic020 = new Double(jsonObject.getDouble("aic020"));
/* 36 */       Long aae002 = new Long(jsonObject.getLong("aae002"));
/* 37 */       Object ret = (new MedicareFundBackVS()).checkPersonBatchInsureInfo(
/* 38 */           ac01Data, aaa121, aaa122, aaa123, aic020, aae002);
/* 39 */       doSuccess(request, "ok", ret);
/* 40 */     } catch (Exception e) {
/* 41 */       doError(request, e);
/*    */     } 
/* 43 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\medicarefundback\CheckPersonBatchInsureInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
