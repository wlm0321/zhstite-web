/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.transactMedicinalRecordRegister;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.CheckRegDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.transactMedicinalRecordRegisterBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.transactMedicinalRecordRegisterDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.transactMedicinalRecordRegister.transactMedicinalRecordRegisterForm;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class transactMedicinalRecordRegisterVS
/*    */   extends VSSupport
/*    */ {
/*    */   public transactMedicinalRecordRegisterDTO getTMRRInfo(CheckRegDTO chrDTO) throws AppException {
/* 16 */     transactMedicinalRecordRegisterBS tb = new transactMedicinalRecordRegisterBS();
/* 17 */     return tb.getTMRRInfo(chrDTO);
/*    */   }
/*    */ 
/*    */   
/*    */   public void Save(transactMedicinalRecordRegisterForm dto) throws Exception {
/* 22 */     transactMedicinalRecordRegisterBS bs = new transactMedicinalRecordRegisterBS();
/* 23 */     if (dto.getFlag().equals("2")) {
/* 24 */       bs.goBack(dto);
/*    */     } else {
/* 26 */       if (dto.getAaz267() != null) {
/* 27 */         bs.goBack(dto);
/*    */       }
/* 29 */       bs.save(dto);
/*    */     } 
/*    */   }
/*    */   
/*    */   public transactMedicinalRecordRegisterDTO getKc56(transactMedicinalRecordRegisterDTO prrdto) throws AppException {
/* 34 */     transactMedicinalRecordRegisterBS bs = new transactMedicinalRecordRegisterBS();
/* 35 */     return bs.getKc56(prrdto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\transactMedicinalRecordRegister\transactMedicinalRecordRegisterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
