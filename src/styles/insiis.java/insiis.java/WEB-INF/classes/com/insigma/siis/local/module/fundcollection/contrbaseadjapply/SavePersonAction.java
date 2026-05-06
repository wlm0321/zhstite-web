/*    */ package WEB.com.insigma.siis.local.module.fundcollection.contrbaseadjapply;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.module.fundcollection.contrbaseadjapply.Ac20DataDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.contrbaseadjapply.ContrBaseAdjApplyForm;
/*    */ import com.insigma.siis.local.module.fundcollection.contrbaseadjapply.ContrBaseAdjDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.contrbaseadjapply.ContrBaseAdjEventVS;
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
/*    */ public class SavePersonAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward savePerson(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 34 */     HBSession sess = HBUtil.getHBSession();
/* 35 */     HBTransaction trans = null;
/*    */     try {
/* 37 */       ContrBaseAdjDTO dto = new ContrBaseAdjDTO();
/* 38 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 39 */       List<Ac20DataDTO> ac20list = new ArrayList<Ac20DataDTO>();
/* 40 */       List<Long> timeList = new ArrayList<Long>();
/* 41 */       JSONArray ac20jList = JSONArray.fromObject(((ContrBaseAdjApplyForm)actionForm).getAc20Data());
/* 42 */       for (int i = 0; i < ac20jList.size(); i++) {
/* 43 */         JSONObject jo = ac20jList.getJSONObject(i);
/* 44 */         boolean checked = jo.getBoolean("check");
/* 45 */         if (checked) {
/* 46 */           Ac20DataDTO ac20dto = new Ac20DataDTO();
/* 47 */           ac20dto.setAaa027(jo.getString("aaa027"));
/* 48 */           ac20dto.setAae140(jo.getString("aae140"));
/* 49 */           ac20dto.setAaz157(Long.valueOf(jo.getLong("aaz157")));
/* 50 */           ac20dto.setAaz159(Long.valueOf(jo.getLong("aaz159")));
/* 51 */           ac20dto.setAic020(Double.valueOf(jo.getDouble("aic020")));
/* 52 */           ac20dto.setEac066(jo.getString("eac066"));
/* 53 */           ac20dto.setEzd001(jo.getString("ezd001"));
/* 54 */           ac20list.add(ac20dto);
/*    */         } 
/*    */       } 
/* 57 */       dto.setAc20DataList(ac20list);
/* 58 */       JSONArray timejList = JSONArray.fromObject(((ContrBaseAdjApplyForm)actionForm).getTimeData());
/* 59 */       for (int j = 0; j < timejList.size(); j++) {
/* 60 */         JSONObject jo = timejList.getJSONObject(j);
/* 61 */         boolean checked = jo.getBoolean("check");
/* 62 */         if (checked) {
/* 63 */           Long time = Long.valueOf(jo.getLong("aae003"));
/* 64 */           timeList.add(time);
/*    */         } 
/*    */       } 
/* 67 */       dto.setTimeDataList(timeList);
/* 68 */       trans = sess.beginTransaction();
/* 69 */       (new ContrBaseAdjEventVS()).savePerson(dto);
/* 70 */       doSuccess(request, "ok", null);
/* 71 */       trans.commit();
/* 72 */     } catch (Exception e) {
/* 73 */       if (trans != null)
/* 74 */         trans.rollback(); 
/* 75 */       doError(request, e);
/*    */     } 
/* 77 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\contrbaseadjapply\SavePersonAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
