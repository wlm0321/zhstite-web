/*    */ package WEB.com.insigma.siis.local.module.fundcollection.contrbaseadjapply;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.module.fundcollection.contrbaseadjapply.Ab02DataDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.contrbaseadjapply.Ac01DataDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.contrbaseadjapply.ContrBaseAdjBathApplDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.contrbaseadjapply.ContrBaseAdjBathApplForm;
/*    */ import com.insigma.siis.local.module.fundcollection.contrbaseadjapply.ContrBaseAdjBathApplVS;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 32 */     HBSession sess = HBUtil.getHBSession();
/* 33 */     HBTransaction trans = null;
/*    */     try {
/* 35 */       ContrBaseAdjBathApplDTO dto = new ContrBaseAdjBathApplDTO();
/* 36 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 37 */       List<Ac01DataDTO> ac01list = new ArrayList<Ac01DataDTO>();
/* 38 */       List<Ab02DataDTO> ab02list = new ArrayList<Ab02DataDTO>();
/* 39 */       List<Long> timeList = new ArrayList<Long>();
/* 40 */       JSONArray ac01jList = JSONArray.fromObject(((ContrBaseAdjBathApplForm)actionForm).getAc01Data());
/* 41 */       for (int i = 0; i < ac01jList.size(); i++) {
/* 42 */         JSONObject jo = ac01jList.getJSONObject(i);
/* 43 */         boolean checked = jo.getBoolean("check");
/* 44 */         if (checked) {
/* 45 */           Ac01DataDTO ac01dto = new Ac01DataDTO();
/* 46 */           ac01dto.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 47 */           ac01dto.setAac003(jo.getString("aac003"));
/* 48 */           ac01dto.setAae135(jo.getString("aae135"));
/* 49 */           ac01dto.setEac066(jo.getString("eac066"));
/* 50 */           ac01dto.setAic020(Double.valueOf(jo.getDouble("aic020")));
/* 51 */           ac01list.add(ac01dto);
/*    */         } 
/*    */       } 
/* 54 */       dto.setAc01DataList(ac01list);
/* 55 */       JSONArray ab02jList = JSONArray.fromObject(((ContrBaseAdjBathApplForm)actionForm).getAb02Data());
/* 56 */       for (int j = 0; j < ab02jList.size(); j++) {
/* 57 */         JSONObject jo = ab02jList.getJSONObject(j);
/* 58 */         boolean checked = jo.getBoolean("check");
/* 59 */         if (checked) {
/* 60 */           Ab02DataDTO ab02dto = new Ab02DataDTO();
/* 61 */           ab02dto.setAae140(jo.getString("aae140"));
/* 62 */           ab02dto.setEzd001(jo.getString("ezd001"));
/* 63 */           ab02dto.setAaz289(jo.getString("aaz289"));
/* 64 */           ab02list.add(ab02dto);
/*    */         } 
/*    */       } 
/* 67 */       dto.setAb02DataList(ab02list);
/* 68 */       JSONArray timejList = JSONArray.fromObject(((ContrBaseAdjBathApplForm)actionForm).getTimeData());
/* 69 */       for (int k = 0; k < timejList.size(); k++) {
/* 70 */         JSONObject jo = timejList.getJSONObject(k);
/* 71 */         boolean checked = jo.getBoolean("check");
/* 72 */         if (checked) {
/* 73 */           Long time = Long.valueOf(jo.getLong("aae003"));
/* 74 */           timeList.add(time);
/*    */         } 
/*    */       } 
/* 77 */       dto.setTimeList(timeList);
/* 78 */       trans = sess.beginTransaction();
/* 79 */       (new ContrBaseAdjBathApplVS()).save(dto);
/* 80 */       doSuccess(request, "ok", null);
/* 81 */       trans.commit();
/* 82 */     } catch (Exception e) {
/* 83 */       if (trans != null)
/* 84 */         trans.rollback(); 
/* 85 */       doError(request, e);
/*    */     } 
/* 87 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\contrbaseadjapply\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
