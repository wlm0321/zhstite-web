/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.enterprisesteacheradjustwages;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.module.oldagemgmt.enterprisesteacheradjustwages.enterprisesteacheradjustwagesDto;
/*    */ import com.insigma.siis.local.module.oldagemgmt.enterprisesteacheradjustwages.enterprisesteacheradjustwagesDtoo;
/*    */ import com.insigma.siis.local.module.oldagemgmt.enterprisesteacheradjustwages.enterprisesteacheradjustwagesForm;
/*    */ import com.insigma.siis.local.module.oldagemgmt.enterprisesteacheradjustwages.enterprisesteacheradjustwagesVS;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 34 */     HBSession sess = HBUtil.getHBSession();
/* 35 */     HBTransaction trans = null;
/*    */     try {
/* 37 */       enterprisesteacheradjustwagesDtoo dtoo = new enterprisesteacheradjustwagesDtoo();
/* 38 */       BeanUtil.copyFormBeanToDTO(actionForm, dtoo);
/*    */       
/* 40 */       List<enterprisesteacheradjustwagesDto> list = new ArrayList<enterprisesteacheradjustwagesDto>();
/* 41 */       JSONArray jList = JSONArray.fromObject(((enterprisesteacheradjustwagesForm)actionForm).getGrid2Data());
/* 42 */       for (int i = 0; i < jList.size(); i++) {
/* 43 */         JSONObject jo = jList.getJSONObject(i);
/*    */         
/* 45 */         enterprisesteacheradjustwagesDto a = new enterprisesteacheradjustwagesDto();
/* 46 */         a.setAaa036(jo.getString("aaa036"));
/* 47 */         a.setAaa037(jo.getString("aaa037"));
/*    */         
/* 49 */         list.add(a);
/*    */       } 
/* 51 */       dtoo.setGrid2Data(list);
/*    */ 
/*    */ 
/*    */       
/* 55 */       trans = sess.beginTransaction();
/* 56 */       doSuccess(request, "ok", (
/* 57 */           new enterprisesteacheradjustwagesVS()).save(dtoo));
/* 58 */       trans.commit();
/* 59 */     } catch (Exception e) {
/* 60 */       if (trans != null)
/* 61 */         trans.rollback(); 
/* 62 */       doError(request, e);
/*    */     } 
/* 64 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\enterprisesteacheradjustwages\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
