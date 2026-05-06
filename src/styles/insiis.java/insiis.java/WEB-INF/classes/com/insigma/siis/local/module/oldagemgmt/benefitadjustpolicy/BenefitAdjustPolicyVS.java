/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitadjustpolicy;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.odin.framework.util.DateUtil;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitAdjustPolicyBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitAdjustPolicySaveDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.benefitadjustpolicy.BenefitAdjustPolicyDTO;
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
/*    */ public class BenefitAdjustPolicyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData intelligentSearchOrgInfo(int start, int limit) throws AppException {
/* 30 */     SearchDTO searchDTO = new SearchDTO();
/* 31 */     searchDTO.setStart(start);
/* 32 */     searchDTO.setLimit(limit);
/*    */     
/* 34 */     PageQueryData data = (new BenefitAdjustPolicyBS()).intelligentSearchOrgInfo(searchDTO);
/*    */     
/* 36 */     JSONArray jList = JSONArray.fromObject(data.getData());
/* 37 */     JSONArray jList_new = new JSONArray();
/*    */     
/* 39 */     BenefitAdjustPolicyDTO dto = null;
/*    */     
/* 41 */     for (int i = 0; i < jList.size(); i++) {
/* 42 */       JSONObject jObj = jList.getJSONObject(i);
/* 43 */       dto = new BenefitAdjustPolicyDTO();
/* 44 */       dto.setEae022(Long.valueOf(jObj.getLong("eae022")));
/* 45 */       dto.setEae023(jObj.getString("eae023"));
/* 46 */       dto.setEae024(jObj.getString("eae024"));
/* 47 */       String eae025 = (String)jObj.get("eae025");
/* 48 */       dto.setEae025s(eae025.substring(0, 10));
/* 49 */       dto.setAaaa("<a href=javascript:doModify();>淇敼</a> / <a href=javascript:doDelete();>鍒犻櫎</a>");
/*    */       
/* 51 */       jList_new.add(i, dto);
/*    */     } 
/*    */     
/* 54 */     data.setData(jList_new);
/*    */     
/* 56 */     return data;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void savePolicy(BenefitAdjustPolicyDTO benefitAdjustPolicyDTO) throws AppException {
/* 66 */     BenefitAdjustPolicySaveDTO dto = new BenefitAdjustPolicySaveDTO();
/* 67 */     BeanUtil.propertyCopy(benefitAdjustPolicyDTO, dto);
/* 68 */     if (benefitAdjustPolicyDTO.getEae025s() != null && !benefitAdjustPolicyDTO.getEae025s().trim().equals("")) {
/* 69 */       dto.setEae025(DateUtil.parseDate(benefitAdjustPolicyDTO.getEae025s()));
/*    */     }
/* 71 */     (new BenefitAdjustPolicyBS()).savePolicy(dto);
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
/* 82 */     BenefitAdjustPolicySaveDTO dto = new BenefitAdjustPolicySaveDTO();
/* 83 */     dto.setEae022(eae022);
/*    */     
/* 85 */     BenefitAdjustPolicyBS benefitAdjustPolicyBS = new BenefitAdjustPolicyBS();
/* 86 */     benefitAdjustPolicyBS.deletePolicy(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitadjustpolicy\BenefitAdjustPolicyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
