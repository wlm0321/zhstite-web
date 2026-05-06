/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.batchAdjustAged2;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustAged2BS;
/*    */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustSaveDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitBatchAdjustItemDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.PersonInfoDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.batchAdjustAged2.BatchAdjustAged2FormDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BatchAdjustAged2VS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<PersonInfoDTO> loadPersons(String eae003, String eae031) throws AppException {
/* 25 */     return (new BatchAdjustAged2BS()).loadPersons(eae003, eae031);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(BatchAdjustAged2FormDTO batchAdjustAged2FormDTO) throws AppException {
/* 33 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10015", "2");
/*    */     
/* 35 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACE2");
/*    */ 
/*    */     
/* 38 */     SysCal syscal = new SysCal();
/*    */     
/* 40 */     BatchAdjustSaveDTO batchAdjustSaveDTO = new BatchAdjustSaveDTO();
/* 41 */     BeanUtil.propertyCopy(batchAdjustAged2FormDTO, batchAdjustSaveDTO);
/* 42 */     batchAdjustSaveDTO.setAae002(syscal.getPyym());
/* 43 */     batchAdjustSaveDTO.setAaz002(aaz002);
/* 44 */     batchAdjustSaveDTO.setAaz308(aaz308);
/*    */     
/* 46 */     BatchAdjustAged2BS batchAdjustAged2BS = new BatchAdjustAged2BS();
/* 47 */     batchAdjustAged2BS.setBatchAdjustSaveDTO(batchAdjustSaveDTO);
/*    */ 
/*    */ 
/*    */     
/* 51 */     List<BenefitBatchAdjustItemDTO> items = new ArrayList<BenefitBatchAdjustItemDTO>();
/* 52 */     JSONArray jList = JSONArray.fromObject(batchAdjustAged2FormDTO.getItemsData());
/*    */     
/* 54 */     for (int i = 0; i < jList.size(); i++) {
/* 55 */       JSONObject jObj = jList.getJSONObject(i);
/* 56 */       BenefitBatchAdjustItemDTO dto = new BenefitBatchAdjustItemDTO();
/* 57 */       dto.setAaz308(aaz308);
/* 58 */       dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 59 */       dto.setEae034(Double.valueOf(jObj.getDouble("eae034")));
/* 60 */       items.add(dto);
/*    */     } 
/*    */     
/* 63 */     batchAdjustAged2BS.setItems(items);
/* 64 */     batchAdjustAged2BS.save();
/* 65 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 73 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\batchAdjustAged2\BatchAdjustAged2VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
