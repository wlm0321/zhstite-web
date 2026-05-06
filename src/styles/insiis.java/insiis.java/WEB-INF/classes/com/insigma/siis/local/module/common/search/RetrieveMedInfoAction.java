/*    */ package WEB.com.insigma.siis.local.module.common.search;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedInfoDTO;
/*    */ import com.insigma.siis.local.module.common.search.IntelligentSearchVS;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import org.apache.struts.action.ActionForm;
/*    */ import org.apache.struts.action.ActionForward;
/*    */ import org.apache.struts.action.ActionMapping;
/*    */ 
/*    */ 
/*    */ public class RetrieveMedInfoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward retrieveMedInfo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 18 */       String aac001 = request.getParameter("aac001");
/* 19 */       String eae020 = request.getParameter("eae020");
/* 20 */       if (eae020 == null || eae020.equals("")) {
/* 21 */         eae020 = "0";
/*    */       }
/* 23 */       String aae031 = request.getParameter("aae031");
/* 24 */       if (aae031 == null || aae031.equals("")) {
/* 25 */         aae031 = "0";
/*    */       }
/* 27 */       MedInfoDTO ret = (new IntelligentSearchVS()).retrieveMedInfo(new Long(aac001), eae020, aae031);
/* 28 */       doSuccess(request, ret);
/* 29 */     } catch (Exception e) {
/* 30 */       doError(request, e);
/*    */     } 
/* 32 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\common\search\RetrieveMedInfoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
