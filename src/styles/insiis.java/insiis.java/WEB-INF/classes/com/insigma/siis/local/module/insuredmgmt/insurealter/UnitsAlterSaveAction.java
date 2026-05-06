/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.insurealter;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ac01DataDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insurealter.UnitsInsreAlterDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insurealter.UnitsInsreAlterForm;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insurealter.UnitsInsreAlterVS;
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
/*    */ public class UnitsAlterSaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward UnitsAlterSave(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 36 */     HBSession sess = HBUtil.getHBSession();
/* 37 */     HBTransaction trans = null;
/*    */     try {
/* 39 */       UnitsInsreAlterDTO savedto = new UnitsInsreAlterDTO();
/* 40 */       BeanUtil.copyFormBeanToDTO(actionForm, savedto);
/* 41 */       List<Ac01DataDTO> ac01List = new ArrayList<Ac01DataDTO>();
/* 42 */       List<InsureDTO> ab02List = new ArrayList<InsureDTO>();
/* 43 */       List<InsureDTO> ab03List = new ArrayList<InsureDTO>();
/* 44 */       JSONArray jList1 = JSONArray.fromObject(((UnitsInsreAlterForm)actionForm).getAb02Data());
/* 45 */       for (int i = 0; i < jList1.size(); i++) {
/* 46 */         JSONObject jo = jList1.getJSONObject(i);
/* 47 */         boolean checked = jo.getBoolean("check2");
/* 48 */         if (checked) {
/* 49 */           InsureDTO dto = new InsureDTO();
/* 50 */           dto.setAae140(jo.getString("aae140"));
/* 51 */           dto.setEzd001(jo.getString("ezd001"));
/* 52 */           dto.setAab033(jo.getString("aab033"));
/* 53 */           dto.setAaz289(Long.valueOf(jo.getLong("aaz289")));
/* 54 */           ab02List.add(dto);
/*    */         } 
/*    */       } 
/*    */       
/* 58 */       JSONArray jList2 = JSONArray.fromObject(((UnitsInsreAlterForm)actionForm).getAb03Data());
/* 59 */       for (int j = 0; j < jList2.size(); j++) {
/* 60 */         JSONObject jo = jList2.getJSONObject(j);
/* 61 */         boolean checked = jo.getBoolean("check1");
/* 62 */         if (checked) {
/* 63 */           InsureDTO dto = new InsureDTO();
/* 64 */           dto.setAae140(jo.getString("aae140"));
/* 65 */           dto.setEzd001(jo.getString("ezd001"));
/* 66 */           dto.setAab033(jo.getString("aab033"));
/* 67 */           dto.setAaz289(Long.valueOf(jo.getLong("aaz289")));
/* 68 */           ab03List.add(dto);
/*    */         } 
/*    */       } 
/*    */       
/* 72 */       JSONArray jList3 = JSONArray.fromObject(((UnitsInsreAlterForm)actionForm).getAc01Data());
/* 73 */       for (int k = 0; k < jList3.size(); k++) {
/* 74 */         JSONObject jo = jList3.getJSONObject(k);
/* 75 */         boolean checked = jo.getBoolean("check");
/* 76 */         if (checked) {
/* 77 */           Ac01DataDTO dto = new Ac01DataDTO();
/* 78 */           dto.setAac003(jo.getString("aac003"));
/* 79 */           dto.setAae135(jo.getString("aae135"));
/* 80 */           dto.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 81 */           ac01List.add(dto);
/*    */         } 
/*    */       } 
/*    */       
/* 85 */       savedto.setAc01List(ac01List);
/* 86 */       savedto.setAb02List(ab02List);
/* 87 */       savedto.setAb03List(ab03List);
/* 88 */       trans = sess.beginTransaction();
/* 89 */       (new UnitsInsreAlterVS()).UnitsAlterSave(savedto);
/* 90 */       doSuccess(request, "ok", null);
/* 91 */       trans.commit();
/* 92 */     } catch (Exception e) {
/* 93 */       if (trans != null)
/* 94 */         trans.rollback(); 
/* 95 */       doError(request, e);
/*    */     } 
/* 97 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insurealter\UnitsAlterSaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
