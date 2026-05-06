/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.changhaiyiyuanmulupipei;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.ChangHaiPiPeiDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.ChangHaiYiYuanMuLuPiPeiBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineSearchBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineSearchCandidateDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.SearchDTO;
/*    */ import java.util.ArrayList;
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
/*    */ public class ChangHaiYiYuanMuLuPiPeiVS
/*    */   extends VSSupport
/*    */ {
/*    */   protected static final int MIN_SEARCH_LEN = 2;
/*    */   
/*    */   private MedicineSearchCandidateDTO makeEmptyCandidateDTO() {
/* 27 */     MedicineSearchCandidateDTO dto = new MedicineSearchCandidateDTO();
/* 28 */     dto.setTotalCount(0L);
/* 29 */     dto.setData(new ArrayList());
/* 30 */     return dto;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public MedicineSearchCandidateDTO searchMedicine(String searchText, int start, int limit) throws AppException {
/* 36 */     SearchDTO searchDTO = new SearchDTO();
/* 37 */     searchDTO.setSearchText((searchText == null) ? "" : searchText.trim());
/* 38 */     searchDTO.setStart(start);
/* 39 */     searchDTO.setLimit(limit);
/*    */ 
/*    */     
/* 42 */     if ((searchText.getBytes()).length < 2) {
/* 43 */       return makeEmptyCandidateDTO();
/*    */     }
/*    */ 
/*    */     
/* 47 */     return (new MedicineSearchBS()).searchMedicinenew(searchDTO);
/*    */   }
/*    */   
/*    */   public void saveToDate(ChangHaiPiPeiDTO dto) throws AppException {
/* 51 */     if ("1".equals(dto.getSaveno()))
/* 52 */       (new ChangHaiYiYuanMuLuPiPeiBS()).saveNO(dto); 
/* 53 */     if ("2".equals(dto.getSaveno())) {
/* 54 */       (new ChangHaiYiYuanMuLuPiPeiBS()).saveallpass(dto);
/*    */     } else {
/* 56 */       (new ChangHaiYiYuanMuLuPiPeiBS()).saveToDate(dto);
/*    */     } 
/*    */   }
/*    */   public void save(ChangHaiPiPeiDTO dto) throws AppException {
/* 60 */     if (dto.getFlag().equals("1")) {
/*    */       
/* 62 */       (new ChangHaiYiYuanMuLuPiPeiBS()).saveallpass(dto);
/*    */     } else {
/*    */       
/* 65 */       (new ChangHaiYiYuanMuLuPiPeiBS()).save(dto);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\changhaiyiyuanmulupipei\ChangHaiYiYuanMuLuPiPeiVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
