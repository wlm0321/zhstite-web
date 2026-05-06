/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.retireactivefee;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.oldage.bs.RetireactivefeeItemDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.retireactivefee.RetireactivefeeForm;
/*    */ import com.insigma.siis.local.module.oldagemgmt.retireactivefee.RetireactivefeeFormDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.retireactivefee.RetireactivefeeVS;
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
/* 37 */       RetireactivefeeFormDTO rfFormDTO = new RetireactivefeeFormDTO();
/*    */       
/* 39 */       BeanUtil.propertyCopy(actionForm, rfFormDTO);
/* 40 */       List<RetireactivefeeItemDTO> arraylist = new ArrayList<RetireactivefeeItemDTO>();
/* 41 */       JSONArray jList = JSONArray.fromObject(((RetireactivefeeForm)actionForm).getListData());
/*    */       
/* 43 */       for (int i = 0; i < jList.size(); i++) {
/* 44 */         JSONObject jObj = jList.getJSONObject(i);
/* 45 */         boolean checked = jObj.getBoolean("check");
/* 46 */         if (checked) {
/* 47 */           RetireactivefeeItemDTO itemdto = new RetireactivefeeItemDTO();
/* 48 */           itemdto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 49 */           itemdto.setAic161(jObj.getString("aic161"));
/* 50 */           itemdto.setAaz159(Long.valueOf(jObj.getLong("aaz159")));
/* 51 */           itemdto.setEac046(Double.valueOf(jObj.getDouble("eac046")));
/* 52 */           arraylist.add(itemdto);
/*    */         } 
/*    */       } 
/*    */       
/* 56 */       rfFormDTO.setList(arraylist);
/* 57 */       trans = sess.beginTransaction();
/* 58 */       (new RetireactivefeeVS()).save(rfFormDTO);
/* 59 */       doSuccess(request, "ok", null);
/* 60 */       trans.commit();
/* 61 */     } catch (Exception e) {
/* 62 */       if (trans != null)
/* 63 */         trans.rollback(); 
/* 64 */       doError(request, e);
/*    */     } 
/* 66 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\retireactivefee\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
