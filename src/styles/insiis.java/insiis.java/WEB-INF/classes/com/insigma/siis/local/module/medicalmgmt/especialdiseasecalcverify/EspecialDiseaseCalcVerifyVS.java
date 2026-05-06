/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.especialdiseasecalcverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.EspecialDiseaseCalcDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.EspecialDiseaseCalcVerifyBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kfz4;
/*    */ import java.sql.SQLException;
/*    */ import java.util.List;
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
/*    */ public class EspecialDiseaseCalcVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> getEspecialDiseaseCalc(EspecialDiseaseCalcDTO edcdto) {
/* 24 */     EspecialDiseaseCalcVerifyBS edcbs = new EspecialDiseaseCalcVerifyBS();
/* 25 */     return edcbs.getEspecialDiseaseCalc(edcdto);
/*    */   }
/*    */   
/*    */   public void verfyKfz3(EspecialDiseaseCalcDTO edcdto) throws SQLException, AppException {
/* 29 */     EspecialDiseaseCalcVerifyBS edcbs = new EspecialDiseaseCalcVerifyBS();
/* 30 */     if (edcdto.getFlag().equals("1")) {
/* 31 */       edcbs.verfyKfz3(edcdto);
/*    */     } else {
/* 33 */       unVerfyKfz3(edcdto);
/*    */     } 
/*    */   }
/*    */   
/*    */   public void unVerfyKfz3(EspecialDiseaseCalcDTO edcdto) throws SQLException, AppException {
/* 38 */     EspecialDiseaseCalcVerifyBS edcbs = new EspecialDiseaseCalcVerifyBS();
/* 39 */     edcbs.unVerfyKfz3(edcdto);
/*    */   }
/*    */   
/*    */   public List<Kfz4> getKfz4(EspecialDiseaseCalcDTO edcdto) throws AppException {
/* 43 */     EspecialDiseaseCalcVerifyBS edcbs = new EspecialDiseaseCalcVerifyBS();
/* 44 */     return edcbs.getKfz4(edcdto);
/*    */   }
/*    */   
/*    */   public List<?> getReimburse(EspecialDiseaseCalcDTO edcdto) {
/* 48 */     EspecialDiseaseCalcVerifyBS edcbs = new EspecialDiseaseCalcVerifyBS();
/* 49 */     return edcbs.getReimburse(edcdto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\especialdiseasecalcverify\EspecialDiseaseCalcVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
