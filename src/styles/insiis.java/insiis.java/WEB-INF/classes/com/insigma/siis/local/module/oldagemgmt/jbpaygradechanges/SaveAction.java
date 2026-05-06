/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.jbpaygradechanges;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.AB02DTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbpaygradechanges.JBpaygradechangesDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbpaygradechanges.JBpaygradechangesForm;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbpaygradechanges.JBpaygradechangesVS;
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
/* 37 */       JBpaygradechangesDTO dto = new JBpaygradechangesDTO();
/* 38 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 39 */       List<AB02DTO> list3Lst = new ArrayList<AB02DTO>();
/* 40 */       JSONArray jList3 = JSONArray.fromObject(((JBpaygradechangesForm)actionForm).getList3Data());
/* 41 */       for (int i = 0; i < jList3.size(); i++) {
/* 42 */         boolean checked; JSONObject jo = jList3.getJSONObject(i);
/*    */         
/* 44 */         if (jo.containsKey("check")) {
/* 45 */           checked = jo.getBoolean("check");
/*    */         } else {
/* 47 */           checked = false;
/*    */         } 
/* 49 */         if (checked) {
/* 50 */           AB02DTO ab02 = new AB02DTO();
/* 51 */           if (jo.containsKey("aab033"))
/* 52 */             ab02.setAab033(jo.getString("aab033")); 
/* 53 */           if (jo.containsKey("aae140"))
/* 54 */             ab02.setAae140(jo.getString("aae140")); 
/* 55 */           if (jo.containsKey("aaz289"))
/* 56 */             ab02.setAaz289(jo.getString("aaz289")); 
/* 57 */           if (jo.containsKey("aaa027"))
/* 58 */             ab02.setAaa027(jo.getString("aaa027")); 
/* 59 */           if (jo.containsKey("eac086"))
/* 60 */             ab02.setEac086(jo.getString("eac086")); 
/* 61 */           if (jo.containsKey("ezd001"))
/* 62 */             ab02.setEzd001(jo.getString("ezd001")); 
/* 63 */           if (jo.containsKey("aac013"))
/* 64 */             ab02.setAac013(jo.getString("aac013")); 
/* 65 */           if (jo.containsKey("aic020"))
/* 66 */             ab02.setAic020(Double.valueOf(jo.getDouble("aic020"))); 
/* 67 */           list3Lst.add(ab02);
/*    */         } 
/*    */       } 
/* 70 */       dto.setList3Data(list3Lst);
/* 71 */       trans = sess.beginTransaction();
/* 72 */       doSuccess(request, "ok", (new JBpaygradechangesVS()).save(dto));
/* 73 */       trans.commit();
/* 74 */     } catch (Exception e) {
/* 75 */       if (trans != null)
/* 76 */         trans.rollback(); 
/* 77 */       doError(request, e);
/*    */     } 
/* 79 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\jbpaygradechanges\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
