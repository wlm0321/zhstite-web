/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.stopsixmonths;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.insuredmgmt.stopsixmonths.Ac23DTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.stopsixmonths.StopInfoDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.stopsixmonths.StopSixMonthsForm;
/*    */ import com.insigma.siis.local.module.insuredmgmt.stopsixmonths.StopSixMonthsVS;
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
/*    */ 
/*    */ 
/*    */ public class StopsaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward stopsave(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 38 */     HBSession sess = HBUtil.getHBSession();
/* 39 */     HBTransaction trans = null;
/*    */     try {
/* 41 */       StopInfoDTO svdto = new StopInfoDTO();
/* 42 */       List<Ac23DTO> ac01Lst = new ArrayList<Ac23DTO>();
/* 43 */       JSONArray jList = JSONArray.fromObject(((StopSixMonthsForm)actionForm).getStopInfoData());
/* 44 */       for (int i = 0; i < jList.size(); i++) {
/* 45 */         JSONObject jo = jList.getJSONObject(i);
/* 46 */         if (jo.getBoolean("check")) {
/* 47 */           Ac23DTO dto = new Ac23DTO();
/* 48 */           dto.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 49 */           dto.setAaz308(Long.valueOf(jo.getLong("aaz308")));
/* 50 */           dto.setEac160(jo.getString("eac160"));
/* 51 */           ac01Lst.add(dto);
/*    */         } 
/*    */       } 
/* 54 */       svdto.setList(ac01Lst);
/* 55 */       trans = sess.beginTransaction();
/* 56 */       doSuccess(request, "ok", (
/* 57 */           new StopSixMonthsVS()).stopsave(svdto));
/* 58 */       trans.commit();
/* 59 */     } catch (Exception e) {
/* 60 */       if (trans != null)
/* 61 */         trans.rollback(); 
/* 62 */       doError(request, e);
/*    */     } 
/* 64 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\stopsixmonths\StopsaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
