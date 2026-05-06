/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.cooperativemedfundcalccancel;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.CooperativeMedFundCalcCancelBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.CooperativeMedFundCalcDTO;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.cooperativemedfundcalccancel.CooperativeMedFundCalcCancelSaveDTO;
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
/*    */ 
/*    */ public class CooperativeMedFundCalcCancelVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<CooperativeMedFundCalcDTO> loadInsureInfo(Long aaz001, Long aac001, String eac132, String aae135) throws AppException {
/* 29 */     CooperativeMedFundCalcCancelBS bs = new CooperativeMedFundCalcCancelBS();
/* 30 */     return bs.loadInsureInfo(aaz001, aac001, eac132, aae135);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(CooperativeMedFundCalcCancelSaveDTO saveDTO) throws AppException {
/* 36 */     CooperativeMedFundCalcCancelBS bs = new CooperativeMedFundCalcCancelBS();
/* 37 */     Long aaz002 = BusinessLogBS.initializeBusLog("N20012", "1");
/* 38 */     bs.setAaz002(aaz002);
/* 39 */     JSONArray jList = JSONArray.fromObject(saveDTO.getGridData());
/* 40 */     Long aaz308 = Long.valueOf(0L);
/*    */     
/* 42 */     Long aaz001 = saveDTO.getAaz001();
/* 43 */     for (int i = 0; i < jList.size(); i++) {
/* 44 */       JSONObject jObj = jList.getJSONObject(i);
/* 45 */       boolean checked = jObj.getBoolean("check");
/* 46 */       if (checked) {
/* 47 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 48 */         Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/* 49 */         Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 50 */         Long aaz289 = Long.valueOf(jObj.getLong("aaz289"));
/* 51 */         Long aaz308_old = Long.valueOf(jObj.getLong("aaz308"));
/* 52 */         CooperativeMedFundCalcDTO dto = new CooperativeMedFundCalcDTO();
/* 53 */         if (jObj.getString("eac132") != null && !"".equals(jObj.getString("eac132").trim())) {
/* 54 */           String eac132 = jObj.getString("eac132");
/* 55 */           dto.setEac132(eac132.trim());
/*    */         } 
/* 57 */         dto.setAac001(aac001);
/* 58 */         dto.setAaz157(aaz157);
/* 59 */         dto.setAaz159(aaz159);
/* 60 */         dto.setAaz289(aaz289);
/* 61 */         dto.setAaz001(aaz001);
/*    */         
/* 63 */         aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC45");
/* 64 */         dto.setAaz308(aaz308);
/* 65 */         dto.setAaz308_old(aaz308_old);
/* 66 */         bs.save(dto);
/*    */       } 
/*    */     } 
/*    */     
/* 70 */     AuditManager.addAudit(aaz002);
/* 71 */     return aaz002;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\cooperativemedfundcalccancel\CooperativeMedFundCalcCancelVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
