/*    */ package WEB.com.insigma.siis.local.module.accoutmgmt.medaccountadjust;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*    */ import com.insigma.siis.local.module.accoutmgmt.medaccountadjust.UnitsMedadjustApplyDTO;
/*    */ import com.insigma.siis.local.module.accoutmgmt.medaccountadjust.UnitsMedadjustApplyForm;
/*    */ import com.insigma.siis.local.module.accoutmgmt.medaccountadjust.UnitsMedadjustApplyVS;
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
/*    */ 
/*    */ public class UnitsAccountSaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward UnitsAccountSave(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 35 */     HBSession sess = HBUtil.getHBSession();
/* 36 */     HBTransaction trans = null;
/*    */     try {
/* 38 */       UnitsMedadjustApplyDTO savedto = new UnitsMedadjustApplyDTO();
/* 39 */       BeanUtil.copyFormBeanToDTO(actionForm, savedto);
/* 40 */       List<BatchInsureAndTerminateDTO> ac20Lst = new ArrayList<BatchInsureAndTerminateDTO>();
/* 41 */       JSONArray jList1 = JSONArray.fromObject(((UnitsMedadjustApplyForm)actionForm).getAc01Data());
/* 42 */       for (int i = 0; i < jList1.size(); i++) {
/* 43 */         JSONObject jo = jList1.getJSONObject(i);
/* 44 */         boolean checked = jo.getBoolean("check");
/* 45 */         if (checked) {
/* 46 */           BatchInsureAndTerminateDTO ac20 = new BatchInsureAndTerminateDTO();
/* 47 */           ac20.setEzd001(jo.getString("ezd001"));
/* 48 */           ac20.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 49 */           ac20.setAae023(jo.getString("aae023"));
/* 50 */           ac20Lst.add(ac20);
/*    */         } 
/*    */       } 
/* 53 */       savedto.setAc20Lst(ac20Lst);
/* 54 */       trans = sess.beginTransaction();
/* 55 */       (new UnitsMedadjustApplyVS()).UnitsAccountSave(savedto);
/* 56 */       doSuccess(request, "ok", null);
/* 57 */       trans.commit();
/* 58 */     } catch (Exception e) {
/* 59 */       if (trans != null)
/* 60 */         trans.rollback(); 
/* 61 */       doError(request, e);
/*    */     } 
/* 63 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\medaccountadjust\UnitsAccountSaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
