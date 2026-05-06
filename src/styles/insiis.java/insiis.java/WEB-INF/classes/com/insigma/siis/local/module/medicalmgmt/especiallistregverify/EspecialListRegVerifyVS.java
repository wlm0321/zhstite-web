/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.especiallistregverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EspecialListRegVerifyBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.VerifyTreatmentDTO;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EspecialListRegVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> queryTreatment(VerifyTreatmentDTO elrvdto) throws AppException {
/* 18 */     EspecialListRegVerifyBS elrvbs = new EspecialListRegVerifyBS();
/* 19 */     return elrvbs.queryTreatment(elrvdto);
/*    */   }
/*    */   public void save(VerifyTreatmentDTO vtdto) throws AppException {
/* 22 */     EspecialListRegVerifyBS vtbs = new EspecialListRegVerifyBS();
/* 23 */     if (vtdto.getFlag().toString().equals("1")) {
/* 24 */       JSONArray jList = JSONArray.fromObject(vtdto.getGrid1Data());
/* 25 */       for (int i = 0; i < jList.size(); i++) {
/* 26 */         JSONObject jObj = jList.getJSONObject(i);
/* 27 */         if (jObj.getBoolean("check")) {
/* 28 */           vtbs.saveTreatment(jObj.getLong("aaz267"), Double.valueOf(jObj.getDouble("eke066")));
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 33 */     if (vtdto.getFlag().toString().equals("2")) {
/* 34 */       JSONArray jList = JSONArray.fromObject(vtdto.getGrid1Data());
/* 35 */       for (int i = 0; i < jList.size(); i++) {
/* 36 */         JSONObject jObj = jList.getJSONObject(i);
/* 37 */         if (jObj.getBoolean("check"))
/* 38 */           vtbs.unSaveTreatment(jObj.getLong("aaz267")); 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\especiallistregverify\EspecialListRegVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
