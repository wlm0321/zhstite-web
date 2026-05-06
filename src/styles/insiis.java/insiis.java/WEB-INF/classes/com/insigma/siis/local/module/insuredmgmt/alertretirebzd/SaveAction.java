/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.alertretirebzd;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.AlertRetireDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.RetireInfoDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.alertretire.AlertRetireForm;
/*    */ import com.insigma.siis.local.module.insuredmgmt.alertretire.AlertRetireVS;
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
/* 43 */     HBSession sess = HBUtil.getHBSession();
/* 44 */     HBTransaction trans = null;
/*    */     try {
/* 46 */       AlertRetireDTO savedto = new AlertRetireDTO();
/* 47 */       BeanUtil.copyFormBeanToDTO(actionForm, savedto);
/* 48 */       List<RetireInfoDTO> gridlist = new ArrayList<RetireInfoDTO>();
/* 49 */       JSONArray jList = JSONArray.fromObject(((AlertRetireForm)actionForm).getAb02Data());
/* 50 */       for (int i = 0; i < jList.size(); i++) {
/* 51 */         JSONObject jo = jList.getJSONObject(i);
/* 52 */         boolean checked = jo.getBoolean("check");
/* 53 */         if (checked) {
/* 54 */           RetireInfoDTO dto = new RetireInfoDTO();
/* 55 */           dto.setAaz159(Long.valueOf(jo.getLong("aaz159")));
/* 56 */           dto.setAae140(jo.getString("aae140"));
/* 57 */           dto.setAac008(jo.getString("aac008"));
/* 58 */           dto.setAab033(jo.getString("eac086"));
/* 59 */           dto.setEac070(jo.getString("eac070"));
/* 60 */           dto.setAaz001(Long.valueOf(jo.getLong("aaz001")));
/* 61 */           gridlist.add(dto);
/*    */         } 
/*    */       } 
/* 64 */       savedto.setAb02List(gridlist);
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 69 */       trans = sess.beginTransaction();
/* 70 */       doSuccess(request, "ok", (new AlertRetireVS()).save(savedto));
/* 71 */       trans.commit();
/* 72 */     } catch (Exception e) {
/* 73 */       if (trans != null)
/* 74 */         trans.rollback(); 
/* 75 */       doError(request, e);
/*    */     } 
/* 77 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\alertretirebzd\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
