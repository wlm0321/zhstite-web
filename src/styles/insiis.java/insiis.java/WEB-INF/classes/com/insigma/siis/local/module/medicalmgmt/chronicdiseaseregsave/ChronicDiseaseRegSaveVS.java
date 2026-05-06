/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.chronicdiseaseregsave;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.ChronicDiseaseRegSaveBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.chronicdiseaseregsave.ChronicDiseaseListDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.chronicdiseaseregsave.ChronicDiseaseSaveDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ChronicDiseaseRegSaveVS
/*    */   extends VSSupport
/*    */ {
/*    */   protected static final int MIN_SEARCH_LEN = 2;
/* 22 */   ChronicDiseaseRegSaveBS chrBS = new ChronicDiseaseRegSaveBS();
/*    */   
/*    */   public ChronicDiseaseSaveDTO queryHistory(Long aac001) throws AppException {
/* 25 */     return this.chrBS.queryHistory(aac001);
/*    */   }
/*    */   public Object save(ChronicDiseaseSaveDTO dto) throws AppException {
/* 28 */     SysCal syscal = new SysCal();
/* 29 */     Long aaz002 = null;
/* 30 */     aaz002 = BusinessLogBS.initializeBusLog("K10020", "2");
/* 31 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KC41");
/* 32 */     dto.setAaz002(aaz002);
/* 33 */     dto.setAaz308(aaz308);
/* 34 */     if (dto.getFlag() == 1)
/* 35 */       return this.chrBS.add(dto); 
/* 36 */     if (dto.getFlag() == 2)
/* 37 */       return this.chrBS.save(dto); 
/* 38 */     if (dto.getFlag() == 9) {
/* 39 */       return this.chrBS.del(dto);
/*    */     }
/* 41 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ChronicDiseaseListDTO getMedicineById(ChronicDiseaseListDTO eiDTO) throws AppException {
/* 50 */     return this.chrBS.getMedicineById(eiDTO);
/*    */   }
/*    */   
/*    */   public String getaka120(String aka121) {
/* 54 */     return this.chrBS.getaka120(aka121);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\chronicdiseaseregsave\ChronicDiseaseRegSaveVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
