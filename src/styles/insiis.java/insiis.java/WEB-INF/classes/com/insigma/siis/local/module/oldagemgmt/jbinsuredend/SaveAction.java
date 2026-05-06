/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.jbinsuredend;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ab02DataDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbinsuredend.JBInsuredEndDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbinsuredend.JBInsuredEndForm;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbinsuredend.JBInsuredEndVS;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward Save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 32 */     HBSession sess = HBUtil.getHBSession();
/* 33 */     HBTransaction trans = null;
/*    */     try {
/* 35 */       JBInsuredEndDTO savedto = new JBInsuredEndDTO();
/* 36 */       BeanUtil.copyFormBeanToDTO(actionForm, savedto);
/*    */       
/* 38 */       List<Ab02DataDTO> gridlist = new ArrayList<Ab02DataDTO>();
/* 39 */       JSONArray jList = JSONArray.fromObject(((JBInsuredEndForm)actionForm).getAb02Data());
/* 40 */       for (int i = 0; i < jList.size(); i++) {
/* 41 */         JSONObject jo = jList.getJSONObject(i);
/* 42 */         boolean checked = jo.getBoolean("check");
/* 43 */         if (checked) {
/* 44 */           Ab02DataDTO dto = new Ab02DataDTO();
/* 45 */           dto.setAae140(jo.getString("aae140"));
/* 46 */           dto.setAae030(String.valueOf(jo.getLong("aae030")));
/* 47 */           dto.setAac008(jo.getString("aac008"));
/* 48 */           dto.setEac086(jo.getString("eac086"));
/* 49 */           dto.setEac070(jo.getString("eac070"));
/* 50 */           dto.setAaz159(String.valueOf(jo.getLong("aaz159")));
/* 51 */           gridlist.add(dto);
/*    */         } 
/*    */       } 
/* 54 */       savedto.setAb02List(gridlist);
/* 55 */       trans = sess.beginTransaction();
/* 56 */       doSuccess(request, "ok", (new JBInsuredEndVS()).Save(savedto));
/* 57 */       trans.commit();
/* 58 */     } catch (Exception e) {
/* 59 */       if (trans != null)
/* 60 */         trans.rollback(); 
/* 61 */       doError(request, e);
/*    */     } 
/* 63 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\jbinsuredend\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
