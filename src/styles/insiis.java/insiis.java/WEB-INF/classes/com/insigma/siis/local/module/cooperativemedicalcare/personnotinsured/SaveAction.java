/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.personnotinsured;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.PersonHZYLDTO;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.PersonNotInsuredDTO;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.personnotinsured.PersonNotInsuredForm;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.personnotinsured.PersonNotInsuredVS;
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
/* 36 */     HBSession sess = HBUtil.getHBSession();
/* 37 */     HBTransaction trans = null;
/*    */     try {
/* 39 */       PersonNotInsuredDTO dto = new PersonNotInsuredDTO();
/*    */       
/* 41 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 42 */       List<PersonHZYLDTO> list = new ArrayList<PersonHZYLDTO>();
/* 43 */       JSONArray jList = JSONArray.fromObject(((PersonNotInsuredForm)actionForm).getListData());
/*    */       
/* 45 */       for (int i = 0; i < jList.size(); i++) {
/* 46 */         boolean checked; JSONObject jo = jList.getJSONObject(i);
/*    */         
/* 48 */         if ("".equals(jo.getString("check"))) {
/* 49 */           checked = false;
/*    */         } else {
/* 51 */           checked = jo.getBoolean("check");
/*    */         } 
/* 53 */         if (checked) {
/* 54 */           PersonHZYLDTO a = new PersonHZYLDTO();
/* 55 */           a.setAac003(jo.getString("aac003"));
/* 56 */           a.setAac004(jo.getString("aac004"));
/* 57 */           a.setAae135(jo.getString("aae135"));
/* 58 */           a.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 59 */           a.setEac136(jo.getString("eac136"));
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
/* 72 */           list.add(a);
/*    */         } 
/*    */       } 
/* 75 */       dto.setPersonList(list);
/*    */ 
/*    */ 
/*    */       
/* 79 */       trans = sess.beginTransaction();
/* 80 */       doSuccess(request, "ok", (new PersonNotInsuredVS()).save(dto));
/* 81 */       trans.commit();
/* 82 */     } catch (Exception e) {
/* 83 */       if (trans != null)
/* 84 */         trans.rollback(); 
/* 85 */       doError(request, e);
/*    */     } 
/* 87 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\personnotinsured\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
