/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.batchadjustitemsetting;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustItemDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustItemSaveDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustItemSettingBS;
/*    */ import com.insigma.siis.local.module.oldagemgmt.batchadjustitemsetting.BatchAdjustItemFormDTO;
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
/*    */ public class BatchAdjustItemSettingVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<BatchAdjustItemDTO> loadAllBatchAdjustItems(String eae003) throws AppException {
/* 24 */     return (new BatchAdjustItemSettingBS()).loadAllBatchAdjustItems(eae003);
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
/*    */   public void save(BatchAdjustItemFormDTO batchAdjustItemFormDTO) throws AppException {
/* 37 */     BatchAdjustItemSettingBS batchAdjustItemBS = new BatchAdjustItemSettingBS();
/* 38 */     BatchAdjustItemSaveDTO saveDTO = new BatchAdjustItemSaveDTO();
/* 39 */     saveDTO.setEae003(batchAdjustItemFormDTO.getEae003());
/* 40 */     saveDTO.setAaa000(batchAdjustItemFormDTO.getAaa000());
/*    */     
/* 42 */     List<BatchAdjustItemDTO> list = new ArrayList<BatchAdjustItemDTO>();
/* 43 */     JSONArray jList = JSONArray.fromObject(batchAdjustItemFormDTO.getListData());
/* 44 */     for (int i = 0; i < jList.size(); i++) {
/* 45 */       JSONObject jObj = jList.getJSONObject(i);
/* 46 */       if (jObj.getString("flag").trim().equals("1")) {
/* 47 */         BatchAdjustItemDTO dto = new BatchAdjustItemDTO();
/* 48 */         dto.setEae015(jObj.getString("eae015"));
/* 49 */         dto.setEae016(jObj.getString("eae016"));
/* 50 */         list.add(dto);
/*    */       } 
/*    */     } 
/* 53 */     saveDTO.setList(list);
/*    */     
/* 55 */     List<BatchAdjustItemDTO> deleteList = new ArrayList<BatchAdjustItemDTO>();
/* 56 */     jList = JSONArray.fromObject(batchAdjustItemFormDTO.getDeleteList());
/* 57 */     for (int j = 0; j < jList.size(); j++) {
/* 58 */       JSONObject jObj = jList.getJSONObject(j);
/* 59 */       if (!jObj.getString("flag").trim().equals("1")) {
/* 60 */         BatchAdjustItemDTO dto = new BatchAdjustItemDTO();
/* 61 */         dto.setEae015(jObj.getString("eae015"));
/* 62 */         dto.setEae016(jObj.getString("eae016"));
/* 63 */         deleteList.add(dto);
/*    */       } 
/*    */     } 
/* 66 */     saveDTO.setDeleteList(deleteList);
/* 67 */     batchAdjustItemBS.setSaveDTO(saveDTO);
/* 68 */     batchAdjustItemBS.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\batchadjustitemsetting\BatchAdjustItemSettingVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
