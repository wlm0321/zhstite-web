/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.diseasemgmt;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.DiseaseCategoryDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.DiseaseDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.DiseaseMgmtEventBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.QueryDisDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.MedDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.OrgInstitusectionDTO;
/*    */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DiseaseMgmtVS
/*    */   extends VSSupport
/*    */ {
/*    */   public DiseaseCategoryDTO getIme(String ekz021) throws AppException {
/* 32 */     return (new DiseaseMgmtEventBS()).getIme(ekz021);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<KeyAndValueDTO> getAka035KeyAndValue(OrgInstitusectionDTO oiDTO) throws AppException {
/* 43 */     return (new DiseaseMgmtEventBS()).getAka035KeyAndValue(oiDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<DiseaseDTO> query(QueryDisDTO qdDTO) throws AppException {
/* 53 */     return (new DiseaseMgmtEventBS()).query(qdDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public DiseaseDTO findEspecialInfo(String aka035) throws AppException {
/* 63 */     return (new DiseaseMgmtEventBS()).findEspecialInfo(aka035);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(DiseaseDTO dDTO) throws AppException {
/* 71 */     DiseaseMgmtEventBS bs = new DiseaseMgmtEventBS();
/* 72 */     bs.save(dDTO);
/*    */   }
/*    */   public String validAka020(MedDTO dto) throws AppException {
/* 75 */     return (new DiseaseMgmtEventBS()).validAka020(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\diseasemgmt\DiseaseMgmtVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
