/*    */ package WEB.com.insigma.siis.local.module.fundcollection.contrbaseadjapplyYB;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.module.fundcollection.contrbaseadjapply.Ac20DataDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.contrbaseadjapply.ContrBaseAdjDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.contrbaseadjapplyYB.ContrBaseAdjApplyybForm;
/*    */ import com.insigma.siis.local.module.fundcollection.contrbaseadjapplyYB.ContrBaseAdjEventYBVS;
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
/*    */ public class SavePersonAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward savePerson(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 36 */     HBSession sess = HBUtil.getHBSession();
/* 37 */     HBTransaction trans = null;
/*    */     try {
/* 39 */       ContrBaseAdjDTO dto = new ContrBaseAdjDTO();
/* 40 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 41 */       List<Ac20DataDTO> ac20list = new ArrayList<Ac20DataDTO>();
/* 42 */       List<Long> timeList = new ArrayList<Long>();
/* 43 */       JSONArray ac20jList = JSONArray.fromObject(((ContrBaseAdjApplyybForm)actionForm).getAc20Data());
/* 44 */       for (int i = 0; i < ac20jList.size(); i++) {
/* 45 */         JSONObject jo = ac20jList.getJSONObject(i);
/* 46 */         boolean checked = jo.getBoolean("check");
/* 47 */         if (checked) {
/* 48 */           Ac20DataDTO ac20dto = new Ac20DataDTO();
/* 49 */           ac20dto.setAaa027(jo.getString("aaa027"));
/* 50 */           ac20dto.setAae140(jo.getString("aae140"));
/* 51 */           ac20dto.setAaz157(Long.valueOf(jo.getLong("aaz157")));
/* 52 */           ac20dto.setAaz159(Long.valueOf(jo.getLong("aaz159")));
/* 53 */           ac20dto.setAic020(Double.valueOf(jo.getDouble("aic020")));
/* 54 */           ac20dto.setEac066(jo.getString("eac066"));
/* 55 */           ac20dto.setEzd001(jo.getString("ezd001"));
/* 56 */           ac20list.add(ac20dto);
/*    */         } 
/*    */       } 
/* 59 */       dto.setAc20DataList(ac20list);
/* 60 */       JSONArray timejList = JSONArray.fromObject(((ContrBaseAdjApplyybForm)actionForm).getTimeData());
/* 61 */       for (int j = 0; j < timejList.size(); j++) {
/* 62 */         JSONObject jo = timejList.getJSONObject(j);
/* 63 */         boolean checked = jo.getBoolean("check");
/* 64 */         if (checked) {
/* 65 */           Long time = Long.valueOf(jo.getLong("aae003"));
/* 66 */           timeList.add(time);
/*    */         } 
/*    */       } 
/* 69 */       dto.setTimeDataList(timeList);
/* 70 */       trans = sess.beginTransaction();
/* 71 */       (new ContrBaseAdjEventYBVS()).savePerson(dto);
/* 72 */       doSuccess(request, "ok", null);
/* 73 */       trans.commit();
/* 74 */     } catch (Exception e) {
/* 75 */       if (trans != null)
/* 76 */         trans.rollback(); 
/* 77 */       doError(request, e);
/*    */     } 
/* 79 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\contrbaseadjapplyYB\SavePersonAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
