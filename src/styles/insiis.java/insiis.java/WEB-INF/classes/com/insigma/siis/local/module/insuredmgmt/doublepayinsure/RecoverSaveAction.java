/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.doublepayinsure;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ab02DataDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PayRecoverDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.doublepayinsure.PayRecoverForm;
/*    */ import com.insigma.siis.local.module.insuredmgmt.doublepayinsure.PayRecoverVS;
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
/*    */ 
/*    */ public class RecoverSaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward recoverSave(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 41 */     HBSession sess = HBUtil.getHBSession();
/* 42 */     HBTransaction trans = null;
/*    */     try {
/* 44 */       PayRecoverDTO dto = new PayRecoverDTO();
/* 45 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 46 */       List<Ab02DataDTO> list3Lst = new ArrayList<Ab02DataDTO>();
/* 47 */       JSONArray jList3 = JSONArray.fromObject(((PayRecoverForm)actionForm).getListData());
/* 48 */       for (int i = 0; i < jList3.size(); i++) {
/* 49 */         JSONObject jo = jList3.getJSONObject(i);
/* 50 */         boolean checked = jo.getBoolean("check");
/* 51 */         if (checked) {
/* 52 */           Ab02DataDTO ab02 = new Ab02DataDTO();
/*    */           
/* 54 */           if (jo.containsKey("aae140")) {
/* 55 */             ab02.setAae140(jo.getString("aae140"));
/*    */           }
/* 57 */           if (jo.containsKey("ezd001")) {
/* 58 */             ab02.setEzd001(jo.getString("ezd001"));
/*    */           }
/* 60 */           if (jo.containsKey("aab033")) {
/* 61 */             ab02.setAab033(jo.getString("aab033"));
/*    */           }
/* 63 */           if (jo.containsKey("aaz289")) {
/* 64 */             ab02.setAaz289(Long.valueOf(jo.getLong("aaz289")));
/*    */           }
/* 66 */           if (jo.containsKey("aic020")) {
/* 67 */             ab02.setAaz289(Long.valueOf(jo.getLong("aic020")));
/*    */           }
/* 69 */           if (jo.containsKey("eac086")) {
/* 70 */             ab02.setEac086(jo.getString("eac086"));
/*    */           }
/* 72 */           if (jo.containsKey("aae030")) {
/* 73 */             ab02.setAaz289(Long.valueOf(jo.getLong("aae030")));
/*    */           }
/*    */           
/* 76 */           list3Lst.add(ab02);
/*    */         } 
/*    */       } 
/* 79 */       dto.setAb02List(list3Lst);
/* 80 */       trans = sess.beginTransaction();
/* 81 */       (new PayRecoverVS()).recoverSave(dto);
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


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\doublepayinsure\RecoverSaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
