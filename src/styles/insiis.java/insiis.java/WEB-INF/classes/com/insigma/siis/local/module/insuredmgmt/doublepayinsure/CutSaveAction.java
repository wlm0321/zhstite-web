/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.doublepayinsure;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ab02DataDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PayCutDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.doublepayinsure.PayCutForm;
/*    */ import com.insigma.siis.local.module.insuredmgmt.doublepayinsure.PayCutVS;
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
/*    */ public class CutSaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward cutSave(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 34 */     HBSession sess = HBUtil.getHBSession();
/* 35 */     HBTransaction trans = null;
/*    */     try {
/* 37 */       PayCutDTO savedto = new PayCutDTO();
/* 38 */       BeanUtil.copyFormBeanToDTO(actionForm, savedto);
/* 39 */       List<Ab02DataDTO> gridlist = new ArrayList<Ab02DataDTO>();
/* 40 */       JSONArray jList = JSONArray.fromObject(((PayCutForm)actionForm).getAb02Data());
/* 41 */       for (int i = 0; i < jList.size(); i++) {
/* 42 */         JSONObject jo = jList.getJSONObject(i);
/* 43 */         boolean checked = jo.getBoolean("check");
/* 44 */         if (checked) {
/* 45 */           Ab02DataDTO dto = new Ab02DataDTO();
/* 46 */           dto.setAae140(jo.getString("aae140"));
/* 47 */           dto.setAae030(String.valueOf(jo.getLong("aae030")));
/* 48 */           dto.setAic020(String.valueOf(jo.getDouble("aic020")));
/* 49 */           dto.setAaz157(String.valueOf(jo.getLong("aaz157")));
/* 50 */           dto.setAaz001(Long.valueOf(jo.getLong("aaz001")));
/* 51 */           dto.setAab033(jo.getString("aab033"));
/* 52 */           dto.setAaz289(Long.valueOf(jo.getLong("aaz289")));
/* 53 */           dto.setAac031(jo.getString("aac031"));
/* 54 */           dto.setAaz159(String.valueOf(jo.getLong("aaz159")));
/* 55 */           gridlist.add(dto);
/*    */         } 
/*    */       } 
/* 58 */       savedto.setAb02List(gridlist);
/* 59 */       trans = sess.beginTransaction();
/* 60 */       doSuccess(request, "ok", (new PayCutVS()).cutSave(savedto));
/* 61 */       trans.commit();
/* 62 */     } catch (Exception e) {
/* 63 */       if (trans != null)
/* 64 */         trans.rollback(); 
/* 65 */       doError(request, e);
/*    */     } 
/* 67 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\doublepayinsure\CutSaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
