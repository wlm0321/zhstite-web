/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.cooperativemedfundcalc;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.CooperativeMedFundCalcBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.CooperativeMedFundCalcDTO;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.cooperativemedfundcalc.CooperativeMedFundCalcSaveDTO;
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
/*    */ public class CooperativeMedFundCalcVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<CooperativeMedFundCalcDTO> loadInsureInfo(Long aaz001, Long aac001, String eac132, String aae135, Long nd) throws AppException {
/* 26 */     CooperativeMedFundCalcBS bs = new CooperativeMedFundCalcBS();
/* 27 */     return bs.loadInsureInfo(aaz001, aac001, eac132, aae135, nd);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Double getMoneyByAaz289(Long aaz289, String nd) throws AppException {
/* 37 */     CooperativeMedFundCalcBS bs = new CooperativeMedFundCalcBS();
/* 38 */     return bs.getMoneyByAaz289(aaz289, nd);
/*    */   }
/*    */ 
/*    */   
/*    */   public Long save(CooperativeMedFundCalcSaveDTO saveDTO) throws AppException {
/* 43 */     CooperativeMedFundCalcBS bs = new CooperativeMedFundCalcBS();
/* 44 */     Long aaz002 = BusinessLogBS.initializeBusLog("N20008", "1");
/* 45 */     bs.setAaz002(aaz002);
/* 46 */     JSONArray jList = JSONArray.fromObject(saveDTO.getGridData());
/* 47 */     Long aaz308 = Long.valueOf(0L);
/*    */     
/* 49 */     Long aaz001 = saveDTO.getAaz001();
/* 50 */     Long nd = saveDTO.getNd();
/* 51 */     for (int i = 0; i < jList.size(); i++) {
/* 52 */       JSONObject jObj = jList.getJSONObject(i);
/* 53 */       boolean checked = jObj.getBoolean("check");
/* 54 */       if (checked) {
/* 55 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 56 */         Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/* 57 */         Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 58 */         Long aaz289 = Long.valueOf(jObj.getLong("aaz289"));
/* 59 */         CooperativeMedFundCalcDTO dto = new CooperativeMedFundCalcDTO();
/* 60 */         if (jObj.getString("eac132") != null && !"".equals(jObj.getString("eac132").trim())) {
/* 61 */           String eac132 = jObj.getString("eac132");
/* 62 */           dto.setEac132(eac132.trim());
/*    */         } 
/* 64 */         dto.setAac001(aac001);
/* 65 */         dto.setAaz157(aaz157);
/* 66 */         dto.setAaz159(aaz159);
/* 67 */         dto.setAaz289(aaz289);
/* 68 */         dto.setAaz001(aaz001);
/* 69 */         dto.setNd(nd);
/*    */         
/* 71 */         aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC45");
/* 72 */         dto.setAaz308(aaz308);
/*    */         
/* 74 */         bs.save(dto);
/*    */       } 
/*    */     } 
/*    */ 
/*    */     
/* 79 */     AuditManager.addAudit(aaz002);
/* 80 */     PrintManager.addBillPrint("JX11071903", "", "aaz002 " + aaz002, true, 1);
/* 81 */     PrintManager.addBillPrint("JX11071904", "", "aaz002 " + aaz002, true, 2);
/* 82 */     return aaz002;
/*    */   }
/*    */   
/*    */   public void audit(Long businessID) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\cooperativemedfundcalc\CooperativeMedFundCalcVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
