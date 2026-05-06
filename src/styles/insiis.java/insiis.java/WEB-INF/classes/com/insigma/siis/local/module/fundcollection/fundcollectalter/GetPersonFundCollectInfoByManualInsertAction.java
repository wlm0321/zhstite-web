/*    */ package WEB.com.insigma.siis.local.module.fundcollection.fundcollectalter;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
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
/*    */ public class GetPersonFundCollectInfoByManualInsertAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getPersonFundCollectInfoByManualInsert(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 28 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 29 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 30 */       Long aac001 = new Long(jsonObject.getLong("aac001"));
/* 31 */       String aae140 = jsonObject.getString("aae140");
/* 32 */       Double aae180 = new Double(jsonObject.getDouble("aae180"));
/* 33 */       Long aaz289 = new Long(jsonObject.getLong("aaz289"));
/* 34 */       String aab033 = jsonObject.getString("aab033");
/* 35 */       Long aae041 = new Long(jsonObject.getLong("aae041"));
/* 36 */       Long aae042 = new Long(jsonObject.getLong("aae042"));
/* 37 */       String eac002 = jsonObject.getString("eac002");
/* 38 */       String aae078 = jsonObject.getString("aae078");
/* 39 */       String aaa115 = jsonObject.getString("aaa115");
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     }
/* 45 */     catch (Exception e) {
/* 46 */       doError(request, e);
/*    */     } 
/* 48 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\fundcollectalter\GetPersonFundCollectInfoByManualInsertAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
