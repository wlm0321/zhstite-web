/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.remotesurvivalaccreditation;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.oldage.bs.RemotesurvivalaccreditationItemDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.remotesurvivalaccreditation.RemotesurvivalaccreditationForm;
/*    */ import com.insigma.siis.local.module.oldagemgmt.remotesurvivalaccreditation.RemotesurvivalaccreditationFormDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.remotesurvivalaccreditation.RemotesurvivalaccreditationVS;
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
/* 33 */     HBSession sess = HBUtil.getHBSession();
/* 34 */     HBTransaction trans = null;
/*    */     try {
/* 36 */       RemotesurvivalaccreditationFormDTO remotesurvivalaccreditationFormDTO = new RemotesurvivalaccreditationFormDTO();
/* 37 */       BeanUtil.propertyCopy(actionForm, remotesurvivalaccreditationFormDTO);
/*    */       
/* 39 */       List<RemotesurvivalaccreditationItemDTO> arraylist = new ArrayList<RemotesurvivalaccreditationItemDTO>();
/* 40 */       JSONArray jList = JSONArray.fromObject(((RemotesurvivalaccreditationForm)actionForm).getListData());
/* 41 */       for (int i = 0; i < jList.size(); i++) {
/* 42 */         JSONObject jObj = jList.getJSONObject(i);
/* 43 */         boolean checked = jObj.getBoolean("check");
/* 44 */         if (checked) {
/* 45 */           RemotesurvivalaccreditationItemDTO itemdto = new RemotesurvivalaccreditationItemDTO();
/* 46 */           itemdto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 47 */           itemdto.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/* 48 */           itemdto.setAaz159(Long.valueOf(jObj.getLong("aaz159")));
/*    */           
/* 50 */           arraylist.add(itemdto);
/*    */         } 
/*    */       } 
/* 53 */       remotesurvivalaccreditationFormDTO.setList(arraylist);
/* 54 */       trans = sess.beginTransaction();
/* 55 */       (new RemotesurvivalaccreditationVS())
/* 56 */         .save(remotesurvivalaccreditationFormDTO);
/* 57 */       doSuccess(request, "ok", null);
/* 58 */       trans.commit();
/* 59 */     } catch (Exception e) {
/* 60 */       if (trans != null)
/* 61 */         trans.rollback(); 
/* 62 */       doError(request, e);
/*    */     } 
/* 64 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\remotesurvivalaccreditation\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
