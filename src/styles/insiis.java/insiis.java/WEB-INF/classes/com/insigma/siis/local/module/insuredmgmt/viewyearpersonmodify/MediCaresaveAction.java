/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.viewyearpersonmodify;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.module.insuredmgmt.viewyearpersonmodify.MediCareDzHzDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.viewyearpersonmodify.MediCareDzHzForm;
/*    */ import com.insigma.siis.local.module.insuredmgmt.viewyearpersonmodify.MediCareSaveDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.viewyearpersonmodify.MedicareDzHzVS;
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
/*    */ public class MediCaresaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward MediCaresave(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 35 */     HBSession sess = HBUtil.getHBSession();
/* 36 */     HBTransaction trans = null;
/*    */     try {
/* 38 */       MediCareSaveDTO savedto = new MediCareSaveDTO();
/* 39 */       BeanUtil.copyFormBeanToDTO(actionForm, savedto);
/* 40 */       List<MediCareDzHzDTO> lst = new ArrayList<MediCareDzHzDTO>();
/* 41 */       JSONArray jList1 = JSONArray.fromObject(((MediCareDzHzForm)actionForm).getAc01Data());
/* 42 */       for (int i = 0; i < jList1.size(); i++) {
/* 43 */         JSONObject jo = jList1.getJSONObject(i);
/* 44 */         boolean checked = jo.getBoolean("check");
/* 45 */         if (checked) {
/* 46 */           MediCareDzHzDTO ac20 = new MediCareDzHzDTO();
/* 47 */           ac20.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 48 */           ac20.setAae022(jo.getString("aae022"));
/* 49 */           ac20.setAae035(Long.valueOf(jo.getLong("aae035")));
/* 50 */           lst.add(ac20);
/*    */         } 
/*    */       } 
/* 53 */       savedto.setAc01Data(lst);
/* 54 */       trans = sess.beginTransaction();
/* 55 */       doSuccess(request, "ok", (
/* 56 */           new MedicareDzHzVS()).MediCaresave(savedto));
/* 57 */       trans.commit();
/* 58 */     } catch (Exception e) {
/* 59 */       if (trans != null)
/* 60 */         trans.rollback(); 
/* 61 */       doError(request, e);
/*    */     } 
/* 63 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\viewyearpersonmodify\MediCaresaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
