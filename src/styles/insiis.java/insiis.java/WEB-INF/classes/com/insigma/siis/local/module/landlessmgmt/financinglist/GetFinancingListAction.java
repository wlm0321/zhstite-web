/*    */ package WEB.com.insigma.siis.local.module.landlessmgmt.financinglist;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.landlessmgmt.financinglist.FinancingVS;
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
/*    */ public class GetFinancingListAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getFinancingList(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 30 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 31 */       String aac147 = jsonObject.getString("aac147");
/* 32 */       String aab301 = jsonObject.getString("aab301");
/* 33 */       String aaf013 = jsonObject.getString("aaf013");
/* 34 */       String aaf030 = jsonObject.getString("aaf030");
/* 35 */       String bac150 = jsonObject.getString("bac150");
/* 36 */       String bab107 = jsonObject.getString("bab107");
/* 37 */       String sfcz = jsonObject.getString("sfcz");
/* 38 */       Object ret = (new FinancingVS()).getFinancingList(aac147, aab301, 
/* 39 */           aaf013, aaf030, bac150, bab107, sfcz);
/* 40 */       doSuccess(request, "ok", ret);
/* 41 */     } catch (Exception e) {
/* 42 */       doError(request, e);
/*    */     } 
/* 44 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\financinglist\GetFinancingListAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
