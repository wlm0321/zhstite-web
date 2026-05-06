/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.medicaremove;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesize.Ab02DTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.medicaremove.MedicareMoveDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.medicaremove.MedicareMoveForm;
/*    */ import com.insigma.siis.local.module.insuredmgmt.medicaremove.MedicareMoveVS;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 36 */     HBSession sess = HBUtil.getHBSession();
/* 37 */     HBTransaction trans = null;
/*    */     try {
/* 39 */       MedicareMoveDTO dto = new MedicareMoveDTO();
/* 40 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 41 */       List<BatchInsureAndTerminateDTO> ac01list = new ArrayList<BatchInsureAndTerminateDTO>();
/* 42 */       JSONArray jList = JSONArray.fromObject(((MedicareMoveForm)actionForm).getAc01Data());
/* 43 */       for (int i = 0; i < jList.size(); i++) {
/* 44 */         JSONObject jo = jList.getJSONObject(i);
/* 45 */         boolean checked = jo.getBoolean("check");
/* 46 */         if (checked) {
/* 47 */           BatchInsureAndTerminateDTO ac01 = new BatchInsureAndTerminateDTO();
/* 48 */           ac01.setAac003(jo.getString("aac003"));
/* 49 */           ac01.setAae135(jo.getString("aae135"));
/* 50 */           ac01.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 51 */           ac01list.add(ac01);
/*    */         } 
/*    */       } 
/* 54 */       dto.setAc01Data(ac01list);
/*    */       
/* 56 */       List<Ab02DTO> list3Lst = new ArrayList<Ab02DTO>();
/* 57 */       JSONArray jList3 = JSONArray.fromObject(((MedicareMoveForm)actionForm).getListData());
/* 58 */       for (int j = 0; j < jList3.size(); j++) {
/* 59 */         JSONObject jo = jList3.getJSONObject(j);
/* 60 */         boolean checked = jo.getBoolean("check");
/* 61 */         if (checked) {
/* 62 */           Ab02DTO ab02 = new Ab02DTO();
/*    */           
/* 64 */           if (jo.containsKey("aae140")) {
/* 65 */             ab02.setAae140(jo.getString("aae140"));
/*    */           }
/* 67 */           if (jo.containsKey("eac086")) {
/* 68 */             ab02.setEac086(jo.getString("eac086"));
/*    */           }
/* 70 */           if (jo.containsKey("aaz289")) {
/* 71 */             ab02.setAaz289(Long.valueOf(jo.getLong("aaz289")));
/*    */           }
/* 73 */           if (jo.containsKey("aab033")) {
/* 74 */             ab02.setAab033(jo.getString("aab033"));
/*    */           }
/*    */           
/* 77 */           if (jo.containsKey("ezd001")) {
/* 78 */             ab02.setEzd001(jo.getString("ezd001"));
/*    */           }
/*    */           
/* 81 */           if (jo.containsKey("aae180_upper")) {
/* 82 */             ab02.setAae180_upper(Double.valueOf(jo.getDouble("aae180_upper")));
/*    */           }
/*    */           
/* 85 */           if (jo.containsKey("aae180_lower")) {
/* 86 */             ab02.setAae180_lower(Double.valueOf(jo.getDouble("aae180_lower")));
/*    */           }
/*    */           
/* 89 */           list3Lst.add(ab02);
/*    */         } 
/*    */       } 
/* 92 */       dto.setListData(list3Lst);
/* 93 */       (new MedicareMoveVS()).save(dto);
/* 94 */       doSuccess(request, "ok", null);
/* 95 */     } catch (Exception e) {
/*    */       
/* 97 */       doError(request, e);
/*    */     } 
/* 99 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\medicaremove\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
