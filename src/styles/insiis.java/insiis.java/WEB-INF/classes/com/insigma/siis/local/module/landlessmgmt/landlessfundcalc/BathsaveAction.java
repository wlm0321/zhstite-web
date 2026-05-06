/*    */ package WEB.com.insigma.siis.local.module.landlessmgmt.landlessfundcalc;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ac01DataDTO;
/*    */ import com.insigma.siis.local.module.landlessmgmt.landlessfundcalc.BathAlertretireDTO;
/*    */ import com.insigma.siis.local.module.landlessmgmt.landlessfundcalc.BathAlertretireForm;
/*    */ import com.insigma.siis.local.module.landlessmgmt.landlessfundcalc.BathAlertretireVS;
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
/*    */ public class BathsaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward bathsave(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 35 */     HBSession sess = HBUtil.getHBSession();
/* 36 */     HBTransaction trans = null;
/*    */     try {
/* 38 */       BathAlertretireDTO dto = new BathAlertretireDTO();
/* 39 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 40 */       List<Ac01DataDTO> ac01list = new ArrayList<Ac01DataDTO>();
/* 41 */       JSONArray jList = JSONArray.fromObject(((BathAlertretireForm)actionForm).getAc01Data());
/* 42 */       for (int i = 0; i < jList.size(); i++) {
/* 43 */         JSONObject jo = jList.getJSONObject(i);
/* 44 */         boolean checked = jo.getBoolean("check");
/* 45 */         if (checked) {
/* 46 */           Ac01DataDTO ac01 = new Ac01DataDTO();
/* 47 */           ac01.setAac003(jo.getString("aac003"));
/* 48 */           ac01.setAae135(jo.getString("aae135"));
/* 49 */           ac01.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 50 */           ac01.setAaz159(Long.valueOf(jo.getLong("aaz159")));
/* 51 */           ac01list.add(ac01);
/*    */         } 
/*    */       } 
/* 54 */       dto.setAc01Data(ac01list);
/* 55 */       trans = sess.beginTransaction();
/* 56 */       (new BathAlertretireVS()).bathsave(dto);
/* 57 */       doSuccess(request, "ok", null);
/* 58 */       trans.commit();
/* 59 */     } catch (Exception e) {
/* 60 */       if (trans != null)
/* 61 */         trans.rollback(); 
/* 62 */       doError(request, e);
/*    */     } 
/* 64 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\landlessfundcalc\BathsaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
