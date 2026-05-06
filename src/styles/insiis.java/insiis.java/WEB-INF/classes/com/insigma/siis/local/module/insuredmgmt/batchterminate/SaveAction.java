/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.batchterminate;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ac01DataDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchCutInsureDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.batchterminate.BatchCutInsureForm;
/*    */ import com.insigma.siis.local.module.insuredmgmt.batchterminate.BatchCutInsureVS;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 41 */     HBSession sess = HBUtil.getHBSession();
/* 42 */     HBTransaction trans = null;
/*    */     try {
/* 44 */       BatchCutInsureDTO savedto = new BatchCutInsureDTO();
/* 45 */       BeanUtil.copyFormBeanToDTO(actionForm, savedto);
/* 46 */       List<Ac01DataDTO> ac01list = new ArrayList<Ac01DataDTO>();
/* 47 */       JSONArray jList = JSONArray.fromObject(((BatchCutInsureForm)actionForm).getAc01Data());
/* 48 */       for (int i = 0; i < jList.size(); i++) {
/* 49 */         JSONObject jo = jList.getJSONObject(i);
/* 50 */         boolean checked = jo.getBoolean("check");
/* 51 */         if (checked) {
/* 52 */           Ac01DataDTO ac01 = new Ac01DataDTO();
/* 53 */           ac01.setAac003(jo.getString("aac003"));
/* 54 */           ac01.setAae135(jo.getString("aae135"));
/* 55 */           ac01.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 56 */           ac01.setAae035(String.valueOf(jo.getLong("aae035")));
/* 57 */           ac01.setAae160(jo.getString("aae160"));
/* 58 */           ac01list.add(ac01);
/*    */         } 
/*    */       } 
/* 61 */       savedto.setAc01List(ac01list);
/*    */       
/* 63 */       trans = sess.beginTransaction();
/* 64 */       doSuccess(request, "ok", (new BatchCutInsureVS()).save(savedto));
/* 65 */       trans.commit();
/* 66 */     } catch (Exception e) {
/* 67 */       if (trans != null)
/* 68 */         trans.rollback(); 
/* 69 */       doError(request, e);
/*    */     } 
/* 71 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\batchterminate\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
