/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.terminatereg;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ab02DataDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CutInsureDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.terminatereg.CutInsureForm;
/*    */ import com.insigma.siis.local.module.insuredmgmt.terminatereg.CutInsureVS;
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
/* 44 */       CutInsureDTO savedto = new CutInsureDTO();
/* 45 */       BeanUtil.copyFormBeanToDTO(actionForm, savedto);
/* 46 */       List<Ab02DataDTO> gridlist = new ArrayList<Ab02DataDTO>();
/* 47 */       JSONArray jList = JSONArray.fromObject(((CutInsureForm)actionForm).getAb02Data());
/* 48 */       for (int i = 0; i < jList.size(); i++) {
/* 49 */         JSONObject jo = jList.getJSONObject(i);
/* 50 */         boolean checked = jo.getBoolean("check");
/* 51 */         if (checked) {
/* 52 */           Ab02DataDTO dto = new Ab02DataDTO();
/* 53 */           dto.setAae140(jo.getString("aae140"));
/* 54 */           dto.setAae030(String.valueOf(jo.getLong("aae030")));
/* 55 */           dto.setAic020(String.valueOf(jo.getLong("aic020")));
/* 56 */           dto.setAaz157(String.valueOf(jo.getLong("aaz157")));
/* 57 */           dto.setAaz001(Long.valueOf(jo.getLong("aaz001")));
/* 58 */           dto.setAab033(jo.getString("aab033"));
/* 59 */           dto.setAaz289(Long.valueOf(jo.getLong("aaz289")));
/* 60 */           dto.setAac031(jo.getString("aac031"));
/* 61 */           dto.setAaz159(String.valueOf(jo.getLong("aaz159")));
/* 62 */           gridlist.add(dto);
/*    */         } 
/*    */       } 
/* 65 */       savedto.setAb02List(gridlist);
/* 66 */       trans = sess.beginTransaction();
/* 67 */       doSuccess(request, "ok", (new CutInsureVS()).save(savedto));
/* 68 */       trans.commit();
/* 69 */     } catch (Exception e) {
/* 70 */       if (trans != null)
/* 71 */         trans.rollback(); 
/* 72 */       doError(request, e);
/*    */     } 
/* 74 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\terminatereg\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
