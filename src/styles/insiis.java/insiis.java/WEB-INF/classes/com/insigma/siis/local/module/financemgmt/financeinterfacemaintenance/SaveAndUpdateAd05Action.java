/*    */ package WEB.com.insigma.siis.local.module.financemgmt.financeinterfacemaintenance;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceInterfaceMaintenanceDTO;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceInterfaceMaintenanceDetailDTO;
/*    */ import com.insigma.siis.local.module.financemgmt.financeinterfacemaintenance.FinanceInterfaceMaintenanceForm;
/*    */ import com.insigma.siis.local.module.financemgmt.financeinterfacemaintenance.FinanceInterfaceMaintenanceVS;
/*    */ import java.util.ArrayList;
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
/*    */ 
/*    */ 
/*    */ public class SaveAndUpdateAd05Action
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward saveAndUpdateAd05(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 40 */     HBSession sess = HBUtil.getHBSession();
/* 41 */     HBTransaction trans = null;
/*    */     try {
/* 43 */       FinanceInterfaceMaintenanceDTO dto = new FinanceInterfaceMaintenanceDTO();
/* 44 */       BeanUtil.copyFormBeanToDTO(actionForm, dto);
/* 45 */       ArrayList<FinanceInterfaceMaintenanceDetailDTO> arraylist = new ArrayList<FinanceInterfaceMaintenanceDetailDTO>();
/* 46 */       JSONArray jList = JSONArray.fromObject(((FinanceInterfaceMaintenanceForm)actionForm).getAd05ListData());
/* 47 */       for (int i = 0; i < jList.size(); i++) {
/* 48 */         JSONObject jObj = jList.getJSONObject(i);
/* 49 */         FinanceInterfaceMaintenanceDetailDTO fdto = new FinanceInterfaceMaintenanceDetailDTO();
/* 50 */         fdto.setEad020(Long.valueOf(jObj.getLong("ead020")));
/* 51 */         fdto.setEad002(Long.valueOf(jObj.getLong("ead002")));
/* 52 */         fdto.setEad021(jObj.getString("ead021"));
/* 53 */         fdto.setEad022(jObj.getString("ead022"));
/* 54 */         if (jObj.containsKey("ead023") && 
/* 55 */           jObj.get("ead023") != null && !jObj.get("ead023").toString().equals("")) {
/* 56 */           fdto.setEad023(Long.valueOf(jObj.getLong("ead023")));
/*    */         }
/*    */         
/* 59 */         if (jObj.containsKey("ead024"))
/* 60 */           fdto.setEad024(jObj.getString("ead024")); 
/* 61 */         if (jObj.containsKey("ead025"))
/* 62 */           fdto.setEad025(jObj.getString("ead025")); 
/* 63 */         if (jObj.containsKey("ead026"))
/* 64 */           fdto.setEad026(jObj.getString("ead026")); 
/* 65 */         fdto.setAae100(jObj.getString("aae100"));
/* 66 */         if (jObj.containsKey("ead162") && 
/* 67 */           jObj.get("ead162") != null && !jObj.get("ead162").toString().equals("")) {
/* 68 */           fdto.setEad162(Long.valueOf(jObj.getLong("ead162")));
/*    */         }
/*    */         
/* 71 */         if (jObj.containsKey("eae016"))
/* 72 */           fdto.setEae016(jObj.getString("eae016")); 
/* 73 */         if (jObj.containsKey("ead163"))
/* 74 */           fdto.setEad163(jObj.getString("ead163")); 
/* 75 */         arraylist.add(fdto);
/*    */       } 
/* 77 */       dto.setList(arraylist);
/* 78 */       trans = sess.beginTransaction();
/* 79 */       doSuccess(request, "ok", (
/* 80 */           new FinanceInterfaceMaintenanceVS()).saveAndUpdateAd05(dto));
/* 81 */       trans.commit();
/* 82 */     } catch (Exception e) {
/* 83 */       if (trans != null)
/* 84 */         trans.rollback(); 
/* 85 */       doError(request, e);
/*    */     } 
/* 87 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\financeinterfacemaintenance\SaveAndUpdateAd05Action.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
