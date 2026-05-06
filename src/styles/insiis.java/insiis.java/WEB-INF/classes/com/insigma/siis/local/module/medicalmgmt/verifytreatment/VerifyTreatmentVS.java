/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.verifytreatment;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.VerifyTreatmentBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.VerifyTreatmentDTO;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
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
/*    */ public class VerifyTreatmentVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> queryTreatment(VerifyTreatmentDTO vtdto) throws AppException {
/* 26 */     VerifyTreatmentBS vtbs = new VerifyTreatmentBS();
/* 27 */     return vtbs.queryTreatment(vtdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(VerifyTreatmentDTO vtdto) throws AppException {
/* 35 */     VerifyTreatmentBS vtbs = new VerifyTreatmentBS();
/* 36 */     if (vtdto.getFlag().toString().equals("1")) {
/* 37 */       JSONArray jList = JSONArray.fromObject(vtdto.getGrid1Data());
/* 38 */       for (int i = 0; i < jList.size(); i++) {
/* 39 */         vtbs.saveTreatment(jList.getLong(i));
/*    */       }
/*    */     } 
/* 42 */     if (vtdto.getFlag().toString().equals("2")) {
/* 43 */       JSONArray jList = JSONArray.fromObject(vtdto.getGrid1Data());
/* 44 */       for (int i = 0; i < jList.size(); i++)
/* 45 */         vtbs.unSaveTreatment(jList.getLong(i)); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\verifytreatment\VerifyTreatmentVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
