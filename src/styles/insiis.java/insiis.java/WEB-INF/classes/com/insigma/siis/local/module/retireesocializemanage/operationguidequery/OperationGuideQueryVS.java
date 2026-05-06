/*    */ package WEB.com.insigma.siis.local.module.retireesocializemanage.operationguidequery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitAdjustPolicySaveDTO;
/*    */ import com.insigma.siis.local.business.retireesocializemanage.bs.OperationGuideQueryBS;
/*    */ import com.insigma.siis.local.module.retireesocializemanage.operationguidequery.OperationGuideQueryDTO;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class OperationGuideQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData intelligentSearchOrgInfo(int start, int limit) throws AppException {
/* 32 */     SearchDTO searchDTO = new SearchDTO();
/* 33 */     searchDTO.setStart(start);
/* 34 */     searchDTO.setLimit(limit);
/*    */     
/* 36 */     PageQueryData data = (new OperationGuideQueryBS()).intelligentSearchOrgInfo(searchDTO);
/*    */     
/* 38 */     JSONArray jList = JSONArray.fromObject(data.getData());
/* 39 */     JSONArray jList_new = new JSONArray();
/*    */     
/* 41 */     OperationGuideQueryDTO dto = null;
/*    */     
/* 43 */     for (int i = 0; i < jList.size(); i++) {
/* 44 */       JSONObject jObj = jList.getJSONObject(i);
/* 45 */       dto = new OperationGuideQueryDTO();
/* 46 */       dto.setIfa040(Long.valueOf(jObj.getLong("ifa040")));
/* 47 */       dto.setIfa041(jObj.getString("ifa041"));
/* 48 */       dto.setIfa042(jObj.getString("ifa042"));
/* 49 */       String eae025 = (String)jObj.get("ifa043");
/* 50 */       dto.setIfa043(eae025.substring(0, 10));
/* 51 */       dto.setAaaa("<a href=javascript:doModify();>淇敼</a> / <a href=javascript:doDelete();>鍒犻櫎</a>");
/*    */       
/* 53 */       jList_new.add(i, dto);
/*    */     } 
/*    */     
/* 56 */     data.setData(jList_new);
/*    */     
/* 58 */     return data;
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
/*    */   public void savePolicy(OperationGuideQueryDTO benefitAdjustPolicyDTO) throws AppException {
/* 73 */     (new OperationGuideQueryBS()).savePolicy(benefitAdjustPolicyDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void deletePolicy(Long eae022) throws AppException {
/* 84 */     BenefitAdjustPolicySaveDTO dto = new BenefitAdjustPolicySaveDTO();
/* 85 */     dto.setEae022(eae022);
/*    */     
/* 87 */     OperationGuideQueryBS benefitAdjustPolicyBS = new OperationGuideQueryBS();
/* 88 */     benefitAdjustPolicyBS.deletePolicy(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\retireesocializemanage\operationguidequery\OperationGuideQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
