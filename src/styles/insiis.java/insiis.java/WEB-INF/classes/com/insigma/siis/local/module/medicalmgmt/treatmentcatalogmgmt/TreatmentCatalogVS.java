/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.treatmentcatalogmgmt;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.DiseaseCategoryDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.MedCatalogDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.MedDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.TreatmentCatalogEventBS;
/*    */ 
/*    */ public class TreatmentCatalogVS
/*    */   extends VSSupport {
/*    */   public MedCatalogDTO findAcountInfo(String ake001) throws AppException {
/* 14 */     return (new TreatmentCatalogEventBS()).findAcountInfo(ake001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public DiseaseCategoryDTO getIme(String ake002) throws AppException {
/* 24 */     return (new TreatmentCatalogEventBS()).getIme(ake002);
/*    */   }
/*    */   public void save(MedCatalogDTO mcDTO) throws AppException {
/* 27 */     Long aaz002 = null;
/* 28 */     Long aaz308 = null;
/* 29 */     if (mcDTO.getBiaoji().equals("1") || mcDTO.getBiaoji().equals("-1")) {
/* 30 */       aaz002 = BusinessLogBS.initializeBusLog("K10043", "2");
/*    */     } else {
/* 32 */       aaz002 = BusinessLogBS.initializeBusLog("K10042", "2");
/*    */     } 
/* 34 */     aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KZ05");
/* 35 */     mcDTO.setAaz002(aaz002);
/* 36 */     mcDTO.setAaz308(aaz308);
/* 37 */     TreatmentCatalogEventBS bs = new TreatmentCatalogEventBS();
/* 38 */     bs.save(mcDTO);
/*    */   }
/*    */   public String getAke001(MedDTO medDTO) throws AppException {
/* 41 */     return (new TreatmentCatalogEventBS()).getAke001(medDTO);
/*    */   }
/*    */   public MedDTO getRepeat(MedDTO emdDTO) throws AppException {
/* 44 */     return (new TreatmentCatalogEventBS()).getRepeat(emdDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\treatmentcatalogmgmt\TreatmentCatalogVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
