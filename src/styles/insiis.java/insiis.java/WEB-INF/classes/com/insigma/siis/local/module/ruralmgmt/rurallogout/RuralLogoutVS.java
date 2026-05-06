/*    */ package WEB.com.insigma.siis.local.module.ruralmgmt.rurallogout;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.ruralmgmt.bs.RuralLogoutBS;
/*    */ import com.insigma.siis.local.business.ruralmgmt.bs.RuralLogoutDTO;
/*    */ import com.insigma.siis.local.business.ruralmgmt.bs.RuralLogoutSaveDTO;
/*    */ import com.insigma.siis.local.module.ruralmgmt.rurallogout.RuralLogoutFormDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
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
/*    */ public class RuralLogoutVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<RuralLogoutDTO> loadBasicMessage(Long aaz001) throws AppException {
/* 30 */     RuralLogoutBS ruralLogoutBS = new RuralLogoutBS();
/* 31 */     return ruralLogoutBS.loadBasicMessage(aaz001);
/*    */   }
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
/*    */   public List<RuralLogoutDTO> loadBasicMessage1(Long aac001) throws AppException {
/* 46 */     RuralLogoutBS ruralLogoutBS = new RuralLogoutBS();
/* 47 */     return ruralLogoutBS.loadBasicMessage1(aac001);
/*    */   }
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
/*    */   public void save(RuralLogoutFormDTO ruralLogoutFormDTO) throws AppException {
/* 64 */     Long aaz002 = BusinessLogBS.initializeBusLog("T30009", "2");
/*    */     
/* 66 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC02");
/*    */ 
/*    */     
/* 69 */     List<RuralLogoutSaveDTO> items = new ArrayList<RuralLogoutSaveDTO>();
/* 70 */     JSONArray jList = JSONArray.fromObject(ruralLogoutFormDTO.getItemsData());
/*    */     
/* 72 */     for (int i = 0; i < jList.size(); i++) {
/* 73 */       JSONObject jObj = jList.getJSONObject(i);
/* 74 */       RuralLogoutSaveDTO dto = new RuralLogoutSaveDTO();
/* 75 */       dto.setAaz308(aaz308);
/* 76 */       dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 77 */       items.add(dto);
/*    */     } 
/*    */     
/* 80 */     RuralLogoutBS ruralLogoutBS = new RuralLogoutBS();
/* 81 */     ruralLogoutBS.setItems(items);
/*    */     
/* 83 */     ruralLogoutBS.save();
/*    */     
/* 85 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\rurallogout\RuralLogoutVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
