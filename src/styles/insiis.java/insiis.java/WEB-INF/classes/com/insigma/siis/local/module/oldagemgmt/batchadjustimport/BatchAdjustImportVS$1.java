/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.batchadjustimport;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.common.bs.Aa1aBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustImportBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustSaveDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitBatchAdjustItemDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.batchadjustimport.BatchAdjustImportVS;
/*     */ import com.insigma.siis.local.module.oldagemgmt.batchadjustimport.BenefitAdjustImportFormDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class null
/*     */   implements IEventAudit
/*     */ {
/*     */   public void eventAudit(Long aaz308, String aaz309) throws AppException {
/*  79 */     String jsonStr = Aa1aBS.getForm(aaz002, aaz308).getJson();
/*  80 */     BenefitAdjustImportFormDTO benefitAdjustImportFormDTO = (BenefitAdjustImportFormDTO)JSONObject.toBean(JSONObject.fromObject(jsonStr), BenefitAdjustImportFormDTO.class);
/*     */     
/*  82 */     SysCal syscal = new SysCal();
/*  83 */     BatchAdjustSaveDTO batchAdjustSaveDTO = new BatchAdjustSaveDTO();
/*  84 */     BeanUtil.propertyCopy(benefitAdjustImportFormDTO, batchAdjustSaveDTO);
/*  85 */     batchAdjustSaveDTO.setAae002(syscal.getPyym());
/*  86 */     batchAdjustSaveDTO.setAaz002(aaz002);
/*  87 */     batchAdjustSaveDTO.setAaz308(aaz308);
/*     */     
/*  89 */     BatchAdjustImportBS batchAdjustImportBS = new BatchAdjustImportBS();
/*  90 */     batchAdjustImportBS.setBatchAdjustSaveDTO(batchAdjustSaveDTO);
/*     */ 
/*     */ 
/*     */     
/*  94 */     List<BenefitBatchAdjustItemDTO> items = new ArrayList<BenefitBatchAdjustItemDTO>();
/*  95 */     JSONArray jList = JSONArray.fromObject(benefitAdjustImportFormDTO.getItemsData());
/*     */     
/*  97 */     for (int i = 0; i < jList.size(); i++) {
/*  98 */       JSONObject jObj = jList.getJSONObject(i);
/*  99 */       BenefitBatchAdjustItemDTO dto = new BenefitBatchAdjustItemDTO();
/* 100 */       dto.setAaz308(aaz308);
/* 101 */       dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 102 */       dto.setEae034(Double.valueOf(jObj.getDouble("eae034")));
/* 103 */       items.add(dto);
/*     */     } 
/*     */     
/* 106 */     batchAdjustImportBS.setItems(items);
/* 107 */     batchAdjustImportBS.save();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\batchadjustimport\BatchAdjustImportVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
