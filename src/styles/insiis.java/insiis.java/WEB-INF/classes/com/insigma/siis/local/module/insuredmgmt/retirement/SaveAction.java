/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.retirement;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.module.insuredmgmt.retirement.RetirementDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.retirement.RetirementForm;
/*    */ import com.insigma.siis.local.module.insuredmgmt.retirement.RetirementVS;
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
/* 34 */     HBSession sess = HBUtil.getHBSession();
/* 35 */     HBTransaction trans = null;
/* 36 */     RetirementDTO dto = new RetirementDTO();
/*    */     
/*    */     try {
/* 39 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 40 */       List<RetirementDTO> relst = new ArrayList<RetirementDTO>();
/* 41 */       JSONArray jList = JSONArray.fromObject(((RetirementForm)actionForm).getGridData());
/* 42 */       for (int i = 0; i < jList.size(); i++) {
/* 43 */         JSONObject jo = jList.getJSONObject(i);
/* 44 */         boolean checked = jo.getBoolean("check");
/* 45 */         if (checked) {
/* 46 */           RetirementDTO redto = new RetirementDTO();
/*    */           
/* 48 */           redto.setAac001(Long.valueOf(jo.getString("aac001")));
/* 49 */           redto.setFlag(jo.getString("flag"));
/* 50 */           redto.setEzd001(jo.getString("ezd001"));
/* 51 */           redto.setEac001(jo.getString("eac001"));
/* 52 */           redto.setAae135(jo.getString("aae135"));
/* 53 */           redto.setAab001(jo.getString("aab001"));
/* 54 */           redto.setAac003(jo.getString("aac003"));
/* 55 */           redto.setAaz289(Long.valueOf(jo.getString("aaz289")));
/* 56 */           relst.add(redto);
/*    */         } 
/* 58 */         dto.setSavedate(relst);
/*    */       } 
/*    */ 
/*    */       
/* 62 */       (new RetirementVS()).save(dto);
/* 63 */       doSuccess(request, "ok", null);
/*    */ 
/*    */     
/*    */     }
/* 67 */     catch (Exception e) {
/* 68 */       if (trans != null)
/* 69 */         trans.rollback(); 
/* 70 */       doError(request, e);
/*    */     } 
/* 72 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\retirement\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
