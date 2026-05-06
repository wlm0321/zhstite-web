/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.terminatereg;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ab02DataDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CutInsureDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.terminatereg.EndInsureForm;
/*    */ import com.insigma.siis.local.module.insuredmgmt.terminatereg.EndInsureVS;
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
/*    */ public class EndSaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward endSave(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 41 */     HBSession sess = HBUtil.getHBSession();
/* 42 */     HBTransaction trans = null;
/*    */     try {
/* 44 */       CutInsureDTO savedto = new CutInsureDTO();
/* 45 */       BeanUtil.copyFormBeanToDTO(actionForm, savedto);
/* 46 */       List<Ab02DataDTO> gridlist = new ArrayList<Ab02DataDTO>();
/* 47 */       JSONArray jList = JSONArray.fromObject(((EndInsureForm)actionForm).getAb02Data());
/* 48 */       for (int i = 0; i < jList.size(); i++) {
/* 49 */         JSONObject jo = jList.getJSONObject(i);
/* 50 */         boolean checked = jo.getBoolean("check");
/* 51 */         if (checked) {
/* 52 */           Ab02DataDTO dto = new Ab02DataDTO();
/* 53 */           dto.setAae140(jo.getString("aae140"));
/* 54 */           dto.setAae030(String.valueOf(jo.getLong("aae030")));
/* 55 */           dto.setAac008(jo.getString("aac008"));
/* 56 */           dto.setEac086(jo.getString("eac086"));
/* 57 */           dto.setEac070(jo.getString("eac070"));
/* 58 */           dto.setAaz159(String.valueOf(jo.getLong("aaz159")));
/* 59 */           gridlist.add(dto);
/*    */         } 
/*    */       } 
/* 62 */       savedto.setAb02List(gridlist);
/* 63 */       trans = sess.beginTransaction();
/* 64 */       doSuccess(request, "ok", (new EndInsureVS()).endSave(savedto));
/* 65 */       trans.commit();
/* 66 */     } catch (Exception e) {
/* 67 */       if (trans != null)
/* 68 */         trans.rollback(); 
/* 69 */       doError(request, e);
/*    */     } 
/* 71 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\terminatereg\EndSaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
