/*    */ package WEB.com.insigma.siis.local.module.ruralmedmgmt.ruralmedinsurereg;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.PoliceDataMaintainBS;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureRegBS;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureRegEventBS;
/*    */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*    */ 
/*    */ public class RuralMedInsureRegVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<KeyAndValueDTO<String, String>> getEaz077(String eaz076, Long aae001) throws AppException {
/* 32 */     PoliceDataMaintainBS bs = new PoliceDataMaintainBS();
/* 33 */     return bs.getEaz077(eaz076, aae001);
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
/*    */   public List<RuralMedInsureDTO> getBasicInfo(String eaz076, String eaz077, Long aae001) throws AppException {
/* 45 */     RuralMedInsureRegBS bs = new RuralMedInsureRegBS();
/* 46 */     return bs.getBasicInfo(eaz076, eaz077, aae001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(RuralMedInsureDTO rminsregDTO) throws AppException {
/* 56 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*    */ 
/*    */     
/* 59 */     Long businessID = BusinessLogBS.initializeBusLog("A20038", "1");
/* 60 */     eventDto.setAaz002(businessID);
/* 61 */     eventDto.setAaz309("AC07");
/*    */     
/* 63 */     JSONArray jList = JSONArray.fromObject(rminsregDTO.getRuralmedlistData());
/* 64 */     if (jList.size() <= 0) {
/* 65 */       throw new AppException("鏈湁鏂板啘鍖诲弬淇濅俊鎭紒");
/*    */     }
/* 67 */     RuralMedInsureRegEventBS bs = new RuralMedInsureRegEventBS();
/* 68 */     List<RuralMedInsureDTO> list = new ArrayList<RuralMedInsureDTO>();
/* 69 */     for (int i = 0; i < jList.size(); i++) {
/* 70 */       JSONObject jObj = jList.getJSONObject(i);
/* 71 */       RuralMedInsureDTO insregsaveDTO = new RuralMedInsureDTO();
/* 72 */       Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 73 */       insregsaveDTO.setEaz089(Long.valueOf(Long.parseLong(jObj.getString("eaz089"))));
/* 74 */       insregsaveDTO.setEaz090(jObj.getString("eaz090"));
/* 75 */       insregsaveDTO.setEac099(jObj.getString("eac099"));
/* 76 */       insregsaveDTO.setEac114(rminsregDTO.getEac114());
/* 77 */       insregsaveDTO.setAaz308(aaz308);
/* 78 */       list.add(insregsaveDTO);
/*    */     } 
/* 80 */     bs.setList(list);
/* 81 */     bs.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmedmgmt\ruralmedinsurereg\RuralMedInsureRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
