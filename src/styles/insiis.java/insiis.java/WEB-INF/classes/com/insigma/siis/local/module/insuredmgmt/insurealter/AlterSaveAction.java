/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.insurealter;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insurealter.PersonInsrueAlterDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insurealter.PersonInsrueAlterForm;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insurealter.PersonInsrueAlterVS;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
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
/*    */ public class AlterSaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward AlterSave(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 41 */     HBSession sess = HBUtil.getHBSession();
/* 42 */     HBTransaction trans = null;
/*    */     try {
/* 44 */       PersonInsrueAlterDTO savedto = new PersonInsrueAlterDTO();
/* 45 */       BeanUtil.copyFormBeanToDTO(actionForm, savedto);
/* 46 */       List<Ac20DTO> personList = new ArrayList<Ac20DTO>();
/* 47 */       List<InsureDTO> unitsList = new ArrayList<InsureDTO>();
/* 48 */       JSONArray jList1 = JSONArray.fromObject(((PersonInsrueAlterForm)actionForm).getList1Data());
/* 49 */       for (int i = 0; i < jList1.size(); i++) {
/* 50 */         JSONObject jo = jList1.getJSONObject(i);
/* 51 */         boolean checked = jo.getBoolean("check");
/* 52 */         if (checked) {
/* 53 */           Ac20DTO ac20 = new Ac20DTO();
/* 54 */           ac20.setAae140(jo.getString("aae140"));
/* 55 */           ac20.setEzd001(jo.getString("ezd001"));
/* 56 */           ac20.setAab033(jo.getString("aab033"));
/* 57 */           ac20.setAaz289(Long.valueOf(jo.getLong("aaz289")));
/* 58 */           ac20.setAaz159(Long.valueOf(jo.getLong("aaz159")));
/* 59 */           ac20.setAaz157(Long.valueOf(jo.getLong("aaz157")));
/* 60 */           personList.add(ac20);
/*    */         } 
/*    */       } 
/* 63 */       savedto.setList1Data(personList);
/*    */ 
/*    */       
/* 66 */       JSONArray jList2 = JSONArray.fromObject(((PersonInsrueAlterForm)actionForm).getList2Data());
/* 67 */       for (int j = 0; j < jList2.size(); j++) {
/* 68 */         JSONObject jo = jList2.getJSONObject(j);
/* 69 */         boolean checked = jo.getBoolean("check2");
/* 70 */         if (checked) {
/* 71 */           InsureDTO dto = new InsureDTO();
/* 72 */           dto.setAae140(jo.getString("aae140"));
/* 73 */           dto.setEzd001(jo.getString("ezd001"));
/* 74 */           dto.setAab033(jo.getString("aab033"));
/* 75 */           dto.setAaz289(Long.valueOf(jo.getLong("aaz289")));
/* 76 */           unitsList.add(dto);
/*    */         } 
/*    */       } 
/* 79 */       savedto.setList2Data(unitsList);
/* 80 */       trans = sess.beginTransaction();
/* 81 */       (new PersonInsrueAlterVS()).AlterSave(savedto);
/* 82 */       doSuccess(request, "ok", null);
/* 83 */       trans.commit();
/* 84 */     } catch (Exception e) {
/* 85 */       if (trans != null)
/* 86 */         trans.rollback(); 
/* 87 */       doError(request, e);
/*    */     } 
/* 89 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insurealter\AlterSaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
