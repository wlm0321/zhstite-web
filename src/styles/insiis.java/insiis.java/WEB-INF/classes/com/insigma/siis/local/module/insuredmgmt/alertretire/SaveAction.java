/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.alertretire;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 41 */     HBSession sess = HBUtil.getHBSession();
/* 42 */     HBTransaction trans = null;
/*    */     try {
/* 44 */       AlertRetireDTO savedto = new AlertRetireDTO();
/* 45 */       BeanUtil.copyFormBeanToDTO(actionForm, savedto);
/* 46 */       List<RetireInfoDTO> gridlist = new ArrayList<RetireInfoDTO>();
/* 47 */       JSONArray jList = JSONArray.fromObject(((AlertRetireForm)actionForm).getAb02Data());
/* 48 */       for (int i = 0; i < jList.size(); i++) {
/* 49 */         JSONObject jo = jList.getJSONObject(i);
/* 50 */         boolean checked = jo.getBoolean("check");
/* 51 */         if (checked) {
/* 52 */           RetireInfoDTO dto = new RetireInfoDTO();
/* 53 */           dto.setAaz159(Long.valueOf(jo.getLong("aaz159")));
/* 54 */           dto.setAae140(jo.getString("aae140"));
/* 55 */           dto.setAac008(jo.getString("aac008"));
/* 56 */           dto.setAab033(jo.getString("eac086"));
/* 57 */           dto.setEac070(jo.getString("eac070"));
/* 58 */           dto.setAaz001(Long.valueOf(jo.getLong("aaz001")));
/* 59 */           gridlist.add(dto);
/*    */         } 
/*    */       } 
/* 62 */       savedto.setAb02List(gridlist);
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 67 */       trans = sess.beginTransaction();
/* 68 */       doSuccess(request, "ok", (new AlertRetireVS()).save(savedto));
/* 69 */       trans.commit();
/* 70 */     } catch (Exception e) {
/* 71 */       if (trans != null)
/* 72 */         trans.rollback(); 
/* 73 */       doError(request, e);
/*    */     } 
/* 75 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\alertretire\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
