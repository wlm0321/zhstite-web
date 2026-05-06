/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefititemparam;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitItemParamBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitItemParamDTO;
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
/*    */ public class BenefitItemParamVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<BenefitItemParamDTO> retriveBenefitItemParam() throws AppException {
/* 25 */     return (new BenefitItemParamBS()).retriveBenefitItemParam();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(BenefitItemParamDTO benefitItemParamDTO) throws AppException {
/* 36 */     String delData = benefitItemParamDTO.getDelData();
/* 37 */     List<String> delLst = new ArrayList<String>();
/* 38 */     if (delData != null && !delData.equals("")) {
/* 39 */       JSONArray jsonDelArray = JSONArray.fromObject(delData);
/* 40 */       for (int j = 0; j < jsonDelArray.size(); j++) {
/* 41 */         String aaa036 = jsonDelArray.getString(j);
/* 42 */         delLst.add(aaa036);
/*    */       } 
/*    */     } 
/*    */     
/* 46 */     String jsonstr = benefitItemParamDTO.getGridItemData();
/* 47 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/* 48 */     List<BenefitItemParamDTO> aa17Lst = new ArrayList<BenefitItemParamDTO>();
/* 49 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 50 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 51 */       BenefitItemParamDTO newBenefitItemParamDTO = new BenefitItemParamDTO();
/* 52 */       String aaa036 = jObj.getString("aaa036");
/* 53 */       String aaa037 = jObj.getString("aaa037");
/* 54 */       String aae140 = jObj.getString("aae140");
/* 55 */       String eae003 = jObj.getString("eae003");
/* 56 */       String eae004 = jObj.getString("eae004");
/* 57 */       String eae005 = jObj.getString("eae005");
/* 58 */       String aaa157 = jObj.getString("aaa157");
/* 59 */       String eae036 = jObj.getString("eae036");
/* 60 */       String eae050 = jObj.getString("eae050");
/* 61 */       String eae060 = jObj.getString("eae060");
/* 62 */       Long flag = Long.valueOf(jObj.getLong("flag"));
/* 63 */       newBenefitItemParamDTO.setAaa036(aaa036);
/* 64 */       newBenefitItemParamDTO.setAaa037(aaa037);
/* 65 */       newBenefitItemParamDTO.setAae140(aae140);
/* 66 */       newBenefitItemParamDTO.setEae003(eae003);
/* 67 */       newBenefitItemParamDTO.setEae004(eae004);
/* 68 */       newBenefitItemParamDTO.setEae005(eae005);
/* 69 */       newBenefitItemParamDTO.setAaa157(aaa157);
/* 70 */       newBenefitItemParamDTO.setEae036(eae036);
/* 71 */       newBenefitItemParamDTO.setEae050(eae050);
/* 72 */       newBenefitItemParamDTO.setEae060(eae060);
/* 73 */       newBenefitItemParamDTO.setFlag(flag);
/* 74 */       aa17Lst.add(newBenefitItemParamDTO);
/*    */     } 
/*    */     
/* 77 */     BenefitItemParamBS benefitItemParamBS = new BenefitItemParamBS();
/* 78 */     benefitItemParamBS.setAA17ParamLst(aa17Lst);
/* 79 */     benefitItemParamBS.setDelLst(delLst);
/* 80 */     benefitItemParamBS.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefititemparam\BenefitItemParamVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
