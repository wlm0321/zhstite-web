/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.bankCorporateDirectLinkage;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.module.medicalmgmt.bankCorporateDirectLinkage.QueryUnionBankNoDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.bankCorporateDirectLinkage.TransferAccountsVS;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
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
/*    */ public class QueryUnionBankNoAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward queryUnionBankNo(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*    */     try {
/* 29 */       QueryUnionBankNoDTO qubDTO = new QueryUnionBankNoDTO();
/* 30 */       BeanUtil.copyFormBeanToDTO(actionForm, qubDTO);
/* 31 */       doSuccess(request, "ok", (
/* 32 */           new TransferAccountsVS()).queryUnionBankNo(qubDTO));
/* 33 */     } catch (Exception e) {
/* 34 */       doError(request, e);
/*    */     } 
/* 36 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\bankCorporateDirectLinkage\QueryUnionBankNoAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
