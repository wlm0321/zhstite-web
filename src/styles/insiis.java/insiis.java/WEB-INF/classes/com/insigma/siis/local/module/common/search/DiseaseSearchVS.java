/*    */ package WEB.com.insigma.siis.local.module.common.search;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.DiseaseSearchBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineSearchCandidateDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.SearchDTO;
/*    */ import java.util.ArrayList;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DiseaseSearchVS
/*    */   extends VSSupport
/*    */ {
/*    */   protected static final int MIN_SEARCH_LEN = 2;
/*    */   
/*    */   public MedicineSearchCandidateDTO searchDisease(String searchText, int start, int limit) throws AppException {
/* 21 */     SearchDTO searchDTO = new SearchDTO();
/* 22 */     searchDTO.setSearchText((searchText == null) ? "" : searchText.trim());
/* 23 */     searchDTO.setStart(start);
/* 24 */     searchDTO.setLimit(limit);
/*    */ 
/*    */     
/* 27 */     if ((searchText.getBytes()).length < 2) {
/* 28 */       return makeEmptyCandidateDTO();
/*    */     }
/* 30 */     return (new DiseaseSearchBS()).searchDisease(searchDTO);
/*    */   }
/*    */ 
/*    */   
/*    */   public MedicineSearchCandidateDTO searchHos(String searchText, int start, int limit) throws AppException {
/* 35 */     SearchDTO searchDTO = new SearchDTO();
/* 36 */     searchDTO.setSearchText((searchText == null) ? "" : searchText.trim());
/* 37 */     searchDTO.setStart(start);
/* 38 */     searchDTO.setLimit(limit);
/*    */ 
/*    */     
/* 41 */     if ((searchText.getBytes()).length < 2) {
/* 42 */       return makeEmptyCandidateDTO();
/*    */     }
/* 44 */     return (new DiseaseSearchBS()).searchHos(searchDTO);
/*    */   }
/*    */ 
/*    */   
/*    */   public MedicineSearchCandidateDTO adis(String searchText, int start, int limit) throws AppException {
/* 49 */     SearchDTO searchDTO = new SearchDTO();
/* 50 */     searchDTO.setSearchText((searchText == null) ? "" : searchText.trim());
/* 51 */     searchDTO.setStart(start);
/* 52 */     searchDTO.setLimit(limit);
/*    */ 
/*    */     
/* 55 */     if ((searchText.getBytes()).length < 2) {
/* 56 */       return makeEmptyCandidateDTO();
/*    */     }
/* 58 */     return (new DiseaseSearchBS()).adis(searchDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private MedicineSearchCandidateDTO makeEmptyCandidateDTO() {
/* 66 */     MedicineSearchCandidateDTO dto = new MedicineSearchCandidateDTO();
/* 67 */     dto.setTotalCount(0L);
/* 68 */     dto.setData(new ArrayList());
/* 69 */     return dto;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\common\search\DiseaseSearchVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
