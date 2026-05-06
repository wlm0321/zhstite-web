/*    */ package WEB.com.insigma.siis.local.module.fundcollection.landpayment;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.module.fundcollection.landpayment.LandPayMentDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.landpayment.LandPayMentForm;
/*    */ import com.insigma.siis.local.module.fundcollection.landpayment.LandPayMentVS;
/*    */ import com.insigma.siis.local.module.fundcollection.medicareback.MedicareBackDTO;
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
/* 39 */       LandPayMentDTO dto = new LandPayMentDTO();
/* 40 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/*    */       
/* 42 */       if (dto.getYbbj().equalsIgnoreCase("1")) {
/* 43 */         List<MedicareBackDTO> ac01list = new ArrayList<MedicareBackDTO>();
/* 44 */         JSONArray jList = JSONArray.fromObject(((LandPayMentForm)actionForm).getGridData());
/* 45 */         for (int i = 0; i < jList.size(); i++) {
/* 46 */           JSONObject jo = jList.getJSONObject(i);
/* 47 */           MedicareBackDTO ac01 = new MedicareBackDTO();
/* 48 */           ac01.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 49 */           ac01.setEac070(jo.getString("eac070"));
/* 50 */           ac01.setAic162(Long.valueOf(jo.getLong("aic162")));
/* 51 */           ac01.setAae002(Long.valueOf(jo.getLong("aae002")));
/* 52 */           ac01.setAic001(Long.valueOf(jo.getLong("aic001")));
/* 53 */           ac01.setAic002(Long.valueOf(jo.getLong("aic002")));
/* 54 */           ac01.setAic010(Double.valueOf(jo.getDouble("aic010")));
/* 55 */           ac01.setAic003(Long.valueOf(jo.getLong("aic003")));
/* 56 */           ac01.setAic011(Double.valueOf(jo.getDouble("aic011")));
/* 57 */           ac01list.add(ac01);
/*    */         } 
/* 59 */         dto.setGridLst(ac01list);
/*    */       } 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 67 */       trans = sess.beginTransaction();
/* 68 */       doSuccess(request, "ok", (new LandPayMentVS()).save(dto));
/* 69 */       trans.commit();
/* 70 */     } catch (Exception e) {
/* 71 */       if (trans != null)
/* 72 */         trans.rollback(); 
/* 73 */       doError(request, e);
/*    */     } 
/* 75 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\landpayment\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
