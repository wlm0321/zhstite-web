/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.aloneinjurybatch;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.AB02DTO;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.AC01DTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonBatchInsureDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.aloneinjurybatch.AloneInjuryBatchForm;
/*    */ import com.insigma.siis.local.module.insuredmgmt.aloneinjurybatch.AloneInjuryBatchVS;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 34 */     HBSession sess = HBUtil.getHBSession();
/* 35 */     HBTransaction trans = null;
/*    */     try {
/* 37 */       PersonBatchInsureDTO dto = new PersonBatchInsureDTO();
/* 38 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 39 */       List<AC01DTO> ac01list = new ArrayList<AC01DTO>();
/* 40 */       JSONArray jList = JSONArray.fromObject(((AloneInjuryBatchForm)actionForm).getAc01Data());
/* 41 */       for (int i = 0; i < jList.size(); i++) {
/* 42 */         JSONObject jo = jList.getJSONObject(i);
/* 43 */         boolean checked = jo.getBoolean("check");
/* 44 */         if (checked) {
/* 45 */           AC01DTO ac01 = new AC01DTO();
/* 46 */           ac01.setAac003(jo.getString("aac003"));
/* 47 */           ac01.setAae135(jo.getString("aae135"));
/* 48 */           if (jo.containsKey("alerttime")) {
/* 49 */             ac01.setAlerttime(Long.valueOf(jo.getLong("alerttime")));
/*    */           }
/* 51 */           if (jo.containsKey("aac013")) {
/* 52 */             ac01.setAac013(jo.getString("aac013"));
/*    */           }
/* 54 */           if (jo.containsKey("aic020")) {
/* 55 */             ac01.setAic020(Double.valueOf(jo.getString("aic020")));
/*    */           }
/* 57 */           if (jo.containsKey("aac009")) {
/* 58 */             ac01.setAac009(jo.getString("aac009"));
/*    */           }
/* 60 */           ac01list.add(ac01);
/*    */         } 
/*    */       } 
/* 63 */       dto.setAc01List(ac01list);
/* 64 */       List<AB02DTO> ab02list = new ArrayList<AB02DTO>();
/* 65 */       JSONArray jList2 = JSONArray.fromObject(((AloneInjuryBatchForm)actionForm).getAb02Data());
/* 66 */       for (int j = 0; j < jList2.size(); j++) {
/* 67 */         JSONObject jo = jList2.getJSONObject(j);
/* 68 */         boolean checked = jo.getBoolean("check");
/* 69 */         if (checked) {
/* 70 */           AB02DTO ab02 = new AB02DTO();
/* 71 */           ab02.setAab033(jo.getString("aab033"));
/* 72 */           ab02.setAae140(jo.getString("aae140"));
/* 73 */           ab02.setAaz289(jo.getString("aaz289"));
/* 74 */           ab02.setAaa027(jo.getString("aaa027"));
/* 75 */           ab02.setEac086(jo.getString("eac086"));
/* 76 */           ab02.setEzd001(jo.getString("ezd001"));
/* 77 */           ab02.setAae180_lower(Double.valueOf(jo.getDouble("aae180_lower")));
/* 78 */           ab02.setAae180_upper(Double.valueOf(jo.getDouble("aae180_upper")));
/* 79 */           ab02list.add(ab02);
/*    */         } 
/*    */       } 
/* 82 */       dto.setAb02List(ab02list);
/* 83 */       trans = sess.beginTransaction();
/* 84 */       doSuccess(request, "ok", (new AloneInjuryBatchVS()).save(dto));
/* 85 */       trans.commit();
/* 86 */     } catch (Exception e) {
/* 87 */       if (trans != null)
/* 88 */         trans.rollback(); 
/* 89 */       doError(request, e);
/*    */     } 
/* 91 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\aloneinjurybatch\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
