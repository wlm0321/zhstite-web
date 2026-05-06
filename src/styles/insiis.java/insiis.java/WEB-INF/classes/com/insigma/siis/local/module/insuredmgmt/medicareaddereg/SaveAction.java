/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.medicareaddereg;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.AB02DTO;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.AC01DTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonBatchInsureDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.medicareaddereg.MedicareAdderegForm;
/*    */ import com.insigma.siis.local.module.insuredmgmt.medicareaddereg.MedicareAdderegVS;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 37 */     HBSession sess = HBUtil.getHBSession();
/* 38 */     HBTransaction trans = null;
/*    */     try {
/* 40 */       PersonBatchInsureDTO dto = new PersonBatchInsureDTO();
/*    */       
/* 42 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 43 */       List<AC01DTO> ac01list = new ArrayList<AC01DTO>();
/* 44 */       JSONArray jList = JSONArray.fromObject(((MedicareAdderegForm)actionForm).getAc01Data());
/* 45 */       for (int i = 0; i < jList.size(); i++) {
/* 46 */         JSONObject jo = jList.getJSONObject(i);
/* 47 */         boolean checked = jo.getBoolean("check");
/* 48 */         if (checked) {
/* 49 */           AC01DTO ac01 = new AC01DTO();
/* 50 */           ac01.setAac003(jo.getString("aac003"));
/* 51 */           ac01.setAae135(jo.getString("aae135"));
/* 52 */           if (jo.containsKey("alerttime")) {
/* 53 */             ac01.setAlerttime(Long.valueOf(jo.getLong("alerttime")));
/*    */           }
/* 55 */           if (jo.containsKey("aac013")) {
/* 56 */             ac01.setAac013(jo.getString("aac013"));
/*    */           }
/* 58 */           if (jo.containsKey("aic020")) {
/* 59 */             ac01.setAic020(Double.valueOf(jo.getString("aic020")));
/*    */           }
/* 61 */           if (jo.containsKey("aac009")) {
/* 62 */             ac01.setAac009(jo.getString("aac009"));
/*    */           }
/* 64 */           ac01list.add(ac01);
/*    */         } 
/*    */       } 
/* 67 */       dto.setAc01List(ac01list);
/* 68 */       List<AB02DTO> ab02list = new ArrayList<AB02DTO>();
/* 69 */       JSONArray jList2 = JSONArray.fromObject(((MedicareAdderegForm)actionForm).getAb02Data());
/* 70 */       for (int j = 0; j < jList2.size(); j++) {
/* 71 */         JSONObject jo = jList2.getJSONObject(j);
/* 72 */         boolean checked = jo.getBoolean("check");
/* 73 */         if (checked) {
/* 74 */           AB02DTO ab02 = new AB02DTO();
/* 75 */           ab02.setAab033(jo.getString("aab033"));
/* 76 */           ab02.setAae140(jo.getString("aae140"));
/* 77 */           ab02.setAaz289(jo.getString("aaz289"));
/* 78 */           ab02.setAaa027(jo.getString("aaa027"));
/* 79 */           ab02.setEac086(jo.getString("eac086"));
/* 80 */           ab02.setEzd001(jo.getString("ezd001"));
/* 81 */           ab02.setAae180_lower(Double.valueOf(jo.getDouble("aae180_lower")));
/* 82 */           ab02.setAae180_upper(Double.valueOf(jo.getDouble("aae180_upper")));
/* 83 */           ab02list.add(ab02);
/*    */         } 
/*    */       } 
/* 86 */       dto.setAb02List(ab02list);
/*    */ 
/*    */ 
/*    */       
/* 90 */       doSuccess(request, "ok", (new MedicareAdderegVS()).save(dto));
/*    */     
/*    */     }
/* 93 */     catch (Exception e) {
/*    */ 
/*    */       
/* 96 */       doError(request, e);
/*    */     } 
/* 98 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\medicareaddereg\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
