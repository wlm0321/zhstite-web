/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.medicinecatalogmgmt;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.DiseaseCategoryDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.MedCatalogDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.MedDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.MedicineCatalogEventBS;
/*    */ 
/*    */ 
/*    */ public class MedicineCatalogMgmtVS
/*    */   extends VSSupport
/*    */ {
/*    */   public MedCatalogDTO findAcountInfo(String ake001) throws AppException {
/* 16 */     return (new MedicineCatalogEventBS()).findAcountInfo(ake001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public DiseaseCategoryDTO getIme(String ake002) throws AppException {
/* 27 */     return (new MedicineCatalogEventBS()).getIme(ake002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public DiseaseCategoryDTO getTyIme(String aka061) throws AppException {
/* 38 */     return (new MedicineCatalogEventBS()).getTyIme(aka061);
/*    */   }
/*    */   
/*    */   public void save(MedCatalogDTO mcDTO) throws AppException {
/* 42 */     Long aaz002 = null;
/* 43 */     Long aaz308 = null;
/* 44 */     if (mcDTO.getBiaoji().equals("1") || mcDTO.getBiaoji().equals("-1")) {
/* 45 */       aaz002 = BusinessLogBS.initializeBusLog("K10041", "2");
/*    */     } else {
/* 47 */       aaz002 = BusinessLogBS.initializeBusLog("K10040", "2");
/*    */     } 
/* 49 */     aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KZ04");
/* 50 */     mcDTO.setAaz002(aaz002);
/* 51 */     mcDTO.setAaz308(aaz308);
/* 52 */     MedicineCatalogEventBS bs = new MedicineCatalogEventBS();
/* 53 */     bs.save(mcDTO);
/*    */   }
/*    */   public String getAke001(MedDTO medDTO) throws AppException {
/* 56 */     return (new MedicineCatalogEventBS()).getAke001(medDTO);
/*    */   }
/*    */   
/*    */   public MedDTO getRepeat(MedDTO emdDTO) throws AppException {
/* 60 */     return (new MedicineCatalogEventBS()).getRepeat(emdDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medicinecatalogmgmt\MedicineCatalogMgmtVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
