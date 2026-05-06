/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.examinationaids;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.injury.bs.ExaminationaidsBS;
/*    */ import com.insigma.siis.local.business.injury.bs.ExaminationaidsDTO;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ public class ExaminationaidsVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> queryTreatment(ExaminationaidsDTO elrvdto) throws AppException {
/* 15 */     ExaminationaidsBS elrvbs = new ExaminationaidsBS();
/* 16 */     return elrvbs.queryTreatment(elrvdto);
/*    */   }
/*    */   public void save(ExaminationaidsDTO vtdto) throws AppException {
/* 19 */     ExaminationaidsBS vtbs = new ExaminationaidsBS();
/* 20 */     if (vtdto.getFlag().toString().equals("1")) {
/* 21 */       JSONArray jList = JSONArray.fromObject(vtdto.getGrid1Data());
/* 22 */       for (int i = 0; i < jList.size(); i++) {
/* 23 */         JSONObject jObj = jList.getJSONObject(i);
/* 24 */         if (jObj.getBoolean("check")) {
/* 25 */           vtbs.saveTreatment(jObj.getLong("aaz267"), Double.valueOf(jObj.getDouble("eke066")));
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 30 */     if (vtdto.getFlag().toString().equals("2")) {
/* 31 */       JSONArray jList = JSONArray.fromObject(vtdto.getGrid1Data());
/* 32 */       for (int i = 0; i < jList.size(); i++) {
/* 33 */         JSONObject jObj = jList.getJSONObject(i);
/* 34 */         if (jObj.getBoolean("check"))
/* 35 */           vtbs.unSaveTreatment(jObj.getLong("aaz267")); 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\examinationaids\ExaminationaidsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
