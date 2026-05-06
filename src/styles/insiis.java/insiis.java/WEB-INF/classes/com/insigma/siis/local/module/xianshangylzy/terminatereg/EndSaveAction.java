/*    */ package WEB.com.insigma.siis.local.module.xianshangylzy.terminatereg;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.xianshangylzy.xsryend.Ab02DataDTO;
/*    */ import com.insigma.siis.local.business.xianshangylzy.xsryend.CutInsureDTO;
/*    */ import com.insigma.siis.local.module.xianshangylzy.terminatereg.EndInsure_xsForm;
/*    */ import com.insigma.siis.local.module.xianshangylzy.terminatereg.EndInsure_xsVS;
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
/*    */ public class EndSaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward endSave(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 35 */     HBSession sess = HBUtil.getHBSession();
/* 36 */     HBTransaction trans = null;
/*    */     try {
/* 38 */       CutInsureDTO savedto = new CutInsureDTO();
/* 39 */       BeanUtil.copyFormBeanToDTO(actionForm, savedto);
/* 40 */       List<Ab02DataDTO> gridlist = new ArrayList<Ab02DataDTO>();
/* 41 */       JSONArray jList = JSONArray.fromObject(((EndInsure_xsForm)actionForm).getAb02Data());
/* 42 */       for (int i = 0; i < jList.size(); i++) {
/* 43 */         JSONObject jo = jList.getJSONObject(i);
/* 44 */         boolean checked = jo.getBoolean("check");
/* 45 */         if (checked) {
/* 46 */           Ab02DataDTO dto = new Ab02DataDTO();
/* 47 */           dto.setAae140(jo.getString("aae140"));
/* 48 */           dto.setAae030(String.valueOf(jo.getLong("aae030")));
/* 49 */           dto.setAac008(jo.getString("aac008"));
/* 50 */           dto.setEac086(jo.getString("eac086"));
/* 51 */           dto.setEac070(jo.getString("eac070"));
/* 52 */           dto.setAaz159(String.valueOf(jo.getLong("aaz159")));
/* 53 */           gridlist.add(dto);
/*    */         } 
/*    */       } 
/* 56 */       savedto.setAb02List(gridlist);
/* 57 */       trans = sess.beginTransaction();
/* 58 */       doSuccess(request, "ok", (new EndInsure_xsVS()).endSave(savedto));
/* 59 */       trans.commit();
/* 60 */     } catch (Exception e) {
/* 61 */       if (trans != null)
/* 62 */         trans.rollback(); 
/* 63 */       doError(request, e);
/*    */     } 
/* 65 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\xianshangylzy\terminatereg\EndSaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
