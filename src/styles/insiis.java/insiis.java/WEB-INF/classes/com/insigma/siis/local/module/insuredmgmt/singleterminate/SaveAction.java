/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.singleterminate;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ab02DataDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ac01DataDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchCutInsureDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.singleterminate.SingleterminateForm;
/*    */ import com.insigma.siis.local.module.insuredmgmt.singleterminate.SingleterminateVS;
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
/* 39 */       BatchCutInsureDTO savedto = new BatchCutInsureDTO();
/* 40 */       BeanUtil.copyFormBeanToDTO(actionForm, savedto);
/* 41 */       List<Ac01DataDTO> ac01list = new ArrayList<Ac01DataDTO>();
/* 42 */       List<Ab02DataDTO> ab02List = new ArrayList<Ab02DataDTO>();
/* 43 */       JSONArray jList = JSONArray.fromObject(((SingleterminateForm)actionForm).getAc01Data());
/* 44 */       for (int i = 0; i < jList.size(); i++) {
/* 45 */         JSONObject jo = jList.getJSONObject(i);
/* 46 */         boolean checked = jo.getBoolean("check");
/* 47 */         if (checked) {
/* 48 */           Ac01DataDTO ac01 = new Ac01DataDTO();
/* 49 */           ac01.setAac003(jo.getString("aac003"));
/* 50 */           ac01.setAae135(jo.getString("aae135"));
/* 51 */           ac01.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 52 */           ac01.setAae035(String.valueOf(jo.getLong("aae035")));
/* 53 */           ac01list.add(ac01);
/*    */         } 
/*    */       } 
/* 56 */       savedto.setAc01List(ac01list);
/*    */ 
/*    */       
/* 59 */       JSONArray jList1 = JSONArray.fromObject(((SingleterminateForm)actionForm).getAb02Data());
/* 60 */       for (int j = 0; j < jList1.size(); j++) {
/* 61 */         JSONObject jo = jList1.getJSONObject(j);
/* 62 */         boolean checked = jo.getBoolean("check");
/* 63 */         if (checked) {
/* 64 */           Ab02DataDTO ab02 = new Ab02DataDTO();
/* 65 */           ab02.setAae140(jo.getString("aae140"));
/* 66 */           ab02.setEzd001(jo.getString("ezd001"));
/* 67 */           ab02.setAaz289(Long.valueOf(jo.getLong("aaz289")));
/* 68 */           ab02.setAab033(jo.getString("aab033"));
/* 69 */           ab02List.add(ab02);
/*    */         } 
/*    */       } 
/* 72 */       savedto.setAb02List(ab02List);
/*    */ 
/*    */ 
/*    */       
/* 76 */       trans = sess.beginTransaction();
/* 77 */       doSuccess(request, "ok", (
/* 78 */           new SingleterminateVS()).save(savedto));
/* 79 */       trans.commit();
/* 80 */     } catch (Exception e) {
/* 81 */       if (trans != null)
/* 82 */         trans.rollback(); 
/* 83 */       doError(request, e);
/*    */     } 
/* 85 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\singleterminate\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
