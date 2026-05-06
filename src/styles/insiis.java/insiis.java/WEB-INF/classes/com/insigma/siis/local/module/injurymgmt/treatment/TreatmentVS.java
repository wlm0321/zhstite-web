/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.treatment;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.injury.bs.TreatmentBS;
/*    */ import com.insigma.siis.local.business.injury.bs.TreatmentDTO;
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
/*    */ public class TreatmentVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> queryTreatment(TreatmentDTO vtdto) throws AppException {
/* 21 */     TreatmentBS vtbs = new TreatmentBS();
/* 22 */     return vtbs.queryTreatment(vtdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(TreatmentDTO vtdto) throws AppException {
/* 30 */     TreatmentBS vtbs = new TreatmentBS();
/* 31 */     if (vtdto.getFlag().toString().equals("1")) {
/* 32 */       JSONArray jList = JSONArray.fromObject(vtdto.getGrid1Data());
/* 33 */       for (int i = 0; i < jList.size(); i++) {
/* 34 */         vtbs.saveTreatment(jList.getLong(i));
/*    */       }
/*    */     } 
/* 37 */     if (vtdto.getFlag().toString().equals("2")) {
/* 38 */       JSONArray jList = JSONArray.fromObject(vtdto.getGrid1Data());
/* 39 */       for (int i = 0; i < jList.size(); i++) {
/* 40 */         JSONObject jObj = jList.getJSONObject(i);
/* 41 */         if (jObj.getBoolean("check"))
/* 42 */           vtbs.unSaveTreatment(jObj.getLong("aaz267")); 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\treatment\TreatmentVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
