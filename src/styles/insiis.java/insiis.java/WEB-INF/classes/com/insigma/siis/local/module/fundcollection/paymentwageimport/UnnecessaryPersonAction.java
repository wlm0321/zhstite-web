/*    */ package WEB.com.insigma.siis.local.module.fundcollection.paymentwageimport;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.module.fundcollection.paymentwageimport.PaymentWageImportDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.paymentwageimport.PaymentWageImportVS;
/*    */ import java.util.List;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import net.sf.json.JSONArray;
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
/*    */ public class UnnecessaryPersonAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward unnecessaryPerson(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 31 */       String jsonstr = request.getParameter("_ODA_TRANSMIT_OBJECT");
/* 32 */       JSONObject jsonObject = (JSONObject)JSONSerializer.toJSON(jsonstr);
/* 33 */       JSONArray ac01List = (JSONArray)JSONObject.toBean(jsonObject
/* 34 */           .getJSONObject("ac01List"), JSONArray.class);
/* 35 */       List<PaymentWageImportDTO> dtolist = 
/* 36 */         (List<PaymentWageImportDTO>)JSONArray.toCollection(jsonObject.getJSONArray("dtolist"), 
/* 37 */           PaymentWageImportDTO.class);
/* 38 */       Object ret = (new PaymentWageImportVS()).unnecessaryPerson(ac01List, 
/* 39 */           dtolist);
/* 40 */       doSuccess(request, "ok", ret);
/* 41 */     } catch (Exception e) {
/* 42 */       doError(request, e);
/*    */     } 
/* 44 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\paymentwageimport\UnnecessaryPersonAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
