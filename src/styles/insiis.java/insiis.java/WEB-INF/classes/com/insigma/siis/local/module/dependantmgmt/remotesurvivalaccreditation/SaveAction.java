/*    */ package WEB.com.insigma.siis.local.module.dependantmgmt.remotesurvivalaccreditation;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.dependant.bs.RemotesurvivalaccreditationItemDTO;
/*    */ import com.insigma.siis.local.module.dependantmgmt.remotesurvivalaccreditation.RemoteSurvivalAccreditationForm;
/*    */ import com.insigma.siis.local.module.dependantmgmt.remotesurvivalaccreditation.RemoteSurvivalAccreditationFormDTO;
/*    */ import com.insigma.siis.local.module.dependantmgmt.remotesurvivalaccreditation.RemoteSurvivalAccreditationVS;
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
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 34 */     HBSession sess = HBUtil.getHBSession();
/* 35 */     HBTransaction trans = null;
/*    */     try {
/* 37 */       RemoteSurvivalAccreditationFormDTO remotesurvivalaccreditationFormDTO = new RemoteSurvivalAccreditationFormDTO();
/* 38 */       BeanUtil.copyFormBeanToDTO(actionForm, 
/* 39 */           remotesurvivalaccreditationFormDTO);
/*    */ 
/*    */       
/* 42 */       List<RemotesurvivalaccreditationItemDTO> arraylist = new ArrayList<RemotesurvivalaccreditationItemDTO>();
/* 43 */       JSONArray jList = JSONArray.fromObject(((RemoteSurvivalAccreditationForm)actionForm).getListData());
/* 44 */       for (int i = 0; i < jList.size(); i++) {
/* 45 */         JSONObject jObj = jList.getJSONObject(i);
/*    */         
/* 47 */         if (jObj.get("check") != null && jObj.getBoolean("check")) {
/* 48 */           RemotesurvivalaccreditationItemDTO itemdto = new RemotesurvivalaccreditationItemDTO();
/* 49 */           itemdto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 50 */           itemdto.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/* 51 */           itemdto.setAaz159(Long.valueOf(jObj.getLong("aaz159")));
/* 52 */           itemdto.setTxgz(Double.valueOf(jObj.getDouble("txgz")));
/* 53 */           arraylist.add(itemdto);
/*    */         } 
/*    */       } 
/* 56 */       remotesurvivalaccreditationFormDTO.setList(arraylist);
/* 57 */       trans = sess.beginTransaction();
/* 58 */       (new RemoteSurvivalAccreditationVS())
/* 59 */         .save(remotesurvivalaccreditationFormDTO);
/* 60 */       doSuccess(request, "ok", null);
/* 61 */       trans.commit();
/* 62 */     } catch (Exception e) {
/* 63 */       if (trans != null)
/* 64 */         trans.rollback(); 
/* 65 */       doError(request, e);
/*    */     } 
/* 67 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\dependantmgmt\remotesurvivalaccreditation\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
