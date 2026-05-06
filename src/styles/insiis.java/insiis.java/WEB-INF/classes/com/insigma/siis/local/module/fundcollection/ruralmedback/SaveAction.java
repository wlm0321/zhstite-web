/*    */ package WEB.com.insigma.siis.local.module.fundcollection.ruralmedback;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.module.fundcollection.ruralmedback.PersonUnitsDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.ruralmedback.PersonUnitsForm;
/*    */ import com.insigma.siis.local.module.fundcollection.ruralmedback.PersonUnitsVS;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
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
/* 35 */     HBSession sess = HBUtil.getHBSession();
/* 36 */     HBTransaction trans = null;
/*    */     try {
/* 38 */       PersonUnitsDTO savedto = new PersonUnitsDTO();
/* 39 */       BeanUtil.copyFormBeanToDTO(actionForm, savedto);
/* 40 */       List<Ac20DTO> gridlist = new ArrayList<Ac20DTO>();
/* 41 */       JSONArray jList = JSONArray.fromObject(((PersonUnitsForm)actionForm).getAc25Data());
/* 42 */       for (int i = 0; i < jList.size(); i++) {
/* 43 */         JSONObject jo = jList.getJSONObject(i);
/* 44 */         Ac20DTO dto = new Ac20DTO();
/* 45 */         dto.setAae140(jo.getString("aae140"));
/* 46 */         dto.setAaz159(Long.valueOf(jo.getLong("aaz159")));
/* 47 */         dto.setAaz157(Long.valueOf(jo.getLong("aaz157")));
/* 48 */         dto.setAaz001(Long.valueOf(jo.getLong("aaz001")));
/* 49 */         gridlist.add(dto);
/*    */       } 
/* 51 */       savedto.setAc25Data(gridlist);
/* 52 */       trans = sess.beginTransaction();
/* 53 */       doSuccess(request, "ok", (new PersonUnitsVS()).save(savedto));
/* 54 */       trans.commit();
/* 55 */     } catch (Exception e) {
/* 56 */       if (trans != null)
/* 57 */         trans.rollback(); 
/* 58 */       doError(request, e);
/*    */     } 
/* 60 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\ruralmedback\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
