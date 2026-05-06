/*    */ package WEB.com.insigma.siis.local.module.common.search;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.business.common.search.DiseaseInfoDTO;
/*    */ import com.insigma.siis.local.module.common.search.IntelligentSearchVS;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import org.apache.struts.action.ActionForm;
/*    */ import org.apache.struts.action.ActionForward;
/*    */ import org.apache.struts.action.ActionMapping;
/*    */ 
/*    */ 
/*    */ public class GetDiseaseInfoByCodeAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward getDiseaseInfoByCode(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 18 */       String aka120 = request.getParameter("aka120");
/* 19 */       DiseaseInfoDTO ret = (new IntelligentSearchVS()).getDiseaseInfoByCode(aka120);
/* 20 */       doSuccess(request, ret);
/* 21 */     } catch (Exception e) {
/* 22 */       doError(request, e);
/*    */     } 
/* 24 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\common\search\GetDiseaseInfoByCodeAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
