/*    */ package WEB.com.insigma.siis.local.module.fundcollection.olddataproblem;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.OldDataProblemBS;
/*    */ import com.insigma.siis.local.module.fundcollection.olddataproblem.DataDTO;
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
/*    */ public class OldDataProblemVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<DataDTO> getAc43DetailInfo(Long aac001) throws AppException {
/* 25 */     return (new OldDataProblemBS()).getAc43Info(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<DataDTO> getOldAc43DetailInfo(Long aac001) throws AppException {
/* 34 */     return (new OldDataProblemBS()).getAc43OldAgeInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(DataDTO dto) throws AppException {
/* 41 */     Long eaz035 = Long.valueOf(HBUtil.getSequence("SQ_EAZ035"));
/* 42 */     JSONArray jList = JSONArray.fromObject(dto.getAc43Data());
/* 43 */     if (jList.size() > 0) {
/* 44 */       OldDataProblemBS bs = new OldDataProblemBS();
/* 45 */       for (int i = 0; i < jList.size(); i++) {
/* 46 */         JSONObject jObj = jList.getJSONObject(i);
/* 47 */         boolean checked = jObj.getBoolean("check");
/* 48 */         if (checked) {
/* 49 */           DataDTO perdto = new DataDTO();
/* 50 */           perdto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 51 */           perdto.setEaz035(eaz035);
/* 52 */           perdto.setAae003(Long.valueOf(jObj.getLong("aae003")));
/* 53 */           perdto.setAae140(jObj.getString("aae140"));
/* 54 */           perdto.setAaz223(Long.valueOf(jObj.getLong("aaz223")));
/*    */         } 
/*    */       } 
/*    */       
/* 58 */       bs.createEaz058(dto.getAac001(), eaz035);
/* 59 */       bs.ratify(eaz035);
/* 60 */       bs.pullAcc(eaz035);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\olddataproblem\OldDataProblemVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
