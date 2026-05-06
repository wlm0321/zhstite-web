/*    */ package WEB.com.insigma.siis.local.module.fundcollection.medicareback;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.module.fundcollection.medicareback.MedicareBackDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.medicareback.MedicareBackForm;
/*    */ import com.insigma.siis.local.module.fundcollection.medicareback.MedicareBackSaveDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.medicareback.MedicareBackVS;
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
/* 36 */     MedicareBackSaveDTO dto = new MedicareBackSaveDTO();
/*    */     try {
/* 38 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 39 */       List<MedicareBackDTO> ac01list = new ArrayList<MedicareBackDTO>();
/* 40 */       JSONArray jList = JSONArray.fromObject(((MedicareBackForm)actionForm).getAc01Data());
/* 41 */       for (int i = 0; i < jList.size(); i++) {
/* 42 */         JSONObject jo = jList.getJSONObject(i);
/* 43 */         boolean checked = jo.getBoolean("check");
/* 44 */         if (checked) {
/* 45 */           MedicareBackDTO ac01 = new MedicareBackDTO();
/* 46 */           ac01.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 47 */           ac01.setAae135(jo.getString("aae135"));
/* 48 */           ac01.setAac003(jo.getString("aac003"));
/* 49 */           ac01.setEac070(jo.getString("eac070"));
/* 50 */           ac01.setAic162(Long.valueOf(jo.getLong("aic162")));
/* 51 */           ac01.setAic001(Long.valueOf(jo.getLong("aic001")));
/* 52 */           ac01.setAic002(Long.valueOf(jo.getLong("aic002")));
/* 53 */           ac01.setAic010(Double.valueOf(jo.getDouble("aic010")));
/* 54 */           ac01.setAic003(Long.valueOf(jo.getLong("aic003")));
/* 55 */           ac01.setAic011(Double.valueOf(jo.getDouble("aic011")));
/* 56 */           ac01.setAic004(Long.valueOf(jo.getLong("aic004")));
/* 57 */           ac01.setAic012(Double.valueOf(jo.getDouble("aic012")));
/* 58 */           ac01.setAae002(Long.valueOf(jo.getLong("aae002")));
/* 59 */           ac01.setAic013(Double.valueOf(jo.getDouble("aic013")));
/* 60 */           ac01list.add(ac01);
/*    */         } 
/*    */       } 
/* 63 */       dto.setAc01Lst(ac01list);
/*    */       
/* 65 */       if (dto.getAaz001().longValue() != 47578L && dto.getAaz001().longValue() != 55170L && dto.getAaz001().longValue() != 59361L && dto.getAaz001().longValue() != 120401L && dto.getAaz001().longValue() != 178861L && dto.getAaz001().longValue() != 206962L && dto.getAaz001().longValue() != 226481L) {
/* 66 */         trans = sess.beginTransaction();
/*    */         
/* 68 */         doSuccess(request, "ok", (new MedicareBackVS()).save(dto));
/* 69 */         trans.commit();
/*    */       } else {
/* 71 */         doSuccess(request, "ok", (new MedicareBackVS()).savenew(dto));
/*    */       } 
/* 73 */     } catch (Exception e) {
/* 74 */       if (trans != null && 
/* 75 */         dto.getAaz001().longValue() != 47578L && dto.getAaz001().longValue() != 55170L && dto.getAaz001().longValue() != 59361L && dto.getAaz001().longValue() != 120401L && dto.getAaz001().longValue() != 178861L && dto.getAaz001().longValue() != 206962L) {
/* 76 */         trans.rollback();
/*    */       }
/* 78 */       doError(request, e);
/*    */     } 
/* 80 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\medicareback\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
