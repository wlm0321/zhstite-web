/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.organizationchange;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.OrganizationChangeDTO;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.PersonHZYLDTO;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.organizationchange.OrganizationChangeForm;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.organizationchange.OrganizationChangeVS;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 37 */     HBSession sess = HBUtil.getHBSession();
/* 38 */     HBTransaction trans = null;
/*    */     try {
/* 40 */       OrganizationChangeDTO dto = new OrganizationChangeDTO();
/*    */       
/* 42 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 43 */       List<PersonHZYLDTO> list = new ArrayList<PersonHZYLDTO>();
/*    */       
/* 45 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/*    */       
/* 47 */       JSONArray jList = JSONArray.fromObject(((OrganizationChangeForm)actionForm).getListData());
/*    */       
/* 49 */       for (int i = 0; i < jList.size(); i++) {
/* 50 */         boolean checked; JSONObject jo = jList.getJSONObject(i);
/*    */         
/* 52 */         if ("".equals(jo.getString("check"))) {
/* 53 */           checked = false;
/*    */         } else {
/* 55 */           checked = jo.getBoolean("check");
/*    */         } 
/* 57 */         if (checked) {
/* 58 */           PersonHZYLDTO a = new PersonHZYLDTO();
/* 59 */           a.setAac003(jo.getString("aac003"));
/* 60 */           a.setAac004(jo.getString("aac004"));
/* 61 */           a.setAae135(jo.getString("aae135"));
/* 62 */           a.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 63 */           list.add(a);
/*    */         } 
/*    */       } 
/* 66 */       dto.setPersonList(list);
/*    */ 
/*    */ 
/*    */       
/* 70 */       trans = sess.beginTransaction();
/* 71 */       doSuccess(request, "ok", (new OrganizationChangeVS()).save(dto));
/* 72 */       trans.commit();
/* 73 */     } catch (Exception e) {
/* 74 */       if (trans != null)
/* 75 */         trans.rollback(); 
/* 76 */       doError(request, e);
/*    */     } 
/* 78 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\organizationchange\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
