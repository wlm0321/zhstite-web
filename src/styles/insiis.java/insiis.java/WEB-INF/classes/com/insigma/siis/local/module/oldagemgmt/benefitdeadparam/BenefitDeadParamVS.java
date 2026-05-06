/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitdeadparam;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitDeadParamBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitDeadParamDTO;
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
/*    */ public class BenefitDeadParamVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<BenefitDeadParamDTO> retriveDeadParam() throws AppException {
/* 25 */     return (new BenefitDeadParamBS()).retriveDeadParam();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(BenefitDeadParamDTO benefitDeadParamDTO) throws AppException {
/* 36 */     String delData = benefitDeadParamDTO.getDelData();
/* 37 */     List<Long> delLst = new ArrayList<Long>();
/* 38 */     if (delData != null && !delData.equals("")) {
/* 39 */       JSONArray jsonDelArray = JSONArray.fromObject(delData);
/* 40 */       for (int j = 0; j < jsonDelArray.size(); j++) {
/* 41 */         Long eaz046 = Long.valueOf(jsonDelArray.getString(j));
/* 42 */         delLst.add(eaz046);
/*    */       } 
/*    */     } 
/*    */     
/* 46 */     String jsonstr = benefitDeadParamDTO.getGridItemData();
/* 47 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/* 48 */     List<BenefitDeadParamDTO> iaa3Lst = new ArrayList<BenefitDeadParamDTO>();
/* 49 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 50 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 51 */       BenefitDeadParamDTO newBenefitDeadParamDTO = new BenefitDeadParamDTO();
/* 52 */       if (jObj.containsKey("eaz046")) {
/* 53 */         Long eaz046 = Long.valueOf(jObj.getString("eaz046"));
/* 54 */         newBenefitDeadParamDTO.setEaz046(eaz046);
/*    */       } 
/* 56 */       String eac045 = jObj.getString("eac045");
/* 57 */       Long aae041 = Long.valueOf(jObj.getString("aae041"));
/* 58 */       if (jObj.containsKey("aae042")) {
/* 59 */         Long aae042 = Long.valueOf(0L);
/* 60 */         if (jObj.getString("aae042") == null || jObj.getString("aae042").equals("")) {
/* 61 */           aae042 = null;
/*    */         } else {
/* 63 */           aae042 = Long.valueOf(jObj.getString("aae042"));
/* 64 */           if (aae042.longValue() == 0L) {
/* 65 */             aae042 = null;
/*    */           }
/*    */         } 
/* 68 */         newBenefitDeadParamDTO.setAae042(aae042);
/*    */       } 
/* 70 */       Double aic249 = Double.valueOf(jObj.getString("aic249"));
/* 71 */       Double aic250 = Double.valueOf(jObj.getString("aic250"));
/* 72 */       Long flag = Long.valueOf(jObj.getString("flag"));
/* 73 */       newBenefitDeadParamDTO.setEac045(eac045);
/* 74 */       newBenefitDeadParamDTO.setAae041(aae041);
/* 75 */       newBenefitDeadParamDTO.setAic249(aic249);
/* 76 */       newBenefitDeadParamDTO.setAic250(aic250);
/* 77 */       newBenefitDeadParamDTO.setFlag(flag);
/* 78 */       iaa3Lst.add(newBenefitDeadParamDTO);
/*    */     } 
/*    */     
/* 81 */     BenefitDeadParamBS benefitDeadParamBS = new BenefitDeadParamBS();
/* 82 */     benefitDeadParamBS.setIaa3ParamLst(iaa3Lst);
/* 83 */     benefitDeadParamBS.setDelLst(delLst);
/* 84 */     benefitDeadParamBS.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitdeadparam\BenefitDeadParamVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
