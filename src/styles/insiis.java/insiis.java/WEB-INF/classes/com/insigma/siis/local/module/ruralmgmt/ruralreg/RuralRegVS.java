/*    */ package WEB.com.insigma.siis.local.module.ruralmgmt.ruralreg;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.DateUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.ruralmgmt.bs.RuralRegBS;
/*    */ import com.insigma.siis.local.business.ruralmgmt.bs.RuralRegDTO;
/*    */ import com.insigma.siis.local.module.ruralmgmt.ruralreg.RuralRegFormDTO;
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
/*    */ public class RuralRegVS
/*    */   extends VSSupport
/*    */ {
/*    */   public RuralRegDTO eac001Verify(String eac001) throws AppException {
/* 28 */     RuralRegBS ruralRegBS = new RuralRegBS();
/* 29 */     return ruralRegBS.eac001Verify(eac001);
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
/*    */   public void save(RuralRegFormDTO ruralRegFormDTO) throws AppException {
/* 46 */     Long aaz002 = BusinessLogBS.initializeBusLog("T30008", "2");
/*    */     
/* 48 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC01");
/*    */ 
/*    */     
/* 51 */     List<RuralRegDTO> items = new ArrayList<RuralRegDTO>();
/* 52 */     JSONArray jList = JSONArray.fromObject(ruralRegFormDTO.getListData());
/*    */     
/* 54 */     for (int i = 0; i < jList.size(); i++) {
/* 55 */       JSONObject jObj = jList.getJSONObject(i);
/* 56 */       RuralRegDTO dto = new RuralRegDTO();
/* 57 */       dto.setAaz308(aaz308);
/* 58 */       dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 59 */       dto.setEac001(jObj.getString("eac001"));
/* 60 */       dto.setAac003(jObj.getString("aac003"));
/* 61 */       dto.setAac004(jObj.getString("aac004"));
/* 62 */       dto.setAae135(jObj.getString("aae135"));
/* 63 */       dto.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/* 64 */       dto.setEab001(jObj.getString("eab001"));
/* 65 */       dto.setAae044(jObj.getString("aae044"));
/* 66 */       dto.setAac006(Long.valueOf(Long.parseLong(jObj.getString("aac006").replaceAll("-", ""))));
/* 67 */       if (jObj.containsKey("aae006")) {
/* 68 */         dto.setAae006(jObj.getString("aae006"));
/*    */       }
/* 70 */       dto.setAae022(Double.valueOf(jObj.getDouble("aae022")));
/* 71 */       dto.setAae024(Double.valueOf(jObj.getDouble("aae024")));
/* 72 */       dto.setAae058(Double.valueOf(jObj.getDouble("aae058")));
/* 73 */       dto.setEae045(Double.valueOf(jObj.getDouble("eae045")));
/* 74 */       dto.setEae046(DateUtil.parseDate(jObj.getString("eae046")));
/* 75 */       if (jObj.containsKey("aae005")) {
/* 76 */         dto.setAae005(jObj.getString("aae005"));
/*    */       }
/* 78 */       dto.setAae013(jObj.getString("aae013"));
/*    */       
/* 80 */       if (dto.getAac001().intValue() == 0) {
/* 81 */         dto.setFlag("0");
/* 82 */         System.out.println("鏂板");
/*    */       } else {
/* 84 */         dto.setFlag("1");
/* 85 */         System.out.println("淇敼");
/*    */       } 
/* 87 */       items.add(dto);
/*    */     } 
/*    */     
/* 90 */     RuralRegBS ruralRegBS = new RuralRegBS();
/* 91 */     ruralRegBS.setItems(items);
/* 92 */     ruralRegBS.save();
/*    */     
/* 94 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\ruralreg\RuralRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
