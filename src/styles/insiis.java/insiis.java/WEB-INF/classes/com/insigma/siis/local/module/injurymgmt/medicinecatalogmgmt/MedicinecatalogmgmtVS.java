/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.medicinecatalogmgmt;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.injury.bs.MedicinecatalogmgmtBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.DiseaseCategoryDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.MedCatalogDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.MedDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MedicinecatalogmgmtVS
/*    */   extends VSSupport
/*    */ {
/*    */   public MedCatalogDTO findAcountInfo(String ake001) throws AppException {
/* 18 */     return (new MedicinecatalogmgmtBS()).findAcountInfo(ake001);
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
/* 29 */     return (new MedicinecatalogmgmtBS()).getIme(ake002);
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
/* 40 */     return (new MedicinecatalogmgmtBS()).getTyIme(aka061);
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(MedCatalogDTO mcDTO) throws AppException {
/* 45 */     Long aaz002 = null;
/* 46 */     Long aaz308 = null;
/* 47 */     if (mcDTO.getBiaoji().equals("1") || mcDTO.getBiaoji().equals("-1")) {
/* 48 */       aaz002 = BusinessLogBS.initializeBusLog("L10018", "2");
/*    */     } else {
/* 50 */       aaz002 = BusinessLogBS.initializeBusLog("L10017", "2");
/* 51 */     }  aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KZ04");
/* 52 */     mcDTO.setAaz002(aaz002);
/* 53 */     mcDTO.setAaz308(aaz308);
/* 54 */     MedicinecatalogmgmtBS bs = new MedicinecatalogmgmtBS();
/* 55 */     bs.save(mcDTO);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getAke001() throws AppException {
/* 60 */     return (new MedicinecatalogmgmtBS()).getAke001();
/*    */   }
/*    */   
/*    */   public MedDTO getRepeat(MedDTO emdDTO) throws AppException {
/* 64 */     return (new MedicinecatalogmgmtBS()).getRepeat(emdDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\medicinecatalogmgmt\MedicinecatalogmgmtVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
